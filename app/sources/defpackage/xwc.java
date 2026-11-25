package defpackage;

import android.content.Intent;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xwc {
    public static final /* synthetic */ dgh[] c;
    public final v2y a = myh.b(qp.x);
    public kp b;

    static {
        uos uosVar = tos.a;
        c = new dgh[]{uosVar.h(new lkr(hw3.NO_RECEIVER, ((ym4) uosVar.b(xwc.class)).s(), "filePickerIntent", "getFilePickerIntent()Landroid/content/Intent;", 0))};
    }

    public xwc(kp kpVar) {
        this.b = kpVar;
    }

    public final void a(int i, int i2, Intent intent) {
        Uri data;
        if (i == 8395) {
            if (i2 != -1 || intent == null || (data = intent.getData()) == null) {
                data = null;
            }
            kp kpVar = this.b;
            if (kpVar != null) {
                kpVar.a.onReceiveValue(data != null ? new Uri[]{data} : null);
            }
            this.b = null;
        }
    }
}
