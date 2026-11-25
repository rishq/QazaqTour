package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import co.datadome.sdk.DataDomeUtils;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ik30 {
    public static final HashMap d = new HashMap();
    public final SharedPreferences a;
    public volatile String b = "";
    public volatile String c = "";

    public ik30(Context context, String str) {
        this.a = context.getSharedPreferences("datadome_storage_" + str, 0);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        String strB = b(defaultSharedPreferences);
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        c(strB);
        SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
        editorEdit.remove("PREF_COOKIES");
        editorEdit.commit();
    }

    public static synchronized ik30 a(Context context, String str) {
        HashMap map;
        try {
            map = d;
            if (!map.containsKey(str)) {
                map.put(str, new ik30(context, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (ik30) map.get(str);
    }

    public static String b(SharedPreferences sharedPreferences) {
        try {
            return sharedPreferences.getString("PREF_COOKIES", "");
        } catch (ClassCastException unused) {
            try {
                Set<String> stringSet = sharedPreferences.getStringSet("PREF_COOKIES", null);
                if (stringSet == null) {
                    return "";
                }
                for (String str : stringSet) {
                    if (str.startsWith("datadome=")) {
                        return str;
                    }
                }
                return "";
            } catch (Exception unused2) {
                return "";
            }
        }
    }

    public final void c(String str) {
        if (DataDomeUtils.isValidCookie(str).booleanValue()) {
            String strA = ok30.a(str, b(this.a));
            if (!TextUtils.isEmpty(strA)) {
                this.b = strA;
                rj30.a("Store cookie: " + this.b);
            }
        }
        synchronized (this) {
            try {
                if (!this.b.equals(this.c)) {
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String d() {
        if (DataDomeUtils.isNullOrEmpty(this.b).booleanValue()) {
            String strA = ok30.a(b(this.a), null);
            if (TextUtils.isEmpty(strA)) {
                strA = "";
            }
            rj30.a("Retrieve cookie from disk: " + strA);
            this.b = strA;
        }
        rj30.a("Retrieve cookie: " + this.b);
        return this.b;
    }

    public final void e() {
        rj30.a("Store cookie on disk: " + this.b);
        this.a.edit().putString("PREF_COOKIES", this.b).apply();
        this.c = this.b;
    }
}
