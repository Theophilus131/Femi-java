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

    @Test
    void textCanDeserializeDate(){
        String json = "{\"name\":\"johh\",\"lastName\":\"Smoith\",\"age\":25}";

        Person person = JsonSerializer.deserialize(json);

        assertNotNull(person);
        assertEquals("johh", person.getName());
        assertEquals("Smoith", person.getLastName());
        assertEquals(25, person.getAge());

    }


}