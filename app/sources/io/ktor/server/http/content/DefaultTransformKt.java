package io.ktor.server.http.content;

import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.ByteArrayContent;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.response.ApplicationResponseFunctionsKt;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/server/application/ApplicationCall;", "call", "", "value", "Lio/ktor/http/content/OutgoingContent;", "transformDefaultContent", "(Lio/ktor/server/application/ApplicationCall;Ljava/lang/Object;)Lio/ktor/http/content/OutgoingContent;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformKt {
    public static final OutgoingContent transformDefaultContent(ApplicationCall applicationCall, final Object obj) {
        applicationCall.getClass();
        obj.getClass();
        if (obj instanceof OutgoingContent) {
            return (OutgoingContent) obj;
        }
        if (obj instanceof String) {
            return new TextContent((String) obj, ApplicationResponseFunctionsKt.defaultTextContentType(applicationCall, null), null);
        }
        if (obj instanceof byte[]) {
            return new ByteArrayContent((byte[]) obj, null, null, 6, null);
        }
        if (obj instanceof HttpStatusCode) {
            return new HttpStatusCodeContent((HttpStatusCode) obj);
        }
        return obj instanceof ByteReadChannel ? new OutgoingContent.ReadChannelContent() { // from class: io.ktor.server.http.content.DefaultTransformKt.transformDefaultContent.1
            @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
            public ByteReadChannel readFrom() {
                return (ByteReadChannel) obj;
            }
        } : DefaultTransformJvmKt.platformTransformDefaultContent(applicationCall, obj);
    }
}
