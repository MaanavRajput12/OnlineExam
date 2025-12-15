package com.example.onlineExam.Services;
import java.util.ArrayList;
import java.util.List;

import com.example.onlineExam.Models.Question;


public class ExamServices {
    public static List<Question> getQuestions(){
        List<Question> list= new ArrayList<>();
        list.add(new Question("What is the capital of France?", new String[]{"Berlin", "Madrid", "Paris", "Rome"}, 2));
        list.add(new Question("What is 2 + 2?", new String[]{"3", "4", "5", "6"}, 1));
        list.add(new Question("What is the largest planet in our solar system?", new String[]{"Earth", "Jupiter", "Mars", "Saturn"}, 1));
        return list;
    }

}
