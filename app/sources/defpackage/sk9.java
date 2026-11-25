package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class sk9 extends d0a {
    public qk9 k;
    public hpk l;
    public rk9 m;

    public sk9(String str) {
        HashMap map = c6y.k;
        c6y c6yVar = (c6y) map.get("#root");
        if (c6yVar == null) {
            String strK = syi.K("#root");
            tb20.I(strK);
            c6yVar = (c6y) map.get(syi.K(strK));
            if (c6yVar == null) {
                c6yVar = new c6y(strK);
                c6yVar.d = false;
            }
        }
        super(c6yVar, str, null);
        this.k = new qk9();
        this.m = rk9.noQuirks;
        this.l = new hpk(new c2g());
    }

    @Override // defpackage.d0a
    /* JADX INFO: renamed from: B */
    public final d0a clone() {
        sk9 sk9Var = (sk9) super.clone();
        sk9Var.k = this.k.clone();
        return sk9Var;
    }

    public final d0a L() {
        d0a d0aVarY;
        Iterator it = A().iterator();
        do {
            if (!it.hasNext()) {
                d0aVarY = y("html");
                break;
            }
            d0aVarY = (d0a) it.next();
        } while (!d0aVarY.e.c.equals("html"));
        for (d0a d0aVar : d0aVarY.A()) {
            if ("body".equals(d0aVar.e.c) || "frameset".equals(d0aVar.e.c)) {
                return d0aVar;
            }
        }
        return d0aVarY.y("body");
    }

    @Override // defpackage.d0a, defpackage.m4n
    /* JADX INFO: renamed from: clone */
    public final Object g() {
        sk9 sk9Var = (sk9) super.clone();
        sk9Var.k = this.k.clone();
        return sk9Var;
    }

    @Override // defpackage.d0a, defpackage.m4n
    public final m4n g() {
        sk9 sk9Var = (sk9) super.clone();
        sk9Var.k = this.k.clone();
        return sk9Var;
    }

    @Override // defpackage.d0a, defpackage.m4n
    public final String o() {
        return "#document";
    }

    @Override // defpackage.m4n
    public final String p() {
        sk9 sk9Var;
        StringBuilder sbB = hdx.b();
        int size = this.g.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            m4n m4nVar = (m4n) this.g.get(i);
            m4n m4nVarW = m4nVar.w();
            sk9Var = m4nVarW instanceof sk9 ? (sk9) m4nVarW : null;
            if (sk9Var == null) {
                sk9Var = new sk9("");
            }
            swi.Q(new p9b(sbB, sk9Var.k), m4nVar);
            i++;
        }
        String strG = hdx.g(sbB);
        m4n m4nVarW2 = w();
        sk9Var = m4nVarW2 instanceof sk9 ? (sk9) m4nVarW2 : null;
        if (sk9Var == null) {
            sk9Var = new sk9("");
        }
        sk9Var.k.getClass();
        return strG.trim();
    }
}
