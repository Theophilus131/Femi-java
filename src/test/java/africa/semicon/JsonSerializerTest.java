package africa.semicon;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JsonSerializerTest {

    @Test
    void textCanSerializeDate(){

        Person person = new Person();

        person.setName("johh");
        person.setLastName("Smoith");
        person.setAge(25);

        String json = JsonSerializer.serialize(person);

        String exepected = "{\"name\":\"johh\",\"lastName\":\"Smoith\",\"age\":25}";

        assertEquals(exepected, json);
    }



}