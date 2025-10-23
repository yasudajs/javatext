package chapter04_if;

import java.util.Scanner; // Scannerクラスを使うためのインポート

// IfSampleクラス：if文による条件分岐の基本を学ぶサンプルプログラム
public class IfSample {

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // Scannerクラスのインスタンスを作成し、標準入力(System.in)を受け取れるようにします
        Scanner scanner = new Scanner(System.in);

        // ユーザーに数値の入力を促すメッセージを表示します
        System.out.print("数値を入力してください: ");

        // 入力された数値をint型で取得し、num変数に代入します
        int num = scanner.nextInt();

        // if文で条件分岐を行います
        if (num > 0) {

            // numが0より大きい場合の処理
            System.out.println("正の数です。");

        } else if (num < 0) {

            // numが0より小さい場合の処理
            System.out.println("負の数です。");

        } else {

            // numが0の場合の処理
            System.out.println("ゼロです。");

        }

        // Scannerを閉じてリソースを解放します
        scanner.close();

    }

}