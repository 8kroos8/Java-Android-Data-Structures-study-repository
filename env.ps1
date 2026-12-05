# 用法：在 PowerShell 里进入 E:\bsp\java 后执行  . .\env.ps1
# 只对当前这个终端窗口生效，不改系统设置，关掉窗口就恢复 Java 8。
$env:JAVA_HOME = "D:\jdk21"
$env:Path = "D:\jdk21\bin;" + $env:Path
chcp 65001 > $null
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
# 让 java 打印中文不乱码（运行时会多一行 NOTE: Picked up JDK_JAVA_OPTIONS，属正常）
$env:JDK_JAVA_OPTIONS = "-Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8"
java -version
