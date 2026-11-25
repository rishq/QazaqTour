package defpackage;

import io.netty.handler.ssl.ApplicationProtocolNames;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public enum aor {
    HTTP_1_0("http/1.0"),
    HTTP_1_1(ApplicationProtocolNames.HTTP_1_1),
    SPDY_3(ApplicationProtocolNames.SPDY_3_1),
    HTTP_2(ApplicationProtocolNames.HTTP_2),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");

    public static final znr Companion = new znr();
    public final String b;

    aor(String str) {
        this.b = str;
    }

    public static final aor get(String str) throws IOException {
        Companion.getClass();
        return znr.a(str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
