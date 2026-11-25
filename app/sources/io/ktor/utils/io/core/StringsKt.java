package io.ktor.utils.io.core;

import com.mapbox.maps.MapboxMap;
import defpackage.d6e;
import defpackage.d8j;
import defpackage.em3;
import defpackage.ghj;
import defpackage.lr6;
import defpackage.r3;
import defpackage.ssw;
import defpackage.v3;
import defpackage.v39;
import defpackage.zgw;
import io.ktor.http.ContentType;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import io.ktor.utils.io.charsets.EncodingKt;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import kotlin.Metadata;
import kotlin.text.Charsets;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a9\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0004*\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0010\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u0011\u001a)\u0010\u0013\u001a\u00020\u0000*\u00020\r2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a)\u0010\u0016\u001a\u00020\u0000*\u00020\r2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\u0014\u001a'\u0010\u0018\u001a\u00020\u0000*\u00020\r2\u0006\u0010\u0017\u001a\u00020\b2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a;\u0010 \u001a\u00020\u001f*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b \u0010!\u001a;\u0010 \u001a\u00020\u001f*\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\"2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\b2\f\b\u0002\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b \u0010#\u001a\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, d2 = {"", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "charset", "", "toByteArray", "(Ljava/lang/String;Ljava/nio/charset/Charset;)[B", "bytes", "", MapboxMap.QFE_OFFSET, "length", "String", "([BIILjava/nio/charset/Charset;)Ljava/lang/String;", "Lssw;", "readBytes", "(Lssw;)[B", "count", "(Lssw;I)[B", "max", "readText", "(Lssw;Ljava/nio/charset/Charset;I)Ljava/lang/String;", "n", "readTextExact", "charactersCount", "readTextExactCharacters", "(Lssw;ILjava/nio/charset/Charset;)Ljava/lang/String;", "Lzgw;", "", ContentType.Text.TYPE, "fromIndex", "toIndex", "", "writeText", "(Lzgw;Ljava/lang/CharSequence;IILjava/nio/charset/Charset;)V", "", "(Lzgw;[CIILjava/nio/charset/Charset;)V", "", "prematureEndOfStreamToReadChars", "(I)Ljava/lang/Void;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StringsKt {
    @v39
    public static final String String(byte[] bArr, int i, int i2, Charset charset) {
        bArr.getClass();
        charset.getClass();
        if (charset.equals(Charsets.UTF_8)) {
            return c.k(bArr, i, i2 + i);
        }
        em3 em3Var = new em3();
        BytePacketBuilderKt.writeFully(em3Var, bArr, i, i2);
        return readText$default(em3Var, charset, 0, 2, null);
    }

    public static /* synthetic */ String String$default(byte[] bArr, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        return String(bArr, i, i2, charset);
    }

    private static final Void prematureEndOfStreamToReadChars(int i) throws EOFException {
        throw new EOFException(d6e.h(i, "Not enough input bytes to read ", " characters."));
    }

    @v39
    public static final byte[] readBytes(ssw sswVar) {
        sswVar.getClass();
        return d8j.N(sswVar);
    }

    public static final String readText(ssw sswVar, Charset charset, int i) {
        sswVar.getClass();
        charset.getClass();
        if (!charset.equals(Charsets.UTF_8)) {
            return EncodingKt.decode(charset.newDecoder(), sswVar, i);
        }
        if (i == Integer.MAX_VALUE) {
            return ghj.N(sswVar);
        }
        long jMin = Math.min(sswVar.getBuffer().d, i);
        sswVar.n(jMin);
        return ghj.H(sswVar.getBuffer(), jMin);
    }

    public static /* synthetic */ String readText$default(ssw sswVar, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readText(sswVar, charset, i);
    }

    @v39
    public static final String readTextExact(ssw sswVar, Charset charset, int i) {
        sswVar.getClass();
        charset.getClass();
        return readTextExactCharacters(sswVar, i, charset);
    }

    public static /* synthetic */ String readTextExact$default(ssw sswVar, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExact(sswVar, charset, i);
    }

    public static final String readTextExactCharacters(ssw sswVar, int i, Charset charset) throws EOFException {
        sswVar.getClass();
        charset.getClass();
        String text = readText(sswVar, charset, i);
        if (text.length() >= i) {
            return text;
        }
        prematureEndOfStreamToReadChars(i);
        lr6.f();
        return null;
    }

    public static /* synthetic */ String readTextExactCharacters$default(ssw sswVar, int i, Charset charset, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            charset = Charsets.UTF_8;
        }
        return readTextExactCharacters(sswVar, i, charset);
    }

    public static final byte[] toByteArray(String str, Charset charset) {
        str.getClass();
        charset.getClass();
        Charset charset2 = Charsets.UTF_8;
        if (!charset.equals(charset2)) {
            return CharsetJVMKt.encodeToByteArray(charset.newEncoder(), str, 0, str.length());
        }
        int length = str.length();
        r3 r3Var = v3.b;
        int length2 = str.length();
        r3Var.getClass();
        r3.a(0, length, length2);
        CharsetEncoder charsetEncoderNewEncoder = charset2.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        ByteBuffer byteBufferEncode = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).encode(CharBuffer.wrap(str, 0, length));
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            int iRemaining = byteBufferEncode.remaining();
            byte[] bArrArray = byteBufferEncode.array();
            bArrArray.getClass();
            if (iRemaining == bArrArray.length) {
                byte[] bArrArray2 = byteBufferEncode.array();
                bArrArray2.getClass();
                return bArrArray2;
            }
        }
        byte[] bArr = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr);
        return bArr;
    }

    public static /* synthetic */ byte[] toByteArray$default(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return toByteArray(str, charset);
    }

    public static final void writeText(zgw zgwVar, char[] cArr, int i, int i2, Charset charset) {
        zgwVar.getClass();
        cArr.getClass();
        charset.getClass();
        if (charset == Charsets.UTF_8) {
            ghj.T(zgwVar, c.i(cArr, i, i + i2), 0, i2 - i);
        } else {
            EncodingKt.encode(charset.newEncoder(), cArr, i, i2, zgwVar);
        }
    }

    public static /* synthetic */ void writeText$default(zgw zgwVar, CharSequence charSequence, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        writeText(zgwVar, charSequence, i, i2, charset);
    }

    @v39
    public static final byte[] readBytes(ssw sswVar, int i) {
        sswVar.getClass();
        return d8j.O(sswVar, i);
    }

    public static /* synthetic */ void writeText$default(zgw zgwVar, char[] cArr, int i, int i2, Charset charset, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        if ((i3 & 8) != 0) {
            charset = Charsets.UTF_8;
        }
        writeText(zgwVar, cArr, i, i2, charset);
    }

    public static final void writeText(zgw zgwVar, CharSequence charSequence, int i, int i2, Charset charset) {
        zgwVar.getClass();
        charSequence.getClass();
        charset.getClass();
        if (charset == Charsets.UTF_8) {
            ghj.T(zgwVar, charSequence.toString(), i, i2);
        } else {
            EncodingKt.encodeToImpl(charset.newEncoder(), zgwVar, charSequence, i, i2);
        }
    }
}
