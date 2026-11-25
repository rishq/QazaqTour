package defpackage;

import io.ktor.sse.ServerSentEventKt;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wk9 extends k2i {
    public final boolean A(String str) {
        return !hdx.d(c(str));
    }

    @Override // defpackage.m4n
    public final String o() {
        return "#doctype";
    }

    @Override // defpackage.m4n
    public final void q(Appendable appendable, int i, qk9 qk9Var) throws IOException {
        if (this.c > 0) {
            qk9Var.getClass();
            appendable.append('\n');
        }
        if (qk9Var.f != pk9.html || A("publicId") || A("systemId")) {
            appendable.append("<!DOCTYPE");
        } else {
            appendable.append("<!doctype");
        }
        if (A("name")) {
            appendable.append(ServerSentEventKt.SPACE).append(c("name"));
        }
        if (A("pubSysKey")) {
            appendable.append(ServerSentEventKt.SPACE).append(c("pubSysKey"));
        }
        if (A("publicId")) {
            appendable.append(" \"").append(c("publicId")).append('\"');
        }
        if (A("systemId")) {
            appendable.append(" \"").append(c("systemId")).append('\"');
        }
        appendable.append('>');
    }

    @Override // defpackage.m4n
    public final void r(Appendable appendable, int i, qk9 qk9Var) {
    }
}
