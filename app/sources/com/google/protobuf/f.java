package com.google.protobuf;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import defpackage.b2i;
import defpackage.b730;
import defpackage.bi4;
import defpackage.c6c;
import defpackage.c9j;
import defpackage.ct10;
import defpackage.d6e;
import defpackage.dwg;
import defpackage.eb30;
import defpackage.ed10;
import defpackage.f730;
import defpackage.gd10;
import defpackage.hzr;
import defpackage.i1f;
import defpackage.jwu;
import defpackage.k530;
import defpackage.khg;
import defpackage.kzj;
import defpackage.mnr;
import defpackage.os4;
import defpackage.q1l;
import defpackage.qfu;
import defpackage.rbc;
import defpackage.rnr;
import defpackage.rr4;
import defpackage.s0f;
import defpackage.sgi;
import defpackage.t1l;
import defpackage.tb60;
import defpackage.u;
import defpackage.u0n;
import defpackage.u42;
import defpackage.vvg;
import defpackage.wzj;
import defpackage.xc10;
import defpackage.xr3;
import defpackage.xvc;
import defpackage.y5c;
import defpackage.zzj;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f implements jwu {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final q1l e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final u0n j;
    public final sgi k;
    public final i l;
    public final zzj m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new xc10((byte) 0));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public f(int[] iArr, Object[] objArr, int i, int i2, q1l q1lVar, int[] iArr2, int i3, int i4, u0n u0nVar, sgi sgiVar, i iVar, c6c c6cVar, zzj zzjVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = q1lVar instanceof d;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = u0nVar;
        this.k = sgiVar;
        this.l = iVar;
        this.e = q1lVar;
        this.m = zzjVar;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x035b  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ba  */
    public static f B(hzr hzrVar, u0n u0nVar, sgi sgiVar, i iVar, c6c c6cVar, zzj zzjVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        int iObjectFieldOffset3;
        Field fieldK;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        Field fieldK2;
        Field fieldK3;
        int i25;
        char cCharAt10;
        int i26;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (!(hzrVar instanceof hzr)) {
            rbc.f();
            return null;
        }
        String str = hzrVar.b;
        int length = str.length();
        int i30 = 55296;
        if (str.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i = i31 + 1;
                if (str.charAt(i31) < 55296) {
                    break;
                }
                i31 = i;
            }
        } else {
            i = 1;
        }
        int i32 = i + 1;
        int iCharAt2 = str.charAt(i);
        if (iCharAt2 >= 55296) {
            int i33 = iCharAt2 & 8191;
            int i34 = 13;
            while (true) {
                i29 = i32 + 1;
                cCharAt13 = str.charAt(i32);
                if (cCharAt13 < 55296) {
                    break;
                }
                i33 |= (cCharAt13 & 8191) << i34;
                i34 += 13;
                i32 = i29;
            }
            iCharAt2 = i33 | (cCharAt13 << i34);
            i32 = i29;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i5 = 0;
            i7 = 0;
            iArr = n;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt3 = str.charAt(i32);
            if (iCharAt3 >= 55296) {
                int i36 = iCharAt3 & 8191;
                int i37 = 13;
                while (true) {
                    i15 = i35 + 1;
                    cCharAt8 = str.charAt(i35);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt8 & 8191) << i37;
                    i37 += 13;
                    i35 = i15;
                }
                iCharAt3 = i36 | (cCharAt8 << i37);
                i35 = i15;
            }
            int i38 = i35 + 1;
            int iCharAt4 = str.charAt(i35);
            if (iCharAt4 >= 55296) {
                int i39 = iCharAt4 & 8191;
                int i40 = 13;
                while (true) {
                    i14 = i38 + 1;
                    cCharAt7 = str.charAt(i38);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt7 & 8191) << i40;
                    i40 += 13;
                    i38 = i14;
                }
                iCharAt4 = i39 | (cCharAt7 << i40);
                i38 = i14;
            }
            int i41 = i38 + 1;
            int iCharAt5 = str.charAt(i38);
            if (iCharAt5 >= 55296) {
                int i42 = iCharAt5 & 8191;
                int i43 = 13;
                while (true) {
                    i13 = i41 + 1;
                    cCharAt6 = str.charAt(i41);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt6 & 8191) << i43;
                    i43 += 13;
                    i41 = i13;
                }
                iCharAt5 = i42 | (cCharAt6 << i43);
                i41 = i13;
            }
            int i44 = i41 + 1;
            int iCharAt6 = str.charAt(i41);
            if (iCharAt6 >= 55296) {
                int i45 = iCharAt6 & 8191;
                int i46 = 13;
                while (true) {
                    i12 = i44 + 1;
                    cCharAt5 = str.charAt(i44);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt5 & 8191) << i46;
                    i46 += 13;
                    i44 = i12;
                }
                iCharAt6 = i45 | (cCharAt5 << i46);
                i44 = i12;
            }
            int i47 = i44 + 1;
            iCharAt = str.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i11 = i47 + 1;
                    cCharAt4 = str.charAt(i47);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt4 & 8191) << i49;
                    i49 += 13;
                    i47 = i11;
                }
                iCharAt = i48 | (cCharAt4 << i49);
                i47 = i11;
            }
            int i50 = i47 + 1;
            int iCharAt7 = str.charAt(i47);
            if (iCharAt7 >= 55296) {
                int i51 = iCharAt7 & 8191;
                int i52 = 13;
                while (true) {
                    i10 = i50 + 1;
                    cCharAt3 = str.charAt(i50);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt3 & 8191) << i52;
                    i52 += 13;
                    i50 = i10;
                }
                iCharAt7 = i51 | (cCharAt3 << i52);
                i50 = i10;
            }
            int i53 = i50 + 1;
            int iCharAt8 = str.charAt(i50);
            if (iCharAt8 >= 55296) {
                int i54 = iCharAt8 & 8191;
                int i55 = 13;
                while (true) {
                    i9 = i53 + 1;
                    cCharAt2 = str.charAt(i53);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt2 & 8191) << i55;
                    i55 += 13;
                    i53 = i9;
                }
                iCharAt8 = i54 | (cCharAt2 << i55);
                i53 = i9;
            }
            int i56 = i53 + 1;
            int iCharAt9 = str.charAt(i53);
            if (iCharAt9 >= 55296) {
                int i57 = iCharAt9 & 8191;
                int i58 = 13;
                while (true) {
                    i8 = i56 + 1;
                    cCharAt = str.charAt(i56);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i57 |= (cCharAt & 8191) << i58;
                    i58 += 13;
                    i56 = i8;
                }
                iCharAt9 = i57 | (cCharAt << i58);
                i56 = i8;
            }
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i59 = (iCharAt3 * 2) + iCharAt4;
            int i60 = iCharAt7;
            i2 = iCharAt5;
            i3 = i60;
            i4 = iCharAt3;
            i32 = i56;
            iArr = iArr2;
            i5 = iCharAt6;
            i6 = i59;
            i7 = iCharAt9;
        }
        Object[] objArr = hzrVar.c;
        Class<?> cls = hzrVar.a.getClass();
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[iCharAt * 2];
        int i61 = i7 + i3;
        int i62 = i61;
        int i63 = i7;
        int i64 = 0;
        int i65 = 0;
        while (i32 < length) {
            int i66 = i32 + 1;
            int iCharAt10 = str.charAt(i32);
            if (iCharAt10 >= i30) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i28 = i68 + 1;
                    cCharAt12 = str.charAt(i68);
                    i16 = length;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i28;
                    length = i16;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i17 = i28;
            } else {
                i16 = length;
                i17 = i66;
            }
            int i70 = i17 + 1;
            int iCharAt11 = str.charAt(i17);
            int i71 = iCharAt10;
            char c = 55296;
            if (iCharAt11 >= 55296) {
                int i72 = iCharAt11 & 8191;
                int i73 = 13;
                while (true) {
                    i27 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i72 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i70 = i27;
                    c = 55296;
                }
                iCharAt11 = i72 | (cCharAt11 << i73);
                i70 = i27;
            }
            int i74 = iCharAt11 & 255;
            int i75 = i4;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            Unsafe unsafe = o;
            int[] iArr4 = iArr3;
            if (i74 >= 51) {
                int i76 = i70 + 1;
                int iCharAt12 = str.charAt(i70);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i25 = i78 + 1;
                        cCharAt10 = str.charAt(i78);
                        i26 = i77;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 = i26 | ((cCharAt10 & 8191) << i79);
                        i79 += 13;
                        i78 = i25;
                    }
                    iCharAt12 = i26 | (cCharAt10 << i79);
                    i24 = i25;
                } else {
                    i24 = i76;
                }
                int i80 = iCharAt12;
                int i81 = i74 - 51;
                int i82 = i24;
                if (i81 == 9 || i81 == 17) {
                    objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i6];
                    i6++;
                } else if (i81 == 12 && (hzrVar.a().equals(mnr.PROTO2) || (iCharAt11 & 2048) != 0)) {
                    objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i6];
                    i6++;
                }
                int i83 = i80 * 2;
                Object obj = objArr[i83];
                if (obj instanceof Field) {
                    fieldK2 = (Field) obj;
                } else {
                    fieldK2 = K(cls, (String) obj);
                    objArr[i83] = fieldK2;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldK2);
                int i84 = i83 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldK3 = (Field) obj2;
                } else {
                    fieldK3 = K(cls, (String) obj2);
                    objArr[i84] = fieldK3;
                }
                str = str;
                i64 = i64;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK3);
                i21 = i6;
                objArr2 = objArr2;
                i19 = i82;
                i20 = 0;
            } else {
                i61 = i61;
                int i85 = i6 + 1;
                Field fieldK4 = K(cls, (String) objArr[i6]);
                if (i74 == 9 || i74 == 17) {
                    objArr2 = objArr2;
                    objArr2[d6e.b(i64, 3, 2, 1)] = fieldK4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        objArr2 = objArr2;
                        i23 = i6 + 2;
                        objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i85];
                    } else {
                        if (i74 == 12 || i74 == 30 || i74 == 44) {
                            int i86 = i6;
                            if (hzrVar.a() == mnr.PROTO2 || (iCharAt11 & 2048) != 0) {
                                objArr2 = objArr2;
                                i23 = i86 + 2;
                                objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i85];
                            }
                        } else {
                            if (i74 == 50) {
                                int i87 = i63 + 1;
                                iArr[i63] = i64;
                                int i88 = (i64 / 3) * 2;
                                int i89 = i6 + 2;
                                objArr2[i88] = objArr[i85];
                                if ((iCharAt11 & 2048) != 0) {
                                    i18 = i6 + 3;
                                    objArr2[i88 + 1] = objArr[i89];
                                } else {
                                    i18 = i89;
                                }
                                i63 = i87;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                            if ((iCharAt11 & 4096) != 0 || i74 > 17) {
                                iObjectFieldOffset2 = 1048575;
                                i19 = i70;
                                i20 = 0;
                            } else {
                                i19 = i70 + 1;
                                int iCharAt13 = str.charAt(i70);
                                if (iCharAt13 >= 55296) {
                                    int i90 = iCharAt13 & 8191;
                                    int i91 = 13;
                                    while (true) {
                                        i22 = i19 + 1;
                                        cCharAt9 = str.charAt(i19);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i90 |= (cCharAt9 & 8191) << i91;
                                        i91 += 13;
                                        i19 = i22;
                                    }
                                    iCharAt13 = i90 | (cCharAt9 << i91);
                                    i19 = i22;
                                }
                                int i92 = (iCharAt13 / 32) + (i75 * 2);
                                Object obj3 = objArr[i92];
                                if (obj3 instanceof Field) {
                                    fieldK = (Field) obj3;
                                } else {
                                    fieldK = K(cls, (String) obj3);
                                    objArr[i92] = fieldK;
                                }
                                int i93 = iCharAt13;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldK);
                                i20 = i93 % 32;
                            }
                            if (i74 >= 18 && i74 <= 49) {
                                iArr[i62] = iObjectFieldOffset;
                                i62++;
                            }
                            i21 = i18;
                            iObjectFieldOffset3 = iObjectFieldOffset;
                        }
                        objArr2 = objArr2;
                    }
                    i18 = i23;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                    if ((iCharAt11 & 4096) != 0) {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    } else {
                        iObjectFieldOffset2 = 1048575;
                        i19 = i70;
                        i20 = 0;
                    }
                    if (i74 >= 18) {
                        iArr[i62] = iObjectFieldOffset;
                        i62++;
                    }
                    i21 = i18;
                    iObjectFieldOffset3 = iObjectFieldOffset;
                }
                i18 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldK4);
                if ((iCharAt11 & 4096) != 0) {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i19 = i70;
                    i20 = 0;
                }
                if (i74 >= 18) {
                    iArr[i62] = iObjectFieldOffset;
                    i62++;
                }
                i21 = i18;
                iObjectFieldOffset3 = iObjectFieldOffset;
            }
            int i94 = i64 + 1;
            iArr4[i64] = i71;
            int i95 = i64 + 2;
            int i96 = i64;
            iArr4[i94] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Level.ALL_INT : 0) | (i74 << 20) | iObjectFieldOffset3;
            iArr4[i95] = (i20 << 20) | iObjectFieldOffset2;
            i64 = i96 + 3;
            i32 = i19;
            objArr2 = objArr2;
            length = i16;
            str = str;
            iArr3 = iArr4;
            i61 = i61;
            i30 = 55296;
            i6 = i21;
            i4 = i75;
        }
        q1l q1lVar = hzrVar.a;
        hzrVar.a();
        return new f(iArr3, objArr2, i2, i5, q1lVar, iArr, i7, i61, u0nVar, sgiVar, iVar, c6cVar, zzjVar);
    }

    public static long C(int i) {
        return i & 1048575;
    }

    public static int D(long j, Object obj) {
        return ((Integer) gd10.j(obj, j)).intValue();
    }

    public static long E(long j, Object obj) {
        return ((Long) gd10.j(obj, j)).longValue();
    }

    public static Field K(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbU = u.u("Field ", str, " for ");
            sbU.append(cls.getName());
            sbU.append(" not found. Known fields are ");
            sbU.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbU.toString());
        }
    }

    public static int Q(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void T(int i, Object obj, s0f s0fVar) {
        if (!(obj instanceof String)) {
            s0fVar.D(i, (xr3) obj);
        } else {
            ((os4) s0fVar.c).u(i, (String) obj);
        }
    }

    public static void l(Object obj) {
        if (u(obj)) {
            return;
        }
        k530.l(rr4.j(obj, "Mutating immutable message: "));
    }

    public static int m(byte[] bArr, int i, int i2, b730 b730Var, Class cls, u42 u42Var) {
        switch (t1l.a[b730Var.ordinal()]) {
            case 1:
                int iC0 = khg.c0(bArr, i, u42Var);
                u42Var.c = Boolean.valueOf(u42Var.b != 0);
                return iC0;
            case 2:
                return khg.v(bArr, i, u42Var);
            case 3:
                u42Var.c = Double.valueOf(khg.x(i, bArr));
                return i + 8;
            case 4:
            case 5:
                u42Var.c = Integer.valueOf(khg.z(i, bArr));
                return i + 4;
            case 6:
            case 7:
                u42Var.c = Long.valueOf(khg.B(i, bArr));
                return i + 8;
            case 8:
                u42Var.c = Float.valueOf(khg.D(i, bArr));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iA0 = khg.a0(bArr, i, u42Var);
                u42Var.c = Integer.valueOf(u42Var.a);
                return iA0;
            case 12:
            case 13:
                int iC1 = khg.c0(bArr, i, u42Var);
                u42Var.c = Long.valueOf(u42Var.b);
                return iC1;
            case 14:
                return khg.H(rnr.c.a(cls), bArr, i, i2, u42Var);
            case 15:
                int iA1 = khg.a0(bArr, i, u42Var);
                u42Var.c = Integer.valueOf(bi4.b(u42Var.a));
                return iA1;
            case 16:
                int iC2 = khg.c0(bArr, i, u42Var);
                u42Var.c = Long.valueOf(bi4.c(u42Var.b));
                return iC2;
            case 17:
                return khg.X(bArr, i, u42Var);
            default:
                k530.m("unsupported field type.");
                return 0;
        }
    }

    public static j r(Object obj) {
        d dVar = (d) obj;
        j jVar = dVar.unknownFields;
        if (jVar != j.f) {
            return jVar;
        }
        j jVarC = j.c();
        dVar.unknownFields = jVarC;
        return jVarC;
    }

    public static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof d) {
            return ((d) obj).o();
        }
        return true;
    }

    public final Object A(int i, int i2, Object obj) {
        jwu jwuVarQ = q(i2);
        if (!v(i, i2, obj)) {
            return jwuVarQ.d();
        }
        Object object = o.getObject(obj, R(i2) & 1048575);
        if (u(object)) {
            return object;
        }
        d dVarD = jwuVarQ.d();
        if (object != null) {
            jwuVarQ.a(dVarD, object);
        }
        return dVarD;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25601. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int F(java.lang.Object r31, byte[] r32, int r33, int r4, int r35, defpackage.u42 r36) {
        /*
            Method dump skipped, instruction units count: 2560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.f.F(java.lang.Object, byte[], int, int, int, u42):int");
    }

    public final void G(Object obj, long j, c cVar, jwu jwuVar, y5c y5cVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        List listC = this.k.c(j, obj);
        bi4 bi4Var = cVar.a;
        int i = cVar.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            d dVarD = jwuVar.d();
            cVar.b(dVarD, jwuVar, y5cVar);
            jwuVar.b(dVarD);
            listC.add(dVarD);
            if (bi4Var.e() || cVar.d != 0) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == i);
        cVar.d = iB;
    }

    public final void H(Object obj, int i, c cVar, jwu jwuVar, y5c y5cVar) throws InvalidProtocolBufferException {
        int iB;
        List listC = this.k.c(i & 1048575, obj);
        bi4 bi4Var = cVar.a;
        int i2 = cVar.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.c();
        }
        do {
            d dVarD = jwuVar.d();
            cVar.c(dVarD, jwuVar, y5cVar);
            jwuVar.b(dVarD);
            listC.add(dVarD);
            if (bi4Var.e() || cVar.d != 0) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == i2);
        cVar.d = iB;
    }

    public final void I(int i, c cVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        bi4 bi4Var = cVar.a;
        if ((536870912 & i) != 0) {
            cVar.w(2);
            gd10.q(obj, i & 1048575, bi4Var.A());
        } else if (!this.f) {
            gd10.q(obj, i & 1048575, cVar.e());
        } else {
            cVar.w(2);
            gd10.q(obj, i & 1048575, bi4Var.z());
        }
    }

    public final void J(int i, c cVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i) != 0;
        sgi sgiVar = this.k;
        if (z) {
            cVar.s(sgiVar.c(i & 1048575, obj), true);
        } else {
            cVar.s(sgiVar.c(i & 1048575, obj), false);
        }
    }

    public final void L(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        gd10.o(obj, j, (1 << (i2 >>> 20)) | gd10.h(obj, j));
    }

    public final void M(int i, int i2, Object obj) {
        gd10.o(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int N(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    public final void O(int i, Object obj, Object obj2) {
        o.putObject(obj, R(i) & 1048575, obj2);
        L(i, obj);
    }

    public final void P(int i, int i2, Object obj, Object obj2) {
        o.putObject(obj, R(i2) & 1048575, obj2);
        M(i, i2, obj);
    }

    public final int R(int i) {
        return this.a[i + 1];
    }

    public final void S(s0f s0fVar, int i, Object obj, int i2) {
        if (obj != null) {
            Object objP = p(i2);
            zzj zzjVar = this.m;
            zzjVar.getClass();
            c9j c9jVar = ((kzj) objP).a;
            zzjVar.getClass();
            os4 os4Var = (os4) s0fVar.c;
            os4Var.getClass();
            for (Map.Entry entry : ((wzj) obj).entrySet()) {
                os4Var.w(i, 2);
                os4Var.y(kzj.a(c9jVar, entry.getKey(), entry.getValue()));
                kzj.b(os4Var, c9jVar, entry.getKey(), entry.getValue());
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.jwu
    public final void a(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                h.k(this.l, obj, obj2);
                return;
            }
            int iR = R(i);
            long j = 1048575 & iR;
            int i2 = iArr[i];
            switch (Q(iR)) {
                case 0:
                    if (!s(i, obj2)) {
                        obj3 = obj;
                    } else {
                        ed10 ed10Var = gd10.c;
                        obj3 = obj;
                        ed10Var.g(obj3, j, ed10Var.c(j, obj2));
                        L(i, obj3);
                    }
                    break;
                case 1:
                    if (s(i, obj2)) {
                        ed10 ed10Var2 = gd10.c;
                        ed10Var2.h(obj, j, ed10Var2.d(j, obj2));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i, obj2)) {
                        gd10.p(j, obj, gd10.i(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i, obj2)) {
                        gd10.p(j, obj, gd10.i(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i, obj2)) {
                        gd10.p(j, obj, gd10.i(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i, obj2)) {
                        ed10 ed10Var3 = gd10.c;
                        ed10Var3.e(obj, j, ed10Var3.a(j, obj2));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i, obj2)) {
                        gd10.q(obj, j, gd10.j(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i, obj2)) {
                        gd10.q(obj, j, gd10.j(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i, obj2)) {
                        gd10.p(j, obj, gd10.i(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i, obj2)) {
                        gd10.o(obj, j, gd10.h(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i, obj2)) {
                        gd10.p(j, obj, gd10.i(obj2, j));
                        L(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    x(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                case 30:
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                case 32:
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = h.a;
                    gd10.q(obj, j, this.m.a(gd10.j(obj, j), gd10.j(obj2, j)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    if (v(i2, i, obj2)) {
                        gd10.q(obj, j, gd10.j(obj2, j));
                        M(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(i2, i, obj2)) {
                        gd10.q(obj, j, gd10.j(obj2, j));
                        M(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f A[SYNTHETIC] */
    @Override // defpackage.jwu
    public final void b(Object obj) {
        if (u(obj)) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                dVar.t(Integer.MAX_VALUE);
                dVar.memoizedHashCode = 0;
                dVar.p();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iR = R(i);
                long j = 1048575 & iR;
                int iQ = Q(iR);
                Unsafe unsafe = o;
                if (iQ != 9) {
                    if (iQ != 60 && iQ != 68) {
                        switch (iQ) {
                            case 17:
                                if (s(i, obj)) {
                                    q(i).b(unsafe.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                            case 30:
                            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                            case 32:
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                            case 40:
                            case 41:
                            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                            case ct10.UUID_FIELD_NUMBER /* 43 */:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                this.k.a(j, obj);
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((wzj) object).b = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (v(iArr[i], i, obj)) {
                        q(i).b(unsafe.getObject(obj, j));
                    }
                } else if (s(i, obj)) {
                    q(i).b(unsafe.getObject(obj, j));
                }
            }
            ((k) this.l).getClass();
            j jVar = ((d) obj).unknownFields;
            if (jVar.e) {
                jVar.e = false;
            }
        }
    }

    @Override // defpackage.jwu
    public final boolean c(Object obj) {
        int i;
        int i2;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i5 < this.h) {
            int i6 = this.g[i5];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iR = R(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i3) {
                if (i9 != 1048575) {
                    i4 = o.getInt(obj, i9);
                }
                i2 = i4;
                i = i9;
            } else {
                int i11 = i4;
                i = i3;
                i2 = i11;
            }
            if ((268435456 & iR) == 0 || t(obj, i6, i, i2, i10)) {
                int iQ = Q(iR);
                if (iQ != 9 && iQ != 17) {
                    if (iQ != 27) {
                        if (iQ == 60 || iQ == 68) {
                            if (!v(i7, i6, obj) || q(i6).c(gd10.j(obj, iR & 1048575))) {
                                i5++;
                                i3 = i;
                                i4 = i2;
                            }
                        } else if (iQ != 49) {
                            if (iQ != 50) {
                                continue;
                            } else {
                                Object objJ = gd10.j(obj, iR & 1048575);
                                this.m.getClass();
                                wzj wzjVar = (wzj) objJ;
                                if (!wzjVar.isEmpty() && ((b730) ((kzj) p(i6)).a.d).getJavaType() == f730.MESSAGE) {
                                    jwu jwuVarA = null;
                                    for (Object obj2 : wzjVar.values()) {
                                        if (jwuVarA == null) {
                                            jwuVarA = rnr.c.a(obj2.getClass());
                                        }
                                        if (!jwuVarA.c(obj2)) {
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) gd10.j(obj, iR & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        jwu jwuVarQ = q(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (jwuVarQ.c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!t(obj, i6, i, i2, i10) || q(i6).c(gd10.j(obj, iR & 1048575))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.jwu
    public final d d() {
        this.j.getClass();
        return ((d) this.e).r();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.jwu
    public final void e(Object obj, s0f s0fVar) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        f fVar = this;
        s0fVar.getClass();
        eb30 eb30Var = eb30.ASCENDING;
        eb30 eb30Var2 = eb30.DESCENDING;
        char c = '?';
        int[] iArr = fVar.a;
        i iVar = fVar.l;
        int i3 = 1048575;
        int i4 = 1;
        if (eb30Var == eb30Var2) {
            ((k) iVar).getClass();
            ((d) obj).unknownFields.e(s0fVar);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iR = fVar.R(length);
                int i5 = iArr[length];
                switch (Q(iR)) {
                    case 0:
                        if (fVar.s(length, obj)) {
                            double dC = gd10.c.c(iR & 1048575, obj);
                            os4 os4Var = (os4) s0fVar.c;
                            os4Var.getClass();
                            os4Var.n(i5, Double.doubleToRawLongBits(dC));
                        }
                        break;
                    case 1:
                        if (fVar.s(length, obj)) {
                            float fD = gd10.c.d(iR & 1048575, obj);
                            os4 os4Var2 = (os4) s0fVar.c;
                            os4Var2.getClass();
                            os4Var2.l(i5, Float.floatToRawIntBits(fD));
                        }
                        break;
                    case 2:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).z(i5, gd10.i(obj, iR & 1048575));
                        }
                        break;
                    case 3:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).z(i5, gd10.i(obj, iR & 1048575));
                        }
                        break;
                    case 4:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).p(i5, gd10.h(obj, iR & 1048575));
                        }
                        break;
                    case 5:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).n(i5, gd10.i(obj, iR & 1048575));
                        }
                        break;
                    case 6:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).l(i5, gd10.h(obj, iR & 1048575));
                        }
                        break;
                    case 7:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).h(i5, gd10.c.a(iR & 1048575, obj));
                        }
                        break;
                    case 8:
                        if (fVar.s(length, obj)) {
                            T(i5, gd10.j(obj, iR & 1048575), s0fVar);
                        }
                        break;
                    case 9:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).s(i5, (q1l) gd10.j(obj, iR & 1048575), fVar.q(length));
                        }
                        break;
                    case 10:
                        if (fVar.s(length, obj)) {
                            s0fVar.D(i5, (xr3) gd10.j(obj, iR & 1048575));
                        }
                        break;
                    case 11:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).x(i5, gd10.h(obj, iR & 1048575));
                        }
                        break;
                    case 12:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).p(i5, gd10.h(obj, iR & 1048575));
                        }
                        break;
                    case 13:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).l(i5, gd10.h(obj, iR & 1048575));
                        }
                        break;
                    case 14:
                        if (fVar.s(length, obj)) {
                            ((os4) s0fVar.c).n(i5, gd10.i(obj, iR & 1048575));
                        }
                        break;
                    case 15:
                        if (fVar.s(length, obj)) {
                            int iH = gd10.h(obj, iR & 1048575);
                            ((os4) s0fVar.c).x(i5, (iH >> 31) ^ (iH << 1));
                        }
                        break;
                    case 16:
                        if (fVar.s(length, obj)) {
                            long jI = gd10.i(obj, iR & 1048575);
                            ((os4) s0fVar.c).z(i5, (jI >> 63) ^ (jI << 1));
                        }
                        break;
                    case 17:
                        if (fVar.s(length, obj)) {
                            s0fVar.F(i5, gd10.j(obj, iR & 1048575), fVar.q(length));
                        }
                        break;
                    case 18:
                        h.p(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 19:
                        h.t(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 20:
                        h.w(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 21:
                        h.E(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 22:
                        h.v(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 23:
                        h.s(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 24:
                        h.r(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        h.n(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        h.C(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar);
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        h.x(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, fVar.q(length));
                        break;
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        h.o(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar);
                        break;
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        h.D(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 30:
                        h.q(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        h.y(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case 32:
                        h.z(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        h.A(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        h.B(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, false);
                        break;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        h.p(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        h.t(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        h.w(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        h.E(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        h.v(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 40:
                        h.s(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 41:
                        h.r(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        h.n(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        h.D(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 44:
                        h.q(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 45:
                        h.y(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 46:
                        h.z(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 47:
                        h.A(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 48:
                        h.B(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, true);
                        break;
                    case 49:
                        h.u(iArr[length], (List) gd10.j(obj, iR & 1048575), s0fVar, fVar.q(length));
                        break;
                    case 50:
                        fVar.S(s0fVar, i5, gd10.j(obj, iR & 1048575), length);
                        break;
                    case 51:
                        if (fVar.v(i5, length, obj)) {
                            double dDoubleValue = ((Double) gd10.j(obj, iR & 1048575)).doubleValue();
                            os4 os4Var3 = (os4) s0fVar.c;
                            os4Var3.getClass();
                            os4Var3.n(i5, Double.doubleToRawLongBits(dDoubleValue));
                        }
                        break;
                    case 52:
                        if (fVar.v(i5, length, obj)) {
                            float fFloatValue = ((Float) gd10.j(obj, iR & 1048575)).floatValue();
                            os4 os4Var4 = (os4) s0fVar.c;
                            os4Var4.getClass();
                            os4Var4.l(i5, Float.floatToRawIntBits(fFloatValue));
                        }
                        break;
                    case 53:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).z(i5, E(iR & 1048575, obj));
                        }
                        break;
                    case 54:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).z(i5, E(iR & 1048575, obj));
                        }
                        break;
                    case 55:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).p(i5, D(iR & 1048575, obj));
                        }
                        break;
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).n(i5, E(iR & 1048575, obj));
                        }
                        break;
                    case 57:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).l(i5, D(iR & 1048575, obj));
                        }
                        break;
                    case 58:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).h(i5, ((Boolean) gd10.j(obj, iR & 1048575)).booleanValue());
                        }
                        break;
                    case 59:
                        if (fVar.v(i5, length, obj)) {
                            T(i5, gd10.j(obj, iR & 1048575), s0fVar);
                        }
                        break;
                    case MapView.DEFAULT_FPS /* 60 */:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).s(i5, (q1l) gd10.j(obj, iR & 1048575), fVar.q(length));
                        }
                        break;
                    case 61:
                        if (fVar.v(i5, length, obj)) {
                            s0fVar.D(i5, (xr3) gd10.j(obj, iR & 1048575));
                        }
                        break;
                    case 62:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).x(i5, D(iR & 1048575, obj));
                        }
                        break;
                    case 63:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).p(i5, D(iR & 1048575, obj));
                        }
                        break;
                    case 64:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).l(i5, D(iR & 1048575, obj));
                        }
                        break;
                    case 65:
                        if (fVar.v(i5, length, obj)) {
                            ((os4) s0fVar.c).n(i5, E(iR & 1048575, obj));
                        }
                        break;
                    case 66:
                        if (fVar.v(i5, length, obj)) {
                            int iD = D(iR & 1048575, obj);
                            ((os4) s0fVar.c).x(i5, (iD >> 31) ^ (iD << 1));
                        }
                        break;
                    case 67:
                        if (fVar.v(i5, length, obj)) {
                            long jE = E(iR & 1048575, obj);
                            ((os4) s0fVar.c).z(i5, (jE >> 63) ^ (jE << 1));
                        }
                        break;
                    case 68:
                        if (fVar.v(i5, length, obj)) {
                            s0fVar.F(i5, gd10.j(obj, iR & 1048575), fVar.q(length));
                        }
                        break;
                }
            }
            return;
        }
        int length2 = iArr.length;
        int i6 = 1048575;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length2) {
            int iR2 = fVar.R(i7);
            int i9 = iArr[i7];
            int iQ = Q(iR2);
            char c2 = c;
            Unsafe unsafe = o;
            if (iQ <= 17) {
                int i10 = iArr[i7 + 2];
                i = i4;
                int i11 = i10 & i3;
                if (i11 != i6) {
                    i8 = i11 == i3 ? 0 : unsafe.getInt(obj, i11);
                    i6 = i11;
                }
                i2 = i << (i10 >>> 20);
            } else {
                i = i4;
                i2 = 0;
            }
            long j = iR2 & i3;
            switch (iQ) {
                case 0:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        double dC2 = gd10.c.c(j, obj);
                        os4 os4Var5 = (os4) s0fVar.c;
                        os4Var5.getClass();
                        os4Var5.n(i9, Double.doubleToRawLongBits(dC2));
                    }
                    break;
                case 1:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        float fD2 = gd10.c.d(j, obj);
                        os4 os4Var6 = (os4) s0fVar.c;
                        os4Var6.getClass();
                        os4Var6.l(i9, Float.floatToRawIntBits(fD2));
                    }
                    break;
                case 2:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).z(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).z(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).p(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).n(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).l(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).h(i9, gd10.c.a(j, obj));
                    }
                    break;
                case 8:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        T(i9, unsafe.getObject(obj, j), s0fVar);
                    }
                    break;
                case 9:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).s(i9, (q1l) unsafe.getObject(obj, j), fVar.q(i7));
                    }
                    break;
                case 10:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        s0fVar.D(i9, (xr3) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).x(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).p(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).l(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        ((os4) s0fVar.c).n(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        ((os4) s0fVar.c).x(i9, (i12 >> 31) ^ (i12 << 1));
                    }
                    break;
                case 16:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        i = 1;
                        ((os4) s0fVar.c).z(i9, (j2 << 1) ^ (j2 >> c2));
                    } else {
                        i = 1;
                    }
                    break;
                case 17:
                    z = false;
                    if (fVar.t(obj, i7, i6, i8, i2)) {
                        s0fVar.F(i9, unsafe.getObject(obj, j), fVar.q(i7));
                    }
                    i = 1;
                    break;
                case 18:
                    z = false;
                    h.p(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 19:
                    z = false;
                    h.t(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 20:
                    z = false;
                    h.w(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 21:
                    z = false;
                    h.E(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 22:
                    z = false;
                    h.v(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 23:
                    z = false;
                    h.s(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 24:
                    z = false;
                    h.r(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    z = false;
                    h.n(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    h.C(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar);
                    z = false;
                    i = 1;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    h.x(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, fVar.q(i7));
                    z = false;
                    i = 1;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    h.o(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar);
                    z = false;
                    i = 1;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    z2 = false;
                    h.D(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case 30:
                    z2 = false;
                    h.q(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    z2 = false;
                    h.y(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case 32:
                    z2 = false;
                    h.z(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    z2 = false;
                    h.A(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    z2 = false;
                    h.B(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    h.p(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    h.t(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    h.w(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    h.E(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    h.v(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 40:
                    h.s(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 41:
                    h.r(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    h.n(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    h.D(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 44:
                    h.q(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 45:
                    h.y(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 46:
                    h.z(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 47:
                    h.A(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 48:
                    h.B(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 49:
                    h.u(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, fVar.q(i7));
                    z = false;
                    break;
                case 50:
                    fVar.S(s0fVar, i9, unsafe.getObject(obj, j), i7);
                    z = false;
                    break;
                case 51:
                    if (fVar.v(i9, i7, obj)) {
                        double dDoubleValue2 = ((Double) gd10.j(obj, j)).doubleValue();
                        os4 os4Var7 = (os4) s0fVar.c;
                        os4Var7.getClass();
                        os4Var7.n(i9, Double.doubleToRawLongBits(dDoubleValue2));
                    }
                    z = false;
                    break;
                case 52:
                    if (fVar.v(i9, i7, obj)) {
                        float fFloatValue2 = ((Float) gd10.j(obj, j)).floatValue();
                        os4 os4Var8 = (os4) s0fVar.c;
                        os4Var8.getClass();
                        os4Var8.l(i9, Float.floatToRawIntBits(fFloatValue2));
                    }
                    z = false;
                    break;
                case 53:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).z(i9, E(j, obj));
                    }
                    z = false;
                    break;
                case 54:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).z(i9, E(j, obj));
                    }
                    z = false;
                    break;
                case 55:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).p(i9, D(j, obj));
                    }
                    z = false;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).n(i9, E(j, obj));
                    }
                    z = false;
                    break;
                case 57:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).l(i9, D(j, obj));
                    }
                    z = false;
                    break;
                case 58:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).h(i9, ((Boolean) gd10.j(obj, j)).booleanValue());
                    }
                    z = false;
                    break;
                case 59:
                    if (fVar.v(i9, i7, obj)) {
                        T(i9, unsafe.getObject(obj, j), s0fVar);
                    }
                    z = false;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).s(i9, (q1l) unsafe.getObject(obj, j), fVar.q(i7));
                    }
                    z = false;
                    break;
                case 61:
                    if (fVar.v(i9, i7, obj)) {
                        s0fVar.D(i9, (xr3) unsafe.getObject(obj, j));
                    }
                    z = false;
                    break;
                case 62:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).x(i9, D(j, obj));
                    }
                    z = false;
                    break;
                case 63:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).p(i9, D(j, obj));
                    }
                    z = false;
                    break;
                case 64:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).l(i9, D(j, obj));
                    }
                    z = false;
                    break;
                case 65:
                    if (fVar.v(i9, i7, obj)) {
                        ((os4) s0fVar.c).n(i9, E(j, obj));
                    }
                    z = false;
                    break;
                case 66:
                    if (fVar.v(i9, i7, obj)) {
                        int iD2 = D(j, obj);
                        ((os4) s0fVar.c).x(i9, (iD2 >> 31) ^ (iD2 << 1));
                    }
                    z = false;
                    break;
                case 67:
                    if (fVar.v(i9, i7, obj)) {
                        long jE2 = E(j, obj);
                        ((os4) s0fVar.c).z(i9, (jE2 << i) ^ (jE2 >> c2));
                    }
                    z = false;
                    break;
                case 68:
                    if (fVar.v(i9, i7, obj)) {
                        s0fVar.F(i9, unsafe.getObject(obj, j), fVar.q(i7));
                    }
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
            i7 += 3;
            fVar = this;
            c = c2;
            i4 = i;
            i3 = 1048575;
        }
        ((k) iVar).getClass();
        ((d) obj).unknownFields.e(s0fVar);
    }

    /* JADX WARN: Code duplicated, block: B:214:0x0749 A[Catch: all -> 0x00f9, TryCatch #6 {all -> 0x00f9, blocks: (B:64:0x00e4, B:212:0x0744, B:214:0x0749, B:215:0x074e, B:68:0x0100, B:69:0x0118, B:70:0x0130, B:71:0x0149, B:72:0x0162, B:74:0x0172, B:77:0x0179, B:79:0x0182, B:80:0x0190, B:81:0x01a8, B:82:0x01b7, B:83:0x01cd, B:84:0x01d5, B:85:0x01ed, B:86:0x0207, B:87:0x0221, B:88:0x023a, B:89:0x0253, B:90:0x026c, B:91:0x0286, B:94:0x02a1, B:109:0x02e5, B:111:0x02f0, B:112:0x02ff, B:113:0x030e, B:155:0x0451, B:156:0x045e, B:159:0x0474, B:168:0x0496, B:170:0x049e, B:171:0x04b1, B:172:0x04c4, B:173:0x04d7, B:174:0x04ea, B:175:0x04fd, B:176:0x0510, B:177:0x0523, B:178:0x0536, B:179:0x0551, B:180:0x056d, B:181:0x0589, B:182:0x05a5, B:183:0x05c1, B:185:0x05d9, B:188:0x05e0, B:190:0x05e7, B:191:0x05f2, B:192:0x060d, B:193:0x0623, B:194:0x063e, B:195:0x064c, B:196:0x066a, B:197:0x0687, B:198:0x06a4, B:199:0x06c0, B:200:0x06dc, B:201:0x06f8, B:202:0x0717, B:203:0x072c, B:207:0x0737), top: B:244:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:219:0x0757 A[LOOP:3: B:218:0x0755->B:219:0x0757, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:221:0x076a  */
    /* JADX WARN: Code duplicated, block: B:226:0x077e A[LOOP:2: B:225:0x077c->B:226:0x077e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:228:0x078f  */
    /* JADX WARN: Code duplicated, block: B:277:0x0754 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.jwu
    public final void f(Object obj, c cVar, y5c y5cVar) throws Throwable {
        i iVar;
        Object objN;
        j jVar;
        d dVar;
        i iVar2;
        Object objN2;
        Object obj2;
        i iVar3;
        c cVar2;
        Object obj3;
        f fVar;
        Object objN3;
        c cVar3;
        Object obj4;
        this = this;
        c cVar4 = cVar;
        y5c y5cVar2 = y5cVar;
        y5cVar2.getClass();
        l(obj);
        i iVar4 = this.l;
        int[] iArr = this.g;
        int i = this.i;
        int i2 = this.h;
        Object objA = null;
        while (true) {
            try {
                int iA = cVar4.a();
                int iN = (iA < this.c || iA > this.d) ? -1 : this.N(iA, 0);
                if (iN >= 0) {
                    iVar2 = iVar4;
                    obj2 = obj;
                    try {
                        int iR = this.R(iN);
                        try {
                            try {
                                int iQ = Q(iR);
                                sgi sgiVar = this.k;
                                switch (iQ) {
                                    case 0:
                                        obj3 = obj2;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        c cVar5 = cVar4;
                                        long jC = C(iR);
                                        cVar5.w(1);
                                        try {
                                            cVar2 = cVar;
                                            gd10.c.g(obj3, jC, cVar5.a.o());
                                            fVar.L(iN, obj3);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            cVar2 = cVar;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 1:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC2 = C(iR);
                                        cVar3.w(5);
                                        gd10.c.h(obj2, jC2, cVar3.a.s());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 2:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC3 = C(iR);
                                        cVar3.w(0);
                                        gd10.p(jC3, obj2, cVar3.a.u());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 3:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC4 = C(iR);
                                        cVar3.w(0);
                                        gd10.p(jC4, obj2, cVar3.a.D());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 4:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC5 = C(iR);
                                        cVar3.w(0);
                                        gd10.o(obj2, jC5, cVar3.a.t());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 5:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC6 = C(iR);
                                        cVar3.w(1);
                                        gd10.p(jC6, obj2, cVar3.a.r());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 6:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC7 = C(iR);
                                        cVar3.w(5);
                                        gd10.o(obj2, jC7, cVar3.a.q());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 7:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC8 = C(iR);
                                        cVar3.w(0);
                                        gd10.c.e(obj2, jC8, cVar3.a.l());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 8:
                                        iVar3 = iVar2;
                                        f fVar2 = this;
                                        cVar3 = cVar4;
                                        fVar2.I(iR, cVar3, obj2);
                                        fVar2.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 9:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        f fVar3 = this;
                                        q1l q1lVar = (q1l) fVar3.z(iN, obj2);
                                        jwu jwuVarQ = fVar3.q(iN);
                                        cVar3.w(2);
                                        cVar3.c(q1lVar, jwuVarQ, y5cVar2);
                                        fVar3.O(iN, obj2, q1lVar);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 10:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        gd10.q(obj2, C(iR), cVar3.e());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 11:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC9 = C(iR);
                                        cVar3.w(0);
                                        gd10.o(obj2, jC9, cVar3.a.C());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 12:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        f fVar4 = this;
                                        cVar3.w(0);
                                        int iP = cVar3.a.p();
                                        vvg vvgVarO = fVar4.o(iN);
                                        if (vvgVarO == null || vvgVarO.a(iP)) {
                                            gd10.o(obj2, C(iR), iP);
                                            fVar4.L(iN, obj2);
                                        } else {
                                            objA = h.m(obj2, iA, iP, objA, iVar3);
                                        }
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 13:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC10 = C(iR);
                                        cVar3.w(5);
                                        gd10.o(obj2, jC10, cVar3.a.v());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 14:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC11 = C(iR);
                                        cVar3.w(1);
                                        gd10.p(jC11, obj2, cVar3.a.w());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 15:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC12 = C(iR);
                                        cVar3.w(0);
                                        gd10.o(obj2, jC12, cVar3.a.x());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 16:
                                        iVar3 = iVar2;
                                        cVar3 = cVar4;
                                        long jC13 = C(iR);
                                        cVar3.w(0);
                                        gd10.p(jC13, obj2, cVar3.a.y());
                                        this.L(iN, obj2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 17:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        f fVar5 = this;
                                        q1l q1lVar2 = (q1l) fVar5.z(iN, obj2);
                                        jwu jwuVarQ2 = fVar5.q(iN);
                                        cVar3.w(3);
                                        cVar3.b(q1lVar2, jwuVarQ2, y5cVar2);
                                        fVar5.O(iN, obj2, q1lVar2);
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 18:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.g(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 19:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.l(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 20:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.n(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 21:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.u(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 22:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.m(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 23:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.k(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 24:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.j(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                        cVar3 = cVar4;
                                        iVar3 = iVar2;
                                        cVar3.d(sgiVar.c(C(iR), obj2));
                                        cVar2 = cVar3;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                        cVar3 = cVar4;
                                        obj3 = obj2;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        try {
                                            fVar.J(iR, cVar3, obj3);
                                            cVar2 = cVar3;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                            cVar2 = cVar3;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                        cVar2 = cVar4;
                                        obj3 = obj2;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        try {
                                            try {
                                                this.H(obj3, iR, cVar4, fVar.q(iN), y5cVar);
                                                cVar3 = cVar4;
                                                cVar2 = cVar3;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                                fVar = this;
                                                cVar2 = cVar4;
                                                iVar3.getClass();
                                                if (objA == null) {
                                                    objA = iVar3.a(obj3);
                                                }
                                                if (!iVar3.b(0, cVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i2 < i) {
                                                        objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                        i2++;
                                                        fVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        jVar = (j) objN3;
                                                        dVar = (d) obj;
                                                        dVar.unknownFields = jVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                iVar = iVar3;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        cVar2.f(sgiVar.c(C(iR), obj2));
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                        cVar2 = cVar4;
                                        obj3 = obj2;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        try {
                                            cVar2.t(sgiVar.c(C(iR), obj3));
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 30:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        fVar = this;
                                        try {
                                            List listC = sgiVar.c(C(iR), obj2);
                                            cVar2.h(listC);
                                            obj4 = obj2;
                                            Object obj5 = objA;
                                            try {
                                                objA = h.j(obj4, iA, listC, fVar.o(iN), obj5, iVar);
                                                iVar3 = iVar;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                                objA = obj5;
                                                iVar3 = iVar;
                                                obj3 = obj4;
                                                iVar3.getClass();
                                                if (objA == null) {
                                                    objA = iVar3.a(obj3);
                                                }
                                                if (!iVar3.b(0, cVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i2 < i) {
                                                        objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                        i2++;
                                                        fVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        jVar = (j) objN3;
                                                        dVar = (d) obj;
                                                        dVar.unknownFields = jVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objA = obj5;
                                                iVar3 = iVar;
                                                iVar = iVar3;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                            iVar4 = iVar3;
                                            cVar4 = cVar2;
                                            y5cVar2 = y5cVar;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            objN = objA;
                                            while (i2 < i) {
                                                objN = n(obj, iArr[i2], objN, iVar, obj);
                                                i2++;
                                            }
                                            if (objN != null) {
                                                ((k) iVar).getClass();
                                                ((d) obj).unknownFields = (j) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.o(sgiVar.c(C(iR), obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 32:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.p(sgiVar.c(C(iR), obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.q(sgiVar.c(C(iR), obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.r(sgiVar.c(C(iR), obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.g(sgiVar.c(C(iR), obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.l(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.n(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.u(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.m(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 40:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.k(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 41:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.j(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                        cVar2 = cVar4;
                                        iVar = iVar2;
                                        cVar2.d(sgiVar.c(iR & 1048575, obj2));
                                        iVar3 = iVar;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                                        cVar2 = cVar4;
                                        obj3 = obj2;
                                        iVar = iVar2;
                                        fVar = this;
                                        try {
                                            try {
                                                cVar2.t(sgiVar.c(iR & 1048575, obj3));
                                                iVar3 = iVar;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                            iVar3 = iVar;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 44:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        try {
                                            List listC2 = sgiVar.c(iR & 1048575, obj2);
                                            cVar2.h(listC2);
                                            Object obj6 = objA;
                                            iVar4 = iVar3;
                                            try {
                                                objA = h.j(obj2, iA, listC2, fVar.o(iN), obj6, iVar4);
                                                iVar = iVar4;
                                                iVar3 = iVar;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                                objA = obj6;
                                                obj3 = obj2;
                                                iVar3 = iVar4;
                                                iVar3.getClass();
                                                if (objA == null) {
                                                    objA = iVar3.a(obj3);
                                                }
                                                if (!iVar3.b(0, cVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i2 < i) {
                                                        objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                        i2++;
                                                        fVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        jVar = (j) objN3;
                                                        dVar = (d) obj;
                                                        dVar.unknownFields = jVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                objA = obj6;
                                                iVar = iVar4;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                            iVar4 = iVar3;
                                            cVar4 = cVar2;
                                            y5cVar2 = y5cVar;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            iVar = iVar3;
                                            objN = objA;
                                            while (i2 < i) {
                                                objN = n(obj, iArr[i2], objN, iVar, obj);
                                                i2++;
                                            }
                                            if (objN != null) {
                                                ((k) iVar).getClass();
                                                ((d) obj).unknownFields = (j) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                    case 45:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        obj4 = obj2;
                                        cVar2.o(sgiVar.c(iR & 1048575, obj4));
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 46:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        obj4 = obj2;
                                        cVar2.p(sgiVar.c(iR & 1048575, obj4));
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 47:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        obj4 = obj2;
                                        cVar2.q(sgiVar.c(iR & 1048575, obj4));
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 48:
                                        cVar2 = cVar4;
                                        iVar3 = iVar2;
                                        fVar = this;
                                        obj4 = obj2;
                                        try {
                                            cVar2.r(sgiVar.c(iR & 1048575, obj4));
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                            obj3 = obj4;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 49:
                                        iVar3 = iVar2;
                                        try {
                                            obj3 = obj;
                                            try {
                                                this.G(obj3, iR & 1048575, cVar, this.q(iN), y5cVar);
                                                obj4 = obj3;
                                                cVar2 = cVar;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                                                fVar = this;
                                                cVar2 = cVar;
                                                iVar3.getClass();
                                                if (objA == null) {
                                                    objA = iVar3.a(obj3);
                                                }
                                                if (!iVar3.b(0, cVar2, objA)) {
                                                    objN3 = objA;
                                                    while (i2 < i) {
                                                        objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                        i2++;
                                                        fVar = this;
                                                        obj3 = obj;
                                                    }
                                                    if (objN3 != null) {
                                                        jVar = (j) objN3;
                                                        dVar = (d) obj;
                                                        dVar.unknownFields = jVar;
                                                    }
                                                    return;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                iVar = iVar3;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                            iVar4 = iVar3;
                                            cVar4 = cVar2;
                                            y5cVar2 = y5cVar;
                                        } catch (Throwable th8) {
                                            th = th8;
                                        }
                                        break;
                                    case 50:
                                        iVar3 = iVar2;
                                        try {
                                            this.w(obj2, iN, this.p(iN), y5cVar2, cVar);
                                            cVar2 = cVar;
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused11) {
                                            obj3 = obj;
                                            cVar2 = cVar;
                                            fVar = this;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 51:
                                        iVar3 = iVar2;
                                        cVar4.w(1);
                                        gd10.q(obj2, iR & 1048575, Double.valueOf(cVar4.a.o()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 52:
                                        iVar3 = iVar2;
                                        cVar4.w(5);
                                        gd10.q(obj2, iR & 1048575, Float.valueOf(cVar4.a.s()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 53:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Long.valueOf(cVar4.a.u()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 54:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Long.valueOf(cVar4.a.D()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 55:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Integer.valueOf(cVar4.a.t()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case SyslogConstants.LOG_NEWS /* 56 */:
                                        iVar3 = iVar2;
                                        cVar4.w(1);
                                        gd10.q(obj2, iR & 1048575, Long.valueOf(cVar4.a.r()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 57:
                                        iVar3 = iVar2;
                                        cVar4.w(5);
                                        gd10.q(obj2, iR & 1048575, Integer.valueOf(cVar4.a.q()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 58:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Boolean.valueOf(cVar4.a.l()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 59:
                                        iVar3 = iVar2;
                                        this.I(iR, cVar4, obj2);
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case MapView.DEFAULT_FPS /* 60 */:
                                        iVar3 = iVar2;
                                        q1l q1lVar3 = (q1l) this.A(iA, iN, obj2);
                                        jwu jwuVarQ3 = this.q(iN);
                                        cVar4.w(2);
                                        cVar4.c(q1lVar3, jwuVarQ3, y5cVar2);
                                        this.P(iA, iN, obj2, q1lVar3);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 61:
                                        iVar3 = iVar2;
                                        gd10.q(obj2, iR & 1048575, cVar4.e());
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 62:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Integer.valueOf(cVar4.a.C()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 63:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        int iP2 = cVar4.a.p();
                                        vvg vvgVarO2 = this.o(iN);
                                        if (vvgVarO2 == null || vvgVarO2.a(iP2)) {
                                            gd10.q(obj2, iR & 1048575, Integer.valueOf(iP2));
                                            this.M(iA, iN, obj2);
                                        } else {
                                            objA = h.m(obj2, iA, iP2, objA, iVar3);
                                        }
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 64:
                                        iVar3 = iVar2;
                                        cVar4.w(5);
                                        gd10.q(obj2, iR & 1048575, Integer.valueOf(cVar4.a.v()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 65:
                                        iVar3 = iVar2;
                                        cVar4.w(1);
                                        gd10.q(obj2, iR & 1048575, Long.valueOf(cVar4.a.w()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 66:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Integer.valueOf(cVar4.a.x()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 67:
                                        iVar3 = iVar2;
                                        cVar4.w(0);
                                        gd10.q(obj2, iR & 1048575, Long.valueOf(cVar4.a.y()));
                                        this.M(iA, iN, obj2);
                                        cVar2 = cVar4;
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    case 68:
                                        iVar3 = iVar2;
                                        try {
                                            try {
                                                q1l q1lVar4 = (q1l) this.A(iA, iN, obj2);
                                                jwu jwuVarQ4 = this.q(iN);
                                                cVar4.w(3);
                                                cVar4.b(q1lVar4, jwuVarQ4, y5cVar2);
                                                this.P(iA, iN, obj2, q1lVar4);
                                                cVar2 = cVar4;
                                            } catch (Throwable th9) {
                                                th = th9;
                                                iVar = iVar3;
                                                objN = objA;
                                                while (i2 < i) {
                                                    objN = n(obj, iArr[i2], objN, iVar, obj);
                                                    i2++;
                                                }
                                                if (objN != null) {
                                                    ((k) iVar).getClass();
                                                    ((d) obj).unknownFields = (j) objN;
                                                }
                                                throw th;
                                            }
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused12) {
                                            fVar = this;
                                            cVar2 = cVar4;
                                            obj3 = obj2;
                                            iVar3.getClass();
                                            if (objA == null) {
                                                objA = iVar3.a(obj3);
                                            }
                                            if (!iVar3.b(0, cVar2, objA)) {
                                                objN3 = objA;
                                                while (i2 < i) {
                                                    objN3 = fVar.n(obj3, iArr[i2], objN3, iVar3, obj);
                                                    i2++;
                                                    fVar = this;
                                                    obj3 = obj;
                                                }
                                                if (objN3 != null) {
                                                    jVar = (j) objN3;
                                                    dVar = (d) obj;
                                                    dVar.unknownFields = jVar;
                                                }
                                                return;
                                            }
                                        }
                                        iVar4 = iVar3;
                                        cVar4 = cVar2;
                                        y5cVar2 = y5cVar;
                                        break;
                                    default:
                                        if (objA == null) {
                                            objA = iVar2.a(obj2);
                                        }
                                        try {
                                            if (!iVar2.b(0, cVar4, objA)) {
                                                objN2 = objA;
                                                while (i2 < i) {
                                                    i iVar5 = iVar2;
                                                    objN2 = this.n(obj, iArr[i2], objN2, iVar5, obj);
                                                    obj2 = obj;
                                                    i2++;
                                                    iVar2 = iVar5;
                                                }
                                                if (objN2 == null) {
                                                    return;
                                                }
                                                jVar = (j) objN2;
                                                dVar = (d) obj2;
                                            } else {
                                                cVar2 = cVar4;
                                                iVar3 = iVar2;
                                                iVar4 = iVar3;
                                                cVar4 = cVar2;
                                                y5cVar2 = y5cVar;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            iVar3 = iVar2;
                                            iVar = iVar3;
                                            objN = objA;
                                            while (i2 < i) {
                                                objN = n(obj, iArr[i2], objN, iVar, obj);
                                                i2++;
                                            }
                                            if (objN != null) {
                                                ((k) iVar).getClass();
                                                ((d) obj).unknownFields = (j) objN;
                                            }
                                            throw th;
                                        }
                                        break;
                                }
                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused13) {
                                cVar2 = cVar4;
                                obj3 = obj2;
                                iVar3 = iVar2;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            iVar3 = iVar2;
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        iVar = iVar2;
                        objN = objA;
                        while (i2 < i) {
                            objN = n(obj, iArr[i2], objN, iVar, obj);
                            i2++;
                        }
                        if (objN != null) {
                            ((k) iVar).getClass();
                            ((d) obj).unknownFields = (j) objN;
                        }
                        throw th;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    Object objN4 = objA;
                    while (i2 < i) {
                        i iVar6 = iVar4;
                        objN4 = this.n(obj, iArr[i2], objN4, iVar6, obj);
                        iVar4 = iVar6;
                        i2++;
                        this = this;
                    }
                    if (objN4 == null) {
                        return;
                    }
                    ((k) iVar4).getClass();
                    jVar = (j) objN4;
                    dVar = (d) obj;
                } else {
                    try {
                        iVar4.getClass();
                        if (objA == null) {
                            objA = iVar4.a(obj);
                        }
                        if (!iVar4.b(0, cVar4, objA)) {
                            objN2 = objA;
                            while (i2 < i) {
                                i iVar7 = iVar4;
                                objN2 = n(obj, iArr[i2], objN2, iVar7, obj);
                                i2++;
                                iVar4 = iVar7;
                            }
                            obj2 = obj;
                            if (objN2 == null) {
                                return;
                            }
                            jVar = (j) objN2;
                            dVar = (d) obj2;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        iVar2 = iVar4;
                        iVar = iVar2;
                        objN = objA;
                        while (i2 < i) {
                            objN = n(obj, iArr[i2], objN, iVar, obj);
                            i2++;
                        }
                        if (objN != null) {
                            ((k) iVar).getClass();
                            ((d) obj).unknownFields = (j) objN;
                        }
                        throw th;
                    }
                }
            } catch (Throwable th14) {
                th = th14;
            }
        }
        dVar.unknownFields = jVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.jwu
    public final int g(d dVar) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iR = R(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iR;
            int i6 = 1237;
            int iHashCode = 37;
            switch (Q(iR)) {
                case 0:
                    i = i3 * 53;
                    iB = dwg.b(Double.doubleToLongBits(gd10.c.c(j, dVar)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(gd10.c.d(j, dVar));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = dwg.b(gd10.i(dVar, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = dwg.b(gd10.i(dVar, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = dwg.b(gd10.i(dVar, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = gd10.c.a(j, dVar);
                    Charset charset = dwg.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) gd10.j(dVar, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objJ = gd10.j(dVar, j);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = gd10.j(dVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = dwg.b(gd10.i(dVar, j));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = gd10.h(dVar, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = dwg.b(gd10.i(dVar, j));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objJ2 = gd10.j(dVar, j);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                case 30:
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                case 32:
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                case 40:
                case 41:
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i3 * 53;
                    iB = gd10.j(dVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = gd10.j(dVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(Double.doubleToLongBits(((Double) gd10.j(dVar, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) gd10.j(dVar, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(E(j, dVar));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(E(j, dVar));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(E(j, dVar));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (v(i5, i4, dVar)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) gd10.j(dVar, j)).booleanValue();
                        Charset charset2 = dwg.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = ((String) gd10.j(dVar, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = gd10.j(dVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = gd10.j(dVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(E(j, dVar));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = D(j, dVar);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = dwg.b(E(j, dVar));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (v(i5, i4, dVar)) {
                        i = i3 * 53;
                        iB = gd10.j(dVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((k) this.l).getClass();
        return dVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01de  */
    @Override // defpackage.jwu
    public final int h(d dVar) {
        int i;
        int iC;
        int iC2;
        int iC3;
        int iE;
        int iC4;
        int iA;
        int iC5;
        int iC6;
        int iB;
        int iC7;
        int iH;
        int iC8;
        int iC9;
        int size;
        int i2;
        int iC10;
        int iC11;
        int iH2;
        int iC12;
        int iC13;
        int iE2;
        int iC14;
        int iA2;
        int iB2;
        f fVar = this;
        d dVar2 = dVar;
        int i3 = 0;
        int i4 = 0;
        int iA3 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = fVar.a;
            if (i3 >= iArr.length) {
                ((k) fVar.l).getClass();
                return dVar2.unknownFields.b() + iA3;
            }
            int iR = fVar.R(i3);
            int iQ = Q(iR);
            int i6 = iArr[i3];
            int i7 = iArr[i3 + 2];
            int i8 = i7 & 1048575;
            Unsafe unsafe = o;
            if (iQ <= 17) {
                if (i8 != i5) {
                    i4 = i8 == 1048575 ? 0 : unsafe.getInt(dVar2, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iR & 1048575;
            if (iQ >= xvc.DOUBLE_LIST_PACKED.id()) {
                xvc.SINT64_LIST_PACKED.id();
            }
            switch (iQ) {
                case 0:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC = os4.c(i6);
                        iC8 = iC + 8;
                        iA3 += iC8;
                    }
                    break;
                case 1:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC2 = os4.c(i6);
                        iC6 = iC2 + 4;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 2:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        long j2 = unsafe.getLong(dVar2, j);
                        iC3 = os4.c(i6);
                        iE = os4.e(j2);
                        iA3 += iE + iC3;
                    }
                    fVar = this;
                    break;
                case 3:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        long j3 = unsafe.getLong(dVar2, j);
                        iC3 = os4.c(i6);
                        iE = os4.e(j3);
                        iA3 += iE + iC3;
                    }
                    fVar = this;
                    break;
                case 4:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        int i9 = unsafe.getInt(dVar2, j);
                        iC4 = os4.c(i6);
                        iA = os4.a(i9);
                        iA3 += iA + iC4;
                    }
                    fVar = this;
                    break;
                case 5:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC5 = os4.c(i6);
                        iC6 = iC5 + 8;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 6:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC2 = os4.c(i6);
                        iC6 = iC2 + 4;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 7:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC6 = os4.c(i6) + 1;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 8:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(dVar2, j);
                        if (object instanceof xr3) {
                            int iC15 = os4.c(i6);
                            int size2 = ((xr3) object).size();
                            iB = d6e.A(size2, size2, iC15, iA3);
                        } else {
                            iB = os4.b((String) object) + os4.c(i6) + iA3;
                        }
                        iA3 = iB;
                    }
                    fVar = this;
                    break;
                case 9:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        Object object2 = unsafe.getObject(dVar2, j);
                        jwu jwuVarQ = fVar.q(i3);
                        Class cls = h.a;
                        int iC16 = os4.c(i6);
                        int iH3 = ((a) ((q1l) object2)).h(jwuVarQ);
                        iA3 = d6e.A(iH3, iH3, iC16, iA3);
                    }
                    break;
                case 10:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        xr3 xr3Var = (xr3) unsafe.getObject(dVar2, j);
                        int iC17 = os4.c(i6);
                        int size3 = xr3Var.size();
                        iA3 = d6e.A(size3, size3, iC17, iA3);
                    }
                    fVar = this;
                    break;
                case 11:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        int i10 = unsafe.getInt(dVar2, j);
                        iC4 = os4.c(i6);
                        iA = os4.d(i10);
                        iA3 += iA + iC4;
                    }
                    fVar = this;
                    break;
                case 12:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        int i11 = unsafe.getInt(dVar2, j);
                        iC4 = os4.c(i6);
                        iA = os4.a(i11);
                        iA3 += iA + iC4;
                    }
                    fVar = this;
                    break;
                case 13:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC2 = os4.c(i6);
                        iC6 = iC2 + 4;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 14:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        iC5 = os4.c(i6);
                        iC6 = iC5 + 8;
                        iA3 += iC6;
                    }
                    fVar = this;
                    dVar2 = dVar;
                    break;
                case 15:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        int i12 = unsafe.getInt(dVar2, j);
                        iC4 = os4.c(i6);
                        iA = os4.d((i12 >> 31) ^ (i12 << 1));
                        iA3 += iA + iC4;
                    }
                    fVar = this;
                    break;
                case 16:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        long j4 = unsafe.getLong(dVar2, j);
                        iC3 = os4.c(i6);
                        iE = os4.e((j4 << 1) ^ (j4 >> 63));
                        iA3 += iE + iC3;
                    }
                    fVar = this;
                    break;
                case 17:
                    if (fVar.t(dVar2, i3, i5, i4, i)) {
                        q1l q1lVar = (q1l) unsafe.getObject(dVar2, j);
                        jwu jwuVarQ2 = fVar.q(i3);
                        iC7 = os4.c(i6) * 2;
                        iH = ((a) q1lVar).h(jwuVarQ2);
                        iC8 = iH + iC7;
                        iA3 += iC8;
                    }
                    break;
                case 18:
                    iC8 = h.c(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case 19:
                    iC8 = h.b(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(dVar2, j);
                    Class cls2 = h.a;
                    if (list.size() == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = (os4.c(i6) * list.size()) + h.e(list);
                    }
                    iA3 += iC9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(dVar2, j);
                    Class cls3 = h.a;
                    size = list2.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.i(list2);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(dVar2, j);
                    Class cls4 = h.a;
                    size = list3.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.d(list3);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case 23:
                    iC8 = h.c(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case 24:
                    iC8 = h.b(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(dVar2, j);
                    Class cls5 = h.a;
                    int size4 = list4.size();
                    iA3 += size4 == 0 ? 0 : (os4.c(i6) + 1) * size4;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(dVar2, j);
                    Class cls6 = h.a;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = os4.c(i6) * size5;
                        if (list5 instanceof b2i) {
                            b2i b2iVar = (b2i) list5;
                            for (int i13 = 0; i13 < size5; i13++) {
                                Object objW = b2iVar.w(i13);
                                if (objW instanceof xr3) {
                                    int size6 = ((xr3) objW).size();
                                    iC9 = os4.d(size6) + size6 + iC9;
                                } else {
                                    iC9 = os4.b((String) objW) + iC9;
                                }
                            }
                        } else {
                            for (int i14 = 0; i14 < size5; i14++) {
                                Object obj = list5.get(i14);
                                if (obj instanceof xr3) {
                                    int size7 = ((xr3) obj).size();
                                    iC9 = os4.d(size7) + size7 + iC9;
                                } else {
                                    iC9 = os4.b((String) obj) + iC9;
                                }
                            }
                        }
                    }
                    iA3 += iC9;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(dVar2, j);
                    jwu jwuVarQ3 = fVar.q(i3);
                    Class cls7 = h.a;
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iC11 = 0;
                    } else {
                        iC11 = os4.c(i6) * size8;
                        for (int i15 = 0; i15 < size8; i15++) {
                            int iH4 = ((a) ((q1l) list6.get(i15))).h(jwuVarQ3);
                            iC11 += os4.d(iH4) + iH4;
                        }
                    }
                    iA3 += iC11;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(dVar2, j);
                    Class cls8 = h.a;
                    int size9 = list7.size();
                    if (size9 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = os4.c(i6) * size9;
                        for (int i16 = 0; i16 < list7.size(); i16++) {
                            int size10 = ((xr3) list7.get(i16)).size();
                            iC9 += os4.d(size10) + size10;
                        }
                    }
                    iA3 += iC9;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(dVar2, j);
                    Class cls9 = h.a;
                    size = list8.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.h(list8);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(dVar2, j);
                    Class cls10 = h.a;
                    size = list9.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.a(list9);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    iC8 = h.b(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case 32:
                    iC8 = h.c(i6, (List) unsafe.getObject(dVar2, j));
                    iA3 += iC8;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list10 = (List) unsafe.getObject(dVar2, j);
                    Class cls11 = h.a;
                    size = list10.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.f(list10);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(dVar2, j);
                    Class cls12 = h.a;
                    size = list11.size();
                    if (size == 0) {
                        iC9 = 0;
                    } else {
                        i2 = h.g(list11);
                        iC10 = os4.c(i6);
                        iC9 = (iC10 * size) + i2;
                    }
                    iA3 += iC9;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(dVar2, j);
                    Class cls13 = h.a;
                    int size11 = list12.size() * 8;
                    if (size11 > 0) {
                        iA3 = d6e.A(size11, os4.c(i6), size11, iA3);
                    }
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(dVar2, j);
                    Class cls14 = h.a;
                    int size12 = list13.size() * 4;
                    if (size12 > 0) {
                        iA3 = d6e.A(size12, os4.c(i6), size12, iA3);
                    }
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    int iE3 = h.e((List) unsafe.getObject(dVar2, j));
                    if (iE3 > 0) {
                        iA3 = d6e.A(iE3, os4.c(i6), iE3, iA3);
                    }
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    int i17 = h.i((List) unsafe.getObject(dVar2, j));
                    if (i17 > 0) {
                        iA3 = d6e.A(i17, os4.c(i6), i17, iA3);
                    }
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    int iD = h.d((List) unsafe.getObject(dVar2, j));
                    if (iD > 0) {
                        iA3 = d6e.A(iD, os4.c(i6), iD, iA3);
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(dVar2, j);
                    Class cls15 = h.a;
                    int size13 = list14.size() * 8;
                    if (size13 > 0) {
                        iA3 = d6e.A(size13, os4.c(i6), size13, iA3);
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(dVar2, j);
                    Class cls16 = h.a;
                    int size14 = list15.size() * 4;
                    if (size14 > 0) {
                        iA3 = d6e.A(size14, os4.c(i6), size14, iA3);
                    }
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(dVar2, j);
                    Class cls17 = h.a;
                    int size15 = list16.size();
                    if (size15 > 0) {
                        iA3 = d6e.A(size15, os4.c(i6), size15, iA3);
                    }
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    int iH5 = h.h((List) unsafe.getObject(dVar2, j));
                    if (iH5 > 0) {
                        iA3 = d6e.A(iH5, os4.c(i6), iH5, iA3);
                    }
                    break;
                case 44:
                    int iA4 = h.a((List) unsafe.getObject(dVar2, j));
                    if (iA4 > 0) {
                        iA3 = d6e.A(iA4, os4.c(i6), iA4, iA3);
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(dVar2, j);
                    Class cls18 = h.a;
                    int size16 = list17.size() * 4;
                    if (size16 > 0) {
                        iA3 = d6e.A(size16, os4.c(i6), size16, iA3);
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(dVar2, j);
                    Class cls19 = h.a;
                    int size17 = list18.size() * 8;
                    if (size17 > 0) {
                        iA3 = d6e.A(size17, os4.c(i6), size17, iA3);
                    }
                    break;
                case 47:
                    int iF = h.f((List) unsafe.getObject(dVar2, j));
                    if (iF > 0) {
                        iA3 = d6e.A(iF, os4.c(i6), iF, iA3);
                    }
                    break;
                case 48:
                    int iG = h.g((List) unsafe.getObject(dVar2, j));
                    if (iG > 0) {
                        iA3 = d6e.A(iG, os4.c(i6), iG, iA3);
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(dVar2, j);
                    jwu jwuVarQ4 = fVar.q(i3);
                    Class cls20 = h.a;
                    int size18 = list19.size();
                    if (size18 == 0) {
                        iH2 = 0;
                    } else {
                        iH2 = 0;
                        for (int i18 = 0; i18 < size18; i18++) {
                            iH2 += ((a) ((q1l) list19.get(i18))).h(jwuVarQ4) + (os4.c(i6) * 2);
                        }
                    }
                    iA3 += iH2;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(dVar2, j);
                    Object objP = fVar.p(i3);
                    fVar.m.getClass();
                    wzj wzjVar = (wzj) object3;
                    kzj kzjVar = (kzj) objP;
                    if (wzjVar.isEmpty()) {
                        iC9 = 0;
                    } else {
                        iC9 = 0;
                        for (Map.Entry entry : wzjVar.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            kzjVar.getClass();
                            int iC18 = os4.c(i6);
                            int iA5 = kzj.a(kzjVar.a, key, value);
                            iC9 = d6e.A(iA5, iA5, iC18, iC9);
                        }
                    }
                    iA3 += iC9;
                    break;
                case 51:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC = os4.c(i6);
                        iC8 = iC + 8;
                        iA3 += iC8;
                    }
                    break;
                case 52:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC12 = os4.c(i6);
                        iC8 = iC12 + 4;
                        iA3 += iC8;
                    }
                    break;
                case 53:
                    if (fVar.v(i6, i3, dVar2)) {
                        long jE = E(j, dVar2);
                        iC13 = os4.c(i6);
                        iE2 = os4.e(jE);
                        iA3 += iE2 + iC13;
                    }
                    break;
                case 54:
                    if (fVar.v(i6, i3, dVar2)) {
                        long jE2 = E(j, dVar2);
                        iC13 = os4.c(i6);
                        iE2 = os4.e(jE2);
                        iA3 += iE2 + iC13;
                    }
                    break;
                case 55:
                    if (fVar.v(i6, i3, dVar2)) {
                        int iD2 = D(j, dVar2);
                        iC14 = os4.c(i6);
                        iA2 = os4.a(iD2);
                        iC8 = iA2 + iC14;
                        iA3 += iC8;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC = os4.c(i6);
                        iC8 = iC + 8;
                        iA3 += iC8;
                    }
                    break;
                case 57:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC12 = os4.c(i6);
                        iC8 = iC12 + 4;
                        iA3 += iC8;
                    }
                    break;
                case 58:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC8 = os4.c(i6) + 1;
                        iA3 += iC8;
                    }
                    break;
                case 59:
                    if (fVar.v(i6, i3, dVar2)) {
                        Object object4 = unsafe.getObject(dVar2, j);
                        if (object4 instanceof xr3) {
                            int iC19 = os4.c(i6);
                            int size19 = ((xr3) object4).size();
                            iB2 = d6e.A(size19, size19, iC19, iA3);
                        } else {
                            iB2 = os4.b((String) object4) + os4.c(i6) + iA3;
                        }
                        iA3 = iB2;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (fVar.v(i6, i3, dVar2)) {
                        Object object5 = unsafe.getObject(dVar2, j);
                        jwu jwuVarQ5 = fVar.q(i3);
                        Class cls21 = h.a;
                        int iC20 = os4.c(i6);
                        int iH6 = ((a) ((q1l) object5)).h(jwuVarQ5);
                        iA3 = d6e.A(iH6, iH6, iC20, iA3);
                    }
                    break;
                case 61:
                    if (fVar.v(i6, i3, dVar2)) {
                        xr3 xr3Var2 = (xr3) unsafe.getObject(dVar2, j);
                        int iC21 = os4.c(i6);
                        int size20 = xr3Var2.size();
                        iA3 = d6e.A(size20, size20, iC21, iA3);
                    }
                    break;
                case 62:
                    if (fVar.v(i6, i3, dVar2)) {
                        int iD3 = D(j, dVar2);
                        iC14 = os4.c(i6);
                        iA2 = os4.d(iD3);
                        iC8 = iA2 + iC14;
                        iA3 += iC8;
                    }
                    break;
                case 63:
                    if (fVar.v(i6, i3, dVar2)) {
                        int iD4 = D(j, dVar2);
                        iC14 = os4.c(i6);
                        iA2 = os4.a(iD4);
                        iC8 = iA2 + iC14;
                        iA3 += iC8;
                    }
                    break;
                case 64:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC12 = os4.c(i6);
                        iC8 = iC12 + 4;
                        iA3 += iC8;
                    }
                    break;
                case 65:
                    if (fVar.v(i6, i3, dVar2)) {
                        iC = os4.c(i6);
                        iC8 = iC + 8;
                        iA3 += iC8;
                    }
                    break;
                case 66:
                    if (fVar.v(i6, i3, dVar2)) {
                        int iD5 = D(j, dVar2);
                        iC14 = os4.c(i6);
                        iA2 = os4.d((iD5 >> 31) ^ (iD5 << 1));
                        iC8 = iA2 + iC14;
                        iA3 += iC8;
                    }
                    break;
                case 67:
                    if (fVar.v(i6, i3, dVar2)) {
                        long jE3 = E(j, dVar2);
                        iC13 = os4.c(i6);
                        iE2 = os4.e((jE3 << 1) ^ (jE3 >> 63));
                        iA3 += iE2 + iC13;
                    }
                    break;
                case 68:
                    if (fVar.v(i6, i3, dVar2)) {
                        q1l q1lVar2 = (q1l) unsafe.getObject(dVar2, j);
                        jwu jwuVarQ6 = fVar.q(i3);
                        iC7 = os4.c(i6) * 2;
                        iH = ((a) q1lVar2).h(jwuVarQ6);
                        iC8 = iH + iC7;
                        iA3 += iC8;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.jwu
    public final boolean i(d dVar, d dVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iR = R(i);
                long j = iR & 1048575;
                switch (Q(iR)) {
                    case 0:
                        if (!k(dVar, dVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var = gd10.c;
                            if (Double.doubleToLongBits(ed10Var.c(j, dVar)) != Double.doubleToLongBits(ed10Var.c(j, dVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!k(dVar, dVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var2 = gd10.c;
                            if (Float.floatToIntBits(ed10Var2.d(j, dVar)) != Float.floatToIntBits(ed10Var2.d(j, dVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!k(dVar, dVar2, i) || gd10.i(dVar, j) != gd10.i(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 3:
                        if (!k(dVar, dVar2, i) || gd10.i(dVar, j) != gd10.i(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 4:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 5:
                        if (!k(dVar, dVar2, i) || gd10.i(dVar, j) != gd10.i(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 6:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 7:
                        if (!k(dVar, dVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var3 = gd10.c;
                            if (ed10Var3.a(j, dVar) != ed10Var3.a(j, dVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!k(dVar, dVar2, i) || !h.l(gd10.j(dVar, j), gd10.j(dVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 9:
                        if (!k(dVar, dVar2, i) || !h.l(gd10.j(dVar, j), gd10.j(dVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 10:
                        if (!k(dVar, dVar2, i) || !h.l(gd10.j(dVar, j), gd10.j(dVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 11:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 12:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 13:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 14:
                        if (!k(dVar, dVar2, i) || gd10.i(dVar, j) != gd10.i(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 15:
                        if (!k(dVar, dVar2, i) || gd10.h(dVar, j) != gd10.h(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 16:
                        if (!k(dVar, dVar2, i) || gd10.i(dVar, j) != gd10.i(dVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 17:
                        if (!k(dVar, dVar2, i) || !h.l(gd10.j(dVar, j), gd10.j(dVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    case 30:
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    case 32:
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    case 40:
                    case 41:
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        zL = h.l(gd10.j(dVar, j), gd10.j(dVar2, j));
                        break;
                    case 50:
                        zL = h.l(gd10.j(dVar, j), gd10.j(dVar2, j));
                        break;
                    case 51:
                    case 52:
                    case 53:
                    case 54:
                    case 55:
                    case SyslogConstants.LOG_NEWS /* 56 */:
                    case 57:
                    case 58:
                    case 59:
                    case MapView.DEFAULT_FPS /* 60 */:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j2 = iArr[i + 2] & 1048575;
                        if (gd10.h(dVar, j2) != gd10.h(dVar2, j2) || !h.l(gd10.j(dVar, j), gd10.j(dVar2, j))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                k kVar = (k) this.l;
                kVar.getClass();
                j jVar = dVar.unknownFields;
                kVar.getClass();
                if (jVar.equals(dVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.jwu
    public final void j(Object obj, byte[] bArr, int i, int i2, u42 u42Var) {
        F(obj, bArr, i, i2, 0, u42Var);
    }

    public final boolean k(d dVar, d dVar2, int i) {
        return s(i, dVar) == s(i, dVar2);
    }

    public final Object n(Object obj, int i, Object obj2, i iVar, Object obj3) {
        vvg vvgVarO;
        int i2 = this.a[i];
        Object objJ = gd10.j(obj, R(i) & 1048575);
        if (objJ == null || (vvgVarO = o(i)) == null) {
            return obj2;
        }
        zzj zzjVar = this.m;
        zzjVar.getClass();
        Object objP = p(i);
        zzjVar.getClass();
        c9j c9jVar = ((kzj) objP).a;
        Iterator it = ((wzj) objJ).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!vvgVarO.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = iVar.a(obj3);
                }
                tb60 tb60Var = new tb60(kzj.a(c9jVar, entry.getKey(), entry.getValue()));
                try {
                    kzj.b(tb60Var.G(), c9jVar, entry.getKey(), entry.getValue());
                    xr3 xr3VarA = tb60Var.A();
                    ((k) iVar).getClass();
                    ((j) obj2).d((i2 << 3) | 2, xr3VarA);
                    it.remove();
                } catch (IOException e) {
                    i1f.q(e);
                    return null;
                }
            }
        }
        return obj2;
    }

    public final vvg o(int i) {
        return (vvg) this.b[d6e.b(i, 3, 2, 1)];
    }

    public final Object p(int i) {
        return this.b[(i / 3) * 2];
    }

    public final jwu q(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        jwu jwuVar = (jwu) objArr[i2];
        if (jwuVar != null) {
            return jwuVar;
        }
        jwu jwuVarA = rnr.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = jwuVarA;
        return jwuVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean s(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & gd10.h(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iR = R(i);
        long j2 = iR & 1048575;
        switch (Q(iR)) {
            case 0:
                if (Double.doubleToRawLongBits(gd10.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(gd10.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (gd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (gd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (gd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return gd10.c.a(j2, obj);
            case 8:
                Object objJ = gd10.j(obj, j2);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof xr3) {
                    return !xr3.d.equals(objJ);
                }
                qfu.e();
                return false;
            case 9:
                if (gd10.j(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !xr3.d.equals(gd10.j(obj, j2));
            case 11:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (gd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (gd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (gd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (gd10.j(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean t(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return s(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean v(int i, int i2, Object obj) {
        return gd10.h(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void w(Object obj, int i, Object obj2, y5c y5cVar, c cVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long jR = R(i) & 1048575;
        Object objJ = gd10.j(obj, jR);
        zzj zzjVar = this.m;
        if (objJ == null) {
            zzjVar.getClass();
            objJ = wzj.c.c();
            gd10.q(obj, jR, objJ);
        } else {
            zzjVar.getClass();
            if (!((wzj) objJ).b) {
                zzjVar.getClass();
                wzj wzjVarC = wzj.c.c();
                zzjVar.a(wzjVarC, objJ);
                gd10.q(obj, jR, wzjVarC);
                objJ = wzjVarC;
            }
        }
        zzjVar.getClass();
        wzj wzjVar = (wzj) objJ;
        zzjVar.getClass();
        c9j c9jVar = ((kzj) obj2).a;
        cVar.w(2);
        bi4 bi4Var = cVar.a;
        int iK = bi4Var.k(bi4Var.C());
        Object obj3 = c9jVar.e;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = cVar.a();
                if (iA == Integer.MAX_VALUE || bi4Var.e()) {
                    break;
                }
                if (iA == 1) {
                    objI = cVar.i((b730) c9jVar.c, null, null);
                } else if (iA != 2) {
                    try {
                        if (!cVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!cVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = cVar.i((b730) c9jVar.d, obj3.getClass(), y5cVar);
                }
            } catch (Throwable th) {
                bi4Var.j(iK);
                throw th;
            }
        }
        wzjVar.put(objI, objI2);
        bi4Var.j(iK);
    }

    public final void x(int i, Object obj, Object obj2) {
        if (s(i, obj2)) {
            long jR = R(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                i1f.e(this.a[i], obj2);
                return;
            }
            jwu jwuVarQ = q(i);
            if (!s(i, obj)) {
                if (u(object)) {
                    d dVarD = jwuVarQ.d();
                    jwuVarQ.a(dVarD, object);
                    unsafe.putObject(obj, jR, dVarD);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                L(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!u(object2)) {
                d dVarD2 = jwuVarQ.d();
                jwuVarQ.a(dVarD2, object2);
                unsafe.putObject(obj, jR, dVarD2);
                object2 = dVarD2;
            }
            jwuVarQ.a(object2, object);
        }
    }

    public final void y(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (v(i2, i, obj2)) {
            long jR = R(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                i1f.e(iArr[i], obj2);
                return;
            }
            jwu jwuVarQ = q(i);
            if (!v(i2, i, obj)) {
                if (u(object)) {
                    d dVarD = jwuVarQ.d();
                    jwuVarQ.a(dVarD, object);
                    unsafe.putObject(obj, jR, dVarD);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                M(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!u(object2)) {
                d dVarD2 = jwuVarQ.d();
                jwuVarQ.a(dVarD2, object2);
                unsafe.putObject(obj, jR, dVarD2);
                object2 = dVarD2;
            }
            jwuVarQ.a(object2, object);
        }
    }

    public final Object z(int i, Object obj) {
        jwu jwuVarQ = q(i);
        long jR = R(i) & 1048575;
        if (!s(i, obj)) {
            return jwuVarQ.d();
        }
        Object object = o.getObject(obj, jR);
        if (u(object)) {
            return object;
        }
        d dVarD = jwuVarQ.d();
        if (object != null) {
            jwuVarQ.a(dVarD, object);
        }
        return dVarD;
    }
}
