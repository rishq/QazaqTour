package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sfj {
    public void a(xvv xvvVar, String str, String str2) {
        xvvVar.getClass();
        str2.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(xvvVar);
        sb.append(CoreConstants.COLON_CHAR);
        StringBuilder sb2 = new StringBuilder(sb.toString());
        sb2.append(ServerSentEventKt.SPACE);
        if (str2.length() > 0) {
            sb2.append("(" + str2 + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            sb2.append(ServerSentEventKt.SPACE);
        }
        sb2.append(str);
        System.out.println((Object) sb2.toString());
    }
}
