package io.ktor.utils.io.core;

import com.mapbox.maps.MapboxMap;
import defpackage.em3;
import defpackage.ssw;
import defpackage.v39;
import defpackage.zgw;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.utils.io.DeprecationKt;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.nio.charset.Charset;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a-\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\f\u001a\u00020\u000b*\u00020\u0000¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0012\u001a\u00020\b*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016\"\u001b\u0010\u001b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018*\u001a\b\u0007\u0010\u0001\"\u00020\u00002\u00020\u0000B\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e¨\u0006\u001f"}, d2 = {"Lzgw;", "BytePacketBuilder", "()Lzgw;", "", "value", "", "startIndex", "endIndex", "", RtspHeaders.Values.APPEND, "(Lzgw;Ljava/lang/CharSequence;II)V", "Lssw;", "build", "(Lzgw;)Lssw;", "", "buffer", MapboxMap.QFE_OFFSET, "length", "writeFully", "(Lzgw;[BII)V", "packet", "writePacket", "(Lzgw;Lssw;)V", "getSize", "(Lzgw;)I", "getSize$annotations", "(Lzgw;)V", ContentDisposition.Parameters.Size, "Lv39;", ContentType.Message.TYPE, DeprecationKt.IO_DEPRECATION_MESSAGE, "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BytePacketBuilderKt {
    public static final zgw BytePacketBuilder() {
        return new em3();
    }

    public static final void append(zgw zgwVar, CharSequence charSequence, int i, int i2) {
        zgwVar.getClass();
        charSequence.getClass();
        StringsKt.writeText$default(zgwVar, charSequence, i, i2, (Charset) null, 8, (Object) null);
    }

    public static /* synthetic */ void append$default(zgw zgwVar, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        append(zgwVar, charSequence, i, i2);
    }

    public static final ssw build(zgw zgwVar) {
        zgwVar.getClass();
        return zgwVar.getBuffer();
    }

    public static final int getSize(zgw zgwVar) {
        zgwVar.getClass();
        return (int) zgwVar.getBuffer().d;
    }

    public static final void writeFully(zgw zgwVar, byte[] bArr, int i, int i2) {
        zgwVar.getClass();
        bArr.getClass();
        zgwVar.write(bArr, i, i2 + i);
    }

    public static /* synthetic */ void writeFully$default(zgw zgwVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        writeFully(zgwVar, bArr, i, i2);
    }

    public static final void writePacket(zgw zgwVar, ssw sswVar) {
        zgwVar.getClass();
        sswVar.getClass();
        zgwVar.V(sswVar);
    }

    @v39
    public static /* synthetic */ void BytePacketBuilder$annotations() {
    }

    public static /* synthetic */ void getSize$annotations(zgw zgwVar) {
    }
}
