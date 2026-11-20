package recipe.usecases;

import java.lang.instrument.Instrumentation;

public class AgentExample {

	public static void agentmain(String agentArgs) {
        System.out.println("Agentmain method called without Instrumentation argument. Agent Args: " + agentArgs);
    }

    public static void agentmain(String agentArgs, Instrumentation inst) {
        System.out.println("Agentmain method called with Instrumentation argument. Agent Args: " + agentArgs);
    }

    public static void premain(String agentArgs) {
        System.out.println("Premain method called without Instrumentation argument. Agent Args: " + agentArgs);
    }

    public static void premain(String agentArgs, Instrumentation inst) {
        System.out.println("Premain method called with Instrumentation argument. Agent Args: " + agentArgs);
    }

    public static void main(String[] args) {
        System.out.println("Main method called.");
    }
}
