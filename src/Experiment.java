public class Experiment {
    Sorter sorter = new Sorter();
    Searcher searcher = new Searcher();
    public long measureSortTime(int[] arr, String type) {
        long start = System.nanoTime();
        if (type.equals("basic")) {
            sorter.basicSort(arr);
        } else {
            sorter.advancedSort(arr);
        }
        long end = System.nanoTime();
        return end - start;
    }
    public long measureSearchTime(int[] arr, int target) {
        long start = System.nanoTime();
        searcher.search(arr, target);
        long end = System.nanoTime();
        return end - start;
    }
    public void runAllExperiments() {
        int[] sizes = {15, 150, 1500};
        for (int size : sizes) {
            System.out.println("Array size: " + size);
            int[] arr = sorter.generateRandomArray(size);
            int[] arrCopy1 = arr.clone();
            int[] arrCopy2 = arr.clone();
            long basicTime = measureSortTime(arrCopy1, "basic");
            long advancedTime = measureSortTime(arrCopy2, "advanced");
            sorter.advancedSort(arrCopy2);
            int target = arrCopy2[size / 2];
            long searchTime = measureSearchTime(arrCopy2, target);

            System.out.println("Selection Sort time: " + basicTime);
            System.out.println("Merge Sort time: " + advancedTime);
            System.out.println("Binary Search time: " + searchTime);
        }
    }
}
