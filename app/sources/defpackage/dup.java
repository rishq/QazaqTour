package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dup implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ cpy d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ dup(o7l o7lVar, cpy cpyVar, Function0 function0, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = cpyVar;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        o7l o7lVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    d8j.z(szr.K(689826863, wceVar, new dup(o7lVar, this.d, this.e, b2)), wceVar, 6);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    o7l o7lVarE = phw.e(o7lVar, 1.0f);
                    zfx.b.getClass();
                    o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), py8.d.d(wceVar2), bb20.k);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    l7l l7lVar = l7l.b;
                    cpk.b(phw.g(phw.e(l7lVar, 1.0f), 240.0f), null, 0.0f, 0.0f, hvo.c, hvo.d, wceVar2, 221190, 14);
                    jy9.r.E(this.d, null, this.e, ut3.H0(l7lVar, 0.0f, y29.G, 1), null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
