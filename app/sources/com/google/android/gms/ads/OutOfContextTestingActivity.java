package com.google.android.gms.ads;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.LinearLayout;
import com.alltrails.alltrails.R;
import defpackage.ac50;
import defpackage.ct30;
import defpackage.n640;
import defpackage.ngn;
import defpackage.oi40;
import defpackage.ua40;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class OutOfContextTestingActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        n640 n640Var = ua40.f.b;
        oi40 oi40Var = new oi40();
        n640Var.getClass();
        ac50 ac50Var = (ac50) new ct30(this, oi40Var).d(this, false);
        if (ac50Var == null) {
            finish();
            return;
        }
        setContentView(R.layout.admob_empty_layout);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String stringExtra = intent.getStringExtra("adUnit");
        if (stringExtra == null) {
            finish();
            return;
        }
        try {
            ac50Var.b1(stringExtra, new ngn(this), new ngn(linearLayout));
        } catch (RemoteException unused) {
            finish();
        }
    }
}
