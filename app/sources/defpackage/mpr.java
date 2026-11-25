package defpackage;

import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mpr extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ npr i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mpr(npr nprVar, byte b) {
        super(0);
        this.h = b;
        this.i = nprVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        npr nprVar = this.i;
        switch (b) {
            case 0:
                nprVar.start();
                break;
            case 1:
                nprVar.c.start();
                break;
            default:
                boolean zIsRunning = nprVar.isRunning();
                ValueAnimator valueAnimator = nprVar.c;
                if (zIsRunning) {
                    nprVar.cancel();
                }
                if (valueAnimator.isRunning()) {
                    valueAnimator.cancel();
                }
                break;
        }
        return Unit.a;
    }
}
