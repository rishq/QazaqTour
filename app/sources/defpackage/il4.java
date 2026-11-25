package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class il4 {
    public static final il4 Body;
    public static final il4 EndIcon;
    public static final /* synthetic */ il4[] b;
    public static final /* synthetic */ yra c;

    static {
        il4 il4Var = new il4("Body", 0);
        Body = il4Var;
        il4 il4Var2 = new il4("EndIcon", 1);
        EndIcon = il4Var2;
        il4[] il4VarArr = {il4Var, il4Var2};
        b = il4VarArr;
        c = new yra(il4VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static il4 valueOf(String str) {
        return (il4) Enum.valueOf(il4.class, str);
    }

    public static il4[] values() {
        return (il4[]) b.clone();
    }
}
