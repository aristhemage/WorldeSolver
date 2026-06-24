import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class WordleDictionary {
    public WordleDictionary() {
    }

    public static List<String> getFiveLetterWords() throws IOException {
        return (List)Files.lines(Paths.get("src/words.txt")).collect(Collectors.toList());
    }
}
