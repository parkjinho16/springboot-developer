package me.scpark.springdeveloper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
// 모든 메서드가 데이터를 리턴한다.
//@Controller // 기본적으로 메서드를 리턴하는 것이 html 파일이름이다.
public class TestController {

    @Autowired
    private TestService testService;
    private Object String;

    @GetMapping("/test")
    // @ResponseBody
    public ResponseEntity<List<Member>> getAllMembers(){
            return ResponseEntity.ok(testService.getAllMembers());
}
    @PostMapping("/test")
    public ResponseEntity<Member> createMember(@RequestBody Member member) {
//        testService.saveMember(member);
        return ResponseEntity.ok(testService.saveMember(member));
    }

    @GetMapping("/test2")
    public ResponseEntity<String>test() {
        return ResponseEntity<String>("Hello World", HttpStatus.OK)
    }
    }
