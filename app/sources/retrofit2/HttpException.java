package retrofit2;

import defpackage.kbt;
import defpackage.lbt;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class HttpException extends RuntimeException {
    public final int b;
    public final transient lbt c;

    public HttpException(lbt lbtVar) {
        StringBuilder sb = new StringBuilder("HTTP ");
        kbt kbtVar = lbtVar.a;
        int i = kbtVar.e;
        sb.append(i);
        sb.append(ServerSentEventKt.SPACE);
        sb.append(kbtVar.d);
        super(sb.toString());
        this.b = i;
        this.c = lbtVar;
    }
}
