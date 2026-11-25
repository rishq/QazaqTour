package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c89 extends q3 {
    public final iu m;
    public final umr n;
    public final c79 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public c89(iu iuVar, umr umrVar, int i) {
        sc20 sc20Var;
        b79 b79Var = (b79) iuVar.a;
        fcj fcjVar = b79Var.a;
        eh8 eh8Var = (eh8) iuVar.c;
        yg1 yg1Var = ofj.d;
        ckl cklVarY = szr.y((dkl) iuVar.b, umrVar.f);
        tmr tmrVar = umrVar.h;
        tmrVar.getClass();
        int i2 = jnr.c[tmrVar.ordinal()];
        if (i2 == 1) {
            sc20Var = sc20.IN_VARIANCE;
        } else if (i2 == 2) {
            sc20Var = sc20.OUT_VARIANCE;
        } else {
            if (i2 != 3) {
                k530.a();
                throw null;
            }
            sc20Var = sc20.INVARIANT;
        }
        super(i, yg1Var, eh8Var, fcjVar, cklVarY, sc20Var, umrVar.g);
        this.m = iuVar;
        this.n = umrVar;
        this.o = new c79(b79Var.a, new e6(this, (byte) 22));
    }

    @Override // defpackage.df1, defpackage.bf1
    public final zg1 getAnnotations() {
        return this.o;
    }

    @Override // defpackage.k6
    public final List s0() {
        iu iuVar = this.m;
        List listP0 = c8j.p0(this.n, (p410) iuVar.d);
        if (listP0.isEmpty()) {
            int i = y69.a;
            z9l z9lVarC = w69.c(this);
            z9lVarC.getClass();
            return a.c(z9lVarC.d().n());
        }
        List list = listP0;
        d310 d310Var = (d310) iuVar.h;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d310Var.g((pmr) it.next()));
        }
        return arrayList;
    }
}
