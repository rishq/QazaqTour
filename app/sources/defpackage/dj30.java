package defpackage;

import android.R;
import android.view.ViewConfiguration;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dj30 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ gj30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dj30(gj30 gj30Var, byte b) {
        super(0);
        this.h = b;
        this.i = gj30Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        gj30 gj30Var = this.i;
        switch (b) {
            case 0:
                return Long.valueOf(gj30Var.a.getResources().getInteger(R.integer.config_shortAnimTime));
            default:
                return Integer.valueOf(ViewConfiguration.get(gj30Var.a).getScaledTouchSlop());
        }
    }
}
