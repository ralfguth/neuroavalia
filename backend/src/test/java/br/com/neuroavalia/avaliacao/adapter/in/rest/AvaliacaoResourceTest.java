package br.com.neuroavalia.avaliacao.adapter.in.rest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.notNullValue;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;

/**
 * Contrato REST da avaliação, consumido pelo frontend. Roda contra PostgreSQL real (Dev Services).
 *
 * Estado vermelho: sem AvaliacaoResource, as rotas respondem 404.
 */
@QuarkusTest
class AvaliacaoResourceTest {

	private String criar(String identificador) {
		return given().contentType(ContentType.JSON)
				.body("{\"identificadorPaciente\":\"" + identificador + "\",\"dataNascimento\":\"1990-01-10\"}")
				.when().post("/api/v1/avaliacoes")
				.then().statusCode(201)
				.body("id", notNullValue())
				.extract().path("id");
	}

	@Test
	void criaBuscaEListaAvaliacao() {
		String id = criar("P-REST-1");
		given().when().get("/api/v1/avaliacoes/" + id)
				.then().statusCode(200)
				.body("identificadorPaciente", equalTo("P-REST-1"))
				.body("dataNascimento", equalTo("1990-01-10"));
		given().when().get("/api/v1/avaliacoes")
				.then().statusCode(200)
				.body("identificadorPaciente", hasItem("P-REST-1"));
	}

	@Test
	void registraRespostasEPersiste() {
		String id = criar("P-REST-2");
		given().contentType(ContentType.JSON).body("{\"respostas\":{\"1\":3,\"2\":4}}")
				.when().put("/api/v1/avaliacoes/" + id + "/aplicacoes/asrs18")
				.then().statusCode(200);
		given().when().get("/api/v1/avaliacoes/" + id)
				.then().statusCode(200)
				.body("aplicacoes.asrs18.respostas.'1'", equalTo(3))
				.body("aplicacoes.asrs18.respostas.'2'", equalTo(4));
	}

	@Test
	void recusaRespostaForaDoInstrumento() {
		String id = criar("P-REST-3");
		given().contentType(ContentType.JSON).body("{\"respostas\":{\"1\":0}}")
				.when().put("/api/v1/avaliacoes/" + id + "/aplicacoes/aq50")
				.then().statusCode(400)
				.body("mensagem", notNullValue());
	}

	@Test
	void recusaInstrumentoInexistente() {
		String id = criar("P-REST-4");
		given().contentType(ContentType.JSON).body("{\"respostas\":{}}")
				.when().put("/api/v1/avaliacoes/" + id + "/aplicacoes/nao-existe")
				.then().statusCode(404);
	}

	@Test
	void removeAvaliacao() {
		String id = criar("P-REST-5");
		given().when().delete("/api/v1/avaliacoes/" + id).then().statusCode(204);
		given().when().get("/api/v1/avaliacoes/" + id).then().statusCode(404);
	}

	@Test
	void recusaMenorDeIdade() {
		given().contentType(ContentType.JSON)
				.body("{\"identificadorPaciente\":\"P-REST-6\",\"dataNascimento\":\"2015-01-01\"}")
				.when().post("/api/v1/avaliacoes")
				.then().statusCode(400);
	}
}
