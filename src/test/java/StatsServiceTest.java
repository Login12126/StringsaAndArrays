import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.stats.StatsService;

public class StatsServiceTest {
    @Test
    public void minSales() {
        StatsService service = new StatsService();
        long[] minSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 9;
        long actual = service.minSales(minSales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void maxSales() {
        StatsService service = new StatsService();
        long[] maxSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 8;
        long actual = service.maxSales(maxSales);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void allSales() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18;
        long actual = service.allSales(amount);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void avgSales() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = (8 + 15 + 13 + 15 + 17 + 20 + 19 + 20 + 7 + 14 + 14 + 18) / 12;  // Можно ли упростить?
        long actual = service.avgSales(amount);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void lessThanAvg() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 5;
        long actual = service.lessThanAvg(amount);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void greaterThanAvg() {
        StatsService service = new StatsService();
        long[] amount = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};
        long expected = 5;
        long actual = service.greaterThanAvg(amount);
        Assertions.assertEquals(expected, actual);
    }
}