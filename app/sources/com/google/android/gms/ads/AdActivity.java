package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import defpackage.gl40;
import defpackage.n640;
import defpackage.ngn;
import defpackage.ua40;
import defpackage.ur30;
import defpackage.zvz;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class AdActivity extends Activity {
    public gl40 b;

    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.J2(i, i2, intent);
            }
        } catch (Exception e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null && !gl40Var.T1()) {
                return;
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        super.onBackPressed();
        try {
            gl40 gl40Var2 = this.b;
            if (gl40Var2 != null) {
                gl40Var2.e();
            }
        } catch (RemoteException e2) {
            zvz.Y("#007 Could not call remote method.", e2);
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.R0(new ngn(configuration));
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n640 n640Var = ua40.f.b;
        n640Var.getClass();
        ur30 ur30Var = new ur30(n640Var, this);
        Intent intent = getIntent();
        boolean booleanExtra = false;
        if (intent.hasExtra("com.google.android.gms.ads.internal.overlay.useClientJar")) {
            booleanExtra = intent.getBooleanExtra("com.google.android.gms.ads.internal.overlay.useClientJar", false);
        } else {
            zvz.T("useClientJar flag not found in activity intent extras.");
        }
        gl40 gl40Var = (gl40) ur30Var.d(this, booleanExtra);
        this.b = gl40Var;
        if (gl40Var == null) {
            zvz.Y("#007 Could not call remote method.", null);
            finish();
            return;
        }
        try {
            gl40Var.u1(bundle);
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.e0();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onPause() {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.B();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.f1(i, strArr, iArr);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void onRestart() {
        super.onRestart();
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.P2();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.L();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.j3(bundle);
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.Q();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.C();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
            finish();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        try {
            gl40 gl40Var = this.b;
            if (gl40Var != null) {
                gl40Var.X();
            }
        } catch (RemoteException e) {
            zvz.Y("#007 Could not call remote method.", e);
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        super.setContentView(i);
        gl40 gl40Var = this.b;
        if (gl40Var != null) {
            try {
                gl40Var.x();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view) {
        super.setContentView(view);
        gl40 gl40Var = this.b;
        if (gl40Var != null) {
            try {
                gl40Var.x();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(view, layoutParams);
        gl40 gl40Var = this.b;
        if (gl40Var != null) {
            try {
                gl40Var.x();
            } catch (RemoteException e) {
                zvz.Y("#007 Could not call remote method.", e);
            }
        }
    }
}
