import com.example.*;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.*;

@RunWith(MockitoJUnitRunner.class)
public class AlexLionTest {

    @Mock
    private Feline feline; // стаб-зависимость

    @Test
    public void AlexHasNoKittensTest() throws Exception {
        AlexLion alex = new AlexLion(feline);
        assertEquals("У Алекса не должно быть львят", 0, alex.getKittens());
    }

    @Test
    public void AlexFriendsTest() throws Exception {
        AlexLion alex = new AlexLion(feline);
        List<String> expectedFriends = Arrays.asList("Марти", "Глория", "Мелман");
        assertEquals("У Алекса должны быть друзья Марти, Глория и Мелман", expectedFriends, alex.getFriends());
    }

    @Test
    public void AlexPlaceOfLivingTest() throws Exception {
        AlexLion alex = new AlexLion(feline);
        assertEquals("Алекс должен жить в Нью-Йоркском зоопарке",
                "Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void AlexIsAlwaysMaleTest() throws Exception {
        AlexLion alex = new AlexLion(feline);
        assertTrue("Алекс всегда должен быть самцом с гривой", alex.doesHaveMane());
    }
}