package io.ktor.server.application;

import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/server/application/DuplicatePluginException;", "Lio/ktor/server/application/DuplicateApplicationPluginException;", "", ContentType.Message.TYPE, "<init>", "(Ljava/lang/String;)V", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DuplicatePluginException extends DuplicateApplicationPluginException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuplicatePluginException(String str) {
        super(str);
        str.getClass();
    }
}
