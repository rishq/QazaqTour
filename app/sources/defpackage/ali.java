package defpackage;

import android.app.Activity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ali implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ ali(Activity activity, ftg ftgVar) {
        this.b = (byte) 2;
        this.c = activity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Activity activity = this.c;
        switch (b) {
            case 0:
                y60 y60Var = (y60) obj;
                y60Var.getClass();
                if (activity != null) {
                    gn.l(activity, y60Var, false, false);
                }
                break;
            case 1:
                long jLongValue = ((Long) obj).longValue();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.F(jLongValue, sgm.ACTIVITY_MAP);
                }
                break;
            default:
                nnx nnxVar = (nnx) obj;
                nnxVar.getClass();
                if (activity != null) {
                    int i = PlusWelcomeActivity.c;
                    activity.startActivity(nv5.t(activity, nnxVar));
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ali(Activity activity, byte b) {
        this.b = b;
        this.c = activity;
    }
}
