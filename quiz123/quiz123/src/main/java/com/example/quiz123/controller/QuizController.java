package com.example.quiz123.controller;
import java.util.List;
import java.util.Map;
import com.example.quiz123.model.Question;
import com.example.quiz123.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;



@Controller
public class QuizController {
	@Autowired
    private QuestionService questionService;

	@GetMapping("/")
    public String home() {
        return "index";
    }

	@GetMapping("/quiz")
	public String quizPage(Model model) {

	    model.addAttribute("questions", questionService.getAllQuestions());

	    return "quiz";}

	@GetMapping("/result")
	public String resultPage(@RequestParam Map<String, String> answers, Model model) {

	    List<Question> questions = questionService.getAllQuestions();

	    int score = 0;

	    for (Question q : questions) {

	        String selectedAnswer = answers.get("answer" + q.getId());

	        if (selectedAnswer != null &&
	                selectedAnswer.equals(q.getCorrectAnswer())) {

	            score++;
	        }
	    }

	    model.addAttribute("score", score);
	    model.addAttribute("total", questions.size());

	    return "result";
	}
    

    @PostMapping("/add")
    @ResponseBody
    public Question addQuestion(@RequestBody Question question) {
        return questionService.saveQuestion(question);
    }
}
