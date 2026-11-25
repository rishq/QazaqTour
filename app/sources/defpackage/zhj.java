package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.FacebookAuthorizationException;
import com.facebook.FacebookException;
import com.facebook.Profile;
import com.facebook.login.LoginClient;
import com.facebook.login.c;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zhj {
    public static final pw5 e = new pw5();
    public static final Set f = w52.a0(new String[]{"ads_management", "create_event", "rsvp_event"});
    public static volatile zhj g;
    public final SharedPreferences c;
    public final rhj a = rhj.NATIVE_WITH_FALLBACK;
    public final dl8 b = dl8.FRIENDS;
    public final eij d = eij.FACEBOOK;

    static {
        zhj.class.toString().getClass();
    }

    public zhj() {
        roy.m();
        SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.loginManager", 0);
        sharedPreferences.getClass();
        this.c = sharedPreferences;
        if (!y8c.l || wv7.v() == null) {
            return;
        }
        ew7.a(y8c.a(), "com.android.chrome", new vv7());
        Context contextA = y8c.a();
        String packageName = y8c.a().getPackageName();
        if (packageName == null) {
            return;
        }
        Context applicationContext = contextA.getApplicationContext();
        try {
            ew7.a(applicationContext, packageName, new yv7(applicationContext));
        } catch (SecurityException unused) {
        }
    }

    public static void a(Activity activity, c cVar, Map map, FacebookException facebookException, boolean z, LoginClient.Request request) {
        vhj vhjVarH = e0t.l.H(activity);
        if (request == null) {
            ScheduledExecutorService scheduledExecutorService = vhj.d;
            if (qp6.a.contains(vhj.class)) {
                return;
            }
            try {
                vhjVarH.b("fb_mobile_login_complete", "");
                return;
            } catch (Throwable th) {
                qp6.a(vhj.class, th);
                return;
            }
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z ? "1" : "0");
        String str = request.f;
        String str2 = request.n ? "foa_mobile_login_complete" : "fb_mobile_login_complete";
        ScheduledExecutorService scheduledExecutorService2 = vhj.d;
        if (qp6.a.contains(vhjVarH)) {
            return;
        }
        try {
            Bundle bundleD = uhj.D(str);
            if (cVar != null) {
                bundleD.putString("2_result", cVar.getLoggingValue());
            }
            if ((facebookException == null ? null : facebookException.getMessage()) != null) {
                bundleD.putString("5_error_message", facebookException.getMessage());
            }
            JSONObject jSONObject = map2.isEmpty() ? null : new JSONObject(map2);
            if (map != null) {
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        String str3 = (String) entry.getKey();
                        String str4 = (String) entry.getValue();
                        if (str3 != null) {
                            jSONObject.put(str3, str4);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
            if (jSONObject != null) {
                bundleD.putString("6_extras", jSONObject.toString());
            }
            vhjVarH.b.C(bundleD, str2);
            if (cVar != c.SUCCESS || qp6.a.contains(vhjVarH)) {
                return;
            }
            try {
                vhj.d.schedule(new c9i(vhjVarH, uhj.D(str), (byte) 3), 5L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                qp6.a(vhjVarH, th2);
            }
        } catch (Throwable th3) {
            qp6.a(vhjVarH, th3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(int i, Intent intent, z340 z340Var) {
        c cVar;
        boolean z;
        FacebookException facebookException;
        AccessToken accessToken;
        AuthenticationToken authenticationToken;
        Map map;
        LoginClient.Request request;
        bij bijVar;
        AccessToken accessToken2;
        boolean z2;
        Object obj;
        jy9 jy9Var = g7.g;
        c cVar2 = c.ERROR;
        if (intent != null) {
            intent.setExtrasClassLoader(LoginClient.Result.class.getClassLoader());
            LoginClient.Result result = (LoginClient.Result) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (result != null) {
                LoginClient.Request request2 = result.g;
                c cVar3 = result.b;
                if (i != -1) {
                    if (i != 0) {
                        facebookException = null;
                        accessToken2 = null;
                        obj = accessToken2;
                        z2 = false;
                    } else {
                        z2 = true;
                        facebookException = null;
                        accessToken2 = null;
                        obj = null;
                    }
                } else if (cVar3 == c.SUCCESS) {
                    AccessToken accessToken3 = result.c;
                    z2 = false;
                    obj = result.d;
                    accessToken2 = accessToken3;
                    facebookException = null;
                } else {
                    facebookException = new FacebookAuthorizationException(result.e);
                    accessToken2 = null;
                    obj = accessToken2;
                    z2 = false;
                }
                request = request2;
                authenticationToken = obj;
                z = z2;
                map = result.h;
                accessToken = accessToken2;
                cVar = cVar3;
            } else {
                cVar = cVar2;
                facebookException = null;
                accessToken = null;
                authenticationToken = 0;
                map = null;
                request = null;
                z = false;
            }
        } else if (i == 0) {
            cVar = c.CANCEL;
            z = true;
            facebookException = null;
            accessToken = null;
            authenticationToken = 0;
            map = null;
            request = null;
        } else {
            cVar = cVar2;
            facebookException = null;
            accessToken = null;
            authenticationToken = 0;
            map = null;
            request = null;
            z = false;
        }
        if (facebookException == null && accessToken == null && !z) {
            facebookException = new FacebookException("Unexpected call to LoginManager.onActivityResult");
        }
        FacebookException facebookException2 = facebookException;
        a(null, cVar, map, facebookException2, true, request);
        if (accessToken != null) {
            Date date = AccessToken.m;
            jy9Var.I().u(accessToken, true);
            Parcelable.Creator<Profile> creator = Profile.CREATOR;
            rzi.I();
        }
        if (authenticationToken != 0) {
            Parcelable.Creator<AuthenticationToken> creator2 = AuthenticationToken.CREATOR;
            tb20.L(authenticationToken);
        }
        if (z340Var != null) {
            q7c q7cVar = (q7c) z340Var.c;
            t8c t8cVar = (t8c) q7cVar.d;
            if (accessToken == null || request == null) {
                bijVar = null;
            } else {
                Set set = request.c;
                LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(CollectionsKt.S(accessToken.c));
                if (request.g) {
                    linkedHashSetP0.retainAll(set);
                }
                LinkedHashSet linkedHashSetP1 = CollectionsKt.P0(CollectionsKt.S(set));
                linkedHashSetP1.removeAll(linkedHashSetP0);
                bijVar = new bij(accessToken, authenticationToken, linkedHashSetP0, linkedHashSetP1);
            }
            if (z || (bijVar != null && bijVar.c.isEmpty())) {
                if (q7cVar.a) {
                    t8cVar.P3();
                    return;
                } else {
                    t8cVar.K();
                    return;
                }
            }
            if (facebookException2 == null) {
                if (accessToken == null || bijVar == null) {
                    return;
                }
                SharedPreferences.Editor editorEdit = this.c.edit();
                editorEdit.putBoolean("express_login_allowed", true);
                editorEdit.apply();
                AccessToken accessToken4 = bijVar.a;
                if (accessToken4.c.containsAll((Set) q7cVar.e)) {
                    t8cVar.k2(accessToken4, (Boolean) q7cVar.f);
                    return;
                } else if (!q7cVar.a) {
                    t8cVar.K();
                    return;
                } else {
                    q7cVar.a = false;
                    q7cVar.c();
                    return;
                }
            }
            if (!q7cVar.b || !StringsKt.L(facebookException2.toString(), "errorCode: 190", false)) {
                t8cVar.o1(facebookException2);
                return;
            }
            y.c("FacebookAuthenticationAttempt", "Facebook ErrorCode:190.  Retrying.", true);
            q7cVar.b = false;
            zhj zhjVarM = e.m();
            Date date2 = AccessToken.m;
            jy9Var.I().u(null, true);
            Parcelable.Creator<AuthenticationToken> creator3 = AuthenticationToken.CREATOR;
            tb20.L(null);
            Parcelable.Creator<Profile> creator4 = Profile.CREATOR;
            rt60.k.l().H(null, true);
            SharedPreferences.Editor editorEdit2 = zhjVarM.c.edit();
            editorEdit2.putBoolean("express_login_allowed", false);
            editorEdit2.apply();
            q7cVar.c();
        }
    }
}
