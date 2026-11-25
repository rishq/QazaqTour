package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jjk extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Interpolator k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jjk(long j, long j2, PathInterpolator pathInterpolator, byte b) {
        super(1);
        this.h = b;
        this.i = j;
        this.j = j2;
        this.k = pathInterpolator;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Interpolator interpolator = this.k;
        long j = this.j;
        long j2 = this.i;
        switch (b) {
            case 0:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setStartDelay(j2);
                valueAnimator.setDuration(j);
                valueAnimator.setInterpolator(interpolator);
                break;
            default:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator2.getClass();
                valueAnimator2.setStartDelay(j2);
                valueAnimator2.setDuration(j);
                valueAnimator2.setInterpolator(interpolator);
                break;
        }
        return Unit.a;
    }
}
