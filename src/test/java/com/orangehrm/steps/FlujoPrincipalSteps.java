package com.orangehrm.steps;

import com.orangehrm.Pages.DashboardPage;
import com.orangehrm.Pages.LoginPage;
import com.orangehrm.Pages.PIMPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import com.orangehrm.steps.Hooks;

public class FlujoPrincipalSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @Given("el usuario navega a la pagina de login")
    public void UsuarioNavegaALaPaginaDeLogin() {
        loginPage = new LoginPage(Hooks.driver);
        loginPage.goTo();
        System.out.println("   → Navegando a la pagina de login");
    }

    @When("ingresa usuario {string} y contraseña {string}")
    public void ingresaUsuarioYContrasena(String username, String password) {
        loginPage = new LoginPage(Hooks.driver);
        loginPage.loginAs(username, password);
        System.out.println("   → Login con usuario: " + username);
    }

    @Then("deberia ver el dashboard")
    public void deberiaVerElDashboard() {
        dashboardPage = new DashboardPage(Hooks.driver);
        Assert.assertTrue(dashboardPage.isOnDashboard(),"Deberia estar en el dashboard");
        System.out.println("   → Verificado: estamos en el dashboard");
    }

    @When("navega al modulo PIM")
    public void navegaAlModuloPIM() {
        dashboardPage = new DashboardPage(Hooks.driver);
        dashboardPage.goToPIM();
        System.out.println("   → Navegando al modulo PIM");
    }

    @Then("deberia estar en la pagina PIM")
    public void deberiaEstarEnLaPaginaPIM() {
        pimPage = new PIMPage(Hooks.driver);
        Assert.assertTrue(pimPage.isOnPIMPage(),"Deberia estar en la pagina PIM");
        System.out.println("   → Verificado que estamos en PIM");
    }

    @When("busca al empleado {string}")
    public void buscaAlEmpleado(String nombre) {
        pimPage = new PIMPage(Hooks.driver);
        pimPage.searchEmployeeByName(nombre);
        System.out.println("   → Buscando empleado: " + nombre);
    }

    @Then("deberia ver resultados en la tabla")
    public void deberiaVerResultadosEnLaTabla() {
        pimPage = new PIMPage(Hooks.driver);
        Assert.assertTrue(pimPage.hasResults(), "Deberia haber resultados en la tabla");
        System.out.println("   → Verificado: hay resultados en la tabla");
    }

    @And("hace logout")
    public void haceLougout() {
        dashboardPage = new DashboardPage(Hooks.driver);
        dashboardPage.logout();
        System.out.println("   → Realizando logout");
    }

    @Then("deberia volver a la pagina de login")
    public void deberiaVolverALaPaginaDeLogin() {
        loginPage = new LoginPage(Hooks.driver);
        Assert.assertTrue(loginPage.isOnLoginPage(),"Deberia volver a la pagina de login");
        System.out.println("   → Verificado: estamos en login");
    }
}