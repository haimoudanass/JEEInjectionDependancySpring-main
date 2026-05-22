package anass.metier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


import org.springframework.stereotype.Service;

import anass.dao.DaoImpl;
import anass.dao.IDao;
@Service("m")
public class MetierImpl implements IMetier {
@Autowired @Qualifier("d2")
private IDao dao;//couplage faible

    public MetierImpl(IDao dao){
        this.dao = dao; //injection avec un constructeur par parametre
    }
    public MetierImpl(){

    }


    @Override
    public double calcul() {
        double t = dao.getData();
        double res = t*12;
        return res;
    }
    public void setDao(IDao dao){
    this.dao = dao;
    } //on peut injecter avec un setter
}
