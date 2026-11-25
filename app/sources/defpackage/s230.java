package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s230 {
    public static final s230 CENTER;
    public static final s230 END;
    public static final s230 NONE;
    public static final s230 START;
    public static final /* synthetic */ s230[] b;

    static {
        s230 s230Var = new s230("NONE", 0);
        NONE = s230Var;
        s230 s230Var2 = new s230("START", 1);
        START = s230Var2;
        s230 s230Var3 = new s230("END", 2);
        END = s230Var3;
        s230 s230Var4 = new s230("CENTER", 3);
        CENTER = s230Var4;
        b = new s230[]{s230Var, s230Var2, s230Var3, s230Var4};
    }

    public static s230 valueOf(String str) {
        return (s230) Enum.valueOf(s230.class, str);
    }

    public static s230[] values() {
        return (s230[]) b.clone();
    }
}
