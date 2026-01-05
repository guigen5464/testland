#

## 

+ https://modelcontextprotocol.io/docs/develop/build-server#java
+ https://modelcontextprotocol.io/sdk/java/mcp-server
+ b站视频
  + https://www.bilibili.com/video/BV1qUXkYRE6C/?spm_id_from=333.788.video.desc.click&vd_source=98befc85f49106dad09bec9bf2519802


## 一些需要注意的地方

+ application.yaml里的两个配置必须加，否则会报错
+ cherry studio下载地址
  + https://docs.cherry-ai.com/cherry-studio/download
+ 在千问问问题时，上面的助手别忘了改成千问的助手 "Qwen"开头，默认的ai可能会报429
+ pom依赖中，确实对spring-boot-starter-parent的依赖，也可能导致客户端交互的参数出现问题
  + 比如city明明有，但是server使用时city变成了null
