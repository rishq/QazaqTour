package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.measurement.internal.zzae;
import com.google.android.gms.measurement.internal.zzaj;
import com.google.android.gms.measurement.internal.zzbf;
import com.google.android.gms.measurement.internal.zzno;
import com.google.android.gms.measurement.internal.zzo;
import com.google.android.gms.measurement.internal.zzon;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o760 extends gq30 implements j660 {
    public o760(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", (byte) 3);
    }

    @Override // defpackage.j660
    public final List D0(String str, String str2, String str3, boolean z) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(null);
        parcelG0.writeString(str2);
        parcelG0.writeString(str3);
        ClassLoader classLoader = yn40.a;
        parcelG0.writeInt(z ? 1 : 0);
        Parcel parcelD2 = d2(15, parcelG0);
        ArrayList arrayListCreateTypedArrayList = parcelD2.createTypedArrayList(zzon.CREATOR);
        parcelD2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.j660
    public final void D3(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(26, parcelG0);
    }

    @Override // defpackage.j660
    public final zzaj F1(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        Parcel parcelD2 = d2(21, parcelG0);
        zzaj zzajVar = (zzaj) yn40.a(parcelD2, zzaj.CREATOR);
        parcelD2.recycle();
        return zzajVar;
    }

    @Override // defpackage.j660
    public final byte[] H3(zzbf zzbfVar, String str) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzbfVar);
        parcelG0.writeString(str);
        Parcel parcelD2 = d2(9, parcelG0);
        byte[] bArrCreateByteArray = parcelD2.createByteArray();
        parcelD2.recycle();
        return bArrCreateByteArray;
    }

    @Override // defpackage.j660
    public final void I0(zzon zzonVar, zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzonVar);
        yn40.c(parcelG0, zzoVar);
        U2(2, parcelG0);
    }

    @Override // defpackage.j660
    public final String K2(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        Parcel parcelD2 = d2(11, parcelG0);
        String string = parcelD2.readString();
        parcelD2.recycle();
        return string;
    }

    @Override // defpackage.j660
    public final void O2(zzae zzaeVar, zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzaeVar);
        yn40.c(parcelG0, zzoVar);
        U2(12, parcelG0);
    }

    @Override // defpackage.j660
    public final void Q3(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(6, parcelG0);
    }

    @Override // defpackage.j660
    public final void T2(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(27, parcelG0);
    }

    @Override // defpackage.j660
    public final void U3(zzbf zzbfVar, zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzbfVar);
        yn40.c(parcelG0, zzoVar);
        U2(1, parcelG0);
    }

    @Override // defpackage.j660
    public final List Z(Bundle bundle, zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        yn40.c(parcelG0, bundle);
        Parcel parcelD2 = d2(24, parcelG0);
        ArrayList arrayListCreateTypedArrayList = parcelD2.createTypedArrayList(zzno.CREATOR);
        parcelD2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.j660
    public final void d3(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(25, parcelG0);
    }

    @Override // defpackage.j660
    public final void k2(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(4, parcelG0);
    }

    @Override // defpackage.j660
    public final void l1(long j, String str, String str2, String str3) {
        Parcel parcelG0 = g0();
        parcelG0.writeLong(j);
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        parcelG0.writeString(str3);
        U2(10, parcelG0);
    }

    @Override // defpackage.j660
    public final List n1(String str, String str2, String str3) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(null);
        parcelG0.writeString(str2);
        parcelG0.writeString(str3);
        Parcel parcelD2 = d2(17, parcelG0);
        ArrayList arrayListCreateTypedArrayList = parcelD2.createTypedArrayList(zzae.CREATOR);
        parcelD2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.j660
    public final List r0(String str, String str2, zzo zzoVar) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        yn40.c(parcelG0, zzoVar);
        Parcel parcelD2 = d2(16, parcelG0);
        ArrayList arrayListCreateTypedArrayList = parcelD2.createTypedArrayList(zzae.CREATOR);
        parcelD2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.j660
    public final List u3(String str, String str2, boolean z, zzo zzoVar) {
        Parcel parcelG0 = g0();
        parcelG0.writeString(str);
        parcelG0.writeString(str2);
        ClassLoader classLoader = yn40.a;
        parcelG0.writeInt(z ? 1 : 0);
        yn40.c(parcelG0, zzoVar);
        Parcel parcelD2 = d2(14, parcelG0);
        ArrayList arrayListCreateTypedArrayList = parcelD2.createTypedArrayList(zzon.CREATOR);
        parcelD2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.j660
    public final void x2(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(18, parcelG0);
    }

    @Override // defpackage.j660
    public final void y2(zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, zzoVar);
        U2(20, parcelG0);
    }

    @Override // defpackage.j660
    /* JADX INFO: renamed from: Z */
    public final void mo549Z(Bundle bundle, zzo zzoVar) {
        Parcel parcelG0 = g0();
        yn40.c(parcelG0, bundle);
        yn40.c(parcelG0, zzoVar);
        U2(19, parcelG0);
    }
}
