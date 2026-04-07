package testSeriesPrograms;

class DataProcessor {
    static int valueA = 3;
    int valueB = 7;

    void processData() {
        valueA += 2;
        valueB += 3;
        DataProcessor dp = new DataProcessor();
        dp.valueA += 1;
        dp.valueB += 2;
        DataProcessor.valueA += 3;
    }

    public static void main(String[] args) {
        DataProcessor dp = new DataProcessor();
        dp.processData();
        System.out.println(dp.valueA);
        System.out.println(valueA);
        System.out.println(DataProcessor.valueA);
        System.out.println(dp.valueB);
    }
}