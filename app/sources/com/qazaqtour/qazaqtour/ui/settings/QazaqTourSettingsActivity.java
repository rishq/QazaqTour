package com.qazaqtour.qazaqtour.ui.settings;

import android.content.Intent;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.qazaqtour.qazaqtour.R;
import defpackage.dy9;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.jq6;
import defpackage.ltl;
import defpackage.mvv;
import defpackage.oul;
import defpackage.tos;
import defpackage.u8h;
import defpackage.z13;
import defpackage.zup;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class QazaqTourSettingsActivity extends z13 {
    public static final /* synthetic */ int t = 0;
    public mvv q;
    public zup r;
    public u8h s;

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        return getApplicationInfo().packageName;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object fctVar;
        oul oulVar;
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container);
        View viewFindViewById = findViewById(R.id.toolbar);
        viewFindViewById.getClass();
        this.f = (Toolbar) viewFindViewById;
        B("");
        PreferenceManager.setDefaultValues(this, R.xml.preferences, false);
        Intent intent = getIntent();
        intent.getClass();
        u8h u8hVar = this.s;
        if (u8hVar == null) {
            Intrinsics.l("json");
            throw null;
        }
        String stringExtra = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        if (stringExtra != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVar.b(jq6.i0(u8hVar.b, tos.b(oul.class)), stringExtra);
                if (!(objB instanceof ltl)) {
                    objB = null;
                }
                fctVar = (ltl) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            oulVar = (oul) fctVar;
        } else {
            oulVar = null;
        }
        ltl ltlVar = (ltl) oulVar;
        mvv mvvVar = this.q;
        if (ltlVar != null) {
            if (mvvVar != null) {
                mvvVar.b(ltlVar);
                return;
            } else {
                Intrinsics.l("settingsNavigator");
                throw null;
            }
        }
        if (mvvVar != null) {
            mvvVar.c();
        } else {
            Intrinsics.l("settingsNavigator");
            throw null;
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

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        zup zupVar = this.r;
        if (zupVar != null) {
            zupVar.a(this);
        } else {
            Intrinsics.l("performAuthenticationCheck");
            throw null;
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
