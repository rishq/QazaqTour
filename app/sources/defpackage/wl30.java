package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wl30 {
    public static final wl30 b;
    public static final /* synthetic */ wl30[] c;

    static {
        wl30 wl30Var = new wl30("ADVANCED_SIGNALS_COLLECTION", 0);
        b = wl30Var;
        c = new wl30[]{wl30Var};
    }

    public static wl30 valueOf(String str) {
        return (wl30) Enum.valueOf(wl30.class, str);
    }

    public static wl30[] values() {
        return (wl30[]) c.clone();
    }

    public final String b() {
        return "co.datadome.sdk.advanced_signals_collection";
    }
}
