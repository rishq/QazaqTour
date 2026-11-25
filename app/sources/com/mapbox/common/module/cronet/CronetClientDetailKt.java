package com.mapbox.common.module.cronet;

import com.mapbox.bindgen.DataRef;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.Buffer;
import com.mapbox.common.ReadStream;
import defpackage.fm3;
import defpackage.k530;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/mapbox/common/ReadStream;", "Lfm3;", "toOkioBuffer", "(Lcom/mapbox/common/ReadStream;)Lfm3;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class CronetClientDetailKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final fm3 toOkioBuffer(ReadStream readStream) throws IOException {
        fm3 fm3Var = new fm3();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
        Buffer buffer = new Buffer(new DataRef(byteBufferAllocateDirect));
        while (!readStream.getExhausted()) {
            byteBufferAllocateDirect.clear();
            Expected<String, Long> expected = readStream.read(buffer);
            expected.getClass();
            if (!expected.isValue()) {
                String error = expected.getError();
                error.getClass();
                k530.n(error);
                return null;
            }
            Long value = expected.getValue();
            value.getClass();
            byteBufferAllocateDirect.limit((int) value.longValue());
            fm3Var.write(byteBufferAllocateDirect);
        }
        return fm3Var;
    }
}
