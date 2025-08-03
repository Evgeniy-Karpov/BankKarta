import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "Тимоти Шаламе",
            "Иван Иванов",
            "A B",
            "Max Mustermann" // ровно 19 символов (включая пробел)
    })
    void checkNameToEmboss_ValidNames_ReturnsTrue(String validName) {
        Account account = new Account(validName);
        assertTrue(account.checkNameToEmboss());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "ТимотейШевроле",    // нет пробела
            " Тимоти Шаламе",    // пробел в начале
            "Тимоти Шаламе ",    // пробел в конце
            " Т Ш ",             // пробелы в начале и конце
            "Тимоти  Шаламе",    // два пробела
            "ТШ",               // слишком короткое (2 символа)
            "ОченьдлинноеимяОченьдлиннаяфамилия", // 30 символов - слишком длинное
            "",                  // пустая строка
            " ",                 // только пробел

    })
    void checkNameToEmboss_InvalidNames_ReturnsFalse(String invalidName) {
        Account account = new Account(invalidName);
        assertFalse(account.checkNameToEmboss());
    }

    @Test
    void checkNameToEmboss_Exactly19Characters_ReturnsTrue() {
        String name = "Ааааааа Ббббббббббб"; // 19 символов (10 + 1 пробел + 8)
        Account account = new Account(name);
        assertTrue(account.checkNameToEmboss());
    }

    @Test
    void checkNameToEmboss_20Characters_ReturnsFalse() {
        String name = "Ааааааа Бббббббббббб"; // 20 символов (10 + 1 пробел + 9)
        Account account = new Account(name);
        assertFalse(account.checkNameToEmboss());
    }
}