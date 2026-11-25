package androidx.wear.remote.interactions;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.wearable.internal.zzhg;
import defpackage.dgn;
import defpackage.hys;
import defpackage.l7o;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements l7o {
    public final /* synthetic */ dgn b;
    public final /* synthetic */ Intent c;
    public final /* synthetic */ RemoteActivityHelper$RemoteIntentResultReceiver d;
    public final /* synthetic */ zzhg e;

    public a(dgn dgnVar, hys hysVar, Intent intent, RemoteActivityHelper$RemoteIntentResultReceiver remoteActivityHelper$RemoteIntentResultReceiver, zzhg zzhgVar) {
        this.b = dgnVar;
        this.c = intent;
        this.d = remoteActivityHelper$RemoteIntentResultReceiver;
        this.e = zzhgVar;
    }

    @Override // defpackage.l7o
    public final void onSuccess(Object obj) {
        String str = (String) obj;
        if (str == null) {
            str = "com.google.android.wearable.app";
        }
        ((Context) ((hys) this.b.c).c).sendBroadcast(hys.i(this.c, this.d, this.e.b, str));
    }
}
