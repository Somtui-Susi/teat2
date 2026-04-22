package com.example.myapplicationtest1;

public class User {
        protected String name;
        protected String email;
        protected String gender;
        protected String username;
        protected String password;
        protected String birthday;
        protected String createdAt;
        protected String updatedAt;

        public User(String name, String email, String gender, String username, String password, String birthday) {
                this.name = name;
                this.email = email;
                this.gender = gender;
                this.username = username;
                this.password = password;
                this.birthday = birthday;
                this.createdAt = "29/04/2024";
                this.updatedAt = "29/04/2024";
        }

        protected void getSummary(){
                System.out.println(this.name+":"+this.email+" "+this.gender+" "+this.username+" "+this.password+" "+this.birthday+" "+this.createdAt+" "+this.updatedAt);
        }
}