package defpackage;

import android.animation.ValueAnimator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class c14 extends unh implements Function0 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ ValueAnimator.AnimatorUpdateListener i;
    public final /* synthetic */ e14 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(ValueAnimator.AnimatorUpdateListener animatorUpdateListener, e14 e14Var) {
        super(0);
        this.i = animatorUpdateListener;
        this.j = e14Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        e14 e14Var = this.j;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.i;
        switch (b) {
            case 0:
                if (e14Var.g != null) {
                    super/*android.animation.ValueAnimator*/.addUpdateListener(animatorUpdateListener);
                }
                e14Var.i.add(animatorUpdateListener);
                break;
            default:
                n04 n04Var = e14Var.g;
                CopyOnWriteArraySet copyOnWriteArraySet = e14Var.i;
                if (!Intrinsics.f(animatorUpdateListener, n04Var)) {
                    super/*android.animation.ValueAnimator*/.removeUpdateListener(animatorUpdateListener);
                }
                if (copyOnWriteArraySet.contains(animatorUpdateListener)) {
                    copyOnWriteArraySet.remove(animatorUpdateListener);
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c14(e14 e14Var, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        super(0);
        this.j = e14Var;
        this.i = animatorUpdateListener;
    }
}
