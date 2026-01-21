
## References

+ 使用说明（包含snapshot，加密密码）
  + https://maven.apache.org/plugins/maven-deploy-plugin/usage.html#
+ pom配置
  + https://maven.apache.org/plugins/maven-deploy-plugin/plugin-info.html
+ 发布sources和java docs
  + https://maven.apache.org/plugins/maven-deploy-plugin/examples/deploying-sources-javadoc.html

### 本地的settings.xml需要添加配置

类似于

        <server>
            <id>nexus-release</id>
            <username>xxxxxx</username>
            <password>xxxxxx</password>
            <!-- other optional elements:
              <privateKey>/path/to/identity</privateKey> (default is ~/.ssh/id_dsa)
              <passphrase>my_key_passphrase</passphrase>
            -->
        </server>

保证server id和pom文件中的id一致

本项目的账号信息在configs/maven项目中
