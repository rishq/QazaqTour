package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d51 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ d51(long j, aqu aquVar, Function1 function1, int i) {
        this.b = (byte) 3;
        this.c = j;
        this.d = aquVar;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        long j = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                g51.a((g2o) obj4, (o7l) obj3, this.c, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                tb20.i((wbf) obj4, this.c, (Function1) obj3, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                upr.a((ypr) obj4, this.c, (o7l) obj3, (rk5) obj, p45.i0(385));
                break;
            case 3:
                ((Integer) obj2).getClass();
                swi.g(this.c, (aqu) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                how howVar = (how) obj4;
                String str = (String) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    pl8 pl8VarC = bq3.c(j, wceVar, 5);
                    boolean zJ = wceVar.j(howVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == qk5.a) {
                        objO0 = new low(howVar, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    al6.T((Function0) objO0, pl8VarC, szr.K(-929149933, wceVar, new e4b(str, (byte) 3)), wceVar, 805306368, 382);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                Float f = (Float) obj4;
                Function2 function2 = (Function2) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                } else if (f != null) {
                    wceVar2.F0(1484860324);
                    isg.b(ka6.a.a(f), function2, wceVar2, 8);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1485059902);
                    isg.b(ka6.a.a(Float.valueOf(vz4.d(j))), function2, wceVar2, 8);
                    wceVar2.w(false);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ d51(long j, how howVar, String str) {
        this.b = (byte) 4;
        this.c = j;
        this.d = howVar;
        this.e = str;
    }

    public /* synthetic */ d51(long j, Float f, Function2 function2) {
        this.b = (byte) 5;
        this.d = f;
        this.e = function2;
        this.c = j;
    }

    public /* synthetic */ d51(g2o g2oVar, o7l o7lVar, long j, int i) {
        this.b = (byte) 0;
        this.d = g2oVar;
        this.e = o7lVar;
        this.c = j;
    }

    public /* synthetic */ d51(Object obj, long j, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
    }
}
