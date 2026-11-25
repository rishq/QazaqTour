package defpackage;

import android.content.IntentFilter;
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
public final class vq60 extends wy50 {
    public tpi c;
    public final IntentFilter[] d;

    public vq60(IntentFilter[] intentFilterArr) {
        this.d = intentFilterArr;
    }

    @Override // defpackage.ez50
    public final void L1(zzhf zzhfVar) {
        zzhfVar.c.close();
    }

    @Override // defpackage.ez50
    public final void M1(DataHolder dataHolder) {
        dataHolder.close();
    }

    public final void n3() {
        tpi tpiVar = this.c;
        if (tpiVar != null) {
            tpiVar.b = null;
        }
        this.c = null;
    }

    @Override // defpackage.ez50
    public final void x3(zzas zzasVar) {
        tpi tpiVar = this.c;
        if (tpiVar != null) {
            tpiVar.a(new vo30((Object) zzasVar, (byte) 27));
        }
    }

    @Override // defpackage.ez50
    public final void C0(zzn zznVar) {
    }

    @Override // defpackage.ez50
    public final void G3(zzgp zzgpVar) {
    }

    @Override // defpackage.ez50
    public final void L2(zzbj zzbjVar) {
    }

    @Override // defpackage.ez50
    public final void N2(zzk zzkVar) {
    }

    @Override // defpackage.ez50
    public final void O1(zzhg zzhgVar) {
    }

    @Override // defpackage.ez50
    public final void Y1(zzhg zzhgVar) {
    }

    @Override // defpackage.ez50
    public final void m1(ArrayList arrayList) {
    }

    @Override // defpackage.ez50
    public final void o3(zzgp zzgpVar, gw50 gw50Var) {
    }
}
