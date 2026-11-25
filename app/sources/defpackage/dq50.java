package defpackage;

import android.location.Location;
import android.os.Bundle;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.ads.internal.client.zzc;
import com.google.android.gms.ads.internal.client.zzfu;
import com.google.android.gms.ads.internal.client.zzfx;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.internal.ads.zzben;
import com.google.android.gms.internal.ads.zzbky;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dq50 {
    public final zzfx a;
    public final zzbky b;
    public final mj50 c;
    public final zzm d;
    public final zzr e;
    public final String f;
    public final ArrayList g;
    public final ArrayList h;
    public final zzben i;
    public final zzx j;
    public final int k;
    public final AdManagerAdViewOptions l;
    public final PublisherAdViewOptions m;
    public final uw40 n;
    public final ee20 o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final Bundle s;
    public final vy40 t;

    public dq50(cq50 cq50Var) {
        this.e = cq50Var.b;
        this.f = cq50Var.c;
        this.t = cq50Var.u;
        zzm zzmVar = cq50Var.a;
        int i = zzmVar.b;
        long j = zzmVar.c;
        Bundle bundle = zzmVar.d;
        int i2 = zzmVar.e;
        List list = zzmVar.f;
        boolean z = zzmVar.g;
        int i3 = zzmVar.h;
        boolean z2 = true;
        if (!zzmVar.i && !cq50Var.e) {
            z2 = false;
        }
        boolean z3 = z2;
        String str = zzmVar.j;
        zzfu zzfuVar = zzmVar.k;
        Location location = zzmVar.l;
        String str2 = zzmVar.m;
        Bundle bundle2 = zzmVar.n;
        Bundle bundle3 = zzmVar.o;
        List list2 = zzmVar.p;
        String str3 = zzmVar.q;
        String str4 = zzmVar.r;
        boolean z4 = zzmVar.s;
        zzc zzcVar = zzmVar.t;
        int i4 = zzmVar.u;
        String str5 = zzmVar.v;
        List list3 = zzmVar.w;
        int iT = m170.t(zzmVar.x);
        zzm zzmVar2 = cq50Var.a;
        this.d = new zzm(i, j, bundle, i2, list, z, i3, z3, str, zzfuVar, location, str2, bundle2, bundle3, list2, str3, str4, z4, zzcVar, i4, str5, list3, iT, zzmVar2.y, zzmVar2.z, zzmVar2.A);
        zzfx zzfxVar = cq50Var.d;
        zzben zzbenVar = null;
        if (zzfxVar == null) {
            zzben zzbenVar2 = cq50Var.h;
            zzfxVar = zzbenVar2 != null ? zzbenVar2.g : null;
        }
        this.a = zzfxVar;
        ArrayList arrayList = cq50Var.f;
        this.g = arrayList;
        this.h = cq50Var.g;
        if (arrayList != null && (zzbenVar = cq50Var.h) == null) {
            zzbenVar = new zzben(new kll(new kll()));
        }
        this.i = zzbenVar;
        this.j = cq50Var.i;
        this.k = cq50Var.m;
        this.l = cq50Var.j;
        this.m = cq50Var.k;
        this.n = cq50Var.l;
        this.b = cq50Var.n;
        ee20 ee20Var = cq50Var.o;
        ee20 ee20Var2 = new ee20();
        ee20Var2.b = ee20Var.b;
        this.o = ee20Var2;
        this.p = cq50Var.p;
        this.q = cq50Var.q;
        this.c = cq50Var.r;
        this.r = cq50Var.s;
        this.s = cq50Var.t;
    }

    public final boolean a() {
        return this.f.matches((String) qb40.d.c.a(xa40.f3));
    }
}
