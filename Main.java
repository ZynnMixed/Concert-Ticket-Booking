public class Main {

    public static void main(String[] args) throws Exception {
        boolean runUnsafe = true;
        boolean runSafe = true;
        boolean guidedMode = args.length == 0;

        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("unsafe")) {
                runSafe = false;
            } else if (args[0].equalsIgnoreCase("safe")) {
                runUnsafe = false;
            }
        }

        new SimulationRunner().run(runUnsafe, runSafe, guidedMode);
    }
}
