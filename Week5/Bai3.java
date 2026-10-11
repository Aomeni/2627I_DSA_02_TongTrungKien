package Week5;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import java.io.File;
import java.util.Arrays;

/**
 * Bài 3 - Khảo sát QuickSort (có shuffle vs không shuffle) và so sánh với MergeSort, Insertion Sort
 * Môn học: Cấu trúc dữ liệu & Giải thuật
 * Tác giả: Tống Trung Kiên
 */
public class Bai3 {

    // -------------------------------------------------------------
    // 1. THUẬT TOÁN QUICKSORT
    // -------------------------------------------------------------

    private static void exch(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /**
     * Phân hoạch mảng a[lo..hi] theo 2 chiều (Sedgewick partition) với pivot v = a[lo].
     */
    private static int partition(int[] a, int lo, int hi) {
        int i = lo;
        int j = hi + 1;
        int v = a[lo];

        while (true) {
            while (a[++i] < v) {
                if (i == hi) break;
            }
            while (v < a[--j]) {
                if (j == lo) break;
            }
            if (i >= j) break;
            exch(a, i, j);
        }
        exch(a, lo, j);
        return j;
    }

    private static void quickSortHelper(int[] a, int lo, int hi) {
        if (hi <= lo) return;
        int j = partition(a, lo, hi);
        quickSortHelper(a, lo, j - 1);
        quickSortHelper(a, j + 1, hi);
    }

    /**
     * Phiên bản 1: QuickSort CÓ SHUFFLE ngẫu nhiên trước khi sắp xếp (chuẩn bài giảng).
     */
    public static void quickSortWithShuffle(int[] a) {
        StdRandom.shuffle(a);
        quickSortHelper(a, 0, a.length - 1);
    }

    /**
     * Phiên bản 2: QuickSort KHÔNG SHUFFLE (dùng trực tiếp thứ tự đầu vào).
     */
    public static void quickSortNoShuffle(int[] a) {
        quickSortHelper(a, 0, a.length - 1);
    }

    // -------------------------------------------------------------
    // 2. THUẬT TOÁN MERGESORT
    // -------------------------------------------------------------

    private static void merge(int[] a, int[] aux, int lo, int mid, int hi) {
        for (int k = lo; k <= hi; k++) {
            aux[k] = a[k];
        }
        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid)                   a[k] = aux[j++];
            else if (j > hi)              a[k] = aux[i++];
            else if (aux[j] < aux[i])     a[k] = aux[j++];
            else                          a[k] = aux[i++];
        }
    }

    private static void mergeSort(int[] a, int[] aux, int lo, int hi) {
        if (hi <= lo) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, aux, lo, mid);
        mergeSort(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
    }

    public static void mergeSort(int[] a) {
        int[] aux = new int[a.length];
        mergeSort(a, aux, 0, a.length - 1);
    }

    // -------------------------------------------------------------
    // 3. THUẬT TOÁN INSERTION SORT
    // -------------------------------------------------------------

    public static void insertionSort(int[] a) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            for (int j = i; j > 0 && a[j] < a[j - 1]; j--) {
                exch(a, j, j - 1);
            }
        }
    }

    // -------------------------------------------------------------
    // 4. KIỂM TRA & ĐO THỜI GIAN THỰC THI
    // -------------------------------------------------------------

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) return false;
        }
        return true;
    }

    public static double timeQuickSortShuffle(int[] a) {
        int[] copy = a.clone();
        long start = System.nanoTime();
        quickSortWithShuffle(copy);
        long end = System.nanoTime();
        if (!isSorted(copy)) throw new RuntimeException("QuickSort Shuffle bị lỗi!");
        return (end - start) / 1_000_000.0;
    }

    public static double timeQuickSortNoShuffle(int[] a) {
        int[] copy = a.clone();
        long start = System.nanoTime();
        try {
            quickSortNoShuffle(copy);
            long end = System.nanoTime();
            if (!isSorted(copy)) throw new RuntimeException("QuickSort No Shuffle bị lỗi!");
            return (end - start) / 1_000_000.0;
        } catch (StackOverflowError e) {
            return -1.0; // Biểu thị StackOverflow do độ sâu đệ quy O(N) khi gặp Worst Case
        }
    }

    public static double timeMergeSort(int[] a) {
        int[] copy = a.clone();
        long start = System.nanoTime();
        mergeSort(copy);
        long end = System.nanoTime();
        if (!isSorted(copy)) throw new RuntimeException("MergeSort bị lỗi!");
        return (end - start) / 1_000_000.0;
    }

    public static double timeInsertionSort(int[] a) {
        int[] copy = a.clone();
        long start = System.nanoTime();
        insertionSort(copy);
        long end = System.nanoTime();
        if (!isSorted(copy)) throw new RuntimeException("Insertion Sort bị lỗi!");
        return (end - start) / 1_000_000.0;
    }

    // -------------------------------------------------------------
    // 5. SINH DỮ LIỆU & ĐỌC FILE
    // -------------------------------------------------------------

    public static int[] generateRandomArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = StdRandom.uniformInt(-1000000, 1000000);
        }
        return a;
    }

    public static int[] generateSortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }

    public static int[] generateReverseArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;
        return a;
    }

    public static int[] generateEqualArray(int n) {
        int[] a = new int[n];
        Arrays.fill(a, 42);
        return a;
    }

    public static int[] readFromFile(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            file = new File("Week5/" + filename);
        }
        if (!file.exists()) {
            file = new File("Week5/data/" + filename);
        }
        In in = new In(file.getAbsolutePath());
        return in.readAllInts();
    }

    private static String formatTime(double ms) {
        if (ms < 0) return "StackOverflow";
        return String.format("%.4f", ms);
    }

    private static String findFastest(double qsShuf, double qsNoShuf, double merge, double ins) {
        double min = qsShuf;
        String name = "QS(Shuffle)";

        if (qsNoShuf > 0 && qsNoShuf < min) {
            min = qsNoShuf;
            name = "QS(NoShuf)";
        }
        if (merge < min) {
            min = merge;
            name = "MergeSort";
        }
        if (ins < min) {
            min = ins;
            name = "Insertion";
        }
        return name;
    }

    // -------------------------------------------------------------
    // 6. MAIN CHƯƠNG TRÌNH KHẢO SÁT
    // -------------------------------------------------------------

    public static void main(String[] args) {
        StdOut.println("=========================================================================================================");
        StdOut.println("           KHẢO SÁT QUICKSORT (SHUFFLE vs NO SHUFFLE) VÀ SO SÁNH MERGESORT, INSERTION SORT               ");
        StdOut.println("=========================================================================================================");

        // Warmup JVM
        StdOut.print("Đang khởi động (Warmup JVM)... ");
        for (int i = 0; i < 5; i++) {
            int[] test = generateRandomArray(2000);
            quickSortWithShuffle(test);
            quickSortNoShuffle(test);
            mergeSort(test);
            insertionSort(test);
        }
        StdOut.println("Hoàn thành!\n");

        int[] sizes = {1000, 2000, 4000, 8000, 16000, 32000, 64000};
        String[] fileNames = {
            "Week5/data/1Kints.txt",
            "Week5/data/2Kints.txt",
            "Week5/data/4Kints.txt",
            "Week5/data/8Kints.txt",
            "Week5/data/16Kints.txt",
            "Week5/data/32Kints.txt"
        };

        // --- 1. DỮ LIỆU FILE TEST ---
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.println("1. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU FILE TEST (Trung bình 3 lần)");
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.printf("%-13s %-7s %-16s %-16s %-16s %-16s %-15s\n", 
            "File", "N", "QS(Shuffle) ms", "QS(NoShuf) ms", "MergeSort ms", "Insertion ms", "Nhanh nhất");
        for (String file : fileNames) {
            try {
                int[] a = readFromFile(file);
                int n = a.length;
                double sumShuf = 0, sumNoShuf = 0, sumMerge = 0, sumIns = 0;
                int runs = 3;
                boolean noShufFail = false;

                for (int r = 0; r < runs; r++) {
                    sumShuf += timeQuickSortShuffle(a);
                    double tNoShuf = timeQuickSortNoShuffle(a);
                    if (tNoShuf < 0) noShufFail = true;
                    else sumNoShuf += tNoShuf;
                    sumMerge += timeMergeSort(a);
                    sumIns += timeInsertionSort(a);
                }

                double avgShuf = sumShuf / runs;
                double avgNoShuf = noShufFail ? -1.0 : (sumNoShuf / runs);
                double avgMerge = sumMerge / runs;
                double avgIns = sumIns / runs;

                String fastest = findFastest(avgShuf, avgNoShuf, avgMerge, avgIns);
                StdOut.printf("%-13s %-7d %-16s %-16s %-16s %-16s %-15s\n",
                    file.substring(file.lastIndexOf('/') + 1), n,
                    formatTime(avgShuf), formatTime(avgNoShuf), formatTime(avgMerge), formatTime(avgIns), fastest);
            } catch (Exception e) {
                StdOut.printf("%-13s Lỗi: %s\n", file, e.getMessage());
            }
        }
        StdOut.println();

        // --- 2. DỮ LIỆU NGẪU NHIÊN ---
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.println("2. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU NGẪU NHIÊN (RANDOM) [Trung bình 5 lần]");
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.printf("%-8s %-16s %-16s %-16s %-16s %-14s %-15s\n", 
            "N", "QS(Shuffle) ms", "QS(NoShuf) ms", "MergeSort ms", "Insertion ms", "T(2N)/T(N) QS", "Nhanh nhất");
        double prevShufRandom = 0;
        for (int n : sizes) {
            double sumShuf = 0, sumNoShuf = 0, sumMerge = 0, sumIns = 0;
            int runs = 5;
            for (int r = 0; r < runs; r++) {
                int[] a = generateRandomArray(n);
                sumShuf += timeQuickSortShuffle(a);
                sumNoShuf += timeQuickSortNoShuffle(a);
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }
            double avgShuf = sumShuf / runs;
            double avgNoShuf = sumNoShuf / runs;
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;

            String ratioShuf = (prevShufRandom > 0) ? String.format("%.2fx", avgShuf / prevShufRandom) : "-";
            String fastest = findFastest(avgShuf, avgNoShuf, avgMerge, avgIns);
            StdOut.printf("%-8d %-16s %-16s %-16s %-16s %-14s %-15s\n",
                n, formatTime(avgShuf), formatTime(avgNoShuf), formatTime(avgMerge), formatTime(avgIns), ratioShuf, fastest);
            prevShufRandom = avgShuf;
        }
        StdOut.println();

        // --- 3. DỮ LIỆU ĐÃ SẮP XẾP XUÔI ---
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.println("3. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU ĐÃ SẮP XẾP XUÔI (SORTED) [Trung bình 3 lần]");
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.printf("%-8s %-16s %-16s %-16s %-16s %-15s\n", 
            "N", "QS(Shuffle) ms", "QS(NoShuf) ms", "MergeSort ms", "Insertion ms", "Nhanh nhất");
        for (int n : sizes) {
            int[] a = generateSortedArray(n);
            double sumShuf = 0, sumNoShuf = 0, sumMerge = 0, sumIns = 0;
            int runs = 3;
            boolean noShufFail = false;

            for (int r = 0; r < runs; r++) {
                sumShuf += timeQuickSortShuffle(a);
                double tNoShuf = (n > 8000) ? -1.0 : timeQuickSortNoShuffle(a); // Tránh tràn stack với N lớn
                if (tNoShuf < 0) noShufFail = true;
                else sumNoShuf += tNoShuf;
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }

            double avgShuf = sumShuf / runs;
            double avgNoShuf = noShufFail ? -1.0 : (sumNoShuf / runs);
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;

            String fastest = findFastest(avgShuf, avgNoShuf, avgMerge, avgIns);
            StdOut.printf("%-8d %-16s %-16s %-16s %-16s %-15s\n",
                n, formatTime(avgShuf), formatTime(avgNoShuf), formatTime(avgMerge), formatTime(avgIns), fastest);
        }
        StdOut.println();

        // --- 4. DỮ LIỆU SẮP XẾP NGƯỢC ---
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.println("4. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU SẮP XẾP NGƯỢC (REVERSE) [Trung bình 3 lần]");
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.printf("%-8s %-16s %-16s %-16s %-16s %-15s\n", 
            "N", "QS(Shuffle) ms", "QS(NoShuf) ms", "MergeSort ms", "Insertion ms", "Nhanh nhất");
        for (int n : sizes) {
            int[] a = generateReverseArray(n);
            double sumShuf = 0, sumNoShuf = 0, sumMerge = 0, sumIns = 0;
            int runs = 3;
            boolean noShufFail = false;

            for (int r = 0; r < runs; r++) {
                sumShuf += timeQuickSortShuffle(a);
                double tNoShuf = (n > 8000) ? -1.0 : timeQuickSortNoShuffle(a);
                if (tNoShuf < 0) noShufFail = true;
                else sumNoShuf += tNoShuf;
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }

            double avgShuf = sumShuf / runs;
            double avgNoShuf = noShufFail ? -1.0 : (sumNoShuf / runs);
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;

            String fastest = findFastest(avgShuf, avgNoShuf, avgMerge, avgIns);
            StdOut.printf("%-8d %-16s %-16s %-16s %-16s %-15s\n",
                n, formatTime(avgShuf), formatTime(avgNoShuf), formatTime(avgMerge), formatTime(avgIns), fastest);
        }
        StdOut.println();

        // --- 5. DỮ LIỆU TOÀN GIÁ TRỊ BẰNG NHAU ---
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.println("5. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU TOÀN GIÁ TRỊ BẰNG NHAU (ALL EQUAL) [Trung bình 3 lần]");
        StdOut.println("---------------------------------------------------------------------------------------------------------");
        StdOut.printf("%-8s %-16s %-16s %-16s %-16s %-15s\n", 
            "N", "QS(Shuffle) ms", "QS(NoShuf) ms", "MergeSort ms", "Insertion ms", "Nhanh nhất");
        for (int n : sizes) {
            int[] a = generateEqualArray(n);
            double sumShuf = 0, sumNoShuf = 0, sumMerge = 0, sumIns = 0;
            int runs = 3;

            for (int r = 0; r < runs; r++) {
                sumShuf += timeQuickSortShuffle(a);
                sumNoShuf += timeQuickSortNoShuffle(a);
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }

            double avgShuf = sumShuf / runs;
            double avgNoShuf = sumNoShuf / runs;
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;

            String fastest = findFastest(avgShuf, avgNoShuf, avgMerge, avgIns);
            StdOut.printf("%-8d %-16s %-16s %-16s %-16s %-15s\n",
                n, formatTime(avgShuf), formatTime(avgNoShuf), formatTime(avgMerge), formatTime(avgIns), fastest);
        }
        StdOut.println();
    }
}
