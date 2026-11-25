package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xy10 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function2 d;
    public final /* synthetic */ Function2 e;
    public final /* synthetic */ Function2 f;

    public /* synthetic */ xy10(tfg tfgVar, Function2 function2, Function2 function3, Function2 function4, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = function2;
        this.e = function3;
        this.f = function4;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    e9j.A(this.c, this.d, this.e, this.f, phw.e(l7l.b, 1.0f), wceVar, 24576);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ik3Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fC = ik3Var.c();
                    zfx.b.getClass();
                    float f = y29.G;
                    float f2 = y29.D;
                    float f3 = ((fC - f) - f2) - y29.E;
                    cso csoVarM = ut3.M(2, f, 0.0f);
                    j42 j42Var = new j42(f2, true, new b31((byte) 25));
                    tfg tfgVar = this.c;
                    boolean zH = wceVar2.h(tfgVar);
                    Function2 function2 = this.d;
                    boolean zH2 = zH | wceVar2.h(function2);
                    Function2 function3 = this.e;
                    boolean zH3 = zH2 | wceVar2.h(function3) | wceVar2.e(f3);
                    Function2 function4 = this.f;
                    boolean zH4 = wceVar2.h(function4) | zH3;
                    Object objO0 = wceVar2.o0();
                    if (zH4 || objO0 == qk5.a) {
                        cs6 cs6Var = new cs6((byte) 2, f3, tfgVar, function2, function3, function4);
                        wceVar2.R0(cs6Var);
                        objO0 = cs6Var;
                    }
                    p45.f(null, null, csoVarM, j42Var, null, null, false, null, (Function1) objO0, wceVar2, 0, 491);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
