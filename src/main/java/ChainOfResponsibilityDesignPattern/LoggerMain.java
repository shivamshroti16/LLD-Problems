package ChainOfResponsibilityDesignPattern;

public class LoggerMain {
    public static void main(String args[]){
        LogProcessor logObject = new InfoLogProcessor(new DebugLogProcessor(new ErrorLogProcessor(null)));

        logObject.log(LogProcessor.INFO,"This is Info log");
        logObject.log(LogProcessor.DEBUG,"This is Debug log");
        logObject.log(LogProcessor.ERROR,"This is Error log");

    }
}
