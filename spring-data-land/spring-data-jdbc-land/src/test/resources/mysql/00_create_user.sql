create user 'test'@'%' identified by 'testpass';
grant all privileges on *.* to 'test'@'%' with grant option;
flush privileges;
