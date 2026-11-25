package com.qazaqtour.qazaqtour.ui.observations;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.y;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import defpackage.da2;
import defpackage.dol;
import defpackage.dy9;
import defpackage.el20;
import defpackage.emn;
import defpackage.f2i;
import defpackage.fhf;
import defpackage.g7;
import defpackage.gh5;
import defpackage.gvn;
import defpackage.har;
import defpackage.htn;
import defpackage.hvn;
import defpackage.ivn;
import defpackage.jrn;
import defpackage.kvn;
import defpackage.lvn;
import defpackage.mg5;
import defpackage.myh;
import defpackage.q06;
import defpackage.q2j;
import defpackage.tos;
import defpackage.uos;
import defpackage.ut3;
import defpackage.wj;
import defpackage.wpn;
import defpackage.wvh;
import defpackage.x4h;
import defpackage.xvh;
import defpackage.xwn;
import defpackage.yj;
import defpackage.z13;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ObservationsActivity extends z13 {
    public static final /* synthetic */ int F = 0;
    public final g7 A;
    public final g7 B;
    public final yj C;
    public dol D;
    public Uri E;
    public el20 q;
    public da2 r;
    public har s;
    public final q06 t;
    public wvh u;
    public final xvh v;
    public wvh w;
    public final g7 x;
    public final yj y;
    public final g7 z;

    public ObservationsActivity() {
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        this.t = new q06(this, supportFragmentManager);
        byte b = 0;
        this.v = myh.a(f2i.NONE, new gvn(this, b));
        byte b2 = 2;
        gvn gvnVar = new gvn(this, b2);
        uos uosVar = tos.a;
        byte b3 = 3;
        this.x = new g7(uosVar.b(emn.class), new lvn(this, b2), gvnVar, new lvn(this, b3));
        byte b4 = 1;
        this.y = q2j.T(this, new hvn(this, b4));
        gvn gvnVar2 = new gvn(this, b3);
        byte b5 = 4;
        byte b6 = 5;
        this.z = new g7(uosVar.b(htn.class), new lvn(this, b5), gvnVar2, new lvn(this, b6));
        byte b7 = 7;
        this.A = new g7(uosVar.b(wpn.class), new lvn(this, (byte) 6), new gvn(this, b5), new lvn(this, b7));
        this.B = new g7(uosVar.b(jrn.class), new lvn(this, b), new gvn(this, b6), new lvn(this, b4));
        this.C = registerForActivityResult(new wj(b7), new kvn(this, b));
    }

    public final void H(Uri uri) {
        dol dolVar = this.D;
        if (dolVar == null) {
            this.E = uri;
            return;
        }
        dolVar.b.y(new xwn((Long) null, ResultEntryPoint.Upload, (String) null, false, uri.toString(), 12), x4h.C);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        mg5.a(this, new gh5(true, 934960264, new ivn(this, (byte) 0)));
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        wvh wvhVar = this.w;
        if (wvhVar != null) {
            ((fhf) wvhVar.get()).b(i, strArr, iArr);
        } else {
            Intrinsics.l("handleAccessMediaLocationPermissionsUseCase");
            throw null;
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
