package cl.unab.inventarioapp.ui.retrofit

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
import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.CoreMatchers.not
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import androidx.test.espresso.matcher.RootMatchers.withDecorView

@RunWith(AndroidJUnit4::class)
class RetrofitFragmentTest {

    private lateinit var scenario: FragmentScenario<RetrofitFragment>
    private lateinit var decorView: View

    // Datos de prueba
    private val nombre = "Monitor"
    private val descripcion = "UHD"
    private val cantidad = "10"
    private val precio = "500"

    @Before
    fun setup() {
        scenario = launchFragmentInContainer<RetrofitFragment>(
            themeResId = R.style.Theme_InventarioApp,
            initialState = Lifecycle.State.CREATED
        )
        scenario.moveToState(Lifecycle.State.STARTED)

        scenario.onFragment {
            decorView = it.requireActivity().window.decorView
        }
    }

    @Test
    fun test_guardarProducto_descripcionVacia_muestra_errorText() {
        // Ingresar datos
        onView(withId(R.id.et_nombre)).perform(typeText(nombre))
        onView(withId(R.id.et_descripcion)).perform(clearText())
        onView(withId(R.id.et_cantidad)).perform(typeText(cantidad))
        onView(withId(R.id.et_precio)).perform(typeText(precio))
        Espresso.closeSoftKeyboard()

        // Clic en guardar
        onView(withId(R.id.btn_guardar)).perform(click())

        // Verificar que el error del EditText es mostrado
        onView(withId(R.id.et_descripcion))
            .check(matches(hasErrorText("Precio Obligatorio")))

        // Verificar que el Toast de éxito NO se muestra
        onView(withText("Producto creado exitosamente!"))
            .inRoot(withDecorView(not(`is`(decorView))))
            .check(doesNotExist())
    }

    @Test
    fun test_guardarProducto_exitoso_limpia_campos_y_muestra_toast() {
        // Ingresar datos
        onView(withId(R.id.et_nombre)).perform(typeText(nombre))
        onView(withId(R.id.et_descripcion)).perform(typeText(descripcion))
        onView(withId(R.id.et_cantidad)).perform(typeText(cantidad))
        onView(withId(R.id.et_precio)).perform(typeText(precio))
        Espresso.closeSoftKeyboard()

        // Clic en guardar
        onView(withId(R.id.btn_guardar)).perform(click())

        // Verificar el Toast de exito
        onView(withText("Producto creado exitosamente!"))
            .inRoot(withDecorView(not(`is`(decorView))))
            .check(matches(isDisplayed()))

        // Verificar que los campos se limpiaron
        onView(withId(R.id.et_nombre)).check(matches(withText("")))
        onView(withId(R.id.et_descripcion)).check(matches(withText("")))
        onView(withId(R.id.et_cantidad)).check(matches(withText("")))
        onView(withId(R.id.et_precio)).check(matches(withText("")))
    }

    @Test
    fun test_fabHealthCheck_llama_a_checkApiHealth_y_muestra_toast() {
        val expectedToastMessage = "API STATUS: ok"

        // Clic en el FAB
        onView(withId(R.id.fab_health_check)).perform(click())

        // Verificar el Toast
        onView(withText(expectedToastMessage))
            .inRoot(withDecorView(not(`is`(decorView))))
            .check(matches(isDisplayed()))
    }
}