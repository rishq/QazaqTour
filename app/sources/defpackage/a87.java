package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a87 implements y3e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ e1i c;
    public final /* synthetic */ nr7 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ t77 f;

    public /* synthetic */ a87(nr7 nr7Var, e1i e1iVar, t77 t77Var, Function1 function1) {
        this.d = nr7Var;
        this.c = e1iVar;
        this.f = t77Var;
        this.e = function1;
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
                    oy2.k(this.d, this.c, this.f, this.e, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    iyi.c(this.c, null, 0.0f, 0.0f, 0.0f, szr.K(-888963588, wceVar2, new x87(this.d, this.e, this.f)), wceVar2, 1572912, 60);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ a87(e1i e1iVar, nr7 nr7Var, Function1 function1, t77 t77Var) {
        this.c = e1iVar;
        this.d = nr7Var;
        this.e = function1;
        this.f = t77Var;
    }
}
