package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lu60 {
    public static final lu60 c = new lu60();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ox50 a = new ox50((byte) 2);

    /* JADX WARN: Code duplicated, block: B:139:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:141:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:145:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0401  */
    /* JADX WARN: Code duplicated, block: B:201:0x040f  */
    public final qu60 a(Class cls) {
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
        qu60 yt60Var;
        int[] iArr2;
        int i16;
        int i17;
        Object[] objArr;
        int iObjectFieldOffset;
        int i18;
        int iObjectFieldOffset2;
        int i19;
        Field fieldN;
        char cCharAt9;
        int i20;
        int i21;
        int i22;
        Object obj;
        Field fieldN2;
        int i23;
        Object obj2;
        Field fieldN3;
        int i24;
        char cCharAt10;
        int i25;
        char cCharAt11;
        int i26;
        int i27;
        char cCharAt12;
        int i28;
        char cCharAt13;
        Charset charset = hr60.a;
        if (cls == null) {
            k530.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        qu60 qu60Var = (qu60) concurrentHashMap.get(cls);
        if (qu60Var != null) {
            return qu60Var;
        }
        y060 y060Var = zi3.k;
        dr60.class.isAssignableFrom(cls);
        nu60 nu60VarH = ((qt50) this.a.c).h(cls);
        int i29 = 0;
        if ((nu60VarH.d & 2) == 2) {
            yt60Var = new au60(nu60VarH.a);
        } else {
            y060 y060Var2 = zs60.a[nu60VarH.a().ordinal()] != 1 ? y060Var : null;
            int[] iArr3 = yt60.i;
            if (!(nu60VarH instanceof nu60)) {
                rbc.f();
                return null;
            }
            String str = nu60VarH.b;
            int length = str.length();
            if (str.charAt(0) >= 55296) {
                int i30 = 1;
                while (true) {
                    i = i30 + 1;
                    if (str.charAt(i30) < 55296) {
                        break;
                    }
                    i30 = i;
                }
            } else {
                i = 1;
            }
            int i31 = i + 1;
            int iCharAt2 = str.charAt(i);
            if (iCharAt2 >= 55296) {
                int i32 = iCharAt2 & 8191;
                int i33 = 13;
                while (true) {
                    i28 = i31 + 1;
                    cCharAt13 = str.charAt(i31);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i32 |= (cCharAt13 & 8191) << i33;
                    i33 += 13;
                    i31 = i28;
                }
                iCharAt2 = i32 | (cCharAt13 << i33);
                i31 = i28;
            }
            if (iCharAt2 == 0) {
                i7 = 0;
                i6 = 0;
                iCharAt = 0;
                i3 = 0;
                iArr = yt60.i;
                i5 = 0;
                i4 = 0;
            } else {
                int i34 = i31 + 1;
                int iCharAt3 = str.charAt(i31);
                if (iCharAt3 >= 55296) {
                    int i35 = iCharAt3 & 8191;
                    int i36 = 13;
                    while (true) {
                        i15 = i34 + 1;
                        cCharAt8 = str.charAt(i34);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i35 |= (cCharAt8 & 8191) << i36;
                        i36 += 13;
                        i34 = i15;
                    }
                    iCharAt3 = i35 | (cCharAt8 << i36);
                    i34 = i15;
                }
                int i37 = i34 + 1;
                int iCharAt4 = str.charAt(i34);
                if (iCharAt4 >= 55296) {
                    int i38 = iCharAt4 & 8191;
                    int i39 = 13;
                    while (true) {
                        i14 = i37 + 1;
                        cCharAt7 = str.charAt(i37);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i38 |= (cCharAt7 & 8191) << i39;
                        i39 += 13;
                        i37 = i14;
                    }
                    iCharAt4 = i38 | (cCharAt7 << i39);
                    i37 = i14;
                }
                int i40 = i37 + 1;
                int iCharAt5 = str.charAt(i37);
                if (iCharAt5 >= 55296) {
                    int i41 = iCharAt5 & 8191;
                    int i42 = 13;
                    while (true) {
                        i13 = i40 + 1;
                        cCharAt6 = str.charAt(i40);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i41 |= (cCharAt6 & 8191) << i42;
                        i42 += 13;
                        i40 = i13;
                    }
                    iCharAt5 = i41 | (cCharAt6 << i42);
                    i40 = i13;
                }
                int i43 = i40 + 1;
                int iCharAt6 = str.charAt(i40);
                if (iCharAt6 >= 55296) {
                    int i44 = iCharAt6 & 8191;
                    int i45 = 13;
                    while (true) {
                        i12 = i43 + 1;
                        cCharAt5 = str.charAt(i43);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i44 |= (cCharAt5 & 8191) << i45;
                        i45 += 13;
                        i43 = i12;
                    }
                    iCharAt6 = i44 | (cCharAt5 << i45);
                    i43 = i12;
                }
                int i46 = i43 + 1;
                int iCharAt7 = str.charAt(i43);
                if (iCharAt7 >= 55296) {
                    int i47 = iCharAt7 & 8191;
                    int i48 = 13;
                    while (true) {
                        i11 = i46 + 1;
                        cCharAt4 = str.charAt(i46);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i47 |= (cCharAt4 & 8191) << i48;
                        i48 += 13;
                        i46 = i11;
                    }
                    iCharAt7 = i47 | (cCharAt4 << i48);
                    i46 = i11;
                }
                int i49 = i46 + 1;
                iCharAt = str.charAt(i46);
                if (iCharAt >= 55296) {
                    int i50 = iCharAt & 8191;
                    int i51 = 13;
                    while (true) {
                        i10 = i49 + 1;
                        cCharAt3 = str.charAt(i49);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt3 & 8191) << i51;
                        i51 += 13;
                        i49 = i10;
                    }
                    iCharAt = i50 | (cCharAt3 << i51);
                    i49 = i10;
                }
                int i52 = i49 + 1;
                int iCharAt8 = str.charAt(i49);
                if (iCharAt8 >= 55296) {
                    int i53 = iCharAt8 & 8191;
                    int i54 = i52;
                    int i55 = 13;
                    while (true) {
                        i9 = i54 + 1;
                        cCharAt2 = str.charAt(i54);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i53 |= (cCharAt2 & 8191) << i55;
                        i55 += 13;
                        i54 = i9;
                    }
                    iCharAt8 = i53 | (cCharAt2 << i55);
                    i2 = i9;
                } else {
                    i2 = i52;
                }
                int i56 = i2 + 1;
                int iCharAt9 = str.charAt(i2);
                if (iCharAt9 >= 55296) {
                    int i57 = iCharAt9 & 8191;
                    int i58 = i56;
                    int i59 = 13;
                    while (true) {
                        i8 = i58 + 1;
                        cCharAt = str.charAt(i58);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i57 |= (cCharAt & 8191) << i59;
                        i59 += 13;
                        i58 = i8;
                    }
                    iCharAt9 = i57 | (cCharAt << i59);
                    i56 = i8;
                }
                int[] iArr4 = new int[iCharAt9 + iCharAt + iCharAt8];
                int i60 = (iCharAt3 << 1) + iCharAt4;
                int i61 = iCharAt9;
                i29 = iCharAt3;
                i31 = i56;
                i3 = i61;
                i4 = i60;
                iArr = iArr4;
                i5 = iCharAt7;
                i6 = iCharAt6;
                i7 = iCharAt5;
            }
            Unsafe unsafe = yt60.j;
            Object[] objArr2 = nu60VarH.c;
            Class<?> cls2 = nu60VarH.a.getClass();
            int i62 = i31;
            int[] iArr5 = new int[i5 * 3];
            Object[] objArr3 = new Object[i5 << 1];
            int i63 = i3 + iCharAt;
            int i64 = i4;
            int i65 = i62;
            int i66 = i63;
            int i67 = i3;
            int i68 = 0;
            int i69 = 0;
            while (i65 < length) {
                int i70 = i65 + 1;
                int iCharAt10 = str.charAt(i65);
                int i71 = length;
                if (iCharAt10 >= 55296) {
                    int i72 = iCharAt10 & 8191;
                    int i73 = i70;
                    int i74 = 13;
                    while (true) {
                        i27 = i73 + 1;
                        cCharAt12 = str.charAt(i73);
                        iArr2 = iArr5;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i72 |= (cCharAt12 & 8191) << i74;
                        i74 += 13;
                        i73 = i27;
                        iArr5 = iArr2;
                    }
                    iCharAt10 = i72 | (cCharAt12 << i74);
                    i16 = i27;
                } else {
                    iArr2 = iArr5;
                    i16 = i70;
                }
                int i75 = i16 + 1;
                int iCharAt11 = str.charAt(i16);
                if (iCharAt11 >= 55296) {
                    int i76 = iCharAt11 & 8191;
                    int i77 = i75;
                    int i78 = 13;
                    while (true) {
                        i25 = i77 + 1;
                        cCharAt11 = str.charAt(i77);
                        i26 = i76;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i76 = i26 | ((cCharAt11 & 8191) << i78);
                        i78 += 13;
                        i77 = i25;
                    }
                    iCharAt11 = i26 | (cCharAt11 << i78);
                    i17 = i25;
                } else {
                    i17 = i75;
                }
                int i79 = i29;
                int i80 = iCharAt11 & 255;
                Object[] objArr4 = objArr3;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i69] = i68;
                    i69++;
                }
                int i81 = iCharAt10;
                if (i80 >= 51) {
                    int i82 = i17 + 1;
                    int iCharAt12 = str.charAt(i17);
                    char c2 = 55296;
                    if (iCharAt12 >= 55296) {
                        int i83 = iCharAt12 & 8191;
                        int i84 = 13;
                        while (true) {
                            i24 = i82 + 1;
                            cCharAt10 = str.charAt(i82);
                            if (cCharAt10 < c2) {
                                break;
                            }
                            i83 |= (cCharAt10 & 8191) << i84;
                            i84 += 13;
                            i82 = i24;
                            c2 = 55296;
                        }
                        iCharAt12 = i83 | (cCharAt10 << i84);
                        i82 = i24;
                    }
                    int i85 = i80 - 51;
                    int i86 = iCharAt12;
                    if (i85 == 9 || i85 == 17) {
                        i21 = i64 + 1;
                        objArr4[((i68 / 3) << 1) + 1] = objArr2[i64];
                    } else {
                        if (i85 == 12 && (nu60VarH.a().equals(fu60.zza) || (iCharAt11 & 2048) != 0)) {
                            i21 = i64 + 1;
                            objArr4[((i68 / 3) << 1) + 1] = objArr2[i64];
                        }
                        i22 = i86 << 1;
                        obj = objArr2[i22];
                        if (obj instanceof Field) {
                            fieldN2 = (Field) obj;
                        } else {
                            fieldN2 = yt60.n(cls2, (String) obj);
                            objArr2[i22] = fieldN2;
                        }
                        int i87 = i82;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldN2);
                        i23 = i22 + 1;
                        obj2 = objArr2[i23];
                        if (obj2 instanceof Field) {
                            fieldN3 = (Field) obj2;
                        } else {
                            fieldN3 = yt60.n(cls2, (String) obj2);
                            objArr2[i23] = fieldN3;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN3);
                        cls2 = cls2;
                        iObjectFieldOffset = iObjectFieldOffset3;
                        i19 = 0;
                        i18 = i87;
                        objArr = objArr2;
                    }
                    i64 = i21;
                    i22 = i86 << 1;
                    obj = objArr2[i22];
                    if (obj instanceof Field) {
                        fieldN2 = (Field) obj;
                    } else {
                        fieldN2 = yt60.n(cls2, (String) obj);
                        objArr2[i22] = fieldN2;
                    }
                    int i88 = i82;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldN2);
                    i23 = i22 + 1;
                    obj2 = objArr2[i23];
                    if (obj2 instanceof Field) {
                        fieldN3 = (Field) obj2;
                    } else {
                        fieldN3 = yt60.n(cls2, (String) obj2);
                        objArr2[i23] = fieldN3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN3);
                    cls2 = cls2;
                    iObjectFieldOffset = iObjectFieldOffset4;
                    i19 = 0;
                    i18 = i88;
                    objArr = objArr2;
                } else {
                    int i89 = i64 + 1;
                    Field fieldN4 = yt60.n(cls2, (String) objArr2[i64]);
                    if (i80 == 9 || i80 == 17) {
                        objArr = objArr2;
                        objArr4[((i68 / 3) << 1) + 1] = fieldN4.getType();
                    } else {
                        if (i80 == 27 || i80 == 49) {
                            objArr = objArr2;
                            i20 = i64 + 2;
                            objArr4[((i68 / 3) << 1) + 1] = objArr[i89];
                        } else if (i80 == 12 || i80 == 30 || i80 == 44) {
                            objArr = objArr2;
                            if (nu60VarH.a() == fu60.zza || (iCharAt11 & 2048) != 0) {
                                i20 = i64 + 2;
                                objArr4[((i68 / 3) << 1) + 1] = objArr[i89];
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                            if ((iCharAt11 & 4096) != 0 || i80 > 17) {
                                i18 = i17;
                                iObjectFieldOffset2 = 1048575;
                                i19 = 0;
                            } else {
                                int i90 = i17 + 1;
                                int iCharAt13 = str.charAt(i17);
                                if (iCharAt13 >= 55296) {
                                    int i91 = iCharAt13 & 8191;
                                    int i92 = 13;
                                    while (true) {
                                        i18 = i90 + 1;
                                        cCharAt9 = str.charAt(i90);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i91 |= (cCharAt9 & 8191) << i92;
                                        i92 += 13;
                                        i90 = i18;
                                    }
                                    iCharAt13 = i91 | (cCharAt9 << i92);
                                } else {
                                    i18 = i90;
                                }
                                int i93 = (iCharAt13 / 32) + (i79 << 1);
                                Object obj3 = objArr[i93];
                                if (obj3 instanceof Field) {
                                    fieldN = (Field) obj3;
                                } else {
                                    fieldN = yt60.n(cls2, (String) obj3);
                                    objArr[i93] = fieldN;
                                }
                                int i94 = iCharAt13;
                                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldN);
                                i19 = i94 % 32;
                            }
                            if (i80 >= 18 && i80 <= 49) {
                                iArr[i66] = iObjectFieldOffset;
                                i66++;
                            }
                        } else {
                            if (i80 == 50) {
                                int i95 = i67 + 1;
                                iArr[i67] = i68;
                                int i96 = (i68 / 3) << 1;
                                int i97 = i64 + 2;
                                objArr4[i96] = objArr2[i89];
                                if ((iCharAt11 & 2048) != 0) {
                                    i64 += 3;
                                    objArr4[i96 + 1] = objArr2[i97];
                                    objArr = objArr2;
                                    i67 = i95;
                                } else {
                                    i64 = i97;
                                    i67 = i95;
                                    objArr = objArr2;
                                }
                            } else {
                                objArr = objArr2;
                            }
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                            if ((iCharAt11 & 4096) != 0) {
                                i18 = i17;
                                iObjectFieldOffset2 = 1048575;
                                i19 = 0;
                            } else {
                                i18 = i17;
                                iObjectFieldOffset2 = 1048575;
                                i19 = 0;
                            }
                            if (i80 >= 18) {
                                iArr[i66] = iObjectFieldOffset;
                                i66++;
                            }
                        }
                        i64 = i20;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                        if ((iCharAt11 & 4096) != 0) {
                            i18 = i17;
                            iObjectFieldOffset2 = 1048575;
                            i19 = 0;
                        } else {
                            i18 = i17;
                            iObjectFieldOffset2 = 1048575;
                            i19 = 0;
                        }
                        if (i80 >= 18) {
                            iArr[i66] = iObjectFieldOffset;
                            i66++;
                        }
                    }
                    i64 = i89;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldN4);
                    if ((iCharAt11 & 4096) != 0) {
                        i18 = i17;
                        iObjectFieldOffset2 = 1048575;
                        i19 = 0;
                    } else {
                        i18 = i17;
                        iObjectFieldOffset2 = 1048575;
                        i19 = 0;
                    }
                    if (i80 >= 18) {
                        iArr[i66] = iObjectFieldOffset;
                        i66++;
                    }
                }
                int i98 = i68 + 1;
                iArr2[i68] = i81;
                int i99 = i68 + 2;
                String str2 = str;
                iArr2[i98] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | ((iCharAt11 & 2048) != 0 ? Level.ALL_INT : 0) | (i80 << 20) | iObjectFieldOffset;
                i68 += 3;
                iArr2[i99] = (i19 << 20) | iObjectFieldOffset2;
                cls2 = cls2;
                i29 = i79;
                length = i71;
                objArr3 = objArr4;
                iArr5 = iArr2;
                objArr2 = objArr;
                i65 = i18;
                str = str2;
            }
            yt60Var = new yt60(iArr5, objArr3, i7, i6, nu60VarH.a, iArr, i3, i63, y060Var2);
        }
        Charset charset2 = hr60.a;
        qu60 qu60Var2 = (qu60) concurrentHashMap.putIfAbsent(cls, yt60Var);
        return qu60Var2 != null ? qu60Var2 : yt60Var;
    }
}
