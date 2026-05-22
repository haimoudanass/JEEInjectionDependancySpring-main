package anass.pres;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import anass.metier.IMetier;

public class PresSpringXML {
    public static void main(String[] args) {
        ApplicationContext springContext =
                new ClassPathXmlApplicationContext("config.xml");
        IMetier metier =springContext.getBean(IMetier.class);
        System.out.println("Res = "+metier.calcul());
    }



}
