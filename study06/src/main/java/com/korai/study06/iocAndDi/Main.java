package com.korai.study06.iocAndDi;

public class Main {

    public static void main(String[] args) {
        로봇 r = new 로봇(new 칼()); // 생성자로 의존성 주입 , 칼이 먼저 생성됨
        r.setW(new 칼()); // private 붙어서 setter 사용해야함
        //  r.setW(new 칼()); ==> 의존성 주입임. (DI) // 의존성 주입은 setter로 할 수 있음
    }
}

// IoC 안에서 생성된 객체를 bean 이라고 함