# 第2章 入力を受け取る

キーボードから文字を入力し、画面に表示する方法を学びます。

## サンプルコード

```java
package chapter02_input;

import java.util.Scanner;

public class InputSample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("名前を入力してください: ");
        String name = scanner.nextLine();
        System.out.println("こんにちは、" + name + "さん！");
    }
}
```

## ポイント
- `Scanner`クラスでキーボード入力を受け取ります。
- `nextLine()`で1行分の文字列を取得します。
