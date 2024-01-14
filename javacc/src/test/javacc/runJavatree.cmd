set output_dir=..\java\work\guigen\tool\javacc\e4\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% E4.jjt
