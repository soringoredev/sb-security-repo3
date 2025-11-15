package com.pixelacademy.security_project;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MagicRestController {

    @Value("${wizard.name}")
    private  String wizardName;

    @Value("${wizard.house}")
    private  String wizardHouse;

    @Value("${wizard.spell}")
    private  String wizardSpell;

    @GetMapping("/team")
    public String getTeaminfo() {
        return "Wizard name: "   + wizardName  +
                "Wizard house: " + wizardHouse +
                "Wizard spell: " + wizardSpell;
    }


}
