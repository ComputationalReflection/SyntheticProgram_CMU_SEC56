package es.uniovi.reflection.sec_56;

import org.omg.CosNaming.*;
import org.omg.CORBA.*;
import es.uniovi.reflection.sec_56.CustomAbstractNamingContextImpl;

public class CustomNamingContextImpl extends CustomAbstractNamingContextImpl {
    @Override
    public void bind(NameComponent[] n, org.omg.CORBA.Object obj) {
        System.out.println("bind from subclass");
    }
}
