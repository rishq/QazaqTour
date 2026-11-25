package com.facebook;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.facebook.internal.FacebookDialogFragment;
import com.facebook.login.LoginFragment;
import defpackage.dml;
import defpackage.qp6;
import defpackage.y8c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/FacebookActivity;", "Landroidx/fragment/app/q;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class FacebookActivity extends q {
    public Fragment c;

    @Override // androidx.fragment.app.q, android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            str.getClass();
            printWriter.getClass();
            super.dump(str, fileDescriptor, printWriter, strArr);
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Fragment fragment = this.c;
        if (fragment == null) {
            return;
        }
        fragment.onConfigurationChanged(configuration);
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment fragment;
        FacebookException facebookException;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (!y8c.o.get()) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            synchronized (y8c.class) {
                y8c.k(applicationContext);
            }
        }
        setContentView(R.layout.com_facebook_activity_layout);
        if (!"PassThrough".equals(intent.getAction())) {
            Intent intent2 = getIntent();
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            Fragment fragmentF = supportFragmentManager.F("SingleFragment");
            Fragment fragment2 = fragmentF;
            if (fragmentF == null) {
                if ("FacebookDialogFragment".equals(intent2.getAction())) {
                    FacebookDialogFragment facebookDialogFragment = new FacebookDialogFragment();
                    facebookDialogFragment.setRetainInstance(true);
                    facebookDialogFragment.b0(supportFragmentManager, "SingleFragment");
                    fragment = facebookDialogFragment;
                } else {
                    LoginFragment loginFragment = new LoginFragment();
                    loginFragment.setRetainInstance(true);
                    a aVar = new a(supportFragmentManager);
                    aVar.j(R.id.com_facebook_fragment_container, loginFragment, "SingleFragment", 1);
                    aVar.g();
                    fragment = loginFragment;
                }
                fragment2 = fragment;
            }
            this.c = fragment2;
            return;
        }
        Intent intent3 = getIntent();
        dml dmlVar = dml.a;
        intent3.getClass();
        Bundle bundleI = dml.i(intent3);
        if (qp6.a.contains(dml.class) || bundleI == null) {
            facebookException = null;
        } else {
            try {
                String string = bundleI.getString("error_type");
                if (string == null) {
                    string = bundleI.getString("com.facebook.platform.status.ERROR_TYPE");
                }
                String string2 = bundleI.getString("error_description");
                if (string2 == null) {
                    string2 = bundleI.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
                }
                facebookException = (string == null || !string.equalsIgnoreCase("UserCanceled")) ? new FacebookException(string2) : new FacebookOperationCanceledException(string2);
            } catch (Throwable th) {
                qp6.a(dml.class, th);
                facebookException = null;
            }
        }
        dml dmlVar2 = dml.a;
        Intent intent4 = getIntent();
        intent4.getClass();
        setResult(0, dml.e(intent4, null, facebookException));
        finish();
    }
}
