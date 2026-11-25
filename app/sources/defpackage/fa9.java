package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fa9 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ fa9(Function0 function0, Function0 function1, Function0 function2, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
        this.e = function2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    Function0 function0 = this.c;
                    boolean zH = wceVar.h(function0);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new aj(function0, (byte) 18);
                        wceVar.R0(objO0);
                    }
                    p9q.o((Function0) objO0, this.d, uq50.d0(wceVar, R.string.preference_title_garmin_connect), Integer.valueOf(R.drawable.garmin_icon), wceVar, 0, 0);
                    boolean zH2 = wceVar.h(function0);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new aj(function0, (byte) 19);
                        wceVar.R0(objO1);
                    }
                    p9q.o((Function0) objO1, this.e, uq50.d0(wceVar, R.string.preference_title_coros_connect), Integer.valueOf(R.drawable.coros_icon), wceVar, 0, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    o7l o7lVarD = phw.d(o41.Z(l7l.b), 1.0f);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC, ik5.g);
                    h7z.f(wceVar2, q2qVarP, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF, ik5.d);
                    j61.H(0, wceVar2, this.c, this.d, this.e, s6wVar.g().a == f7w.Expanded);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
