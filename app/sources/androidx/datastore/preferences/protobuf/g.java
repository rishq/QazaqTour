package androidx.datastore.preferences.protobuf;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import defpackage.a0k;
import defpackage.a6c;
import defpackage.bi4;
import defpackage.bwg;
import defpackage.c9j;
import defpackage.ct10;
import defpackage.d2i;
import defpackage.d6c;
import defpackage.d6e;
import defpackage.d730;
import defpackage.ed10;
import defpackage.fb30;
import defpackage.fwg;
import defpackage.h730;
import defpackage.hd10;
import defpackage.i1f;
import defpackage.izr;
import defpackage.k530;
import defpackage.kwu;
import defpackage.lzj;
import defpackage.nnr;
import defpackage.ns4;
import defpackage.pvc;
import defpackage.qfu;
import defpackage.rbc;
import defpackage.rr4;
import defpackage.s0f;
import defpackage.snr;
import defpackage.tgi;
import defpackage.u;
import defpackage.ugi;
import defpackage.v0n;
import defpackage.xc10;
import defpackage.xzj;
import defpackage.yr3;
import defpackage.yvc;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class g implements kwu {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final a e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final v0n j;
    public final tgi k;
    public final j l;
    public final a0k m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new xc10((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public g(int[] iArr, Object[] objArr, int i, int i2, a aVar, int[] iArr2, int i3, int i4, v0n v0nVar, tgi tgiVar, j jVar, d6c d6cVar, a0k a0kVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = aVar instanceof e;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = v0nVar;
        this.k = tgiVar;
        this.l = jVar;
        this.e = aVar;
        this.m = a0kVar;
    }

    public static Field F(Class cls, String str) {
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

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void L(int i, Object obj, s0f s0fVar) {
        if (!(obj instanceof String)) {
            s0fVar.E(i, (yr3) obj);
        } else {
            ((ns4) s0fVar.c).z(i, (String) obj);
        }
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof e) {
            return ((e) obj).f();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x035b  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:185:0x03ba  */
    public static g w(izr izrVar, v0n v0nVar, tgi tgiVar, j jVar, d6c d6cVar, a0k a0kVar) {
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
        Field fieldF;
        int i22;
        char cCharAt9;
        int i23;
        int i24;
        Field fieldF2;
        Field fieldF3;
        int i25;
        char cCharAt10;
        int i26;
        int i27;
        char cCharAt11;
        int i28;
        char cCharAt12;
        int i29;
        char cCharAt13;
        if (!(izrVar instanceof izr)) {
            rbc.f();
            return null;
        }
        String str = izrVar.b;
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
        Object[] objArr = izrVar.c;
        Class<?> cls = izrVar.a.getClass();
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
                } else if (i81 == 12 && (izrVar.a().equals(nnr.PROTO2) || (iCharAt11 & 2048) != 0)) {
                    objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i6];
                    i6++;
                }
                int i83 = i80 * 2;
                Object obj = objArr[i83];
                if (obj instanceof Field) {
                    fieldF2 = (Field) obj;
                } else {
                    fieldF2 = F(cls, (String) obj);
                    objArr[i83] = fieldF2;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldF2);
                int i84 = i83 + 1;
                Object obj2 = objArr[i84];
                if (obj2 instanceof Field) {
                    fieldF3 = (Field) obj2;
                } else {
                    fieldF3 = F(cls, (String) obj2);
                    objArr[i84] = fieldF3;
                }
                str = str;
                i64 = i64;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF3);
                i21 = i6;
                objArr2 = objArr2;
                i19 = i82;
                i20 = 0;
            } else {
                i61 = i61;
                int i85 = i6 + 1;
                Field fieldF4 = F(cls, (String) objArr[i6]);
                if (i74 == 9 || i74 == 17) {
                    objArr2 = objArr2;
                    objArr2[d6e.b(i64, 3, 2, 1)] = fieldF4.getType();
                } else {
                    if (i74 == 27 || i74 == 49) {
                        objArr2 = objArr2;
                        i23 = i6 + 2;
                        objArr2[d6e.b(i64, 3, 2, 1)] = objArr[i85];
                    } else {
                        if (i74 == 12 || i74 == 30 || i74 == 44) {
                            int i86 = i6;
                            if (izrVar.a() == nnr.PROTO2 || (iCharAt11 & 2048) != 0) {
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
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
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
                                    fieldF = (Field) obj3;
                                } else {
                                    fieldF = F(cls, (String) obj3);
                                    objArr[i92] = fieldF;
                                }
                                int i93 = iCharAt13;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldF);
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
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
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
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldF4);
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
        a aVar = izrVar.a;
        izrVar.a();
        return new g(iArr3, objArr2, i2, i5, aVar, iArr, i7, i61, v0nVar, tgiVar, jVar, d6cVar, a0kVar);
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) hd10.h(obj, j)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) hd10.h(obj, j)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, d dVar, kwu kwuVar, a6c a6cVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iB;
        bwg bwgVarC = ((ugi) this.k).c(j, obj);
        bi4 bi4Var = dVar.a;
        int i = dVar.b;
        if ((i & 7) != 3) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            e eVarD = kwuVar.d();
            dVar.b(eVarD, kwuVar, a6cVar);
            kwuVar.b(eVarD);
            bwgVarC.add(eVarD);
            if (bi4Var.e() || dVar.d != 0) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == i);
        dVar.d = iB;
    }

    public final void C(Object obj, int i, d dVar, kwu kwuVar, a6c a6cVar) throws InvalidProtocolBufferException {
        int iB;
        bwg bwgVarC = ((ugi) this.k).c(i & 1048575, obj);
        bi4 bi4Var = dVar.a;
        int i2 = dVar.b;
        if ((i2 & 7) != 2) {
            throw InvalidProtocolBufferException.b();
        }
        do {
            e eVarD = kwuVar.d();
            dVar.c(eVarD, kwuVar, a6cVar);
            kwuVar.b(eVarD);
            bwgVarC.add(eVarD);
            if (bi4Var.e() || dVar.d != 0) {
                return;
            } else {
                iB = bi4Var.B();
            }
        } while (iB == i2);
        dVar.d = iB;
    }

    public final void D(int i, d dVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        bi4 bi4Var = dVar.a;
        if ((536870912 & i) != 0) {
            dVar.w(2);
            hd10.o(obj, i & 1048575, bi4Var.A());
        } else if (!this.f) {
            hd10.o(obj, i & 1048575, dVar.e());
        } else {
            dVar.w(2);
            hd10.o(obj, i & 1048575, bi4Var.z());
        }
    }

    public final void E(int i, d dVar, Object obj) throws InvalidProtocolBufferException.InvalidWireTypeException {
        boolean z = (536870912 & i) != 0;
        tgi tgiVar = this.k;
        if (z) {
            dVar.s(((ugi) tgiVar).c(i & 1048575, obj), true);
        } else {
            dVar.s(((ugi) tgiVar).c(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        hd10.m(obj, j, (1 << (i2 >>> 20)) | hd10.f(obj, j));
    }

    public final void H(int i, int i2, Object obj) {
        hd10.m(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    public final void K(s0f s0fVar, int i, Object obj, int i2) {
        if (obj != null) {
            Object obj2 = this.b[(i2 / 3) * 2];
            a0k a0kVar = this.m;
            a0kVar.getClass();
            c9j c9jVar = ((lzj) obj2).a;
            a0kVar.getClass();
            ns4 ns4Var = (ns4) s0fVar.c;
            ns4Var.getClass();
            for (Map.Entry entry : ((xzj) obj).entrySet()) {
                ns4Var.B(i, 2);
                ns4Var.D(lzj.a(c9jVar, entry.getKey(), entry.getValue()));
                Object key = entry.getKey();
                Object value = entry.getValue();
                pvc.b(ns4Var, (d730) c9jVar.c, 1, key);
                pvc.b(ns4Var, (d730) c9jVar.d, 2, value);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    @Override // defpackage.kwu
    public final void a(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            k530.l(rr4.j(obj, "Mutating immutable message: "));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                i.k(this.l, obj, obj2);
                return;
            }
            int iJ = J(i);
            long j = 1048575 & iJ;
            int i2 = iArr[i];
            switch (I(iJ)) {
                case 0:
                    if (!n(i, obj2)) {
                        obj3 = obj;
                    } else {
                        ed10 ed10Var = hd10.c;
                        obj3 = obj;
                        ed10Var.g(obj3, j, ed10Var.c(j, obj2));
                        G(i, obj3);
                    }
                    break;
                case 1:
                    if (n(i, obj2)) {
                        ed10 ed10Var2 = hd10.c;
                        ed10Var2.h(obj, j, ed10Var2.d(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i, obj2)) {
                        hd10.n(j, obj, hd10.g(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i, obj2)) {
                        hd10.n(j, obj, hd10.g(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        hd10.n(j, obj, hd10.g(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i, obj2)) {
                        ed10 ed10Var3 = hd10.c;
                        ed10Var3.e(obj, j, ed10Var3.a(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i, obj2)) {
                        hd10.o(obj, j, hd10.h(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        hd10.o(obj, j, hd10.h(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        hd10.n(j, obj, hd10.g(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i, obj2)) {
                        hd10.m(obj, j, hd10.f(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        hd10.n(j, obj, hd10.g(obj2, j));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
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
                    ((ugi) this.k).b(obj, j, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = i.a;
                    hd10.o(obj, j, this.m.a(hd10.h(obj, j), hd10.h(obj2, j)));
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
                    if (q(i2, i, obj2)) {
                        hd10.o(obj, j, hd10.h(obj2, j));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        hd10.o(obj, j, hd10.h(obj2, j));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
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

    /* JADX WARN: Code duplicated, block: B:25:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081 A[SYNTHETIC] */
    @Override // defpackage.kwu
    public final void b(Object obj) {
        if (p(obj)) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                eVar.j(Integer.MAX_VALUE);
                eVar.memoizedHashCode = 0;
                eVar.g();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int iJ = J(i);
                long j = 1048575 & iJ;
                int I = I(iJ);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
                            case 17:
                                if (n(i, obj)) {
                                    m(i).b(unsafe.getObject(obj, j));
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
                                ((ugi) this.k).a(j, obj);
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((xzj) object).b = false;
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).b(unsafe.getObject(obj, j));
                    }
                } else if (n(i, obj)) {
                    m(i).b(unsafe.getObject(obj, j));
                }
            }
            ((l) this.l).getClass();
            k kVar = ((e) obj).unknownFields;
            if (kVar.e) {
                kVar.e = false;
            }
        }
    }

    @Override // defpackage.kwu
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
            int iJ = J(i6);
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
            if ((268435456 & iJ) == 0 || o(obj, i6, i, i2, i10)) {
                int I = I(iJ);
                if (I != 9 && I != 17) {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (!q(i7, i6, obj) || m(i6).c(hd10.h(obj, iJ & 1048575))) {
                                i5++;
                                i3 = i;
                                i4 = i2;
                            }
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object objH = hd10.h(obj, iJ & 1048575);
                                this.m.getClass();
                                xzj xzjVar = (xzj) objH;
                                if (xzjVar.isEmpty()) {
                                    continue;
                                } else {
                                    if (((d730) ((lzj) this.b[(i6 / 3) * 2]).a.d).getJavaType() != h730.MESSAGE) {
                                        continue;
                                    } else {
                                        kwu kwuVarA = null;
                                        for (Object obj2 : xzjVar.values()) {
                                            if (kwuVarA == null) {
                                                kwuVarA = snr.c.a(obj2.getClass());
                                            }
                                            if (!kwuVarA.c(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i5++;
                            i3 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) hd10.h(obj, iJ & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        kwu kwuVarM = m(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (kwuVarM.c(list.get(i12))) {
                            }
                        }
                    }
                    i5++;
                    i3 = i;
                    i4 = i2;
                } else if (!o(obj, i6, i, i2, i10) || m(i6).c(hd10.h(obj, iJ & 1048575))) {
                    i5++;
                    i3 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.kwu
    public final e d() {
        this.j.getClass();
        return ((e) this.e).h();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kwu
    public final void e(Object obj, s0f s0fVar) {
        int i;
        int i2;
        boolean z;
        boolean z2;
        g gVar = this;
        s0fVar.getClass();
        fb30 fb30Var = fb30.ASCENDING;
        fb30 fb30Var2 = fb30.DESCENDING;
        char c = '?';
        int[] iArr = gVar.a;
        j jVar = gVar.l;
        int i3 = 1048575;
        int i4 = 1;
        if (fb30Var == fb30Var2) {
            ((l) jVar).getClass();
            ((e) obj).unknownFields.d(s0fVar);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iJ = gVar.J(length);
                int i5 = iArr[length];
                switch (I(iJ)) {
                    case 0:
                        if (gVar.n(length, obj)) {
                            double dC = hd10.c.c(iJ & 1048575, obj);
                            ns4 ns4Var = (ns4) s0fVar.c;
                            ns4Var.getClass();
                            ns4Var.t(i5, Double.doubleToRawLongBits(dC));
                        }
                        break;
                    case 1:
                        if (gVar.n(length, obj)) {
                            float fD = hd10.c.d(iJ & 1048575, obj);
                            ns4 ns4Var2 = (ns4) s0fVar.c;
                            ns4Var2.getClass();
                            ns4Var2.r(i5, Float.floatToRawIntBits(fD));
                        }
                        break;
                    case 2:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).E(i5, hd10.g(obj, iJ & 1048575));
                        }
                        break;
                    case 3:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).E(i5, hd10.g(obj, iJ & 1048575));
                        }
                        break;
                    case 4:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).v(i5, hd10.f(obj, iJ & 1048575));
                        }
                        break;
                    case 5:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).t(i5, hd10.g(obj, iJ & 1048575));
                        }
                        break;
                    case 6:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).r(i5, hd10.f(obj, iJ & 1048575));
                        }
                        break;
                    case 7:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).o(i5, hd10.c.a(iJ & 1048575, obj));
                        }
                        break;
                    case 8:
                        if (gVar.n(length, obj)) {
                            L(i5, hd10.h(obj, iJ & 1048575), s0fVar);
                        }
                        break;
                    case 9:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).y(i5, (a) hd10.h(obj, iJ & 1048575), gVar.m(length));
                        }
                        break;
                    case 10:
                        if (gVar.n(length, obj)) {
                            s0fVar.E(i5, (yr3) hd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 11:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).C(i5, hd10.f(obj, iJ & 1048575));
                        }
                        break;
                    case 12:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).v(i5, hd10.f(obj, iJ & 1048575));
                        }
                        break;
                    case 13:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).r(i5, hd10.f(obj, iJ & 1048575));
                        }
                        break;
                    case 14:
                        if (gVar.n(length, obj)) {
                            ((ns4) s0fVar.c).t(i5, hd10.g(obj, iJ & 1048575));
                        }
                        break;
                    case 15:
                        if (gVar.n(length, obj)) {
                            int iF = hd10.f(obj, iJ & 1048575);
                            ((ns4) s0fVar.c).C(i5, (iF >> 31) ^ (iF << 1));
                        }
                        break;
                    case 16:
                        if (gVar.n(length, obj)) {
                            long jG = hd10.g(obj, iJ & 1048575);
                            ((ns4) s0fVar.c).E(i5, (jG >> 63) ^ (jG << 1));
                        }
                        break;
                    case 17:
                        if (gVar.n(length, obj)) {
                            s0fVar.G(i5, hd10.h(obj, iJ & 1048575), gVar.m(length));
                        }
                        break;
                    case 18:
                        i.o(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 19:
                        i.s(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 20:
                        i.v(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 21:
                        i.D(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 22:
                        i.u(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 23:
                        i.r(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 24:
                        i.q(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        i.m(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        i.B(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar);
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        i.w(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, gVar.m(length));
                        break;
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        i.n(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar);
                        break;
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        i.C(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 30:
                        i.p(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        i.x(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case 32:
                        i.y(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        i.z(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        i.A(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, false);
                        break;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        i.o(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        i.s(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        i.v(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        i.D(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        i.u(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 40:
                        i.r(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 41:
                        i.q(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        i.m(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        i.C(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 44:
                        i.p(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 45:
                        i.x(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 46:
                        i.y(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 47:
                        i.z(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 48:
                        i.A(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, true);
                        break;
                    case 49:
                        i.t(iArr[length], (List) hd10.h(obj, iJ & 1048575), s0fVar, gVar.m(length));
                        break;
                    case 50:
                        gVar.K(s0fVar, i5, hd10.h(obj, iJ & 1048575), length);
                        break;
                    case 51:
                        if (gVar.q(i5, length, obj)) {
                            double dDoubleValue = ((Double) hd10.h(obj, iJ & 1048575)).doubleValue();
                            ns4 ns4Var3 = (ns4) s0fVar.c;
                            ns4Var3.getClass();
                            ns4Var3.t(i5, Double.doubleToRawLongBits(dDoubleValue));
                        }
                        break;
                    case 52:
                        if (gVar.q(i5, length, obj)) {
                            float fFloatValue = ((Float) hd10.h(obj, iJ & 1048575)).floatValue();
                            ns4 ns4Var4 = (ns4) s0fVar.c;
                            ns4Var4.getClass();
                            ns4Var4.r(i5, Float.floatToRawIntBits(fFloatValue));
                        }
                        break;
                    case 53:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).E(i5, z(iJ & 1048575, obj));
                        }
                        break;
                    case 54:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).E(i5, z(iJ & 1048575, obj));
                        }
                        break;
                    case 55:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).v(i5, y(iJ & 1048575, obj));
                        }
                        break;
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).t(i5, z(iJ & 1048575, obj));
                        }
                        break;
                    case 57:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).r(i5, y(iJ & 1048575, obj));
                        }
                        break;
                    case 58:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).o(i5, ((Boolean) hd10.h(obj, iJ & 1048575)).booleanValue());
                        }
                        break;
                    case 59:
                        if (gVar.q(i5, length, obj)) {
                            L(i5, hd10.h(obj, iJ & 1048575), s0fVar);
                        }
                        break;
                    case MapView.DEFAULT_FPS /* 60 */:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).y(i5, (a) hd10.h(obj, iJ & 1048575), gVar.m(length));
                        }
                        break;
                    case 61:
                        if (gVar.q(i5, length, obj)) {
                            s0fVar.E(i5, (yr3) hd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 62:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).C(i5, y(iJ & 1048575, obj));
                        }
                        break;
                    case 63:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).v(i5, y(iJ & 1048575, obj));
                        }
                        break;
                    case 64:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).r(i5, y(iJ & 1048575, obj));
                        }
                        break;
                    case 65:
                        if (gVar.q(i5, length, obj)) {
                            ((ns4) s0fVar.c).t(i5, z(iJ & 1048575, obj));
                        }
                        break;
                    case 66:
                        if (gVar.q(i5, length, obj)) {
                            int iY = y(iJ & 1048575, obj);
                            ((ns4) s0fVar.c).C(i5, (iY >> 31) ^ (iY << 1));
                        }
                        break;
                    case 67:
                        if (gVar.q(i5, length, obj)) {
                            long jZ = z(iJ & 1048575, obj);
                            ((ns4) s0fVar.c).E(i5, (jZ >> 63) ^ (jZ << 1));
                        }
                        break;
                    case 68:
                        if (gVar.q(i5, length, obj)) {
                            s0fVar.G(i5, hd10.h(obj, iJ & 1048575), gVar.m(length));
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
            int iJ2 = gVar.J(i7);
            int i9 = iArr[i7];
            int I = I(iJ2);
            char c2 = c;
            Unsafe unsafe = o;
            if (I <= 17) {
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
            long j = iJ2 & i3;
            switch (I) {
                case 0:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        double dC2 = hd10.c.c(j, obj);
                        ns4 ns4Var5 = (ns4) s0fVar.c;
                        ns4Var5.getClass();
                        ns4Var5.t(i9, Double.doubleToRawLongBits(dC2));
                    }
                    break;
                case 1:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        float fD2 = hd10.c.d(j, obj);
                        ns4 ns4Var6 = (ns4) s0fVar.c;
                        ns4Var6.getClass();
                        ns4Var6.r(i9, Float.floatToRawIntBits(fD2));
                    }
                    break;
                case 2:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).E(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).E(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).v(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).t(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).r(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).o(i9, hd10.c.a(j, obj));
                    }
                    break;
                case 8:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        L(i9, unsafe.getObject(obj, j), s0fVar);
                    }
                    break;
                case 9:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).y(i9, (a) unsafe.getObject(obj, j), gVar.m(i7));
                    }
                    break;
                case 10:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        s0fVar.E(i9, (yr3) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).C(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).v(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).r(i9, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        ((ns4) s0fVar.c).t(i9, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        ((ns4) s0fVar.c).C(i9, (i12 >> 31) ^ (i12 << 1));
                    }
                    break;
                case 16:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        i = 1;
                        ((ns4) s0fVar.c).E(i9, (j2 << 1) ^ (j2 >> c2));
                    } else {
                        i = 1;
                    }
                    break;
                case 17:
                    z = false;
                    if (gVar.o(obj, i7, i6, i8, i2)) {
                        s0fVar.G(i9, unsafe.getObject(obj, j), gVar.m(i7));
                    }
                    i = 1;
                    break;
                case 18:
                    z = false;
                    i.o(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 19:
                    z = false;
                    i.s(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 20:
                    z = false;
                    i.v(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 21:
                    z = false;
                    i.D(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 22:
                    z = false;
                    i.u(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 23:
                    z = false;
                    i.r(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case 24:
                    z = false;
                    i.q(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    z = false;
                    i.m(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    i = 1;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    i.B(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar);
                    z = false;
                    i = 1;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    i.w(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, gVar.m(i7));
                    z = false;
                    i = 1;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    i.n(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar);
                    z = false;
                    i = 1;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    z2 = false;
                    i.C(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case 30:
                    z2 = false;
                    i.p(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    z2 = false;
                    i.x(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case 32:
                    z2 = false;
                    i.y(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    z2 = false;
                    i.z(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    z2 = false;
                    i.A(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, false);
                    z = z2;
                    i = 1;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    i.o(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    i.s(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    i.v(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    i.D(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    i.u(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 40:
                    i.r(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 41:
                    i.q(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    i.m(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    i.C(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 44:
                    i.p(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 45:
                    i.x(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 46:
                    i.y(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 47:
                    i.z(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 48:
                    i.A(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, i);
                    z = false;
                    break;
                case 49:
                    i.t(iArr[i7], (List) unsafe.getObject(obj, j), s0fVar, gVar.m(i7));
                    z = false;
                    break;
                case 50:
                    gVar.K(s0fVar, i9, unsafe.getObject(obj, j), i7);
                    z = false;
                    break;
                case 51:
                    if (gVar.q(i9, i7, obj)) {
                        double dDoubleValue2 = ((Double) hd10.h(obj, j)).doubleValue();
                        ns4 ns4Var7 = (ns4) s0fVar.c;
                        ns4Var7.getClass();
                        ns4Var7.t(i9, Double.doubleToRawLongBits(dDoubleValue2));
                    }
                    z = false;
                    break;
                case 52:
                    if (gVar.q(i9, i7, obj)) {
                        float fFloatValue2 = ((Float) hd10.h(obj, j)).floatValue();
                        ns4 ns4Var8 = (ns4) s0fVar.c;
                        ns4Var8.getClass();
                        ns4Var8.r(i9, Float.floatToRawIntBits(fFloatValue2));
                    }
                    z = false;
                    break;
                case 53:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).E(i9, z(j, obj));
                    }
                    z = false;
                    break;
                case 54:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).E(i9, z(j, obj));
                    }
                    z = false;
                    break;
                case 55:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).v(i9, y(j, obj));
                    }
                    z = false;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).t(i9, z(j, obj));
                    }
                    z = false;
                    break;
                case 57:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).r(i9, y(j, obj));
                    }
                    z = false;
                    break;
                case 58:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).o(i9, ((Boolean) hd10.h(obj, j)).booleanValue());
                    }
                    z = false;
                    break;
                case 59:
                    if (gVar.q(i9, i7, obj)) {
                        L(i9, unsafe.getObject(obj, j), s0fVar);
                    }
                    z = false;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).y(i9, (a) unsafe.getObject(obj, j), gVar.m(i7));
                    }
                    z = false;
                    break;
                case 61:
                    if (gVar.q(i9, i7, obj)) {
                        s0fVar.E(i9, (yr3) unsafe.getObject(obj, j));
                    }
                    z = false;
                    break;
                case 62:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).C(i9, y(j, obj));
                    }
                    z = false;
                    break;
                case 63:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).v(i9, y(j, obj));
                    }
                    z = false;
                    break;
                case 64:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).r(i9, y(j, obj));
                    }
                    z = false;
                    break;
                case 65:
                    if (gVar.q(i9, i7, obj)) {
                        ((ns4) s0fVar.c).t(i9, z(j, obj));
                    }
                    z = false;
                    break;
                case 66:
                    if (gVar.q(i9, i7, obj)) {
                        int iY2 = y(j, obj);
                        ((ns4) s0fVar.c).C(i9, (iY2 >> 31) ^ (iY2 << 1));
                    }
                    z = false;
                    break;
                case 67:
                    if (gVar.q(i9, i7, obj)) {
                        long jZ2 = z(j, obj);
                        ((ns4) s0fVar.c).E(i9, (jZ2 << i) ^ (jZ2 >> c2));
                    }
                    z = false;
                    break;
                case 68:
                    if (gVar.q(i9, i7, obj)) {
                        s0fVar.G(i9, unsafe.getObject(obj, j), gVar.m(i7));
                    }
                    z = false;
                    break;
                default:
                    z = false;
                    break;
            }
            i7 += 3;
            gVar = this;
            c = c2;
            i4 = i;
            i3 = 1048575;
        }
        ((l) jVar).getClass();
        ((e) obj).unknownFields.d(s0fVar);
    }

    /* JADX WARN: Code duplicated, block: B:160:0x07d1 A[Catch: all -> 0x04cb, TryCatch #6 {all -> 0x04cb, blocks: (B:158:0x07cc, B:160:0x07d1, B:161:0x07d6, B:114:0x04c6, B:117:0x04ce, B:118:0x04e5, B:119:0x04fc, B:120:0x0513, B:121:0x052a, B:122:0x0541, B:123:0x0558, B:124:0x056f, B:125:0x0586, B:126:0x05ae, B:127:0x05cc, B:128:0x05ea, B:129:0x0609, B:130:0x0628, B:131:0x0649, B:132:0x0667, B:133:0x0680, B:134:0x06a8, B:135:0x06b9, B:136:0x06d9, B:137:0x06f8, B:138:0x0717, B:139:0x0735, B:140:0x0753, B:141:0x0770, B:142:0x0790, B:148:0x07b0), top: B:185:0x07cc }] */
    /* JADX WARN: Code duplicated, block: B:165:0x07e0 A[LOOP:2: B:164:0x07de->B:165:0x07e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x07f7 A[LOOP:3: B:170:0x07f5->B:171:0x07f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x0801  */
    /* JADX WARN: Code duplicated, block: B:208:0x07dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.kwu
    public final void f(Object obj, d dVar, a6c a6cVar) throws Throwable {
        int[] iArr;
        int i;
        int i2;
        d dVar2;
        a6c a6cVar2;
        int i3;
        g gVar = this;
        Object obj2 = obj;
        d dVar3 = dVar;
        a6c a6cVar3 = a6cVar;
        a6cVar3.getClass();
        if (!p(obj2)) {
            k530.l(rr4.j(obj2, "Mutating immutable message: "));
            return;
        }
        j jVar = gVar.l;
        int[] iArr2 = gVar.g;
        int i4 = gVar.i;
        int i5 = gVar.h;
        k kVarA = null;
        while (true) {
            try {
                int iA = dVar3.a();
                int iA2 = gVar.A(iA);
                if (iA2 >= 0) {
                    int iJ = gVar.J(iA2);
                    try {
                        try {
                            int I = I(iJ);
                            Unsafe unsafe = o;
                            tgi tgiVar = gVar.k;
                            switch (I) {
                                case 0:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX = x(iJ);
                                    dVar2.w(1);
                                    try {
                                        try {
                                            hd10.c.g(obj, jX, dVar2.a.o());
                                            obj2 = obj;
                                            gVar.G(iA2, obj2);
                                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                                            obj2 = obj;
                                            try {
                                                jVar.getClass();
                                                if (kVarA == null) {
                                                    kVarA = jVar.a(obj2);
                                                }
                                                if (!jVar.b(0, dVar2, kVarA)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        gVar.k(iArr[i5], obj2, kVarA);
                                                        i5++;
                                                    }
                                                    if (kVarA == null) {
                                                        return;
                                                    }
                                                    ((e) obj2).unknownFields = kVarA;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                i = i2;
                                                while (i5 < i) {
                                                    gVar.k(iArr[i5], obj2, kVarA);
                                                    i5++;
                                                }
                                                if (kVarA != null) {
                                                    ((l) jVar).getClass();
                                                    ((e) obj2).unknownFields = kVarA;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            obj2 = obj;
                                            i = i2;
                                            while (i5 < i) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA != null) {
                                                ((l) jVar).getClass();
                                                ((e) obj2).unknownFields = kVarA;
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused2) {
                                        obj2 = obj;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj2 = obj;
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 1:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX2 = x(iJ);
                                    dVar2.w(5);
                                    hd10.c.h(obj2, jX2, dVar2.a.s());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 2:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX3 = x(iJ);
                                    dVar2.w(0);
                                    hd10.n(jX3, obj2, dVar2.a.u());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 3:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX4 = x(iJ);
                                    dVar2.w(0);
                                    hd10.n(jX4, obj2, dVar2.a.D());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 4:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX5 = x(iJ);
                                    dVar2.w(0);
                                    hd10.m(obj2, jX5, dVar2.a.t());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 5:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX6 = x(iJ);
                                    dVar2.w(1);
                                    hd10.n(jX6, obj2, dVar2.a.r());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 6:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX7 = x(iJ);
                                    dVar2.w(5);
                                    hd10.m(obj2, jX7, dVar2.a.q());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 7:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX8 = x(iJ);
                                    dVar2.w(0);
                                    hd10.c.e(obj2, jX8, dVar2.a.l());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 8:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    gVar.D(iJ, dVar2, obj2);
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 9:
                                    gVar = gVar;
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    a aVar = (a) gVar.u(iA2, obj2);
                                    kwu kwuVarM = gVar.m(iA2);
                                    dVar2.w(2);
                                    dVar2.c(aVar, kwuVarM, a6cVar2);
                                    unsafe.putObject(obj2, gVar.J(iA2) & 1048575, aVar);
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 10:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    hd10.o(obj2, x(iJ), dVar2.e());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 11:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX9 = x(iJ);
                                    dVar2.w(0);
                                    hd10.m(obj2, jX9, dVar2.a.C());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 12:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.w(0);
                                    int iP = dVar2.a.p();
                                    gVar.l(iA2);
                                    hd10.m(obj2, x(iJ), iP);
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 13:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX10 = x(iJ);
                                    dVar2.w(5);
                                    hd10.m(obj2, jX10, dVar2.a.v());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 14:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX11 = x(iJ);
                                    dVar2.w(1);
                                    hd10.n(jX11, obj2, dVar2.a.w());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 15:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX12 = x(iJ);
                                    dVar2.w(0);
                                    hd10.m(obj2, jX12, dVar2.a.x());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 16:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    long jX13 = x(iJ);
                                    dVar2.w(0);
                                    hd10.n(jX13, obj2, dVar2.a.y());
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 17:
                                    gVar = gVar;
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    a aVar2 = (a) gVar.u(iA2, obj2);
                                    kwu kwuVarM2 = gVar.m(iA2);
                                    dVar2.w(3);
                                    dVar2.b(aVar2, kwuVarM2, a6cVar2);
                                    unsafe.putObject(obj2, gVar.J(iA2) & 1048575, aVar2);
                                    gVar.G(iA2, obj2);
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 18:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.g(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 19:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.l(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 20:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.n(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 21:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.u(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 22:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.m(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 23:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.k(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 24:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.j(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar2.d(((ugi) tgiVar).c(x(iJ), obj2));
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    try {
                                        gVar.E(iJ, dVar2, obj2);
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused3) {
                                        jVar.getClass();
                                        if (kVarA == null) {
                                            kVarA = jVar.a(obj2);
                                        }
                                        if (!jVar.b(0, dVar2, kVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        gVar.C(obj2, iJ, dVar3, gVar.m(iA2), a6cVar);
                                        dVar2 = dVar3;
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused4) {
                                        dVar2 = dVar3;
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        jVar.getClass();
                                        if (kVarA == null) {
                                            kVarA = jVar.a(obj2);
                                        }
                                        if (!jVar.b(0, dVar2, kVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.f(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.t(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 30:
                                    iArr = iArr2;
                                    i2 = i4;
                                    bwg bwgVarC = ((ugi) tgiVar).c(x(iJ), obj2);
                                    dVar3.h(bwgVarC);
                                    gVar.l(iA2);
                                    i.j(obj2, iA, bwgVarC, kVarA, jVar);
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.o(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 32:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.p(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.q(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.r(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.g(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.l(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.n(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.u(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.m(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 40:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.k(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 41:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.j(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.d(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case ct10.UUID_FIELD_NUMBER /* 43 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.t(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 44:
                                    iArr = iArr2;
                                    i2 = i4;
                                    bwg bwgVarC2 = ((ugi) tgiVar).c(x(iJ), obj2);
                                    dVar3.h(bwgVarC2);
                                    gVar.l(iA2);
                                    i.j(obj2, iA, bwgVarC2, kVarA, jVar);
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 45:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.o(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 46:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.p(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 47:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.q(((ugi) tgiVar).c(x(iJ), obj2));
                                    a6cVar2 = a6cVar;
                                    gVar = gVar;
                                    dVar2 = dVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 48:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        dVar3.r(((ugi) tgiVar).c(x(iJ), obj2));
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        dVar2 = dVar3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused5) {
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        dVar2 = dVar3;
                                        jVar.getClass();
                                        if (kVarA == null) {
                                            kVarA = jVar.a(obj2);
                                        }
                                        if (!jVar.b(0, dVar2, kVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 49:
                                    iArr = iArr2;
                                    i2 = i4;
                                    obj2 = obj;
                                    try {
                                        gVar.B(obj2, x(iJ), dVar, gVar.m(iA2), a6cVar);
                                        dVar3 = dVar;
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        dVar2 = dVar3;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused6) {
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        dVar2 = dVar;
                                        jVar.getClass();
                                        if (kVarA == null) {
                                            kVarA = jVar.a(obj2);
                                        }
                                        if (!jVar.b(0, dVar2, kVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 50:
                                    iArr = iArr2;
                                    i2 = i4;
                                    try {
                                        gVar.r(obj2, iA2, gVar.b[(iA2 / 3) * 2], a6cVar3, dVar3);
                                        obj2 = obj;
                                        dVar2 = dVar;
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused7) {
                                        obj2 = obj;
                                        dVar2 = dVar;
                                        a6cVar2 = a6cVar;
                                        gVar = gVar;
                                        jVar.getClass();
                                        if (kVarA == null) {
                                            kVarA = jVar.a(obj2);
                                        }
                                        if (!jVar.b(0, dVar2, kVarA)) {
                                            i3 = i2;
                                            while (i5 < i3) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA == null) {
                                                return;
                                            }
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj;
                                        gVar = gVar;
                                        i = i2;
                                        while (i5 < i) {
                                            gVar.k(iArr[i5], obj2, kVarA);
                                            i5++;
                                        }
                                        if (kVarA != null) {
                                            ((l) jVar).getClass();
                                            ((e) obj2).unknownFields = kVarA;
                                        }
                                        throw th;
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 51:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX14 = x(iJ);
                                    dVar3.w(1);
                                    hd10.o(obj2, jX14, Double.valueOf(dVar3.a.o()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 52:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX15 = x(iJ);
                                    dVar3.w(5);
                                    hd10.o(obj2, jX15, Float.valueOf(dVar3.a.s()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 53:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX16 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX16, Long.valueOf(dVar3.a.u()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 54:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX17 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX17, Long.valueOf(dVar3.a.D()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 55:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX18 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX18, Integer.valueOf(dVar3.a.t()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case SyslogConstants.LOG_NEWS /* 56 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX19 = x(iJ);
                                    dVar3.w(1);
                                    hd10.o(obj2, jX19, Long.valueOf(dVar3.a.r()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 57:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX20 = x(iJ);
                                    dVar3.w(5);
                                    hd10.o(obj2, jX20, Integer.valueOf(dVar3.a.q()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 58:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX21 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX21, Boolean.valueOf(dVar3.a.l()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 59:
                                    iArr = iArr2;
                                    i2 = i4;
                                    gVar.D(iJ, dVar3, obj2);
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case MapView.DEFAULT_FPS /* 60 */:
                                    iArr = iArr2;
                                    i2 = i4;
                                    a aVar3 = (a) gVar.v(iA, iA2, obj2);
                                    kwu kwuVarM3 = gVar.m(iA2);
                                    dVar3.w(2);
                                    dVar3.c(aVar3, kwuVarM3, a6cVar3);
                                    unsafe.putObject(obj2, gVar.J(iA2) & 1048575, aVar3);
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 61:
                                    iArr = iArr2;
                                    i2 = i4;
                                    hd10.o(obj2, x(iJ), dVar3.e());
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 62:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX22 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX22, Integer.valueOf(dVar3.a.C()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 63:
                                    iArr = iArr2;
                                    i2 = i4;
                                    dVar3.w(0);
                                    int iP2 = dVar3.a.p();
                                    gVar.l(iA2);
                                    hd10.o(obj2, x(iJ), Integer.valueOf(iP2));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 64:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX23 = x(iJ);
                                    dVar3.w(5);
                                    hd10.o(obj2, jX23, Integer.valueOf(dVar3.a.v()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 65:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX24 = x(iJ);
                                    dVar3.w(1);
                                    hd10.o(obj2, jX24, Long.valueOf(dVar3.a.w()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 66:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX25 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX25, Integer.valueOf(dVar3.a.x()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 67:
                                    iArr = iArr2;
                                    i2 = i4;
                                    long jX26 = x(iJ);
                                    dVar3.w(0);
                                    hd10.o(obj2, jX26, Long.valueOf(dVar3.a.y()));
                                    gVar.H(iA, iA2, obj2);
                                    dVar2 = dVar3;
                                    a6cVar2 = a6cVar3;
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                case 68:
                                    try {
                                        a aVar4 = (a) gVar.v(iA, iA2, obj2);
                                        kwu kwuVarM4 = gVar.m(iA2);
                                        dVar3.w(3);
                                        dVar3.b(aVar4, kwuVarM4, a6cVar3);
                                        iArr = iArr2;
                                        i2 = i4;
                                        try {
                                            try {
                                                unsafe.putObject(obj2, gVar.J(iA2) & 1048575, aVar4);
                                                gVar.H(iA, iA2, obj2);
                                                dVar2 = dVar3;
                                                a6cVar2 = a6cVar3;
                                            } catch (InvalidProtocolBufferException.InvalidWireTypeException unused8) {
                                                dVar2 = dVar3;
                                                a6cVar2 = a6cVar3;
                                                jVar.getClass();
                                                if (kVarA == null) {
                                                    kVarA = jVar.a(obj2);
                                                }
                                                if (!jVar.b(0, dVar2, kVarA)) {
                                                    i3 = i2;
                                                    while (i5 < i3) {
                                                        gVar.k(iArr[i5], obj2, kVarA);
                                                        i5++;
                                                    }
                                                    if (kVarA == null) {
                                                        return;
                                                    }
                                                    ((e) obj2).unknownFields = kVarA;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            gVar = gVar;
                                            i = i2;
                                            while (i5 < i) {
                                                gVar.k(iArr[i5], obj2, kVarA);
                                                i5++;
                                            }
                                            if (kVarA != null) {
                                                ((l) jVar).getClass();
                                                ((e) obj2).unknownFields = kVarA;
                                            }
                                            throw th;
                                        }
                                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused9) {
                                        iArr = iArr2;
                                        i2 = i4;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        iArr = iArr2;
                                        i2 = i4;
                                    }
                                    dVar3 = dVar2;
                                    a6cVar3 = a6cVar2;
                                    iArr2 = iArr;
                                    i4 = i2;
                                    gVar = gVar;
                                    break;
                                default:
                                    if (kVarA == null) {
                                        kVarA = jVar.a(obj2);
                                    }
                                    if (jVar.b(0, dVar3, kVarA)) {
                                        iArr = iArr2;
                                        i2 = i4;
                                        dVar2 = dVar3;
                                        a6cVar2 = a6cVar3;
                                        dVar3 = dVar2;
                                        a6cVar3 = a6cVar2;
                                        iArr2 = iArr;
                                        i4 = i2;
                                        gVar = gVar;
                                    } else {
                                        while (i5 < i4) {
                                            gVar.k(iArr2[i5], obj2, kVarA);
                                            i5++;
                                        }
                                        if (kVarA == null) {
                                            return;
                                        }
                                    }
                                    break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            gVar = gVar;
                            iArr = iArr2;
                            i2 = i4;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused10) {
                        iArr = iArr2;
                        i2 = i4;
                    }
                } else if (iA == Integer.MAX_VALUE) {
                    while (i5 < i4) {
                        gVar.k(iArr2[i5], obj2, kVarA);
                        i5++;
                    }
                    if (kVarA == null) {
                        return;
                    } else {
                        ((l) jVar).getClass();
                    }
                } else {
                    jVar.getClass();
                    if (kVarA == null) {
                        kVarA = jVar.a(obj2);
                    }
                    if (!jVar.b(0, dVar3, kVarA)) {
                        while (i5 < i4) {
                            gVar.k(iArr2[i5], obj2, kVarA);
                            i5++;
                        }
                        if (kVarA == null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                gVar = gVar;
                iArr = iArr2;
                i = i4;
            }
        }
        ((e) obj2).unknownFields = kVarA;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01d2  */
    @Override // defpackage.kwu
    public final int g(e eVar) {
        int i;
        int iH;
        int iH2;
        int iH3;
        int iJ;
        int iH4;
        int iJ2;
        int iH5;
        int iH6;
        int iH7;
        int iA;
        int i2;
        int iF;
        int iH8;
        int iA2;
        int iC;
        int iH9;
        int size;
        int i3;
        int iH10;
        int iH11;
        int size2;
        int iH12;
        int i4;
        int iA3;
        int iH13;
        int iH14;
        int iJ3;
        int iH15;
        int iJ4;
        int i5;
        g gVar = this;
        e eVar2 = eVar;
        int i6 = 0;
        int i7 = 0;
        int iF2 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = gVar.a;
            if (i6 >= iArr.length) {
                ((l) gVar.l).getClass();
                return eVar2.unknownFields.b() + iF2;
            }
            int iJ5 = gVar.J(i6);
            int I = I(iJ5);
            int i9 = iArr[i6];
            int i10 = iArr[i6 + 2];
            int i11 = i10 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i11 != i8) {
                    i7 = i11 == 1048575 ? 0 : unsafe.getInt(eVar2, i11);
                    i8 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = iJ5 & 1048575;
            if (I >= yvc.DOUBLE_LIST_PACKED.id()) {
                yvc.SINT64_LIST_PACKED.id();
            }
            switch (I) {
                case 0:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH = ns4.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 1:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH2 = ns4.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 2:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        long j2 = unsafe.getLong(eVar2, j);
                        iH3 = ns4.h(i9);
                        iJ = ns4.j(j2);
                        iF2 += iJ + iH3;
                    }
                    gVar = this;
                    break;
                case 3:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        long j3 = unsafe.getLong(eVar2, j);
                        iH3 = ns4.h(i9);
                        iJ = ns4.j(j3);
                        iF2 += iJ + iH3;
                    }
                    gVar = this;
                    break;
                case 4:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        int i12 = unsafe.getInt(eVar2, j);
                        iH4 = ns4.h(i9);
                        iJ2 = ns4.j(i12);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    gVar = this;
                    break;
                case 5:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH5 = ns4.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 6:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH2 = ns4.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 7:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH6 = ns4.h(i9) + 1;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 8:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        Object object = unsafe.getObject(eVar2, j);
                        iF2 = (object instanceof yr3 ? ns4.f(i9, (yr3) object) : ns4.g((String) object) + ns4.h(i9)) + iF2;
                    }
                    gVar = this;
                    break;
                case 9:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        Object object2 = unsafe.getObject(eVar2, j);
                        kwu kwuVarM = gVar.m(i6);
                        Class cls = i.a;
                        iH7 = ns4.h(i9);
                        iA = ((a) object2).a(kwuVarM);
                        i2 = ns4.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case 10:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iF = ns4.f(i9, (yr3) unsafe.getObject(eVar2, j));
                        iF2 += iF;
                    }
                    gVar = this;
                    break;
                case 11:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        int i13 = unsafe.getInt(eVar2, j);
                        iH4 = ns4.h(i9);
                        iJ2 = ns4.i(i13);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    gVar = this;
                    break;
                case 12:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        int i14 = unsafe.getInt(eVar2, j);
                        iH4 = ns4.h(i9);
                        iJ2 = ns4.j(i14);
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    gVar = this;
                    break;
                case 13:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH2 = ns4.h(i9);
                        iH6 = iH2 + 4;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 14:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        iH5 = ns4.h(i9);
                        iH6 = iH5 + 8;
                        iF2 += iH6;
                    }
                    gVar = this;
                    eVar2 = eVar;
                    break;
                case 15:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        int i15 = unsafe.getInt(eVar2, j);
                        iH4 = ns4.h(i9);
                        iJ2 = ns4.i((i15 >> 31) ^ (i15 << 1));
                        iF = iJ2 + iH4;
                        iF2 += iF;
                    }
                    gVar = this;
                    break;
                case 16:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        long j4 = unsafe.getLong(eVar2, j);
                        iH3 = ns4.h(i9);
                        iJ = ns4.j((j4 << 1) ^ (j4 >> 63));
                        iF2 += iJ + iH3;
                    }
                    gVar = this;
                    break;
                case 17:
                    if (gVar.o(eVar2, i6, i8, i7, i)) {
                        a aVar = (a) unsafe.getObject(eVar2, j);
                        kwu kwuVarM2 = gVar.m(i6);
                        iH8 = ns4.h(i9) * 2;
                        iA2 = aVar.a(kwuVarM2);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
                case 18:
                    iC = i.c(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case 19:
                    iC = i.b(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(eVar2, j);
                    Class cls2 = i.a;
                    if (list.size() == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = (ns4.h(i9) * list.size()) + i.e(list);
                    }
                    iF2 += iH9;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(eVar2, j);
                    Class cls3 = i.a;
                    size = list2.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.i(list2);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(eVar2, j);
                    Class cls4 = i.a;
                    size = list3.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.d(list3);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 23:
                    iC = i.c(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case 24:
                    iC = i.b(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(eVar2, j);
                    Class cls5 = i.a;
                    int size3 = list4.size();
                    iF2 += size3 == 0 ? 0 : (ns4.h(i9) + 1) * size3;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(eVar2, j);
                    Class cls6 = i.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = ns4.h(i9) * size4;
                        if (list5 instanceof d2i) {
                            d2i d2iVar = (d2i) list5;
                            for (int i16 = 0; i16 < size4; i16++) {
                                Object objM0 = d2iVar.m0();
                                if (objM0 instanceof yr3) {
                                    int size5 = ((yr3) objM0).size();
                                    iH9 = ns4.i(size5) + size5 + iH9;
                                } else {
                                    iH9 = ns4.g((String) objM0) + iH9;
                                }
                            }
                        } else {
                            for (int i17 = 0; i17 < size4; i17++) {
                                Object obj = list5.get(i17);
                                if (obj instanceof yr3) {
                                    int size6 = ((yr3) obj).size();
                                    iH9 = ns4.i(size6) + size6 + iH9;
                                } else {
                                    iH9 = ns4.g((String) obj) + iH9;
                                }
                            }
                        }
                    }
                    iF2 += iH9;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(eVar2, j);
                    kwu kwuVarM3 = gVar.m(i6);
                    Class cls7 = i.a;
                    int size7 = list6.size();
                    if (size7 == 0) {
                        iH11 = 0;
                    } else {
                        iH11 = ns4.h(i9) * size7;
                        for (int i18 = 0; i18 < size7; i18++) {
                            int iA4 = ((a) list6.get(i18)).a(kwuVarM3);
                            iH11 += ns4.i(iA4) + iA4;
                        }
                    }
                    iF2 += iH11;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(eVar2, j);
                    Class cls8 = i.a;
                    int size8 = list7.size();
                    if (size8 == 0) {
                        iH9 = 0;
                    } else {
                        iH9 = ns4.h(i9) * size8;
                        for (int i19 = 0; i19 < list7.size(); i19++) {
                            int size9 = ((yr3) list7.get(i19)).size();
                            iH9 += ns4.i(size9) + size9;
                        }
                    }
                    iF2 += iH9;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(eVar2, j);
                    Class cls9 = i.a;
                    size = list8.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.h(list8);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(eVar2, j);
                    Class cls10 = i.a;
                    size = list9.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.a(list9);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    iC = i.b(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case 32:
                    iC = i.c(i9, (List) unsafe.getObject(eVar2, j));
                    iF2 += iC;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list10 = (List) unsafe.getObject(eVar2, j);
                    Class cls11 = i.a;
                    size = list10.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.f(list10);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(eVar2, j);
                    Class cls12 = i.a;
                    size = list11.size();
                    if (size == 0) {
                        iH9 = 0;
                    } else {
                        i3 = i.g(list11);
                        iH10 = ns4.h(i9);
                        iH9 = (iH10 * size) + i3;
                    }
                    iF2 += iH9;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(eVar2, j);
                    Class cls13 = i.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(eVar2, j);
                    Class cls14 = i.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    size2 = i.e((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    size2 = i.i((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    size2 = i.d((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(eVar2, j);
                    Class cls15 = i.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(eVar2, j);
                    Class cls16 = i.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(eVar2, j);
                    Class cls17 = i.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    size2 = i.h((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 44:
                    size2 = i.a((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(eVar2, j);
                    Class cls18 = i.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(eVar2, j);
                    Class cls19 = i.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 47:
                    size2 = i.f((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 48:
                    size2 = i.g((List) unsafe.getObject(eVar2, j));
                    if (size2 > 0) {
                        iH12 = ns4.h(i9);
                        i4 = ns4.i(size2);
                        iF2 += i4 + iH12 + size2;
                    }
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(eVar2, j);
                    kwu kwuVarM4 = gVar.m(i6);
                    Class cls20 = i.a;
                    int size10 = list19.size();
                    if (size10 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i20 = 0; i20 < size10; i20++) {
                            iA3 += ((a) list19.get(i20)).a(kwuVarM4) + (ns4.h(i9) * 2);
                        }
                    }
                    iF2 += iA3;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(eVar2, j);
                    Object obj2 = gVar.b[(i6 / 3) * 2];
                    gVar.m.getClass();
                    xzj xzjVar = (xzj) object3;
                    lzj lzjVar = (lzj) obj2;
                    if (xzjVar.isEmpty()) {
                        iH9 = 0;
                    } else {
                        iH9 = 0;
                        for (Map.Entry entry : xzjVar.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            lzjVar.getClass();
                            int iH16 = ns4.h(i9);
                            int iA5 = lzj.a(lzjVar.a, key, value);
                            iH9 += ns4.i(iA5) + iA5 + iH16;
                        }
                    }
                    iF2 += iH9;
                    break;
                case 51:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH = ns4.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 52:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH13 = ns4.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 53:
                    if (gVar.q(i9, i6, eVar2)) {
                        long jZ = z(j, eVar2);
                        iH14 = ns4.h(i9);
                        iJ3 = ns4.j(jZ);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 54:
                    if (gVar.q(i9, i6, eVar2)) {
                        long jZ2 = z(j, eVar2);
                        iH14 = ns4.h(i9);
                        iJ3 = ns4.j(jZ2);
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 55:
                    if (gVar.q(i9, i6, eVar2)) {
                        int iY = y(j, eVar2);
                        iH15 = ns4.h(i9);
                        iJ4 = ns4.j(iY);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH = ns4.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 57:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH13 = ns4.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 58:
                    if (gVar.q(i9, i6, eVar2)) {
                        iC = ns4.h(i9) + 1;
                        iF2 += iC;
                    }
                    break;
                case 59:
                    if (gVar.q(i9, i6, eVar2)) {
                        Object object4 = unsafe.getObject(eVar2, j);
                        iF2 = (object4 instanceof yr3 ? ns4.f(i9, (yr3) object4) : ns4.g((String) object4) + ns4.h(i9)) + iF2;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (gVar.q(i9, i6, eVar2)) {
                        Object object5 = unsafe.getObject(eVar2, j);
                        kwu kwuVarM5 = gVar.m(i6);
                        Class cls21 = i.a;
                        iH7 = ns4.h(i9);
                        iA = ((a) object5).a(kwuVarM5);
                        i2 = ns4.i(iA);
                        i5 = i2 + iA + iH7;
                        iF2 += i5;
                    }
                    break;
                case 61:
                    if (gVar.q(i9, i6, eVar2)) {
                        iC = ns4.f(i9, (yr3) unsafe.getObject(eVar2, j));
                        iF2 += iC;
                    }
                    break;
                case 62:
                    if (gVar.q(i9, i6, eVar2)) {
                        int iY2 = y(j, eVar2);
                        iH15 = ns4.h(i9);
                        iJ4 = ns4.i(iY2);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 63:
                    if (gVar.q(i9, i6, eVar2)) {
                        int iY3 = y(j, eVar2);
                        iH15 = ns4.h(i9);
                        iJ4 = ns4.j(iY3);
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 64:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH13 = ns4.h(i9);
                        iC = iH13 + 4;
                        iF2 += iC;
                    }
                    break;
                case 65:
                    if (gVar.q(i9, i6, eVar2)) {
                        iH = ns4.h(i9);
                        iC = iH + 8;
                        iF2 += iC;
                    }
                    break;
                case 66:
                    if (gVar.q(i9, i6, eVar2)) {
                        int iY4 = y(j, eVar2);
                        iH15 = ns4.h(i9);
                        iJ4 = ns4.i((iY4 >> 31) ^ (iY4 << 1));
                        iC = iJ4 + iH15;
                        iF2 += iC;
                    }
                    break;
                case 67:
                    if (gVar.q(i9, i6, eVar2)) {
                        long jZ3 = z(j, eVar2);
                        iH14 = ns4.h(i9);
                        iJ3 = ns4.j((jZ3 << 1) ^ (jZ3 >> 63));
                        i5 = iJ3 + iH14;
                        iF2 += i5;
                    }
                    break;
                case 68:
                    if (gVar.q(i9, i6, eVar2)) {
                        a aVar2 = (a) unsafe.getObject(eVar2, j);
                        kwu kwuVarM6 = gVar.m(i6);
                        iH8 = ns4.h(i9) * 2;
                        iA2 = aVar2.a(kwuVarM6);
                        iC = iA2 + iH8;
                        iF2 += iC;
                    }
                    break;
            }
            i6 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.kwu
    public final int h(e eVar) {
        int i;
        int iB;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4 += 3) {
            int iJ = J(i4);
            int i5 = iArr[i4];
            long j = 1048575 & iJ;
            int i6 = 1237;
            int iHashCode = 37;
            switch (I(iJ)) {
                case 0:
                    i = i3 * 53;
                    iB = fwg.b(Double.doubleToLongBits(hd10.c.c(j, eVar)));
                    i3 = iB + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iB = Float.floatToIntBits(hd10.c.d(j, eVar));
                    i3 = iB + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iB = fwg.b(hd10.g(eVar, j));
                    i3 = iB + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iB = fwg.b(hd10.g(eVar, j));
                    i3 = iB + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iB = fwg.b(hd10.g(eVar, j));
                    i3 = iB + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = hd10.c.a(j, eVar);
                    Charset charset = fwg.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iB = ((String) hd10.h(eVar, j)).hashCode();
                    i3 = iB + i;
                    break;
                case 9:
                    Object objH = hd10.h(eVar, j);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iB = hd10.h(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iB = fwg.b(hd10.g(eVar, j));
                    i3 = iB + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iB = hd10.f(eVar, j);
                    i3 = iB + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iB = fwg.b(hd10.g(eVar, j));
                    i3 = iB + i;
                    break;
                case 17:
                    Object objH2 = hd10.h(eVar, j);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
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
                    iB = hd10.h(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iB = hd10.h(eVar, j).hashCode();
                    i3 = iB + i;
                    break;
                case 51:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(Double.doubleToLongBits(((Double) hd10.h(eVar, j)).doubleValue()));
                        i3 = iB + i;
                    }
                    break;
                case 52:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = Float.floatToIntBits(((Float) hd10.h(eVar, j)).floatValue());
                        i3 = iB + i;
                    }
                    break;
                case 53:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(z(j, eVar));
                        i3 = iB + i;
                    }
                    break;
                case 54:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(z(j, eVar));
                        i3 = iB + i;
                    }
                    break;
                case 55:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(z(j, eVar));
                        i3 = iB + i;
                    }
                    break;
                case 57:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case 58:
                    if (q(i5, i4, eVar)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) hd10.h(eVar, j)).booleanValue();
                        Charset charset2 = fwg.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = ((String) hd10.h(eVar, j)).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = hd10.h(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 61:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = hd10.h(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
                case 62:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case 63:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case 64:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case 65:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(z(j, eVar));
                        i3 = iB + i;
                    }
                    break;
                case 66:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = y(j, eVar);
                        i3 = iB + i;
                    }
                    break;
                case 67:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = fwg.b(z(j, eVar));
                        i3 = iB + i;
                    }
                    break;
                case 68:
                    if (q(i5, i4, eVar)) {
                        i = i3 * 53;
                        iB = hd10.h(eVar, j).hashCode();
                        i3 = iB + i;
                    }
                    break;
            }
        }
        ((l) this.l).getClass();
        return eVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.kwu
    public final boolean i(e eVar, e eVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zL = true;
            if (i < length) {
                int iJ = J(i);
                long j = iJ & 1048575;
                switch (I(iJ)) {
                    case 0:
                        if (!j(eVar, eVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var = hd10.c;
                            if (Double.doubleToLongBits(ed10Var.c(j, eVar)) != Double.doubleToLongBits(ed10Var.c(j, eVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(eVar, eVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var2 = hd10.c;
                            if (Float.floatToIntBits(ed10Var2.d(j, eVar)) != Float.floatToIntBits(ed10Var2.d(j, eVar2))) {
                                zL = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(eVar, eVar2, i) || hd10.g(eVar, j) != hd10.g(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 3:
                        if (!j(eVar, eVar2, i) || hd10.g(eVar, j) != hd10.g(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 4:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 5:
                        if (!j(eVar, eVar2, i) || hd10.g(eVar, j) != hd10.g(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 6:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 7:
                        if (!j(eVar, eVar2, i)) {
                            zL = false;
                        } else {
                            ed10 ed10Var3 = hd10.c;
                            if (ed10Var3.a(j, eVar) != ed10Var3.a(j, eVar2)) {
                                zL = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(eVar, eVar2, i) || !i.l(hd10.h(eVar, j), hd10.h(eVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 9:
                        if (!j(eVar, eVar2, i) || !i.l(hd10.h(eVar, j), hd10.h(eVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 10:
                        if (!j(eVar, eVar2, i) || !i.l(hd10.h(eVar, j), hd10.h(eVar2, j))) {
                            zL = false;
                        }
                        break;
                    case 11:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 12:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 13:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 14:
                        if (!j(eVar, eVar2, i) || hd10.g(eVar, j) != hd10.g(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 15:
                        if (!j(eVar, eVar2, i) || hd10.f(eVar, j) != hd10.f(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 16:
                        if (!j(eVar, eVar2, i) || hd10.g(eVar, j) != hd10.g(eVar2, j)) {
                            zL = false;
                        }
                        break;
                    case 17:
                        if (!j(eVar, eVar2, i) || !i.l(hd10.h(eVar, j), hd10.h(eVar2, j))) {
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
                        zL = i.l(hd10.h(eVar, j), hd10.h(eVar2, j));
                        break;
                    case 50:
                        zL = i.l(hd10.h(eVar, j), hd10.h(eVar2, j));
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
                        if (hd10.f(eVar, j2) != hd10.f(eVar2, j2) || !i.l(hd10.h(eVar, j), hd10.h(eVar2, j))) {
                            zL = false;
                        }
                        break;
                }
                if (zL) {
                    i += 3;
                }
            } else {
                l lVar = (l) this.l;
                lVar.getClass();
                k kVar = eVar.unknownFields;
                lVar.getClass();
                if (kVar.equals(eVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean j(e eVar, e eVar2, int i) {
        return n(i, eVar) == n(i, eVar2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (hd10.h(obj, J(i) & 1048575) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[d6e.b(i, 3, 2, 1)] == null) {
            return;
        }
        rbc.f();
    }

    public final kwu m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        kwu kwuVar = (kwu) objArr[i2];
        if (kwuVar != null) {
            return kwuVar;
        }
        kwu kwuVarA = snr.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = kwuVarA;
        return kwuVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & hd10.f(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iJ = J(i);
        long j2 = iJ & 1048575;
        switch (I(iJ)) {
            case 0:
                if (Double.doubleToRawLongBits(hd10.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(hd10.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (hd10.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (hd10.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (hd10.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return hd10.c.a(j2, obj);
            case 8:
                Object objH = hd10.h(obj, j2);
                if (objH instanceof String) {
                    return !((String) objH).isEmpty();
                }
                if (objH instanceof yr3) {
                    return !yr3.d.equals(objH);
                }
                qfu.e();
                return false;
            case 9:
                if (hd10.h(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !yr3.d.equals(hd10.h(obj, j2));
            case 11:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (hd10.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (hd10.f(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (hd10.g(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (hd10.h(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return n(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return hd10.f(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void r(Object obj, int i, Object obj2, a6c a6cVar, d dVar) throws InvalidProtocolBufferException.InvalidWireTypeException {
        long J = J(i) & 1048575;
        Object objH = hd10.h(obj, J);
        a0k a0kVar = this.m;
        if (objH == null) {
            a0kVar.getClass();
            objH = xzj.c.b();
            hd10.o(obj, J, objH);
        } else {
            a0kVar.getClass();
            if (!((xzj) objH).b) {
                a0kVar.getClass();
                xzj xzjVarB = xzj.c.b();
                a0kVar.a(xzjVarB, objH);
                hd10.o(obj, J, xzjVarB);
                objH = xzjVarB;
            }
        }
        a0kVar.getClass();
        xzj xzjVar = (xzj) objH;
        a0kVar.getClass();
        c9j c9jVar = ((lzj) obj2).a;
        dVar.w(2);
        bi4 bi4Var = dVar.a;
        int iK = bi4Var.k(bi4Var.C());
        Object obj3 = c9jVar.e;
        Object objI = "";
        Object objI2 = obj3;
        while (true) {
            try {
                int iA = dVar.a();
                if (iA == Integer.MAX_VALUE || bi4Var.e()) {
                    break;
                }
                if (iA == 1) {
                    objI = dVar.i((d730) c9jVar.c, null, null);
                } else if (iA != 2) {
                    try {
                        if (!dVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!dVar.x()) {
                            throw new InvalidProtocolBufferException("Unable to parse map entry.");
                        }
                    }
                } else {
                    objI2 = dVar.i((d730) c9jVar.d, obj3.getClass(), a6cVar);
                }
            } catch (Throwable th) {
                bi4Var.j(iK);
                throw th;
            }
        }
        xzjVar.put(objI, objI2);
        bi4Var.j(iK);
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                i1f.e(this.a[i], obj2);
                return;
            }
            kwu kwuVarM = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    e eVarD = kwuVarM.d();
                    kwuVarM.a(eVarD, object);
                    unsafe.putObject(obj, J, eVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                e eVarD2 = kwuVarM.d();
                kwuVarM.a(eVarD2, object2);
                unsafe.putObject(obj, J, eVarD2);
                object2 = eVarD2;
            }
            kwuVarM.a(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                i1f.e(iArr[i], obj2);
                return;
            }
            kwu kwuVarM = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    e eVarD = kwuVarM.d();
                    kwuVarM.a(eVarD, object);
                    unsafe.putObject(obj, J, eVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                e eVarD2 = kwuVarM.d();
                kwuVarM.a(eVarD2, object2);
                unsafe.putObject(obj, J, eVarD2);
                object2 = eVarD2;
            }
            kwuVarM.a(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        kwu kwuVarM = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return kwuVarM.d();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        e eVarD = kwuVarM.d();
        if (object != null) {
            kwuVarM.a(eVarD, object);
        }
        return eVarD;
    }

    public final Object v(int i, int i2, Object obj) {
        kwu kwuVarM = m(i2);
        if (!q(i, i2, obj)) {
            return kwuVarM.d();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        e eVarD = kwuVarM.d();
        if (object != null) {
            kwuVarM.a(eVarD, object);
        }
        return eVarD;
    }
}
