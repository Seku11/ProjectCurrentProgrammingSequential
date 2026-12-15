package WithoutSincronization.util;

import java.text.SimpleDateFormat;

public class Logger {

    private static final String Red = "\u001B[31m";
    private static final String Cyan = "\u001B[34m";
    private static final String Green = "\u001B[32m";
    private static final String Yellow = "\u001B[33m";
    private static final String Reset = "\u001B[0m";


    private static final SimpleDateFormat format = new SimpleDateFormat( "yyyy-MM-dd hh:mm:ss");


    private enum Loglevel {
        Error,
        Warn,
        Info,
        Debug,
    }


    private static void log(String message, Loglevel level){

        String dataTime = format.format(System.currentTimeMillis());
        String name =Thread.currentThread().getName();

        String messagePrefix = "{" + dataTime + "}" + "[" + name + "]" + level + ": " ;

        switch (level){
            case Error ->messagePrefix = Red + messagePrefix + Reset;
            case Warn ->messagePrefix = Yellow + messagePrefix + Reset;
            case Info ->messagePrefix = Green + messagePrefix + Reset;
            case Debug ->messagePrefix = Cyan + messagePrefix + Reset;
        }

        System.out.println(messagePrefix + message);
    }

    // make all the things private and create the getters
    // simplify calling another method
    // not getter btw
    public static void error (String message){
        log(message, Loglevel.Error);
    }

    public static void warn (String message){
        log(message, Loglevel.Warn);
    }

    public static void info (String message){
        log(message, Loglevel.Info);
    }

    public static void debug (String message){
        log(message, Loglevel.Debug);
    }

}
