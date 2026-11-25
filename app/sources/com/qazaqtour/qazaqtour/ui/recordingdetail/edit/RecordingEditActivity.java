package com.qazaqtour.qazaqtour.ui.recordingdetail.edit;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.b7s;
import defpackage.cn1;
import defpackage.dy9;
import defpackage.ehn;
import defpackage.ehs;
import defpackage.el20;
import defpackage.f9s;
import defpackage.g7;
import defpackage.g9s;
import defpackage.jfs;
import defpackage.kfs;
import defpackage.lfs;
import defpackage.ln1;
import defpackage.mcs;
import defpackage.mgs;
import defpackage.myh;
import defpackage.pyx;
import defpackage.r2j;
import defpackage.rr4;
import defpackage.sfk;
import defpackage.szi;
import defpackage.szr;
import defpackage.t8k;
import defpackage.tcs;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vnh;
import defpackage.x93;
import defpackage.z13;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class RecordingEditActivity extends z13 {
    public static final /* synthetic */ int A = 0;
    public sfk q;
    public el20 r;
    public t8k s;
    public ehs t;
    public pyx u;
    public final v2y v = myh.b(new kfs(this, 2));
    public final x93 w = new x93();
    public final x93 x = x93.J(Boolean.TRUE);
    public final x93 y = x93.J(Boolean.FALSE);
    public final g7 z = new g7(tos.a.b(mgs.class), new lfs(this, 0), new kfs(this, 3), new lfs(this, 1));

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        byte b = 3;
        dy9.b(this, null, 3);
        byte b2 = 2;
        szr.f(getOnBackPressedDispatcher(), this, new jfs(this, b2), 2);
        setContentView(R.layout.activity_generic_container);
        View viewFindViewById = findViewById(R.id.toolbar);
        viewFindViewById.getClass();
        this.f = (Toolbar) viewFindViewById;
        B(getString(R.string.activity_edit_toolbar_text));
        x93 x93Var = this.x;
        x93Var.getClass();
        ut3.l0(ln1.D0(x93Var.w(tvu.a).s(new g9s(new jfs(this, 0 == true ? 1 : 0), (byte) 7), Integer.MAX_VALUE).w(tvu.e), "RecordingEditActivity", null, null, new jfs(this, (byte) 4), 6), this);
        v2y v2yVar = this.v;
        if (((tcs) v2yVar.getValue()) instanceof mcs) {
            tcs tcsVar = (tcs) v2yVar.getValue();
            mcs mcsVar = tcsVar instanceof mcs ? (mcs) tcsVar : null;
            long jA = mcsVar != null ? mcsVar.a() : 0L;
            sfk sfkVar = this.q;
            if (sfkVar == null) {
                Intrinsics.l("mapWorker");
                throw null;
            }
            ehn ehnVarR = ln1.R(sfkVar.c0(jA));
            vnh vnhVar = new vnh(new b7s(new jfs(this, (byte) 5), b2), new b7s(new f9s(jA, b), b), cn1.e);
            ehnVarR.b(vnhVar);
            ut3.l0(vnhVar, this);
            mgs mgsVar = (mgs) this.z.getValue();
            tcs tcsVar2 = (tcs) v2yVar.getValue();
            mcs mcsVar2 = tcsVar2 instanceof mcs ? (mcs) tcsVar2 : null;
            mgsVar.B6(jA, null, mcsVar2 != null ? mcsVar2.b() : false);
        } else {
            tcs tcsVar3 = (tcs) v2yVar.getValue();
            sfk sfkVar2 = this.q;
            if (sfkVar2 == null) {
                Intrinsics.l("mapWorker");
                throw null;
            }
            ut3.l0(ln1.D0(ln1.R(szi.F(tcsVar3, sfkVar2)), "RecordingEditActivity", null, null, new jfs(this, (byte) 6), 6), this);
        }
        if (getSupportFragmentManager().F("RecordingEditFragment") == null) {
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.n(R.id.full_screen_layout, r2j.M(), "RecordingEditFragment");
            aVarD.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        getOnBackPressedDispatcher().c();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
