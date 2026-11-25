package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f8w {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        vu9 vu9Var = wu9.c;
        a = bb20.G0(1, cv9.HOURS);
    }

    public static boolean a(j70 j70Var, kpc kpcVar, thj thjVar) {
        Object fctVar;
        kpcVar.getClass();
        thjVar.getClass();
        if (thjVar instanceof bi00) {
            return true;
        }
        if (thjVar instanceof di00) {
            return false;
        }
        if (!(thjVar instanceof ci00)) {
            k530.a();
            return false;
        }
        if (j70Var == null) {
            return true;
        }
        String str = j70Var.b;
        try {
            ect ectVar = gct.c;
            fctVar = Long.valueOf(hyg.c(str));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        long jLongValue = gct.b(fctVar) == null ? ((Number) fctVar).longValue() : 0L;
        vu9 vu9Var = wu9.c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        cv9 cv9Var = cv9.MILLISECONDS;
        return wu9.c(wu9.m(bb20.H0(jCurrentTimeMillis, cv9Var), bb20.H0(jLongValue, cv9Var)), a) >= 0 || kpcVar.a > j70Var.a;
    }
}
