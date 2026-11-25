package defpackage;

import android.app.Activity;
import android.content.Context;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pxn {
    public final Activity a;

    public pxn(Activity activity) {
        this.a = activity;
    }

    public final void a(ywn ywnVar) {
        int i = ObservationsActivity.F;
        Activity activity = this.a;
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        activity.startActivity(thj.L(applicationContext, ywnVar));
    }
}
