package com.alltrails.alltrails.ui.parks;

import android.os.Bundle;
import android.view.LayoutInflater;
import com.alltrails.alltrails.R;
import defpackage.aqu;
import defpackage.d1o;
import defpackage.da2;
import defpackage.dol;
import defpackage.dy9;
import defpackage.ehb;
import defpackage.gh5;
import defpackage.har;
import defpackage.k7p;
import defpackage.myh;
import defpackage.osy;
import defpackage.phm;
import defpackage.psy;
import defpackage.qyn;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.w5l;
import defpackage.wvh;
import defpackage.x8p;
import defpackage.xyb;
import defpackage.y5h;
import defpackage.z13;
import defpackage.z68;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ParkDetailsActivity extends z13 implements psy {
    public static final /* synthetic */ int A = 0;
    public aqu q;
    public da2 r;
    public har s;
    public wvh t;
    public dol u;
    public phm v;
    public xyb x;
    public k7p y;
    public final v2y w = myh.b(new y5h((Object) this, (Object) this, (byte) 19));
    public final v2y z = myh.b(new qyn(this, 6));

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
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = k7p.u;
        k7p k7pVar = (k7p) z68.c(layoutInflater, R.layout.park_details_activity, null, false);
        k7pVar.getClass();
        this.y = k7pVar;
        setContentView(k7pVar.d);
        k7p k7pVar2 = this.y;
        if (k7pVar2 == null) {
            Intrinsics.l("parkDetailsActivityViewBinding");
            throw null;
        }
        k7pVar2.s.setContent(new gh5(true, 1221784243, new w5l(this, (byte) 22)));
        uq50.O(new d1o(((x8p) this.w.getValue()).d.e, this, (byte) 9), vbh.B(getLifecycle()));
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
