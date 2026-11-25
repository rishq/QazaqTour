package defpackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g370 implements sf50 {
    public final String b;

    public g370(String str) {
        this.b = str;
    }

    @Override // defpackage.sf50
    public final a270 l(String str) {
        a270 a270Var = a270.zzb;
        try {
            zvz.R("Pinging URL: " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URI(str).toURL().openConnection();
            try {
                sp50 sp50Var = ua40.f.a;
                String str2 = this.b;
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setReadTimeout(60000);
                if (str2 != null) {
                    httpURLConnection.setRequestProperty("User-Agent", str2);
                }
                httpURLConnection.setUseCaches(false);
                mt60 mt60Var = new mt60();
                mt60Var.a(httpURLConnection, null);
                int responseCode = httpURLConnection.getResponseCode();
                mt60Var.b(httpURLConnection, responseCode);
                if (responseCode < 200 || responseCode >= 300) {
                    zvz.W("Received non-success response code " + responseCode + " from pinging URL: " + str);
                    if (responseCode == 502) {
                        a270Var = a270.zzc;
                    }
                } else {
                    a270Var = a270.zza;
                }
                return a270Var;
            } finally {
                httpURLConnection.disconnect();
            }
        } catch (IOException e) {
            e = e;
            zvz.W("Error while pinging URL: " + str + ". " + e.getMessage());
            return a270.zzc;
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
            zvz.W("Error while parsing ping URL: " + str + ". " + e.getMessage());
            return a270Var;
        } catch (RuntimeException e3) {
            e = e3;
            zvz.W("Error while pinging URL: " + str + ". " + e.getMessage());
            return a270.zzc;
        } catch (URISyntaxException e4) {
            e = e4;
            zvz.W("Error while parsing ping URL: " + str + ". " + e.getMessage());
            return a270Var;
        }
    }
}
