import com.example.Cat;
import com.example.Feline;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;
import org.assertj.core.api.SoftAssertions;
import org.junit.Assert;

import java.util.List;

import static org.mockito.Mockito.*;

public class CatTest {

    private Cat cat;
    private Feline mockFeline;

    @Before
    public void setUp() {
        mockFeline = Mockito.mock(Feline.class);
        cat = new Cat(mockFeline);
    }

    @Test
    public void getSoundTest() {
        Cat cat = new Cat(mockFeline);
        String expected = "Мяу";
        Assert.assertEquals(expected,cat.getSound());
    }

    @Test
    public void GetFoodTest() throws Exception {
        Cat cat = new Cat(mockFeline);
        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        Mockito.when(cat.getFood()).thenReturn(List.of("Животные", "Птицы", "Рыба"));
        Assert.assertEquals(expected, cat.getFood());
    }
}
