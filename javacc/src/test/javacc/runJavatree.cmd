set output_dir=..\java\work\guigen\tool\javacc\e2\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% E2.jjt
