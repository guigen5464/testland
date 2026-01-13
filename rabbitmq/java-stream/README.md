#



## References

+ https://www.rabbitmq.com/tutorials/tutorial-one-java-stream
+ stream插件
  + https://www.rabbitmq.com/docs/stream#enabling-plugin


## 

这个模块需要rabbitmq启用插件

    rabbitmq-plugins enable rabbitmq_stream rabbitmq_stream_management

启用插件后需要重启rabbitmq所在的机器（重启rabbitmq服务可能也可以，没试）

## 界面

stream相关的界面在mq管理界面中`Queues and Streams`这个菜单栏查看