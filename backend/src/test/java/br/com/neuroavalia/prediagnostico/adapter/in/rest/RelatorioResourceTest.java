package br.com.neuroavalia.prediagnostico.adapter.in.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.notNullValue;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

/**
 * Fluxo completo: respostas gravadas, corrigidas no contexto Instrumento, traduzidas pela ACL e cruzadas pelo motor.
 * Verifica o que o clínico recebe no relatório.
 *
 * Estado vermelho: sem RelatorioResource, a rota responde 404.
 */
@QuarkusTest
class RelatorioResourceTest {

	private static String criar() {
		return given().contentType(ContentType.JSON).body("{\"identificadorPaciente\":\"P-REL\"}")
				.when().post("/api/v1/avaliacoes").then().statusCode(201).extract().path("id");
	}

	private static void responder(String id, String instrumento, String respostasJson) {
		given().contentType(ContentType.JSON).body("{\"respostas\":" + respostasJson + "}")
				.when().put("/api/v1/avaliacoes/" + id + "/aplicacoes/" + instrumento)
				.then().statusCode(200);
	}

	private static String todos(int n, int valor) {
		return IntStream.rangeClosed(1, n).mapToObj(i -> "\"" + i + "\":" + valor)
				.collect(Collectors.joining(",", "{", "}"));
	}

	@Test
	void ahETdahCompativeisGeramDuplaExcepcionalidade() {
		String id = criar();
		responder(id, "asrs18", todos(18, 4));
		responder(id, "dsm5-tdah", todos(22, 1));
		responder(id, "wechsler", "{\"qit\":135,\"icv\":140,\"iop\":132,\"imo\":110,\"ivp\":105}");

		given().when().get("/api/v1/relatorios/" + id)
				.then().statusCode(200)
				.body("identificadorPaciente", equalTo("P-REL"))
				.body("aviso", notNullValue())
				.body("prediagnostico.hipoteses.TDAH.grau", equalTo("COMPATIVEL"))
				.body("prediagnostico.hipoteses.AH.grau", equalTo("COMPATIVEL"))
				.body("prediagnostico.hipoteses.TEA.grau", equalTo("SEM_DADOS"))
				.body("prediagnostico.combinacoes[0].condicoes", contains("AH", "TDAH"))
				.body("prediagnostico.combinacoes[0].compativel", equalTo(true))
				.body("prediagnostico.alertas.tipo", hasItem("DISCREPANCIA_COGNITIVA"))
				.body("resultados.find { it.instrumentoId == 'asrs18' }.pontuacao.pontos", equalTo(72))
				.body("resultados.find { it.instrumentoId == 'wechsler' }.completo", equalTo(true));
	}

	@Test
	void instrumentoIncompletoNaoEntraNoMotor() {
		String id = criar();
		responder(id, "aq50", todos(10, 1));
		given().when().get("/api/v1/relatorios/" + id)
				.then().statusCode(200)
				.body("prediagnostico.hipoteses.TEA.grau", equalTo("SEM_DADOS"))
				.body("resultados[0].completo", equalTo(false))
				.body("resultados[0].respondidos", equalTo(10));
	}

	@Test
	void asrsComParteACompletaJaServeDeRastreio() {
		String id = criar();
		responder(id, "asrs18", todos(6, 4));
		given().when().get("/api/v1/relatorios/" + id)
				.then().statusCode(200)
				.body("prediagnostico.hipoteses.TDAH.grau", equalTo("INDICIOS"));
	}

	@Test
	void avaliacaoInexistente() {
		given().when().get("/api/v1/relatorios/00000000-0000-0000-0000-000000000000").then().statusCode(404);
	}
}
