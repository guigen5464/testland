set output_dir=..\parser\
move %output_dir%\SimpleJava21.jj .\
javacc -OUTPUT_DIRECTORY:%output_dir% SimpleJava21.jj
