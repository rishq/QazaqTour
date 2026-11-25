package io.ktor.server.plugins;

import defpackage.wm6;
import io.ktor.http.ContentType;
import io.ktor.util.internal.ExceptionUtilsJvmKt;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/server/plugins/UnsupportedMediaTypeException;", "Lio/ktor/server/plugins/ContentTransformationException;", "Lwm6;", "Lio/ktor/http/ContentType;", "contentType", "<init>", "(Lio/ktor/http/ContentType;)V", "createCopy", "()Lio/ktor/server/plugins/UnsupportedMediaTypeException;", "Lio/ktor/http/ContentType;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnsupportedMediaTypeException extends ContentTransformationException implements wm6 {
    private final ContentType contentType;

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedMediaTypeException(ContentType contentType) {
        String str;
        if (contentType != null) {
            str = "Content type " + contentType + " is not supported";
        } else {
            str = "Content-Type header is required";
        }
        super(str);
        this.contentType = contentType;
    }

    @Override // defpackage.wm6
    public UnsupportedMediaTypeException createCopy() {
        UnsupportedMediaTypeException unsupportedMediaTypeException = new UnsupportedMediaTypeException(this.contentType);
        ExceptionUtilsJvmKt.initCauseBridge(unsupportedMediaTypeException, this);
        return unsupportedMediaTypeException;
    }
}
