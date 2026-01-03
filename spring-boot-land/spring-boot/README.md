# 

## References

https://docs.spring.io/spring-boot/reference/using/index.html


## 关于热部署的配置

总之用起来和之前感觉不一样了，之前是自动编译的，可能IDEA版本不一样了

Settings -> Build, Execution, Deployment -> 
选中 Build Project automatically



这个好像没用到
编辑当前Debug的配置

Edit Configurations -> Modify Options 
-> On 'Update' action
-> Update classes and resources

Ctrl + F9 是构建整个项目
Ctrl + Shift + F9 是构建当前文件/项目

构建完，然后点弹出窗口的 “Reload”，应该就构建完成了