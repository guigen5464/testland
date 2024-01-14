set output_dir=..\java\work\guigen\tool\javacc\id_list\
del %output_dir% /q
javacc -OUTPUT_DIRECTORY:%output_dir% IdList.jj
