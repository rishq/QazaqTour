package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s9f implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ uhl e;

    public /* synthetic */ s9f(Function0 function0, Function0 function1, uhl uhlVar, byte b) {
        this.b = b;
        this.c = function0;
        this.d = function1;
        this.e = uhlVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        uhl uhlVar = this.e;
        Function0 function0 = this.d;
        Function0 function1 = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new kw1(function1, uhlVar, (byte) 6);
                        wceVar.R0(objO0);
                    }
                    k71.b((Function0) objO0, null, false, null, null, khg.b, wceVar, 196608, 30);
                    boolean zH2 = wceVar.h(function0);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new kw1(function0, uhlVar, (byte) 7);
                        wceVar.R0(objO1);
                    }
                    k71.b((Function0) objO1, null, false, null, null, khg.c, wceVar, 196608, 30);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    boolean zH3 = wceVar2.h(function1);
                    Object objO2 = wceVar2.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new kw1(function1, uhlVar, (byte) 8);
                        wceVar2.R0(objO2);
                    }
                    k71.b((Function0) objO2, null, false, null, null, u8o.l, wceVar2, 196608, 30);
                    boolean zH4 = wceVar2.h(function0);
                    Object objO3 = wceVar2.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = new kw1(function0, uhlVar, (byte) 9);
                        wceVar2.R0(objO3);
                    }
                    k71.b((Function0) objO3, null, false, null, null, u8o.m, wceVar2, 196608, 30);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
