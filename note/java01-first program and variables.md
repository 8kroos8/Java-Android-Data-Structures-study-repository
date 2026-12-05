# L01 笔记 / Notes

## 要点 / Key points
1.What does javac produce, and what runs it? javac 产出什么？谁来运行它？
Javac produces .class documents and JVM runs it.

2.Why can the same .class file run on Windows and Linux? 为什么同一个 .class 能在不同系统上运行？
because JVM lke a transltor to help systems run it

3.What is the difference between JDK, JRE and JVM? JDK、JRE、JVM 有什么区别？
JDK is java development kilt.  JVM is java virtual enviorment. JRE is java runtime enviorment.

4.Why is the range of byte −128 to 127? byte 的范围为什么是 −128～127？
byte have 256 bites, and zero occupy one bite

5.Why does long x = 9000000000; fail to compile? 这行为什么编译不过？
turely wirting is long x = 9000000000l; system default is int

6.What is printed by Integer.MAX_VALUE + 1, and what is this called? 打印什么？这叫什么？
0,overflow

7.What does "sum = " + 1 + 2 print, and how do you fix it? 打印什么？怎么改？
sum=12,change to "sum = " + (1 + 2)

8.What is the scope of a variable declared inside { }? 在 { } 里做的变量，能在哪里用？

use in the {},out cannot use


## 我踩过的坑 / Mistakes I made
- 报错 / Error：...  原因 / Cause：...

## 没懂的地方 / Questions
- .数据类型	中文含义	用来存什么	代码例子
byte	字节型	较小的整数，范围为 −128～127	byte score = 100;
short	短整型	整数，范围为 −32768～32767	short studentCount = 1000;
int	整型	日常最常用的整数	int birthYear = 2005;
long	长整型	更大的整数，数值后通常加 L	long population = 8000000000L;
float	单精度浮点型	小数，数值后需要加 F	float height = 1.75F;
double	双精度浮点型	日常最常用的小数	double temperature = 36.5;
char	字符型	一个 UTF-16 代码单元，常用来存一个英文字母或常见汉字，用单引号	char grade = 'A';
boolean	布尔型	只有 true（真）和 false（假）	boolean isStudent = true;
String	字符串	一段文字，用双引号	String studentName = "小明";