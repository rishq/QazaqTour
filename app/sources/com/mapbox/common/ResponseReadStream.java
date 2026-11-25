package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import defpackage.fm3;
import java.nio.ByteBuffer;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ#\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/mapbox/common/ResponseReadStream;", "Lcom/mapbox/common/ReadStream;", "Lfm3;", "okioBuffer", "<init>", "(Lfm3;)V", "", "readBytes", "()J", "", "isExhausted", "()Z", "isReadable", "Lcom/mapbox/common/Buffer;", "commonBuffer", "Lcom/mapbox/bindgen/Expected;", "", "read", "(Lcom/mapbox/common/Buffer;)Lcom/mapbox/bindgen/Expected;", "Lfm3;", "getOkioBuffer", "()Lfm3;", "J", "getReadBytes", "setReadBytes", "(J)V", "exhausted", "Z", "getExhausted", "setExhausted", "(Z)V", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ResponseReadStream implements ReadStream {
    private boolean exhausted;
    private final fm3 okioBuffer;
    private long readBytes;

    public ResponseReadStream(fm3 fm3Var) {
        fm3Var.getClass();
        this.okioBuffer = fm3Var;
    }

    public final boolean getExhausted() {
        return this.exhausted;
    }

    public final fm3 getOkioBuffer() {
        return this.okioBuffer;
    }

    public final long getReadBytes() {
        return this.readBytes;
    }

    @Override // com.mapbox.common.ReadStream
    /* JADX INFO: renamed from: isExhausted */
    public boolean getExhausted() {
        return this.exhausted;
    }

    @Override // com.mapbox.common.ReadStream
    public boolean isReadable() {
        return this.okioBuffer.c > 0;
    }

    @Override // com.mapbox.common.ReadStream
    public Expected<String, Long> read(Buffer commonBuffer) {
        commonBuffer.getClass();
        try {
            ByteBuffer buffer = commonBuffer.getData().getBuffer();
            buffer.getClass();
            long j = 0;
            while (isReadable() && buffer.hasRemaining()) {
                int i = this.okioBuffer.read(buffer);
                if (i == -1) {
                    this.exhausted = true;
                    Expected<String, Long> expectedCreateValue = ExpectedFactory.createValue(Long.valueOf(j));
                    expectedCreateValue.getClass();
                    return expectedCreateValue;
                }
                long j2 = i;
                j += j2;
                this.readBytes += j2;
            }
            Expected<String, Long> expectedCreateValue2 = ExpectedFactory.createValue(Long.valueOf(j));
            expectedCreateValue2.getClass();
            return expectedCreateValue2;
        } catch (Exception e) {
            String message = e.getMessage();
            if (message == null) {
                message = "Unknown stream error";
            }
            Expected<String, Long> expectedCreateError = ExpectedFactory.createError(message);
            expectedCreateError.getClass();
            return expectedCreateError;
        }
    }

    @Override // com.mapbox.common.ReadStream
    /* JADX INFO: renamed from: readBytes */
    public long getProcessed() {
        return this.readBytes;
    }

    public final void setExhausted(boolean z) {
        this.exhausted = z;
    }

    public final void setReadBytes(long j) {
        this.readBytes = j;
    }
}
