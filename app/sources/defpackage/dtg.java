package defpackage;

import com.google.firebase.perf.util.Timer;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dtg implements ResponseHandler {
    public final ResponseHandler a;
    public final Timer b;
    public final pym c;

    public dtg(ResponseHandler responseHandler, Timer timer, pym pymVar) {
        this.a = responseHandler;
        this.b = timer;
        this.c = pymVar;
    }

    @Override // org.apache.http.client.ResponseHandler
    public final Object handleResponse(HttpResponse httpResponse) {
        this.c.k(this.b.a());
        this.c.e(httpResponse.getStatusLine().getStatusCode());
        Long lA = qym.a(httpResponse);
        if (lA != null) {
            this.c.j(lA.longValue());
        }
        String strB = qym.b(httpResponse);
        if (strB != null) {
            this.c.i(strB);
        }
        this.c.b();
        return this.a.handleResponse(httpResponse);
    }
}
