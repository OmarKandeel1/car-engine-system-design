package engine;

public class EngineFactory {

    public static Engine createEngine(EngineType type) {
        return switch (type) {
            case GAS -> new GasEngine();
            case ELECTRIC -> new ElectricEngine();
            case HYBRID -> new HybridEngine();
        };
    }
}
