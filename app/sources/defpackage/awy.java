package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class awy extends m23 {
    public final /* synthetic */ byte i;

    public /* synthetic */ awy(byte b) {
        this.i = b;
    }

    public static void m(int i, ByteBuffer byteBuffer) {
        float f = (float) (((double) i) * 4.656612875245797E-10d);
        byteBuffer.putInt(Float.isNaN(f) ? 0 : Float.floatToIntBits(f));
    }

    @Override // defpackage.m23
    public final ld2 a(ld2 ld2Var) throws AudioProcessor$UnhandledAudioFormatException {
        switch (this.i) {
            case 0:
                int i = ld2Var.c;
                if (va20.M(i)) {
                    return i != 4 ? new ld2(ld2Var.a, ld2Var.b, 4) : ld2.e;
                }
                throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
            default:
                int i2 = ld2Var.c;
                if (va20.M(i2)) {
                    return i2 != 2 ? new ld2(ld2Var.a, ld2Var.b, 2) : ld2.e;
                }
                throw new AudioProcessor$UnhandledAudioFormatException(ld2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050  */
    @Override // defpackage.nd2
    public final void e(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferL;
        switch (this.i) {
            case 0:
                int iPosition = byteBuffer.position();
                int iLimit = byteBuffer.limit();
                int i = iLimit - iPosition;
                int i2 = this.b.c;
                if (i2 == 2) {
                    byteBufferL = l(i * 2);
                    while (iPosition < iLimit) {
                        m(byteBuffer.getShort(iPosition) << 16, byteBufferL);
                        iPosition += 2;
                    }
                } else if (i2 == 3) {
                    byteBufferL = l(i * 4);
                    while (iPosition < iLimit) {
                        m(((byteBuffer.get(iPosition) & 255) - 128) << 24, byteBufferL);
                        iPosition++;
                    }
                } else if (i2 == 21) {
                    byteBufferL = l((i / 3) * 4);
                    while (iPosition < iLimit) {
                        m(j62.K(byteBuffer.get(iPosition + 2), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition), (byte) 0), byteBufferL);
                        iPosition += 3;
                    }
                } else if (i2 == 22) {
                    byteBufferL = l(i);
                    while (iPosition < iLimit) {
                        m(byteBuffer.getInt(iPosition), byteBufferL);
                        iPosition += 4;
                    }
                } else if (i2 == 268435456) {
                    byteBufferL = l(i * 2);
                    while (iPosition < iLimit) {
                        m(Short.reverseBytes(byteBuffer.getShort(iPosition)) << 16, byteBufferL);
                        iPosition += 2;
                    }
                } else if (i2 == 1342177280) {
                    byteBufferL = l((i / 3) * 4);
                    while (iPosition < iLimit) {
                        m(j62.K(byteBuffer.get(iPosition), byteBuffer.get(iPosition + 1), byteBuffer.get(iPosition + 2), (byte) 0), byteBufferL);
                        iPosition += 3;
                    }
                } else if (i2 == 1610612736) {
                    byteBufferL = l(i);
                    while (iPosition < iLimit) {
                        m(Integer.reverseBytes(byteBuffer.getInt(iPosition)), byteBufferL);
                        iPosition += 4;
                    }
                } else if (i2 == 1879048192) {
                    byteBufferL = l(i / 2);
                    while (iPosition < iLimit) {
                        byteBufferL.putFloat((float) byteBuffer.getDouble(iPosition));
                        iPosition += 8;
                    }
                } else if (i2 == 1895825408) {
                    byteBufferL = l(i);
                    while (iPosition < iLimit) {
                        byteBufferL.putFloat(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition))));
                        iPosition += 4;
                    }
                } else if (i2 != 1912602624) {
                    ea20.q();
                } else {
                    byteBufferL = l(i / 2);
                    while (iPosition < iLimit) {
                        byteBufferL.putFloat((float) Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition))));
                        iPosition += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                byteBufferL.flip();
                break;
            default:
                int iPosition2 = byteBuffer.position();
                int iLimit2 = byteBuffer.limit();
                int i3 = iLimit2 - iPosition2;
                int i4 = this.b.c;
                if (i4 == 3) {
                    i3 *= 2;
                } else if (i4 == 4) {
                    i3 /= 2;
                } else if (i4 == 21) {
                    i3 = (i3 / 3) * 2;
                } else if (i4 == 22) {
                    i3 /= 2;
                } else if (i4 != 268435456) {
                    if (i4 == 1342177280) {
                        i3 = (i3 / 3) * 2;
                    } else if (i4 == 1610612736) {
                        i3 /= 2;
                    } else {
                        if (i4 != 1879048192) {
                            if (i4 == 1895825408) {
                                i3 /= 2;
                            } else if (i4 != 1912602624) {
                                ea20.q();
                            }
                        }
                        i3 /= 4;
                    }
                }
                ByteBuffer byteBufferL2 = l(i3);
                int i5 = this.b.c;
                if (i5 == 3) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put((byte) 0);
                        byteBufferL2.put((byte) ((byteBuffer.get(iPosition2) & 255) - 128));
                        iPosition2++;
                    }
                } else if (i5 == 4) {
                    while (iPosition2 < iLimit2) {
                        short sI = (short) (va20.i(byteBuffer.getFloat(iPosition2), -1.0f, 1.0f) * 32767.0f);
                        byteBufferL2.put((byte) (sI & Http2CodecUtil.MAX_UNSIGNED_BYTE));
                        byteBufferL2.put((byte) ((sI >> 8) & 255));
                        iPosition2 += 4;
                    }
                } else if (i5 == 21) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 1));
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 2));
                        iPosition2 += 3;
                    }
                } else if (i5 == 22) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 2));
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 3));
                        iPosition2 += 4;
                    }
                } else if (i5 == 268435456) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 1));
                        byteBufferL2.put(byteBuffer.get(iPosition2));
                        iPosition2 += 2;
                    }
                } else if (i5 == 1342177280) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 1));
                        byteBufferL2.put(byteBuffer.get(iPosition2));
                        iPosition2 += 3;
                    }
                } else if (i5 == 1610612736) {
                    while (iPosition2 < iLimit2) {
                        byteBufferL2.put(byteBuffer.get(iPosition2 + 1));
                        byteBufferL2.put(byteBuffer.get(iPosition2));
                        iPosition2 += 4;
                    }
                } else if (i5 == 1879048192) {
                    while (iPosition2 < iLimit2) {
                        short sMax = (short) (Math.max(-1.0d, Math.min(byteBuffer.getDouble(iPosition2), 1.0d)) * 32767.0d);
                        byteBufferL2.put((byte) (sMax & Http2CodecUtil.MAX_UNSIGNED_BYTE));
                        byteBufferL2.put((byte) ((sMax >> 8) & 255));
                        iPosition2 += 8;
                    }
                } else if (i5 == 1895825408) {
                    while (iPosition2 < iLimit2) {
                        short sI2 = (short) (va20.i(Float.intBitsToFloat(Integer.reverseBytes(byteBuffer.getInt(iPosition2))), -1.0f, 1.0f) * 32767.0f);
                        byteBufferL2.put((byte) (sI2 & Http2CodecUtil.MAX_UNSIGNED_BYTE));
                        byteBufferL2.put((byte) ((sI2 >> 8) & 255));
                        iPosition2 += 4;
                    }
                } else if (i5 != 1912602624) {
                    ea20.q();
                } else {
                    while (iPosition2 < iLimit2) {
                        short sMax2 = (short) (Math.max(-1.0d, Math.min(Double.longBitsToDouble(Long.reverseBytes(byteBuffer.getLong(iPosition2))), 1.0d)) * 32767.0d);
                        byteBufferL2.put((byte) (sMax2 & Http2CodecUtil.MAX_UNSIGNED_BYTE));
                        byteBufferL2.put((byte) ((sMax2 >> 8) & 255));
                        iPosition2 += 8;
                    }
                }
                byteBuffer.position(byteBuffer.limit());
                byteBufferL2.flip();
                break;
        }
    }
}
