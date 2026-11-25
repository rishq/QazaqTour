package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class q04 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ e14 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q04(e14 e14Var, byte b) {
        super(0);
        this.h = b;
        this.i = e14Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        e14 e14Var = this.i;
        switch (b) {
            case 0:
                e14Var.cancel();
                break;
            case 1:
                e14Var.cancel();
                break;
            case 2:
                super/*android.animation.Animator*/.removeAllListeners();
                t04 t04Var = e14Var.h;
                if (t04Var != null) {
                    super/*android.animation.Animator*/.addListener(t04Var);
                }
                e14Var.j.clear();
                break;
            default:
                super/*android.animation.ValueAnimator*/.removeAllUpdateListeners();
                n04 n04Var = e14Var.g;
                if (n04Var != null) {
                    super/*android.animation.ValueAnimator*/.addUpdateListener(n04Var);
                }
                e14Var.i.clear();
                break;
        }
        return Unit.a;
    }
}
