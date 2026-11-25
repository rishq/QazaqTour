package defpackage;

import android.text.TextUtils;
import android.util.Log;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pq8 {
    public final /* synthetic */ byte a;
    public String b;

    public pq8(String str, ug5 ug5Var) {
        this.a = (byte) 0;
        this.b = str;
    }

    public static void a(o4g o4gVar, nvv nvvVar) {
        String str = nvvVar.a;
        if (str != null) {
            o4gVar.f("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        o4gVar.f("X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        o4gVar.f("X-CRASHLYTICS-API-CLIENT-VERSION", "19.2.1");
        o4gVar.f("Accept", HttpHeaders.Values.APPLICATION_JSON);
        o4gVar.f("X-CRASHLYTICS-DEVICE-MODEL", nvvVar.b);
        String str2 = nvvVar.c;
        if (str2 != null) {
            o4gVar.f("X-CRASHLYTICS-OS-BUILD-VERSION", str2);
        }
        String str3 = nvvVar.d;
        if (str3 != null) {
            o4gVar.f("X-CRASHLYTICS-OS-DISPLAY-VERSION", str3);
        }
        String str4 = nvvVar.e.c().a;
        if (str4 != null) {
            o4gVar.f("X-CRASHLYTICS-INSTALLATION-ID", str4);
        }
    }

    public static HashMap b(nvv nvvVar) {
        HashMap map = new HashMap();
        map.put("build_version", nvvVar.h);
        map.put("display_version", nvvVar.g);
        map.put("source", Integer.toString(nvvVar.i));
        String str = nvvVar.f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    public JSONObject c(d5g d5gVar) {
        String str = this.b;
        int iD = d5gVar.d();
        hct hctVar = hct.l;
        hctVar.C("Settings response code was: " + iD);
        if (iD != 200 && iD != 201 && iD != 202 && iD != 203) {
            String strG = coi.g("Settings request failed; (status: ", iD, ") from ", str);
            if (hctVar.k(6)) {
                Log.e("FirebaseCrashlytics", strG, null);
            }
            return null;
        }
        String strA = d5gVar.a();
        try {
            return new JSONObject(strA);
        } catch (Exception e) {
            hctVar.D("Failed to parse settings JSON from ".concat(str), e);
            hctVar.D("Settings response " + strA, null);
            return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return this.b;
            case 3:
            default:
                return super.toString();
            case 4:
                return u.o(new StringBuilder("<"), this.b, '>');
        }
    }

    public /* synthetic */ pq8(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    public /* synthetic */ pq8(byte b) {
        this.a = b;
    }
}
