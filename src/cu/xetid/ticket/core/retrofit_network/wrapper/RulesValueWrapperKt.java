package cu.xetid.ticket.core.retrofit_network.wrapper;

/* JADX INFO: loaded from: classes.dex */
public final class RulesValueWrapperKt {
    public static final RulesValueDTO asObjectModel(String str) {
        if (str == null) {
            return null;
        }
        try {
            return RulesValueDTO.Companion.rulesValuesFormJson(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
