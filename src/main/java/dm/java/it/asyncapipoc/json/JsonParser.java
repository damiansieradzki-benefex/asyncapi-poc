package dm.java.it.asyncapipoc.json;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.io.File;
import java.io.IOException;

public class JsonParser {

  public static void main(String[] args) throws IOException {
    ObjectMapper mapper = new ObjectMapper();
    JsonNode root = mapper.readTree(new File("src/main/resources/asyncapi.json"));

    JsonNode schema = root
        .path("components")
        .path("schemas")
        .path("CompanyCreatedEvent");

    ((ObjectNode) schema).put("$schema", "http://json-schema.org/draft-07/schema#");

    mapper.writerWithDefaultPrettyPrinter()
        .writeValue(new File("src/main/resources/company-created-event-schema-gen.json"), schema);
  }
}
