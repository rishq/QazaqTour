package com.google.android.gms.ads;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import defpackage.n640;
import defpackage.oi40;
import defpackage.rw30;
import defpackage.ua40;
import defpackage.vk40;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            n640 n640Var = ua40.f.b;
            oi40 oi40Var = new oi40();
            n640Var.getClass();
            vk40 vk40Var = (vk40) new rw30(this, oi40Var).d(this, false);
            if (vk40Var == null) {
                zvz.T("OfflineUtils is null");
            } else {
                vk40Var.p0(getIntent());
            }
        } catch (RemoteException e) {
            zvz.T("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}
