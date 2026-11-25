package defpackage;

import android.util.Log;
import ch.qos.logback.classic.spi.CallerData;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o4g {
    public final String a;
    public final HashMap b;
    public final HashMap c;

    public o4g(String str, byte b) {
        str.getClass();
        switch (b) {
            case 2:
                this.a = str;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 3:
                this.a = str;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.a = str;
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    public static String d(String str, HashMap map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String string = sb.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains(CallerData.NA)) {
            return d6e.B(str, CallerData.NA, string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return str.concat(string);
    }

    public mdg a() {
        mdg mdgVar = new mdg(this.a, (byte) 0);
        mdgVar.d().putAll(this.b);
        mdgVar.f().putAll(this.c);
        return mdgVar;
    }

    public kxr b() {
        kxr kxrVar = new kxr(this.a);
        kxrVar.d().putAll(this.b);
        kxrVar.f().putAll(this.c);
        return kxrVar;
    }

    public mdg c() {
        mdg mdgVar = new mdg(this.a, (byte) 3);
        mdgVar.d().putAll(this.b);
        mdgVar.f().putAll(this.c);
        return mdgVar;
    }

    public d5g e() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        ko40.g();
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            String strD = d(this.a, this.b);
            String strConcat = "GET Request URL: ".concat(strD);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strConcat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(strD).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            int i = bufferedReader.read(cArr);
                            if (i == -1) {
                                break;
                            }
                            sb.append(cArr, 0, i);
                        }
                        string = sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new d5g(responseCode, string);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public void f(String str, String str2) {
        this.c.put(str, str2);
    }

    public o4g(String str, HashMap map) {
        this.a = str;
        this.b = map;
        this.c = new HashMap();
    }
}
