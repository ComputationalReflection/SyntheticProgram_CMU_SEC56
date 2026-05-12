package es.uniovi.reflection.sec_56.compliant;

import org.omg.PortableInterceptor.ObjectReferenceFactory;
import es.uniovi.reflection.sec_56.noncompliant.BadlySerializedClass;

public class SEC_56_Compliant_IndirectlyImplementsSerializable extends BadlySerializedClass{
    public transient ObjectReferenceFactory objectReferenceFactoryVar;
}
