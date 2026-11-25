package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.protobuf.InvalidProtocolBufferException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ga20 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ga20(byte b) {
        this.a = b;
    }

    public static final void a(boolean z, fat fatVar, lly llyVar, rk5 rk5Var, int i) {
        int i2;
        fny fnyVarH;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1344558920);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.f(fatVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(llyVar) ? 256 : 128;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 & 14;
            boolean zH = (i3 == 4) | wceVar.h(llyVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new qgv(llyVar, z);
                wceVar.R0(objO0);
            }
            aky akyVar = (aky) objO0;
            boolean zJ = wceVar.j(llyVar) | (i3 == 4);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new mly(llyVar, z);
                wceVar.R0(objO1);
            }
            g2o g2oVar = (g2o) objO1;
            boolean zG = tny.g(llyVar.l().b);
            int i4 = (int) (z ? llyVar.l().b >> 32 : llyVar.l().b & 4294967295L);
            x5i x5iVar = llyVar.d;
            float fA = (x5iVar == null || (fnyVarH = x5iVar.h()) == null) ? 0.0f : cny.a(fnyVarH.a, i4);
            boolean zJ2 = wceVar.j(akyVar);
            Object objO2 = wceVar.o0();
            if (zJ2 || objO2 == pk5Var) {
                objO2 = new rfv(akyVar, b);
                wceVar.R0(objO2);
            }
            coj.p(g2oVar, z, fatVar, zG, 0L, fA, owx.a(l7l.b, akyVar, (PointerInputEventHandler) objO2), wceVar, (i2 << 3) & 1008);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf(z, (Object) fatVar, (Object) llyVar, i, (byte) 16);
        }
    }

    public static void c(View view, rn20 rn20Var) {
        WeakHashMap weakHashMap = tj20.a;
        int paddingStart = view.getPaddingStart();
        int paddingTop = view.getPaddingTop();
        int paddingEnd = view.getPaddingEnd();
        int paddingBottom = view.getPaddingBottom();
        sn20 sn20Var = new sn20();
        sn20Var.a = paddingStart;
        sn20Var.b = paddingTop;
        sn20Var.c = paddingEnd;
        sn20Var.d = paddingBottom;
        lj20.c(view, new fzq(rn20Var, sn20Var, (byte) 25));
        if (view.isAttachedToWindow()) {
            view.requestApplyInsets();
        } else {
            view.addOnAttachStateChangeListener(new ak20((byte) 1));
        }
    }

    public static float d(int i, Context context) {
        return TypedValue.applyDimension(1, i, context.getResources().getDisplayMetrics());
    }

    public static boolean f(View view) {
        WeakHashMap weakHashMap = tj20.a;
        return view.getLayoutDirection() == 1;
    }

    public static final boolean g(lly llyVar, boolean z) {
        guh guhVarG;
        x5i x5iVar = llyVar.d;
        if (x5iVar == null || (guhVarG = x5iVar.g()) == null) {
            return false;
        }
        return o41.m(o41.i0(guhVarG), llyVar.j(z));
    }

    public static PorterDuff.Mode i(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static final Object j(u8h u8hVar, k9h k9hVar, egh eghVar, h9h h9hVar) {
        xh8 iahVar;
        u8hVar.getClass();
        k9hVar.getClass();
        eghVar.getClass();
        tuq tuqVar = h9hVar instanceof tuq ? (tuq) h9hVar : null;
        String strT = tuqVar != null ? tuqVar.t() : null;
        if (k9hVar instanceof bah) {
            iahVar = new oah(u8hVar, (bah) k9hVar, eghVar.getDescriptor(), strT, 16);
        } else if (k9hVar instanceof w8h) {
            iahVar = new pah(u8hVar, (w8h) k9hVar);
        } else {
            if (!(k9hVar instanceof v9h) && !k9hVar.equals(y9h.INSTANCE)) {
                k530.a();
                return null;
            }
            iahVar = new iah(u8hVar, (hah) k9hVar);
        }
        return iahVar.f(eghVar);
    }

    public static final Object k(u8h u8hVar, String str, bah bahVar, egh eghVar) {
        u8hVar.getClass();
        str.getClass();
        emv descriptor = eghVar.getDescriptor();
        return new oah(u8hVar, bahVar, descriptor, str, descriptor).f(eghVar);
    }

    public static int l(int i, long j, int i2, byte[] bArr) {
        if (i2 == 0) {
            ga20 ga20Var = ma20.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return ma20.b(i, gd10.e(bArr, j));
        }
        if (i2 == 2) {
            return ma20.c(i, gd10.e(bArr, j), gd10.e(bArr, j + 1));
        }
        throw new AssertionError();
    }

    public static final o7l m(o7l o7lVar, float f) {
        return o7lVar.d(new te30(f));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:2: B:23:0x0054->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x012c A[SYNTHETIC] */
    public final String b(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        int i3;
        byte b;
        int i4;
        byte b2;
        byte b3;
        byte b4;
        switch (this.a) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    ea20.k("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                    return null;
                }
                int i5 = i + i2;
                char[] cArr = new char[i2];
                int i6 = 0;
                while (i < i5) {
                    byte b5 = bArr[i];
                    if (b5 < 0) {
                        while (i < i5) {
                            i3 = i + 1;
                            b = bArr[i];
                            if (b < 0) {
                                i4 = i6 + 1;
                                cArr[i6] = (char) b;
                                while (i3 < i5) {
                                    b2 = bArr[i3];
                                    if (b2 >= 0) {
                                        i3++;
                                        cArr[i4] = (char) b2;
                                        i4++;
                                    } else {
                                        i6 = i4;
                                        i = i3;
                                    }
                                }
                                i6 = i4;
                                i = i3;
                            } else if (b < -32) {
                                if (i3 < i5) {
                                    throw InvalidProtocolBufferException.b();
                                }
                                i += 2;
                                byte b6 = bArr[i3];
                                int i7 = i6 + 1;
                                if (b >= -62 || go00.c(b6)) {
                                    throw InvalidProtocolBufferException.b();
                                }
                                cArr[i6] = (char) ((b6 & 63) | ((b & 31) << 6));
                                i6 = i7;
                            } else {
                                if (b >= -16) {
                                    if (i3 < i5 - 2) {
                                        throw InvalidProtocolBufferException.b();
                                    }
                                    b4 = bArr[i3];
                                    int i8 = i + 3;
                                    byte b7 = bArr[i + 2];
                                    i += 4;
                                    byte b8 = bArr[i8];
                                    int i9 = i6 + 1;
                                    if (!go00.c(b4)) {
                                        if ((((b4 + 112) + (b << 28)) >> 30) != 0 && !go00.c(b7) && !go00.c(b8)) {
                                            int i10 = ((b4 & 63) << 12) | ((b & 7) << 18) | ((b7 & 63) << 6) | (b8 & 63);
                                            cArr[i6] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i6 += 2;
                                        }
                                    }
                                    throw InvalidProtocolBufferException.b();
                                }
                                if (i3 < i5 - 1) {
                                    throw InvalidProtocolBufferException.b();
                                }
                                int i11 = i + 2;
                                b3 = bArr[i3];
                                i += 3;
                                byte b9 = bArr[i11];
                                int i12 = i6 + 1;
                                if (!go00.c(b3) || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || go00.c(b9)))) {
                                    throw InvalidProtocolBufferException.b();
                                }
                                cArr[i6] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b9 & 63));
                                i6 = i12;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }
                    i++;
                    cArr[i6] = (char) b5;
                    i6++;
                }
                while (i < i5) {
                    i3 = i + 1;
                    b = bArr[i];
                    if (b < 0) {
                        if (b < -32) {
                            if (i3 < i5) {
                                throw InvalidProtocolBufferException.b();
                            }
                            i += 2;
                            byte b10 = bArr[i3];
                            int i13 = i6 + 1;
                            if (b >= -62) {
                            }
                            throw InvalidProtocolBufferException.b();
                        }
                        if (b >= -16) {
                            if (i3 < i5 - 1) {
                                throw InvalidProtocolBufferException.b();
                            }
                            int i14 = i + 2;
                            b3 = bArr[i3];
                            i += 3;
                            byte b11 = bArr[i14];
                            int i15 = i6 + 1;
                            if (go00.c(b3)) {
                            }
                            throw InvalidProtocolBufferException.b();
                        }
                        if (i3 < i5 - 2) {
                            throw InvalidProtocolBufferException.b();
                        }
                        b4 = bArr[i3];
                        int i16 = i + 3;
                        byte b12 = bArr[i + 2];
                        i += 4;
                        byte b13 = bArr[i16];
                        int i17 = i6 + 1;
                        if (!go00.c(b4)) {
                            if ((((b4 + 112) + (b << 28)) >> 30) != 0) {
                            }
                        }
                        throw InvalidProtocolBufferException.b();
                    }
                    i4 = i6 + 1;
                    cArr[i6] = (char) b;
                    while (i3 < i5) {
                        b2 = bArr[i3];
                        if (b2 >= 0) {
                            i3++;
                            cArr[i4] = (char) b2;
                            i4++;
                        } else {
                            i6 = i4;
                            i = i3;
                        }
                    }
                    i6 = i4;
                    i = i3;
                }
                return new String(cArr, 0, i6);
            default:
                Charset charset = dwg.a;
                String str = new String(bArr, i, i2, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw InvalidProtocolBufferException.b();
                }
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0182  */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    public final int e(String str, byte[] bArr, int i, int i2) {
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        long j;
        long j2;
        int i5;
        char cCharAt3;
        char c = 2048;
        char c2 = 57343;
        switch (this.a) {
            case 0:
                int length = str.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length) {
                    int i8 = i7 + i;
                    if (i8 >= i6 || (cCharAt2 = str.charAt(i7)) >= 128) {
                        if (i7 == length) {
                            return i + length;
                        }
                        i3 = i + i7;
                        while (i7 < length) {
                            cCharAt = str.charAt(i7);
                            if (cCharAt >= 128 && i3 < i6) {
                                bArr[i3] = (byte) cCharAt;
                                i3++;
                            } else if (cCharAt >= 2048 && i3 <= i6 - 2) {
                                int i9 = i3 + 1;
                                bArr[i3] = (byte) ((cCharAt >>> 6) | 960);
                                i3 += 2;
                                bArr[i9] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                if ((cCharAt < 55296 && 57343 >= cCharAt) || i3 > i6 - 3) {
                                    if (i3 > i6 - 4) {
                                        if (55296 <= cCharAt && cCharAt <= 57343 && ((i4 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt, str.charAt(i4)))) {
                                            throw new ja20(i7, length);
                                        }
                                        ea20.g(cCharAt, i3);
                                        return 0;
                                    }
                                    int i10 = i7 + 1;
                                    if (i10 != str.length()) {
                                        char cCharAt4 = str.charAt(i10);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt4)) {
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt4);
                                            bArr[i3] = (byte) ((codePoint >>> 18) | 240);
                                            bArr[i3 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                            int i11 = i3 + 3;
                                            bArr[i3 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                            i3 += 4;
                                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                                            i7 = i10;
                                        } else {
                                            i7 = i10;
                                        }
                                    }
                                    throw new ja20(i7 - 1, length);
                                }
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i12 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i12] = (byte) ((cCharAt & '?') | 128);
                            }
                            i7++;
                        }
                        return i3;
                    }
                    bArr[i8] = (byte) cCharAt2;
                    i7++;
                }
                if (i7 == length) {
                    return i + length;
                }
                i3 = i + i7;
                while (i7 < length) {
                    cCharAt = str.charAt(i7);
                    if (cCharAt >= 128) {
                        if (cCharAt >= 2048) {
                            if (cCharAt < 55296) {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i13 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i13] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i14 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i14] = (byte) ((cCharAt & '?') | 128);
                            }
                        } else if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i15 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i15] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i16 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i16] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt >= 2048) {
                        if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i17 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i17] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i18 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i18] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt < 55296) {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i19 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i19] = (byte) ((cCharAt & '?') | 128);
                    } else {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i110 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i110] = (byte) ((cCharAt & '?') | 128);
                    }
                    i7++;
                }
                return i3;
            default:
                long j3 = i;
                long j4 = ((long) i2) + j3;
                int length2 = str.length();
                if (length2 <= i2 && bArr.length - i2 >= i) {
                    int i20 = 0;
                    while (true) {
                        j = 1;
                        if (i20 < length2 && (cCharAt3 = str.charAt(i20)) < 128) {
                            gd10.l(bArr, j3, (byte) cCharAt3);
                            i20++;
                            j3 = 1 + j3;
                        }
                    }
                    if (i20 != length2) {
                        while (i20 < length2) {
                            char cCharAt5 = str.charAt(i20);
                            if (cCharAt5 < 128 && j3 < j4) {
                                gd10.l(bArr, j3, (byte) cCharAt5);
                                j2 = j;
                                j3 += j;
                            } else if (cCharAt5 >= c || j3 > j4 - 2) {
                                j2 = j;
                                if ((cCharAt5 < 55296 || c2 < cCharAt5) && j3 <= j4 - 3) {
                                    gd10.l(bArr, j3, (byte) ((cCharAt5 >>> '\f') | 480));
                                    long j5 = j3 + 2;
                                    gd10.l(bArr, j3 + j2, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                                    j3 += 3;
                                    gd10.l(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                                } else {
                                    if (j3 <= j4 - 4) {
                                        int i21 = i20 + 1;
                                        if (i21 != length2) {
                                            char cCharAt6 = str.charAt(i21);
                                            if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                                int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                                gd10.l(bArr, j3, (byte) ((codePoint2 >>> 18) | 240));
                                                gd10.l(bArr, j3 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                                long j6 = j3 + 3;
                                                gd10.l(bArr, j3 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                                j3 += 4;
                                                gd10.l(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                                i20 = i21;
                                            } else {
                                                i20 = i21;
                                            }
                                        }
                                        throw new ja20(i20 - 1, length2);
                                    }
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i20 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i5)))) {
                                        throw new ja20(i20, length2);
                                    }
                                    vaz.j(cCharAt5, j3);
                                }
                            } else {
                                j2 = j;
                                long j7 = j3 + j2;
                                gd10.l(bArr, j3, (byte) ((cCharAt5 >>> 6) | 960));
                                j3 += 2;
                                gd10.l(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                            }
                            i20++;
                            j = j2;
                            c = 2048;
                            c2 = 57343;
                        }
                    }
                    return (int) j3;
                }
                vaz.h(str.charAt(length2 - 1), i + i2);
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [int] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [int] */
    /* JADX WARN: Type inference failed for: r5v7, types: [int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public boolean h(byte[] bArr, int i, int i2) {
        boolean z;
        ?? r11;
        long j;
        int i3;
        int i4;
        long j2;
        byte bE;
        long j3;
        byte bE2;
        long j4;
        int i5 = i;
        ?? D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        D = -1;
        switch (this.a) {
            case 0:
                z = false;
                while (i5 < i2 && bArr[i5] >= 0) {
                    i5++;
                }
                if (i5 < i2) {
                    while (true) {
                        if (i5 < i2) {
                            int i6 = i5 + 1;
                            r11 = bArr[i5];
                            if (r11 < 0) {
                                if (r11 < -32) {
                                    if (i6 >= i2) {
                                        D = r11;
                                        break;
                                    } else if (r11 < -62) {
                                        break;
                                    } else {
                                        i5 += 2;
                                        if (bArr[i6] > -65) {
                                            break;
                                        }
                                    }
                                } else if (r11 >= -16) {
                                    if (i6 >= i2 - 2) {
                                        D = ma20.d(bArr, i6, i2);
                                        break;
                                    } else {
                                        int i7 = i5 + 2;
                                        int i8 = bArr[i6];
                                        if (i8 > -65) {
                                            break;
                                        } else {
                                            if ((((i8 + SyslogConstants.LOG_ALERT) + (r11 << 28)) >> 30) != 0) {
                                                break;
                                            } else {
                                                int i9 = i5 + 3;
                                                if (bArr[i7] > -65) {
                                                    break;
                                                } else {
                                                    i5 += 4;
                                                    if (bArr[i9] > -65) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (i6 >= i2 - 1) {
                                    D = ma20.d(bArr, i6, i2);
                                    break;
                                } else {
                                    int i10 = i5 + 2;
                                    ?? r2 = bArr[i6];
                                    if (r2 > -65 || ((r11 == -32 && r2 < -96) || (r11 == -19 && r2 >= -96))) {
                                        break;
                                    } else {
                                        i5 += 3;
                                        if (bArr[i10] > -65) {
                                            break;
                                        }
                                    }
                                }
                            } else {
                                i5 = i6;
                            }
                        } else {
                            D = z;
                            break;
                        }
                    }
                } else {
                    D = z;
                    break;
                }
                break;
            default:
                if ((i5 | i2 | (bArr.length - i2)) >= 0) {
                    long j5 = i5;
                    int i11 = (int) (((long) i2) - j5);
                    if (i11 < 16) {
                        z = false;
                        j = 1;
                        i3 = 0;
                    } else {
                        int i12 = 8 - (((int) j5) & 7);
                        long j6 = j5;
                        j = 1;
                        i3 = 0;
                        while (true) {
                            if (i3 < i12) {
                                long j7 = j6 + 1;
                                if (gd10.e(bArr, j6) < 0) {
                                    z = false;
                                } else {
                                    i3++;
                                    j6 = j7;
                                }
                            } else {
                                while (true) {
                                    int i13 = i3 + 8;
                                    if (i13 <= i11) {
                                        z = false;
                                        if ((gd10.i(bArr, gd10.f + j6) & (-9187201950435737472L)) == 0) {
                                            j6 += 8;
                                            i3 = i13;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                                while (true) {
                                    if (i3 < i11) {
                                        long j8 = j6 + 1;
                                        if (gd10.e(bArr, j6) >= 0) {
                                            i3++;
                                            j6 = j8;
                                        }
                                    } else {
                                        i3 = i11;
                                    }
                                }
                            }
                        }
                    }
                    int i14 = i11 - i3;
                    long j9 = j5 + ((long) i3);
                    while (true) {
                        r11 = z;
                        while (i14 > 0) {
                            long j10 = j9 + j;
                            byte bE3 = gd10.e(bArr, j9);
                            if (bE3 < 0) {
                                r11 = bE3;
                                j9 = j10;
                                if (i14 == 0) {
                                    i4 = i14 - 1;
                                    if (r11 < -32) {
                                        if (i4 == 0) {
                                            i14 -= 2;
                                            if (r11 >= -62) {
                                                j2 = j9 + j;
                                                if (gd10.e(bArr, j9) > -65) {
                                                    j9 = j2;
                                                }
                                            }
                                        } else {
                                            D = r11;
                                        }
                                        break;
                                    } else if (r11 >= -16) {
                                        if (i4 < 3) {
                                            D = l(r11, j9, i4, bArr);
                                            break;
                                        } else {
                                            i14 -= 4;
                                            j3 = j9 + j;
                                            bE2 = gd10.e(bArr, j9);
                                            if (bE2 <= -65) {
                                                break;
                                            } else {
                                                if ((((bE2 + 112) + (r11 << 28)) >> 30) == 0) {
                                                    break;
                                                } else {
                                                    j4 = j9 + 2;
                                                    if (gd10.e(bArr, j3) <= -65) {
                                                        break;
                                                    } else {
                                                        j9 += 3;
                                                        if (gd10.e(bArr, j4) > -65) {
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (i4 >= 2) {
                                        D = l(r11, j9, i4, bArr);
                                        break;
                                    } else {
                                        i14 -= 3;
                                        long j11 = j9 + j;
                                        bE = gd10.e(bArr, j9);
                                        if (bE > -65 || ((r11 == -32 && bE < -96) || (r11 == -19 && bE >= -96))) {
                                            break;
                                        } else {
                                            j9 += 2;
                                            if (gd10.e(bArr, j11) > -65) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                i14--;
                                r11 = bE3;
                                j9 = j10;
                            }
                        }
                        if (i14 == 0) {
                            i4 = i14 - 1;
                            if (r11 < -32) {
                                if (i4 == 0) {
                                    i14 -= 2;
                                    if (r11 >= -62) {
                                        j2 = j9 + j;
                                        if (gd10.e(bArr, j9) > -65) {
                                            j9 = j2;
                                        }
                                    }
                                } else {
                                    D = r11;
                                }
                                break;
                            } else if (r11 >= -16) {
                                if (i4 >= 2) {
                                    i14 -= 3;
                                    long j12 = j9 + j;
                                    bE = gd10.e(bArr, j9);
                                    if (bE > -65) {
                                    }
                                } else {
                                    D = l(r11, j9, i4, bArr);
                                }
                                break;
                            } else if (i4 < 3) {
                                D = l(r11, j9, i4, bArr);
                                break;
                            } else {
                                i14 -= 4;
                                j3 = j9 + j;
                                bE2 = gd10.e(bArr, j9);
                                if (bE2 <= -65) {
                                    break;
                                } else {
                                    if ((((bE2 + 112) + (r11 << 28)) >> 30) == 0) {
                                        break;
                                    } else {
                                        j4 = j9 + 2;
                                        if (gd10.e(bArr, j3) <= -65) {
                                            break;
                                        } else {
                                            j9 += 3;
                                            if (gd10.e(bArr, j4) > -65) {
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    z = false;
                    ea20.k("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i2)});
                }
                D = z;
                break;
        }
        if (D == 0) {
            return true;
        }
        return z;
    }
}
