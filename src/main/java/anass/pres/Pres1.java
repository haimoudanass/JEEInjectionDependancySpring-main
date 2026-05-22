package anass.pres;

import anass.dao.DaoImpl;
import anass.dao.IDao;
import anass.ext.DaoImplV2;
import anass.metier.MetierImpl;

public class Pres1 {
    public static void main(String[] args) {
        DaoImplV2 d = new DaoImplV2();
        MetierImpl metier = new MetierImpl(d);//Injection via constructeur par parametre
        System.out.println("Res = "+metier.calcul());
    }
}
