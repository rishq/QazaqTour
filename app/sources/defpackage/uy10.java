package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uy10 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ e020 c;
    public final /* synthetic */ uhl d;

    public /* synthetic */ uy10(e020 e020Var, uhl uhlVar, byte b) {
        this.b = b;
        this.c = e020Var;
        this.d = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        uhl uhlVar = this.d;
        e020 e020Var = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    gz10 gz10Var = e020Var.d;
                    int size = e020Var.e.size();
                    Object objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new b000(uhlVar, (byte) 18);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    o7l o7lVarV = phw.v(phw.e(l7lVar, 1.0f), 3);
                    zfx.b.getClass();
                    fz10.n(gz10Var, size, function0, ut3.H0(o7lVarV, y29.G, 0.0f, 2), wceVar, 384);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    gz10 gz10Var2 = e020Var.d;
                    int size2 = e020Var.e.size();
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new b000(uhlVar, (byte) 19);
                        wceVar2.R0(objO1);
                    }
                    Function0 function1 = (Function0) objO1;
                    o7l o7lVarV2 = phw.v(phw.e(l7lVar, 1.0f), 3);
                    zfx.b.getClass();
                    fz10.n(gz10Var2, size2, function1, ut3.H0(o7lVarV2, y29.G, 0.0f, 2), wceVar2, 384);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
