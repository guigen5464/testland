#

## References

+ Maven中央仓库
  + https://central.sonatype.com/publishing/namespaces
+ 创建namespace文档
  + https://central.sonatype.org/publish/publish-portal-guide/#introduction
+ 创建用于发布的用户token
  + https://central.sonatype.org/publish/generate-portal-token/


## 其他

如果maven-deploy-plugin和central-publishing-maven-plugin同时存在的话，
在这个项目中实际表现的结果是只发布到了中央仓库。

所以选择加了profile，控制发布到哪个仓库。