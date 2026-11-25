package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nyu extends n7l implements suh, zhv {
    public zyu p;
    public boolean q;

    public nyu(zyu zyuVar, boolean z) {
        this.p = zyuVar;
        this.q = z;
    }

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        if (!this.q) {
            i = Integer.MAX_VALUE;
        }
        return znkVar.B(i);
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        if (!this.q) {
            i = Integer.MAX_VALUE;
        }
        return znkVar.c(i);
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        if (this.q) {
            i = Integer.MAX_VALUE;
        }
        return znkVar.G(i);
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        jiv.o(mivVar);
        final byte b = 0;
        final byte b2 = 1;
        byu byuVar = new byu(new Function0(this) { // from class: myu
            public final /* synthetic */ nyu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iG;
                byte b3 = b;
                nyu nyuVar = this.c;
                switch (b3) {
                    case 0:
                        iG = nyuVar.p.g();
                        break;
                    default:
                        iG = nyuVar.p.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        }, new Function0(this) { // from class: myu
            public final /* synthetic */ nyu c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iG;
                byte b3 = b2;
                nyu nyuVar = this.c;
                switch (b3) {
                    case 0:
                        iG = nyuVar.p.g();
                        break;
                    default:
                        iG = nyuVar.p.f();
                        break;
                }
                return Float.valueOf(iG);
            }
        });
        if (this.q) {
            liv livVar = hiv.w;
            dgh dghVar = jiv.a[13];
            mivVar.d(livVar, byuVar);
        } else {
            liv livVar2 = hiv.v;
            dgh dghVar2 = jiv.a[12];
            mivVar.d(livVar2, byuVar);
        }
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        e78.m(j, this.q ? lbo.Vertical : lbo.Horizontal);
        jdq jdqVarS = znkVar.S(b96.a(j, 0, this.q ? b96.h(j) : Integer.MAX_VALUE, 0, this.q ? Integer.MAX_VALUE : b96.g(j), 5));
        int i = jdqVarS.b;
        int iH = b96.h(j);
        if (i > iH) {
            i = iH;
        }
        int i2 = jdqVarS.c;
        int iG = b96.g(j);
        if (i2 > iG) {
            i2 = iG;
        }
        int i3 = jdqVarS.c - i2;
        int i4 = jdqVarS.b - i;
        if (!this.q) {
            i3 = i4;
        }
        zyu zyuVar = this.p;
        zyuVar.e.h(i3);
        wpw wpwVarV = eo1.v();
        Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
        wpw wpwVarC = eo1.C(wpwVarV);
        try {
            if (zyuVar.g() > i3) {
                zyuVar.a.h(i3);
            }
            Unit unit = Unit.a;
            eo1.H(wpwVarV, wpwVarC, function1E);
            this.p.b.h(this.q ? i2 : i);
            this.p.c.h(this.q ? jdqVarS.c : jdqVarS.b);
            return ook.w0(ookVar, i, i2, new mbf(this, i3, jdqVarS, (byte) 7));
        } catch (Throwable th) {
            eo1.H(wpwVarV, wpwVarC, function1E);
            throw th;
        }
    }

    public final void c1(zyu zyuVar) {
        this.p = zyuVar;
    }

    public final void d1(boolean z) {
        this.q = z;
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        if (this.q) {
            i = Integer.MAX_VALUE;
        }
        return znkVar.M(i);
    }
}
