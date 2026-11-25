package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tef implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ lnh c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ c4e e;

    public /* synthetic */ tef(lnh lnhVar, Function0 function0, c4e c4eVar) {
        this.c = lnhVar;
        this.d = function0;
        this.e = c4eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        c4e c4eVar = this.e;
        Function0 function0 = this.d;
        lnh lnhVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    mx8 mx8Var = zfx.a;
                    long jD = vy8.d.d(wceVar);
                    ejs ejsVar = bb20.k;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarN = yg8.n(l7lVar, jD, ejsVar);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, x05VarA, ik5.g);
                    h7z.f(wceVar, q2qVarP, ik5.f);
                    h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar, ik5.k);
                    h7z.f(wceVar, o7lVarF, ik5.d);
                    if (lnhVar != null) {
                        if (lnhVar instanceof jnh) {
                            wceVar.F0(1832035833);
                            ta20.j(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 48.0f, 7), wceVar, 6);
                            wceVar.w(false);
                        } else if (lnhVar instanceof inh) {
                            wceVar.F0(1832243719);
                            ta20.h(function0, wceVar, 0);
                            wceVar.w(false);
                        } else if (lnhVar instanceof knh) {
                            wceVar.F0(1832428789);
                            ta20.k((dgf) ((knh) lnhVar).a, c4eVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 48.0f, 7), wceVar, 384);
                            wceVar.w(false);
                        }
                        wceVar.w(true);
                    }
                    throw yjx.p(wceVar, -1049281915, false);
                }
                wceVar.w0();
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                ta20.i(lnhVar, function0, c4eVar, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ tef(lnh lnhVar, Function0 function0, c4e c4eVar, int i) {
        this.c = lnhVar;
        this.d = function0;
        this.e = c4eVar;
    }
}
