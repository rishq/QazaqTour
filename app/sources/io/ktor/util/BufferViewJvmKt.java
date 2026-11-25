package io.ktor.util;

import defpackage.cls;
import defpackage.em3;
import defpackage.jm3;
import defpackage.o1;
import io.ktor.utils.io.InternalAPI;
import io.ktor.utils.io.core.internal.ChunkBufferJvmKt;
import io.ktor.utils.io.core.internal.ChunkBufferKt;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lem3;", "buffer", "", "read", "(Ljava/nio/channels/ReadableByteChannel;Lem3;)I", "Ljava/nio/channels/WritableByteChannel;", "write", "(Ljava/nio/channels/WritableByteChannel;Lem3;)I", "ktor-utils"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BufferViewJvmKt {
    public static final int read(ReadableByteChannel readableByteChannel, em3 em3Var) {
        readableByteChannel.getClass();
        em3Var.getClass();
        byte b = 0;
        if (ChunkBufferKt.getWriteRemaining(em3Var) == 0) {
            return 0;
        }
        cls clsVar = new cls();
        ChunkBufferJvmKt.writeDirect(em3Var, 1, new jm3(clsVar, readableByteChannel, b));
        return clsVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit read$lambda$0(cls clsVar, ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        clsVar.b = readableByteChannel.read(byteBuffer);
        return Unit.a;
    }

    @InternalAPI
    public static final int write(WritableByteChannel writableByteChannel, em3 em3Var) {
        writableByteChannel.getClass();
        em3Var.getClass();
        cls clsVar = new cls();
        ChunkBufferJvmKt.readDirect(em3Var, new o1(clsVar, writableByteChannel, (byte) 25));
        return clsVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit write$lambda$1(cls clsVar, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        clsVar.b = writableByteChannel.write(byteBuffer);
        return Unit.a;
    }
}
