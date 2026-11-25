package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.bi10;
import defpackage.br00;
import defpackage.iu;
import defpackage.n;
import defpackage.q5r;
import defpackage.qv2;
import defpackage.rt60;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        br00.b(context);
        rt60 rt60VarA = qv2.a();
        rt60VarA.F(queryParameter);
        rt60VarA.d = q5r.b(iIntValue);
        if (queryParameter2 != null) {
            rt60VarA.c = Base64.decode(queryParameter2, 0);
        }
        iu iuVar = br00.a().d;
        ((Executor) iuVar.e).execute(new bi10(iuVar, rt60VarA.b(), i, new n((byte) 2)));
    }
}
