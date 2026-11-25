package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a810 {
    public static final a810 Error;
    public static final a810 Info;
    public static final /* synthetic */ a810[] b;
    public static final /* synthetic */ yra c;

    static {
        a810 a810Var = new a810("Info", 0);
        Info = a810Var;
        a810 a810Var2 = new a810("Error", 1);
        Error = a810Var2;
        a810[] a810VarArr = {a810Var, a810Var2};
        b = a810VarArr;
        c = new yra(a810VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static a810 valueOf(String str) {
        return (a810) Enum.valueOf(a810.class, str);
    }

    public static a810[] values() {
        return (a810[]) b.clone();
    }
}
