# 第4章 if文（条件分岐）

if文を使った条件分岐の方法を学びます。

## サンプルコード

```java
package chapter04_if;

import java.util.Scanner;

public class IfSample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("数値を入力してください: ");
        int num = scanner.nextInt();
        if (num > 0) {
            System.out.println("正の数です。");
        } else if (num < 0) {
            System.out.println("負の数です。");
        } else {
            System.out.println("ゼロです。");
        }
    }
}
```

## ポイント
- if, else if, elseの使い方
- 条件式の書き方
