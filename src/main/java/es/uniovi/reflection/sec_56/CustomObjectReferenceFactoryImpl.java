package es.uniovi.reflection.sec_56;

import org.omg.PortableInterceptor.ObjectReferenceFactory;
import org.omg.PortableInterceptor.ObjectReferenceFactoryHelper;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Object;

public class CustomObjectReferenceFactoryImpl implements ObjectReferenceFactory {

    private ORB orb;

    public CustomObjectReferenceFactoryImpl(ORB orb) {
        this.orb = orb;
    }

    @Override
    public Object make_object(String repositoryId, byte[] objectId) {
        System.out.println("make_object called with repositoryId: " + repositoryId);
        System.out.println("objectId: " + new String(objectId));
        return null;
    }

    @Override
    public String[] _truncatable_ids() {
        return new String[]{};
    }
}
