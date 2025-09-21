package ru.netology;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StatServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    void shouldReturnMinSalesInYear() {
        StatsService service = new StatsService();
        int expected = 9;

        int actual = service.minSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnSumSales() {
        StatsService service = new StatsService();
        long expected = 180;

        long actual = service.sumSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnAverageSumSales() {
        StatsService service = new StatsService();
        long expected = 15;

        long actual = service.averageSumSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnMaxSalesInYear() {
        StatsService service = new StatsService();
        int expected = 8;

        int actual = service.maxSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnCountOfMonthsWithMinSales() {
        StatsService service = new StatsService();
        int expected = 5;

        int actual = service.monthWithMinSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    void shouldReturnCountOfMonthsWithMaxSales() {
        StatsService service = new StatsService();
        int expected = 5;

        int actual = service.monthWithMaxSales(sales);

        assertEquals(expected, actual);
    }
}
