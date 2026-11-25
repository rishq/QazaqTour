package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c2y implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o2y c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ c2y(o2y o2yVar, Function1 function1) {
        this.c = o2yVar;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function1 function1 = this.d;
        o2y o2yVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                baj.d(o2yVar, function1, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    l7l l7lVar = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    x05 x05VarA = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
                    wceVar.F0(40908441);
                    for (n2y n2yVar : o2yVar.a.b) {
                        o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                        idu iduVarA = hdu.a(al6.c, jy9.m, wceVar, 54);
                        int iHashCode2 = Long.hashCode(wceVar.T);
                        q2q q2qVarP2 = wceVar.p();
                        o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
                        jk5.j0.getClass();
                        vuh vuhVar2 = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar2);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, iduVarA, ik5.g);
                        h7z.f(wceVar, q2qVarP2, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF2, ik5.d);
                        wce wceVar2 = wceVar;
                        vlf.u.I(new apy(n2yVar.b), new uvh(1.0f, true), null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1020);
                        wceVar = wceVar2;
                        egc egcVar = egc.z;
                        boolean z = n2yVar.c;
                        String str = n2yVar.b;
                        boolean zH = wceVar.h(function1) | wceVar.j(n2yVar);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == qk5.a) {
                            objO0 = new ycv((Object) function1, (Object) n2yVar, (byte) 23);
                            wceVar.R0(objO0);
                        }
                        egcVar.i(str, z, null, false, (Function0) objO0, null, wceVar, 0, 44);
                        wceVar.w(true);
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ c2y(o2y o2yVar, Function1 function1, int i) {
        this.c = o2yVar;
        this.d = function1;
    }
}
