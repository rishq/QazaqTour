package defpackage;

import com.alltrails.greylock.infra.environment.NetworkEnvironment$AlphaMostpaths;
import com.alltrails.greylock.infra.environment.NetworkEnvironment$Production;
import com.mapbox.common.HttpRequest;
import com.mapbox.common.HttpRequestOrResponse;
import com.mapbox.common.HttpResponse;
import com.mapbox.common.HttpResponseData;
import com.mapbox.common.HttpServiceInterceptorInterface;
import com.mapbox.common.HttpServiceInterceptorRequestContinuation;
import com.mapbox.common.HttpServiceInterceptorResponseContinuation;
import io.embrace.android.embracesdk.Embrace;
import io.embrace.android.embracesdk.network.EmbraceNetworkRequest;
import io.embrace.android.embracesdk.network.http.HttpMethod;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xgk implements HttpServiceInterceptorInterface {
    public static final String e;
    public static final List f;
    public static final List g;
    public final s9 a;
    public final g4y b;
    public final vk2 c;
    public final ofy d;

    static {
        NetworkEnvironment$Production networkEnvironment$Production = NetworkEnvironment$Production.INSTANCE;
        e = c.q(networkEnvironment$Production.getWebsiteUrl(), "://", "://www.", false);
        f = iz4.j(networkEnvironment$Production.getWebsiteHost(), NetworkEnvironment$AlphaMostpaths.INSTANCE.getWebsiteHost());
        g = iz4.j("ign-france-plan.alltrails.com", "ign-france-scan25.alltrails.com");
    }

    public xgk(s9 s9Var, g4y g4yVar, vk2 vk2Var, ofy ofyVar) {
        s9Var.getClass();
        g4yVar.getClass();
        vk2Var.getClass();
        ofyVar.getClass();
        this.a = s9Var;
        this.b = g4yVar;
        this.c = vk2Var;
        this.d = ofyVar;
    }

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    public final void onRequest(HttpRequest httpRequest, HttpServiceInterceptorRequestContinuation httpServiceInterceptorRequestContinuation) {
        String strB;
        httpRequest.getClass();
        httpServiceInterceptorRequestContinuation.getClass();
        String host = new URL(httpRequest.getUrl()).getHost();
        List<String> list = f;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (String str : list) {
                host.getClass();
                if (StringsKt.L(host, str, false)) {
                    ws10 ws10Var = this.a.a.k;
                    ws10Var.getClass();
                    if (ws10Var.t()) {
                        String strD = mbj.h0(ws10Var.d()) ? ws10Var.d() : ws10Var.a();
                        HashMap<String, String> headers = httpRequest.getHeaders();
                        headers.getClass();
                        headers.put("X-AT-AUTH-TOKEN", strD);
                        HashMap<String, String> headers2 = httpRequest.getHeaders();
                        headers2.getClass();
                        edx edxVar = z7v.a;
                        headers2.put("X-AT-KEY", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
                    }
                    Unit unit = Unit.a;
                    String url = httpRequest.getUrl();
                    url.getClass();
                    vk2 vk2Var = this.c;
                    pee peeVarA = vk2Var.a(url);
                    if (peeVarA != null && (strB = vk2Var.b(peeVarA)) != null) {
                        tfj tfjVarA = this.d.a();
                        bge.Companion.getClass();
                        tfj.i(tfjVarA, "MapboxHttpInterceptor", u.j("Adding feature preview auth token feature:", peeVarA.getSerializedName(), " token:", strB), null, 12);
                        HashMap<String, String> headers3 = httpRequest.getHeaders();
                        headers3.getClass();
                        headers3.put("X-AT-Feature-Entitlements-Token", strB);
                    }
                    HashMap<String, String> headers4 = httpRequest.getHeaders();
                    headers4.getClass();
                    ((duy) this.b).getClass();
                    headers4.put("X-REQUEST-TIMESTAMP", String.valueOf(System.currentTimeMillis()));
                    break;
                }
            }
        }
        List<String> list2 = g;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (String str2 : list2) {
                host.getClass();
                if (StringsKt.L(host, str2, false)) {
                    HashMap<String, String> headers5 = httpRequest.getHeaders();
                    headers5.getClass();
                    headers5.put("Referer", e);
                    break;
                }
            }
        }
        httpServiceInterceptorRequestContinuation.run(new HttpRequestOrResponse(httpRequest));
    }

    @Override // com.mapbox.common.HttpServiceInterceptorInterface
    public final void onResponse(HttpResponse httpResponse, HttpServiceInterceptorResponseContinuation httpServiceInterceptorResponseContinuation) {
        EmbraceNetworkRequest embraceNetworkRequestE;
        HttpResponseData value;
        Long lP0;
        HttpMethod httpMethod;
        byte[] data;
        httpResponse.getClass();
        httpServiceInterceptorResponseContinuation.getClass();
        String str = httpResponse.getRequest().getHeaders().get("X-REQUEST-TIMESTAMP");
        Continuation continuation = null;
        if (str == null || (lP0 = StringsKt.p0(10, str)) == null) {
            embraceNetworkRequestE = null;
        } else {
            long jLongValue = lP0.longValue();
            l7a l7aVar = EmbraceNetworkRequest.Companion;
            String url = httpResponse.getRequest().getUrl();
            url.getClass();
            com.mapbox.common.HttpMethod method = httpResponse.getRequest().getMethod();
            method.getClass();
            int i = wgk.a[method.ordinal()];
            if (i == 1) {
                httpMethod = HttpMethod.GET;
            } else if (i == 2) {
                httpMethod = HttpMethod.POST;
            } else {
                if (i != 3) {
                    k530.a();
                    return;
                }
                httpMethod = HttpMethod.HEAD;
            }
            HttpMethod httpMethod2 = httpMethod;
            ((duy) this.b).getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            byte[] body = httpResponse.getRequest().getBody();
            long length = body != null ? body.length : 0;
            HttpResponseData value2 = httpResponse.getResult().getValue();
            long length2 = (value2 == null || (data = value2.getData()) == null) ? 0 : data.length;
            HttpResponseData value3 = httpResponse.getResult().getValue();
            embraceNetworkRequestE = l7a.e(l7aVar, url, httpMethod2, jLongValue, jCurrentTimeMillis, length, length2, value3 != null ? value3.getCode() : 0, null, null, 896);
        }
        if (embraceNetworkRequestE != null) {
            Embrace.INSTANCE.recordNetworkRequest(embraceNetworkRequestE);
        }
        String str2 = httpResponse.getRequest().getHeaders().get("X-AT-Feature-Entitlements-Token");
        if (str2 == null || StringsKt.T(str2)) {
            str2 = null;
        }
        if (str2 != null && (value = httpResponse.getResult().getValue()) != null && value.getCode() == 402) {
            String url2 = httpResponse.getRequest().getUrl();
            url2.getClass();
            vk2 vk2Var = this.c;
            pee peeVarA = vk2Var.a(url2);
            if (peeVarA != null) {
                tfj tfjVarA = this.d.a();
                bge.Companion.getClass();
                tfj.i(tfjVarA, "MapboxHttpInterceptor", "Feature requires payment received:".concat(peeVarA.getSerializedName()), null, 12);
                ln1.f0(vk2Var.b, null, null, new yu1((Object) vk2Var, (Object) peeVarA, continuation, (byte) 25), 3);
            }
        }
        httpServiceInterceptorResponseContinuation.run(httpResponse);
    }
}
