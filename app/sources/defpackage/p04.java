package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class p04 {
    public static final p04 CANCELED;
    public static final p04 ENDED;
    public static final /* synthetic */ p04[] b;

    static {
        p04 p04Var = new p04("CANCELED", 0);
        CANCELED = p04Var;
        p04 p04Var2 = new p04("ENDED", 1);
        ENDED = p04Var2;
        b = new p04[]{p04Var, p04Var2};
    }

    public static p04 valueOf(String str) {
        return (p04) Enum.valueOf(p04.class, str);
    }

    public static p04[] values() {
        return (p04[]) b.clone();
    }
}
