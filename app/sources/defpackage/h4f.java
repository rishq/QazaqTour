package defpackage;

import com.facebook.FacebookRequestError;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h4f {
    public static final /* synthetic */ int e = 0;
    public final HttpURLConnection a;
    public final JSONObject b;
    public final FacebookRequestError c;
    public final JSONObject d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h4f(e4f e4fVar, HttpURLConnection httpURLConnection, String str, JSONObject jSONObject) {
        this(e4fVar, httpURLConnection, jSONObject, null, null);
        e4fVar.getClass();
        str.getClass();
    }

    public final String toString() {
        String str;
        try {
            Locale locale = Locale.US;
            HttpURLConnection httpURLConnection = this.a;
            str = String.format(locale, "%d", Arrays.copyOf(new Object[]{Integer.valueOf(httpURLConnection == null ? 200 : httpURLConnection.getResponseCode())}, 1));
        } catch (IOException unused) {
            str = "unknown";
        }
        StringBuilder sbU = u.u("{Response:  responseCode: ", str, ", graphObject: ");
        sbU.append(this.b);
        sbU.append(", error: ");
        sbU.append(this.c);
        sbU.append("}");
        return sbU.toString();
    }

    public h4f(e4f e4fVar, HttpURLConnection httpURLConnection, JSONObject jSONObject, JSONArray jSONArray, FacebookRequestError facebookRequestError) {
        e4fVar.getClass();
        this.a = httpURLConnection;
        this.b = jSONObject;
        this.c = facebookRequestError;
        this.d = jSONObject;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h4f(e4f e4fVar, HttpURLConnection httpURLConnection, FacebookRequestError facebookRequestError) {
        this(e4fVar, httpURLConnection, null, null, facebookRequestError);
        e4fVar.getClass();
    }
}
