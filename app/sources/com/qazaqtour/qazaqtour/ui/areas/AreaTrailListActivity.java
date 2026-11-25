package com.qazaqtour.qazaqtour.ui.areas;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.qazaqtour.qazaqtour.R;
import defpackage.a42;
import defpackage.a9;
import defpackage.aqu;
import defpackage.da2;
import defpackage.dol;
import defpackage.dy9;
import defpackage.ehb;
import defpackage.gh5;
import defpackage.har;
import defpackage.myh;
import defpackage.osy;
import defpackage.psy;
import defpackage.q22;
import defpackage.r0;
import defpackage.u8;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.wvh;
import defpackage.x5;
import defpackage.xyb;
import defpackage.z13;
import defpackage.z68;
import defpackage.zk60;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class AreaTrailListActivity extends z13 implements psy {
    public static final /* synthetic */ int A = 0;
    public aqu q;
    public da2 r;
    public har s;
    public wvh t;
    public dol u;
    public zk60 v;
    public xyb x;
    public q22 y;
    public final v2y w = myh.b(new x5(this, this, 3));
    public final v2y z = myh.b(new u8(this, 21));

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.x;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.x;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = q22.u;
        q22 q22Var = (q22) z68.c(layoutInflater, R.layout.area_trail_list_activity, null, false);
        q22Var.getClass();
        this.y = q22Var;
        setContentView(q22Var.d);
        q22 q22Var2 = this.y;
        if (q22Var2 == null) {
            Intrinsics.l("areaTrailListActivityBinding");
            throw null;
        }
        q22Var2.s.setContent(new gh5(true, -1199718990, new r0(this, (byte) 7)));
        uq50.O(new a9(((a42) this.w.getValue()).d.e, this, (byte) 11), vbh.B(getLifecycle()));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
