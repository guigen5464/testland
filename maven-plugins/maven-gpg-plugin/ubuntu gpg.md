后续迁移到别的地方

## References

+ https://central.sonatype.org/publish/requirements/gpg/

## 命令

### Generating a Key Pair

gpg --gen-key
  + Real name
      + ...
  + email
      + ...
  + passphrase
      + 账号信息在configs/maven-central-repo项目

### 列出当前key

gpg --list-keys

### Signing a File

gpg -ab myfile.java

### 分发key到公共服务器

gpg --keyserver keyserver.ubuntu.com --send-keys 612183080F8DB11E33E8B7F8F9E14AC634060A79

### 处理过期key

暂略