package defpackage;

import android.content.Context;
import android.content.Intent;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class vj {
    public Intent a(Context context, Object obj) {
        wt6 wt6Var = (wt6) obj;
        wt6Var.getClass();
        int i = CreateListActivity.q;
        return cv5.f(context, wt6Var.a, wt6Var.b, wt6Var.c, wt6Var.d, wt6Var.e);
    }

    public n030 b(Context context, Object obj) {
        return null;
    }

    public Object c(Intent intent, int i) {
        SubscriptionManagementResult subscriptionManagementResult;
        return (intent == null || (subscriptionManagementResult = (SubscriptionManagementResult) w7.n(intent, "subscription_management_result", SubscriptionManagementResult.class)) == null) ? SubscriptionManagementResult.None.b : subscriptionManagementResult;
    }
}
