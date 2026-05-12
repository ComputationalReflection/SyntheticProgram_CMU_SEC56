package es.uniovi.reflection.sec_56.noncompliant;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

import java.io.Serializable;
import java.io.File;

import es.uniovi.reflection.sec_56.NotSerializedClass;
import es.uniovi.reflection.sec_56.CustomNamingContextImpl;
import es.uniovi.reflection.sec_56.CustomObjectReferenceFactoryImpl;


public class SEC_56_Noncompliant extends NotSerializedClass implements Serializable{
    public File fileVar;

    protected final File finalFileVar = new File("path/to/the/file.txt");

    private CustomNamingContextImpl customNamingContextImplVar;
    private CustomObjectReferenceFactoryImpl customObjectReferenceFactoryImplVar;

    private File[] filesArray;





    void method() {
        class LocalClass implements Serializable{
            public File fileVar;
            void methodInsideLocalClass() {
                class LocalInsideAnotherLocalClass implements Serializable{
                    public File fileVar;
                }
            }
        }
    }

    public static void main(String[] args) {
        Serializable s = new Serializable() {
            private File anonymousClassFileVar;
        };
    }

    protected static class StaticInnerClass implements Serializable {
        private File staticInnerFileVar;
    }

    class InnerClass implements Serializable{
        private File innerFileVar;
    }
}
