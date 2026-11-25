package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.b070;
import defpackage.d370;
import defpackage.i670;
import defpackage.jq6;
import defpackage.kx60;
import defpackage.lj50;
import defpackage.m570;
import defpackage.u470;
import defpackage.w170;
import defpackage.w370;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class zzeh extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzeh> CREATOR = new lj50();
    public final int b;
    public final zzef c;
    public final i670 d;
    public final w370 e;
    public final PendingIntent f;
    public final b070 g;
    public final String h;

    public zzeh(int i, zzef zzefVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        i670 u470Var;
        w370 w170Var;
        this.b = i;
        this.c = zzefVar;
        b070 kx60Var = null;
        if (iBinder != null) {
            int i2 = m570.c;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
            u470Var = iInterfaceQueryLocalInterface instanceof i670 ? (i670) iInterfaceQueryLocalInterface : new u470(iBinder, "com.google.android.gms.location.ILocationListener", (byte) 1);
        } else {
            u470Var = null;
        }
        this.d = u470Var;
        this.f = pendingIntent;
        if (iBinder2 != null) {
            int i3 = d370.c;
            IInterface iInterfaceQueryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
            w170Var = iInterfaceQueryLocalInterface2 instanceof w370 ? (w370) iInterfaceQueryLocalInterface2 : new w170(iBinder2, "com.google.android.gms.location.ILocationCallback", (byte) 1);
        } else {
            w170Var = null;
        }
        this.e = w170Var;
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface3 = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            kx60Var = iInterfaceQueryLocalInterface3 instanceof b070 ? (b070) iInterfaceQueryLocalInterface3 : new kx60(iBinder3, "com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 1);
        }
        this.g = kx60Var;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.D0(parcel, 1, 4);
        parcel.writeInt(this.b);
        jq6.x0(parcel, 2, this.c, i);
        i670 i670Var = this.d;
        jq6.v0(parcel, 3, i670Var == null ? null : i670Var.asBinder());
        jq6.x0(parcel, 4, this.f, i);
        w370 w370Var = this.e;
        jq6.v0(parcel, 5, w370Var == null ? null : w370Var.asBinder());
        b070 b070Var = this.g;
        jq6.v0(parcel, 6, b070Var != null ? b070Var.asBinder() : null);
        jq6.y0(parcel, 8, this.h);
        jq6.F0(iE0, parcel);
    }
}
