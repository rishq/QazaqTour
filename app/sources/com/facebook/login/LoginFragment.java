package com.facebook.login;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.facebook.AccessToken;
import defpackage.api;
import defpackage.d81;
import defpackage.eij;
import defpackage.hk;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lr6;
import defpackage.rhj;
import defpackage.vwh;
import defpackage.xj;
import defpackage.y8c;
import defpackage.yj;
import java.util.ArrayList;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/LoginFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class LoginFragment extends Fragment {
    public String b;
    public LoginClient.Request c;
    public LoginClient d;
    public yj e;
    public View f;

    public final LoginClient T() {
        LoginClient loginClient = this.d;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.l("loginClient");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        T().k(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle bundleExtra;
        super.onCreate(bundle);
        LoginClient loginClient = bundle == null ? null : (LoginClient) bundle.getParcelable("loginClient");
        if (loginClient == null) {
            loginClient = new LoginClient();
            loginClient.c = -1;
            if (loginClient.d != null) {
                lr6.k("Can't set fragment once it is already set.");
                return;
            }
            loginClient.d = this;
        } else {
            if (loginClient.d != null) {
                lr6.k("Can't set fragment once it is already set.");
                return;
            }
            loginClient.d = this;
        }
        this.d = loginClient;
        T().e = new api(this, (byte) 11);
        q activity = getActivity();
        if (activity == null) {
            return;
        }
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity != null) {
            this.b = callingActivity.getPackageName();
        }
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.c = (LoginClient.Request) bundleExtra.getParcelable("request");
        }
        yj yjVarRegisterForActivityResult = registerForActivityResult(new xj((byte) 1), new hk(new d81(this, activity, (byte) 10), (byte) 7));
        yjVarRegisterForActivityResult.getClass();
        this.e = yjVarRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.com_facebook_login_fragment, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        viewFindViewById.getClass();
        this.f = viewFindViewById;
        T().f = new vwh((Object) this, (byte) 1);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        LoginMethodHandler loginMethodHandlerH = T().h();
        if (loginMethodHandlerH != null) {
            loginMethodHandlerH.b();
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view == null ? null : view.findViewById(R.id.com_facebook_login_fragment_progress_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.b == null) {
            Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
            q activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        LoginClient loginClientT = T();
        LoginClient.Request request = this.c;
        LoginClient.Request request2 = loginClientT.h;
        if ((request2 == null || loginClientT.c < 0) && request != null) {
            eij eijVar = request.m;
            if (request2 != null) {
                lr6.k("Attempted to authorize while a request is pending.");
                return;
            }
            Date date = AccessToken.m;
            if (!hzg.A() || loginClientT.b()) {
                loginClientT.h = request;
                ArrayList arrayList = new ArrayList();
                rhj rhjVar = request.b;
                eij eijVar2 = eij.INSTAGRAM;
                if (eijVar != eijVar2) {
                    if (rhjVar.allowsGetTokenAuth()) {
                        arrayList.add(new GetTokenLoginMethodHandler(loginClientT));
                    }
                    if (!y8c.n && rhjVar.allowsKatanaAuth()) {
                        arrayList.add(new KatanaProxyLoginMethodHandler(loginClientT));
                    }
                } else if (!y8c.n && rhjVar.allowsInstagramAppAuth()) {
                    arrayList.add(new InstagramAppLoginMethodHandler(loginClientT));
                }
                if (rhjVar.allowsCustomTabAuth()) {
                    arrayList.add(new CustomTabLoginMethodHandler(loginClientT));
                }
                if (rhjVar.allowsWebViewAuth()) {
                    arrayList.add(new WebViewLoginMethodHandler(loginClientT));
                }
                if (eijVar != eijVar2 && rhjVar.allowsDeviceAuth()) {
                    arrayList.add(new DeviceAuthMethodHandler(loginClientT));
                }
                Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
                if (array == null) {
                    k530.j("null cannot be cast to non-null type kotlin.Array<T>");
                } else {
                    loginClientT.b = (LoginMethodHandler[]) array;
                    loginClientT.l();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("loginClient", T());
    }
}
