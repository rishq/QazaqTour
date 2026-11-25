package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nz3 {
    public final ArrayList a;
    public final int b;
    public final boolean c;
    public long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;

    public nz3(ni50 ni50Var) {
        this.d = 0L;
        this.a = ni50Var.g;
        this.e = Collections.unmodifiableSet(ni50Var.a);
        this.f = ni50Var.b;
        Collections.unmodifiableMap(ni50Var.c);
        this.b = ni50Var.h;
        this.g = Collections.unmodifiableSet(ni50Var.d);
        this.h = ni50Var.e;
        this.i = Collections.unmodifiableSet(ni50Var.f);
        this.c = ni50Var.i;
    }

    public lpi a(int i) {
        dmv dmvVar = (dmv) this.e;
        boolean zIsEmpty = this.a.isEmpty();
        dfg dfgVar = dfg.d;
        if (zIsEmpty) {
            return dfgVar;
        }
        lpi lpiVar = dfgVar;
        if (((lz3) this.i).b()) {
            ky3 ky3Var = (ky3) this.g;
            pz3 pz3Var = new pz3(null);
            ky3Var.k(pz3Var);
            s41 s41Var = new s41(ky3Var, pz3Var, (byte) 20);
            dmv dmvVar2 = ky3Var.c;
            ww3 ww3Var = pz3Var.b;
            ww3Var.c.k(s41Var, dmvVar2);
            lpiVar = ww3Var;
        }
        return k4q.c0(k4q.c0(u5e.a(lpiVar), new kz3(i, this), dmvVar), new pe(this, (byte) 28), dmvVar);
    }

    public nz3(int i, dmv dmvVar, dif difVar, ky3 ky3Var, boolean z, qop qopVar) {
        this.d = 1000000000L;
        this.a = new ArrayList();
        this.i = new lz3(this);
        this.b = i;
        this.e = dmvVar;
        this.f = difVar;
        this.g = ky3Var;
        this.c = z;
        this.h = qopVar;
    }
}
