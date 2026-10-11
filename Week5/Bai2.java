package Week5;

import edu.princeton.cs.algs4.In;
import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import java.io.File;
import java.util.Arrays;

/**
 * Bài 2 - Khảo sát thuật toán MergeSort và so sánh với Insertion Sort
 * Môn học: Cấu trúc dữ liệu & Giải thuật
 * Tác giả: Tống Trung Kiên
 */
public class Bai2 {

    /**
     * Trộn hai nửa mảng con đã sắp xếp a[lo..mid] và a[mid+1..hi] sử dụng mảng phụ aux.
     */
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

    /**
     * Đệ quy chia đôi mảng và sắp xếp (Top-Down MergeSort).
     */
    private static void mergeSort(int[] a, int[] aux, int lo, int hi) {
        if (hi <= lo) return;
        int mid = lo + (hi - lo) / 2;
        mergeSort(a, aux, lo, mid);
        mergeSort(a, aux, mid + 1, hi);
        merge(a, aux, lo, mid, hi);
    }

    /**
     * Thuật toán sắp xếp trộn MergeSort.
     */
    public static void mergeSort(int[] a) {
        int[] aux = new int[a.length];
        mergeSort(a, aux, 0, a.length - 1);
    }

    /**
     * Thuật toán sắp xếp chèn (Insertion Sort).
     */
    public static void insertionSort(int[] a) {
        int n = a.length;
        for (int i = 1; i < n; i++) {
            for (int j = i; j > 0 && a[j] < a[j - 1]; j--) {
                int temp = a[j];
                a[j] = a[j - 1];
                a[j - 1] = temp;
            }
        }
    }

    public static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) return false;
        }
        return true;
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

    public static void main(String[] args) {
        StdOut.println("=========================================================================================");
        StdOut.println("                 KHẢO SÁT MERGESORT VÀ SO SÁNH VỚI INSERTION SORT                        ");
        StdOut.println("=========================================================================================");

        // Warmup JVM
        StdOut.print("Đang khởi động (Warmup JVM)... ");
        for (int i = 0; i < 5; i++) {
            int[] test = generateRandomArray(2000);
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
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.println("1. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU FILE TEST (Trung bình 3 lần)");
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.printf("%-15s %-8s %-20s %-20s %-15s\n", "File", "N", "MergeSort (ms)", "Insertion (ms)", "Nhanh hơn");
        for (String file : fileNames) {
            try {
                int[] a = readFromFile(file);
                int n = a.length;
                double sumMerge = 0, sumIns = 0;
                int runs = 3;
                for (int r = 0; r < runs; r++) {
                    sumMerge += timeMergeSort(a);
                    sumIns += timeInsertionSort(a);
                }
                double avgMerge = sumMerge / runs;
                double avgIns = sumIns / runs;
                String winner = (avgMerge < avgIns) 
                    ? String.format("MergeSort (%.2fx)", avgIns / avgMerge) 
                    : String.format("Insertion (%.2fx)", avgMerge / avgIns);
                StdOut.printf("%-15s %-8d %-20.4f %-20.4f %-15s\n", file.substring(file.lastIndexOf('/') + 1), n, avgMerge, avgIns, winner);
            } catch (Exception e) {
                StdOut.printf("%-15s Lỗi: %s\n", file, e.getMessage());
            }
        }
        StdOut.println();

        // --- 2. DỮ LIỆU NGẪU NHIÊN ---
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.println("2. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU NGẪU NHIÊN (RANDOM) [Trung bình 5 lần]");
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.printf("%-10s %-20s %-20s %-18s %-15s\n", "N", "MergeSort (ms)", "Insertion (ms)", "T(2N)/T(N) Merge", "Nhanh hơn");
        double prevMergeRandom = 0;
        for (int n : sizes) {
            double sumMerge = 0, sumIns = 0;
            int runs = 5;
            for (int r = 0; r < runs; r++) {
                int[] a = generateRandomArray(n);
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;
            String ratioMerge = (prevMergeRandom > 0) ? String.format("%.2fx", avgMerge / prevMergeRandom) : "-";
            String winner = (avgMerge < avgIns) 
                ? String.format("MergeSort (%.2fx)", avgIns / avgMerge) 
                : String.format("Insertion (%.2fx)", avgMerge / avgIns);
            StdOut.printf("%-10d %-20.4f %-20.4f %-18s %-15s\n", n, avgMerge, avgIns, ratioMerge, winner);
            prevMergeRandom = avgMerge;
        }
        StdOut.println();

        // --- 3. DỮ LIỆU ĐÃ SẮP XẾP XUÔI ---
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.println("3. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU ĐÃ SẮP XẾP XUÔI (BEST CASE CỦA INSERTION) [Trung bình 3 lần]");
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.printf("%-10s %-20s %-20s %-18s %-15s\n", "N", "MergeSort (ms)", "Insertion (ms)", "T(2N)/T(N) Merge", "Nhanh hơn");
        double prevMergeSorted = 0;
        for (int n : sizes) {
            int[] a = generateSortedArray(n);
            double sumMerge = 0, sumIns = 0;
            int runs = 3;
            for (int r = 0; r < runs; r++) {
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;
            String ratioMerge = (prevMergeSorted > 0) ? String.format("%.2fx", avgMerge / prevMergeSorted) : "-";
            String winner = (avgMerge < avgIns) 
                ? String.format("MergeSort (%.2fx)", avgIns / avgMerge) 
                : String.format("Insertion (%.2fx)", avgMerge / avgIns);
            StdOut.printf("%-10d %-20.4f %-20.4f %-18s %-15s\n", n, avgMerge, avgIns, ratioMerge, winner);
            prevMergeSorted = avgMerge;
        }
        StdOut.println();

        // --- 4. DỮ LIỆU SẮP XẾP NGƯỢC ---
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.println("4. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU SẮP XẾP NGƯỢC (WORST CASE CỦA INSERTION) [Trung bình 3 lần]");
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.printf("%-10s %-20s %-20s %-18s %-15s\n", "N", "MergeSort (ms)", "Insertion (ms)", "T(2N)/T(N) Merge", "Nhanh hơn");
        double prevMergeReverse = 0;
        for (int n : sizes) {
            int[] a = generateReverseArray(n);
            double sumMerge = 0, sumIns = 0;
            int runs = 3;
            for (int r = 0; r < runs; r++) {
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;
            String ratioMerge = (prevMergeReverse > 0) ? String.format("%.2fx", avgMerge / prevMergeReverse) : "-";
            String winner = (avgMerge < avgIns) 
                ? String.format("MergeSort (%.2fx)", avgIns / avgMerge) 
                : String.format("Insertion (%.2fx)", avgMerge / avgIns);
            StdOut.printf("%-10d %-20.4f %-20.4f %-18s %-15s\n", n, avgMerge, avgIns, ratioMerge, winner);
            prevMergeReverse = avgMerge;
        }
        StdOut.println();

        // --- 5. DỮ LIỆU TOÀN GIÁ TRỊ BẰNG NHAU ---
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.println("5. KHẢO SÁT & SO SÁNH TRÊN DỮ LIỆU TOÀN GIÁ TRỊ BẰNG NHAU (ALL EQUAL) [Trung bình 3 lần]");
        StdOut.println("-----------------------------------------------------------------------------------------");
        StdOut.printf("%-10s %-20s %-20s %-18s %-15s\n", "N", "MergeSort (ms)", "Insertion (ms)", "T(2N)/T(N) Merge", "Nhanh hơn");
        double prevMergeEqual = 0;
        for (int n : sizes) {
            int[] a = generateEqualArray(n);
            double sumMerge = 0, sumIns = 0;
            int runs = 3;
            for (int r = 0; r < runs; r++) {
                sumMerge += timeMergeSort(a);
                sumIns += timeInsertionSort(a);
            }
            double avgMerge = sumMerge / runs;
            double avgIns = sumIns / runs;
            String ratioMerge = (prevMergeEqual > 0) ? String.format("%.2fx", avgMerge / prevMergeEqual) : "-";
            String winner = (avgMerge < avgIns) 
                ? String.format("MergeSort (%.2fx)", avgIns / avgMerge) 
                : String.format("Insertion (%.2fx)", avgMerge / avgIns);
            StdOut.printf("%-10d %-20.4f %-20.4f %-18s %-15s\n", n, avgMerge, avgIns, ratioMerge, winner);
            prevMergeEqual = avgMerge;
        }
        StdOut.println();
    }
}
