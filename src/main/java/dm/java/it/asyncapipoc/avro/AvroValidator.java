package dm.java.it.asyncapipoc.avro;

import static dm.java.it.asyncapipoc.avro.UserEvent.EventType.USER_CREATED;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericDatumReader;
import org.apache.avro.generic.GenericRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.io.DecoderFactory;

public class AvroValidator {

  public static void main(String[] args) throws IOException {
    Path schemaPath = Paths.get("src/main/resources/UserEvent.avsc");
    String schemaContent = Files.readString(schemaPath);
    Schema schema = new Schema.Parser().parse(schemaContent);

    // Create sample JSON data
    UserEvent event = UserEvent.builder()
        .eventId("12345")
        .eventType(USER_CREATED)
        .userId("user-1")
        .userName("John Doe")
        .email("sd@js.pl")
        .build();

    ObjectMapper objectMapper = new ObjectMapper();
    String jsonData = objectMapper.writeValueAsString(event);

    System.out.println(jsonData);

    // Validate JSON against schema
    GenericDatumReader<GenericRecord> reader = new GenericDatumReader<>(schema);
    Decoder decoder = DecoderFactory.get().jsonDecoder(schema, jsonData);
    GenericRecord record = reader.read(null, decoder);

    System.out.println("Validation succeeded: " + record);
  }
}
