package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zo5 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ zo5(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(new ojz((vx20) obj, (pn5) obj3, (Integer) obj2, (cy20) obj4));
                return Unit.a;
            case 1:
                di7 di7Var = (di7) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                di7Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= ((wce) rk5Var).h(di7Var) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 145) != 144)) {
                    wceVar.w0();
                } else if (di7Var instanceof zh7) {
                    wceVar.F0(1085920165);
                    cm60.g((zh7) di7Var, function1, wceVar, (iIntValue >> 3) & 14);
                    wceVar.w(false);
                } else if (di7Var instanceof ci7) {
                    wceVar.F0(1085926455);
                    cm60.k((ci7) di7Var, wceVar, (iIntValue >> 3) & 14);
                    wceVar.w(false);
                } else if (di7Var instanceof ai7) {
                    wceVar.F0(1085930859);
                    cm60.i(wceVar, 0);
                    wceVar.w(false);
                } else {
                    if (!(di7Var instanceof bi7)) {
                        throw yjx.p(wceVar, 1085917995, false);
                    }
                    wceVar.F0(1085933795);
                    cb60.d(0, 1, wceVar, null);
                    wceVar.w(false);
                }
                return Unit.a;
            default:
                ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                mbj.X(function1, (rk5) obj3, 0);
                return Unit.a;
        }
    }
}
