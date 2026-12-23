package com.korai.study06.iocAndDi;

import lombok.Data;

@Data
public class 로봇 {
    private 무기 w; // 로봇이 무기를 의존한다
// 변수 바꾸려면 setter

    public 로봇(무기 w) {
        this.w = w;
    } // 생성자를 통한 외부의 주입 ==> 의존성 주입은 생성자로 가능함

    public void 공격() {
        w.무기사용();
    }
}
