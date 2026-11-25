package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hy implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ cpy c;
    public final /* synthetic */ o7l d;

    public /* synthetic */ hy(o7l o7lVar, cpy cpyVar) {
        this.b = (byte) 2;
        this.d = o7lVar;
        this.c = cpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        cpy cpyVar = this.c;
        o7l o7lVar = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.c(cpyVar, o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                nn1.o(cpyVar, o7lVar, (rk5) obj, p45.i0(1));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    float f = y29.C;
                    boolean zE = wceVar.e(f);
                    Object objO0 = wceVar.o0();
                    if (zE || objO0 == qk5.a) {
                        objO0 = new wfj(f, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    mok mokVar = (mok) objO0;
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVar, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    fti.E(wceVar, 0);
                    o7l o7lVarO = phw.o(l7l.b, 1.0f, y29.E);
                    e19 e19Var = e19.d;
                    wceVar.F0(159288136);
                    long jC = vz4.c(e19Var.a(wceVar, 0).a, 0.5f);
                    wceVar.w(false);
                    rj3.a(yg8.n(o7lVarO, jC, bb20.k), wceVar, 0);
                    vlf.u.I(this.c, null, new uhy(3), null, uiy.Size300, 0, 0, null, null, null, wceVar, 24576, 0, 1002);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                zfj.b(cpyVar, o7lVar, (rk5) obj, p45.i0(49));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ hy(cpy cpyVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.c = cpyVar;
        this.d = o7lVar;
    }
}
