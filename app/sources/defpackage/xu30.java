package defpackage;

import android.os.Binder;
import android.util.Log;
import com.qazaqtour.infra.wear.datalayer.QazaqTourWearableListenerService;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.wearable.internal.zzas;
import com.google.android.gms.wearable.internal.zzbj;
import com.google.android.gms.wearable.internal.zzgp;
import com.google.android.gms.wearable.internal.zzhf;
import com.google.android.gms.wearable.internal.zzhg;
import com.google.android.gms.wearable.internal.zzk;
import com.google.android.gms.wearable.internal.zzn;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xu30 extends wy50 {
    public volatile int c = -1;
    public final /* synthetic */ QazaqTourWearableListenerService d;

    public /* synthetic */ xu30(QazaqTourWearableListenerService qazaqtourWearableListenerService) {
        this.d = qazaqtourWearableListenerService;
    }

    @Override // defpackage.ez50
    public final void C0(zzn zznVar) {
        n3(new hl30(this, zznVar, (byte) 5), "onNotificationReceived", zznVar);
    }

    @Override // defpackage.ez50
    public final void G3(zzgp zzgpVar) {
        n3(new l650(this, zzgpVar, false, (byte) 22), "onMessageReceived", zzgpVar);
    }

    @Override // defpackage.ez50
    public final void L1(zzhf zzhfVar) {
        if (n3(new y170(this, zzhfVar, (byte) 0), "onNodeMigrated", d6e.h(zzhfVar.c.i, "DataHolder[rows=", "]"))) {
            return;
        }
        zzhfVar.c.close();
    }

    @Override // defpackage.ez50
    public final void L2(zzbj zzbjVar) {
        n3(new d660(this, zzbjVar, false, (byte) 16), "onChannelEvent", zzbjVar);
    }

    @Override // defpackage.ez50
    public final void M1(DataHolder dataHolder) {
        try {
            if (n3(new y170(this, dataHolder, (byte) 1), "onDataItemChanged", String.valueOf(dataHolder) + ", rows=" + dataHolder.i)) {
                return;
            }
            dataHolder.close();
        } catch (Throwable th) {
            dataHolder.close();
            throw th;
        }
    }

    @Override // defpackage.ez50
    public final void N2(zzk zzkVar) {
        n3(new hl30(this, zzkVar, (byte) 6), "onEntityUpdate", zzkVar);
    }

    @Override // defpackage.ez50
    public final void O1(zzhg zzhgVar) {
        n3(new hl30(this, zzhgVar, (byte) 19), "onPeerDisconnected", zzhgVar);
    }

    @Override // defpackage.ez50
    public final void Y1(zzhg zzhgVar) {
        n3(new hl30(this, zzhgVar, (byte) 18), "onPeerConnected", zzhgVar);
    }

    @Override // defpackage.ez50
    public final void m1(ArrayList arrayList) {
        n3(new hl30(this, arrayList, (byte) 3), "onConnectedNodes", arrayList);
    }

    public final boolean n3(Runnable runnable, String str, Object obj) {
        if (Log.isLoggable("WearableLS", 3)) {
            Log.d("WearableLS", String.format("%s: %s %s", str, this.d.b.toString(), obj));
        }
        int callingUid = Binder.getCallingUid();
        if (callingUid != this.c) {
            if ((!yq60.a(this.d).b() || !mcj.i0(this.d, callingUid, "com.google.android.wearable.app.cn")) && !mcj.W(callingUid, this.d)) {
                Log.e("WearableLS", "Caller is not GooglePlayServices; caller UID: " + callingUid);
                return false;
            }
            this.c = callingUid;
        }
        synchronized (this.d.g) {
            try {
                QazaqTourWearableListenerService qazaqtourWearableListenerService = this.d;
                if (qazaqtourWearableListenerService.h) {
                    return false;
                }
                qazaqtourWearableListenerService.c.post(runnable);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ez50
    public final void o3(zzgp zzgpVar, gw50 gw50Var) {
        n3(new m650((Object) this, (Object) zzgpVar, (Object) gw50Var, (byte) 18), "onRequestReceived", zzgpVar);
    }

    @Override // defpackage.ez50
    public final void x3(zzas zzasVar) {
        n3(new hl30(this, zzasVar, (byte) 4), "onConnectedCapabilityChanged", zzasVar);
    }
}
