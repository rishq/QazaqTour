package io.ktor.http.cio.internals;

import io.ktor.http.ContentType;
import io.ktor.utils.io.InternalAPI;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@InternalAPI
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/ktor/http/cio/internals/UnsupportedMediaTypeExceptionCIO;", "Ljava/io/IOException;", "Lkotlinx/io/IOException;", "", ContentType.Message.TYPE, "<init>", "(Ljava/lang/String;)V", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnsupportedMediaTypeExceptionCIO extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnsupportedMediaTypeExceptionCIO(String str) {
        super(str);
        str.getClass();
    }
}
