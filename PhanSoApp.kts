import kotlin.math.abs

// Lớp Phân Số
class PhanSo(private var tu: Int = 1, private var mau: Int = 1) : Comparable<PhanSo> {

    // Phương thức nhập phân số từ bàn phím
    fun nhap() {
        while (true) {
            print("Nhập tử số (khác 0): ")
            val tuNhap = readln().toInt()
            print("Nhập mẫu số (khác 0): ")
            val mauNhap = readln().toInt()

            if (tuNhap == 0 || mauNhap == 0) {
                println("Tử số và mẫu số đều phải khác 0. Vui lòng nhập lại!")
                continue
            }

            this.tu = tuNhap
            this.mau = mauNhap
            chuanHoaDau()
            break
        }
    }

    // Phương thức in phân số ra màn hình (dạng tu/mau)
    fun xuat() {
        print("$tu/$mau")
    }

    // Phương thức tối giản phân số
    fun toiGian() {
        val g = ucln(abs(tu), abs(mau))
        tu /= g
        mau /= g
        chuanHoaDau()
    }

    // Chuẩn hoá dấu: đưa dấu âm về tử, mẫu luôn dương
    private fun chuanHoaDau() {
        if (mau < 0) {
            tu = -tu
            mau = -mau
        }
    }

    // So sánh với một phân số khác: trả về -1, 0, 1
    // Dùng kiểu Long để tránh tràn số khi nhân chéo
    override fun compareTo(other: PhanSo): Int {
        val left = tu.toLong() * other.mau.toLong()
        val right = other.tu.toLong() * mau.toLong()
        return when {
            left < right -> -1
            left > right -> 1
            else -> 0
        }
    }

    // Tính tổng với một phân số khác, trả về phân số mới (đã tối giản)
    fun cong(other: PhanSo): PhanSo {
        val tuMoi = tu.toLong() * other.mau + other.tu.toLong() * mau
        val mauMoi = mau.toLong() * other.mau
        val kq = PhanSo(tuMoi.toInt(), mauMoi.toInt())
        kq.toiGian()
        return kq
    }

    // Giá trị thực (dùng để in/kiểm tra thêm khi cần)
    fun toDoubleValue(): Double = tu.toDouble() / mau.toDouble()

    // UCLN bằng thuật toán Euclid
    private fun ucln(a: Int, b: Int): Int {
        var x = a
        var y = b
        if (x == 0 && y == 0) return 1
        while (y != 0) {
            val r = x % y
            x = y
            y = r
        }
        return abs(x)
    }

    override fun toString(): String = "$tu/$mau"
}

// Hàm tiện ích: in mảng phân số trên một dòng
fun inMang(arr: Array<PhanSo>) {
    // In dạng: a/b, c/d, ...
    for (i in arr.indices) {
        arr[i].xuat()
        if (i != arr.lastIndex) print(", ")
    }
    println()
}

// --- Chạy chương trình ở mức top-level (script .kts) ---
// Nhập số lượng phân số
print("Nhập số lượng phân số n: ")
val n = readln().toInt()

// Nhập 1 mảng phân số từ bàn phím
val arr = Array(n) { PhanSo() }
println("Nhập các phân số (tử và mẫu đều khác 0):")
for (i in 0 until n) {
    println("Phân số thứ ${i + 1}:")
    val ps = PhanSo()
    ps.nhap()
    arr[i] = ps
}

// In ra mảng phân số vừa nhập
println("\nMảng phân số vừa nhập:")
inMang(arr)

// Tối giản các phần tử của mảng và in ra kết quả
for (ps in arr) ps.toiGian()
println("\nMảng sau khi tối giản:")
inMang(arr)

// Tính tổng các phân số và in kết quả
var tong = PhanSo(0, 1) // mặc dù đề yêu cầu tử ≠ 0 khi nhập, tổng có thể bằng 0
for (ps in arr) {
    tong = tong.cong(ps)
}
print("\nTổng các phân số (đã tối giản): ")
tong.xuat()
println(" = ${tong.toDoubleValue()}")

// Tìm phân số có giá trị lớn nhất và in kết quả
val maxPs = arr.maxOrNull()
print("\nPhân số lớn nhất: ")
maxPs?.xuat()
println(maxPs?.let { " = ${it.toDoubleValue()}" } ?: "")

// Sắp xếp mảng theo thứ tự giảm dần và in ra kết quả
val sortedDesc = arr.sortedArrayDescending()
println("\nMảng sau khi sắp xếp giảm dần:")
inMang(sortedDesc)


