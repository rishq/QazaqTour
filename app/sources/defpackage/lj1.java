package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class lj1 {
    public static final kj1 Companion;
    public static final lj1 Rei;
    public static final lj1 Retention30;
    public static final xvh b;
    public static final /* synthetic */ lj1[] c;
    public static final /* synthetic */ yra d;

    static {
        lj1 lj1Var = new lj1("Retention30", 0);
        Retention30 = lj1Var;
        lj1 lj1Var2 = new lj1("Rei", 1);
        Rei = lj1Var2;
        lj1[] lj1VarArr = {lj1Var, lj1Var2};
        c = lj1VarArr;
        d = new yra(lj1VarArr);
        Companion = new kj1();
        b = myh.a(f2i.PUBLICATION, new u6((byte) 27));
    }

    public static wra getEntries() {
        return d;
    }

    public static lj1 valueOf(String str) {
        return (lj1) Enum.valueOf(lj1.class, str);
    }

    public static lj1[] values() {
        return (lj1[]) c.clone();
    }
}
