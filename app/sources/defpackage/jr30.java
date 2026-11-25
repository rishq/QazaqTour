package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jr30 extends fl40 {
    public final AdOverlayInfoParcel c;
    public final Activity d;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;

    public jr30(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        this.c = adOverlayInfoParcel;
        this.d = activity;
    }

    @Override // defpackage.gl40
    public final void B() {
        y070 y070Var = this.c.d;
        if (y070Var != null) {
            y070Var.C2();
        }
        if (this.d.isFinishing()) {
            b4();
        }
    }

    @Override // defpackage.gl40
    public final void C() {
        if (this.d.isFinishing()) {
            b4();
        }
    }

    @Override // defpackage.gl40
    public final void L() {
        if (this.e) {
            this.d.finish();
            return;
        }
        this.e = true;
        y070 y070Var = this.c.d;
        if (y070Var != null) {
            y070Var.U2();
        }
    }

    @Override // defpackage.gl40
    public final boolean T1() {
        return false;
    }

    @Override // defpackage.gl40
    public final void X() {
        y070 y070Var = this.c.d;
        if (y070Var != null) {
            y070Var.g0();
        }
    }

    public final synchronized void b4() {
        try {
            if (this.f) {
                return;
            }
            y070 y070Var = this.c.d;
            if (y070Var != null) {
                y070Var.E1(4);
            }
            this.f = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.gl40
    public final void e0() {
        if (this.d.isFinishing()) {
            b4();
        }
    }

    @Override // defpackage.gl40
    public final void j3(Bundle bundle) {
        bundle.putBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", this.e);
    }

    @Override // defpackage.gl40
    public final void u1(Bundle bundle) {
        y070 y070Var;
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.A8)).booleanValue();
        Activity activity = this.d;
        if (zBooleanValue && !this.g) {
            activity.requestWindowFeature(1);
        }
        boolean z = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.c;
        if (adOverlayInfoParcel == null) {
            activity.finish();
            return;
        }
        if (z) {
            activity.finish();
            return;
        }
        if (bundle == null) {
            pq30 pq30Var = adOverlayInfoParcel.c;
            if (pq30Var != null) {
                pq30Var.f0();
            }
            o450 o450Var = adOverlayInfoParcel.v;
            if (o450Var != null) {
                o450Var.p0();
            }
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (y070Var = adOverlayInfoParcel.d) != null) {
                y070Var.i1();
            }
        }
        igu iguVar = g470.A.a;
        zzc zzcVar = adOverlayInfoParcel.b;
        if (igu.o(this.d, zzcVar, adOverlayInfoParcel.j, zzcVar.j, null, "")) {
            return;
        }
        activity.finish();
    }

    @Override // defpackage.gl40
    public final void x() {
        this.g = true;
    }

    @Override // defpackage.gl40
    public final void P2() {
    }

    @Override // defpackage.gl40
    public final void Q() {
    }

    @Override // defpackage.gl40
    public final void e() {
    }

    @Override // defpackage.gl40
    public final void R0(h7g h7gVar) {
    }

    @Override // defpackage.gl40
    public final void J2(int i, int i2, Intent intent) {
    }

    @Override // defpackage.gl40
    public final void f1(int i, String[] strArr, int[] iArr) {
    }
}
