package defpackage;

import android.app.Activity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uss implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ uss(Activity activity, byte b) {
        this.b = b;
        this.c = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Activity activity = this.c;
        switch (b) {
            case 0:
                if (activity != null) {
                    jlx jlxVar = SubscriptionManagementActivity.d;
                    activity.startActivity(jlx.a(activity, new pgx(css.INSTANCE)));
                }
                return Unit.a;
            case 1:
                if (activity != null) {
                    gn.d(activity);
                }
                return Unit.a;
            case 2:
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            case 3:
                if (activity != null) {
                    activity.finish();
                }
                return Unit.a;
            default:
                boolean z = false;
                if (activity != null && activity.isChangingConfigurations()) {
                    z = true;
                }
                return Boolean.valueOf(!z);
        }
    }
}
