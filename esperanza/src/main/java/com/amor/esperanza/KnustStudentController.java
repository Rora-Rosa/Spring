package com.amor.esperanza;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v2/KnustStudent")
public class KnustStudentController {

    @GetMapping
    public List<KnustStudent> getStudents() {
        return List.of(
                new KnustStudent(
                        "Ella",
                        20806612,
                        "Computer Science"
                ),
                new KnustStudent(
                        "Jenifer",
                        20806614,
                        "Food Science"
                ),
                new KnustStudent(
                        "Mumin",
                        20806615,
                        "Pharmacy"
                ),
                new KnustStudent(
                        "Frank",
                        20806616,
                        "Mathematics"
                )

        );

    }
}
