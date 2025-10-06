# AsyncAPI Guide

## Creating AsyncAPI from Existing Events

- **Manual / AI-assisted:**  
  Write AsyncAPI specifications yourself or use AI tools to generate specs from existing event payloads.

- **In-house tools:**  
  Develop or use internal tools that analyze event data and automatically produce AsyncAPI documents.

---

## Generating Java Classes from AsyncAPI Specification

Use the AsyncAPI Generator CLI:

```bash
ag ./src/main/resources/asyncapi.yaml @asyncapi/java-spring-cloud-stream-template -o ./generated
```

The supported AsyncAPI version for this generator is **2.6.0**, not **3.0.0**.  
See [this issue](https://github.com/asyncapi/java-spring-template/issues/435) for details.  
You can download AsyncAPI specs in YAML or JSON format from the AsyncAPI Studio Editor.

## Validating AsyncAPI YAML Against Schemas and Messages

- Payloads **cannot** be validated directly against AsyncAPI YAML files.
- You first need to **convert the YAML spec to JSON**.
- Then, **extract the relevant schemas into a single JSON Schema file**.
- Use JSON Schema validators to validate your actual message payloads against this extracted schema.


# Avro Guide

## Creating Avro Schemas
Use Avro ReflectData to derive schemas from Java POJOs. See `dm.java.it.asyncapipoc.avro.AvroParser`. The generated schema is saved to `userevent.avsc`.

## Generating Java Classes from Avro Schema
Use the Avro Maven Plugin to generate Java sources from `.avsc` files. Add the configuration below to your `pom.xml`:
```xml
 <plugin>
        <groupId>org.apache.avro</groupId>
        <artifactId>avro-maven-plugin</artifactId>
        <version>${avro.version}</version>
        <executions>
          <execution>
            <id>schemas</id>
            <phase>generate-sources</phase>
            <goals>
              <goal>schema</goal>
              <goal>protocol</goal>
              <goal>idl-protocol</goal>
            </goals>
            <configuration>
              <sourceDirectory>${project.basedir}/src/main/avro/</sourceDirectory>
              <outputDirectory>${project.basedir}/src/main/java/avro</outputDirectory>
            </configuration>
          </execution>
        </executions>
      </plugin>
```
Run the following Maven command to generate the Java classes:
```bash
mvn clean compile
```

## Validating JSON Messages Against Avro Schemas
Use the Avro library (`org.apache.avro`) to validate JSON payloads against an Avro schema by parsing the JSON into a `GenericRecord` with the target schema.
See `dm.java.it.asyncapipoc.avro.AvroValidator` for a working example.

Note: Avoid publishing multiple incompatible schemas on a single topic. Prefer one schema per topic, or use a schema registry with subject/versioning.


## Steps to compare AsyncAPI vs Avro

AsyncAPI:
1. Create an AsyncAPI spec (`.yaml` or `.json`) manually, AI-assisted, or with in-house tools.
2. Convert the spec to JSON and extract the relevant message schemas into a standalone JSON Schema file.
3. Validate payloads with a JSON Schema validator before sending.

Avro:
1. Create an Avro schema (`.avsc`) or derive it from POJOs using `ReflectData` (`userevent.avsc`).
2. Validate JSON payloads by parsing them into a `GenericRecord` with the target schema using `GenericDatumReader`.
