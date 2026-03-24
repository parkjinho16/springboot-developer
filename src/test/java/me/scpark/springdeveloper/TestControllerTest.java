//package me.scpark.springdeveloper;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.RequestBuilder;
//import org.springframework.web.context.WebApplicationContext;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;


//package me.scpark.springdeveloper;
//
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//class TestControllerTest {
////    @Autowired
////    protected MockMvc mockMvc;
//
////    @Autowired
////    private WebApplicationContext context;
//
//
//
//    @Autowired
//    private TestRepository testRepository;
//
////    @BeforeEach
////    public void mockMvcSetup() {
////        mockMvc = MockMvcBuilders.webAppContextSetup(context).build();
////    }
//
//    @Test
//    public void getAllMembers() throws Exception {
//        // given
//        Member savedMember = testRepository.save(new Member(1L, "홍길동"));
//
//        // when
//        var result = mockMvc.perform(
//                get("/test").accept(MediaType.APPLICATION_JSON)
//        );
//
//        // then
//        result.andExpect(status().isOk())
//                .andExpect(jsonPath("$[0].id").value(savedMember.getId()))
//                .andExpect(jsonPath("$[0].name").value(savedMember.getName()));
//    }
//
//    @AfterEach
//    public void cleanUp() {
//        testRepository.deleteAll();
//    }
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Test
//    @DisplayName("GET/test 요청 시 Hello World 반환")
//    void getTestAPI() throws Exception {
//        //Given:(없음)
//
//        //When& Then
//
//        mockMvc.perform(get("/test"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("Hello World"))
//                .andDo(print());
//    }
//
//}

package me.scpark.springdeveloper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class TestControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Get/ test 요청 시 Hello World 반환")
    void getTestAPI() throws Exception {
        //Give:없음

        //When & Then
        mockMvc.perform(get("/test2"))
                .andExpect(status().isOk())
                .andExpect(content().string("Hello World"))
                .andDo(print());
    }
}
