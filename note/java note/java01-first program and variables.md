# L01 笔记：第一个程序与变量 / Notes: First Program and Variables

> 2026-12-05 批改：作业代码（`Variables.java`、`Scope.java`、`Task.java`）全部能跑，加分题都做了。下面“我踩过的坑”记的是批改时找出的问题，代码已按正确写法改好，所有输出都在 JDK 21 上实测过。
>
> EN: Marked on 5 December 2026: all the homework code runs and every bonus task is done. "Mistakes I made" below lists what the marking found; the code has been corrected, and every output was tested on JDK 21.

---

## 要点 / Key points

1. EN: `javac` compiles `.java` source code into `.class` bytecode, and the JVM runs the bytecode.
   中文：`javac` 把 `.java` 源代码翻译成 `.class` 字节码，再由 JVM 运行字节码。
2. EN: A variable is a labelled box; its type decides what it can hold and how big it is.
   中文：变量就是贴了标签的盒子，类型决定它能装什么、能装多大。
3. EN: Whole numbers written in code are `int` by default, and decimals are `double` by default; add `L` for `long` and `f` for `float`.
   中文：代码里直接写的整数默认是 `int`，小数默认是 `double`；`long` 要加 `L`，`float` 要加 `f`。
4. EN: When a number goes past the biggest value a type can hold, it wraps around to the smallest value: this is overflow.
   中文：数超过类型能装的最大值，就会绕回最小值，这叫溢出。
5. EN: `+` works from left to right; once text appears, everything after it is joined as text, so use brackets for arithmetic.
   中文：`+` 从左往右算，一碰到文字，后面的都变成拼接，要做加法就加括号。
6. EN: A variable can only be used from the line where it is made to the end of its `{ }` block.
   中文：变量只能在“做出它的那一行”到“它所在的花括号结束”之间使用。
7. EN: `final` makes a constant: once a value is put in, it cannot be changed.
   中文：`final` 做出常量，放进值以后就不能再改。

---

## 8 种基本类型 / The 8 primitive types

1 字节（byte）= 8 位（bit），一位就是一个“开或关”的小开关。

EN: 1 byte = 8 bits, and one bit is one small on/off switch.

| 类型<br>Type | 中文含义 | 字节<br>Bytes | 位<br>Bits | 装什么<br>Holds | 范围 / 精度<br>Range / precision | 写法例子<br>Example |
|---|---|---|---|---|---|---|
| `byte` | 字节型 | 1 | 8 | 很小的整数<br>a very small whole number | −128 ～ 127 | `byte score = 100;` |
| `short` | 短整型 | 2 | 16 | 小整数<br>a small whole number | −32,768 ～ 32,767 | `short studentCount = 1000;` |
| `int` | 整型 | 4 | 32 | 日常最常用的整数<br>an ordinary whole number, **the most used** | 约 ±21 亿<br>about ±2.1 billion | `int birthYear = 2005;` |
| `long` | 长整型 | 8 | 64 | 很大的整数，**结尾加 `L`**<br>a very big whole number, **add `L`** | 约 ±922 亿亿<br>about ±9.2 × 10¹⁸ | `long population = 8000000000L;` |
| `float` | 单精度浮点型 | 4 | 32 | 小数（不太精确），**结尾加 `f`/`F`**<br>a decimal (less precise), **add `f`** | 约 7 位准确数字<br>about 7 accurate digits | `float height = 1.75f;` |
| `double` | 双精度浮点型 | 8 | 64 | 日常最常用的小数，**小数默认就是它**<br>a decimal (more precise), **the default** | 约 15 位准确数字<br>about 15 accurate digits | `double temperature = 36.5;` |
| `char` | 字符型 | 2 | 16 | **一个** UTF-16 代码单元，**用单引号**<br>**one** character, **single quotes** | 一个字母、数字或常见汉字<br>one letter, digit or Chinese character | `char c = '中';` / `char grade = 'A';` |
| `boolean` | 布尔型 | —（Java 没有规定）<br>— (not fixed by Java) | — | 是或否<br>yes or no | 只有 `true`、`false`<br>only `true` and `false` | `boolean isStudent = true;` |

记忆口诀 / Memory aid：整数 1、2、4、8（`byte`、`short`、`int`、`long`），小数 4、8（`float`、`double`），`char` 是 2。

EN: Whole numbers are 1, 2, 4, 8 bytes (`byte`, `short`, `int`, `long`); decimals are 4 and 8 (`float`, `double`); `char` is 2.

`String`（字符串）不是基本类型，它是一个类（首字母大写），用双引号装一段文字：`String name = "Eden";`

EN: `String` is not a primitive type; it is a class (capital first letter) that holds text in double quotes.

---

## 命名规则 / Naming rules

**必须遵守（不遵守就编译报错）/ Must follow (otherwise a compile error)**

1. 只能用字母、数字、下划线 `_`、美元符 `$`；不能有空格、`-`、`.`。
   EN: Use only letters, digits, `_` and `$`; no spaces, `-` or `.`.
2. 不能以数字开头：`2name` ✗，`name2` ✓。
   EN: Do not start with a digit.
3. 不能用关键字，比如 `int`、`class`、`public`、`static`、`void`、`final`。
   EN: Do not use a keyword such as `int`, `class`, `public`, `static`, `void` or `final`.
4. 区分大小写：`age` 和 `Age` 是两个不同的名字。
   EN: Case matters: `age` and `Age` are different names.

**应该遵守（不报错，但大家都这么写）/ Conventions (no error, but everyone writes this way)**

| 给什么起名<br>Naming what | 规则<br>Rule | English | 例子<br>Example |
|---|---|---|---|
| 变量、方法<br>variables, methods | 小驼峰：首字母小写，后面每个单词首字母大写<br>first letter small, each later word capitalised | lowerCamelCase | `birthYear`、`currentUser` |
| 类（文件名要和类名一样）<br>classes (file name = class name) | 大驼峰：每个单词首字母都大写<br>every word capitalised | UpperCamelCase | `Hello`、`StudentRecord` |
| 常量（`final`）<br>constants (`final`) | 全大写，单词之间用下划线<br>all capitals, words joined by `_` | UPPER_SNAKE_CASE | `CURRENT_YEAR`、`MAX_LOGIN_TRY` |
| boolean 变量<br>boolean variables | `is` / `has` / `can` 开头，读起来像一个是非问句<br>start with `is` / `has` / `can`, reads like a yes/no question | — | `hasStartedThesis`、`isLoggedIn` |

- 名字要有意义：`int a = 21;` ✗，`int age = 21;` ✓。
  EN: Use meaningful names.
- 只用英文，不用中文变量名。
  EN: Use English only, never Chinese variable names.

---

## 我踩过的坑 / Mistakes I made

### 坑 1：多套了没用的花括号 / Unneeded nested braces（`Task.java`）

```java
// ✗ 我原来写的 / what I wrote
{
    final int CURRENT_YEAR = 2026;
    {
        int birthYear = 2005;
        {
            int age = CURRENT_YEAR - birthYear;
            System.out.println("I am " + age + " years old.");
        }
    }
}
```

- 原因 / Cause：盒子只在自己的花括号里能用。现在能跑，只是因为恰好在最里层打印；只要在外面再用一次 `age`，就会报错：
  EN: A box only works inside its own braces. It ran only because `age` happened to be printed in the innermost block; using `age` outside gives this error:
  ```text
  error: cannot find symbol
    symbol:   variable age
  ```
  中文报错是 `错误: 找不到符号`。
  EN: The Chinese error is `错误: 找不到符号`.
- 改法 / Fix：花括号只是 5.2 节用来演示作用范围的，平时不要套，直接写在 `main` 里。
  EN: The braces in 5.2 were only a scope demo; write the variables straight inside `main`.
  ```java
  // ✓
  final int CURRENT_YEAR = 2026;
  int birthYear = 2005;
  int age = CURRENT_YEAR - birthYear;
  ```

### 坑 2：用了 `System.err` / Used `System.err`（`Task.java`）

- 原因 / Cause：`System.err` 是“报错专用”的输出，有的终端会显示成红色，和 `System.out` 混用时先后顺序可能乱。
  EN: `System.err` is the output for errors; some terminals show it in red, and mixed with `System.out` the order can get jumbled.
- 改法 / Fix：平时打印都用 `System.out.println`。
  EN: Use `System.out.println` for normal printing.

### 坑 3：boolean 名字太绕 / A clumsy boolean name（`Task.java`）

- ✗ `hasIstartedMyThesisIsYet` → ✓ `hasStartedThesis`
- 原因 / Cause：又有 `I` 又有 `Is`，读不顺；boolean 用 `has` / `is` 开头加上要问的事就够了。
  EN: It mixes `I` and `Is` and reads badly; a boolean just needs `has` / `is` plus the thing being asked.

### 坑 4：拼写和句子格式 / Spelling and sentence format（`Task.java`）

- ✗ `hight` → ✓ `height`
- ✗ `"my name is "` → ✓ `"My name is "`（句首大写 / capital at the start）
- 题目要求句末有句点 / The task asks for a full stop：`"My name is " + name + "."`
- 打印的文字不会被编译器检查拼写，要自己看。
  EN: The compiler never checks spelling inside text, so check it yourself.

### 坑 5：拼接时忘了空格 / Forgot the space when joining（`Variables.java`）

- ✗ `name + "" + version` 打印 `Java21`
- ✓ `name + " " + version` 打印 `Java 21`
- 原因 / Cause：`""` 是空字符串，里面什么都没有；要空格就得在引号中间真的敲一个空格。
  EN: `""` is an empty string with nothing inside; for a space, type a real space between the quotes.

### 坑 6：注释放错位置 / A comment in the wrong place（`Variables.java`）

- `// 整数` 写在了 `main` 外面，和 `main` 里面那行重复，已删掉。注释要紧挨着它说明的代码。
  EN: `// 整数` sat outside `main` and repeated the one inside, so it was removed. A comment should sit right next to the code it explains.

---

## 自测题答案（含初稿对照） / Self-check answers (with my initial draft)

1. **What does `javac` produce, and what runs it? `javac` 产出什么？谁来运行它？**
   - 我的初稿 / My draft: `Javac produces .class documents and JVM runs it.`
   - 标准答案 / Answer:
     - EN: `javac` compiles `.java` source code into `.class` bytecode, and the JVM runs the bytecode.
     - 中文：`javac` 把源代码翻译成 `.class` 字节码，由 JVM 运行。

2. **Why can the same `.class` file run on Windows and Linux? 为什么同一个 `.class` 能在不同系统上运行？**
   - 我的初稿 / My draft: `because JVM lke a transltor to help systems run it`
   - 标准答案 / Answer:
     - EN: Bytecode is not tied to one CPU or operating system. Each platform has its own JVM, which turns the same bytecode into that machine's instructions.
     - 中文：字节码不绑定某一种 CPU 和系统，每种电脑上的 JVM 负责把它翻成当地的机器指令。

3. **What is the difference between JDK, JRE and JVM? JDK、JRE、JVM 有什么区别？**
   - 我的初稿 / My draft: `JDK is java development kilt. JVM is java virtual enviorment. JRE is java runtime enviorment.`（订正：`kit`、`Java Virtual Machine`、`environment`）
   - 标准答案 / Answer:
     - EN: The JVM (Java Virtual Machine) runs bytecode. The JRE (Java Runtime Environment) is the JVM plus the libraries needed to run programs. The JDK (Java Development Kit) is the JRE plus development tools such as `javac`.
     - 中文：JVM 运行字节码；JRE = JVM + 类库；JDK = JRE + 开发工具（如 `javac`）。

4. **Why is the range of `byte` −128 to 127? `byte` 的范围为什么是 −128～127？**
   - 我的初稿 / My draft: `byte have 256 bites, and zero occupy one bite`（订正：`8 bits = 256 values`，`0` 占了正数那边的一个位置）
   - 标准答案 / Answer:
     - EN: A `byte` has 8 bits, which gives 2⁸ = 256 possible values. Half are for negative numbers (−128 to −1), and half are for zero and positive numbers (0 to 127).
     - 中文：8 个位（开关）有 256 种取值，一半给负数（−128～−1），一半给 0 和正数（0～127）。

5. **Why does `long x = 9000000000;` fail to compile? 这行为什么编译不过？**
   - 我的初稿 / My draft: `turely wirting is long x = 9000000000l; system default is int`（建议用大写 `L`，避免和数字 `1` 混淆）
   - 标准答案 / Answer:
     - EN: Integer literals are `int` by default, and 9,000,000,000 is larger than the biggest `int`. Adding `L` makes it a `long` literal (`9000000000L`).
     - 中文：直接写的整数默认是 `int`，装不下 90 亿，末尾要加 `L`。

6. **What is printed by `Integer.MAX_VALUE + 1`, and what is this called? 打印什么？这叫什么？**
   - 我的初稿 / My draft: `0, overflow`（订正：绕回最小值 `-2147483648`，不是 `0`）
   - 标准答案 / Answer:
     - EN: It prints `-2147483648`. This is called integer overflow: the value wraps around to the minimum.
     - 中文：打印 `-2147483648`，叫整数溢出，像里程表一样绕回最小值（`Variables.java` 实测结果）。

7. **What does `"sum = " + 1 + 2` print, and how do you fix it? 打印什么？怎么改？**
   - 我的初稿 / My draft: `sum=12, change to "sum = " + (1 + 2)`
   - 标准答案 / Answer:
     - EN: It prints `sum = 12`, because `+` works from left to right and the text is joined first. Fix it with brackets: `"sum = " + (1 + 2)`.
     - 中文：打印 `sum = 12`，因为从左往右先拼成了文字；加括号改正（`Scope.java` 实测过）。

8. **What is the scope of a variable declared inside `{ }`? 在 `{ }` 里做的变量，能在哪里用？**
   - 我的初稿 / My draft: `use in the {}, out cannot use`
   - 标准答案 / Answer:
     - EN: It can only be used from the line where it is declared to the closing brace of that block.
     - 中文：只在“做出它的那一行”到“这对花括号结束”之间能用（坑 1 就是这个）。

---

## 没懂的地方 / Questions

- （有不懂的写在这里 / Write anything unclear here）
