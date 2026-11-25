package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class un2 {
    public static final un2 DELETE;
    public static final un2 KEEP;
    public static final un2 SAVE;
    public static final /* synthetic */ un2[] b;
    public static final /* synthetic */ yra c;

    static {
        un2 un2Var = new un2("SAVE", 0);
        SAVE = un2Var;
        un2 un2Var2 = new un2("DELETE", 1);
        DELETE = un2Var2;
        un2 un2Var3 = new un2("KEEP", 2);
        KEEP = un2Var3;
        un2[] un2VarArr = {un2Var, un2Var2, un2Var3};
        b = un2VarArr;
        c = new yra(un2VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static un2 valueOf(String str) {
        return (un2) Enum.valueOf(un2.class, str);
    }

    public static un2[] values() {
        return (un2[]) b.clone();
    }
}
