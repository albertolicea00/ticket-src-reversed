package cu.xetid.ticket.core.retrofit_network.wrapper;

/** Kotlin file facade for the {@code String?.asObjectModel()} extension. */
public final class RulesValueWrapperKt {
    private RulesValueWrapperKt() { }

    /** Returns null for null input or any parse failure. */
    public static RulesValueDTO asObjectModel(String json) {
        if (json == null) return null;
        try {
            return RulesValueDTO.rulesValuesFormJson(json);
        } catch (Exception unused) {
            return null;
        }
    }
}
