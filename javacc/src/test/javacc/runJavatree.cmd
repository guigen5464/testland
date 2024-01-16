set output_dir=..\java\work\guigen\tool\javacc\ecma_script_brief\
del %output_dir% /q
jjtree -OUTPUT_DIRECTORY:%output_dir% EcmaScript_brief.jjt
