package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uli implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ uli(Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Function0 function0 = this.d;
        Function0 function1 = this.c;
        switch (b) {
            case 0:
                iwh iwhVar = (iwh) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                iwhVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(iwhVar) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 19) != 18)) {
                    o7l o7lVarA = iwh.a(iwhVar);
                    zfx.b.getClass();
                    kf60.l(function1, function0, ut3.J0(o7lVarA, 0.0f, y29.E, 0.0f, 0.0f, 13), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean zH = wceVar2.h(function1) | wceVar2.h(function0);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new z87(function1, function0, (byte) 12);
                        wceVar2.R0(objO0);
                    }
                    k71.b((Function0) objO0, null, false, null, null, wq60.g, wceVar2, 196608, 30);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            default:
                o7l o7lVarF = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVarF.getClass();
                wce wceVar3 = (wce) ((rk5) obj2);
                wceVar3.F0(-90252930);
                Object objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    objO1 = b.d(Boolean.FALSE, vlf.t);
                    wceVar3.R0(objO1);
                }
                uhl uhlVar = (uhl) objO1;
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    wceVar3.F0(-75431344);
                } else {
                    wceVar3.F0(-75400840);
                    boolean zH2 = wceVar3.h(function1) | wceVar3.h(function0);
                    Object objO2 = wceVar3.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new h2k(function1, function0, uhlVar);
                        wceVar3.R0(objO2);
                    }
                    o7lVarF = eo1.F(o7lVarF, (Function1) objO2);
                }
                wceVar3.w(false);
                wceVar3.w(false);
                return o7lVarF;
        }
    }
}
