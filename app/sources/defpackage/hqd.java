package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hqd implements fqd {
    public final a61 a;
    public final b61 b;
    public final fzq c;
    public final lqd d;
    public final vz e;

    public hqd(a61 a61Var, b61 b61Var) {
        fzq fzqVar = iqd.a;
        lqd lqdVar = new lqd(iqd.b);
        new pk5((byte) 22);
        this.a = a61Var;
        this.b = b61Var;
        this.c = fzqVar;
        this.d = lqdVar;
        this.e = new vz(this, (byte) 9);
    }

    public final m510 a(j510 j510Var) {
        fzq fzqVar = this.c;
        um2 um2Var = new um2(this, j510Var, (byte) 5);
        synchronized (((s7x) fzqVar.c)) {
            m510 m510Var = (m510) ((onj) fzqVar.d).c(j510Var);
            if (m510Var != null) {
                if (m510Var.a()) {
                    return m510Var;
                }
            }
            try {
                m510 m510Var2 = (m510) um2Var.invoke(new um2(fzqVar, j510Var, (byte) 24));
                synchronized (((s7x) fzqVar.c)) {
                    try {
                        if (((onj) fzqVar.d).c(j510Var) == null && m510Var2.a()) {
                            ((onj) fzqVar.d).d(j510Var, m510Var2);
                        }
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return m510Var2;
            } catch (Exception e) {
                i1f.n("Could not load font", e);
                return null;
            }
        }
    }

    public final m510 b(gqd gqdVar, grd grdVar, int i, int i2) {
        int i3 = this.b.b;
        return a(new j510(gqdVar, (i3 == 0 || i3 == Integer.MAX_VALUE) ? grdVar : new grd(ixr.d(grdVar.b + i3, 1, 1000)), i, i2, null));
    }
}
