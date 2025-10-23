# 第8章 クラスとオブジェクト

クラスの定義とオブジェクトの生成方法を学びます。

## サンプルコード

```java
package chapter08_class;

public class ClassSample {
    String name;
    public ClassSample(String name) {
        this.name = name;
    }
    public void hello() {
        System.out.println("こんにちは、" + name + "さん！");
    }
    public static void main(String[] args) {
        ClassSample cs = new ClassSample("太郎");
        cs.hello();
    }
}
```

## ポイント
- クラスの定義
- コンストラクタとフィールド
- オブジェクトの生成とメソッド呼び出し
