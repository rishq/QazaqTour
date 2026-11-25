package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookException;
import defpackage.aij;
import defpackage.e30;
import defpackage.i7;
import defpackage.ixe;
import defpackage.vwh;
import defpackage.y8c;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/GetTokenLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new a();
    public ixe d;
    public final String e;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/GetTokenLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/GetTokenLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<GetTokenLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        public final GetTokenLoginMethodHandler createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new GetTokenLoginMethodHandler(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final GetTokenLoginMethodHandler[] newArray(int i) {
            return new GetTokenLoginMethodHandler[i];
        }
    }

    public GetTokenLoginMethodHandler(LoginClient loginClient) {
        this.c = loginClient;
        this.e = "get_token";
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void b() {
        ixe ixeVar = this.d;
        if (ixeVar == null) {
            return;
        }
        ixeVar.e = false;
        ixeVar.d = null;
        this.d = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getE() {
        return this.e;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int m(LoginClient.Request request) {
        request.getClass();
        Context contextG = e().g();
        if (contextG == null) {
            contextG = y8c.a();
        }
        ixe ixeVar = new ixe(contextG, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM, 65537, 20121101, request.e, request.p);
        this.d = ixeVar;
        if (Boolean.valueOf(ixeVar.c()).equals(Boolean.FALSE)) {
            return 0;
        }
        vwh vwhVar = e().f;
        if (vwhVar != null) {
            View view = ((LoginFragment) vwhVar.c).f;
            if (view == null) {
                Intrinsics.l("progressBar");
                throw null;
            }
            view.setVisibility(0);
        }
        e30 e30Var = new e30((Object) this, (Object) request, (byte) 25);
        ixe ixeVar2 = this.d;
        if (ixeVar2 == null) {
            return 1;
        }
        ixeVar2.d = e30Var;
        return 1;
    }

    public final void n(LoginClient.Request request, Bundle bundle) {
        LoginClient.Result resultA;
        AuthenticationToken authenticationToken;
        request.getClass();
        bundle.getClass();
        try {
            AccessToken accessTokenT = aij.t(bundle, i7.FACEBOOK_APPLICATION_SERVICE, request.e);
            String str = request.p;
            String string = bundle.getString("com.facebook.platform.extra.ID_TOKEN");
            if (string == null || string.length() == 0 || str == null || str.length() == 0) {
                authenticationToken = null;
            } else {
                try {
                    authenticationToken = new AuthenticationToken(string, str);
                } catch (Exception e) {
                    throw new FacebookException(e.getMessage());
                }
            }
            Parcelable.Creator<LoginClient.Result> creator = LoginClient.Result.CREATOR;
            resultA = new LoginClient.Result(request, c.SUCCESS, accessTokenT, authenticationToken, null, null);
        } catch (FacebookException e2) {
            Parcelable.Creator<LoginClient.Result> creator2 = LoginClient.Result.CREATOR;
            resultA = d.a(e().h, null, e2.getMessage(), null);
        }
        e().e(resultA);
    }

    public GetTokenLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.e = "get_token";
    }
}
