package com.qazaqtour.qazaqtour.ui.activityMap;

import android.os.Bundle;
import com.qazaqtour.model.MapIdentifier;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import defpackage.ahb;
import defpackage.c8d;
import defpackage.da2;
import defpackage.dy9;
import defpackage.e6x;
import defpackage.eli;
import defpackage.f3y;
import defpackage.ftu;
import defpackage.gh5;
import defpackage.i60;
import defpackage.kl0;
import defpackage.ln1;
import defpackage.m4k;
import defpackage.mg5;
import defpackage.myh;
import defpackage.s9;
import defpackage.si;
import defpackage.ti;
import defpackage.tki;
import defpackage.uad;
import defpackage.ui;
import defpackage.ut3;
import defpackage.v0k;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.w0k;
import defpackage.wvh;
import defpackage.x0k;
import defpackage.z13;
import defpackage.z7k;
import defpackage.zvz;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityMapActivity extends z13 implements m4k, ahb, v0k {
    public static final /* synthetic */ int w = 0;
    public i60 q;
    public wvh r;
    public da2 s;
    public s9 t;
    public final v2y u = myh.b(new ui(this, this, 0));
    public final v2y v = myh.b(new ui(this, this, 1));

    public final i60 H() {
        i60 i60Var = this.q;
        if (i60Var != null) {
            return i60Var;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    @Override // defpackage.v0k
    public final void X2(String str, String str2) {
        Object value;
        str.getClass();
        str2.getClass();
        tki tkiVar = (tki) this.v.getValue();
        tkiVar.getClass();
        e6x e6xVar = tkiVar.m;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, eli.a((eli) value, null, null, null, null, null, new w0k(str, str2, str2), ModuleDescriptor.MODULE_VERSION)));
    }

    @Override // defpackage.ahb
    public final void g(MapIdentifier mapIdentifier) {
        ln1.f0(vbh.B(getLifecycle()), null, null, new ti(this, mapIdentifier, null), 3);
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        ((uad) this.u.getValue()).J4(new c8d(str, kl0.UserLists));
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        dy9.b(this, new f3y(0, 0, 0, new ftu((byte) 21)), 1);
        ut3.w0(this);
        super.onCreate(bundle);
        mg5.a(this, new gh5(true, -239431154, new si(this, (byte) 0)));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }

    @Override // defpackage.v0k
    public final void w4(String str) {
        Object value;
        if (str != null) {
            tki tkiVar = (tki) this.v.getValue();
            x0k x0kVar = new x0k(str);
            tkiVar.getClass();
            e6x e6xVar = tkiVar.m;
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, eli.a((eli) value, null, null, null, null, null, x0kVar, ModuleDescriptor.MODULE_VERSION)));
        }
    }

    @Override // defpackage.m4k
    public final z7k x() {
        return zvz.H((uad) this.u.getValue());
    }
}
