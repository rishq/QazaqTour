package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l1z {
    public static final bx9 a = new bx9(new ery((byte) 1), (byte) 0);
    public static final bx9 b = new bx9(new ery((byte) 2), (byte) 0);

    public static final void a(ozq ozqVar, k98 k98Var, gh5 gh5Var, rk5 rk5Var, int i) {
        ozqVar.getClass();
        k98Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1131216011);
        int i2 = (wceVar.h(ozqVar) ? 4 : 2) | i | (wceVar.h(k98Var) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            isg.c(new cor[]{a.a(ozqVar), b.a(k98Var)}, szr.K(-1459592885, wceVar, new zom(gh5Var, (byte) 10)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(ozqVar, k98Var, gh5Var, i, (byte) 4);
        }
    }
}
