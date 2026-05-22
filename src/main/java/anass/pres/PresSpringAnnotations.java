package anass.pres;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import anass.metier.IMetier;

public class PresSpringAnnotations {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("anass");
        IMetier metier = applicationContext.getBean(IMetier.class);
        System.out.println("Res = "+metier.calcul());

    }
}

