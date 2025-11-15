package cl.unab.inventarioapp.ui.room

import android.view.View
import androidx.fragment.app.testing.FragmentScenario
import androidx.fragment.app.testing.launchFragmentInContainer
import androidx.lifecycle.Lifecycle
import androidx.test.espresso.Espresso
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.runners.AndroidJUnit4
import cl.unab.inventarioapp.R
import org.hamcrest.CoreMatchers.not
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.espresso.matcher.RootMatchers.withDecorView
import cl.unab.inventarioapp.data.db.entity.Producto
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.allOf

@RunWith(AndroidJUnit4::class)
class RoomFragmentTest {

    private lateinit var scenario: FragmentScenario<RoomFragment>
    private lateinit var decorView: View

    // Datos de prueba
    private val nombre = "nombreTest"
    private val descripcion = "descripcionTest"
    private val cantidad = "10"
    private val precio = "12000"

    @Before
    fun setup() {
        scenario = launchFragmentInContainer<RoomFragment>(
            themeResId = R.style.Theme_InventarioApp,
            initialState = Lifecycle.State.CREATED
        )
        scenario.moveToState(Lifecycle.State.STARTED)

        scenario.onFragment { fragment ->
            decorView = fragment.requireActivity().window.decorView
        }
    }

    @Test
    fun test_guardarProducto_exitoso_y_limpiar_campos() {
        onView(withId(R.id.et_nombre)).perform(typeText(nombre))
        onView(withId(R.id.et_descripcion)).perform(typeText(descripcion))
        onView(withId(R.id.et_cantidad)).perform(typeText(cantidad))
        onView(withId(R.id.et_precio)).perform(typeText(precio))
        Espresso.closeSoftKeyboard()

        // Verificar el texto ingresado
        onView(withId(R.id.et_nombre)).check(matches(withText(nombre)))
        onView(withId(R.id.et_cantidad)).check(matches(withText(cantidad)))

        // Clic en guardar
        onView(withId(R.id.btn_guardar)).perform(click())

        // Verificar el Toast de éxito
        onView(withText("Producto creado exitosamente!"))
            .inRoot(withDecorView(not(`is`(decorView))))
            .check(matches(isDisplayed()))

        // Verificar que los campos se limpiaron
        onView(withId(R.id.et_nombre)).check(matches(withText("")))
        onView(withId(R.id.et_cantidad)).check(matches(withText("")))
        onView(withId(R.id.et_precio)).check(matches(withText("")))
        onView(withId(R.id.et_descripcion)).check(matches(withText("")))
    }

    @Test
    fun test_guardarProducto_error_nombreVacio_muestra_errorText() {

        // Ingresa Descripcion, Cantidad y Precio
        onView(withId(R.id.et_nombre)).perform(clearText())
        onView(withId(R.id.et_descripcion)).perform(typeText(descripcion))
        onView(withId(R.id.et_cantidad)).perform(typeText(cantidad))
        onView(withId(R.id.et_precio)).perform(typeText(precio))
        Espresso.closeSoftKeyboard()

        // Clic en guardar
        onView(withId(R.id.btn_guardar)).perform(click())

        // Verificar el error del EditText
        onView(withId(R.id.et_nombre))
            .check(matches(hasErrorText("Nombre Obligatorio")))

        // Verificar que no se llamó al metodo de insertar
        onView(withText("Producto creado exitosamente!"))
            .inRoot(withDecorView(not(`is`(decorView))))
            .check(doesNotExist())
    }

    @Test
    fun test_componentes_iniciales_son_visibles() {
        // Verificar los EditText
        onView(withId(R.id.et_nombre)).check(matches(isDisplayed()))
        onView(withId(R.id.et_descripcion)).check(matches(isDisplayed()))
        onView(withId(R.id.et_cantidad)).check(matches(isDisplayed()))
        onView(withId(R.id.et_precio)).check(matches(isDisplayed()))

        // Verificar el boton de guardar
        onView(withId(R.id.btn_guardar))
            .check(matches(isDisplayed()))
            .check(matches(withText("GUARDAR PRODUCTO")))
            .check(matches(isClickable()))

        // Verificar el RecyclerView de productos
        onView(withId(R.id.rv_productos)).check(matches(isDisplayed()))
    }
}