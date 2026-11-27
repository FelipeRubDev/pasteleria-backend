package cl.tienda.pasteleria;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class SeguridadTest {

    @Autowired
    MockMvc mockMvc;

    private String login(String email) throws Exception {
        String body = "{\"email\":\"" + email + "\",\"password\":\"123456\"}";
        String respuesta = mockMvc.perform(post("/api/v1/auth/login").contentType("application/json").content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        int inicio = respuesta.indexOf("\"token\":\"") + 9;
        return respuesta.substring(inicio, respuesta.indexOf('"', inicio));
    }

    @Test
    void loginCorrectoDevuelveToken() throws Exception {
        String respuesta = mockMvc.perform(post("/api/v1/auth/login").contentType("application/json")
                        .content("{\"email\":\"admin@tienda.cl\",\"password\":\"123456\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rol").value("ADMIN"))
                .andReturn().getResponse().getContentAsString();
        assertTrue(respuesta.contains("token"));
    }

    @Test
    void loginIncorrectoDa401() throws Exception {
        mockMvc.perform(post("/api/v1/auth/login").contentType("application/json")
                        .content("{\"email\":\"admin@tienda.cl\",\"password\":\"mala\"}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void sinTokenNoSePuedeVerBoletas() throws Exception {
        mockMvc.perform(get("/api/v1/boletas"))
                .andExpect(status().isForbidden());
    }

    @Test
    void vendedorNoPuedeListarUsuarios() throws Exception {
        mockMvc.perform(get("/api/v1/usuarios").header("Authorization", "Bearer " + login("vendedor@tienda.cl")))
                .andExpect(status().isForbidden());
    }

    @Test
    void adminPuedeListarUsuarios() throws Exception {
        mockMvc.perform(get("/api/v1/usuarios").header("Authorization", "Bearer " + login("admin@tienda.cl")))
                .andExpect(status().isOk());
    }
}
