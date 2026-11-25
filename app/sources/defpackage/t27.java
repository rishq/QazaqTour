package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class t27 {
    public static final s27 Companion;
    public static final t27 Lifetime;
    public static final t27 Month;
    public static final t27 Year;
    public static final xvh b;
    public static final /* synthetic */ t27[] c;
    public static final /* synthetic */ yra d;

    static {
        t27 t27Var = new t27("Year", 0);
        Year = t27Var;
        t27 t27Var2 = new t27("Month", 1);
        Month = t27Var2;
        t27 t27Var3 = new t27("Lifetime", 2);
        Lifetime = t27Var3;
        t27[] t27VarArr = {t27Var, t27Var2, t27Var3};
        c = t27VarArr;
        d = new yra(t27VarArr);
        Companion = new s27();
        b = myh.a(f2i.PUBLICATION, new nj5((byte) 26));
    }

    public static wra getEntries() {
        return d;
    }

    public static t27 valueOf(String str) {
        return (t27) Enum.valueOf(t27.class, str);
    }

    public static t27[] values() {
        return (t27[]) c.clone();
    }
}
