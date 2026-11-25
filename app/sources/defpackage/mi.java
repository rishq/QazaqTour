package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mi implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ mi(long j, String str, byte b) {
        this.b = b;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        long j = this.c;
        String str = this.d;
        switch (b) {
            case 0:
                if (oi.f == null) {
                    oi.f = new uy2(Long.valueOf(j), null);
                }
                uy2 uy2Var = oi.f;
                if (uy2Var != null) {
                    uy2Var.c = Long.valueOf(j);
                }
                byte b2 = 1;
                if (oi.e.get() <= 0) {
                    mi miVar = new mi(j, str, b2);
                    synchronized (oi.d) {
                        ScheduledExecutorService scheduledExecutorService = oi.b;
                        avc avcVar = avc.a;
                        xuc xucVarB = avc.b(y8c.b());
                        oi.c = scheduledExecutorService.schedule(miVar, xucVarB == null ? 60 : xucVarB.b, TimeUnit.SECONDS);
                        Unit unit = Unit.a;
                    }
                }
                long j2 = oi.i;
                long j3 = j2 > 0 ? (j - j2) / 1000 : 0L;
                un8 un8Var = hw2.a;
                Context contextA = y8c.a();
                xuc xucVarF = avc.f(y8c.b(), false);
                if (xucVarF != null && xucVarF.d && j3 > 0) {
                    ao1 ao1Var = new ao1(contextA, (String) null);
                    Bundle bundle = new Bundle(1);
                    bundle.putCharSequence("fb_aa_time_spent_view_name", str);
                    double d = j3;
                    if (s620.b() && !qp6.a.contains(ao1Var)) {
                        try {
                            ao1Var.e("fb_aa_time_spent_on_view", Double.valueOf(d), bundle, false, oi.b());
                        } catch (Throwable th) {
                            qp6.a(ao1Var, th);
                        }
                    }
                    break;
                }
                uy2 uy2Var2 = oi.f;
                if (uy2Var2 == null) {
                    return;
                }
                uy2Var2.r();
                return;
            default:
                if (oi.f == null) {
                    oi.f = new uy2(Long.valueOf(j), null);
                }
                if (oi.e.get() <= 0) {
                    gsv gsvVar = gsv.c;
                    gsv.z(str, oi.f, oi.h);
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(y8c.a()).edit();
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
                    editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
                    editorEdit.apply();
                    SharedPreferences.Editor editorEdit2 = PreferenceManager.getDefaultSharedPreferences(y8c.a()).edit();
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.callingApplicationPackage");
                    editorEdit2.remove("com.facebook.appevents.SourceApplicationInfo.openedByApplink");
                    editorEdit2.apply();
                    oi.f = null;
                }
                synchronized (oi.d) {
                    oi.c = null;
                    Unit unit2 = Unit.a;
                }
                return;
        }
    }
}
