set output_dir=..\java\work\guigen\tool\javacc\e1\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% E1.jjt
