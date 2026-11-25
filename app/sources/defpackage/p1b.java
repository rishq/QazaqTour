package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p1b extends FilterOutputStream {
    public static final byte[] h = "Exif\u0000\u0000".getBytes(v0b.d);
    public final c1b b;
    public final byte[] c;
    public final ByteBuffer d;
    public byte e;
    public int f;
    public int g;

    public p1b(ByteArrayOutputStream byteArrayOutputStream, c1b c1bVar) {
        super(new BufferedOutputStream(byteArrayOutputStream, AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM));
        this.c = new byte[1];
        this.d = ByteBuffer.allocate(4);
        this.e = (byte) 0;
        this.b = c1bVar;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        c1b c1bVar;
        int i3 = i;
        int i4 = i2;
        while (true) {
            int i5 = this.f;
            if ((i5 <= 0 && this.g <= 0 && this.e == 2) || i4 <= 0) {
                break;
            }
            if (i5 > 0) {
                int iMin = Math.min(i4, i5);
                i4 -= iMin;
                this.f -= iMin;
                i3 += iMin;
            }
            int i6 = this.g;
            if (i6 > 0) {
                int iMin2 = Math.min(i4, i6);
                ((FilterOutputStream) this).out.write(bArr, i3, iMin2);
                i4 -= iMin2;
                this.g -= iMin2;
                i3 += iMin2;
            }
            if (i4 == 0) {
                return;
            }
            byte b = this.e;
            int i7 = 4;
            ByteBuffer byteBuffer = this.d;
            if (b == 0) {
                int iMin3 = Math.min(i4, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i3, iMin3);
                i3 += iMin3;
                i4 -= iMin3;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    k530.n("Not a valid jpeg image, cannot write exif");
                    return;
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                this.e = (byte) 1;
                byteBuffer.rewind();
                OutputStream outputStream = ((FilterOutputStream) this).out;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                kr3 kr3Var = new kr3(outputStream);
                kr3Var.s0((short) -31);
                int[] iArr = new int[4];
                int[] iArr2 = new int[4];
                q1b[] q1bVarArr = c1b.b;
                int i8 = 0;
                while (true) {
                    c1bVar = this.b;
                    if (i8 >= i7) {
                        break;
                    }
                    q1b q1bVar = q1bVarArr[i8];
                    int i9 = 0;
                    while (true) {
                        q1b[] q1bVarArr2 = c1b.b;
                        if (i9 < i7) {
                            c1bVar.a(i9).remove(q1bVar.b);
                            i9++;
                            i7 = 4;
                        }
                    }
                    i8++;
                    i7 = 4;
                }
                Map mapA = c1bVar.a(1);
                ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
                if (!mapA.isEmpty()) {
                    c1bVar.a(0).put(c1b.b[1].b, v0b.a(0L, byteOrder2));
                }
                if (!c1bVar.a(2).isEmpty()) {
                    c1bVar.a(0).put(c1b.b[2].b, v0b.a(0L, byteOrder2));
                }
                if (!c1bVar.a(3).isEmpty()) {
                    c1bVar.a(1).put(c1b.b[3].b, v0b.a(0L, byteOrder2));
                }
                int i10 = 0;
                while (true) {
                    q1b[] q1bVarArr3 = c1b.b;
                    if (i10 >= 4) {
                        break;
                    }
                    Iterator it = c1bVar.a(i10).entrySet().iterator();
                    int i11 = 0;
                    while (it.hasNext()) {
                        v0b v0bVar = (v0b) ((Map.Entry) it.next()).getValue();
                        int i12 = v0b.f[v0bVar.a] * v0bVar.b;
                        if (i12 > 4) {
                            i11 += i12;
                        }
                    }
                    iArr2[i10] = iArr2[i10] + i11;
                    i10++;
                }
                int i13 = 0;
                int size = 8;
                while (true) {
                    q1b[] q1bVarArr4 = c1b.b;
                    if (i13 >= 4) {
                        break;
                    }
                    if (!c1bVar.a(i13).isEmpty()) {
                        iArr[i13] = size;
                        size += (c1bVar.a(i13).size() * 12) + 6 + iArr2[i13];
                    }
                    i13++;
                }
                int i14 = size + 8;
                if (!c1bVar.a(1).isEmpty()) {
                    c1bVar.a(0).put(c1b.b[1].b, v0b.a(iArr[1], byteOrder2));
                }
                if (!c1bVar.a(2).isEmpty()) {
                    c1bVar.a(0).put(c1b.b[2].b, v0b.a(iArr[2], byteOrder2));
                }
                if (!c1bVar.a(3).isEmpty()) {
                    c1bVar.a(1).put(c1b.b[3].b, v0b.a(iArr[3], byteOrder2));
                }
                kr3Var.s0((short) i14);
                kr3Var.write(h);
                ByteOrder byteOrder3 = ByteOrder.BIG_ENDIAN;
                kr3Var.s0((short) 19789);
                kr3Var.s0((short) 42);
                kr3Var.writeInt(8);
                int i15 = 0;
                while (true) {
                    q1b[] q1bVarArr5 = c1b.b;
                    if (i15 >= 4) {
                        break;
                    }
                    if (!c1bVar.a(i15).isEmpty()) {
                        kr3Var.s0((short) c1bVar.a(i15).size());
                        int size2 = (c1bVar.a(i15).size() * 12) + iArr[i15] + 2 + 4;
                        for (Map.Entry entry : c1bVar.a(i15).entrySet()) {
                            q1b q1bVar2 = (q1b) ((HashMap) z0b.e.get(i15)).get(entry.getKey());
                            oo3.C(q1bVar2, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                            char c = q1bVar2.a;
                            v0b v0bVar2 = (v0b) entry.getValue();
                            int[] iArr3 = v0b.f;
                            byte b2 = v0bVar2.a;
                            int i16 = v0bVar2.b;
                            int i17 = iArr3[b2] * i16;
                            kr3Var.s0((short) c);
                            kr3Var.s0(v0bVar2.a);
                            kr3Var.writeInt(i16);
                            if (i17 > 4) {
                                kr3Var.writeInt(size2);
                                size2 += i17;
                            } else {
                                kr3Var.write(v0bVar2.c);
                                if (i17 < 4) {
                                    for (int i18 = 4; i17 < i18; i18 = 4) {
                                        kr3Var.b.write(0);
                                        i17++;
                                    }
                                }
                            }
                        }
                        kr3Var.writeInt(0);
                        Iterator it2 = c1bVar.a(i15).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = ((v0b) ((Map.Entry) it2.next()).getValue()).c;
                            if (bArr2.length > 4) {
                                kr3Var.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                    i15++;
                }
                ByteOrder byteOrder4 = ByteOrder.BIG_ENDIAN;
            } else if (b != 1) {
                continue;
            } else {
                int iMin4 = Math.min(i4, 4 - byteBuffer.position());
                byteBuffer.put(bArr, i3, iMin4);
                i3 += iMin4;
                i4 -= iMin4;
                if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                    byteBuffer.rewind();
                }
                if (byteBuffer.position() < 4) {
                    return;
                }
                byteBuffer.rewind();
                short s = byteBuffer.getShort();
                if (s == -31) {
                    this.f = (byteBuffer.getShort() & 65535) - 2;
                    this.e = (byte) 2;
                } else if (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.g = (byteBuffer.getShort() & 65535) - 2;
                } else {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.e = (byte) 2;
                }
                byteBuffer.rewind();
            }
        }
        if (i4 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i3, i4);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.c;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
