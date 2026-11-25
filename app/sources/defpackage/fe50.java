package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzduh;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fe50 implements or50, sf50 {
    public final Context b;
    public final String c;

    public /* synthetic */ fe50(Context context, String str) {
        this.b = context;
        this.c = str;
    }

    @Override // defpackage.or50
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ee50 a(de50 de50Var) {
        HttpURLConnection httpURLConnection;
        InputStreamReader inputStreamReader;
        BufferedOutputStream bufferedOutputStream;
        fe50 fe50Var = this;
        String str = fe50Var.c;
        String str2 = de50Var.a;
        int i = de50Var.b;
        HashMap map = de50Var.c;
        byte[] bArr = de50Var.d;
        String str3 = de50Var.e;
        g470.A.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            ee50 ee50Var = new ee50();
            ee50Var.a = 0;
            ee50Var.b = new HashMap();
            ee50Var.c = "";
            ee50Var.d = -1L;
            zvz.V("SDK version: " + str);
            zvz.R("AdRequestServiceImpl: Sending request: " + str2);
            URL url = new URL(str2);
            HashMap map2 = new HashMap();
            int i2 = 0;
            while (true) {
                httpURLConnection = (HttpURLConnection) url.openConnection();
                try {
                    try {
                        g470.A.c.z(fe50Var.b, str, httpURLConnection, i);
                        for (Iterator it = map.entrySet().iterator(); it.hasNext(); it = it) {
                            Map.Entry entry = (Map.Entry) it.next();
                            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                        }
                        if (!TextUtils.isEmpty(str3)) {
                            httpURLConnection.setRequestProperty("Content-Type", str3);
                        }
                        mt60 mt60Var = new mt60();
                        try {
                            mt60Var.a(httpURLConnection, bArr);
                        } catch (Throwable th) {
                            zvz.U("Network request logging failed.", th);
                            g470.A.g.g("HttpRequestFunction.logAdRequest", th);
                        }
                        int length = bArr.length;
                        int i3 = 1;
                        if (length > 0) {
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setFixedLengthStreamingMode(length);
                            try {
                                bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                                try {
                                    bufferedOutputStream.write(bArr);
                                    kf60.w(bufferedOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    kf60.w(bufferedOutputStream);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedOutputStream = null;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        Iterator<Map.Entry<String, List<String>>> it2 = httpURLConnection.getHeaderFields().entrySet().iterator();
                        while (it2.hasNext()) {
                            Map.Entry<String, List<String>> next = it2.next();
                            int i4 = i3;
                            String key = next.getKey();
                            Iterator<Map.Entry<String, List<String>>> it3 = it2;
                            List<String> value = next.getValue();
                            if (map2.containsKey(key)) {
                                ((List) map2.get(key)).addAll(value);
                            } else {
                                map2.put(key, new ArrayList(value));
                                i = i;
                            }
                            it2 = it3;
                            i3 = i4;
                        }
                        int i5 = i3;
                        int i6 = i;
                        mt60Var.b(httpURLConnection, responseCode);
                        ee50Var.a = responseCode;
                        ee50Var.b = map2;
                        ee50Var.c = "";
                        if (responseCode >= 200 && responseCode < 300) {
                            try {
                                inputStreamReader = new InputStreamReader(httpURLConnection.getInputStream());
                                try {
                                    m170 m170Var = g470.A.c;
                                    StringBuilder sb = new StringBuilder(8192);
                                    char[] cArr = new char[2048];
                                    while (true) {
                                        int i7 = inputStreamReader.read(cArr);
                                        if (i7 == -1) {
                                            break;
                                        }
                                        sb.append(cArr, 0, i7);
                                    }
                                    String string = sb.toString();
                                    kf60.w(inputStreamReader);
                                    if (mt60.c()) {
                                        mt60Var.d("onNetworkResponseBody", new yg20(string.getBytes(), (byte) 21));
                                    }
                                    ee50Var.c = string;
                                    if (TextUtils.isEmpty(string)) {
                                        if (!((Boolean) qb40.d.c.a(xa40.k5)).booleanValue()) {
                                            throw new zzduh(3);
                                        }
                                    }
                                    g470.A.getClass();
                                    ee50Var.d = SystemClock.elapsedRealtime() - jElapsedRealtime;
                                    break;
                                } catch (Throwable th4) {
                                    th = th4;
                                    kf60.w(inputStreamReader);
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                inputStreamReader = null;
                            }
                        } else {
                            if (responseCode < 300 || responseCode >= 400) {
                                zvz.W("Received error HTTP response code: " + responseCode);
                                throw new zzduh(1, "Received error HTTP response code: " + responseCode);
                            }
                            String headerField = httpURLConnection.getHeaderField(HttpHeaders.Names.LOCATION);
                            if (TextUtils.isEmpty(headerField)) {
                                zvz.W("No location header to follow redirect.");
                                throw new zzduh(1, "No location header to follow redirect");
                            }
                            qa40 qa40Var = xa40.y7;
                            qb40 qb40Var = qb40.d;
                            if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                try {
                                    url = new URI(headerField).toURL();
                                } catch (URISyntaxException e) {
                                    throw new zzduh(e.getMessage(), e);
                                }
                            } else {
                                url = new URL(headerField);
                            }
                            i2++;
                            if (i2 > ((Integer) qb40Var.c.a(xa40.T4)).intValue()) {
                                zvz.W("Too many redirects.");
                                throw new zzduh(i5, "Too many redirects");
                            }
                            httpURLConnection.disconnect();
                            fe50Var = this;
                            str = str;
                            i = i6;
                        }
                    } catch (zzduh e2) {
                        if (!((Boolean) qb40.d.c.a(xa40.W7)).booleanValue()) {
                            throw e2;
                        }
                        g470.A.getClass();
                        ee50Var.d = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    }
                } catch (Throwable th6) {
                    httpURLConnection.disconnect();
                    throw th6;
                }
            }
            httpURLConnection.disconnect();
            return ee50Var;
        } catch (IOException e3) {
            String strConcat = "Error while connecting to ad server: ".concat(String.valueOf(e3.getMessage()));
            zvz.W(strConcat);
            throw new zzduh(strConcat, e3);
        }
    }

    @Override // defpackage.sf50
    public a270 l(String str) {
        rp50 rp50Var = m170.l;
        m170 m170Var = g470.A.c;
        new xn40(this.b, this.c, str, null).B1();
        return a270.zza;
    }
}
