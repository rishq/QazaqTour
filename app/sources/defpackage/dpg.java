package defpackage;

import android.app.Activity;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dpg {
    public final Activity a;
    public final u8h b;
    public final jiu c;

    public dpg(Activity activity, u8h u8hVar, jiu jiuVar) {
        this.a = activity;
        this.b = u8hVar;
        this.c = jiuVar;
    }

    public final void a(String str) {
        str.getClass();
        Activity activity = this.a;
        d0f.V0(activity, activity.getString(R.string.menu_share), null, str, null, new hyf((byte) 29), new alg((byte) 2), 20);
    }
}
