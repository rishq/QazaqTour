package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import ch.qos.logback.core.joran.action.Action;
import com.google.android.gms.common.a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zzazt;
import com.google.android.gms.internal.ads.zzazw;
import com.google.android.gms.internal.ads.zzbxr;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzo;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hb4 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hb4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.f = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        ym60 ym60Var = (ym60) this.d;
        Handler handler = (Handler) this.e;
        vzi vziVar = (vzi) this.f;
        byte b = 17;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (ym60Var != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new m650(ym60Var, vziVar, b));
            }
            synchronized (o070.Z) {
                try {
                    int i = o070.b0 - 1;
                    o070.b0 = i;
                    if (i == 0) {
                        o070.a0.shutdown();
                        o070.a0 = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            if (ym60Var != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new m650(ym60Var, vziVar, b));
            }
            synchronized (o070.Z) {
                try {
                    int i2 = o070.b0 - 1;
                    o070.b0 = i2;
                    if (i2 == 0) {
                        o070.a0.shutdown();
                        o070.a0 = null;
                    }
                    throw th2;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContains;
        zzazt zzaztVar;
        boolean z;
        long j;
        byte b = 0;
        byte[] bArrH3 = null;
        switch (this.b) {
            case 0:
                jb4 jb4Var = (jb4) ((xp30) this.f).b;
                ozk ozkVar = (ozk) this.d;
                ib4 ib4Var = (ib4) this.c;
                if (ib4Var != null) {
                    jb4Var.A = true;
                    ib4Var.b.c(false);
                    jb4Var.A = false;
                }
                if (ozkVar.isEnabled() && ozkVar.hasSubMenu()) {
                    ((dzk) this.e).s(ozkVar, null, 4);
                    return;
                }
                return;
            case 1:
                j430.i((View) this.c, (o430) this.d, (z930) this.e);
                ((ValueAnimator) this.f).start();
                return;
            case 2:
                puv puvVar = (puv) this.e;
                UUID uuid = (UUID) this.c;
                String string = uuid.toString();
                tgj tgjVarD = tgj.d();
                String str = n930.c;
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                z58 z58Var = (z58) this.d;
                sb.append(z58Var);
                sb.append(")");
                tgjVarD.a(str, sb.toString());
                n930 n930Var = (n930) this.f;
                WorkDatabase workDatabase = n930Var.a;
                WorkDatabase workDatabase2 = n930Var.a;
                workDatabase.c();
                try {
                    t930 t930VarM = workDatabase2.E().m(string);
                    if (t930VarM == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (t930VarM.b == t830.RUNNING) {
                        l930 l930Var = new l930(z58Var, string);
                        m930 m930VarD = workDatabase2.D();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) m930VarD.b;
                        workDatabase_Impl.b();
                        workDatabase_Impl.c();
                        try {
                            ((r39) m930VarD.c).t(l930Var);
                            workDatabase_Impl.x();
                            workDatabase_Impl.t();
                        } catch (Throwable th) {
                            workDatabase_Impl.t();
                            throw th;
                        }
                    } else {
                        tgj.d().g(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                    }
                    puvVar.h(null);
                    workDatabase2.x();
                } catch (Throwable th2) {
                    try {
                        tgj.d().c(n930.c, "Error updating Worker progress", th2);
                        puvVar.i(th2);
                    } finally {
                        workDatabase2.t();
                    }
                    break;
                }
                return;
            case 3:
                Context context = (Context) this.c;
                try {
                    new bh40(context, (String) this.d).c(((to) this.e).a, (oyg) this.f);
                    return;
                } catch (IllegalStateException e) {
                    vl40.e(context).c("InterstitialAd.load", e);
                    return;
                }
            case 4:
                c740 c740Var = (c740) this.c;
                String str2 = (String) this.d;
                r340 r340Var = (r340) this.e;
                zzbxr zzbxrVar = (zzbxr) this.f;
                r350 r350Var = c740Var.b;
                r350Var.e();
                synchronized (r350Var.d) {
                    zContains = r350Var.a.contains(str2);
                    break;
                }
                if (zContains || c740Var.b()) {
                    return;
                }
                r340Var.I3(new ngn(c740Var.a), zzbxrVar, null);
                return;
            case 5:
                new pl40((Context) this.c, (jo) this.d, ((to) this.e).a, b).C((ktr) this.f);
                return;
            case 6:
                Context context2 = (Context) this.c;
                try {
                    new k3l(context2, (String) this.d, ((to) this.e).a, (gc50) this.f).Q();
                    return;
                } catch (IllegalStateException e2) {
                    vl40.e(context2).c("AppOpenAd.load", e2);
                    return;
                }
            case 7:
                Context context3 = (Context) this.c;
                try {
                    new co40(context3, (String) this.d).b(((to) this.e).a, (gc50) this.f);
                    return;
                } catch (IllegalStateException e3) {
                    vl40.e(context3).c("RewardedInterstitialAd.load", e3);
                    return;
                }
            case 8:
                hys hysVar = (hys) this.c;
                z640 z640Var = (z640) this.d;
                e840 e840Var = (e840) this.f;
                try {
                    b740 b740Var = (b740) z640Var.getService();
                    boolean zB = z640Var.b();
                    zzazw zzazwVar = (zzazw) this.e;
                    if (zB) {
                        Parcel parcelL0 = b740Var.l0();
                        m540.c(parcelL0, zzazwVar);
                        Parcel parcelI1 = b740Var.i1(2, parcelL0);
                        zzaztVar = (zzazt) m540.a(parcelI1, zzazt.CREATOR);
                        parcelI1.recycle();
                    } else {
                        Parcel parcelL1 = b740Var.l0();
                        m540.c(parcelL1, zzazwVar);
                        Parcel parcelI2 = b740Var.i1(1, parcelL1);
                        zzaztVar = (zzazt) m540.a(parcelI2, zzazt.CREATOR);
                        parcelI2.recycle();
                    }
                    zzazt zzaztVar2 = zzaztVar;
                    if (!zzaztVar2.e0()) {
                        e840Var.b(new RuntimeException("No entry contents."));
                        wgw.D((wgw) hysVar.e);
                        return;
                    }
                    f840 f840Var = new f840(hysVar, zzaztVar2.Z());
                    int i = f840Var.read();
                    if (i == -1) {
                        throw new IOException("Unable to read from cache.");
                    }
                    f840Var.unread(i);
                    synchronized (zzaztVar2) {
                        z = zzaztVar2.c;
                    }
                    boolean zP0 = zzaztVar2.p0();
                    synchronized (zzaztVar2) {
                        j = zzaztVar2.e;
                    }
                    e840Var.a(new g840(f840Var, z, zP0, j, zzaztVar2.n0()));
                    return;
                } catch (RemoteException e4) {
                    e = e4;
                    Throwable th3 = e;
                    zvz.U("Unable to obtain a cache service instance.", th3);
                    e840Var.b(th3);
                    wgw.D((wgw) hysVar.e);
                    return;
                } catch (IOException e5) {
                    e = e5;
                    Throwable th4 = e;
                    zvz.U("Unable to obtain a cache service instance.", th4);
                    e840Var.b(th4);
                    wgw.D((wgw) hysVar.e);
                    return;
                }
            case 9:
                Context context4 = (Context) this.c;
                try {
                    new sn40(context4, (String) this.d).b(((to) this.e).a, (gc50) this.f);
                    return;
                } catch (IllegalStateException e6) {
                    vl40.e(context4).c("RewardedAd.load", e6);
                    return;
                }
            case 10:
                Object obj = ((gi40) this.c).f;
                gi50.c((zp50) this.d, (fp50) this.e, (qg50) this.f);
                return;
            case 11:
                Uri uri = (Uri) this.c;
                jj40 jj40Var = (jj40) this.d;
                if (Log.isLoggable("WearableClient", 2)) {
                    Log.v("WearableClient", "Executing receiveFileFromChannelTask");
                }
                String scheme = uri.getScheme();
                if (scheme != Action.FILE_ATTRIBUTE && (scheme == null || !scheme.equals(Action.FILE_ATTRIBUTE))) {
                    Log.w("WearableClient", "Channel.receiveFile used with non-file URI");
                    jj40Var.i(new Status(10, "Channel.receiveFile used with non-file URI", null, null));
                    return;
                }
                File file = new File(uri.getPath());
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpen = ParcelFileDescriptor.open(file, 671088640);
                    try {
                        try {
                            tz50 tz50Var = (tz50) ((jq60) this.f).getService();
                            qo60 qo60Var = new qo60(jj40Var, (byte) 6);
                            String str3 = (String) this.e;
                            Parcel parcelE1 = tz50Var.E1();
                            int i2 = vq40.a;
                            parcelE1.writeStrongBinder(qo60Var);
                            parcelE1.writeString(str3);
                            vq40.c(parcelE1, parcelFileDescriptorOpen);
                            tz50Var.i1(38, parcelE1);
                            break;
                        } finally {
                            try {
                                parcelFileDescriptorOpen.close();
                            } catch (IOException e7) {
                                Log.w("WearableClient", "Failed to close targetFd", e7);
                            }
                        }
                    } catch (RemoteException e8) {
                        Log.w("WearableClient", "Channel.receiveFile failed.", e8);
                        jj40Var.i(new Status(8, null, null, null));
                    }
                    try {
                        return;
                    } catch (IOException e9) {
                        return;
                    }
                } catch (FileNotFoundException unused) {
                    Log.w("WearableClient", "File couldn't be opened for Channel.receiveFile: ".concat(file.toString()));
                    jj40Var.i(new Status(13, null, null, null));
                    return;
                }
            case 12:
                ou60 ou60VarQ = ((AppMeasurementDynamiteService) this.f).b.q();
                q950 q950Var = (q950) this.c;
                zzbf zzbfVar = (zzbf) this.d;
                String str4 = (String) this.e;
                ou60VarQ.S1();
                ou60VarQ.Y1();
                if (a.getInstance().isGooglePlayServicesAvailable(((ln60) ou60VarQ.Q1().c).b, 12451000) == 0) {
                    ou60VarQ.c2(new hb4(ou60VarQ, zzbfVar, str4, q950Var, (byte) 16));
                    return;
                } else {
                    ou60VarQ.j().k.b("Not bundling data. Service unavailable or out of date");
                    ou60VarQ.Q1().w2(q950Var, new byte[0]);
                    return;
                }
            case 13:
                ou60 ou60VarQ2 = ((ln60) ((uq60) this.f).c).q();
                AtomicReference atomicReference = (AtomicReference) this.c;
                String str5 = (String) this.d;
                String str6 = (String) this.e;
                ou60VarQ2.S1();
                ou60VarQ2.Y1();
                ou60VarQ2.c2(new p830((Object) ou60VarQ2, (Object) atomicReference, (Object) str5, (Object) str6, (Object) ou60VarQ2.n2(false), (byte) 4));
                return;
            case 14:
                ou60 ou60VarQ3 = ((AppMeasurementDynamiteService) this.f).b.q();
                q950 q950Var2 = (q950) this.c;
                String str7 = (String) this.d;
                String str8 = (String) this.e;
                ou60VarQ3.S1();
                ou60VarQ3.Y1();
                ou60VarQ3.c2(new p830((Object) ou60VarQ3, (Object) str7, (Object) str8, (Object) ou60VarQ3.n2(false), (Object) q950Var2, (byte) 5));
                return;
            case 15:
                synchronized (((AtomicReference) this.c)) {
                    try {
                        try {
                            ou60 ou60Var = (ou60) this.f;
                            j660 j660Var = ou60Var.f;
                            if (j660Var == null) {
                                ou60Var.j().h.b("Failed to get trigger URIs; not connected to service");
                                ((AtomicReference) this.c).notify();
                                return;
                            } else {
                                ((AtomicReference) this.c).set(j660Var.Z((Bundle) this.e, (zzo) this.d));
                                ((ou60) this.f).m2();
                                ((AtomicReference) this.c).notify();
                                return;
                            }
                        } catch (RemoteException e10) {
                            ((ou60) this.f).j().h.a(e10, "Failed to get trigger URIs; remote exception");
                            ((AtomicReference) this.c).notify();
                        }
                    } catch (Throwable th5) {
                        ((AtomicReference) this.c).notify();
                        throw th5;
                    }
                }
                break;
            case 16:
                q950 q950Var3 = (q950) this.e;
                ou60 ou60Var2 = (ou60) this.f;
                try {
                    try {
                        j660 j660Var2 = ou60Var2.f;
                        if (j660Var2 == null) {
                            ou60Var2.j().h.b("Discarding data. Failed to send event to service to bundle");
                            ou60Var2.Q1().w2(q950Var3, null);
                        } else {
                            bArrH3 = j660Var2.H3((zzbf) this.c, (String) this.d);
                            ou60Var2.m2();
                            ou60Var2.Q1().w2(q950Var3, bArrH3);
                        }
                        return;
                    } catch (RemoteException e11) {
                        ou60Var2.j().h.a(e11, "Failed to send event to the service to bundle");
                        ou60Var2.Q1().w2(q950Var3, bArrH3);
                        return;
                    }
                } catch (Throwable th6) {
                    ou60Var2.Q1().w2(q950Var3, bArrH3);
                    throw th6;
                }
            case 17:
                ax60 ax60Var = (ax60) ((iq60) this.f).b;
                qy60 qy60VarD0 = ax60Var.d0();
                String str9 = (String) this.d;
                Bundle bundle = (Bundle) this.e;
                ax60Var.g().getClass();
                zzbf zzbfVarH2 = qy60VarD0.h2(str9, bundle, "auto", System.currentTimeMillis(), false);
                cn1.x(zzbfVarH2);
                ax60Var.p(zzbfVarH2, (String) this.c);
                return;
            case 18:
                a();
                return;
            default:
                a470 a470Var = (a470) this.c;
                ia50 ia50Var = (ia50) this.d;
                ArrayDeque arrayDeque = (ArrayDeque) this.e;
                ArrayDeque arrayDeque2 = (ArrayDeque) this.f;
                a470Var.d(ia50Var, arrayDeque, "to");
                a470Var.d(ia50Var, arrayDeque2, "of");
                return;
        }
    }

    public /* synthetic */ hb4(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
