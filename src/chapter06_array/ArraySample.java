package chapter06_array;

// ArraySampleクラス：配列の宣言・初期化・利用方法を学ぶサンプルプログラム
public class ArraySample {

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // int型の配列numbersを宣言し、1,2,3,4,5で初期化します
        int[] numbers = {1, 2, 3, 4, 5};

        // 配列の要素数分だけ繰り返すfor文
        // numbers.lengthは配列の要素数（この場合5）を表します
        for (int i = 0; i < numbers.length; i++) {

            // 配列のi番目の要素を表示します（iは0から始まる）
            System.out.println(numbers[i]);

        }

    }

}