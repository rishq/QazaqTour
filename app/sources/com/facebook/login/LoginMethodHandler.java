package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.fragment.app.q;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import defpackage.ao1;
import defpackage.bb20;
import defpackage.e4f;
import defpackage.h4f;
import defpackage.jq6;
import defpackage.lr6;
import defpackage.s620;
import defpackage.v4g;
import defpackage.y8c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/login/LoginMethodHandler;", "Landroid/os/Parcelable;", "aij", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class LoginMethodHandler implements Parcelable {
    public HashMap b;
    public LoginClient c;

    public LoginMethodHandler(Parcel parcel) {
        HashMap map;
        int i = parcel.readInt();
        if (i < 0) {
            map = null;
        } else {
            map = new HashMap();
            if (i > 0) {
                int i2 = 0;
                do {
                    i2++;
                    map.put(parcel.readString(), parcel.readString());
                } while (i2 < i);
            }
        }
        this.b = map != null ? new LinkedHashMap(map) : null;
    }

    public final void a(String str, String str2) {
        HashMap map = this.b;
        if (map == null) {
            map = new HashMap();
            this.b = map;
        }
    }

    public final String c(String str) {
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", str);
            jSONObject.put("3_method", getG());
            l(jSONObject);
        } catch (JSONException e) {
            Log.w("LoginMethodHandler", Intrinsics.j(e.getMessage(), "Error creating client state json: "));
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }

    public final LoginClient e() {
        LoginClient loginClient = this.c;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.l("loginClient");
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public abstract String getG();

    public String h() {
        return "fb" + y8c.b() + "://authorize/";
    }

    public final void i(String str) {
        LoginClient.Request request = e().h;
        String strB = request == null ? null : request.e;
        if (strB == null) {
            strB = y8c.b();
        }
        ao1 ao1Var = new ao1(e().g(), strB);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString("app_id", strB);
        y8c y8cVar = y8c.a;
        if (s620.b()) {
            ao1Var.f(bundle, "fb_dialogs_web_login_dialog_complete");
        }
    }

    public boolean j(int i, int i2, Intent intent) {
        return false;
    }

    public final void k(LoginClient.Request request, Bundle bundle) {
        e4f e4fVarN;
        String string = bundle.getString("code");
        if (bb20.c0(string)) {
            lr6.k("No code param found from the request");
            return;
        }
        if (string == null) {
            e4fVarN = null;
        } else {
            String strH = h();
            String str = request.q;
            if (str == null) {
                str = "";
            }
            strH.getClass();
            Bundle bundle2 = new Bundle();
            bundle2.putString("code", string);
            bundle2.putString("client_id", y8c.b());
            bundle2.putString("redirect_uri", strH);
            bundle2.putString("code_verifier", str);
            String str2 = e4f.j;
            e4fVarN = jq6.N(null, "oauth/access_token", null);
            e4fVarN.k(v4g.GET);
            e4fVarN.d = bundle2;
        }
        if (e4fVarN == null) {
            lr6.k("Failed to create code exchange request");
            return;
        }
        h4f h4fVarC = e4fVarN.c();
        FacebookRequestError facebookRequestError = h4fVarC.c;
        if (facebookRequestError != null) {
            throw new FacebookServiceException(facebookRequestError, facebookRequestError.a());
        }
        try {
            JSONObject jSONObject = h4fVarC.b;
            String string2 = jSONObject != null ? jSONObject.getString("access_token") : null;
            if (jSONObject == null || bb20.c0(string2)) {
                throw new FacebookException("No access token found from result");
            }
            bundle.putString("access_token", string2);
            if (jSONObject.has("id_token")) {
                bundle.putString("id_token", jSONObject.getString("id_token"));
            }
        } catch (JSONException e) {
            lr6.k(Intrinsics.j(e.getMessage(), "Fail to process code exchange response: "));
        }
    }

    public int m(LoginClient.Request request) {
        request.getClass();
        q qVarG = e().g();
        if (qVarG == null || qVarG.isFinishing()) {
            return 1;
        }
        DeviceAuthDialog deviceAuthDialog = new DeviceAuthDialog();
        deviceAuthDialog.b0(qVarG.getSupportFragmentManager(), "login_with_facebook");
        deviceAuthDialog.k0(request);
        return 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        HashMap map = this.b;
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public void b() {
    }

    public void l(JSONObject jSONObject) {
    }
}
