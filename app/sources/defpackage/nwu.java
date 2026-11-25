package defpackage;

import io.ktor.http.ContentType;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nwu extends axu {
    public final /* synthetic */ byte c = 2;
    public final Map d;

    public nwu(Throwable th) {
        super(q4a.d, "internal-error");
        Pair pair = new Pair("exception.type", th.getClass().getName());
        StackTraceElement[] stackTrace = th.getStackTrace();
        stackTrace.getClass();
        Pair pair2 = new Pair("exception.stacktrace", w52.H(stackTrace, "\n", null, null, pwu.b, 30));
        String message = th.getMessage();
        this.d = sjk.e(pair, pair2, new Pair("exception.message", message == null ? "" : message));
    }

    @Override // defpackage.axu
    public final Map b() {
        byte b = this.c;
        Map map = this.d;
        switch (b) {
            case 0:
            case 1:
            case 2:
                return map;
            default:
                return (bqj) map;
        }
    }

    public nwu(bqj bqjVar) {
        super(e4a.c);
        this.d = bqjVar;
    }

    public nwu(int i) {
        super(h4a.c, "thermal-state");
        this.d = d6e.w("status", String.valueOf(i));
    }

    public nwu(String str) {
        super(m4a.d, "breadcrumb");
        this.d = d6e.w(ContentType.Message.TYPE, str);
    }
}
