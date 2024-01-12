set output_dir=../../java/work/guigen/tool/javacc/example1/

for /R ../ %%a in (*.cmd) do (
set xPictureShortName=%%a
echo %xPictureShortName%
)
