package defpackage;

import android.os.SystemClock;
import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class u31 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ a41 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u31(a41 a41Var, byte b) {
        super(0);
        this.h = b;
        this.i = a41Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int actionMasked;
        byte b = this.h;
        a41 a41Var = this.i;
        switch (b) {
            case 0:
                MotionEvent motionEvent = a41Var.U1;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    a41Var.V1 = SystemClock.uptimeMillis();
                    a41Var.post(a41Var.a2);
                }
                return Unit.a;
            default:
                a41Var.get_viewTreeOwners();
                return null;
        }
    }
}
