package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s14 {
    public static final s14 ERROR;
    public static final /* synthetic */ s14[] b;

    static {
        s14 s14Var = new s14("ERROR", 0);
        ERROR = s14Var;
        b = new s14[]{s14Var};
    }

    public static s14 valueOf(String str) {
        return (s14) Enum.valueOf(s14.class, str);
    }

    public static s14[] values() {
        return (s14[]) b.clone();
    }
}
