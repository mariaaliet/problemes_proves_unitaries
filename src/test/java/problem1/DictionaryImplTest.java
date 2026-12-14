package problem1;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

public class DictionaryImplTest {

    @Test
    void new_dictionary_has_no_words() {
        Dictionary dictionary = new DictionaryImpl();
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }

    @Test
    void one_definition_is_returned() throws NotDefinedException {
        Dictionary dictionary = new DictionaryImpl();
        dictionary.defineWord("casa", "edifici per viure");
        assertEquals(Arrays.asList("edifici per viure"), dictionary.getDefinitions("casa"));
    }

    @Test
    void definitions_come_back_in_the_order_they_were_added() throws NotDefinedException {
        Dictionary dictionary = new DictionaryImpl();
        dictionary.defineWord("banc", "seient llarg");
        dictionary.defineWord("gat", "animal domèstic");
        dictionary.defineWord("banc", "entitat financera");
        assertEquals(Arrays.asList("seient llarg", "entitat financera"), dictionary.getDefinitions("banc"));
        assertEquals(Arrays.asList("animal domèstic"), dictionary.getDefinitions("gat"));
    }

    @Test
    void words_are_case_sensitive() {
        Dictionary dictionary = new DictionaryImpl();
        dictionary.defineWord("casa", "edifici per viure");
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("Casa"));
    }

    @Test
    void changing_the_returned_list_does_not_change_the_dictionary() throws NotDefinedException {
        Dictionary dictionary = new DictionaryImpl();
        dictionary.defineWord("casa", "edifici per viure");
        List<String> definitions = dictionary.getDefinitions("casa");
        definitions.clear();
        assertEquals(Arrays.asList("edifici per viure"), dictionary.getDefinitions("casa"));
    }

    @Test
    void empty_word_is_rejected() {
        Dictionary dictionary = new DictionaryImpl();
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("", "definició"));
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord(null, "definició"));
    }

    @Test
    void empty_definition_is_rejected_and_not_stored() {
        Dictionary dictionary = new DictionaryImpl();
        assertThrows(IllegalArgumentException.class, () -> dictionary.defineWord("casa", ""));
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }
}
