package com.qazaqtour.qazaqtour.util.debugdrawer;

import android.os.Bundle;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.l;
import defpackage.baw;
import defpackage.cgg;
import defpackage.clm;
import defpackage.dy9;
import defpackage.el20;
import defpackage.g0k;
import defpackage.g1z;
import defpackage.g3z;
import defpackage.g7;
import defpackage.gh5;
import defpackage.h1z;
import defpackage.ix7;
import defpackage.j1z;
import defpackage.jx7;
import defpackage.k1z;
import defpackage.k98;
import defpackage.kt00;
import defpackage.ln1;
import defpackage.m4k;
import defpackage.mg5;
import defpackage.muf;
import defpackage.muv;
import defpackage.myh;
import defpackage.nie;
import defpackage.ozq;
import defpackage.p9b;
import defpackage.plm;
import defpackage.q2z;
import defpackage.q810;
import defpackage.qpy;
import defpackage.rud;
import defpackage.s4c;
import defpackage.tos;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ToolboxActivity extends muf implements m4k {
    public static final /* synthetic */ int t = 0;
    public baw f;
    public el20 g;
    public ix7 h;
    public jx7 i;
    public ozq j;
    public cgg k;
    public q810 l;
    public p9b m;
    public kt00 n;
    public k98 o;
    public l p;
    public final g7 q;
    public final g7 r;
    public final v2y s;

    public ToolboxActivity() {
        h1z h1zVar = new h1z(this, (byte) 0);
        uos uosVar = tos.a;
        this.q = new g7(uosVar.b(plm.class), new k1z(this, (byte) 0), h1zVar, new k1z(this, (byte) 1));
        this.r = new g7(uosVar.b(g0k.class), new k1z(this, (byte) 2), new h1z(this, (byte) 3), new k1z(this, (byte) 3));
        this.s = myh.b(new h1z(this, (byte) 4));
    }

    @Override // defpackage.m4k
    public final void l(String str) {
        str.getClass();
        ((plm) this.q.getValue()).C6(new clm(str));
    }

    @Override // defpackage.muf, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ut3.w0(this);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        getWindow().addFlags(512);
        q810 q810Var = this.l;
        if (q810Var == null) {
            Intrinsics.l("uiAlertEventService");
            throw null;
        }
        byte b = 1;
        byte b2 = 0;
        qpy.a(this, q810Var, muv.c(s4c.b), new rud(1, this, nie.class, "consumeUiAlert", "consumeUiAlert(Landroidx/appcompat/app/AppCompatActivity;Lcom/qazaqtour/ui/alerts/domain/TriggeredUiAlert;)V", 1, HttpConstants.CR));
        if (Intrinsics.f((g3z) this.s.getValue(), q2z.INSTANCE)) {
            ln1.f0(vbh.B(getLifecycle()), null, null, new j1z(this, continuation, b), 3);
        }
        mg5.a(this, new gh5(true, 1952768103, new g1z(this, b2)));
    }

    public final el20 t() {
        el20 el20Var = this.g;
        if (el20Var != null) {
            return el20Var;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }
}
