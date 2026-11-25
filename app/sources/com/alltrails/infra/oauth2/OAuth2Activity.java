package com.alltrails.infra.oauth2;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.k530;
import defpackage.lfn;
import defpackage.lng;
import defpackage.mfn;
import defpackage.mk1;
import defpackage.o0n;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class OAuth2Activity extends mk1 {
    public static final /* synthetic */ int f = 0;
    public String c;
    public String d;
    public lfn e = lfn.PreLaunch;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        String stringExtra2;
        lfn lfnVarValueOf;
        String string;
        super.onCreate(bundle);
        if (bundle == null || (stringExtra = bundle.getString("extra:authUrl")) == null) {
            stringExtra = getIntent().getStringExtra("extra:authUrl");
        }
        this.c = stringExtra;
        if (bundle == null || (stringExtra2 = bundle.getString("extra:callerState")) == null) {
            stringExtra2 = getIntent().getStringExtra("extra:callerState");
        }
        this.d = stringExtra2;
        if (bundle == null || (string = bundle.getString("extra:customTabState")) == null || (lfnVarValueOf = lfn.valueOf(string)) == null) {
            lfnVarValueOf = lfn.PreLaunch;
        }
        this.e = lfnVarValueOf;
        Uri data = getIntent().getData();
        if ((data != null ? data.getQueryParameter("code") : null) != null) {
            Intent intent = getIntent();
            intent.getClass();
            onNewIntent(intent);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Uri data = intent.getData();
        String queryParameter = data != null ? data.getQueryParameter("code") : null;
        Uri data2 = intent.getData();
        s(queryParameter, data2 != null ? data2.getQueryParameter("state") : null);
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (isFinishing()) {
            return;
        }
        int i = mfn.a[this.e.ordinal()];
        if (i != 1) {
            if (i == 2) {
                s(null, null);
                return;
            } else {
                k530.a();
                return;
            }
        }
        String str = this.c;
        if (str != null) {
            o0n o0nVar = new o0n();
            o0nVar.e(false);
            o0nVar.f();
            o0nVar.d(2);
            lng lngVarA = o0nVar.a();
            Uri uri = Uri.parse(str);
            uri.getClass();
            lngVarA.w(this, uri);
        } else {
            s(null, null);
        }
        this.e = lfn.PostLaunch;
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putString("extra:authUrl", this.c);
        bundle.putString("extra:customTabState", this.e.name());
        bundle.putString("extra:callerState", this.d);
    }

    public final void s(String str, String str2) {
        if (str != null) {
            Intent intent = new Intent();
            intent.putExtra("extra:oauth2Code", str);
            intent.putExtra("extra:oauth2State", str2);
            intent.putExtra("extra:callerState", this.d);
            Unit unit = Unit.a;
            setResult(-1, intent);
        } else {
            setResult(0);
        }
        finish();
    }
}
