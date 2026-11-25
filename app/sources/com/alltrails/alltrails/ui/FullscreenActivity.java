package com.alltrails.alltrails.ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.trail.flyovers.ui.a;
import defpackage.dol;
import defpackage.dy9;
import defpackage.e3e;
import defpackage.ejf;
import defpackage.f3e;
import defpackage.g3e;
import defpackage.k530;
import defpackage.mk1;
import defpackage.myh;
import defpackage.p61;
import defpackage.phd;
import defpackage.qi9;
import defpackage.s7c;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.y;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class FullscreenActivity extends mk1 implements ejf {
    public static final /* synthetic */ int f = 0;
    public final v2y c = myh.b(new s7c(this, 12));
    public qi9 d;
    public boolean e;

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.d;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        setTheme(R.style.DenaliAllTrails);
        setContentView(R.layout.activity_fullscreen);
        boolean z = bundle != null ? bundle.getBoolean("FullscreenActivity.Key.HasNavigatedToStartDestination") : this.e;
        this.e = z;
        if (z) {
            return;
        }
        Fragment fragmentE = getSupportFragmentManager().E(R.id.activity_fullscreen_nav_host_fragment);
        NavHostFragment navHostFragment = fragmentE instanceof NavHostFragment ? (NavHostFragment) fragmentE : null;
        dol dolVarT = navHostFragment != null ? navHostFragment.T() : null;
        v2y v2yVar = this.c;
        f3e f3eVarA = ((g3e) v2yVar.getValue()).a();
        int iV = phd.v(f3eVarA);
        if (iV == -1) {
            y.h("FullscreenActivity", "Could not nav to fullscreen destination: " + ((g3e) v2yVar.getValue()));
            finish();
        } else if (iV != 0) {
            if (iV != 1) {
                k530.a();
                return;
            } else if (dolVarT != null) {
                dolVarT.a(a.b(((FullscreenActivity$Destination$CustomRouteFlyovers) f3eVarA).getB()));
            }
        } else if (dolVarT != null) {
            e3e e3eVar = (e3e) f3eVarA;
            dolVarT.a(a.a(e3eVar.c(), e3eVar.b(), e3eVar.a()));
        }
        this.e = true;
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("FullscreenActivity.Key.HasNavigatedToStartDestination", this.e);
    }
}
