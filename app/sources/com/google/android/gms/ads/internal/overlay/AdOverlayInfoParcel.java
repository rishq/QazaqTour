package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.c550;
import defpackage.cg50;
import defpackage.d150;
import defpackage.f070;
import defpackage.fc50;
import defpackage.g470;
import defpackage.gt40;
import defpackage.ht40;
import defpackage.jq6;
import defpackage.k530;
import defpackage.ngn;
import defpackage.o450;
import defpackage.pq30;
import defpackage.pt40;
import defpackage.qa40;
import defpackage.qb40;
import defpackage.qp40;
import defpackage.qx60;
import defpackage.vk40;
import defpackage.vr30;
import defpackage.xa40;
import defpackage.xe40;
import defpackage.y070;
import defpackage.ye40;
import defpackage.yy60;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    public final zzc b;
    public final pq30 c;
    public final y070 d;
    public final gt40 e;
    public final ye40 f;
    public final String g;
    public final boolean h;
    public final String i;
    public final vr30 j;
    public final int k;
    public final int l;
    public final String m;
    public final VersionInfoParcel n;
    public final String o;
    public final zzl p;
    public final xe40 q;
    public final String r;
    public final String s;
    public final String t;
    public final d150 u;
    public final o450 v;
    public final vk40 w;
    public final boolean x;
    public final long y;
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new qx60();
    public static final AtomicLong z = new AtomicLong(0);
    public static final ConcurrentHashMap A = new ConcurrentHashMap();

    public AdOverlayInfoParcel(zzc zzcVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z2, String str2, IBinder iBinder5, int i, int i2, String str3, VersionInfoParcel versionInfoParcel, String str4, zzl zzlVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z3, long j) {
        this.b = zzcVar;
        this.g = str;
        this.h = z2;
        this.i = str2;
        this.k = i;
        this.l = i2;
        this.m = str3;
        this.n = versionInfoParcel;
        this.o = str4;
        this.p = zzlVar;
        this.r = str5;
        this.s = str6;
        this.t = str7;
        this.x = z3;
        this.y = j;
        if (!((Boolean) qb40.d.c.a(xa40.xc)).booleanValue()) {
            this.c = (pq30) ngn.E3(ngn.n3(iBinder));
            this.d = (y070) ngn.E3(ngn.n3(iBinder2));
            this.e = (gt40) ngn.E3(ngn.n3(iBinder3));
            this.q = (xe40) ngn.E3(ngn.n3(iBinder6));
            this.f = (ye40) ngn.E3(ngn.n3(iBinder4));
            this.j = (vr30) ngn.E3(ngn.n3(iBinder5));
            this.u = (d150) ngn.E3(ngn.n3(iBinder7));
            this.v = (o450) ngn.E3(ngn.n3(iBinder8));
            this.w = (vk40) ngn.E3(ngn.n3(iBinder9));
            return;
        }
        yy60 yy60Var = (yy60) A.remove(Long.valueOf(j));
        if (yy60Var == null) {
            k530.j("AdOverlayObjects is null");
            throw null;
        }
        this.c = yy60Var.a;
        this.d = yy60Var.b;
        this.e = yy60Var.c;
        this.q = yy60Var.d;
        this.f = yy60Var.e;
        this.u = yy60Var.g;
        this.v = yy60Var.h;
        this.w = yy60Var.i;
        this.j = yy60Var.f;
        yy60Var.j.cancel(false);
    }

    public static AdOverlayInfoParcel Z(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e) {
            if (!((Boolean) qb40.d.c.a(xa40.xc)).booleanValue()) {
                return null;
            }
            g470.A.g.h("AdOverlayInfoParcel.getFromIntent", e);
            return null;
        }
    }

    public static final ngn e0(Object obj) {
        if (((Boolean) qb40.d.c.a(xa40.xc)).booleanValue()) {
            return null;
        }
        return new ngn(obj);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.x0(parcel, 2, this.b, i);
        jq6.v0(parcel, 3, e0(this.c));
        jq6.v0(parcel, 4, e0(this.d));
        jq6.v0(parcel, 5, e0(this.e));
        jq6.v0(parcel, 6, e0(this.f));
        jq6.y0(parcel, 7, this.g);
        jq6.D0(parcel, 8, 4);
        parcel.writeInt(this.h ? 1 : 0);
        jq6.y0(parcel, 9, this.i);
        jq6.v0(parcel, 10, e0(this.j));
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(this.k);
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(this.l);
        jq6.y0(parcel, 13, this.m);
        jq6.x0(parcel, 14, this.n, i);
        jq6.y0(parcel, 16, this.o);
        jq6.x0(parcel, 17, this.p, i);
        jq6.v0(parcel, 18, e0(this.q));
        jq6.y0(parcel, 19, this.r);
        jq6.y0(parcel, 24, this.s);
        jq6.y0(parcel, 25, this.t);
        jq6.v0(parcel, 26, e0(this.u));
        jq6.v0(parcel, 27, e0(this.v));
        jq6.v0(parcel, 28, e0(this.w));
        jq6.D0(parcel, 29, 4);
        parcel.writeInt(this.x ? 1 : 0);
        jq6.D0(parcel, 30, 8);
        long j = this.y;
        parcel.writeLong(j);
        jq6.F0(iE0, parcel);
        qa40 qa40Var = xa40.xc;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            A.put(Long.valueOf(j), new yy60(this.c, this.d, this.e, this.q, this.f, this.j, this.u, this.v, this.w, qp40.d.schedule(new f070(j), ((Integer) qb40Var.c.a(xa40.zc)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(zzc zzcVar, pq30 pq30Var, y070 y070Var, vr30 vr30Var, VersionInfoParcel versionInfoParcel, pt40 pt40Var, o450 o450Var, String str) {
        this.b = zzcVar;
        this.c = pq30Var;
        this.d = y070Var;
        this.e = pt40Var;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = vr30Var;
        this.k = -1;
        this.l = 4;
        this.m = null;
        this.n = versionInfoParcel;
        this.o = null;
        this.p = null;
        this.r = str;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = o450Var;
        this.w = null;
        this.x = false;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(pq30 pq30Var, ht40 ht40Var, xe40 xe40Var, ye40 ye40Var, vr30 vr30Var, pt40 pt40Var, boolean z2, int i, String str, VersionInfoParcel versionInfoParcel, o450 o450Var, cg50 cg50Var, boolean z3) {
        this.b = null;
        this.c = pq30Var;
        this.d = ht40Var;
        this.e = pt40Var;
        this.q = xe40Var;
        this.f = ye40Var;
        this.g = null;
        this.h = z2;
        this.i = null;
        this.j = vr30Var;
        this.k = i;
        this.l = 3;
        this.m = str;
        this.n = versionInfoParcel;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = o450Var;
        this.w = cg50Var;
        this.x = z3;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(pq30 pq30Var, ht40 ht40Var, xe40 xe40Var, ye40 ye40Var, vr30 vr30Var, pt40 pt40Var, boolean z2, int i, String str, String str2, VersionInfoParcel versionInfoParcel, o450 o450Var, cg50 cg50Var) {
        this.b = null;
        this.c = pq30Var;
        this.d = ht40Var;
        this.e = pt40Var;
        this.q = xe40Var;
        this.f = ye40Var;
        this.g = str2;
        this.h = z2;
        this.i = str;
        this.j = vr30Var;
        this.k = i;
        this.l = 3;
        this.m = null;
        this.n = versionInfoParcel;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = o450Var;
        this.w = cg50Var;
        this.x = false;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(pq30 pq30Var, y070 y070Var, vr30 vr30Var, pt40 pt40Var, boolean z2, int i, VersionInfoParcel versionInfoParcel, o450 o450Var, cg50 cg50Var) {
        this.b = null;
        this.c = pq30Var;
        this.d = y070Var;
        this.e = pt40Var;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = z2;
        this.i = null;
        this.j = vr30Var;
        this.k = i;
        this.l = 2;
        this.m = null;
        this.n = versionInfoParcel;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = o450Var;
        this.w = cg50Var;
        this.x = false;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(pt40 pt40Var, VersionInfoParcel versionInfoParcel, String str, String str2, vk40 vk40Var) {
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = pt40Var;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = null;
        this.k = 14;
        this.l = 5;
        this.m = null;
        this.n = versionInfoParcel;
        this.o = null;
        this.p = null;
        this.r = str;
        this.s = str2;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = vk40Var;
        this.x = false;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(c550 c550Var, gt40 gt40Var, int i, VersionInfoParcel versionInfoParcel, String str, zzl zzlVar, String str2, String str3, String str4, d150 d150Var, cg50 cg50Var, String str5) {
        this.b = null;
        this.c = null;
        this.d = c550Var;
        this.e = gt40Var;
        this.q = null;
        this.f = null;
        this.h = false;
        if (((Boolean) qb40.d.c.a(xa40.K0)).booleanValue()) {
            this.g = null;
            this.i = null;
        } else {
            this.g = str2;
            this.i = str3;
        }
        this.j = null;
        this.k = i;
        this.l = 1;
        this.m = null;
        this.n = versionInfoParcel;
        this.o = str;
        this.p = zzlVar;
        this.r = str5;
        this.s = null;
        this.t = str4;
        this.u = d150Var;
        this.v = null;
        this.w = cg50Var;
        this.x = false;
        this.y = z.getAndIncrement();
    }

    public AdOverlayInfoParcel(fc50 fc50Var, gt40 gt40Var, VersionInfoParcel versionInfoParcel) {
        this.d = fc50Var;
        this.e = gt40Var;
        this.k = 1;
        this.n = versionInfoParcel;
        this.b = null;
        this.c = null;
        this.q = null;
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = null;
        this.j = null;
        this.l = 1;
        this.m = null;
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = false;
        this.y = z.getAndIncrement();
    }
}
