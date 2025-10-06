package dm.java.it.asyncapipoc.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.networknt.schema.JsonSchema;
import com.networknt.schema.JsonSchemaFactory;
import com.networknt.schema.SpecVersion;
import com.networknt.schema.ValidationMessage;

import java.io.File;
import java.util.Set;

public class JsonValidator {

  public static void main(String[] args) throws Exception {
    ObjectMapper mapper = new ObjectMapper();

    JsonSchemaFactory schemaFactory = JsonSchemaFactory.getInstance(SpecVersion.VersionFlag.V7);
    JsonSchema schema = schemaFactory.getSchema(new File("src/main/resources/company-created-event-schema-gen.json").toURI());

    // Przykładowy payload do walidacji
    String payload = """
        {
          "id": "123",
          "name": "Acme Inc.",
          "status": "active"
        }
        """;

    JsonNode jsonNode = mapper.readTree(payload);
    Set<ValidationMessage> errors = schema.validate(jsonNode);

    if (errors.isEmpty()) {
      System.out.println("Payload jest poprawny ✅");
    } else {
      System.out.println("Błędy walidacji ❌:");
      errors.forEach(err -> System.out.println(" - " + err.getMessage()));
    }
  }
}
