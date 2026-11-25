package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.IOException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xs3 implements mzn {
    public boolean b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk
    public void a() {
        k6l k6lVar = (k6l) this.f;
        d74 d74Var = (d74) this.e;
        if (this.b) {
            if (d74Var.p() instanceof q6n) {
                ect ectVar = gct.c;
                d74Var.resumeWith(this.d);
                return;
            }
            return;
        }
        if (k6lVar == k6l.FIRST_OR_DEFAULT) {
            ect ectVar2 = gct.c;
            d74Var.resumeWith(null);
        } else if (d74Var.p() instanceof q6n) {
            ect ectVar3 = gct.c;
            d74Var.resumeWith(new fct(new NoSuchElementException("No value received via onNext for " + k6lVar)));
        }
    }

    public void b() {
        synchronized (((ys3) this.f)) {
            if (this.b) {
                return;
            }
            this.b = true;
            ua20.d((ygw) this.d);
            try {
                ((oh9) this.c).a();
            } catch (IOException unused) {
            }
        }
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void c(cj9 cj9Var) {
        this.c = cj9Var;
        ((d74) this.e).i(new j1(cj9Var, (byte) 9));
    }

    public int d() {
        return ((hqw) this.c).g();
    }

    public int e() {
        return ((hqw) this.d).g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int f(s39 s39Var, a41 a41Var, boolean z) {
        int i;
        Object[] objArr;
        int i2;
        int i3;
        wuf wufVar = (wuf) this.d;
        bvf bvfVar = (bvf) this.f;
        if (this.b) {
            return 0;
        }
        try {
            this.b = true;
            dyg dygVarD = ((c6j) this.e).D(s39Var, a41Var);
            qjj qjjVar = (qjj) dygVarD.d;
            int i4 = qjjVar.i();
            while (true) {
                if (i >= i4) {
                    objArr = true;
                    break;
                }
                ssq ssqVar = (ssq) qjjVar.j(i);
                i = (ssqVar.d || ssqVar.h) ? 0 : i + 1;
                objArr = false;
                break;
            }
            int i5 = qjjVar.i();
            for (int i6 = 0; i6 < i5; i6++) {
                ssq ssqVar2 = (ssq) qjjVar.j(i6);
                if (objArr != false || a930.s(ssqVar2)) {
                    ((bvh) this.c).B(ssqVar2.c, bvfVar, ssqVar2.i, true);
                    if (!bvfVar.b.j()) {
                        wufVar.a(ssqVar2.a, a930.s(ssqVar2), bvfVar);
                        bvfVar.clear();
                    }
                }
            }
            boolean zB = wufVar.b(dygVarD, z);
            if (dygVarD.c) {
                i2 = 0;
                break;
            }
            int i7 = qjjVar.i();
            int i8 = 0;
            while (true) {
                if (i8 >= i7) {
                    i2 = 0;
                    break;
                }
                ssq ssqVar3 = (ssq) qjjVar.j(i8);
                if (!z1o.d(a930.N(ssqVar3, true), 0L) && ssqVar3.b()) {
                    i2 = 1;
                    break;
                }
                i8++;
            }
            int i9 = qjjVar.i();
            for (int i10 = 0; i10 < i9; i10++) {
                if (((ssq) qjjVar.j(i10)).b()) {
                    i3 = 1;
                    return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
                }
            }
            i3 = 0;
            return (zB ? 1 : 0) | (i2 << 1) | (i3 << 2);
        } finally {
            this.b = false;
        }
    }

    @Override // defpackage.mzn
    public void g(Object obj) {
        d74 d74Var = (d74) this.e;
        k6l k6lVar = (k6l) this.f;
        int i = qeu.a[k6lVar.ordinal()];
        if (i == 1 || i == 2) {
            if (this.b) {
                return;
            }
            this.b = true;
            ect ectVar = gct.c;
            d74Var.resumeWith(obj);
            cj9 cj9Var = (cj9) this.c;
            if (cj9Var != null) {
                cj9Var.dispose();
                return;
            } else {
                Intrinsics.l("subscription");
                throw null;
            }
        }
        if (i != 3 && i != 4) {
            k530.a();
            return;
        }
        if (k6lVar != k6l.SINGLE || !this.b) {
            this.d = obj;
            this.b = true;
            return;
        }
        if (d74Var.p() instanceof q6n) {
            ect ectVar2 = gct.c;
            d74Var.resumeWith(new fct(new IllegalArgumentException("More than one onNext value for " + k6lVar)));
        }
        cj9 cj9Var2 = (cj9) this.c;
        if (cj9Var2 != null) {
            cj9Var2.dispose();
        } else {
            Intrinsics.l("subscription");
            throw null;
        }
    }

    public void h(int i, int i2) {
        if (i < 0.0f) {
            jmg.a("Index should be non-negative (" + i + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        ((hqw) this.c).h(i);
        ((ozh) this.f).c(i);
        ((hqw) this.d).h(i2);
    }

    @Override // defpackage.mzn, defpackage.oe5, defpackage.hnk, defpackage.hfw
    public void onError(Throwable th) {
        d74 d74Var = (d74) this.e;
        ect ectVar = gct.c;
        d74Var.resumeWith(hzg.p(th));
    }
}
