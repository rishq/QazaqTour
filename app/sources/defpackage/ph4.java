package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ph4 extends m23 {
    public lfg i;
    public lfg j;

    @Override // defpackage.m23
    public final ld2 a(ld2 ld2Var) throws AudioProcessor$UnhandledAudioFormatException {
        int i = ld2Var.c;
        lfg lfgVar = this.i;
        if (lfgVar == null) {
            return ld2.e;
        }
        int i2 = ld2Var.b;
        if (!va20.M(i)) {
            throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
        }
        int i3 = lfgVar.c;
        boolean z = i2 != i3;
        int i4 = 0;
        while (i4 < i3) {
            int iA = lfgVar.a(i4);
            if (iA >= i2) {
                throw new AudioProcessor$UnhandledAudioFormatException("Channel map (" + lfgVar + ") trying to access non-existent input channel.", ld2Var);
            }
            z |= iA != i4;
            i4++;
        }
        return z ? new ld2(ld2Var.a, i3, i) : ld2.e;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:36:0x0088  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00df  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:65:0x0117  */
    @Override // defpackage.nd2
    public final void e(ByteBuffer byteBuffer) {
        ByteOrder byteOrderOrder;
        ByteOrder byteOrder;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        lfg lfgVar = this.j;
        lfgVar.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferL = l(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i5 = 0; i5 < lfgVar.c; i5++) {
                int iT = (va20.t(this.b.c) * lfgVar.a(i5)) + iPosition;
                int i6 = this.b.c;
                if (i6 == 2) {
                    byteBufferL.putShort(byteBuffer.getShort(iT));
                } else if (i6 == 3) {
                    byteBufferL.put(byteBuffer.get(iT));
                } else if (i6 == 4) {
                    byteBufferL.putFloat(byteBuffer.getFloat(iT));
                } else if (i6 == 21) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i = iT;
                    } else {
                        i = iT + 2;
                    }
                    byte b = byteBuffer.get(i);
                    byte b2 = byteBuffer.get(iT + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iT += 2;
                    }
                    i2 = ((((b << 24) & (-16777216)) | ((b2 << 16) & 16711680)) | ((byteBuffer.get(iT) << 8) & 65280)) >> 8;
                    if ((i2 & (-16777216)) != 0 || (i2 & (-8388608)) == -8388608) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ln1.u("Value out of range of 24-bit integer: %s", Integer.toHexString(i2), z);
                    ln1.w(byteBufferL.remaining() >= 3);
                    if (byteBufferL.order() == byteOrder) {
                        i3 = (i2 & 16711680) >> 16;
                    } else {
                        i3 = i2 & 255;
                    }
                    byte b3 = (byte) i3;
                    byte b4 = (byte) ((i2 & 65280) >> 8);
                    if (byteBufferL.order() == byteOrder) {
                        i4 = i2 & 255;
                    } else {
                        i4 = (i2 & 16711680) >> 16;
                    }
                    byteBufferL.put(b3).put(b4).put((byte) i4);
                } else if (i6 == 22) {
                    byteBufferL.putInt(byteBuffer.getInt(iT));
                } else if (i6 == 268435456) {
                    byteBufferL.putShort(byteBuffer.getShort(iT));
                } else if (i6 == 1342177280) {
                    byteOrderOrder = byteBuffer.order();
                    byteOrder = ByteOrder.BIG_ENDIAN;
                    if (byteOrderOrder == byteOrder) {
                        i = iT;
                    } else {
                        i = iT + 2;
                    }
                    byte b5 = byteBuffer.get(i);
                    byte b6 = byteBuffer.get(iT + 1);
                    if (byteBuffer.order() == byteOrder) {
                        iT += 2;
                    }
                    i2 = ((((b5 << 24) & (-16777216)) | ((b6 << 16) & 16711680)) | ((byteBuffer.get(iT) << 8) & 65280)) >> 8;
                    if ((i2 & (-16777216)) != 0) {
                        z = true;
                    } else {
                        z = true;
                    }
                    ln1.u("Value out of range of 24-bit integer: %s", Integer.toHexString(i2), z);
                    ln1.w(byteBufferL.remaining() >= 3);
                    if (byteBufferL.order() == byteOrder) {
                        i3 = (i2 & 16711680) >> 16;
                    } else {
                        i3 = i2 & 255;
                    }
                    byte b7 = (byte) i3;
                    byte b8 = (byte) ((i2 & 65280) >> 8);
                    if (byteBufferL.order() == byteOrder) {
                        i4 = i2 & 255;
                    } else {
                        i4 = (i2 & 16711680) >> 16;
                    }
                    byteBufferL.put(b7).put(b8).put((byte) i4);
                } else if (i6 != 1610612736) {
                    if (i6 != 1879048192) {
                        if (i6 == 1895825408) {
                            byteBufferL.putFloat(byteBuffer.getFloat(iT));
                        } else if (i6 != 1912602624) {
                            i1f.s(this.b.c, "Unexpected encoding: ");
                            return;
                        }
                    }
                    byteBufferL.putDouble(byteBuffer.getDouble(iT));
                } else {
                    byteBufferL.putInt(byteBuffer.getInt(iT));
                }
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferL.flip();
    }

    @Override // defpackage.m23
    public final void i() {
        this.j = this.i;
    }

    @Override // defpackage.m23
    public final void k() {
        this.j = null;
        this.i = null;
    }
}
