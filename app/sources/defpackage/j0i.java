package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j0i extends n7l implements zhv {
    public Function0 p;
    public d0i q;
    public lbo r;
    public boolean s;
    public byu t;
    public final h0i u = new h0i(this, (byte) 0);
    public h0i v;

    public j0i(Function0 function0, d0i d0iVar, lbo lboVar, boolean z) {
        this.p = function0;
        this.q = d0iVar;
        this.r = lboVar;
        this.s = z;
        c1();
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        jiv.o(mivVar);
        mivVar.d(hiv.N, this.u);
        lbo lboVar = this.r;
        lbo lboVar2 = lbo.Vertical;
        byu byuVar = this.t;
        if (lboVar == lboVar2) {
            if (byuVar == null) {
                Intrinsics.l("scrollAxisRange");
                throw null;
            }
            liv livVar = hiv.w;
            dgh dghVar = jiv.a[13];
            mivVar.d(livVar, byuVar);
        } else {
            if (byuVar == null) {
                Intrinsics.l("scrollAxisRange");
                throw null;
            }
            liv livVar2 = hiv.v;
            dgh dghVar2 = jiv.a[12];
            mivVar.d(livVar2, byuVar);
        }
        h0i h0iVar = this.v;
        if (h0iVar != null) {
            mivVar.d(vhv.f, new j7(null, h0iVar));
        }
        mivVar.d(vhv.C, new j7(null, new mng(new i0i(this, (byte) 2), (byte) 17)));
        jiv.e(mivVar, this.q.c());
    }

    public final void c1() {
        this.t = new byu(new i0i(this, (byte) 0), new i0i(this, (byte) 1));
        this.v = this.s ? new h0i(this, (byte) 1) : null;
    }
}
