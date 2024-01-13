set output_dir=..\java\work\guigen\parser\
del %output_dir% /q
javacc -OUTPUT_DIRECTORY:%output_dir% SimpleJava21.jj
