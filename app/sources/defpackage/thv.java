package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class thv {
    public static final iwg a;
    public static final iwg b;

    static {
        iwg.b("otel.component.type");
        iwg.b("otel.component.name");
        iwg.b("error.type");
        iwg.b("server.address");
        ra2 ra2Var = ra2.LONG;
        iwg.a(ra2Var, "server.port");
        iwg.b("rpc.response.status_code");
        iwg.a(ra2Var, "http.response.status_code");
        ra2 ra2Var2 = ra2.STRING;
        a = iwg.a(ra2Var2, "otel.span.parent.origin");
        b = iwg.a(ra2Var2, "otel.span.sampling_result");
    }
}
