package defpackage;

import android.animation.ValueAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mc1 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc1(long j, PathInterpolator pathInterpolator) {
        super(1);
        this.h = (byte) 2;
        this.j = j;
        this.i = pathInterpolator;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        u2d u2dVar;
        byte b = this.h;
        long j = 0;
        Object obj2 = this.i;
        long j2 = this.j;
        switch (b) {
            case 0:
                gp00 gp00Var = (gp00) obj;
                nc1 nc1Var = (nc1) obj2;
                if (!Intrinsics.f(gp00Var.b(), nc1Var.s.b())) {
                    w5x w5xVar = (w5x) nc1Var.s.e.g(gp00Var.b());
                    j2 = w5xVar != null ? ((uug) w5xVar.getValue()).a : 0L;
                } else if (!uug.a(nc1Var.t, -9223372034707292160L)) {
                    j2 = nc1Var.t;
                }
                w5x w5xVar2 = (w5x) nc1Var.s.e.g(gp00Var.a());
                j = w5xVar2 != null ? ((uug) w5xVar2.getValue()).a : 0L;
                thw thwVar = (thw) nc1Var.r.getValue();
                return (thwVar == null || (u2dVar = (u2d) thwVar.b.invoke(new uug(j2), new uug(j))) == null) ? uq50.b0(400.0f, 5, null) : u2dVar;
            case 1:
                nc1 nc1Var2 = (nc1) obj2;
                if (Intrinsics.f(obj, nc1Var2.s.b())) {
                    j = uug.a(nc1Var2.t, -9223372034707292160L) ? j2 : nc1Var2.t;
                } else {
                    w5x w5xVar3 = (w5x) nc1Var2.s.e.g(obj);
                    if (w5xVar3 != null) {
                        j = ((uug) w5xVar3.getValue()).a;
                    }
                }
                return new uug(j);
            default:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setStartDelay(j2);
                valueAnimator.setDuration(1200L);
                valueAnimator.setInterpolator((Interpolator) obj2);
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc1(nc1 nc1Var, long j, byte b) {
        super(1);
        this.h = b;
        this.i = nc1Var;
        this.j = j;
    }
}
