package defpackage;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzba;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class id50 extends em40 {
    public final sp40 b;
    public final zzbud c;

    public id50(sp40 sp40Var, zzbud zzbudVar) {
        this.b = sp40Var;
        this.c = zzbudVar;
    }

    @Override // defpackage.fm40
    public final void A2(zzbb zzbbVar) {
        zzbbVar.getClass();
        this.b.b(new zzba(zzbbVar.b, zzbbVar.c));
    }

    @Override // defpackage.fm40
    public final void B1(ParcelFileDescriptor parcelFileDescriptor, zzbud zzbudVar) {
        this.b.a(new qd50(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), zzbudVar));
    }

    @Override // defpackage.fm40
    public final void V2(ParcelFileDescriptor parcelFileDescriptor) {
        this.b.a(new qd50(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), this.c));
    }
}
