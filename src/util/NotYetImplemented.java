package util;

public class NotYetImplemented extends RuntimeException {
    public NotYetImplemented() {
        StackWalker.StackFrame frame = StackWalker.getInstance().walk(s -> s.skip(1).findFirst().get());
        super("Metoda " + frame.getClassName() + "#" + frame.getMethodName() + "() este nie je hotova!");
    }
}
