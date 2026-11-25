package com.qazaqtour.qazaqtour.ui.trail.reviews;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.al5;
import defpackage.dy9;
import defpackage.njt;
import defpackage.nz9;
import defpackage.pjt;
import defpackage.s9j;
import defpackage.wfz;
import defpackage.x9j;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class TrailAddReviewActivity extends z13 implements nz9 {
    public static final /* synthetic */ int r = 0;
    public final al5 q = new al5();

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container);
        View viewFindViewById = findViewById(R.id.toolbar);
        viewFindViewById.getClass();
        this.f = (Toolbar) viewFindViewById;
        B(getString(R.string.review));
        Intent intent = getIntent();
        intent.getClass();
        wfz wfzVarZ = s9j.z(intent);
        long jC = wfzVarZ.c();
        long jD = wfzVarZ.d();
        long jA = wfzVarZ.a();
        njt njtVar = pjt.Companion;
        String strName = wfzVarZ.b().name();
        njtVar.getClass();
        TrailAddReviewFragment trailAddReviewFragmentX = x9j.X(jC, jD, jA, njt.a(strName));
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.n(R.id.full_screen_layout, trailAddReviewFragmentX, "TrailAddReviewFragment");
        aVar.h(true, true);
    }

    @Override // defpackage.z13, defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        this.q.d();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332 || isFinishing() || getSupportFragmentManager().Z(-1, 0)) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
