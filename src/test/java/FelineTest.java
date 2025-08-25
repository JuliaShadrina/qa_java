import com.example.Feline;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class FelineTest {

    private Feline feline;

    @Before
    public void setUp() {
        feline = new Feline(); // Используем реальный экземпляр Feline
    }

    @Test
    public void getFamilyTest() {
        String family = feline.getFamily();
        assertEquals("Кошачьи", family); // Проверяем, что возвращается правильная семья
    }

    @Test
    public void getKittensTest() {
        int kittens = feline.getKittens();
        assertEquals(1, kittens); // Проверяем, что по умолчанию возвращается 1
    }

    @Test
    public void getKittensWithCountTest() {
        int count = 3;
        int kittensCount = feline.getKittens(count);
        assertEquals(count, kittensCount); // Проверяем, что возвращается переданное количество
    }

    @Test
    public void eatMeatTest() throws Exception {
        // Проверяем, что метод eatMeat возвращает ожидаемые значения
        List<String> food = feline.eatMeat();
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expectedFood, food); // Сравниваем два списка
    }
}