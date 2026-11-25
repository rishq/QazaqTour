package defpackage;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzbud;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bm40 extends wm30 implements cm40 {
    @Override // defpackage.cm40
    public final void e1(zzbud zzbudVar, fm40 fm40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzbudVar);
        m540.e(parcelL0, fm40Var);
        E1(6, parcelL0);
    }

    @Override // defpackage.cm40
    public final void i3(zzbud zzbudVar, fm40 fm40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzbudVar);
        m540.e(parcelL0, fm40Var);
        E1(4, parcelL0);
    }

    @Override // defpackage.cm40
    public final void t2(String str, fm40 fm40Var) {
        Parcel parcelL0 = l0();
        parcelL0.writeString(str);
        m540.e(parcelL0, fm40Var);
        E1(7, parcelL0);
    }

    @Override // defpackage.cm40
    public final void v3(zzbud zzbudVar, fm40 fm40Var) {
        Parcel parcelL0 = l0();
        m540.c(parcelL0, zzbudVar);
        m540.e(parcelL0, fm40Var);
        E1(5, parcelL0);
    }
}
