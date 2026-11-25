package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class apl implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ apl(Function0 function0, Function1 function1) {
        this.c = function0;
        this.d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.c;
        Function1 function1 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                isi.m(p45.i0(1), (rk5) obj, function0, function1);
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zfx.b.getClass();
                    float f = y29.G;
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF0 = ut3.F0(l7lVar, f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
                    q2j.E(function0, wceVar, 0);
                    o7l o7lVarV = phw.v(l7lVar, 3);
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        objO0 = new ksk(function1, (byte) 21);
                        wceVar.R0(objO0);
                    }
                    Function0 function2 = (Function0) objO0;
                    boolean zH2 = wceVar.h(function1);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new ksk(function1, (byte) 22);
                        wceVar.R0(objO1);
                    }
                    Function0 function3 = (Function0) objO1;
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new m4m((byte) 3);
                        wceVar.R0(objO2);
                    }
                    mwr.k(false, false, false, false, function2, function3, (Function0) objO2, o7lVarV, false, wceVar, 114822582, 0);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uhj.s(p45.i0(1), (rk5) obj, function0, function1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ apl(Function0 function0, Function1 function1, int i) {
        this.c = function0;
        this.d = function1;
    }

    public /* synthetic */ apl(Function1 function1, Function0 function0, int i) {
        this.d = function1;
        this.c = function0;
    }
}
