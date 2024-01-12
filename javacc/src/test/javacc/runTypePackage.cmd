set output_dir=../java/work/guigen/tool/javacc/example1/
set package_name=work.guigen.tool.javacc.example1

for /R %output_dir% %%f in (*.java) do (
copy %%f example.txt
echo package %package_name%; > %%f
echo. >> %%f
type example.txt >> %%f
)
echo. > example.txt