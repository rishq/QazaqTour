package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class sj6 implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ sj6(int i, int i2, uhl uhlVar, uhl uhlVar2, Function0 function0, Function1 function1) {
        this.c = i;
        this.d = i2;
        this.e = uhlVar;
        this.f = uhlVar2;
        this.g = function0;
        this.h = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj5;
                fhx fhxVar = (fhx) obj4;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    nk6 nk6Var = nk6.a;
                    uhl uhlVar = this.e;
                    tfg tfgVar2 = (tfg) uhlVar.getValue();
                    boolean zBooleanValue = ((Boolean) this.f.getValue()).booleanValue();
                    float fP0 = fhxVar.p0(this.c);
                    float fP1 = fhxVar.p0(this.d);
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new vf(uhlVar, HttpConstants.CR);
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    Object objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new k9(uhlVar, (byte) 20);
                        wceVar.R0(objO1);
                    }
                    nk6Var.f(tfgVar, tfgVar2, zBooleanValue, fP0, fP1, function1, (Function0) objO1, wceVar, 14352384);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                Function0 function0 = (Function0) obj5;
                Function1 function2 = (Function1) obj4;
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var2).h(s6wVar) : ((wce) rk5Var2).j(s6wVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uhl uhlVar2 = this.e;
                    if (((Number) uhlVar2.getValue()).intValue() == 0) {
                        uhlVar2.setValue(Integer.valueOf((int) s6wVar.e()));
                    }
                    mx8 mx8Var = zfx.a;
                    long jD = py8.d.d(wceVar2);
                    zfx.b.getClass();
                    o7l o7lVarN = yg8.n(l7l.b, jD, pwt.b(y29.n));
                    int i = this.c;
                    boolean zF = wceVar2.f(i);
                    int i2 = this.d;
                    boolean zF2 = ((iIntValue2 & 14) == 4 || ((iIntValue2 & 8) != 0 && wceVar2.j(s6wVar))) | zF | wceVar2.f(i2);
                    Object objO2 = wceVar2.o0();
                    if (zF2 || objO2 == pk5Var) {
                        objO2 = new vth(i, i2, s6wVar, this.f, uhlVar2);
                        wceVar2.R0(objO2);
                    }
                    o7l o7lVarH0 = ut3.H0(eo1.F(o7lVarN, (Function1) objO2), y29.G, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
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
                    isi.g(wceVar2, 0);
                    isi.b(wceVar2, 0);
                    boolean zH = wceVar2.h(function2);
                    Object objO3 = wceVar2.o0();
                    if (zH || objO3 == pk5Var) {
                        objO3 = new ksk(function2, (byte) 12);
                        wceVar2.R0(objO3);
                    }
                    isi.a(function0, (Function0) objO3, wceVar2, 0);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ sj6(tfg tfgVar, fhx fhxVar, int i, int i2, uhl uhlVar, uhl uhlVar2) {
        this.g = tfgVar;
        this.h = fhxVar;
        this.c = i;
        this.d = i2;
        this.e = uhlVar;
        this.f = uhlVar2;
    }
}
