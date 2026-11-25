package defpackage;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import com.alltrails.alltrails.R;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class car implements baw {
    public final Intent b(Context context, UpsellTrigger upsellTrigger) {
        context.getClass();
        upsellTrigger.getClass();
        Intent intent = new Intent(context, (Class<?>) ProUpgradeActivity.class);
        t9h t9hVar = ProUpgradeActivity.j;
        try {
            t9hVar.getClass();
            Intent intentPutExtra = intent.putExtra("arg:pro_upgrade_activity_trigger_data", t9hVar.c(UpsellTrigger.Companion.serializer(), upsellTrigger));
            intentPutExtra.getClass();
            return intentPutExtra;
        } catch (Exception unused) {
            return intent;
        }
    }

    public final void c(Activity activity, UpsellTrigger upsellTrigger, yj yjVar) {
        activity.getClass();
        upsellTrigger.getClass();
        Intent intentB = b(activity, upsellTrigger);
        ActivityOptions activityOptionsMakeCustomAnimation = ActivityOptions.makeCustomAnimation(activity, R.anim.upsell_fade_in, 0);
        pxm pxmVar = new pxm(activityOptionsMakeCustomAnimation);
        if (yjVar != null) {
            yjVar.a(intentB, pxmVar);
        } else {
            activity.startActivity(intentB, activityOptionsMakeCustomAnimation.toBundle());
        }
    }
}
