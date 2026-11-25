package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ly6 {
    public static final /* synthetic */ dgh[] g = {new khl(ly6.class, "dismissalCount", "getDismissalCount()I", 0), new khl(ly6.class, "sessionsSinceDismissal", "getSessionsSinceDismissal()I", 0), new khl(ly6.class, "expirationDate", "getExpirationDate()J", 0), new khl(ly6.class, "cropActivityOpened", "getCropActivityOpened()Z", 0), new khl(ly6.class, "showTooltip", "getShowTooltip()Z", 0)};
    public static final long h;
    public static final np i;
    public static final np j;
    public static final np k;
    public static final np l;
    public final g4y a;
    public final v0s b;
    public final v0s c;
    public final v0s d;
    public final v0s e;
    public final v0s f;

    static {
        vu9 vu9Var = wu9.c;
        h = wu9.f(bb20.G0(180, cv9.DAYS));
        i = new np((byte) 7);
        j = new np((byte) 9);
        k = new np((byte) 8);
        l = new np((byte) 6);
    }

    public ly6(ozq ozqVar, g4y g4yVar) {
        ozqVar.getClass();
        g4yVar.getClass();
        this.a = g4yVar;
        kzq kzqVar = kzq.Apply;
        this.b = ozqVar.c(i, 0, kzqVar);
        this.c = ozqVar.c(j, 0, kzqVar);
        this.d = ozqVar.c(k, 0L, kzqVar);
        this.e = ozqVar.c(l, Boolean.FALSE, kzqVar);
        this.f = ozqVar.c(i4z.d, Boolean.TRUE, kzqVar);
    }

    public final int a() {
        return ((Number) this.b.getValue(this, g[0])).intValue();
    }

    public final boolean b() {
        dgh[] dghVarArr = g;
        dgh dghVar = dghVarArr[2];
        v0s v0sVar = this.d;
        long jLongValue = ((Number) v0sVar.getValue(this, dghVar)).longValue();
        g4y g4yVar = this.a;
        if (jLongValue == 0) {
            ((duy) g4yVar).getClass();
            v0sVar.setValue(this, dghVarArr[2], Long.valueOf(System.currentTimeMillis() + h));
        }
        ((duy) g4yVar).getClass();
        if (System.currentTimeMillis() > ((Number) v0sVar.getValue(this, dghVarArr[2])).longValue() || ((Boolean) this.e.getValue(this, dghVarArr[3])).booleanValue() || a() >= 2) {
            return false;
        }
        if (a() > 0 && ((Number) this.c.getValue(this, dghVarArr[1])).intValue() < 3) {
            return false;
        }
        this.f.setValue(this, dghVarArr[4], Boolean.TRUE);
        return true;
    }
}
