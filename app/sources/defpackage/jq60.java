package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.wearable.internal.zzf;
import com.google.android.gms.wearable.internal.zzhq;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jq60 extends e1f {
    public final ExecutorService a;
    public final w030 b;
    public final w030 c;
    public final w030 d;
    public final w030 e;
    public final w030 f;
    public final w030 g;
    public final w030 h;
    public final w030 i;
    public final w030 j;
    public final w030 k;
    public final yq60 l;
    public final yna m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq60(Context context, Looper looper, jq4 jq4Var, l1f l1fVar, m1f m1fVar) {
        super(context, looper, 14, jq4Var, l1fVar, m1fVar);
        ExecutorService executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        yq60 yq60VarA = yq60.a(context);
        this.b = new w030();
        this.c = new w030();
        this.d = new w030();
        this.e = new w030();
        this.f = new w030();
        this.g = new w030();
        this.h = new w030();
        this.i = new w030();
        this.j = new w030();
        this.k = new w030();
        new HashMap();
        new HashMap();
        cn1.x(executorServiceUnconfigurableExecutorService);
        this.a = executorServiceUnconfigurableExecutorService;
        this.l = yq60VarA;
        nu50 nu50Var = new nu50(context, (short) 0);
        yna ynaVar = new yna();
        ynaVar.c = nu50Var;
        this.m = ynaVar;
    }

    public final void b(vo30 vo30Var, e140 e140Var, tpi tpiVar, IntentFilter[] intentFilterArr) {
        w030 w030Var = this.k;
        vq60 vq60Var = new vq60(intentFilterArr);
        vq60Var.c = tpiVar;
        synchronized (((HashMap) w030Var.c)) {
            try {
                if (((HashMap) w030Var.c).get(e140Var) != null) {
                    if (Log.isLoggable("WearableClient", 2)) {
                        Log.v("WearableClient", "duplicate listener: ".concat(String.valueOf(e140Var)));
                    }
                    vo30Var.j(new Status(4001, null, null, null));
                    return;
                }
                if (Log.isLoggable("WearableClient", 2)) {
                    Log.v("WearableClient", "new listener: ".concat(String.valueOf(e140Var)));
                }
                ((HashMap) w030Var.c).put(e140Var, vq60Var);
                try {
                    tz50 tz50Var = (tz50) getService();
                    z060 z060Var = new z060((HashMap) w030Var.c, e140Var, vo30Var);
                    zzf zzfVar = new zzf(vq60Var);
                    Parcel parcelE1 = tz50Var.E1();
                    int i = vq40.a;
                    parcelE1.writeStrongBinder(z060Var);
                    vq40.c(parcelE1, zzfVar);
                    tz50Var.i1(16, parcelE1);
                } catch (RemoteException e) {
                    if (Log.isLoggable("WearableClient", 3)) {
                        Log.d("WearableClient", "addListener failed, removing listener: ".concat(String.valueOf(e140Var)));
                    }
                    ((HashMap) w030Var.c).remove(e140Var);
                    throw e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(ym60 ym60Var, e140 e140Var) {
        w030 w030Var = this.k;
        synchronized (((HashMap) w030Var.c)) {
            try {
                vq60 vq60Var = (vq60) ((HashMap) w030Var.c).remove(e140Var);
                if (vq60Var == null) {
                    if (Log.isLoggable("WearableClient", 2)) {
                        Log.v("WearableClient", "remove Listener unknown: ".concat(String.valueOf(e140Var)));
                    }
                    ym60Var.j(new Status(4002, null, null, null));
                    return;
                }
                vq60Var.n3();
                if (Log.isLoggable("WearableClient", 2)) {
                    Log.v("WearableClient", "service.removeListener: ".concat(String.valueOf(e140Var)));
                }
                tz50 tz50Var = (tz50) getService();
                z060 z060Var = new z060((HashMap) w030Var.c, e140Var, ym60Var);
                zzhq zzhqVar = new zzhq(vq60Var);
                Parcel parcelE1 = tz50Var.E1();
                int i = vq40.a;
                parcelE1.writeStrongBinder(z060Var);
                vq40.c(parcelE1, zzhqVar);
                tz50Var.i1(17, parcelE1);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.m33, defpackage.qh1
    public final void connect(k33 k33Var) {
        if (!requiresGooglePlayServices()) {
            try {
                Bundle bundle = getContext().getPackageManager().getApplicationInfo("com.google.android.wearable.app.cn", 128).metaData;
                int i = bundle != null ? bundle.getInt("com.google.android.wearable.api.version", 0) : 0;
                if (i < 8600000) {
                    Log.w("WearableClient", "The Wear OS app is out of date. Requires API version 8600000 but found " + i);
                    Context context = getContext();
                    Context context2 = getContext();
                    Intent intent = new Intent("com.google.android.wearable.app.cn.UPDATE_ANDROID_WEAR").setPackage("com.google.android.wearable.app.cn");
                    if (context2.getPackageManager().resolveActivity(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) == null) {
                        intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.wearable.app.cn").build());
                    }
                    triggerNotAvailable(k33Var, 6, PendingIntent.getActivity(context, 0, intent, j350.a));
                    return;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                triggerNotAvailable(k33Var, 16, null);
                return;
            }
        }
        super.connect(k33Var);
    }

    @Override // defpackage.m33
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.wearable.internal.IWearableService");
        return iInterfaceQueryLocalInterface instanceof tz50 ? (tz50) iInterfaceQueryLocalInterface : new tz50(iBinder);
    }

    @Override // defpackage.m33
    public final Feature[] getApiFeatures() {
        return kp60.b;
    }

    @Override // defpackage.m33
    public final int getMinApkVersion() {
        return 8600000;
    }

    @Override // defpackage.m33
    public final String getServiceDescriptor() {
        return "com.google.android.gms.wearable.internal.IWearableService";
    }

    @Override // defpackage.m33
    public final String getStartServiceAction() {
        return "com.google.android.gms.wearable.BIND";
    }

    @Override // defpackage.m33
    public final String getStartServicePackage() {
        return this.l.b() ? "com.google.android.wearable.app.cn" : "com.google.android.gms";
    }

    @Override // defpackage.m33
    public final void onPostInitHandler(int i, IBinder iBinder, Bundle bundle, int i2) {
        if (Log.isLoggable("WearableClient", 2)) {
            Log.v("WearableClient", "onPostInitHandler: statusCode " + i);
        }
        if (i == 0) {
            this.b.x(iBinder);
            this.c.x(iBinder);
            this.d.x(iBinder);
            this.f.x(iBinder);
            this.g.x(iBinder);
            this.h.x(iBinder);
            this.i.x(iBinder);
            this.j.x(iBinder);
            this.k.x(iBinder);
            this.e.x(iBinder);
            i = 0;
        }
        super.onPostInitHandler(i, iBinder, bundle, i2);
    }

    @Override // defpackage.m33, defpackage.qh1
    public final boolean requiresGooglePlayServices() {
        return !this.l.b();
    }

    @Override // defpackage.m33
    public final boolean usesClientTelemetry() {
        return true;
    }
}
