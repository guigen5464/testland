set output_dir=..\parser\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% SimpleJava21.jjt
