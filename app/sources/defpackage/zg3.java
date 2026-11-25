package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zg3 {
    public static final zg3 Activities;
    public static final zg3 Photos;
    public static final zg3 Reviews;
    public static final /* synthetic */ zg3[] b;
    public static final /* synthetic */ yra c;

    static {
        zg3 zg3Var = new zg3("Reviews", 0);
        Reviews = zg3Var;
        zg3 zg3Var2 = new zg3("Photos", 1);
        Photos = zg3Var2;
        zg3 zg3Var3 = new zg3("Activities", 2);
        Activities = zg3Var3;
        zg3[] zg3VarArr = {zg3Var, zg3Var2, zg3Var3};
        b = zg3VarArr;
        c = new yra(zg3VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static zg3 valueOf(String str) {
        return (zg3) Enum.valueOf(zg3.class, str);
    }

    public static zg3[] values() {
        return (zg3[]) b.clone();
    }
}
