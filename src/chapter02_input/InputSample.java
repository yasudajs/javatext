package chapter02_input;

import java.util.Scanner; // Scannerクラスを使うためのインポート

// InputSampleクラス：キーボードからの入力を受け取るサンプルプログラム
public class InputSample {

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // Scannerクラスのインスタンスを作成し、標準入力(System.in)を受け取れるようにします
        Scanner scanner = new Scanner(System.in);

        // ユーザーに名前の入力を促すメッセージを表示します（改行なし）
        System.out.print("名前を入力してください: ");

        // ユーザーが入力した1行分の文字列を取得し、name変数に代入します
        String name = scanner.nextLine();

        // 入力された名前を使って、挨拶メッセージを表示します
        System.out.println("こんにちは、" + name + "さん！");

        // Scannerを閉じてリソースを解放します（小規模プログラムでは省略可ですが推奨）
        scanner.close();

    }

}