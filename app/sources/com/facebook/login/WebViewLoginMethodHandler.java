package com.facebook.login;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.q;
import com.facebook.internal.FacebookDialogFragment;
import defpackage.eij;
import defpackage.i7;
import defpackage.k530;
import defpackage.m030;
import defpackage.ne20;
import defpackage.rhj;
import defpackage.roy;
import defpackage.thj;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/WebViewLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new a();
    public m030 e;
    public String f;
    public final String g;
    public final i7 h;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/WebViewLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/WebViewLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<WebViewLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final WebViewLoginMethodHandler createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new WebViewLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final WebViewLoginMethodHandler[] newArray(int i) {
            return new WebViewLoginMethodHandler[i];
        }
    }

    public WebViewLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.g = "web_view";
        this.h = i7.WEB_VIEW;
        this.f = parcel.readString();
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void b() {
        m030 m030Var = this.e;
        if (m030Var != null) {
            if (m030Var != null) {
                m030Var.cancel();
            }
            this.e = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getE() {
        return this.g;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int m(LoginClient.Request request) {
        request.getClass();
        Bundle bundleN = n(request);
        ne20 ne20Var = new ne20(this, request, (byte) 1);
        Parcelable.Creator<LoginClient> creator = LoginClient.CREATOR;
        String strJ = thj.J();
        this.f = strJ;
        a("e2e", strJ);
        q qVarG = e().g();
        if (qVarG == null) {
            return 0;
        }
        boolean zHasSystemFeature = qVarG.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        String str = request.e;
        str.getClass();
        roy.k(str, "applicationId");
        String str2 = this.f;
        if (str2 == null) {
            k530.j("null cannot be cast to non-null type kotlin.String");
            return 0;
        }
        String str3 = zHasSystemFeature ? "fbconnect://chrome_os_success" : "fbconnect://success";
        String str4 = request.i;
        str4.getClass();
        rhj rhjVar = request.b;
        rhjVar.getClass();
        eij eijVar = request.m;
        eijVar.getClass();
        boolean z = request.n;
        boolean z2 = request.o;
        bundleN.putString("redirect_uri", str3);
        bundleN.putString("client_id", str);
        bundleN.putString("e2e", str2);
        bundleN.putString("response_type", eijVar == eij.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
        bundleN.putString("return_scopes", "true");
        bundleN.putString("auth_type", str4);
        bundleN.putString("login_behavior", rhjVar.name());
        if (z) {
            bundleN.putString("fx_app", eijVar.toString());
        }
        if (z2) {
            bundleN.putString("skip_dedupe", "true");
        }
        int i = m030.n;
        m030.b(qVarG);
        this.e = new m030(qVarG, "oauth", bundleN, eijVar, ne20Var);
        FacebookDialogFragment facebookDialogFragment = new FacebookDialogFragment();
        facebookDialogFragment.setRetainInstance(true);
        facebookDialogFragment.r = this.e;
        facebookDialogFragment.b0(qVarG.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    /* JADX INFO: renamed from: o, reason: from getter */
    public final i7 getI() {
        return this.h;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f);
    }

    public WebViewLoginMethodHandler(LoginClient loginClient) {
        this.c = loginClient;
        this.g = "web_view";
        this.h = i7.WEB_VIEW;
    }
}
