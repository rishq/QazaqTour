package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import defpackage.n640;
import defpackage.oi40;
import defpackage.rw30;
import defpackage.ua40;
import defpackage.vk40;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            n640 n640Var = ua40.f.b;
            oi40 oi40Var = new oi40();
            n640Var.getClass();
            ((vk40) new rw30(this, oi40Var).d(this, false)).p0(intent);
        } catch (RemoteException e) {
            zvz.T("RemoteException calling handleNotificationIntent: ".concat(e.toString()));
        }
    }
}
