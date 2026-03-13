package com.example.myapplication.model;


    public class User {
        private String id;
        private String name;
        private String email;
        private int age;
        private String role; // "poster" or "worker"
        private String phone;
        private String city;

        public User() {} // needed for Firestore

        public User(String id, String name, String email, int age, String role, String phone, String city) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.age = age;
            this.role = role;
            this.phone = phone;
            this.city = city;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        public String getRole() {
            return role;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }
    }


