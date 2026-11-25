package io.ktor.utils.io.charsets;

import defpackage.em3;
import defpackage.k530;
import defpackage.ssw;
import defpackage.zgw;
import io.ktor.utils.io.core.internal.CharArraySequence;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u001a1\u0010\b\u001a\u00020\u0007*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\b\u001a\u00020\r*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\b\u0010\u000e\u001a'\u0010\u0013\u001a\u00020\u0012*\u00060\u000fj\u0002`\u00102\u0006\u0010\u0003\u001a\u00020\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0015\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a7\u0010\u0018\u001a\u00020\r*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Ljava/nio/charset/CharsetEncoder;", "Lio/ktor/utils/io/charsets/CharsetEncoder;", "", "input", "", "fromIndex", "toIndex", "Lssw;", "encode", "(Ljava/nio/charset/CharsetEncoder;Ljava/lang/CharSequence;II)Lssw;", "", "Lzgw;", "dst", "", "(Ljava/nio/charset/CharsetEncoder;[CIILzgw;)V", "Ljava/nio/charset/CharsetDecoder;", "Lio/ktor/utils/io/charsets/CharsetDecoder;", "max", "", "decode", "(Ljava/nio/charset/CharsetDecoder;Lssw;I)Ljava/lang/String;", "encodeArrayImpl", "(Ljava/nio/charset/CharsetEncoder;[CIILzgw;)I", RtspHeaders.Values.DESTINATION, "encodeToImpl", "(Ljava/nio/charset/CharsetEncoder;Lzgw;Ljava/lang/CharSequence;II)V", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EncodingKt {
    public static final String decode(CharsetDecoder charsetDecoder, ssw sswVar, int i) {
        charsetDecoder.getClass();
        sswVar.getClass();
        StringBuilder sb = new StringBuilder((int) Math.min(i, sswVar.getBuffer().d));
        CharsetJVMKt.decode(charsetDecoder, sswVar, sb, i);
        return sb.toString();
    }

    public static /* synthetic */ String decode$default(CharsetDecoder charsetDecoder, ssw sswVar, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return decode(charsetDecoder, sswVar, i);
    }

    public static final ssw encode(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        charSequence.getClass();
        em3 em3Var = new em3();
        encodeToImpl(charsetEncoder, em3Var, charSequence, i, i2);
        return em3Var;
    }

    public static /* synthetic */ ssw encode$default(CharsetEncoder charsetEncoder, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return encode(charsetEncoder, charSequence, i, i2);
    }

    public static final int encodeArrayImpl(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, zgw zgwVar) {
        charsetEncoder.getClass();
        cArr.getClass();
        zgwVar.getClass();
        int i3 = i2 - i;
        return CharsetJVMKt.encodeImpl(charsetEncoder, new CharArraySequence(cArr, i, i3), 0, i3, zgwVar);
    }

    public static final void encodeToImpl(CharsetEncoder charsetEncoder, zgw zgwVar, CharSequence charSequence, int i, int i2) {
        charsetEncoder.getClass();
        zgwVar.getClass();
        charSequence.getClass();
        if (i >= i2) {
            return;
        }
        do {
            int iEncodeImpl = CharsetJVMKt.encodeImpl(charsetEncoder, charSequence, i, i2, zgwVar);
            if (iEncodeImpl < 0) {
                k530.f("Check failed.");
                return;
            }
            i += iEncodeImpl;
        } while (i < i2);
    }

    public static final void encode(CharsetEncoder charsetEncoder, char[] cArr, int i, int i2, zgw zgwVar) {
        charsetEncoder.getClass();
        cArr.getClass();
        zgwVar.getClass();
        encodeArrayImpl(charsetEncoder, cArr, i, i2, zgwVar);
    }
}
