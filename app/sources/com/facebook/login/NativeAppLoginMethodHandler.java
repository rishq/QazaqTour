package com.facebook.login;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import defpackage.aij;
import defpackage.bb20;
import defpackage.h1;
import defpackage.i7;
import defpackage.iz4;
import defpackage.y8c;
import defpackage.yj;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {
    public final i7 d;

    public NativeAppLoginMethodHandler(LoginClient loginClient) {
        this.c = loginClient;
        this.d = i7.FACEBOOK_APPLICATION_WEB;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final boolean j(int i, int i2, Intent intent) {
        String str;
        Object obj;
        LoginClient.Request request = e().h;
        if (intent == null) {
            Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
            n(new LoginClient.Result(request, c.CANCEL, null, "Operation canceled", null));
            return true;
        }
        String string = null;
        if (i2 == 0) {
            Bundle extras = intent.getExtras();
            String string2 = extras == null ? null : extras.getString("error");
            if (string2 != null) {
                str = string2;
            } else if (extras == null) {
                str = null;
            } else {
                string2 = extras.getString("error_type");
                str = string2;
            }
            String string3 = (extras == null || (obj = extras.get("error_code")) == null) ? null : obj.toString();
            if (!"CONNECTION_FAILURE".equals(string3)) {
                Parcelable.Creator<LoginClient.Result> creator2 = LoginClient.Result.CREATOR;
                n(new LoginClient.Result(request, c.CANCEL, null, str, null));
                return true;
            }
            String string4 = extras == null ? null : extras.getString("error_message");
            if (string4 != null) {
                string = string4;
            } else if (extras != null) {
                string = extras.getString("error_description");
            }
            Parcelable.Creator<LoginClient.Result> creator3 = LoginClient.Result.CREATOR;
            n(d.a(request, str, string, string3));
            return true;
        }
        if (i2 != -1) {
            Parcelable.Creator<LoginClient.Result> creator4 = LoginClient.Result.CREATOR;
            n(d.a(request, "Unexpected resultCode from authorization.", null, null));
            return true;
        }
        Bundle extras2 = intent.getExtras();
        if (extras2 == null) {
            Parcelable.Creator<LoginClient.Result> creator5 = LoginClient.Result.CREATOR;
            n(d.a(request, "Unexpected null from returned authorization data.", null, null));
            return true;
        }
        String string5 = extras2.getString("error");
        if (string5 == null) {
            string5 = extras2.getString("error_type");
        }
        Object obj2 = extras2.get("error_code");
        string = obj2 != null ? obj2.toString() : null;
        String string6 = extras2.getString("error_message");
        if (string6 == null) {
            string6 = extras2.getString("error_description");
        }
        String string7 = extras2.getString("e2e");
        if (!bb20.c0(string7)) {
            i(string7);
        }
        if (string5 != null || string != null || string6 != null || request == null) {
            p(request, string5, string6, string);
            return true;
        }
        if (!extras2.containsKey("code") || bb20.c0(extras2.getString("code"))) {
            s(request, extras2);
            return true;
        }
        y8c.c().execute(new h1(this, request, extras2, (byte) 25));
        return true;
    }

    public final void n(LoginClient.Result result) {
        if (result != null) {
            e().e(result);
        } else {
            e().l();
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public i7 getD() {
        return this.d;
    }

    public final void p(LoginClient.Request request, String str, String str2, String str3) {
        if (str != null && str.equals("logged_out")) {
            CustomTabLoginMethodHandler.j = true;
            n(null);
        } else if (CollectionsKt.O(str, iz4.j("service_disabled", "AndroidAuthKillSwitchException"))) {
            n(null);
        } else if (CollectionsKt.O(str, iz4.j("access_denied", "OAuthAccessDeniedException"))) {
            Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
            n(new LoginClient.Result(request, c.CANCEL, null, null, null));
        } else {
            Parcelable.Creator<LoginClient.Result> creator2 = LoginClient.Result.CREATOR;
            n(d.a(request, str, str2, str3));
        }
    }

    public final void s(LoginClient.Request request, Bundle bundle) {
        LoginClient.Request request2;
        try {
            AccessToken accessTokenU = aij.u(request.c, bundle, getD(), request.e);
            AuthenticationToken authenticationTokenV = aij.v(bundle, request.p);
            Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
            request2 = request;
            try {
                n(new LoginClient.Result(request2, c.SUCCESS, accessTokenU, authenticationTokenV, null, null));
            } catch (FacebookException e) {
                e = e;
                FacebookException facebookException = e;
                Parcelable.Creator<LoginClient.Result> creator2 = LoginClient.Result.CREATOR;
                n(d.a(request2, null, facebookException.getMessage(), null));
            }
        } catch (FacebookException e2) {
            e = e2;
            request2 = request;
        }
    }

    public final boolean t(Intent intent) {
        if (intent == null) {
            return false;
        }
        List<ResolveInfo> listQueryIntentActivities = y8c.a().getPackageManager().queryIntentActivities(intent, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        listQueryIntentActivities.getClass();
        if (listQueryIntentActivities.isEmpty()) {
            return false;
        }
        LoginFragment loginFragment = e().d;
        Unit unit = null;
        if (loginFragment == null) {
            loginFragment = null;
        }
        if (loginFragment != null) {
            yj yjVar = loginFragment.e;
            if (yjVar == null) {
                Intrinsics.l("launcher");
                throw null;
            }
            yjVar.a(intent, null);
            unit = Unit.a;
        }
        return unit != null;
    }

    public NativeAppLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.d = i7.FACEBOOK_APPLICATION_WEB;
    }
}
