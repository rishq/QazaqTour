package com.facebook.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.CustomTabMainActivity;
import defpackage.api;
import defpackage.bb20;
import defpackage.cs4;
import defpackage.dl8;
import defpackage.eij;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lr6;
import defpackage.qp6;
import defpackage.rhj;
import defpackage.roy;
import defpackage.rr4;
import defpackage.uhj;
import defpackage.vhj;
import defpackage.vwh;
import defpackage.y8c;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/login/LoginClient;", "Landroid/os/Parcelable;", "vwh", "thj", "api", "Request", "Result", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public class LoginClient implements Parcelable {
    public static final Parcelable.Creator<LoginClient> CREATOR = new a();
    public LoginMethodHandler[] b;
    public int c;
    public LoginFragment d;
    public api e;
    public vwh f;
    public boolean g;
    public Request h;
    public Map i;
    public LinkedHashMap j;
    public vhj k;
    public int l;
    public int m;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/LoginClient$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/LoginClient;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<LoginClient> {
        @Override // android.os.Parcelable.Creator
        public final LoginClient createFromParcel(Parcel parcel) {
            parcel.getClass();
            LoginClient loginClient = new LoginClient();
            loginClient.c = -1;
            Parcelable[] parcelableArray = parcel.readParcelableArray(LoginMethodHandler.class.getClassLoader());
            if (parcelableArray == null) {
                parcelableArray = new Parcelable[0];
            }
            ArrayList arrayList = new ArrayList();
            int length = parcelableArray.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                Parcelable parcelable = parcelableArray[i];
                LoginMethodHandler loginMethodHandler = parcelable instanceof LoginMethodHandler ? (LoginMethodHandler) parcelable : null;
                if (loginMethodHandler != null) {
                    loginMethodHandler.c = loginClient;
                }
                if (loginMethodHandler != null) {
                    arrayList.add(loginMethodHandler);
                }
                i++;
            }
            Object[] array = arrayList.toArray(new LoginMethodHandler[0]);
            if (array == null) {
                k530.j("null cannot be cast to non-null type kotlin.Array<T>");
                return null;
            }
            loginClient.b = (LoginMethodHandler[]) array;
            loginClient.c = parcel.readInt();
            loginClient.h = (Request) parcel.readParcelable(Request.class.getClassLoader());
            HashMap mapT0 = bb20.t0(parcel);
            loginClient.i = mapT0 == null ? null : new LinkedHashMap(mapT0);
            HashMap mapT1 = bb20.t0(parcel);
            loginClient.j = mapT1 != null ? new LinkedHashMap(mapT1) : null;
            return loginClient;
        }

        @Override // android.os.Parcelable.Creator
        public final LoginClient[] newArray(int i) {
            return new LoginClient[i];
        }
    }

    public final void a(String str, String str2, boolean z) {
        Map map = this.i;
        if (map == null) {
            map = new HashMap();
        }
        if (this.i == null) {
            this.i = map;
        }
        if (map.containsKey(str) && z) {
            str2 = map.get(str) + ',' + str2;
        }
        map.put(str, str2);
    }

    public final boolean b() {
        if (this.g) {
            return true;
        }
        q qVarG = g();
        if ((qVarG == null ? -1 : qVarG.checkCallingOrSelfPermission("android.permission.INTERNET")) == 0) {
            this.g = true;
            return true;
        }
        q qVarG2 = g();
        String string = qVarG2 == null ? null : qVarG2.getString(R.string.com_facebook_internet_permission_error_title);
        String string2 = qVarG2 == null ? null : qVarG2.getString(R.string.com_facebook_internet_permission_error_message);
        Parcelable.Creator<Result> creator = Result.CREATOR;
        c(d.a(this.h, string, string2, null));
        return false;
    }

    public final void c(Result result) {
        LoginClient loginClient;
        result.getClass();
        c cVar = result.b;
        LoginMethodHandler loginMethodHandlerH = h();
        if (loginMethodHandlerH != null) {
            loginClient = this;
            loginClient.j(loginMethodHandlerH.getG(), cVar.getLoggingValue(), result.e, result.f, loginMethodHandlerH.b);
        } else {
            loginClient = this;
        }
        Map map = loginClient.i;
        if (map != null) {
            result.h = map;
        }
        LinkedHashMap linkedHashMap = loginClient.j;
        if (linkedHashMap != null) {
            result.i = linkedHashMap;
        }
        loginClient.b = null;
        loginClient.c = -1;
        loginClient.h = null;
        loginClient.i = null;
        loginClient.l = 0;
        loginClient.m = 0;
        api apiVar = loginClient.e;
        if (apiVar == null) {
            return;
        }
        LoginFragment loginFragment = (LoginFragment) apiVar.c;
        loginFragment.c = null;
        int i = cVar == c.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", result);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        q activity = loginFragment.getActivity();
        if (!loginFragment.isAdded() || activity == null) {
            return;
        }
        activity.setResult(i, intent);
        activity.finish();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035 A[Catch: Exception -> 0x0032, TryCatch #0 {Exception -> 0x0032, blocks: (B:9:0x0018, B:11:0x0022, B:15:0x003f, B:14:0x0035), top: B:23:0x0018 }] */
    public final void e(Result result) {
        Result result2;
        result.getClass();
        AccessToken accessToken = result.c;
        if (accessToken != null) {
            Date date = AccessToken.m;
            if (hzg.A()) {
                if (accessToken == null) {
                    lr6.k("Can't validate without a token");
                    return;
                }
                AccessToken accessTokenW = hzg.w();
                if (accessTokenW != null) {
                    try {
                        if (Intrinsics.f(accessTokenW.j, accessToken.j)) {
                            Parcelable.Creator<Result> creator = Result.CREATOR;
                            result2 = new Result(this.h, c.SUCCESS, accessToken, result.d, null, null);
                        } else {
                            Parcelable.Creator<Result> creator2 = Result.CREATOR;
                            result2 = d.a(this.h, "User logged in as different Facebook user.", null, null);
                        }
                    } catch (Exception e) {
                        Parcelable.Creator<Result> creator3 = Result.CREATOR;
                        c(d.a(this.h, "Caught exception", e.getMessage(), null));
                        return;
                    }
                } else {
                    Parcelable.Creator<Result> creator4 = Result.CREATOR;
                    result2 = d.a(this.h, "User logged in as different Facebook user.", null, null);
                }
                c(result2);
                return;
            }
        }
        c(result);
    }

    public final q g() {
        LoginFragment loginFragment = this.d;
        if (loginFragment == null) {
            return null;
        }
        return loginFragment.getActivity();
    }

    public final LoginMethodHandler h() {
        LoginMethodHandler[] loginMethodHandlerArr;
        int i = this.c;
        if (i < 0 || (loginMethodHandlerArr = this.b) == null) {
            return null;
        }
        return loginMethodHandlerArr[i];
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0024  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0034  */
    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    public final vhj i() {
        Context contextG;
        Request request;
        String strB;
        String str;
        vhj vhjVar = this.k;
        if (vhjVar != null) {
            if (qp6.a.contains(vhjVar)) {
                str = null;
            } else {
                try {
                    str = vhjVar.a;
                } catch (Throwable th) {
                    qp6.a(vhjVar, th);
                    str = null;
                }
            }
            Request request2 = this.h;
            if (!Intrinsics.f(str, request2 != null ? request2.e : null)) {
                contextG = g();
                if (contextG == null) {
                    contextG = y8c.a();
                }
                request = this.h;
                if (request == null) {
                    strB = y8c.b();
                } else {
                    strB = request.e;
                }
                vhjVar = new vhj(contextG, strB);
                this.k = vhjVar;
            }
        } else {
            contextG = g();
            if (contextG == null) {
                contextG = y8c.a();
            }
            request = this.h;
            if (request == null) {
                strB = y8c.b();
            } else {
                strB = request.e;
            }
            vhjVar = new vhj(contextG, strB);
            this.k = vhjVar;
        }
        return vhjVar;
    }

    public final void j(String str, String str2, String str3, String str4, Map map) {
        Request request = this.h;
        if (request == null) {
            i().b("fb_mobile_login_method_complete", str);
            return;
        }
        vhj vhjVarI = i();
        String str5 = request.f;
        String str6 = request.n ? "foa_mobile_login_method_complete" : "fb_mobile_login_method_complete";
        if (qp6.a.contains(vhjVarI)) {
            return;
        }
        try {
            ScheduledExecutorService scheduledExecutorService = vhj.d;
            Bundle bundleD = uhj.D(str5);
            if (str2 != null) {
                bundleD.putString("2_result", str2);
            }
            if (str3 != null) {
                bundleD.putString("5_error_message", str3);
            }
            if (str4 != null) {
                bundleD.putString("4_error_code", str4);
            }
            if (map != null && !map.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getKey()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                bundleD.putString("6_extras", new JSONObject(linkedHashMap).toString());
            }
            bundleD.putString("3_method", str);
            vhjVarI.b.C(bundleD, str6);
        } catch (Throwable th) {
            qp6.a(vhjVarI, th);
        }
    }

    public final void k(int i, int i2, Intent intent) {
        this.l++;
        if (this.h != null) {
            if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.j, false)) {
                l();
                return;
            }
            LoginMethodHandler loginMethodHandlerH = h();
            if (loginMethodHandlerH != null) {
                if ((loginMethodHandlerH instanceof KatanaProxyLoginMethodHandler) && intent == null && this.l < this.m) {
                    return;
                }
                loginMethodHandlerH.j(i, i2, intent);
            }
        }
    }

    public final void l() {
        LoginClient loginClient;
        LoginMethodHandler loginMethodHandlerH = h();
        if (loginMethodHandlerH != null) {
            loginClient = this;
            loginClient.j(loginMethodHandlerH.getG(), "skipped", null, null, loginMethodHandlerH.b);
        } else {
            loginClient = this;
        }
        LoginMethodHandler[] loginMethodHandlerArr = loginClient.b;
        while (loginMethodHandlerArr != null) {
            int i = loginClient.c;
            if (i >= loginMethodHandlerArr.length - 1) {
                break;
            }
            loginClient.c = i + 1;
            LoginMethodHandler loginMethodHandlerH2 = loginClient.h();
            if (loginMethodHandlerH2 != null) {
                if (!(loginMethodHandlerH2 instanceof WebViewLoginMethodHandler) || loginClient.b()) {
                    Request request = loginClient.h;
                    if (request == null) {
                        continue;
                    } else {
                        String str = request.f;
                        int iM = loginMethodHandlerH2.m(request);
                        loginClient.l = 0;
                        if (iM > 0) {
                            vhj vhjVarI = loginClient.i();
                            String g = loginMethodHandlerH2.getG();
                            String str2 = request.n ? "foa_mobile_login_method_start" : "fb_mobile_login_method_start";
                            if (!qp6.a.contains(vhjVarI)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService = vhj.d;
                                    Bundle bundleD = uhj.D(str);
                                    bundleD.putString("3_method", g);
                                    vhjVarI.b.C(bundleD, str2);
                                } catch (Throwable th) {
                                    qp6.a(vhjVarI, th);
                                }
                            }
                            loginClient.m = iM;
                        } else {
                            vhj vhjVarI2 = loginClient.i();
                            String g2 = loginMethodHandlerH2.getG();
                            String str3 = request.n ? "foa_mobile_login_method_not_tried" : "fb_mobile_login_method_not_tried";
                            if (!qp6.a.contains(vhjVarI2)) {
                                try {
                                    ScheduledExecutorService scheduledExecutorService2 = vhj.d;
                                    Bundle bundleD2 = uhj.D(str);
                                    bundleD2.putString("3_method", g2);
                                    vhjVarI2.b.C(bundleD2, str3);
                                } catch (Throwable th2) {
                                    qp6.a(vhjVarI2, th2);
                                }
                            }
                            loginClient.a("not_tried", loginMethodHandlerH2.getG(), true);
                        }
                        if (iM > 0) {
                            return;
                        }
                    }
                } else {
                    loginClient.a("no_internet_permission", "1", false);
                }
            }
        }
        Request request2 = loginClient.h;
        if (request2 != null) {
            Parcelable.Creator<Result> creator = Result.CREATOR;
            loginClient.c(d.a(request2, "Login attempt failed.", null, null));
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeParcelableArray(this.b, i);
        parcel.writeInt(this.c);
        parcel.writeParcelable(this.h, i);
        bb20.Q0(parcel, this.i);
        bb20.Q0(parcel, this.j);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/login/LoginClient$Result;", "Landroid/os/Parcelable;", "com/facebook/login/c", "com/facebook/login/d", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Result implements Parcelable {
        public static final Parcelable.Creator<Result> CREATOR = new a();
        public final c b;
        public final AccessToken c;
        public final AuthenticationToken d;
        public final String e;
        public final String f;
        public final Request g;
        public Map h;
        public HashMap i;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/LoginClient$Result$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/LoginClient$Result;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<Result> {
            @Override // android.os.Parcelable.Creator
            public final Result createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Result(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Result[] newArray(int i) {
                return new Result[i];
            }
        }

        public Result(Parcel parcel) {
            String string = parcel.readString();
            this.b = c.valueOf(string == null ? "error" : string);
            this.c = (AccessToken) parcel.readParcelable(AccessToken.class.getClassLoader());
            this.d = (AuthenticationToken) parcel.readParcelable(AuthenticationToken.class.getClassLoader());
            this.e = parcel.readString();
            this.f = parcel.readString();
            this.g = (Request) parcel.readParcelable(Request.class.getClassLoader());
            this.h = bb20.t0(parcel);
            this.i = bb20.t0(parcel);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b.name());
            parcel.writeParcelable(this.c, i);
            parcel.writeParcelable(this.d, i);
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeParcelable(this.g, i);
            bb20.Q0(parcel, this.h);
            bb20.Q0(parcel, this.i);
        }

        public Result(Request request, c cVar, AccessToken accessToken, AuthenticationToken authenticationToken, String str, String str2) {
            cVar.getClass();
            this.g = request;
            this.c = accessToken;
            this.d = authenticationToken;
            this.e = str;
            this.b = cVar;
            this.f = str2;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public Result(Request request, c cVar, AccessToken accessToken, String str, String str2) {
            this(request, cVar, accessToken, null, str, str2);
            cVar.getClass();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/LoginClient$Request;", "Landroid/os/Parcelable;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Request implements Parcelable {
        public static final Parcelable.Creator<Request> CREATOR = new a();
        public final rhj b;
        public Set c;
        public final dl8 d;
        public final String e;
        public final String f;
        public boolean g;
        public final String h;
        public final String i;
        public final String j;
        public String k;
        public boolean l;
        public final eij m;
        public boolean n;
        public boolean o;
        public final String p;
        public final String q;
        public final String r;
        public final cs4 s;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"com/facebook/login/LoginClient$Request$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/LoginClient$Request;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
        public static final class a implements Parcelable.Creator<Request> {
            @Override // android.os.Parcelable.Creator
            public final Request createFromParcel(Parcel parcel) {
                parcel.getClass();
                return new Request(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final Request[] newArray(int i) {
                return new Request[i];
            }
        }

        public Request(Parcel parcel) {
            String string = parcel.readString();
            roy.k(string, "loginBehavior");
            this.b = rhj.valueOf(string);
            ArrayList arrayList = new ArrayList();
            parcel.readStringList(arrayList);
            this.c = new HashSet(arrayList);
            String string2 = parcel.readString();
            this.d = string2 != null ? dl8.valueOf(string2) : dl8.NONE;
            String string3 = parcel.readString();
            roy.k(string3, "applicationId");
            this.e = string3;
            String string4 = parcel.readString();
            roy.k(string4, "authId");
            this.f = string4;
            this.g = parcel.readByte() != 0;
            this.h = parcel.readString();
            String string5 = parcel.readString();
            roy.k(string5, "authType");
            this.i = string5;
            this.j = parcel.readString();
            this.k = parcel.readString();
            this.l = parcel.readByte() != 0;
            String string6 = parcel.readString();
            this.m = string6 != null ? eij.valueOf(string6) : eij.FACEBOOK;
            this.n = parcel.readByte() != 0;
            this.o = parcel.readByte() != 0;
            String string7 = parcel.readString();
            roy.k(string7, "nonce");
            this.p = string7;
            this.q = parcel.readString();
            this.r = parcel.readString();
            String string8 = parcel.readString();
            this.s = string8 == null ? null : cs4.valueOf(string8);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeString(this.b.name());
            parcel.writeStringList(new ArrayList(this.c));
            parcel.writeString(this.d.name());
            parcel.writeString(this.e);
            parcel.writeString(this.f);
            parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            parcel.writeString(this.h);
            parcel.writeString(this.i);
            parcel.writeString(this.j);
            parcel.writeString(this.k);
            parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
            parcel.writeString(this.m.name());
            parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
            parcel.writeString(this.p);
            parcel.writeString(this.q);
            parcel.writeString(this.r);
            cs4 cs4Var = this.s;
            parcel.writeString(cs4Var == null ? null : cs4Var.name());
        }

        public Request(rhj rhjVar, Set set, dl8 dl8Var, String str, String str2, eij eijVar, String str3, String str4, String str5, cs4 cs4Var) {
            rhjVar.getClass();
            dl8Var.getClass();
            str2.getClass();
            this.b = rhjVar;
            this.c = set == null ? new HashSet() : set;
            this.d = dl8Var;
            this.i = "rerequest";
            this.e = str;
            this.f = str2;
            this.m = eijVar == null ? eij.FACEBOOK : eijVar;
            if (str3.length() == 0) {
                this.p = rr4.f();
            } else {
                this.p = str3;
            }
            this.q = str4;
            this.r = str5;
            this.s = cs4Var;
        }
    }
}
