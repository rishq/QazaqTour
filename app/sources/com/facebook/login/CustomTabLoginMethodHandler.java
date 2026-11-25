package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.q;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import defpackage.bb20;
import defpackage.cs4;
import defpackage.d0f;
import defpackage.e78;
import defpackage.eij;
import defpackage.ew7;
import defpackage.h1;
import defpackage.i7;
import defpackage.thj;
import defpackage.vv7;
import defpackage.wv7;
import defpackage.y8c;
import java.math.BigInteger;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/CustomTabLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new a();
    public static boolean j;
    public String e;
    public final String f;
    public final String g;
    public final String h;
    public final i7 i;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/CustomTabLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/CustomTabLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<CustomTabLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final CustomTabLoginMethodHandler createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new CustomTabLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final CustomTabLoginMethodHandler[] newArray(int i) {
            return new CustomTabLoginMethodHandler[i];
        }
    }

    public CustomTabLoginMethodHandler(LoginClient loginClient) {
        this.c = loginClient;
        this.h = "custom_tab";
        this.i = i7.CHROME_CUSTOM_TAB;
        String string = new BigInteger(100, new Random()).toString(32);
        string.getClass();
        this.f = string;
        j = false;
        this.g = wv7.z(super.getG());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getE() {
        return this.h;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getG() {
        return this.g;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final boolean j(int i, int i2, Intent intent) {
        LoginClient.Request request;
        int i3;
        boolean zF = false;
        if ((intent != null && intent.getBooleanExtra(CustomTabMainActivity.j, false)) || i != 1 || (request = e().h) == null) {
            return false;
        }
        if (i2 != -1) {
            p(request, null, new FacebookOperationCanceledException());
            return false;
        }
        String stringExtra = intent != null ? intent.getStringExtra(CustomTabMainActivity.g) : null;
        if (stringExtra != null && (kotlin.text.c.t(stringExtra, "fbconnect://cct.", false) || kotlin.text.c.t(stringExtra, super.getG(), false))) {
            Uri uri = Uri.parse(stringExtra);
            Bundle bundleR0 = bb20.r0(uri.getQuery());
            bundleR0.putAll(bb20.r0(uri.getFragment()));
            try {
                String string = bundleR0.getString("state");
                if (string != null) {
                    zF = Intrinsics.f(new JSONObject(string).getString("7_challenge"), this.f);
                }
            } catch (JSONException unused) {
            }
            if (zF) {
                String string2 = bundleR0.getString("error");
                if (string2 == null) {
                    string2 = bundleR0.getString("error_type");
                }
                String string3 = bundleR0.getString("error_msg");
                if (string3 == null) {
                    string3 = bundleR0.getString("error_message");
                }
                if (string3 == null) {
                    string3 = bundleR0.getString("error_description");
                }
                String string4 = bundleR0.getString("error_code");
                if (string4 == null) {
                    i3 = -1;
                } else {
                    try {
                        i3 = Integer.parseInt(string4);
                    } catch (NumberFormatException unused2) {
                        i3 = -1;
                    }
                }
                if (bb20.c0(string2) && bb20.c0(string3) && i3 == -1) {
                    if (bundleR0.containsKey("access_token")) {
                        p(request, bundleR0, null);
                    } else {
                        y8c.c().execute(new h1(this, request, bundleR0, (byte) 9));
                    }
                } else if ((string2 == null || !(string2.equals("access_denied") || string2.equals("OAuthAccessDeniedException"))) && i3 != 4201) {
                    p(request, null, new FacebookServiceException(new FacebookRequestError(i3, string2, string3), string3));
                } else {
                    p(request, null, new FacebookOperationCanceledException());
                }
            } else {
                p(request, null, new FacebookException("Invalid state parameter"));
            }
        }
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void l(JSONObject jSONObject) throws JSONException {
        jSONObject.put("7_challenge", this.f);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int m(LoginClient.Request request) {
        request.getClass();
        eij eijVar = request.m;
        LoginClient loginClientE = e();
        String str = this.g;
        if (str.length() != 0) {
            Bundle bundleN = n(request);
            bundleN.putString("redirect_uri", str);
            eij eijVar2 = eij.INSTAGRAM;
            boolean z = eijVar == eijVar2;
            String str2 = request.e;
            if (z) {
                bundleN.putString("app_id", str2);
            } else {
                bundleN.putString("client_id", str2);
            }
            Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
            bundleN.putString("e2e", thj.J());
            if (eijVar == eijVar2) {
                bundleN.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
            } else {
                if (request.c.contains("openid")) {
                    bundleN.putString("nonce", request.p);
                }
                bundleN.putString("response_type", "id_token,token,signed_request,graph_domain");
            }
            bundleN.putString("code_challenge", request.r);
            cs4 cs4Var = request.s;
            bundleN.putString("code_challenge_method", cs4Var == null ? null : cs4Var.name());
            bundleN.putString("return_scopes", "true");
            bundleN.putString("auth_type", request.i);
            bundleN.putString("login_behavior", request.b.name());
            y8c y8cVar = y8c.a;
            bundleN.putString("sdk", Intrinsics.j("15.0.2", "android-"));
            bundleN.putString("sso", "chrome_custom_tab");
            bundleN.putString("cct_prefetching", y8c.l ? "1" : "0");
            if (request.n) {
                bundleN.putString("fx_app", eijVar.toString());
            }
            if (request.o) {
                bundleN.putString("skip_dedupe", "true");
            }
            String str3 = request.k;
            if (str3 != null) {
                bundleN.putString("messenger_page_id", str3);
                bundleN.putString("reset_messenger_state", request.l ? "1" : "0");
            }
            if (j) {
                bundleN.putString("cct_over_app_switch", "1");
            }
            if (y8c.l) {
                if (eijVar == eijVar2) {
                    ew7 ew7Var = vv7.c;
                    d0f.M0(bb20.k(e78.B(), "oauth/authorize", bundleN));
                } else {
                    ew7 ew7Var2 = vv7.c;
                    d0f.M0(bb20.k(e78.z(), y8c.d() + "/dialog/oauth", bundleN));
                }
            }
            q qVarG = loginClientE.g();
            if (qVarG != null) {
                Intent intent = new Intent(qVarG, (Class<?>) CustomTabMainActivity.class);
                intent.putExtra(CustomTabMainActivity.d, "oauth");
                intent.putExtra(CustomTabMainActivity.e, bundleN);
                String str4 = CustomTabMainActivity.f;
                String strV = this.e;
                if (strV == null) {
                    strV = wv7.v();
                    this.e = strV;
                }
                intent.putExtra(str4, strV);
                intent.putExtra(CustomTabMainActivity.h, eijVar.toString());
                LoginFragment loginFragment = loginClientE.d;
                if (loginFragment == null) {
                    return 1;
                }
                loginFragment.startActivityForResult(intent, 1);
                return 1;
            }
        }
        return 0;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    /* JADX INFO: renamed from: o, reason: from getter */
    public final i7 getI() {
        return this.i;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f);
    }

    public CustomTabLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.h = "custom_tab";
        this.i = i7.CHROME_CUSTOM_TAB;
        this.f = parcel.readString();
        this.g = wv7.z(super.getG());
    }
}
