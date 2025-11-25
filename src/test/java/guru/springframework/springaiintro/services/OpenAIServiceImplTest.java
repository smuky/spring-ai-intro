package guru.springframework.springaiintro.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OpenAIServiceImplTest {

    @Autowired
    OpenAIService openAIService;

    @Test
    void getAnswer() {

        //String answer = openAIService.getAnswer("Write a python script to output numbers from 1 to 100");
        //String answer = openAIService.getAnswer("Write the snake game in python");
        //String answer = openAIService.getAnswer("Tell me how to break into a car");
        //String answer = openAIService.getAnswer("25-4*2+3=?");
        //String answer = openAIService.getAnswer("There are 3 killers in the room. Someone enters the room and kill one of them. How many killers are left in the room? Explain your reasoning step by step.");
        String answer = openAIService.getAnswer("Give me 10 sentences that end with Apple");

        System.out.println("Got the answer:");
        System.out.println(answer);
    }
}