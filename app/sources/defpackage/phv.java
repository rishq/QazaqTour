package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class phv implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ rhv c;

    public /* synthetic */ phv(rhv rhvVar, byte b) {
        this.b = b;
        this.c = rhvVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Pair pair;
        byte b = this.b;
        rhv rhvVar = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                qyi qyiVar = (qyi) obj;
                qyiVar.getClass();
                if (!(qyiVar instanceof nyi)) {
                    if (qyiVar instanceof myi) {
                        b2 = 1;
                    } else {
                        b2 = qyiVar instanceof kyi ? (byte) 2 : (byte) -2;
                    }
                }
                if (b2 == 0) {
                    pair = new Pair(new nyi(), new nyi());
                } else if (b2 == 1) {
                    Throwable th = ((myi) qyiVar).a;
                    pair = new Pair(new myi(th), new myi(th));
                } else {
                    if (b2 != 2) {
                        k530.a();
                        return null;
                    }
                    Pair pair2 = (Pair) ((kyi) qyiVar).a;
                    pair = new Pair(new kyi(pair2.b), new kyi(pair2.c));
                }
                qyi qyiVar2 = (qyi) pair.b;
                qyi qyiVar3 = (qyi) pair.c;
                mgl mglVar = rhvVar.j;
                Object objD = mglVar.d();
                if (objD != null) {
                    qyiVar2.getClass();
                    qyiVar3.getClass();
                    mglVar.k(new shv(qyiVar2, qyiVar3));
                }
                return Unit.a;
            default:
                al5 al5Var = rhvVar.l;
                al5Var.d();
                ast astVar = rhvVar.d;
                long j = rhvVar.c;
                astVar.getClass();
                vf3 vf3VarJ = cn1.j(new cgu(new yrt(astVar, j, null, (byte) 2)), h.b);
                cn1.u0(16, "initialCapacity");
                al5Var.a(ln1.D0(eo1.o(new qin(new phn(new wgn(vf3VarJ), new b7s(new qhv((byte) 1), (byte) 22), cn1.f, cn1.e).E(rhvVar.h), new bis(new qhv((byte) 2), (byte) 19), (byte) 0)).w(rhvVar.i), "SelfReviewsViewModel", null, null, new phv(rhvVar, b2), 6));
                return Unit.a;
        }
    }
}
