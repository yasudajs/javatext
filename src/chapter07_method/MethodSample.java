package chapter07_method;

// MethodSampleクラス：メソッドの定義と呼び出し方を学ぶサンプルプログラム
public class MethodSample {

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // helloメソッドを呼び出します
        hello();

    }

    // helloメソッド：挨拶メッセージを表示するメソッド
    // staticを付けることでmainメソッドから直接呼び出せます
    public static void hello() {

        // 画面に挨拶を表示します
        System.out.println("こんにちは、メソッド！");

    }

}