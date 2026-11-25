package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.q;
import ch.qos.logback.core.joran.action.Action;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import defpackage.aij;
import defpackage.bb20;
import defpackage.dl8;
import defpackage.hzg;
import defpackage.i7;
import defpackage.s620;
import defpackage.y8c;
import java.util.Date;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class WebLoginMethodHandler extends LoginMethodHandler {
    public String d;

    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    public final Bundle n(LoginClient.Request request) {
        q qVarG;
        request.getClass();
        Bundle bundle = new Bundle();
        Set set = request.c;
        if (set != null && !set.isEmpty()) {
            String strJoin = TextUtils.join(",", request.c);
            bundle.putString(Action.SCOPE_ATTRIBUTE, strJoin);
            a(Action.SCOPE_ATTRIBUTE, strJoin);
        }
        dl8 dl8Var = request.d;
        if (dl8Var == null) {
            dl8Var = dl8.NONE;
        }
        bundle.putString("default_audience", dl8Var.getNativeProtocolAudience());
        bundle.putString("state", c(request.f));
        Date date = AccessToken.m;
        AccessToken accessTokenW = hzg.w();
        String str = accessTokenW == null ? null : accessTokenW.f;
        if (str == null) {
            qVarG = e().g();
            if (qVarG != null) {
                bb20.p(qVarG);
            }
            a("access_token", "0");
        } else {
            Context contextG = e().g();
            if (contextG == null) {
                contextG = y8c.a();
            }
            if (str.equals(contextG.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", ""))) {
                bundle.putString("access_token", str);
                a("access_token", "1");
            } else {
                qVarG = e().g();
                if (qVarG != null) {
                    bb20.p(qVarG);
                }
                a("access_token", "0");
            }
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        y8c y8cVar = y8c.a;
        bundle.putString("ies", s620.b() ? "1" : "0");
        return bundle;
    }

    /* JADX INFO: renamed from: o */
    public abstract i7 getI();

    public final void p(LoginClient.Request request, Bundle bundle, FacebookException facebookException) {
        String strValueOf;
        LoginClient.Result resultA;
        request.getClass();
        LoginClient loginClientE = e();
        this.d = null;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.d = bundle.getString("e2e");
            }
            try {
                AccessToken accessTokenU = aij.u(request.c, bundle, getI(), request.e);
                AuthenticationToken authenticationTokenV = aij.v(bundle, request.p);
                Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
                resultA = new LoginClient.Result(loginClientE.h, c.SUCCESS, accessTokenU, authenticationTokenV, null, null);
                if (loginClientE.g() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClientE.g()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenU != null) {
                        String str = accessTokenU.f;
                        Context contextG = e().g();
                        if (contextG == null) {
                            contextG = y8c.a();
                        }
                        contextG.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
                    }
                }
            } catch (FacebookException e) {
                Parcelable.Creator<LoginClient.Result> creator2 = LoginClient.Result.CREATOR;
                resultA = d.a(loginClientE.h, null, e.getMessage(), null);
            }
        } else if (facebookException instanceof FacebookOperationCanceledException) {
            Parcelable.Creator<LoginClient.Result> creator3 = LoginClient.Result.CREATOR;
            resultA = new LoginClient.Result(loginClientE.h, c.CANCEL, null, "User canceled log in.", null);
        } else {
            this.d = null;
            String message = facebookException == null ? null : facebookException.getMessage();
            if (facebookException instanceof FacebookServiceException) {
                FacebookRequestError facebookRequestError = ((FacebookServiceException) facebookException).b;
                strValueOf = String.valueOf(facebookRequestError.c);
                message = facebookRequestError.toString();
            } else {
                strValueOf = null;
            }
            Parcelable.Creator<LoginClient.Result> creator4 = LoginClient.Result.CREATOR;
            resultA = d.a(loginClientE.h, null, message, strValueOf);
        }
        if (!bb20.c0(this.d)) {
            i(this.d);
        }
        loginClientE.e(resultA);
    }
}
