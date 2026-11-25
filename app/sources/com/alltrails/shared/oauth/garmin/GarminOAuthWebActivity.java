package com.alltrails.shared.oauth.garmin;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alltrails.alltrails.R;
import defpackage.dee;
import defpackage.dy9;
import defpackage.eee;
import defpackage.fee;
import defpackage.hfn;
import defpackage.jn5;
import defpackage.k530;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.pi9;
import defpackage.vbh;
import defpackage.w7;
import defpackage.w7i;
import defpackage.yn8;
import io.ktor.http.auth.HttpAuthHeader;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class GarminOAuthWebActivity extends mk1 {
    public static final /* synthetic */ int e = 0;
    public eee c;
    public dee d = dee.PreLaunch;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        eee eeeVar;
        super.onCreate(bundle);
        if (bundle != null) {
            eeeVar = new eee((hfn) w7.p(bundle), bundle.getString("extra:authUrl"));
        } else {
            Intent intent = getIntent();
            intent.getClass();
            eeeVar = new eee((hfn) w7.q(intent, "extra:requestToken", hfn.class), intent.getStringExtra("extra:authUrl"));
        }
        this.c = eeeVar;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_oauth_web, (ViewGroup) null, false);
        if (viewInflate == null) {
            k530.j("rootView");
        } else {
            dy9.b(this, null, 3);
            setContentView((FrameLayout) viewInflate);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Uri data = intent.getData();
        s(data != null ? data.getQueryParameter(HttpAuthHeader.Parameters.OAuthVerifier) : null);
    }

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (fee.a[this.d.ordinal()] != 1) {
            s(null);
            return;
        }
        w7i w7iVarB = vbh.B(getLifecycle());
        pi9 pi9Var = pi9.a;
        ln1.f0(w7iVarB, yn8.b, null, new jn5(this, (Continuation) null, (byte) 28), 2);
        this.d = dee.PostLaunch;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle, PersistableBundle persistableBundle) {
        bundle.getClass();
        persistableBundle.getClass();
        eee eeeVar = this.c;
        if (eeeVar == null) {
            Intrinsics.l("params");
            throw null;
        }
        bundle.putString("extra:authUrl", eeeVar.a);
        eee eeeVar2 = this.c;
        if (eeeVar2 == null) {
            Intrinsics.l("params");
            throw null;
        }
        bundle.putSerializable("extra:requestToken", eeeVar2.b);
        super.onSaveInstanceState(bundle, persistableBundle);
    }

    public final void s(String str) {
        if (str != null) {
            Intent intent = new Intent();
            intent.putExtra("extra:oauthVerifier", str);
            Intent intent2 = getIntent();
            intent2.getClass();
            intent.putExtra("extra:requestToken", w7.q(intent2, "extra:requestToken", hfn.class));
            Unit unit = Unit.a;
            setResult(-1, intent);
        } else {
            setResult(0);
        }
        finish();
    }
}
