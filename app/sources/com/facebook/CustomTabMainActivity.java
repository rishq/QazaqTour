package com.facebook;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import defpackage.bb20;
import defpackage.dij;
import defpackage.dml;
import defpackage.e78;
import defpackage.eij;
import defpackage.fl1;
import defpackage.g7;
import defpackage.gsg;
import defpackage.gw7;
import defpackage.lng;
import defpackage.o0n;
import defpackage.qp6;
import defpackage.uv7;
import defpackage.vv7;
import defpackage.y8c;
import defpackage.z340;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class CustomTabMainActivity extends Activity {
    public static final String d = Intrinsics.j(".extra_action", "CustomTabMainActivity");
    public static final String e = Intrinsics.j(".extra_params", "CustomTabMainActivity");
    public static final String f = Intrinsics.j(".extra_chromePackage", "CustomTabMainActivity");
    public static final String g = Intrinsics.j(".extra_url", "CustomTabMainActivity");
    public static final String h = Intrinsics.j(".extra_targetApp", "CustomTabMainActivity");
    public static final String i = Intrinsics.j(".action_refresh", "CustomTabMainActivity");
    public static final String j = Intrinsics.j(".no_activity_exception", "CustomTabMainActivity");
    public boolean b = true;
    public fl1 c;

    public final void a(Intent intent, int i2) {
        Bundle bundle;
        fl1 fl1Var = this.c;
        if (fl1Var != null) {
            g7.j(this).w(fl1Var);
        }
        if (intent != null) {
            String stringExtra = intent.getStringExtra(g);
            if (stringExtra != null) {
                Uri uri = Uri.parse(stringExtra);
                bundle = bb20.r0(uri.getQuery());
                bundle.putAll(bb20.r0(uri.getFragment()));
            } else {
                bundle = new Bundle();
            }
            dml dmlVar = dml.a;
            Intent intent2 = getIntent();
            intent2.getClass();
            Intent intentE = dml.e(intent2, bundle, null);
            if (intentE != null) {
                intent = intentE;
            }
            setResult(i2, intent);
        } else {
            dml dmlVar2 = dml.a;
            Intent intent3 = getIntent();
            intent3.getClass();
            setResult(i2, dml.e(intent3, null, null));
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        eij eijVar;
        z340 z340Var;
        boolean z;
        Uri uriK;
        super.onCreate(bundle);
        if (Intrinsics.f(CustomTabActivity.c, getIntent().getAction())) {
            setResult(0);
            finish();
            return;
        }
        if (bundle != null || (stringExtra = getIntent().getStringExtra(d)) == null) {
            return;
        }
        Bundle bundleExtra = getIntent().getBundleExtra(e);
        String stringExtra2 = getIntent().getStringExtra(f);
        dij dijVar = eij.Companion;
        String stringExtra3 = getIntent().getStringExtra(h);
        dijVar.getClass();
        eij[] eijVarArrValuesCustom = eij.valuesCustom();
        int length = eijVarArrValuesCustom.length;
        int i2 = 0;
        do {
            if (i2 >= length) {
                eijVar = eij.FACEBOOK;
                break;
            } else {
                eijVar = eijVarArrValuesCustom[i2];
                i2++;
            }
        } while (!Intrinsics.f(eijVar.toString(), stringExtra3));
        if (uv7.a[eijVar.ordinal()] == 1) {
            z340Var = new gsg(stringExtra, bundleExtra);
            if (bundleExtra == null) {
                bundleExtra = new Bundle();
            }
            if (stringExtra.equals("oauth")) {
                uriK = bb20.k(e78.B(), "oauth/authorize", bundleExtra);
            } else {
                uriK = bb20.k(e78.B(), y8c.d() + "/dialog/" + stringExtra, bundleExtra);
            }
            if (!qp6.a.contains(z340Var)) {
                try {
                    z340Var.c = uriK;
                } catch (Throwable th) {
                    qp6.a(z340Var, th);
                }
            }
        } else {
            z340Var = new z340(stringExtra, bundleExtra);
        }
        if (qp6.a.contains(z340Var)) {
            z = false;
        } else {
            try {
                ReentrantLock reentrantLock = vv7.e;
                reentrantLock.lock();
                gw7 gw7Var = vv7.d;
                vv7.d = null;
                reentrantLock.unlock();
                lng lngVarA = new o0n(gw7Var).a();
                ((Intent) lngVarA.c).setPackage(stringExtra2);
                try {
                    lngVarA.w(this, (Uri) z340Var.c);
                    z = true;
                } catch (ActivityNotFoundException unused) {
                    z = false;
                }
            } catch (Throwable th2) {
                qp6.a(z340Var, th2);
            }
        }
        this.b = false;
        if (!z) {
            setResult(0, getIntent().putExtra(j, true));
            finish();
        } else {
            fl1 fl1Var = new fl1(this, (byte) 3);
            this.c = fl1Var;
            g7.j(this).q(fl1Var, new IntentFilter(CustomTabActivity.c));
        }
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        if (Intrinsics.f(i, intent.getAction())) {
            g7.j(this).s(new Intent(CustomTabActivity.d));
            a(intent, -1);
        } else if (Intrinsics.f(CustomTabActivity.c, intent.getAction())) {
            a(intent, -1);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.b) {
            a(null, 0);
        }
        this.b = true;
    }
}
