package chapter08_class;

// ClassSampleクラス：クラスとオブジェクトの基本を学ぶサンプルプログラム
public class ClassSample {

    // フィールド（メンバ変数）：名前を保存するための変数
    String name;

    // コンストラクタ：オブジェクト生成時に呼ばれる特別なメソッド
    // 引数で受け取った値をnameフィールドに代入します
    public ClassSample(String name) {
        this.name = name; // thisは自分自身のインスタンスを指します

    }

    // helloメソッド：nameフィールドの値を使って挨拶を表示します
    public void hello() {
        System.out.println("こんにちは、" + name + "さん！");

    }

    // mainメソッド：プログラムの実行開始点
    public static void main(String[] args) {

        // ClassSampleクラスのオブジェクトを生成し、"太郎"を渡します
        ClassSample cs = new ClassSample("太郎");

        // 生成したオブジェクトのhelloメソッドを呼び出します
        cs.hello();

    }

}