package com.alltrails.alltrails.app;

import android.app.Application;
import android.content.Context;
import defpackage.cgg;
import defpackage.eig;
import defpackage.ejf;
import defpackage.fhe;
import defpackage.fp1;
import defpackage.ijc;
import defpackage.ki;
import defpackage.mq1;
import defpackage.owm;
import defpackage.p28;
import defpackage.p61;
import defpackage.qi9;
import defpackage.qp1;
import defpackage.r01;
import defpackage.s39;
import defpackage.sl5;
import defpackage.tab;
import defpackage.u1s;
import defpackage.vz;
import defpackage.w830;
import defpackage.xi50;
import defpackage.xz;
import defpackage.y;
import defpackage.z;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.ApplicationInitTimeBytecodeEntrypoint;
import io.embrace.android.embracesdk.internal.instrumentation.bytecode.AutoSdkInitializationBytecodeEntrypoint;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class AllTrailsApplication extends Application implements ejf, fhe {
    public static final /* synthetic */ int n = 0;
    public qi9 e;
    public cgg f;
    public w830 g;
    public u1s h;
    public xi50 i;
    public ki j;
    public tab k;
    public boolean b = false;
    public final qp1 c = new qp1(new owm((Object) this, (byte) 27));
    public final eig d = new eig((byte) 1, false);
    public final ijc l = new ijc(new z());
    public final sl5 m = fp1.a();

    @Override // defpackage.ehe
    public final Object C() {
        return this.c.C();
    }

    public final void a() {
        ApplicationInitTimeBytecodeEntrypoint.applicationInitStart();
        AutoSdkInitializationBytecodeEntrypoint.onCreate(this);
        if (!this.b) {
            this.b = true;
            ((p28) ((xz) this.c.C())).R0(this);
        }
        super.onCreate();
        ApplicationInitTimeBytecodeEntrypoint.applicationInitEnd();
    }

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        return this.e;
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(this.d.c(context));
    }

    @Override // android.app.Application
    public final void onCreate() throws Exception {
        ApplicationInitTimeBytecodeEntrypoint.applicationInitStart();
        AutoSdkInitializationBytecodeEntrypoint.onCreate(this);
        sl5 sl5VarB = fp1.b();
        sl5VarB.f(mq1.TimeToStartedCold);
        sl5VarB.f(mq1.TimeToInitialDisplay);
        sl5VarB.f(mq1.TimeToFullDisplay);
        mq1.ApplicationStart.startWith(sl5VarB, new vz(this, (byte) 0));
        ApplicationInitTimeBytecodeEntrypoint.applicationInitEnd();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        y.i("AllTrails", "onLowMemory", new OutOfMemoryError("Android reports low memory"));
        try {
            r01.d(s39.z("Received_Memory_Warning"), null);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application
    public final void onTerminate() {
        super.onTerminate();
        y.a("AllTrails", "onTerminate");
    }
}
