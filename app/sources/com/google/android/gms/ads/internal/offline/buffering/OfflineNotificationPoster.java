package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.mpi;
import defpackage.n640;
import defpackage.ngn;
import defpackage.oi40;
import defpackage.ppi;
import defpackage.rw30;
import defpackage.ua40;
import defpackage.vk40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class OfflineNotificationPoster extends Worker {
    public final vk40 g;

    public OfflineNotificationPoster(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        n640 n640Var = ua40.f.b;
        oi40 oi40Var = new oi40();
        n640Var.getClass();
        this.g = (vk40) new rw30(context, oi40Var).d(context, false);
    }

    @Override // androidx.work.Worker
    public final ppi doWork() {
        try {
            this.g.Q1(new ngn(getApplicationContext()), new zza(getInputData().d("uri"), getInputData().d("gws_query_id"), getInputData().d("image_url")));
            return ppi.a();
        } catch (RemoteException unused) {
            return new mpi();
        }
    }
}
