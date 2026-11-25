package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d01 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;

    public /* synthetic */ d01(List list, byte b) {
        this.b = b;
        this.c = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        List<ykt> list = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                u84.k(list, rk5Var, p45.i0(1));
                break;
            case 1:
                num.getClass();
                uf30.f(list, rk5Var, p45.i0(1));
                break;
            case 2:
                num.getClass();
                wq60.i(list, rk5Var, p45.i0(1));
                break;
            case 3:
                int iIntValue = num.intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, l7l.b);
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
                    wceVar.F0(-956401905);
                    for (ykt yktVar : list) {
                        Object objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new m1e((byte) 10);
                            wceVar.R0(objO0);
                        }
                        wce wceVar2 = wceVar;
                        mri.m(yktVar, false, (Function1) objO0, pjt.EditViaTrailDetails, 0, wceVar2, 3504, 16);
                        wceVar = wceVar2;
                        jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    }
                    wce wceVar3 = wceVar;
                    wceVar3.w(false);
                    wceVar3.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 4:
                num.getClass();
                s2j.c(list, rk5Var, p45.i0(1));
                break;
            case 5:
                num.getClass();
                s2j.t(list, rk5Var, p45.i0(1));
                break;
            case 6:
                num.getClass();
                s2j.t(list, rk5Var, p45.i0(1));
                break;
            case 7:
                int iIntValue2 = num.intValue();
                wce wceVar4 = (wce) rk5Var;
                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    int i = j6y.a;
                    elv.s.A(new k6y(gfj.k0(list)), o6y.Small, null, wceVar4, 48, 4);
                } else {
                    wceVar4.w0();
                }
                break;
            case 8:
                num.getClass();
                q2j.A(list, rk5Var, p45.i0(1));
                break;
            case 9:
                num.getClass();
                i3z.c(list, rk5Var, p45.i0(1));
                break;
            default:
                num.getClass();
                waj.F(list, rk5Var, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d01(List list, int i, byte b) {
        this.b = b;
        this.c = list;
    }
}
