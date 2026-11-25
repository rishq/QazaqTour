package com.mapbox.common;

import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.ExpectedFactory;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0007¨\u0006\b"}, d2 = {"fileReadStream", "Lcom/mapbox/common/ReadStream;", "path", "", "memoryReadStream", "str", "asReadStream", "Ljava/io/InputStream;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PlatformStreamFactoryKt {
    public static final ReadStream asReadStream(final InputStream inputStream) {
        inputStream.getClass();
        return new ReadStream() { // from class: com.mapbox.common.PlatformStreamFactoryKt.asReadStream.1
            private boolean exhausted;
            private long processed;

            @Override // com.mapbox.common.ReadStream
            /* JADX INFO: renamed from: isExhausted, reason: from getter */
            public boolean getExhausted() {
                return this.exhausted;
            }

            @Override // com.mapbox.common.ReadStream
            public boolean isReadable() {
                return true;
            }

            @Override // com.mapbox.common.ReadStream
            public Expected<String, Long> read(Buffer commonBuffer) {
                commonBuffer.getClass();
                try {
                    ByteBuffer buffer = commonBuffer.getData().getBuffer();
                    buffer.getClass();
                    long j = 0;
                    while (j < buffer.capacity()) {
                        int i = inputStream.read();
                        if (i == -1) {
                            this.exhausted = true;
                            break;
                        }
                        buffer.put((byte) i);
                        j++;
                    }
                    this.processed += j;
                    Expected<String, Long> expectedCreateValue = ExpectedFactory.createValue(Long.valueOf(j));
                    expectedCreateValue.getClass();
                    return expectedCreateValue;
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
            /* JADX INFO: renamed from: readBytes, reason: from getter */
            public long getProcessed() {
                return this.processed;
            }
        };
    }

    public static final ReadStream fileReadStream(String str) {
        str.getClass();
        return asReadStream(new FileInputStream(new File(str)));
    }

    public static final ReadStream memoryReadStream(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        return asReadStream(new ByteArrayInputStream(bytes));
    }
}
