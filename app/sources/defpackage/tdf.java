package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tdf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ tdf(tfg tfgVar, Function1 function1, int i) {
        this.b = (byte) 0;
        this.c = tfgVar;
        this.e = function1;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Function1 function1 = this.e;
        int i = this.d;
        tfg tfgVar = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                cm60.n(tfgVar, function1, (rk5) obj, p45.i0(i | 1));
                return Unit.a;
            case 1:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int i2 = 0;
                    for (Object obj3 : tfgVar.b) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            iz4.p();
                            throw null;
                        }
                        c5y c5yVar = (c5y) obj3;
                        a0t a0tVar = a0t.r;
                        boolean z = i2 == i;
                        boolean zH = wceVar.h(function1) | wceVar.f(i2);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new wth(function1, i2, (byte) 4);
                            wceVar.R0(objO0);
                        }
                        a0tVar.O(c5yVar, z, (Function0) objO0, null, wceVar, 24576);
                        i2 = i3;
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    int i4 = 0;
                    for (Object obj4 : tfgVar.b) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            iz4.p();
                            throw null;
                        }
                        c5y c5yVar2 = (c5y) obj4;
                        a0t a0tVar2 = a0t.r;
                        boolean z2 = i4 == i;
                        boolean zH2 = wceVar2.h(function1) | wceVar2.f(i4);
                        Object objO1 = wceVar2.o0();
                        if (zH2 || objO1 == pk5Var) {
                            objO1 = new wth(function1, i4, (byte) 5);
                            wceVar2.R0(objO1);
                        }
                        a0tVar2.O(c5yVar2, z2, (Function0) objO1, null, wceVar2, 24576);
                        i4 = i5;
                    }
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ tdf(tfg tfgVar, int i, Function1 function1, byte b) {
        this.b = b;
        this.c = tfgVar;
        this.d = i;
        this.e = function1;
    }
}
