package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzdw;
import defpackage.bt60;
import defpackage.cn1;
import defpackage.cu60;
import defpackage.dn60;
import defpackage.du60;
import defpackage.fr60;
import defpackage.gs60;
import defpackage.h7g;
import defpackage.hb4;
import defpackage.hr30;
import defpackage.j52;
import defpackage.jc50;
import defpackage.ji;
import defpackage.jp60;
import defpackage.k530;
import defpackage.l650;
import defpackage.ln60;
import defpackage.lng;
import defpackage.lq60;
import defpackage.m62;
import defpackage.ne20;
import defpackage.ngn;
import defpackage.os60;
import defpackage.q950;
import defpackage.qc60;
import defpackage.qy60;
import defpackage.rn60;
import defpackage.se40;
import defpackage.so1;
import defpackage.uq60;
import defpackage.uz60;
import defpackage.w950;
import defpackage.wu30;
import defpackage.x850;
import defpackage.xq60;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class AppMeasurementDynamiteService extends x850 {
    public ln60 b;
    public final j52 c;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.b = null;
        this.c = new j52(0);
    }

    @Override // defpackage.h750
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        l0();
        this.b.l().Z1(j, str);
    }

    @Override // defpackage.h750
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.h2(str, str2, bundle);
    }

    @Override // defpackage.h750
    public void clearMeasurementEnabled(long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.Y1();
        Object obj = null;
        uq60Var.m().d2(new l650(uq60Var, obj, false, (byte) 15));
    }

    @Override // defpackage.h750
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        l0();
        this.b.l().d2(j, str);
    }

    @Override // defpackage.h750
    public void generateEventId(q950 q950Var) throws RemoteException {
        l0();
        qy60 qy60Var = this.b.m;
        ln60.c(qy60Var);
        long jM1 = qy60Var.M1();
        l0();
        qy60 qy60Var2 = this.b.m;
        ln60.c(qy60Var2);
        qy60Var2.s2(q950Var, jM1);
    }

    @Override // defpackage.h750
    public void getAppInstanceId(q950 q950Var) throws RemoteException {
        l0();
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        dn60Var.d2(new rn60(this, q950Var, (byte) 0));
    }

    @Override // defpackage.h750
    public void getCachedAppInstanceId(q950 q950Var) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        i1((String) uq60Var.i.get(), q950Var);
    }

    @Override // defpackage.h750
    public void getConditionalUserProperties(String str, String str2, q950 q950Var) throws RemoteException {
        l0();
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        dn60Var.d2(new hb4(this, q950Var, str, str2, (byte) 14));
    }

    @Override // defpackage.h750
    public void getCurrentScreenClass(q950 q950Var) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        cu60 cu60Var = ((ln60) uq60Var.c).p;
        ln60.d(cu60Var);
        du60 du60Var = cu60Var.e;
        i1(du60Var != null ? du60Var.b : null, q950Var);
    }

    @Override // defpackage.h750
    public void getCurrentScreenName(q950 q950Var) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        cu60 cu60Var = ((ln60) uq60Var.c).p;
        ln60.d(cu60Var);
        du60 du60Var = cu60Var.e;
        i1(du60Var != null ? du60Var.a : null, q950Var);
    }

    @Override // defpackage.h750
    public void getGmpAppId(q950 q950Var) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ln60 ln60Var = (ln60) uq60Var.c;
        String string = ln60Var.c;
        if (string == null) {
            string = null;
            try {
                Context context = ln60Var.b;
                String strU = ln60Var.t;
                cn1.x(context);
                Resources resources = context.getResources();
                if (TextUtils.isEmpty(strU)) {
                    strU = ne20.u(context);
                }
                int identifier = resources.getIdentifier("google_app_id", "string", strU);
                if (identifier != 0) {
                    try {
                        string = resources.getString(identifier);
                    } catch (Resources.NotFoundException unused) {
                    }
                }
            } catch (IllegalStateException e) {
                qc60 qc60Var = ln60Var.j;
                ln60.e(qc60Var);
                qc60Var.h.a(e, "getGoogleAppId failed with exception");
            }
        }
        i1(string, q950Var);
    }

    @Override // defpackage.h750
    public void getMaxUserProperties(String str, q950 q950Var) throws RemoteException {
        l0();
        ln60.d(this.b.q);
        cn1.u(str);
        l0();
        qy60 qy60Var = this.b.m;
        ln60.c(qy60Var);
        qy60Var.r2(q950Var, 25);
    }

    @Override // defpackage.h750
    public void getSessionId(q950 q950Var) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.m().d2(new l650(uq60Var, q950Var, false, (byte) 14));
    }

    @Override // defpackage.h750
    public void getTestFlag(q950 q950Var, int i) throws RemoteException {
        l0();
        if (i == 0) {
            qy60 qy60Var = this.b.m;
            ln60.c(qy60Var);
            uq60 uq60Var = this.b.q;
            ln60.d(uq60Var);
            AtomicReference atomicReference = new AtomicReference();
            qy60Var.q2((String) uq60Var.m().Y1(atomicReference, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, "String test flag value", new xq60(uq60Var, atomicReference)), q950Var);
            return;
        }
        byte b = 1;
        if (i == 1) {
            qy60 qy60Var2 = this.b.m;
            ln60.c(qy60Var2);
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            qy60Var2.s2(q950Var, ((Long) uq60Var2.m().Y1(atomicReference2, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, "long test flag value", new gs60(uq60Var2, atomicReference2, b))).longValue());
            return;
        }
        if (i == 2) {
            qy60 qy60Var3 = this.b.m;
            ln60.c(qy60Var3);
            uq60 uq60Var3 = this.b.q;
            ln60.d(uq60Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            double dDoubleValue = ((Double) uq60Var3.m().Y1(atomicReference3, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, "double test flag value", new bt60(uq60Var3, atomicReference3, b))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", dDoubleValue);
            try {
                q950Var.j0(bundle);
                return;
            } catch (RemoteException e) {
                qc60 qc60Var = ((ln60) qy60Var3.c).j;
                ln60.e(qc60Var);
                qc60Var.k.a(e, "Error returning double value to wrapper");
                return;
            }
        }
        byte b2 = 0;
        if (i == 3) {
            qy60 qy60Var4 = this.b.m;
            ln60.c(qy60Var4);
            uq60 uq60Var4 = this.b.q;
            ln60.d(uq60Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            qy60Var4.r2(q950Var, ((Integer) uq60Var4.m().Y1(atomicReference4, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, "int test flag value", new bt60(uq60Var4, atomicReference4, b2))).intValue());
            return;
        }
        if (i != 4) {
            return;
        }
        qy60 qy60Var5 = this.b.m;
        ln60.c(qy60Var5);
        uq60 uq60Var5 = this.b.q;
        ln60.d(uq60Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        qy60Var5.v2(q950Var, ((Boolean) uq60Var5.m().Y1(atomicReference5, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME, "boolean test flag value", new gs60(uq60Var5, atomicReference5, b2))).booleanValue());
    }

    @Override // defpackage.h750
    public void getUserProperties(String str, String str2, boolean z, q950 q950Var) throws RemoteException {
        l0();
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        dn60Var.d2(new jp60(this, q950Var, str, str2, z, (byte) 0));
    }

    public final void i1(String str, q950 q950Var) {
        l0();
        qy60 qy60Var = this.b.m;
        ln60.c(qy60Var);
        qy60Var.q2(str, q950Var);
    }

    @Override // defpackage.h750
    public void initForTests(Map map) throws RemoteException {
        l0();
    }

    @Override // defpackage.h750
    public void initialize(h7g h7gVar, zzdw zzdwVar, long j) throws RemoteException {
        ln60 ln60Var = this.b;
        if (ln60Var == null) {
            Context context = (Context) ngn.E3(h7gVar);
            cn1.x(context);
            this.b = ln60.a(context, zzdwVar, Long.valueOf(j));
        } else {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.k.b("Attempting to initialize multiple times");
        }
    }

    @Override // defpackage.h750
    public void isDataCollectionEnabled(q950 q950Var) throws RemoteException {
        l0();
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        dn60Var.d2(new rn60(this, q950Var, (byte) 1));
    }

    public final void l0() {
        if (this.b != null) {
            return;
        }
        k530.f("Attempting to perform action before initialize.");
    }

    @Override // defpackage.h750
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.i2(str, str2, bundle, z, z2, j);
    }

    @Override // defpackage.h750
    public void logEventAndBundle(String str, String str2, Bundle bundle, q950 q950Var, long j) throws RemoteException {
        l0();
        cn1.u(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        zzbf zzbfVar = new zzbf(str2, new zzbe(bundle), "app", j);
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        dn60Var.d2(new hb4(this, q950Var, zzbfVar, str, (byte) 12));
    }

    @Override // defpackage.h750
    public void logHealthData(int i, String str, h7g h7gVar, h7g h7gVar2, h7g h7gVar3) throws RemoteException {
        l0();
        Object objE3 = h7gVar == null ? null : ngn.E3(h7gVar);
        Object objE4 = h7gVar2 == null ? null : ngn.E3(h7gVar2);
        Object objE5 = h7gVar3 != null ? ngn.E3(h7gVar3) : null;
        qc60 qc60Var = this.b.j;
        ln60.e(qc60Var);
        qc60Var.b2(i, true, false, str, objE3, objE4, objE5);
    }

    @Override // defpackage.h750
    public void onActivityCreated(h7g h7gVar, Bundle bundle, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ji jiVar = uq60Var.e;
        if (jiVar != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
            jiVar.onActivityCreated((Activity) ngn.E3(h7gVar), bundle);
        }
    }

    @Override // defpackage.h750
    public void onActivityDestroyed(h7g h7gVar, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ji jiVar = uq60Var.e;
        if (jiVar != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
            jiVar.onActivityDestroyed((Activity) ngn.E3(h7gVar));
        }
    }

    @Override // defpackage.h750
    public void onActivityPaused(h7g h7gVar, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ji jiVar = uq60Var.e;
        if (jiVar != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
            jiVar.onActivityPaused((Activity) ngn.E3(h7gVar));
        }
    }

    @Override // defpackage.h750
    public void onActivityResumed(h7g h7gVar, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ji jiVar = uq60Var.e;
        if (jiVar != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
            jiVar.onActivityResumed((Activity) ngn.E3(h7gVar));
        }
    }

    @Override // defpackage.h750
    public void onActivitySaveInstanceState(h7g h7gVar, q950 q950Var, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        ji jiVar = uq60Var.e;
        Bundle bundle = new Bundle();
        if (jiVar != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
            jiVar.onActivitySaveInstanceState((Activity) ngn.E3(h7gVar), bundle);
        }
        try {
            q950Var.j0(bundle);
        } catch (RemoteException e) {
            qc60 qc60Var = this.b.j;
            ln60.e(qc60Var);
            qc60Var.k.a(e, "Error returning bundle value to wrapper");
        }
    }

    @Override // defpackage.h750
    public void onActivityStarted(h7g h7gVar, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        if (uq60Var.e != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
        }
    }

    @Override // defpackage.h750
    public void onActivityStopped(h7g h7gVar, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        if (uq60Var.e != null) {
            uq60 uq60Var2 = this.b.q;
            ln60.d(uq60Var2);
            uq60Var2.s2();
        }
    }

    @Override // defpackage.h750
    public void performAction(Bundle bundle, q950 q950Var, long j) throws RemoteException {
        l0();
        q950Var.j0(null);
    }

    @Override // defpackage.h750
    public void registerOnMeasurementEventListener(w950 w950Var) throws RemoteException {
        Object so1Var;
        l0();
        synchronized (this.c) {
            try {
                so1Var = (lq60) this.c.get(Integer.valueOf(w950Var.b()));
                if (so1Var == null) {
                    so1Var = new so1(this, w950Var);
                    this.c.put(Integer.valueOf(w950Var.b()), so1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.Y1();
        if (uq60Var.g.add(so1Var)) {
            return;
        }
        uq60Var.j().k.b("OnEventListener already registered");
    }

    @Override // defpackage.h750
    public void resetAnalyticsData(long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.t(null);
        uq60Var.m().d2(new os60(uq60Var, j, (byte) 1));
    }

    @Override // defpackage.h750
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        l0();
        ln60 ln60Var = this.b;
        if (bundle == null) {
            qc60 qc60Var = ln60Var.j;
            ln60.e(qc60Var);
            qc60Var.h.b("Conditional user property must not be null");
        } else {
            uq60 uq60Var = ln60Var.q;
            ln60.d(uq60Var);
            uq60Var.w2(bundle, j);
        }
    }

    @Override // defpackage.h750
    public void setConsent(Bundle bundle, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        dn60 dn60VarM = uq60Var.m();
        hr30 hr30Var = new hr30();
        hr30Var.d = uq60Var;
        hr30Var.e = bundle;
        hr30Var.c = j;
        dn60VarM.e2(hr30Var);
    }

    @Override // defpackage.h750
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.e2(bundle, -20, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        if (r7 > 500) goto L27;
     */
    @Override // defpackage.h750
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreen(defpackage.h7g r3, java.lang.String r4, java.lang.String r5, long r6) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreen(h7g, java.lang.String, java.lang.String, long):void");
    }

    @Override // defpackage.h750
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.Y1();
        uq60Var.m().d2(new m62(uq60Var, z, (byte) 6));
    }

    @Override // defpackage.h750
    public void setDefaultEventParameters(Bundle bundle) {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        dn60 dn60VarM = uq60Var.m();
        fr60 fr60Var = new fr60();
        fr60Var.d = uq60Var;
        fr60Var.c = bundle2;
        dn60VarM.d2(fr60Var);
    }

    @Override // defpackage.h750
    public void setEventInterceptor(w950 w950Var) throws RemoteException {
        l0();
        boolean z = false;
        lng lngVar = new lng(this, w950Var, z, (byte) 5);
        dn60 dn60Var = this.b.k;
        ln60.e(dn60Var);
        boolean zF2 = dn60Var.f2();
        ln60 ln60Var = this.b;
        if (!zF2) {
            dn60 dn60Var2 = ln60Var.k;
            ln60.e(dn60Var2);
            dn60Var2.d2(new l650(this, lngVar, z, (byte) 16));
            return;
        }
        uq60 uq60Var = ln60Var.q;
        ln60.d(uq60Var);
        uq60Var.S1();
        uq60Var.Y1();
        lng lngVar2 = uq60Var.f;
        if (lngVar != lngVar2) {
            cn1.z("EventInterceptor already set.", lngVar2 == null);
        }
        uq60Var.f = lngVar;
    }

    @Override // defpackage.h750
    public void setInstanceIdProvider(jc50 jc50Var) throws RemoteException {
        l0();
    }

    @Override // defpackage.h750
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        Boolean boolValueOf = Boolean.valueOf(z);
        uq60Var.Y1();
        uq60Var.m().d2(new l650(uq60Var, boolValueOf, false, (byte) 15));
    }

    @Override // defpackage.h750
    public void setMinimumSessionDuration(long j) throws RemoteException {
        l0();
    }

    @Override // defpackage.h750
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.m().d2(new os60(uq60Var, j, (byte) 0));
    }

    @Override // defpackage.h750
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uz60.a();
        wu30 wu30Var = ((ln60) uq60Var.c).h;
        if (wu30Var.e2(null, se40.x0)) {
            Uri data = intent.getData();
            if (data == null) {
                uq60Var.j().n.b("Activity intent has no data. Preview Mode was not enabled.");
                return;
            }
            String queryParameter = data.getQueryParameter("sgtm_debug_enable");
            if (queryParameter == null || !queryParameter.equals("1")) {
                uq60Var.j().n.b("Preview Mode was not enabled.");
                wu30Var.e = null;
                return;
            }
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            uq60Var.j().n.a(queryParameter2, "Preview Mode was enabled. Using the sgtmPreviewKey: ");
            wu30Var.e = queryParameter2;
        }
    }

    @Override // defpackage.h750
    public void setUserId(String str, long j) throws RemoteException {
        l0();
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        if (str != null && TextUtils.isEmpty(str)) {
            qc60 qc60Var = ((ln60) uq60Var.c).j;
            ln60.e(qc60Var);
            qc60Var.k.b("User ID must be non-empty or null");
        } else {
            dn60 dn60VarM = uq60Var.m();
            l650 l650Var = new l650();
            l650Var.c = uq60Var;
            l650Var.d = str;
            dn60VarM.d2(l650Var);
            uq60Var.j2(null, "_id", str, true, j);
        }
    }

    @Override // defpackage.h750
    public void setUserProperty(String str, String str2, h7g h7gVar, boolean z, long j) throws RemoteException {
        l0();
        Object objE3 = ngn.E3(h7gVar);
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.j2(str, str2, objE3, z, j);
    }

    @Override // defpackage.h750
    public void unregisterOnMeasurementEventListener(w950 w950Var) throws RemoteException {
        Object so1Var;
        l0();
        synchronized (this.c) {
            so1Var = (lq60) this.c.remove(Integer.valueOf(w950Var.b()));
        }
        if (so1Var == null) {
            so1Var = new so1(this, w950Var);
        }
        uq60 uq60Var = this.b.q;
        ln60.d(uq60Var);
        uq60Var.Y1();
        if (uq60Var.g.remove(so1Var)) {
            return;
        }
        uq60Var.j().k.b("OnEventListener had not been registered");
    }
}
