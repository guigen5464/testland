#

需要提前安装gpg在电脑上

## References

+ https://maven.apache.org/plugins/maven-gpg-plugin/usage.html
+ https://central.sonatype.org/publish/requirements/gpg/#dealing-with-expired-keys

## 安装gpg，添加秘钥

参考ubuntu_build_environment项目，安装windows，安装
[13_安装软件_03_ides_and_tools.txt](..%2F..%2F..%2Fubuntu_build_environment%2Fsystem%2Fwindows%2F13_%E5%AE%89%E8%A3%85%E8%BD%AF%E4%BB%B6_03_ides_and_tools.txt)
这份文档

## settings.xml配置

需要在settings.xml中配置类似于

        <server>
            <id>gpg-server</id>
            <passphrase>密码</passphrase>
        </server>

## 发布秘钥

客户端发送秘钥有问题，需要用命令发布，类似于

    gpg --keyserver keyserver.ubuntu.com --send-keys CA925CD6C9E8D064FF05B4728190C4130ABA0F98

上面的命令可能会不生效或延迟生效，也可以尝试下面这个服务器

    gpg --keyserver hkps://keys.openpgp.org --send-keys CA925CD6C9E8D064FF05B4728190C4130ABA0F98

## 测试秘钥是否发送成功

类似于

    gpg --keyserver keyserver.ubuntu.com --recv-keys CA925CD6C9E8D064FF05B4728190C4130ABA0F98