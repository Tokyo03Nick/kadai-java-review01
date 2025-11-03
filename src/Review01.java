
public class Review01 {

    public static void main(String[] args) {
        // int型2つの引数を持つtaxメソッドを呼び出し、処理結果をint型変数に代入
        int num1 = 1000;
        int num2 = 10;
        int result = tax(num1, num2);
        // 演算結果を表示する
        System.out.println( num1 + "円の商品の税込価格は" + (num1 + result) + "円。消費税は" + result + "円です");
    }

    public static int tax(int num1, int num2) {
        int result = num1 * num2 / 100;
        return result;

    }

}
