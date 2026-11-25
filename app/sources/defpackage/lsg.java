package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lsg {
    public static final lsg BAD_CONFIG;
    public static final lsg OK;
    public static final /* synthetic */ lsg[] b;

    static {
        lsg lsgVar = new lsg("OK", 0);
        OK = lsgVar;
        lsg lsgVar2 = new lsg("BAD_CONFIG", 1);
        BAD_CONFIG = lsgVar2;
        b = new lsg[]{lsgVar, lsgVar2};
    }

    public static lsg valueOf(String str) {
        return (lsg) Enum.valueOf(lsg.class, str);
    }

    public static lsg[] values() {
        return (lsg[]) b.clone();
    }
}
