rem 这个命令不用了
rem 以后写其他命令可以参考下


set output_dir=../java/work/guigen/tool/javacc/e4/
set package_name=work.guigen.tool.javacc.e4

for /R %output_dir% %%f in (*.java) do (
copy %%f example.txt
echo package %package_name%; > %%f
echo. >> %%f
type example.txt >> %%f
)
echo. > example.txt