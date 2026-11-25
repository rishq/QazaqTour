package defpackage;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dle extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ kbc i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dle(kbc kbcVar, long j, byte b) {
        super(1);
        this.h = b;
        this.i = kbcVar;
        this.j = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        long j = this.j;
        kbc kbcVar = this.i;
        switch (b) {
            case 0:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setInterpolator(kbcVar);
                valueAnimator.setDuration(j);
                break;
            case 1:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator2.getClass();
                valueAnimator2.setInterpolator(kbcVar);
                valueAnimator2.setDuration(j);
                break;
            case 2:
                ValueAnimator valueAnimator3 = (ValueAnimator) obj;
                valueAnimator3.getClass();
                valueAnimator3.setInterpolator(kbcVar);
                valueAnimator3.setDuration(j);
                break;
            default:
                ValueAnimator valueAnimator4 = (ValueAnimator) obj;
                valueAnimator4.getClass();
                valueAnimator4.setInterpolator(kbcVar);
                valueAnimator4.setDuration(j);
                break;
        }
        return Unit.a;
    }
}
