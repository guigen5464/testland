

## 创建namespace

+ 在maven central repository（在本文中简称为MCR）创建用户
+ 在MCR中创建namespace
  + https://central.sonatype.com/publishing/namespaces
  + 创建完后会给一个 Verification Key， 比如类似 rdaqyyjnlc
  + 这个key需要先保存一下，如果没保存点了确认，就取消认证，可以重新查看这个key
+ 在阿里云域名管理中修改解析设置
  + 添加记录
    + 记录类型
      + TXT
    + 主机记录
      + 为pom中group的第一级。比如我的域名是guigen.work，group为 work.guigen.projects
      + 则结果为 projects
    + 记录值
      + 为之前保存的Verification Key
+ 添加完成后，可以在记录后点`生效检测`，检查时候生效
+ 回到MCR界面，点击认证。如果之前认证了，可以点取消认证，再重新认证。过一会应该就认证成功了

## 生成发布的用户token

+ 参考
  + https://central.sonatype.org/publish/generate-portal-token/

+ 打开文章中创建用户token的网站
  + https://central.sonatype.com/usertoken
+ 用户token
  + token name
    + guigen-maven-central
  + 不过期
+ 保存生成的配置