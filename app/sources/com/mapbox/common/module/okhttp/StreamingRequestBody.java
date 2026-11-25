package com.mapbox.common.module.okhttp;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Buffer;
import com.mapbox.common.ReadStream;
import defpackage.fm3;
import defpackage.k530;
import defpackage.t6t;
import defpackage.usk;
import defpackage.xm3;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/mapbox/common/module/okhttp/StreamingRequestBody;", "Lt6t;", "Lcom/mapbox/common/ReadStream;", "inputStream", "Lusk;", "contentType", "<init>", "(Lcom/mapbox/common/ReadStream;Lusk;)V", "()Lusk;", "", "isOneShot", "()Z", "", "contentLength", "()J", "Lxm3;", "sink", "", "writeTo", "(Lxm3;)V", "Lcom/mapbox/common/ReadStream;", "getInputStream", "()Lcom/mapbox/common/ReadStream;", "Lusk;", "getContentType", "Lfm3;", "buffer", "Lfm3;", "getBuffer", "()Lfm3;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class StreamingRequestBody extends t6t {
    private final fm3 buffer;
    private final usk contentType;
    private final ReadStream inputStream;

    public StreamingRequestBody(ReadStream readStream, usk uskVar) throws IOException {
        readStream.getClass();
        this.inputStream = readStream;
        this.contentType = uskVar;
        this.buffer = new fm3();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
        Buffer buffer = new Buffer(new DataRef(byteBufferAllocateDirect));
        while (!this.inputStream.getExhausted()) {
            byteBufferAllocateDirect.clear();
            Expected<String, Long> expected = this.inputStream.read(buffer);
            expected.getClass();
            if (!expected.isValue()) {
                String error = expected.getError();
                error.getClass();
                k530.n(error);
                throw null;
            }
            Long value = expected.getValue();
            value.getClass();
            byteBufferAllocateDirect.limit((int) value.longValue());
            this.buffer.write(byteBufferAllocateDirect);
        }
    }

    @Override // defpackage.t6t
    public long contentLength() {
        return this.buffer.c;
    }

    @Override // defpackage.t6t
    /* JADX INFO: renamed from: contentType, reason: from getter */
    public usk getContentType() {
        return this.contentType;
    }

    public final fm3 getBuffer() {
        return this.buffer;
    }

    public final usk getContentType() {
        return this.contentType;
    }

    public final ReadStream getInputStream() {
        return this.inputStream;
    }

    @Override // defpackage.t6t
    public boolean isOneShot() {
        return false;
    }

    @Override // defpackage.t6t
    public void writeTo(xm3 sink) {
        sink.getClass();
        sink.f1(this.buffer.c());
    }
}
