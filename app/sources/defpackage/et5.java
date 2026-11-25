package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class et5 {
    public static final et5 CONF;
    public static final et5 JSON;
    public static final et5 PROPERTIES;
    public static final /* synthetic */ et5[] b;

    static {
        et5 et5Var = new et5("JSON", 0);
        JSON = et5Var;
        et5 et5Var2 = new et5("CONF", 1);
        CONF = et5Var2;
        et5 et5Var3 = new et5("PROPERTIES", 2);
        PROPERTIES = et5Var3;
        b = new et5[]{et5Var, et5Var2, et5Var3};
    }

    public static et5 valueOf(String str) {
        return (et5) Enum.valueOf(et5.class, str);
    }

    public static et5[] values() {
        return (et5[]) b.clone();
    }
}
