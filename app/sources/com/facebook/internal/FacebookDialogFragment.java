package com.facebook.internal;

import android.app.Dialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.q;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.internal.FacebookDialogFragment;
import defpackage.bb20;
import defpackage.d9c;
import defpackage.dml;
import defpackage.eij;
import defpackage.h030;
import defpackage.hzg;
import defpackage.k530;
import defpackage.m030;
import defpackage.roy;
import defpackage.y8c;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Arrays;
import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/internal/FacebookDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class FacebookDialogFragment extends DialogFragment {
    public m030 r;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog X(Bundle bundle) {
        m030 m030Var = this.r;
        if (m030Var != null) {
            return m030Var;
        }
        q activity = getActivity();
        if (activity != null) {
            dml dmlVar = dml.a;
            Intent intent = activity.getIntent();
            intent.getClass();
            activity.setResult(-1, dml.e(intent, null, null));
            activity.finish();
        }
        this.i = false;
        return super.X(bundle);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        if (this.r == null || !isResumed()) {
            return;
        }
        m030 m030Var = this.r;
        if (m030Var != null) {
            m030Var.d();
        } else {
            k530.j("null cannot be cast to non-null type com.facebook.internal.WebDialog");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        q activity;
        String string;
        m030 m030Var;
        super.onCreate(bundle);
        if (this.r == null && (activity = getActivity()) != null) {
            Intent intent = activity.getIntent();
            dml dmlVar = dml.a;
            intent.getClass();
            Bundle bundleI = dml.i(intent);
            final byte b = 0;
            if (bundleI == null ? false : bundleI.getBoolean("is_fallback", false)) {
                string = bundleI != null ? bundleI.getString(RtspHeaders.Values.URL) : null;
                if (bb20.c0(string)) {
                    y8c y8cVar = y8c.a;
                    activity.finish();
                    return;
                }
                final byte b2 = 1;
                String str = String.format("fb%s://bridge/", Arrays.copyOf(new Object[]{y8c.b()}, 1));
                int i = d9c.p;
                if (string == null) {
                    k530.j("null cannot be cast to non-null type kotlin.String");
                    return;
                }
                m030.b(activity);
                roy.m();
                int i2 = m030.n;
                if (i2 == 0) {
                    roy.m();
                    i2 = m030.n;
                }
                d9c d9cVar = new d9c(activity, i2);
                d9cVar.b = string;
                d9cVar.c = str;
                d9cVar.d = new h030(this) { // from class: o8c
                    public final /* synthetic */ FacebookDialogFragment c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.h030
                    public final void h(Bundle bundle2, FacebookException facebookException) {
                        byte b3 = b2;
                        FacebookDialogFragment facebookDialogFragment = this.c;
                        switch (b3) {
                            case 0:
                                q activity2 = facebookDialogFragment.getActivity();
                                if (activity2 != null) {
                                    dml dmlVar2 = dml.a;
                                    Intent intent2 = activity2.getIntent();
                                    intent2.getClass();
                                    activity2.setResult(facebookException != null ? 0 : -1, dml.e(intent2, bundle2, facebookException));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                q activity3 = facebookDialogFragment.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle2 == null) {
                                        bundle2 = new Bundle();
                                    }
                                    intent3.putExtras(bundle2);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                m030Var = d9cVar;
            } else {
                String string2 = bundleI == null ? null : bundleI.getString("action");
                Bundle bundle2 = bundleI == null ? null : bundleI.getBundle("params");
                if (bb20.c0(string2)) {
                    y8c y8cVar2 = y8c.a;
                    activity.finish();
                    return;
                }
                if (string2 == null) {
                    k530.j("null cannot be cast to non-null type kotlin.String");
                    return;
                }
                Date date = AccessToken.m;
                AccessToken accessTokenW = hzg.w();
                string = hzg.A() ? null : y8c.b();
                if (bundle2 == null) {
                    bundle2 = new Bundle();
                }
                h030 h030Var = new h030(this) { // from class: o8c
                    public final /* synthetic */ FacebookDialogFragment c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.h030
                    public final void h(Bundle bundle3, FacebookException facebookException) {
                        byte b3 = b;
                        FacebookDialogFragment facebookDialogFragment = this.c;
                        switch (b3) {
                            case 0:
                                q activity2 = facebookDialogFragment.getActivity();
                                if (activity2 != null) {
                                    dml dmlVar2 = dml.a;
                                    Intent intent2 = activity2.getIntent();
                                    intent2.getClass();
                                    activity2.setResult(facebookException != null ? 0 : -1, dml.e(intent2, bundle3, facebookException));
                                    activity2.finish();
                                    break;
                                }
                                break;
                            default:
                                q activity3 = facebookDialogFragment.getActivity();
                                if (activity3 != null) {
                                    Intent intent3 = new Intent();
                                    if (bundle3 == null) {
                                        bundle3 = new Bundle();
                                    }
                                    intent3.putExtras(bundle3);
                                    activity3.setResult(-1, intent3);
                                    activity3.finish();
                                    break;
                                }
                                break;
                        }
                    }
                };
                if (accessTokenW != null) {
                    bundle2.putString("app_id", accessTokenW.i);
                    bundle2.putString("access_token", accessTokenW.f);
                } else {
                    bundle2.putString("app_id", string);
                }
                m030.b(activity);
                m030Var = new m030(activity, string2, bundle2, eij.FACEBOOK, h030Var);
            }
            this.r = m030Var;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Dialog dialog = this.m;
        if (dialog != null && getRetainInstance()) {
            dialog.setDismissMessage(null);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        m030 m030Var = this.r;
        if (m030Var != null) {
            m030Var.d();
        }
    }
}
