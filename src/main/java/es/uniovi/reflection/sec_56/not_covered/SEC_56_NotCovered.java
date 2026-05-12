package es.uniovi.reflection.sec_56.not_covered;

import es.uniovi.reflection.sec_56.CustomAbstractList;
import es.uniovi.reflection.sec_56.CustomNamingContextImpl;
import es.uniovi.reflection.sec_56.CustomObjectReferenceFactoryImpl;
import es.uniovi.reflection.sec_56.NotSerializedClass;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class SEC_56_NotCovered extends NotSerializedClass implements Serializable{

    private ArrayList<File> filesArrayList;
    private LinkedList<File> filesLinkedList;
    private Stack<File> filesStack;

}
