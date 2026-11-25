package defpackage;

import android.app.Activity;
import android.content.Context;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.parks.a;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l9p {
    public final Activity a;

    public l9p(Activity activity) {
        activity.getClass();
        this.a = activity;
    }

    public final void a(php phpVar, ParkScreenDeepLink parkScreenDeepLink) {
        phpVar.getClass();
        int i = ParkActivity.L;
        Activity activity = this.a;
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        activity.startActivity(a.a(applicationContext, phpVar.a, parkScreenDeepLink, null, 8));
    }
}
