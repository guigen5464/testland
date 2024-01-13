set output_dir=..\java\work\guigen\tool\javacc\example1_3\
del %output_dir% /q
javacc -OUTPUT_DIRECTORY:%output_dir% Example1_3.jj
