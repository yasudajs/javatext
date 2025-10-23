package chapter05_loop;

// このクラスは、for文を使った繰り返し処理のサンプルです。
public class LoopSample {

    public static void main(String[] args) {

        // for文の基本構文：
        // for (初期化; 条件式; 更新処理) {
        //     繰り返したい処理
        // }
        // 今回は1から5まで繰り返します。
        for (int i = 1; i <= 5; i++) {

            // iの値とともに、何回目の繰り返しかを表示します。
            System.out.println(i + "回目の繰り返し");

        }

        // while文のサンプルも追加します。
        // while文は、条件がtrueの間、繰り返し処理を行います。
        int j = 1; // カウンタ変数の初期化
        while (j <= 5) {
            System.out.println(j + "回目のwhile繰り返し");
            j++; // カウンタ変数を1増やす

        }

    }

}