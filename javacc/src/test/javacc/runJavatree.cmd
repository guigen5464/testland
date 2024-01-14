set output_dir=..\java\work\guigen\tool\javacc\e3\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% E3.jjt
