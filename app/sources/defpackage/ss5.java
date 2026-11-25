package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ss5 {
    public static final int[] o = {2, 4, 8, 16, 32, 64, 128, 256};
    public static final Pattern p = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    public final LinkedHashSet a;
    public int c;
    public final ScheduledExecutorService f;
    public final dr5 g;
    public final a3d h;
    public final n3d i;
    public final rq5 j;
    public final Context k;
    public final String l;
    public final yr5 n;
    public boolean b = false;
    public final Random m = new Random();
    public boolean d = false;
    public boolean e = false;

    public ss5(a3d a3dVar, n3d n3dVar, dr5 dr5Var, rq5 rq5Var, Context context, String str, LinkedHashSet linkedHashSet, yr5 yr5Var, ScheduledExecutorService scheduledExecutorService) {
        this.a = linkedHashSet;
        this.f = scheduledExecutorService;
        this.c = Math.max(8 - yr5Var.b().a, 1);
        this.h = a3dVar;
        this.g = dr5Var;
        this.i = n3dVar;
        this.j = rq5Var;
        this.k = context;
        this.l = str;
        this.n = yr5Var;
    }

    public static void b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public static boolean d(int i) {
        return i == 408 || i == 429 || i == 502 || i == 503 || i == 504;
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException unused) {
            if (sb.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb.toString();
    }

    public final synchronized boolean a() {
        return (this.a.isEmpty() || this.b || this.d || this.e) ? false : true;
    }

    public final String c(String str) {
        a3d a3dVar = this.h;
        a3dVar.a();
        Matcher matcher = p.matcher(a3dVar.c.b);
        return u.k("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/", matcher.matches() ? matcher.group(1) : null, "/namespaces/", str, ":streamFetchInvalidations");
    }

    public final synchronized void e(long j) {
        try {
            if (a()) {
                int i = this.c;
                if (i > 0) {
                    this.c = i - 1;
                    this.f.schedule(new vd(this, (byte) 3), j, TimeUnit.MILLISECONDS);
                } else if (!this.e) {
                    new FirebaseRemoteConfigClientException();
                    g();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void g() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((rs5) it.next()).a();
        }
    }

    public final synchronized void h() {
        e(Math.max(0L, this.n.b().b.getTime() - new Date(System.currentTimeMillis()).getTime()));
    }

    public final void i(HttpURLConnection httpURLConnection, String str, String str2) {
        String strK;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
        a3d a3dVar = this.h;
        a3dVar.a();
        t3d t3dVar = a3dVar.c;
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", t3dVar.a);
        Context context = this.k;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            byte[] bArrK = vbh.K(context, context.getPackageName());
            if (bArrK == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
                strK = null;
            } else {
                strK = eo1.k(bArrK);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + context.getPackageName());
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", strK);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_JSON);
        httpURLConnection.setRequestProperty("Accept", HttpHeaders.Values.APPLICATION_JSON);
        HashMap map = new HashMap();
        a3dVar.a();
        Matcher matcher = p.matcher(t3dVar.b);
        map.put("project", matcher.matches() ? matcher.group(1) : null);
        map.put("namespace", this.l);
        map.put("lastKnownVersionNumber", Long.toString(((yr5) this.g.g).a.getLong("last_template_version", 0L)));
        a3dVar.a();
        map.put("appId", t3dVar.b);
        map.put("sdkVersion", "22.0.1");
        map.put("appInstanceId", str);
        byte[] bytes = new JSONObject(map).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final synchronized ov9 j(HttpURLConnection httpURLConnection) {
        return new ov9(httpURLConnection, this.g, this.j, this.a, new rs5(this), this.f);
    }

    public final void k(Date date) {
        yr5 yr5Var = this.n;
        int i = yr5Var.b().a + 1;
        long millis = TimeUnit.MINUTES.toMillis(o[(i < 8 ? i : 8) - 1]);
        yr5Var.d(new Date(date.getTime() + (millis / 2) + ((long) this.m.nextInt((int) millis))), i);
    }
}
