package breakcontinue;

public class Break {

   
    public static void main(String[] args) {
        int sum = 0;
        int number = 0;

        while (number < 20) {
            number++;
            sum += number;
            if (sum >= 100) //toplam 100ü geçerse ya da eşit olursa scopu kırıyor ve aşağı geçiyor.
            {
                break;
            }
        }
        System.out.println("number:" + number);
        System.out.println("sum:" + sum);

        //n den m e kadar olan 7nin katlarını toplayan program:
        // program toplam 1000 den küçük ve eşit olana kadar çalışsın.
        int n = 45, m = 67784343;
        int toplam = 0;
        int count = 0;

        while (n <= m) {
            if (n % 7 == 0) {
                toplam += n;
                count++;
            }

            if (toplam >= 1000) {
                break;
            }
            n++;

        }
        System.out.println("n=" + n);
        System.out.println("count=" + count);
        System.out.println("toplam=" + toplam);

    }

}
