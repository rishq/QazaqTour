package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import defpackage.oh9;
import defpackage.tgj;
import defpackage.y830;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    public static final String a = tgj.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        tgj tgjVarD = tgj.d();
        String str = a;
        tgjVarD.a(str, "Requesting diagnostics");
        try {
            y830.d(context).b(new oh9(DiagnosticsWorker.class).b());
        } catch (IllegalStateException e) {
            tgj.d().c(str, "WorkManager is not initialized", e);
        }
    }
}
