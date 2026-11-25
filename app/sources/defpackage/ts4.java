package defpackage;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ts4 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ ts4(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale = null;
        switch (this.b) {
            case 0:
                String str = this.c;
                if (qp6.a.contains(us4.class)) {
                    return;
                }
                try {
                    Bundle bundle = new Bundle();
                    fc2 fc2VarL = k4q.L(y8c.a());
                    JSONArray jSONArray = new JSONArray();
                    String str2 = Build.MODEL;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONArray.put(str2);
                    if ((fc2VarL == null ? null : fc2VarL.a()) != null) {
                        jSONArray.put(fc2VarL.a());
                    } else {
                        jSONArray.put("");
                    }
                    jSONArray.put("0");
                    jSONArray.put(ln1.c0() ? "1" : "0");
                    try {
                        locale = y8c.a().getResources().getConfiguration().locale;
                        break;
                    } catch (Exception unused) {
                    }
                    if (locale == null) {
                        locale = Locale.getDefault();
                        locale.getClass();
                    }
                    jSONArray.put(locale.getLanguage() + '_' + ((Object) locale.getCountry()));
                    String string = jSONArray.toString();
                    string.getClass();
                    bundle.putString("device_session_id", us4.a());
                    bundle.putString("extinfo", string);
                    String str3 = e4f.j;
                    boolean z = true;
                    JSONObject jSONObject = new e4f(null, String.format(Locale.US, "%s/app_indexing_session", Arrays.copyOf(new Object[]{str}, 1)), bundle, v4g.POST, null).c().b;
                    AtomicBoolean atomicBoolean = us4.g;
                    if (jSONObject == null || !jSONObject.optBoolean("is_app_indexing_enabled", false)) {
                        z = false;
                    }
                    atomicBoolean.set(z);
                    if (atomicBoolean.get()) {
                        pk20 pk20Var = us4.d;
                        if (pk20Var != null) {
                            pk20Var.c();
                        }
                    } else {
                        us4.e = null;
                    }
                    us4.h = false;
                    return;
                } catch (Throwable th) {
                    qp6.a(us4.class, th);
                    return;
                }
            default:
                String str4 = this.c;
                if (qp6.a.contains(gt10.class)) {
                    return;
                }
                try {
                    str4.getClass();
                    if (!gt10.c.get()) {
                        gt10.a.b();
                    }
                    SharedPreferences sharedPreferences = gt10.b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("com.facebook.appevents.UserDataStore.internalUserData", str4).apply();
                        return;
                    } else {
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                } catch (Throwable th2) {
                    qp6.a(gt10.class, th2);
                    return;
                }
        }
    }
}
