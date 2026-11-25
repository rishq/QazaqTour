package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import com.facebook.AccessToken;
import io.ktor.util.date.GMTDateParser;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e4f {
    public static final String j;
    public static final Pattern k;
    public static volatile String l;
    public final AccessToken a;
    public final String b;
    public JSONObject c;
    public Bundle d;
    public String e;
    public final String f;
    public b4f g;
    public v4g h;
    public boolean i;

    static {
        char[] cArr = {CoreConstants.DASH_CHAR, '_', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', 'u', 'v', 'w', 'x', 'y', GMTDateParser.ZONE, 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', GMTDateParser.YEAR, 'Z'};
        StringBuilder sb = new StringBuilder();
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(11) + 30;
        if (iNextInt > 0) {
            int i = 0;
            do {
                i++;
                sb.append(cArr[secureRandom.nextInt(64)]);
            } while (i < iNextInt);
        }
        j = sb.toString();
        k = Pattern.compile("^/?v\\d+\\.\\d+/(.*)");
    }

    public e4f(AccessToken accessToken, String str, Bundle bundle, v4g v4gVar, b4f b4fVar) {
        this.a = accessToken;
        this.b = str;
        this.f = null;
        j(b4fVar);
        k(v4gVar);
        if (bundle != null) {
            this.d = new Bundle(bundle);
        } else {
            this.d = new Bundle();
        }
        this.f = y8c.d();
    }

    public static String f() {
        String strB = y8c.b();
        roy.m();
        String str = y8c.f;
        if (str == null) {
            lr6.k("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
            return null;
        }
        if (strB.length() <= 0 || str.length() <= 0) {
            return null;
        }
        return d6e.e('|', strB, str);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003d  */
    public final void a() {
        Bundle bundle = this.d;
        String strE = e();
        boolean zL = strE == null ? false : StringsKt.L(strE, "|", false);
        if (strE == null || !c.t(strE, "IG", false) || zL || !i()) {
            if ((Intrinsics.f(y8c.e(), "instagram.com") ? true ^ i() : true) || zL) {
                String strE2 = e();
                if (strE2 != null) {
                    bundle.putString("access_token", strE2);
                }
            } else {
                bundle.putString("access_token", f());
            }
        } else {
            bundle.putString("access_token", f());
        }
        if (!bundle.containsKey("access_token")) {
            y8c y8cVar = y8c.a;
            roy.m();
            String str = y8c.f;
            if (str == null) {
                lr6.k("A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.");
                return;
            } else if (bb20.c0(str)) {
                Log.w("e4f", "Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.");
            }
        }
        bundle.putString("sdk", "android");
        bundle.putString("format", "json");
        y8c y8cVar2 = y8c.a;
        y8c.h(ohj.GRAPH_API_DEBUG_INFO);
        y8c.h(ohj.GRAPH_API_DEBUG_WARNING);
    }

    public final String b(String str, boolean z) {
        if (!z && this.h == v4g.POST) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : this.d.keySet()) {
            Object obj = this.d.get(str2);
            if (obj == null) {
                obj = "";
            }
            if (jq6.K(obj)) {
                builderBuildUpon.appendQueryParameter(str2, jq6.P(obj).toString());
            } else if (this.h != v4g.GET) {
                k530.l(String.format(Locale.US, "Unsupported parameter type for GET request: %s", Arrays.copyOf(new Object[]{obj.getClass().getSimpleName()}, 1)));
                return null;
            }
        }
        String string = builderBuildUpon.toString();
        string.getClass();
        return string;
    }

    public final h4f c() throws Throwable {
        List listX = w52.X(new e4f[]{this});
        listX.getClass();
        ArrayList arrayListZ = jq6.z(new g4f(listX));
        if (arrayListZ.size() == 1) {
            return (h4f) arrayListZ.get(0);
        }
        lr6.k("invalid state: expected a single response");
        return null;
    }

    public final f4f d() {
        List listX = w52.X(new e4f[]{this});
        listX.getClass();
        g4f g4fVar = new g4f(listX);
        roy.j(g4fVar);
        f4f f4fVar = new f4f(g4fVar);
        f4fVar.executeOnExecutor(y8c.c(), new Void[0]);
        return f4fVar;
    }

    public final String e() {
        Bundle bundle = this.d;
        AccessToken accessToken = this.a;
        if (accessToken != null) {
            if (!bundle.containsKey("access_token")) {
                String str = accessToken.f;
                ahj.d.t(str);
                return str;
            }
        } else if (!bundle.containsKey("access_token")) {
            return f();
        }
        return this.d.getString("access_token");
    }

    public final String g() {
        String str;
        String str2;
        if (this.h == v4g.POST && (str2 = this.b) != null && c.m(str2, "/videos", false)) {
            str = String.format("https://graph-video.%s", Arrays.copyOf(new Object[]{y8c.e()}, 1));
        } else {
            String strE = y8c.e();
            strE.getClass();
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{strE}, 1));
        }
        String strH = h(str);
        a();
        return b(strH, false);
    }

    public final String h(String str) {
        if (!(!Intrinsics.f(y8c.e(), "instagram.com") ? true : !i())) {
            str = String.format("https://graph.%s", Arrays.copyOf(new Object[]{y8c.q}, 1));
        }
        Pattern pattern = k;
        String str2 = this.b;
        if (!pattern.matcher(str2).matches()) {
            str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{this.f, str2}, 2));
        }
        return String.format("%s/%s", Arrays.copyOf(new Object[]{str, str2}, 2));
    }

    public final boolean i() {
        String str = this.b;
        if (str == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder("^/?");
        sb.append(y8c.b());
        sb.append("/?.*");
        return this.i || Pattern.matches(sb.toString(), str) || Pattern.matches("^/?app/?.*", str);
    }

    public final void j(b4f b4fVar) {
        y8c y8cVar = y8c.a;
        y8c.h(ohj.GRAPH_API_DEBUG_INFO);
        y8c.h(ohj.GRAPH_API_DEBUG_WARNING);
        this.g = b4fVar;
    }

    public final void k(v4g v4gVar) {
        if (v4gVar == null) {
            v4gVar = v4g.GET;
        }
        this.h = v4gVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{Request:  accessToken: ");
        Object obj = this.a;
        if (obj == null) {
            obj = "null";
        }
        sb.append(obj);
        sb.append(", graphPath: ");
        sb.append(this.b);
        sb.append(", graphObject: ");
        sb.append(this.c);
        sb.append(", httpMethod: ");
        sb.append(this.h);
        sb.append(", parameters: ");
        sb.append(this.d);
        sb.append("}");
        return sb.toString();
    }
}
