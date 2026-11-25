package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class tqv {
    public static final tqv BACKGROUND;
    public static final sqv Companion;
    public static final tqv FOREGROUND;
    public static final tqv UNKNOWN;
    public static final xvh b;
    public static final /* synthetic */ tqv[] c;
    public static final /* synthetic */ yra d;

    static {
        tqv tqvVar = new tqv("FOREGROUND", 0);
        FOREGROUND = tqvVar;
        tqv tqvVar2 = new tqv("BACKGROUND", 1);
        BACKGROUND = tqvVar2;
        tqv tqvVar3 = new tqv("UNKNOWN", 2);
        UNKNOWN = tqvVar3;
        tqv[] tqvVarArr = {tqvVar, tqvVar2, tqvVar3};
        c = tqvVarArr;
        d = new yra(tqvVarArr);
        Companion = new sqv();
        b = myh.a(f2i.PUBLICATION, new kqv((byte) 7));
    }

    public static wra getEntries() {
        return d;
    }

    public static tqv valueOf(String str) {
        return (tqv) Enum.valueOf(tqv.class, str);
    }

    public static tqv[] values() {
        return (tqv[]) c.clone();
    }
}
