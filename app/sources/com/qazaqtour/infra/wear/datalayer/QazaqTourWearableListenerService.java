package com.qazaqtour.infra.wear.datalayer;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.wearable.Channel;
import com.google.android.gms.wearable.internal.zzbu;
import defpackage.ced;
import defpackage.d6e;
import defpackage.dh4;
import defpackage.e0;
import defpackage.e1s;
import defpackage.hm2;
import defpackage.j740;
import defpackage.k170;
import defpackage.myh;
import defpackage.nu50;
import defpackage.odz;
import defpackage.p9b;
import defpackage.q74;
import defpackage.qdz;
import defpackage.qt50;
import defpackage.t74;
import defpackage.to6;
import defpackage.u8;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.xu30;
import defpackage.zd40;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class QazaqTourWearableListenerService extends Service implements q74, dh4 {
    public static final /* synthetic */ int r = 0;
    public ComponentName b;
    public k170 c;
    public xu30 d;
    public Intent e;
    public Looper f;
    public boolean h;
    public p9b j;
    public qdz k;
    public hm2 l;
    public to6 m;
    public odz n;
    public nu50 o;
    public final Object g = new Object();
    public final zd40 i = new zd40(new qt50(this));
    public final v2y p = myh.b(new u8(this, 12));
    public final ConcurrentHashMap q = new ConcurrentHashMap();

    public static String f(zzbu zzbuVar) {
        return d6e.m(zzbuVar.Z(), zzbuVar.e0());
    }

    public final qdz g() {
        qdz qdzVar = this.k;
        if (qdzVar != null) {
            return qdzVar;
        }
        Intrinsics.l("trackRecorder");
        throw null;
    }

    public final odz h() {
        odz odzVar = this.n;
        if (odzVar != null) {
            return odzVar;
        }
        Intrinsics.l("trackRecorderClient");
        throw null;
    }

    public final void i() {
        super.onCreate();
        this.b = new ComponentName(this, QazaqTourWearableListenerService.class.getName());
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onCreate: ".concat(String.valueOf(this.b)));
        }
        Looper looper = this.f;
        if (looper == null) {
            HandlerThread handlerThread = new HandlerThread("WearableListenerService");
            handlerThread.start();
            looper = handlerThread.getLooper();
            this.f = looper;
        }
        this.c = new k170(this, looper);
        Intent intent = new Intent("com.google.android.gms.wearable.BIND_LISTENER");
        this.e = intent;
        intent.setComponent(this.b);
        this.d = new xu30(this);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.BIND_LISTENER") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.CHANNEL_EVENT") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.DATA_CHANGED") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0036, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.NODE_MIGRATED") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x003f, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.MESSAGE_RECEIVED") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0048, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.REQUEST_RECEIVED") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0051, code lost:
    
        if (r1.equals("com.google.android.gms.wearable.CAPABILITY_CHANGED") != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        return r3.d;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.IBinder onBind(android.content.Intent r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L5
            goto L79
        L5:
            java.lang.String r1 = r4.getAction()
            if (r1 != 0) goto Ld
            goto L79
        Ld:
            int r2 = r1.hashCode()
            switch(r2) {
                case -1487371046: goto L4b;
                case -1140095138: goto L42;
                case -786751258: goto L39;
                case 705066793: goto L30;
                case 915816236: goto L27;
                case 1003809169: goto L1e;
                case 1460975593: goto L15;
                default: goto L14;
            }
        L14:
            goto L56
        L15:
            java.lang.String r2 = "com.google.android.gms.wearable.BIND_LISTENER"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L1e:
            java.lang.String r2 = "com.google.android.gms.wearable.CHANNEL_EVENT"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L27:
            java.lang.String r2 = "com.google.android.gms.wearable.DATA_CHANGED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L30:
            java.lang.String r2 = "com.google.android.gms.wearable.NODE_MIGRATED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L39:
            java.lang.String r2 = "com.google.android.gms.wearable.MESSAGE_RECEIVED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L42:
            java.lang.String r2 = "com.google.android.gms.wearable.REQUEST_RECEIVED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
            goto L53
        L4b:
            java.lang.String r2 = "com.google.android.gms.wearable.CAPABILITY_CHANGED"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L56
        L53:
            xu30 r3 = r3.d
            return r3
        L56:
            r3 = 3
            java.lang.String r1 = "WearableLS"
            boolean r3 = android.util.Log.isLoggable(r1, r3)
            if (r3 == 0) goto L79
            java.lang.String r3 = r4.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r2 = "onBind: Provided bind intent ("
            r4.<init>(r2)
            r4.append(r3)
            java.lang.String r3 = ") is not allowed"
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.d(r1, r3)
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService.onBind(android.content.Intent):android.os.IBinder");
    }

    @Override // android.app.Service
    public final void onCreate() {
        ut3.x0(this);
        i();
        hm2 hm2Var = this.l;
        Continuation continuation = null;
        if (hm2Var == null) {
            Intrinsics.l("authenticationStatusReader");
            throw null;
        }
        ced cedVar = new ced(j740.v((e1s) hm2Var.c.d), new e0(this, continuation, (byte) 20), (byte) 2);
        to6 to6Var = this.m;
        if (to6Var != null) {
            uq50.O(cedVar, to6Var);
        } else {
            Intrinsics.l("coroutineScope");
            throw null;
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", "onDestroy: ".concat(String.valueOf(this.b)));
        }
        synchronized (this.g) {
            this.h = true;
            k170 k170Var = this.c;
            if (k170Var == null) {
                throw new IllegalStateException("onDestroy: mServiceHandler not set, did you override onCreate() but forget to call super.onCreate()? component=".concat(String.valueOf(this.b)));
            }
            k170Var.a();
        }
        super.onDestroy();
    }

    @Override // defpackage.dh4
    public final void a(Channel channel) {
    }

    @Override // defpackage.q74
    public final void b(t74 t74Var) {
    }

    @Override // defpackage.dh4
    public final void c(Channel channel) {
    }

    @Override // defpackage.dh4
    public final void d(Channel channel) {
    }

    @Override // defpackage.dh4
    public final void e(Channel channel) {
    }
}
