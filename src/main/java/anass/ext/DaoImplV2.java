package anass.ext;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import anass.dao.IDao;

@Repository("d2")
public class DaoImplV2 implements IDao {


    @Override
    public double getData() {
        System.out.println("Version capteurs");
        double t = 23;

        return t;
    }
}
