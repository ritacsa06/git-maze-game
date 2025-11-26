import java.io.IOException;

public class Application {

    public static void main(String[] args) throws IOException, InterruptedException, CloneNotSupportedException, ClassNotFoundException {
        ModuleLayer.Controller controller = new ModuleLayer.Controller(new FactoryState());
        controller.start();
    }
}