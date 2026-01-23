
## References

+ 使用说明（包含snapshot，加密密码）
  + https://maven.apache.org/plugins/maven-deploy-plugin/usage.html#
+ pom配置
  + https://maven.apache.org/plugins/maven-deploy-plugin/plugin-info.html
+ 发布sources和java docs
  + https://maven.apache.org/plugins/maven-deploy-plugin/examples/deploying-sources-javadoc.html
+ maven中央仓库发布需求条件
  + https://central.sonatype.org/publish/requirements/#project-name-description-and-url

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

### 其他

release仓库默认是不能覆盖的。如果为了测试的话，可以暂时修改配置

Settings -> Repository -> Repositories -> maven releases
Deployment policy 暂时改为 Allow Redeploy

点击保存，保存后会生效。