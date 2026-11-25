package defpackage;

import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s5g implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HttpsURLConnection c;

    public /* synthetic */ s5g(HttpsURLConnection httpsURLConnection, byte b) {
        this.b = b;
        this.c = httpsURLConnection;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        HttpsURLConnection httpsURLConnection = this.c;
        switch (b) {
            case 0:
                HttpsURLConnection httpsURLConnection2 = this.c;
                xef xefVar = new xef(1, httpsURLConnection2, HttpsURLConnection.class, "getRequestProperty", "getRequestProperty(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 6);
                URL url = httpsURLConnection2.getURL();
                url.getClass();
                url.getClass();
                tab tabVar = new tab();
                tabVar.b = xefVar;
                tabVar.c = url;
                return w6a.a(tabVar);
            case 1:
                return httpsURLConnection.getRequestMethod();
            default:
                return httpsURLConnection.getURL().getPath();
        }
    }
}
