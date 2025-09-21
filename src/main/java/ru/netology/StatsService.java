package ru.netology;

public class StatsService {

    // метод считает сумму всех продаж
    public long sumSales(long[] sales) {

        long sum = 0;

        for (long sale : sales) {
        sum += sale;
        }
        return sum;
      }

      // метод считает среднюю сумму продаж в месяц
      public long averageSumSales(long[] sales) {

        long sum = 0;
        long averageSum = 0;
        
        for (long sale : sales) {
        sum += sale;
        }
        averageSum = sum / sales.length;
        return averageSum;
      }
 
    // метод считает номер месяца, в котором был был пик продаж (осуществлены продажи на максимальную сумму)
      public int maxSales(long[] sales) {
        int maxMonth = 0;
        int month = 0; // переменная для индекса рассматриваемого месяца в массиве
        for (long sale : sales) {
        
          if (sale >= sales[maxMonth]) {
            maxMonth = month;
          }
          month = month + 1; // следующий рассматриваемый месяц имеет номер на 1 больше
        }
        return maxMonth + 1;
      }

      // метод считает номер месяца, в котором был минимум продаж (осуществлены продажи на минимальную сумму)
      public int minSales(long[] sales) {
        int minMonth = 0;
        int month = 0; // переменная для индекса рассматриваемого месяца в массиве
        for (long sale : sales) {
          // sales[minMonth] - продажи в месяце minMonth
          // sale - продажи в рассматриваемом месяце
          if (sale <= sales[minMonth]) {
            minMonth = month;
          }
          month = month + 1; // следующий рассматриваемый месяц имеет номер на 1 больше
        }
        return minMonth + 1;
      }

      // метод считает кол-во месяцев, в которых продажи были ниже среднего
      public int monthWithMinSales(long[] sales) {
        long averageSum = averageSumSales(sales);
        int count = 0;

        for(int i = 0; i < sales.length; i++) {
            if(sales[i] < averageSum) {
                count++;
            }
        }
        return count;
      }

      // метод считает кол-во месяцев, в которых продажи были выше среднего
      public int monthWithMaxSales(long[] sales) {
        long averageSum = averageSumSales(sales);
        int count = 0;

        for(int i = 0; i < sales.length; i++) {
            if(sales[i] > averageSum) {
                count++;
            }
        }
        return count;
      }
}
