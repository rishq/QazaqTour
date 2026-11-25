package defpackage;

import android.os.ParcelFileDescriptor;
import com.google.android.gms.ads.internal.util.zzba;
import com.google.android.gms.ads.internal.util.zzbb;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hd50 extends em40 {
    public final /* synthetic */ jd50 b;

    public hd50(jd50 jd50Var) {
        this.b = jd50Var;
    }

    @Override // defpackage.fm40
    public final void A2(zzbb zzbbVar) {
        sp40 sp40Var = this.b.b;
        zzbbVar.getClass();
        sp40Var.b(new zzba(zzbbVar.b, zzbbVar.c));
    }

    @Override // defpackage.fm40
    public final void B1(ParcelFileDescriptor parcelFileDescriptor, zzbud zzbudVar) {
        this.b.b.a(new qd50(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor), zzbudVar));
    }

    @Override // defpackage.fm40
    public final void V2(ParcelFileDescriptor parcelFileDescriptor) {
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor);
        jd50 jd50Var = this.b;
        jd50Var.b.a(new qd50(autoCloseInputStream, jd50Var.f));
    }
}
