# BÀI 2: KHẢO SÁT MERGESORT VÀ SO SÁNH VỚI INSERTION SORT

**Môn học:** Cấu trúc dữ liệu và Giải thuật (DSA)  
**Thư mục:** `Week5/`  
**Tác giả:** Tống Trung Kiên  
**Mã nguồn chương trình:** [`Bai2.java`](file:///c:/Users/admin/2627I_DSA_02_TongTrungKien/Week5/Bai2.java)

---

## 1. Yêu cầu bài toán

1. Cài đặt thuật toán **MergeSort (Sắp xếp trộn Top-Down)**.
2. Đo thời gian thực thi của MergeSort trên cùng bộ dữ liệu khảo sát và so sánh trực tiếp với **Insertion Sort**:
   - **(1) File dữ liệu test:** `1Kints.txt`, `2Kints.txt`, `4Kints.txt`, `8Kints.txt`, `16Kints.txt`, `32Kints.txt` (Trung bình $\ge 3$ lần chạy).
   - **(2) Dữ liệu sinh ngẫu nhiên (Random):** Mảng các số nguyên ngẫu nhiên với $N \in \{1000, 2000, 4000, 8000, 16000, 32000, 64000\}$ (Trung bình $\ge 5$ lần chạy).
   - **(3) Dữ liệu đã sắp xếp xuôi (Sorted):** Mảng $0, 1, 2, \dots, N-1$ (Trung bình $\ge 3$ lần chạy).
   - **(4) Dữ liệu sắp xếp ngược (Reverse):** Mảng $N-1, N-2, \dots, 0$ (Trung bình $\ge 3$ lần chạy).
   - **(5) Dữ liệu toàn các giá trị bằng nhau (All Equal):** Mảng gồm $N$ phần tử bằng nhau (Trung bình $\ge 3$ lần chạy).
3. Tính toán tỷ lệ tăng trưởng thời gian $T(2N)/T(N)$ của MergeSort để kiểm chứng độ phức tạp lý thuyết $O(N \log N)$.
4. Nhận xét và so sánh đặc tính giữa hai thuật toán.

---

## 2. Kết quả khảo sát thực nghiệm & So sánh trực tiếp

> Đơn vị đo: miligiây (ms). Các phép đo trên cùng một dữ liệu được thực hiện bằng cách sao chép (`clone()`) mảng gốc.

### 2.1. Loại 1: Dữ liệu từ File Test (`Week5/data/`) - Trung bình 3 lần chạy

| Tên File | Kích thước ($N$) | MergeSort (ms) | Insertion Sort (ms) | Thuật toán nhanh hơn |
| :--- | :--- | :--- | :--- | :--- |
| `1Kints.txt` | 1,000 | 0.1287 ms | 2.1115 ms | **MergeSort (16.41x)** |
| `2Kints.txt` | 2,000 | 0.1786 ms | 4.2669 ms | **MergeSort (23.89x)** |
| `4Kints.txt` | 4,000 | 0.3562 ms | 2.0009 ms | **MergeSort (5.62x)** |
| `8Kints.txt` | 8,000 | 0.8806 ms | 9.7054 ms | **MergeSort (11.02x)** |
| `16Kints.txt` | 16,000 | 1.8241 ms | 33.6447 ms | **MergeSort (18.44x)** |
| `32Kints.txt` | 32,000 | 3.1455 ms | 127.6446 ms | **MergeSort (40.58x)** |

---

### 2.2. Loại 2: Dữ liệu Sinh Ngẫu Nhiên (Random) - Trung bình 5 lần chạy

| Kích thước ($N$) | MergeSort (ms) | Insertion Sort (ms) | $T(2N)/T(N)$ MergeSort | Thuật toán nhanh hơn |
| :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0755 ms | 0.1278 ms | - | **MergeSort (1.69x)** |
| 2,000 | 0.1691 ms | 0.5008 ms | 2.24x | **MergeSort (2.96x)** |
| 4,000 | 0.3295 ms | 1.9678 ms | 1.95x | **MergeSort (5.97x)** |
| 8,000 | 0.7823 ms | 8.3423 ms | 2.37x | **MergeSort (10.66x)** |
| 16,000 | 1.7177 ms | 34.4798 ms | 2.20x | **MergeSort (20.07x)** |
| 32,000 | 3.5984 ms | 136.3085 ms | 2.09x | **MergeSort (37.88x)** |
| 64,000 | 7.3107 ms | 561.6218 ms | 2.03x | **MergeSort (76.82x)** |

> **Nhận xét:** 
> - Tỷ lệ tăng thời gian $T(2N)/T(N)$ của MergeSort dao động quanh mức **$2.0x \sim 2.3x$**, hoàn toàn khớp với lý thuyết: $\frac{2N \log(2N)}{N \log N} \approx 2 + \frac{2}{\log_2 N} \approx 2.15$.
> - Trong khi đó, Insertion Sort có độ phức tạp $O(N^2)$ nên thời gian tăng gấp 4 lần khi $N$ tăng gấp đôi. Tại $N = 64,000$, MergeSort nhanh hơn Insertion Sort tới **76.8 lần**.

---

### 2.3. Loại 3: Dữ liệu Đã Sắp Xếp Xuôi (Best Case của Insertion Sort) - Trung bình 3 lần chạy

| Kích thước ($N$) | MergeSort (ms) | Insertion Sort (ms) | $T(2N)/T(N)$ MergeSort | Thuật toán nhanh hơn |
| :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0366 ms | 0.0010 ms | - | **Insertion (37.9x)** |
| 2,000 | 0.1129 ms | 0.0027 ms | 3.08x | **Insertion (41.8x)** |
| 4,000 | 0.1599 ms | 0.0034 ms | 1.42x | **Insertion (47.0x)** |
| 8,000 | 0.2977 ms | 0.0066 ms | 1.86x | **Insertion (45.3x)** |
| 16,000 | 0.7683 ms | 0.0279 ms | 2.58x | **Insertion (27.5x)** |
| 32,000 | 1.3466 ms | 0.0279 ms | 1.75x | **Insertion (48.3x)** |
| 64,000 | 2.8626 ms | 0.0545 ms | 2.13x | **Insertion (52.5x)** |

> **Nhận xét:** Trên mảng đã sắp xếp xuôi, Insertion Sort chỉ tốn $N-1$ phép so sánh và $0$ phép hoán đổi ($O(N)$), nên nhanh hơn MergeSort (vẫn phải chia mảng và trộn ở độ phức tạp $O(N \log N)$).

---

### 2.4. Loại 4: Dữ liệu Sắp Xếp Ngược (Worst Case của Insertion Sort) - Trung bình 3 lần chạy

| Kích thước ($N$) | MergeSort (ms) | Insertion Sort (ms) | $T(2N)/T(N)$ MergeSort | Thuật toán nhanh hơn |
| :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0388 ms | 0.3880 ms | - | **MergeSort (10.0x)** |
| 2,000 | 0.0740 ms | 1.5301 ms | 1.90x | **MergeSort (20.7x)** |
| 4,000 | 0.1684 ms | 6.1723 ms | 2.28x | **MergeSort (36.7x)** |
| 8,000 | 0.3000 ms | 23.6597 ms | 1.78x | **MergeSort (78.9x)** |
| 16,000 | 0.6246 ms | 87.3928 ms | 2.08x | **MergeSort (139.9x)** |
| 32,000 | 1.0717 ms | 296.8233 ms | 1.72x | **MergeSort (277.0x)** |
| 64,000 | 2.1209 ms | 1098.9503 ms | 1.98x | **MergeSort (518.2x)** |

> **Nhận xét:** Khi mảng bị sắp xếp ngược hoàn toàn, Insertion Sort đạt trường hợp xấu nhất $O(N^2)$ với hơn $2 \times 10^9$ phép gán hoán đổi tại $N = 64,000$. MergeSort vẫn giữ vững hiệu năng $O(N \log N)$ chỉ mất **2.12 ms**, nhanh hơn Insertion Sort tới **518 lần**.

---

### 2.5. Loại 5: Dữ liệu Toàn Giá Trị Bằng Nhau (All Equal) - Trung bình 3 lần chạy

| Kích thước ($N$) | MergeSort (ms) | Insertion Sort (ms) | $T(2N)/T(N)$ MergeSort | Thuật toán nhanh hơn |
| :--- | :--- | :--- | :--- | :--- |
| 1,000 | 0.0263 ms | 0.0008 ms | - | **Insertion (34.4x)** |
| 2,000 | 0.0511 ms | 0.0013 ms | 1.94x | **Insertion (40.3x)** |
| 4,000 | 0.1679 ms | 0.0027 ms | 3.29x | **Insertion (61.4x)** |
| 8,000 | 0.2049 ms | 0.0047 ms | 1.22x | **Insertion (43.3x)** |
| 16,000 | 0.5578 ms | 0.0100 ms | 2.72x | **Insertion (55.6x)** |
| 32,000 | 0.9477 ms | 0.0194 ms | 1.70x | **Insertion (48.9x)** |
| 64,000 | 2.1376 ms | 0.0382 ms | 2.26x | **Insertion (56.0x)** |

---

## 3. Phân tích & So sánh Lý thuyết vs Thực nghiệm

| Tiêu chí | MergeSort | Insertion Sort |
| :--- | :--- | :--- |
| **Độ phức tạp Best Case** | $\Theta(N \log N)$ | $O(N)$ |
| **Độ phức tạp Average Case** | $\Theta(N \log N)$ | $O(N^2)$ |
| **Độ phức tạp Worst Case** | $\Theta(N \log N)$ | $O(N^2)$ |
| **Bộ nhớ phụ (Space)** | $O(N)$ (cần mảng phụ `aux`) | $O(1)$ (In-place) |
| **Tính ổn định (Stability)** | **Ổn định (Stable)** | **Ổn định (Stable)** |
| **Ưu điểm nổi bật** | Hiệu năng đảm bảo $O(N \log N)$ trong mọi trường hợp, không có trường hợp suy biến | Cực kỳ nhanh cho dữ liệu nhỏ hoặc mảng đã sắp xếp sẵn ($O(N)$) |
| **Nhược điểm** | Tốn thêm bộ nhớ mảng phụ $O(N)$, chi phí copy dữ liệu | Rất chậm trên dữ liệu lớn hoặc ngẫu nhiên/ngược ($O(N^2)$) |
