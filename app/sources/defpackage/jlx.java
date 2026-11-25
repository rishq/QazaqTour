package defpackage;

import android.content.Context;
import android.content.Intent;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jlx {
    public static Intent a(Context context, rgx rgxVar) {
        context.getClass();
        rgxVar.getClass();
        Intent intent = new Intent(context, (Class<?>) SubscriptionManagementActivity.class);
        t8h t8hVar = u8h.d;
        try {
            t8hVar.getClass();
            intent.putExtra("start_destination", t8hVar.c(rgx.Companion.serializer(), rgxVar)).getClass();
        } catch (Exception unused) {
        }
        return intent;
    }
}
