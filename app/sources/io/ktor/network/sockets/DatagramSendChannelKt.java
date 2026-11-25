package io.ktor.network.sockets;

import defpackage.ssw;
import defpackage.xb8;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a'\u0010\u0004\u001a\u00020\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\n\"\"\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\"\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lkotlin/Function1;", "", "", "handler", "failInvokeOnClose", "(Lkotlin/jvm/functions/Function1;)V", "Lssw;", "Ljava/nio/ByteBuffer;", "buffer", "writeMessageTo", "(Lssw;Ljava/nio/ByteBuffer;)V", "CLOSED", "Lkotlin/jvm/functions/Function1;", "CLOSED_INVOKED", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DatagramSendChannelKt {
    private static final Function1<Throwable, Unit> CLOSED = new xb8((byte) 14);
    private static final Function1<Throwable, Unit> CLOSED_INVOKED = new xb8((byte) 15);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CLOSED$lambda$0(Throwable th) {
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CLOSED_INVOKED$lambda$1(Throwable th) {
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void failInvokeOnClose(Function1<? super Throwable, Unit> function1) {
        String str;
        if (function1 == CLOSED_INVOKED) {
            str = "Another handler was already registered and successfully invoked";
        } else {
            str = "Another handler was already registered: " + function1;
        }
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeMessageTo(ssw sswVar, ByteBuffer byteBuffer) {
        ByteReadPacketExtensions_jvmKt.readFully(sswVar, byteBuffer);
        byteBuffer.flip();
    }
}
