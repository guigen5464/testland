#

## References

+ Maven中央仓库
  + https://central.sonatype.com/publishing/namespaces
+ 创建namespace文档
  + https://central.sonatype.org/publish/publish-portal-guide/#introduction
+ 创建用于发布的用户token
  + https://central.sonatype.org/publish/generate-portal-token/

## 项目第一次发布到中央仓库需要做的事情

### 在maven中央仓库建立账号，namespace等

打开maven中央仓库，https://central.sonatype.com/publishing/namespaces
参考 [阿里云域名发布jar包到maven中央仓库.md](%E9%98%BF%E9%87%8C%E4%BA%91%E5%9F%9F%E5%90%8D%E5%8F%91%E5%B8%83jar%E5%8C%85%E5%88%B0maven%E4%B8%AD%E5%A4%AE%E4%BB%93%E5%BA%93.md)
文档中`创建namespace`一节。

如果namespace存在的话不需要每次都创建

### 修改pom.xml
+ 添加maven-deploy-plugin，maven-source-plugin，maven-javadoc-plugin（参考[pom.xml](./pom.xml))
+ 添加profile，用来区分发布到本地还是中央仓库（参考[pom.xml](./pom.xml))
  + profile中的autoPublish根据情况改成true
    + 目前这个值暂时默认为false，以后看情况改不改吧
+ 如果发布到本地，要添加distributionManagement（参考[pom.xml](./pom.xml))
  + 如果不发布到本地，则不用添加

### 拷贝脚本文件到项目中

+ 拷贝mvn-install.cmd，mvn-deploy-central.cmd，mvn-deploy-nexus.cmd到新项目中
+ 备注
  + Kleopatra默认不是启用的状态，所以每次开机后初次deploy可能会报错，第二次之后就好了

### 拷贝pom文件基本信息

+ 拷贝pom文件中的name，description，url，licenses，developers，scm等信息到新项目中（参考[pom.xml](./pom.xml))
  + 修改相关内容，特别是scm
+ 如果有子模块的话，拷贝pom文件中的name，description到子文件pom中，并修改

## 其他

如果maven-deploy-plugin和central-publishing-maven-plugin同时存在的话，
在这个项目中实际表现的结果是只发布到了中央仓库。

所以选择加了profile，控制发布到哪个仓库。