# BÀI 3: KHẢO SÁT QUICKSORT (SHUFFLE vs NO SHUFFLE) VÀ SO SÁNH VỚI MERGESORT, INSERTION SORT

**Môn học:** Cấu trúc dữ liệu và Giải thuật (DSA)  
**Thư mục:** `Week5/`  
**Tác giả:** Tống Trung Kiên  
**Mã nguồn chương trình:** [`Bai3.java`](file:///c:/Users/admin/2627I_DSA_02_TongTrungKien/Week5/Bai3.java)

---

## 1. Yêu cầu bài toán

1. Cài đặt thuật toán **QuickSort (2-way partitioning của Sedgewick)** với 2 phiên bản:
   - **Phiên bản 1 (Có Shuffle):** Sử dụng `StdRandom.shuffle()` để xáo trộn ngẫu nhiên mảng trước khi sắp xếp theo chuẩn bài giảng.
   - **Phiên bản 2 (Không Shuffle):** Sắp xếp trực tiếp trên dữ liệu đầu vào và lấy phần tử đầu `a[lo]` làm pivot.
2. Cài đặt các thuật toán tham chiếu: **MergeSort** và **Insertion Sort**.
3. Đo thời gian thực thi của cả 4 thuật toán/phiên bản trên cùng bộ dữ liệu khảo sát:
   - **(1) File dữ liệu test:** `1Kints.txt`, `2Kints.txt`, `4Kints.txt`, `8Kints.txt`, `16Kints.txt`, `32Kints.txt` (Trung bình $\ge 3$ lần chạy).
   - **(2) Dữ liệu sinh ngẫu nhiên (Random):** Mảng các số nguyên ngẫu nhiên với $N \in \{1000, 2000, 4000, 8000, 16000, 32000, 64000\}$ (Trung bình $\ge 5$ lần chạy).
   - **(3) Dữ liệu đã sắp xếp xuôi (Sorted):** Mảng $0, 1, 2, \dots, N-1$ (Trung bình $\ge 3$ lần chạy).
   - **(4) Dữ liệu sắp xếp ngược (Reverse):** Mảng $N-1, N-2, \dots, 0$ (Trung bình $\ge 3$ lần chạy).
   - **(5) Dữ liệu toàn các giá trị bằng nhau (All Equal):** Mảng gồm $N$ phần tử bằng nhau (Trung bình $\ge 3$ lần chạy).
4. Phân tích vai trò cốt lõi của bước **Shuffle** trong QuickSort để giải thích tại sao QuickSort không shuffle bị suy biến $O(N^2)$ và tràn ngăn xếp (StackOverflow).

---

## 2. Kết quả khảo sát thực nghiệm & So sánh trực tiếp

> Đơn vị đo: miligiây (ms).

### 2.1. Loại 1: Dữ liệu từ File Test (`Week5/data/`) - Trung bình 3 lần chạy

| Tên File | Kích thước ($N$) | QuickSort (Shuffle) | QuickSort (No Shuffle) | MergeSort | Insertion Sort | Thuật toán nhanh nhất |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| `1Kints.txt` | 1,000 | 0.2003 ms | 0.1131 ms | 0.7272 ms | 2.8336 ms | **QuickSort (No Shuffle)** |
| `2Kints.txt` | 2,000 | 0.2105 ms | 0.1474 ms | 0.2159 ms | 4.6146 ms | **QuickSort (No Shuffle)** |
| `4Kints.txt` | 4,000 | 0.4112 ms | 0.2766 ms | 0.3748 ms | 2.1354 ms | **QuickSort (No Shuffle)** |
| `8Kints.txt` | 8,000 | 0.8134 ms | 0.5534 ms | 0.7248 ms | 7.8147 ms | **QuickSort (No Shuffle)** |
| `16Kints.txt` | 16,000 | 1.6148 ms | 1.1496 ms | 1.8552 ms | 30.7099 ms | **QuickSort (No Shuffle)** |
| `32Kints.txt` | 32,000 | 2.9138 ms | 2.5948 ms | 3.3517 ms | 126.5154 ms | **QuickSort (No Shuffle)** |

---

### 2.2. Loại 2: Dữ liệu Sinh Ngẫu Nhiên (Random) - Trung bình 5 lần chạy

| Kích thước ($N$) | QuickSort (Shuffle) | QuickSort (No Shuffle) | MergeSort | Insertion Sort | $T(2N)/T(N)$ QS Shuffle | Thuật toán nhanh nhất |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0699 ms | 0.0561 ms | 0.1022 ms | 0.1330 ms | - | **QuickSort (No Shuffle)** |
| 2,000 | 0.1686 ms | 0.1179 ms | 0.2810 ms | 0.5320 ms | 2.41x | **QuickSort (No Shuffle)** |
| 4,000 | 0.3422 ms | 0.2977 ms | 0.4033 ms | 2.2461 ms | 2.03x | **QuickSort (No Shuffle)** |
| 8,000 | 0.6604 ms | 0.5567 ms | 0.8121 ms | 7.8871 ms | 1.93x | **QuickSort (No Shuffle)** |
| 16,000 | 1.4044 ms | 1.1745 ms | 1.6874 ms | 31.5539 ms | 2.13x | **QuickSort (No Shuffle)** |
| 32,000 | 2.9152 ms | 2.5997 ms | 3.3496 ms | 126.6313 ms | 2.08x | **QuickSort (No Shuffle)** |
| 64,000 | 6.0385 ms | 5.2871 ms | 7.1071 ms | 508.9464 ms | 2.07x | **QuickSort (No Shuffle)** |

> **Nhận xét:**
> - Trên dữ liệu ngẫu nhiên, **QuickSort không Shuffle nhanh hơn QuickSort có Shuffle một chút** (khoảng 10-15%) vì không tốn thời gian gọi hàm `StdRandom.shuffle()`.
> - Cả hai phiên bản QuickSort đều nhanh hơn MergeSort (do QuickSort là in-place, tận dụng cache CPU tốt hơn và không tốn chi phí sao chép mảng phụ).
> - Insertion Sort chậm nhất do độ phức tạp $O(N^2)$.

---

### 2.3. Loại 3: Dữ liệu Đã Sắp Xếp Xuôi (Sorted) - Trung bình 3 lần chạy

| Kích thước ($N$) | QuickSort (Shuffle) | QuickSort (No Shuffle) | MergeSort | Insertion Sort | Thuật toán nhanh nhất |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0681 ms | 0.2856 ms | 0.0248 ms | 0.0007 ms | **Insertion Sort** |
| 2,000 | 0.1487 ms | 1.1214 ms | 0.0502 ms | 0.0013 ms | **Insertion Sort** |
| 4,000 | 0.3352 ms | 4.4361 ms | 0.1009 ms | 0.0024 ms | **Insertion Sort** |
| 8,000 | 0.6627 ms | 17.1113 ms | 0.1936 ms | 0.0044 ms | **Insertion Sort** |
| 16,000 | 1.3478 ms | **StackOverflow** | 0.4398 ms | 0.0084 ms | **Insertion Sort** |
| 32,000 | 2.9762 ms | **StackOverflow** | 0.9131 ms | 0.0189 ms | **Insertion Sort** |
| 64,000 | 6.1063 ms | **StackOverflow** | 1.8163 ms | 0.0340 ms | **Insertion Sort** |

> **Nhận xét đặc biệt quan trọng:**
> - **QuickSort (No Shuffle):** Khi mảng đã sắp xếp xuôi, phần tử `a[lo]` luôn là phần tử nhỏ nhất. Phân hoạch luôn chia mảng thành $0$ và $N-1$ phần tử $\rightarrow$ thời gian tăng gấp 4 lần khi $N$ tăng gấp 2 ($0.28 \to 1.12 \to 4.43 \to 17.11\text{ ms}$, biểu hiện $O(N^2)$ rõ rệt). Đến $N \ge 16,000$, độ sâu đệ quy đạt $N$ tầng dẫn đến **`StackOverflowError`**!
> - **QuickSort (Có Shuffle):** Nhờ bước Shuffle ban đầu, thứ tự tăng dần đã bị phá vỡ hoàn toàn $\rightarrow$ thuật toán vẫn giữ nguyên độ phức tạp $O(N \log N)$ và chạy trơn tru chỉ mất 6.1 ms tại $N = 64,000$, ngăn ngừa hoàn toàn nguy cơ tràn ngăn xếp.

---

### 2.4. Loại 4: Dữ liệu Sắp Xếp Ngược (Reverse) - Trung bình 3 lần chạy

| Kích thước ($N$) | QuickSort (Shuffle) | QuickSort (No Shuffle) | MergeSort | Insertion Sort | Thuật toán nhanh nhất |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0712 ms | 0.3373 ms | 0.0292 ms | 0.2465 ms | **MergeSort** |
| 2,000 | 0.1516 ms | 1.1539 ms | 0.0561 ms | 0.9712 ms | **MergeSort** |
| 4,000 | 0.3090 ms | 4.6793 ms | 0.1132 ms | 3.9486 ms | **MergeSort** |
| 8,000 | 0.6640 ms | 18.0902 ms | 0.2702 ms | 16.0439 ms | **MergeSort** |
| 16,000 | 1.4758 ms | **StackOverflow** | 0.4696 ms | 63.2938 ms | **MergeSort** |
| 32,000 | 2.9434 ms | **StackOverflow** | 0.9544 ms | 251.3355 ms | **MergeSort** |
| 64,000 | 6.3162 ms | **StackOverflow** | 1.9922 ms | 1027.9188 ms | **MergeSort** |

> **Nhận xét:** Tương tự trường hợp mảng xuôi, QuickSort không shuffle bị rơi vào Worst Case $O(N^2)$ và bị tràn ngăn xếp tại $N \ge 16,000$. Trong khi đó, QuickSort có shuffle vẫn duy trì $O(N \log N)$ an toàn.

---

### 2.5. Loại 5: Dữ liệu Toàn Giá Trị Bằng Nhau (All Equal) - Trung bình 3 lần chạy

| Kích thước ($N$) | QuickSort (Shuffle) | QuickSort (No Shuffle) | MergeSort | Insertion Sort | Thuật toán nhanh nhất |
| :--- | :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0222 ms | 0.0087 ms | 0.0273 ms | 0.0008 ms | **Insertion Sort** |
| 2,000 | 0.0495 ms | 0.0235 ms | 0.0541 ms | 0.0017 ms | **Insertion Sort** |
| 4,000 | 0.0878 ms | 0.0518 ms | 0.0954 ms | 0.0022 ms | **Insertion Sort** |
| 8,000 | 0.1824 ms | 0.0983 ms | 0.1818 ms | 0.0042 ms | **Insertion Sort** |
| 16,000 | 0.3733 ms | 0.1924 ms | 0.4161 ms | 0.0086 ms | **Insertion Sort** |
| 32,000 | 0.8151 ms | 0.4018 ms | 0.8080 ms | 0.0170 ms | **Insertion Sort** |
| 64,000 | 1.6493 ms | 0.7820 ms | 1.7865 ms | 0.0349 ms | **Insertion Sort** |

> **Nhận xét:** Với phân hoạch 2-way của Sedgewick (`a[++i] < v` và `v < a[--j]`), khi gặp các phần tử bằng nhau, cả hai con trỏ đều dừng lại và hoán đổi. Nhờ vậy, pivot được đưa về chính giữa mảng, phân hoạch luôn cân bằng $N/2$ và $N/2$, giúp QuickSort đạt $O(N \log N)$ mà không bị suy biến.

---

## 3. Tổng kết & So sánh Toàn diện 4 Thuật toán

| Tiêu chí | QuickSort (Có Shuffle) | QuickSort (Không Shuffle) | MergeSort | Insertion Sort |
| :--- | :--- | :--- | :--- | :--- |
| **Best Case** | $O(N \log N)$ | $O(N \log N)$ | $\Theta(N \log N)$ | $O(N)$ |
| **Average Case** | $\sim 1.39 N \ln N$ | $\sim 1.39 N \ln N$ | $\sim N \log_2 N$ | $O(N^2)$ |
| **Worst Case** | $\sim 1.39 N \ln N$ *(xác suất gặp $O(N^2)$ là $1/N!$)* | $O(N^2)$ *(mảng xuôi/ngược)* | $\Theta(N \log N)$ | $O(N^2)$ |
| **Bộ nhớ phụ (Space)** | $O(\log N)$ (call stack) | $O(N)$ khi suy biến | $O(N)$ (`aux` array) | $O(1)$ |
| **Tính ổn định (Stable)** | Không | Không | **Có (Stable)** | **Có (Stable)** |
| **Tràn ngăn xếp?** | **Không bao giờ** | **Có** (với $N \ge 16,000$) | Không bao giờ | Không bao giờ |

### Ý nghĩa thực tiễn cốt lõi từ thực nghiệm:
1. **Tại sao bài giảng yêu cầu Shuffle trước QuickSort?**  
   Thực nghiệm trên đã chứng minh: Nếu không có Shuffle, chỉ cần gặp mảng đã sắp xếp xuôi hoặc ngược, QuickSort lập tức suy biến thành $O(N^2)$ và gây ra `StackOverflowError` chết chương trình khi dữ liệu đủ lớn ($N \ge 16,000$). Bước Shuffle với chi phí rất nhỏ $O(N)$ là **"lá chắn bảo vệ"** giúp QuickSort luôn đảm bảo thời gian chạy $O(N \log N)$ trên mọi loại dữ liệu.
2. **QuickSort vs MergeSort:**  
   Trên dữ liệu ngẫu nhiên, QuickSort chạy nhanh hơn MergeSort nhờ hoạt động In-place, không tốn chi phí cấp phát và sao chép mảng phụ $O(N)$.
3. **Khi nào dùng Insertion Sort?**  
   Với mảng đã sắp xếp sẵn hoặc mảng kích thước nhỏ ($N \le 16$), Insertion Sort vượt trội hơn mọi thuật toán nhờ sự tối giản ($O(N)$).
