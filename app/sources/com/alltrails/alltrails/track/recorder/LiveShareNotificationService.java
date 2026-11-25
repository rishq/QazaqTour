package com.alltrails.alltrails.track.recorder;

import android.content.Context;
import android.content.Intent;
import defpackage.h48;
import defpackage.k3l;
import defpackage.ln1;
import defpackage.snc;
import defpackage.to6;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class LiveShareNotificationService extends h48 {
    public static final /* synthetic */ int c = 0;
    public k3l a;
    public to6 b;

    @Override // defpackage.h48, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        super.onReceive(context, intent);
        to6 to6Var = this.b;
        Continuation continuation = null;
        if (to6Var != null) {
            ln1.f0(to6Var, null, null, new snc(intent, context, this, continuation, (byte) 17), 3);
        } else {
            Intrinsics.l("appCoroutineScope");
            throw null;
        }
    }
}
