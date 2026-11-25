package androidx.wear.remote.interactions;

import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.tw3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/wear/remote/interactions/RemoteActivityHelper$RemoteIntentResultReceiver", "Landroid/os/ResultReceiver;", "wear-remote-interactions_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
final class RemoteActivityHelper$RemoteIntentResultReceiver extends ResultReceiver {
    public final tw3 b;
    public int c;
    public int d;

    public RemoteActivityHelper$RemoteIntentResultReceiver(tw3 tw3Var, int i) {
        super(null);
        this.b = tw3Var;
        this.c = i;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        int i2 = this.c - 1;
        this.c = i2;
        if (i != 0) {
            this.d++;
        }
        if (i2 > 0) {
            return;
        }
        int i3 = this.d;
        tw3 tw3Var = this.b;
        if (i3 == 0) {
            tw3Var.a(null);
        } else {
            tw3Var.b(new RemoteActivityHelper$RemoteIntentException("There was an error while starting remote activity."));
        }
    }
}
