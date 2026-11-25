package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kk5 extends unh implements Function2 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ mk5 i;
    public final /* synthetic */ a41 j;
    public final /* synthetic */ gh5 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(a41 a41Var, mk5 mk5Var, gh5 gh5Var) {
        super(2);
        this.j = a41Var;
        this.i = mk5Var;
        this.k = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        gh5 gh5Var = this.k;
        a41 a41Var = this.j;
        mk5 mk5Var = this.i;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Number) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.F0(866651995);
                    lm5.a(a41Var, mk5Var.k, gh5Var, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Number) obj2).intValue();
                mk5Var.a(a41Var, gh5Var, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kk5(mk5 mk5Var, a41 a41Var, gh5 gh5Var, int i) {
        super(2);
        this.i = mk5Var;
        this.j = a41Var;
        this.k = gh5Var;
    }
}
