package defpackage;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kr9 extends n7l implements suh {
    public d21 p;
    public w5l q;
    public lbo r;
    public boolean s;

    @Override // defpackage.n7l
    public final void V0() {
        this.s = false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        jdq jdqVarS = znkVar.S(j);
        if (!ookVar.H() || !this.s) {
            Pair pair = (Pair) this.q.invoke(new uug((((long) jdqVarS.c) & 4294967295L) | (((long) jdqVarS.b) << 32)), new b96(j));
            d21 d21Var = this.p;
            dzj dzjVar = (dzj) pair.b;
            Object obj = pair.c;
            if (!Intrinsics.f(d21Var.d(), dzjVar)) {
                ((nqw) d21Var.l).setValue(dzjVar);
                if (!d21Var.j(obj)) {
                    ((nqw) d21Var.k).setValue(obj);
                }
            }
        }
        this.s = ookVar.H() || this.s;
        return ook.w0(ookVar, jdqVarS.b, jdqVarS.c, new gd8((Object) ookVar, (Object) this, (Object) jdqVarS, (byte) 5));
    }
}
