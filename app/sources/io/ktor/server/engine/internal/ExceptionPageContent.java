package io.ktor.server.engine.internal;

import defpackage.lza;
import defpackage.y9a;
import defpackage.yci;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.plugins.OriginConnectionPointKt;
import io.ktor.server.request.ApplicationRequest;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import io.ktor.utils.io.ByteChannelCtorKt;
import io.ktor.utils.io.ByteReadChannel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/server/engine/internal/ExceptionPageContent;", "Lio/ktor/http/content/OutgoingContent$ReadChannelContent;", "Lio/ktor/server/application/ApplicationCall;", "call", "", "cause", "<init>", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/Throwable;)V", "Lio/ktor/utils/io/ByteReadChannel;", "readFrom", "()Lio/ktor/utils/io/ByteReadChannel;", "Lio/ktor/http/HttpStatusCode;", "getStatus", "()Lio/ktor/http/HttpStatusCode;", "status", "", "responsePage", "Ljava/lang/String;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ExceptionPageContent extends OutgoingContent.ReadChannelContent {
    private final String responsePage;

    public ExceptionPageContent(ApplicationCall applicationCall, Throwable th) {
        Iterable iterableC;
        Iterable iterableC2;
        applicationCall.getClass();
        th.getClass();
        StringBuilder sb = new StringBuilder("<html><body><h1>Internal Server Error</h1><h2>Request Information:</h2><pre>");
        ApplicationRequest request = applicationCall.getRequest();
        sb.append("Method: " + ApplicationRequestPropertiesKt.getHttpMethod(request) + '\n');
        sb.append("Path: " + ApplicationRequestPropertiesKt.path(request) + '\n');
        sb.append("Parameters: " + request.getRawQueryParameters() + '\n');
        sb.append("From origin: " + OriginConnectionPointKt.getOrigin(request) + '\n');
        sb.append("</pre><h2>Stack Trace:</h2><pre>");
        String strB = lza.b(th);
        strB.getClass();
        yci yciVar = new yci(strB);
        if (yciVar.hasNext()) {
            Object next = yciVar.next();
            if (yciVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (yciVar.hasNext()) {
                    arrayList.add(yciVar.next());
                }
                iterableC = arrayList;
            } else {
                iterableC = a.c(next);
            }
        } else {
            iterableC = y9a.b;
        }
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            sb.append("<span style=\"color:blue;\">" + ((String) it.next()) + "</span><br>");
        }
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            sb.append("<br>Caused by:<br>");
            String strB2 = lza.b(cause);
            strB2.getClass();
            yci yciVar2 = new yci(strB2);
            if (yciVar2.hasNext()) {
                Object next2 = yciVar2.next();
                if (yciVar2.hasNext()) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(next2);
                    while (yciVar2.hasNext()) {
                        arrayList2.add(yciVar2.next());
                    }
                    iterableC2 = arrayList2;
                } else {
                    iterableC2 = a.c(next2);
                }
            } else {
                iterableC2 = y9a.b;
            }
            Iterator it2 = iterableC2.iterator();
            while (it2.hasNext()) {
                sb.append("<span style=\"color:green;\">" + ((String) it2.next()) + "</span><br>");
            }
        }
        sb.append("</pre></body></html>");
        this.responsePage = sb.toString();
    }

    @Override // io.ktor.http.content.OutgoingContent
    public HttpStatusCode getStatus() {
        return HttpStatusCode.INSTANCE.getInternalServerError();
    }

    @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
    public ByteReadChannel readFrom() {
        return ByteChannelCtorKt.ByteReadChannel$default(this.responsePage, null, 2, null);
    }
}
