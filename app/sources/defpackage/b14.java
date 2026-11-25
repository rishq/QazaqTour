package defpackage;

import android.animation.Animator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b14 extends unh implements Function0 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ Animator.AnimatorListener i;
    public final /* synthetic */ e14 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(Animator.AnimatorListener animatorListener, e14 e14Var) {
        super(0);
        this.i = animatorListener;
        this.j = e14Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        e14 e14Var = this.j;
        Animator.AnimatorListener animatorListener = this.i;
        switch (b) {
            case 0:
                if (e14Var.h != null) {
                    super/*android.animation.Animator*/.addListener(animatorListener);
                }
                e14Var.j.add(animatorListener);
                break;
            default:
                t04 t04Var = e14Var.h;
                CopyOnWriteArraySet copyOnWriteArraySet = e14Var.j;
                if (!Intrinsics.f(animatorListener, t04Var)) {
                    super/*android.animation.Animator*/.removeListener(animatorListener);
                }
                if (copyOnWriteArraySet.contains(animatorListener)) {
                    copyOnWriteArraySet.remove(animatorListener);
                }
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(e14 e14Var, Animator.AnimatorListener animatorListener) {
        super(0);
        this.j = e14Var;
        this.i = animatorListener;
    }
}
