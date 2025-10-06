package dm.java.it.asyncapipoc.avro;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.avro.Schema;
import org.apache.avro.reflect.ReflectData;

public class AvroParser {

  public static void main(String[] args) throws IOException {
    Schema schema = ReflectData.get()
        .getSchema(UserEvent.class);
    String jsonSchema = schema.toString(true);

    // Save schema to .avsc file in resources
    Path path = Paths.get("src/main/resources/UserEvent.avsc");
    Files.createDirectories(path.getParent());
    Files.write(path, jsonSchema.getBytes(java.nio.charset.StandardCharsets.UTF_8));
  }

}
