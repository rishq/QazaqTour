package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mp30 implements Runnable {
    public static final t040 d = new t040("RevokeAccessOperation", new String[0]);
    public final String b;
    public final g9x c;

    public mp30(String str) {
        cn1.u(str);
        this.b = str;
        this.c = new g9x(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        t040 t040Var = d;
        Status status = Status.h;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL("https://accounts.google.com/o/oauth2/revoke?token=".concat(this.b)).openConnection();
            httpURLConnection.setRequestProperty("Content-Type", HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f;
            } else {
                Log.e((String) t040Var.c, ((String) t040Var.e).concat("Unable to revoke access!"));
            }
            t040Var.j("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e) {
            Log.e((String) t040Var.c, ((String) t040Var.e).concat("IOException when revoking access: ".concat(String.valueOf(e.toString()))));
        } catch (Exception e2) {
            Log.e((String) t040Var.c, ((String) t040Var.e).concat("Exception when revoking access: ".concat(String.valueOf(e2.toString()))));
        }
        this.c.j(status);
    }
}
