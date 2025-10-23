package chapter03_calc;

// CalcSampleクラス：変数と四則演算の基本を学ぶサンプルプログラム
public class CalcSample {

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // int型の変数aとbを宣言し、初期値を代入します
        int a = 10; // aに10を代入
        int b = 3;  // bに3を代入

        // 加算（a + b）の結果を表示します
        System.out.println("a + b = " + (a + b));

        // 減算（a - b）の結果を表示します
        System.out.println("a - b = " + (a - b));

        // 乗算（a * b）の結果を表示します
        System.out.println("a * b = " + (a * b));

        // 除算（a / b）の結果を表示します（整数同士の割り算なので小数点以下は切り捨て）
        System.out.println("a / b = " + (a / b));

        // 剰余（a % b）の結果を表示します（割り算の余り）
        System.out.println("a % b = " + (a % b));

    }

}