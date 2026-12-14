package problem1;

import java.util.ArrayList;
import java.util.List;

public class DictionaryImpl implements Dictionary {

    // dues llistes paral·leles: la definició de la posició i és de la paraula de la posició i
    private final List<String> words = new ArrayList<>();
    private final List<String> definitions = new ArrayList<>();

    @Override
    public void defineWord(String word, String definition) {
        if (word == null || word.isEmpty() || definition == null || definition.isEmpty()) {
            throw new IllegalArgumentException("La paraula i la definició no poden ser buides");
        }
        words.add(word);
        definitions.add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < words.size(); i++) {
            if (words.get(i).equals(word)) {
                result.add(definitions.get(i));
            }
        }
        if (result.isEmpty()) {
            throw new NotDefinedException("No incluida en diccionario");
        }
        return result;
    }
}
