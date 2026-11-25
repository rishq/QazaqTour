package defpackage;

import android.content.Context;
import android.content.Intent;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ipl {
    public static void a(ipl iplVar, Context context, Long l, Long l2, qd0 qd0Var) {
        iplVar.getClass();
        qd0Var.getClass();
        int i = CustomRouteDetailsActivity.z;
        Intent intentQ = sx5.q(context, l, l2, qd0Var, v77.Default);
        intentQ.addFlags(67108864);
        context.startActivity(intentQ);
    }
}
