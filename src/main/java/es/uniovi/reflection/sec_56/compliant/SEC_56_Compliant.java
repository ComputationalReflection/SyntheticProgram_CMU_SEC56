package es.uniovi.reflection.sec_56.compliant;

import java.io.Serializable;
import java.io.File;

import java.util.Comparator;
import java.util.UUID;
import java.util.List;
import java.util.Random;
import java.io.StringWriter;
import javax.swing.JPanel;
import java.awt.Toolkit;

import java.io.FileReader;
import java.nio.file.Path;
import java.net.Socket;
import java.net.URLConnection;
import java.io.OutputStream;
import java.util.Scanner;
import java.util.ResourceBundle;
import java.sql.Connection;
import java.sql.ResultSet;
import java.util.concurrent.ExecutorService;
import java.awt.Desktop;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

import es.uniovi.reflection.sec_56.NotSerializedClass;
import es.uniovi.reflection.sec_56.noncompliant.BadlySerializedClass;
import es.uniovi.reflection.sec_56.CustomNamingContextImpl;
import es.uniovi.reflection.sec_56.CustomObjectReferenceFactoryImpl;
import es.uniovi.reflection.sec_56.CustomAbstractList;


public class SEC_56_Compliant<T> extends BadlySerializedClass implements Serializable {
    public transient File fileVar;
    private String strVar;
    private transient String tStrVar;

    private NotSerializedClass notSerializedClass;
    private WellSerializedClass wellSerializedClass;
    private BadlySerializedClass badlySerializedClass;

    public static File staticFileVar;
    private T genericVar;
    private Object objectVar;

    private double doubleVar;
    private Comparator<File> comparatorVar;

    private UUID uuidVar;
    private StringBuilder stringBuilderVar;
    private Serializable serializableVar;

    private int[] intArray;
    private WellSerializedClass[] wellSerializedClassArray;
    private List<Float> floatList;
    private List<WellSerializedClass> wellSerializedClassList;

    private static final File staticFinalFileVar = new File("path/to/the/file.txt");;
    private Colour colourVar = Colour.YELLOW;
    private JPanel jPanelVar;
    private Toolkit toolkitVar = Toolkit.getDefaultToolkit();
    private Random randomVar;
    private StringWriter stringWriterVar;
    private Path pathVar;
    private Socket socketVar;
    private URLConnection urlConnectionVar;
    private System systemVar;
    private Process processVar;
    private Thread threadVar;
    private OutputStream outputStreamVar;
    private Scanner scannerVar;
    private Connection connectionVar;
    private ResultSet resultSetVar;
    private ExecutorService executorServiceVar;
    private ResourceBundle resourceBundleVar;
    private Desktop desktopVar;
    public FileReader fileReaderVar;

    private es.uniovi.reflection.sec_56.compliant.File fakeFileVar;

    private List<File> filesList;
    private AbstractList<File> filesAbstractList;
    private Iterator<File> filesIterator;

    // Incompliant to Compliant
    protected transient final File finalFileVar = new File("path/to/the/file.txt");

    private transient CustomNamingContextImpl customNamingContextImplVar;
    private transient CustomObjectReferenceFactoryImpl customObjectReferenceFactoryImplVar;

    private transient File[] filesArray;
    private transient ArrayList<File> filesArrayList;
    private transient LinkedList<File> filesLinkedList;
    private transient Stack<File> filesStack;
    private CustomAbstractList<File> filesCustomAbstractList;

    void method() {
        class LocalClass implements Serializable{
            public transient File fileVar;
            void methodInsideLocalClass() {
                class LocalInsideAnotherLocalClass implements Serializable{
                    public transient File fileVar;
                }
            }
        }
    }

    public static void main(String[] args) {
        Serializable s = new Serializable() {
            private transient File fileVar;
        };
    }

    protected static class StaticInnerClass implements Serializable {
        private transient File staticInnerFileVar;
    }

    class InnerClass implements Serializable {
        private transient File innerFileVar;
    }
    // -----------------------

    static class NotImplementedSerializableStaticInnerClass {
        private File notImplementedSerializableStaticInnerFileVar;
    }

    class NotImplementedSerializableInnerClass {
        private File notImplementedSerializableInnerFileVar;
    }
}
