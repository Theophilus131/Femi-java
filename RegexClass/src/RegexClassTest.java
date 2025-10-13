import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;



    class RegexClassTest {

        @Test
        void testThatPhoneNumberIsValidRegex() {
            //Arrange
            RegexClass regexClass = new RegexClass();
            String phoneNumber = "(090)-123-456";

            //Act
            boolean actual = true;
            boolean expected = regexClass.isValidPhoneNumber(phoneNumber);

            assertEquals(expected, actual);

        }

        @Test
        void testFunnyPhoneNumber(){
            RegexClass regexClass = new RegexClass();
            String phoneNumber = "  ";

            boolean actual = false;
            boolean expected = regexClass.isValidPhoneNumber(phoneNumber);
            assertEquals(expected, actual);
        }


  
}