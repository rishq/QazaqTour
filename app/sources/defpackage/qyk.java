package defpackage;

import android.app.ActivityManager;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qyk {
    public final Context a;
    public final ActivityManager b;
    public final ymg c;
    public final float d;

    public qyk(Context context) {
        this.d = 1.0f;
        this.a = context;
        ActivityManager activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY);
        this.b = activityManager;
        this.c = new ymg((Object) context.getResources().getDisplayMetrics(), (byte) 7);
        if (activityManager.isLowRamDevice()) {
            this.d = 0.0f;
        }
    }
}
