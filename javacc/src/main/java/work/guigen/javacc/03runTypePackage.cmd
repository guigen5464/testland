set output_dir=../parser/
set package_name=work.guigen.parser

for /R %output_dir% %%f in (*.java) do (
copy %%f example.txt
echo package %package_name%; > %%f
echo. >> %%f
type example.txt >> %%f
)
echo. > example.txt