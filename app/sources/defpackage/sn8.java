package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sn8 implements qbg {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(rn8 rn8Var, lwh lwhVar) {
        try {
            int iO = rn8Var.o();
            if ((iO & 65496) == 65496 || iO == 19789 || iO == 18761) {
                int iG = g(rn8Var);
                if (iG != -1) {
                    byte[] bArr = (byte[]) lwhVar.d(iG, byte[].class);
                    try {
                        return h(rn8Var, bArr, iG);
                    } finally {
                        lwhVar.i(bArr);
                    }
                }
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                    return -1;
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + iO);
                return -1;
            }
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
        }
        return -1;
    }

    public static ImageHeaderParser$ImageType f(rn8 rn8Var) {
        try {
            int iO = rn8Var.o();
            if (iO == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iT = (iO << 8) | rn8Var.T();
            if (iT == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iT2 = (iT << 8) | rn8Var.T();
            if (iT2 == -1991225785) {
                rn8Var.skip(21L);
                try {
                    return rn8Var.T() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iT2 == 1380533830) {
                rn8Var.skip(4L);
                if (((rn8Var.o() << 16) | rn8Var.o()) != 1464156752) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int iO2 = (rn8Var.o() << 16) | rn8Var.o();
                if ((iO2 & (-256)) != 1448097792) {
                    return ImageHeaderParser$ImageType.UNKNOWN;
                }
                int i = iO2 & 255;
                if (i != 88) {
                    if (i != 76) {
                        return ImageHeaderParser$ImageType.WEBP;
                    }
                    rn8Var.skip(4L);
                    return (rn8Var.T() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
                }
                rn8Var.skip(4L);
                short sT = rn8Var.T();
                if ((sT & 2) != 0) {
                    return ImageHeaderParser$ImageType.ANIMATED_WEBP;
                }
                return (sT & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            if (((rn8Var.o() << 16) | rn8Var.o()) != 1718909296) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iO3 = (rn8Var.o() << 16) | rn8Var.o();
            if (iO3 == 1635150195) {
                return ImageHeaderParser$ImageType.ANIMATED_AVIF;
            }
            int i2 = 0;
            boolean z = iO3 == 1635150182;
            rn8Var.skip(4L);
            int i3 = iT2 - 16;
            if (i3 % 4 == 0) {
                while (i2 < 5 && i3 > 0) {
                    int iO4 = (rn8Var.o() << 16) | rn8Var.o();
                    if (iO4 == 1635150195) {
                        return ImageHeaderParser$ImageType.ANIMATED_AVIF;
                    }
                    if (iO4 == 1635150182) {
                        z = true;
                    }
                    i2++;
                    i3 -= 4;
                }
            }
            return z ? ImageHeaderParser$ImageType.AVIF : ImageHeaderParser$ImageType.UNKNOWN;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(rn8 rn8Var) {
        short sT;
        int iO;
        long j;
        long jSkip;
        do {
            short sT2 = rn8Var.T();
            if (sT2 == 255) {
                sT = rn8Var.T();
                if (sT != 218) {
                    if (sT != 217) {
                        iO = rn8Var.o() - 2;
                        if (sT == 225) {
                            return iO;
                        }
                        j = iO;
                        jSkip = rn8Var.skip(j);
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                        return -1;
                    }
                }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unknown segmentId=" + ((int) sT2));
                return -1;
            }
            return -1;
        } while (jSkip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder sbS = d6e.s(sT, iO, "Unable to skip enough data, type: ", ", wanted to skip: ", ", but actually skipped: ");
            sbS.append(jSkip);
            Log.d("DfltImageHeaderParser", sbS.toString());
        }
        return -1;
    }

    public static int h(rn8 rn8Var, byte[] bArr, int i) {
        ByteOrder byteOrder;
        int iF = rn8Var.F(i, bArr);
        short s = -1;
        if (iF == i) {
            int i2 = 0;
            byte[] bArr2 = a;
            boolean z = bArr != null && i > bArr2.length;
            if (z) {
                for (int i3 = 0; i3 < bArr2.length; i3++) {
                    if (bArr[i3] != bArr2[i3]) {
                        z = false;
                        break;
                    }
                }
            }
            if (!z) {
                if (!Log.isLoggable("DfltImageHeaderParser", 3)) {
                    return -1;
                }
                Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
                return -1;
            }
            ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
            short s2 = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
            if (s2 != 18761) {
                if (s2 != 19789 && Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Unknown endianness = " + ((int) s2));
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer.order(byteOrder);
            int i4 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
            int i5 = i4 + 6;
            short s3 = byteBuffer.remaining() - i5 >= 2 ? byteBuffer.getShort(i5) : (short) -1;
            while (i2 < s3) {
                int i6 = (i2 * 12) + i4 + 8;
                short s4 = byteBuffer.remaining() - i6 >= 2 ? byteBuffer.getShort(i6) : s;
                if (s4 != 274) {
                    s = s;
                } else {
                    int i7 = i6 + 2;
                    short s5 = byteBuffer.remaining() - i7 >= 2 ? byteBuffer.getShort(i7) : s;
                    if (s5 < 1 || s5 > 12) {
                        s = s;
                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Got invalid format code = " + ((int) s5));
                        }
                    } else {
                        int i8 = i6 + 4;
                        int i9 = byteBuffer.remaining() - i8 >= 4 ? byteBuffer.getInt(i8) : s;
                        if (i9 < 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Negative tiff component count");
                            }
                            s = s;
                        } else {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder sbS = d6e.s(i2, s4, "Got tagIndex=", " tagType=", " formatCode=");
                                sbS.append((int) s5);
                                sbS.append(" componentCount=");
                                sbS.append(i9);
                                Log.d("DfltImageHeaderParser", sbS.toString());
                            }
                            int i10 = i9 + b[s5];
                            if (i10 <= 4) {
                                int i11 = i6 + 8;
                                if (i11 >= 0 && i11 <= byteBuffer.remaining()) {
                                    if (i10 >= 0 && i10 + i11 <= byteBuffer.remaining()) {
                                        return byteBuffer.remaining() - i11 >= 2 ? byteBuffer.getShort(i11) : s;
                                    }
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal number of bytes for TI tag data tagType=" + ((int) s4));
                                    }
                                } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                    Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i11 + " tagType=" + ((int) s4));
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                Log.d("DfltImageHeaderParser", "Got byte count > 4, not orientation, continuing, formatCode=" + ((int) s5));
                            }
                        }
                    }
                }
                i2++;
                s = s;
            }
        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + iF);
            return -1;
        }
        return s;
    }

    @Override // defpackage.qbg
    public final int a(InputStream inputStream, lwh lwhVar) {
        owm owmVar = new owm(inputStream, (byte) 16);
        mcj.I(lwhVar, "Argument must not be null");
        return e(owmVar, lwhVar);
    }

    @Override // defpackage.qbg
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        mcj.I(byteBuffer, "Argument must not be null");
        return f(new mpd(byteBuffer));
    }

    @Override // defpackage.qbg
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new owm(inputStream, (byte) 16));
    }

    @Override // defpackage.qbg
    public final int d(ByteBuffer byteBuffer, lwh lwhVar) {
        mpd mpdVar = new mpd(byteBuffer);
        mcj.I(lwhVar, "Argument must not be null");
        return e(mpdVar, lwhVar);
    }
}
