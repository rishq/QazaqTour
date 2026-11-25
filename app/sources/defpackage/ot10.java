package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ot10 {
    public static final ot10 Activities;
    public static final ot10 Completed;
    public static final ot10 Feed;
    public static final ot10 None;
    public static final ot10 Photos;
    public static final ot10 Reviews;
    public static final /* synthetic */ ot10[] b;
    public static final /* synthetic */ yra c;

    static {
        ot10 ot10Var = new ot10("Activities", 0);
        Activities = ot10Var;
        ot10 ot10Var2 = new ot10("Completed", 1);
        Completed = ot10Var2;
        ot10 ot10Var3 = new ot10("None", 2);
        None = ot10Var3;
        ot10 ot10Var4 = new ot10("Photos", 3);
        Photos = ot10Var4;
        ot10 ot10Var5 = new ot10("Reviews", 4);
        Reviews = ot10Var5;
        ot10 ot10Var6 = new ot10("Feed", 5);
        Feed = ot10Var6;
        ot10[] ot10VarArr = {ot10Var, ot10Var2, ot10Var3, ot10Var4, ot10Var5, ot10Var6};
        b = ot10VarArr;
        c = new yra(ot10VarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static ot10 valueOf(String str) {
        return (ot10) Enum.valueOf(ot10.class, str);
    }

    public static ot10[] values() {
        return (ot10[]) b.clone();
    }
}
