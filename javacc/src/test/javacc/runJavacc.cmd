set output_dir=..\java\work\guigen\tool\javacc\example3\
del %output_dir% /q
javacc -OUTPUT_DIRECTORY:%output_dir% Example3.jj
