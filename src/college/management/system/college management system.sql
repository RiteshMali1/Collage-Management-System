create database collegemanagement;
use collegemanagement;
create table login(username varchar(30), password varchar(30));
select * from login;
insert into login values('admin', 'admin');
delete from login where username = 'admin';

create table teacher (EmployeeID varchar(40),Name varchar(40),PhoneNo varchar(40),DoB varchar(40),Address varchar(40),Age varchar(40),Email varchar(40),Adhar varchar(40),ClassX varchar(40),ClassXII varchar(40),Education varchar(40),Department varchar(40));
select * from teacher;
drop table teacher;
delete from teacher where PhoneNo ="2"; 

create table student (RollNo varchar(40),Name varchar(40),PhoneNo varchar(40),DoB varchar(40),Address varchar(40),Age varchar(40),Email varchar(40),Adhar varchar(40),ClassX varchar(40),ClassXII varchar(40),Course varchar(40),Branch varchar(40));
select * from student; 
drop table student;
use student;
delete from student where RollNo ="3690"; 

create table TeacherLeave(EmployeeID varchar(20), Date varchar(20), Duration varchar(20));
select * from TeacherLeave;
drop table TeacherLeave;

create table Subject(RollNo varchar(20),Semester varchar(20),sub1 varchar(50),sub2 varchar(50) ,sub3 varchar(50),sub4 varchar(50),sub5 varchar(50));
select * from Subject;
drop table Subject;

create table marks(RollNo varchar(20), Semester varchar(20),marks1 varchar(50), marks2 varchar(50), marks3 varchar(50), marks4 varchar(50), marks5 varchar(50));
select * from marks;
drop table marks;
delete from marks where RollNo=7121;

create table fee(course varchar(20), semester1 varchar(20), semester2 varchar(20), semester3 varchar(20), semester4 varchar(20), semester5 varchar(20), semester6 varchar(20), semester7 varchar(20), semester8 varchar(20));
select* from fee;
drop table fee;

insert into fee values("Bsc", "44000", "35000","35000","35000","35000","35000","","");

insert into fee values("MSc", "44000", "45000","45000","45000","","","","");

insert into fee values("B.Tech", "49000", "43000","43000","43000","43000","43000","43000","43000");

insert into fee values("M.Tech", "70000", "60000","60000","60000","","","","");

insert into fee values("BBA", "40000", "41000", "45000", "50000","","","","");

insert into fee values("MBA", "41000", "44000", "46000", "55000","","","","");

insert into fee values("BCA", "39000", "34000","34000","34000","34000","34000","","");

insert into fee values("MCA", "66000", "42000","42000","49000","","","","");

insert into fee values("Bcom", "32000", "20000","20000","20000","20000","20000","","");

insert into fee values("Mcom", "46000", "30000","30000","30000","","","","");



create table feecollege(RollNo varchar(20), course varchar(20), branch varchar(20), semester varchar(20), total varchar(20));
select * from feecollege;
drop table feecollege;