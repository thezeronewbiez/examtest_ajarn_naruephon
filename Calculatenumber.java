import java.util.Scanner;

public class Calculatenumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int sum = 0;
        int count = 0;
        int max = 0;
        int min = 0;
        int evenCount = 0;
        int oddCount = 0;

        while (true) {
            System.out.print("กรุณาป้อนตัวเลข (-1 เพื่อหยุด): ");
            int number = input.nextInt();

            if (number == -1) {
                break;
            }

            sum += number;
            count++;

            if (number > max) {
                max = number;
            }
            if (number < min) {
                min = number;
            }

            if (number % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        if (count == 0 ){
        System.out.println("ไม่มีข้อมูลตัวเลข");
        }else{
        System.out.println("===== ผลลัพธ์สถิติ =====");
        System.out.println("จำนวนตัวเลขทั้งหมด: " + count);
        double average = (double) sum / count;
        System.out.println("ผลรวม = " + sum);
        System.out.printf("ค่าเฉลี่ย = %.2f\n", average);
        System.out.println("ค่าสูงสุด = " + max);
        System.out.println("ค่าต่ำสุด = " + min);
        System.out.println("จำนวนเลขคู่ = " + evenCount);
        System.out.println("จำนวนเลขคี่ = " + oddCount);
        }
    }

}