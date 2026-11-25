package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w66 implements zgj {
    public static final w66 b;
    public sgj a;

    static {
        w66 w66Var = new w66();
        w66Var.a = sgj.INFO;
        b = w66Var;
    }

    public final void a(sgj sgjVar, String str) {
        if (this.a.compareTo(sgjVar) <= 0) {
            System.out.println((Object) str);
        }
    }

    @Override // defpackage.zgj
    public final void debug(String str) {
        a(sgj.DEBUG, str);
    }

    @Override // defpackage.zgj
    public final void error(String str) {
        a(sgj.ERROR, str);
    }

    @Override // defpackage.zgj
    public final void warn(String str) {
        str.getClass();
        a(sgj.WARN, str);
    }
}
