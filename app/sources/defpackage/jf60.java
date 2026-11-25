package defpackage;

import ch.qos.logback.classic.Level;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.concurrent.ConcurrentHashMap;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jf60 {
    public static final jf60 c = new jf60();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final s0f a = new s0f((byte) 4);

    public static jf60 a() {
        return c;
    }

    /* JADX WARN: Code duplicated, block: B:138:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:140:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:143:0x030e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0311  */
    /* JADX WARN: Code duplicated, block: B:199:0x042f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0445  */
    public final zg60 b(Class cls) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        lb50 lb50Var;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        char cCharAt;
        int i11;
        char cCharAt2;
        int i12;
        char cCharAt3;
        int i13;
        char cCharAt4;
        int i14;
        char cCharAt5;
        int i15;
        char cCharAt6;
        int i16;
        char cCharAt7;
        int i17;
        char cCharAt8;
        zg60 pc60Var;
        Object[] objArr;
        int i18;
        int i19;
        int i20;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        Field fieldB;
        char cCharAt9;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldB2;
        int i31;
        Object obj2;
        Field fieldB3;
        int i32;
        char cCharAt10;
        int i33;
        int i34;
        char cCharAt11;
        int i35;
        int i36;
        char cCharAt12;
        int i37;
        char cCharAt13;
        Charset charset = ex50.a;
        if (cls == null) {
            k530.j("messageType");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.b;
        zg60 zg60Var = (zg60) concurrentHashMap.get(cls);
        if (zg60Var != null) {
            return zg60Var;
        }
        l060 l060Var = bi60.a;
        ot50.class.isAssignableFrom(cls);
        kg60 kg60VarD = ((vo30) this.a.c).d(cls);
        int i38 = kg60VarD.d;
        lb50 lb50Var2 = kg60VarD.a;
        if ((i38 & 2) == 2) {
            l060 l060Var2 = bi60.a;
            dwx dwxVar = fo50.a;
            pc60Var = new bd60(l060Var2, lb50Var2);
        } else {
            int i39 = oe60.a;
            int i40 = h460.a;
            l060 l060Var3 = bi60.a;
            dwx dwxVar2 = kg60VarD.a() + (-1) != 1 ? fo50.a : null;
            int i41 = n960.a;
            int[] iArr2 = pc60.j;
            String str = kg60VarD.b;
            int length = str.length();
            int iCharAt2 = 0;
            if (str.charAt(0) >= 55296) {
                int i42 = 1;
                while (true) {
                    i = i42 + 1;
                    if (str.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i;
                }
            } else {
                i = 1;
            }
            int i43 = i + 1;
            int iCharAt3 = str.charAt(i);
            if (iCharAt3 >= 55296) {
                int i44 = iCharAt3 & 8191;
                int i45 = 13;
                while (true) {
                    i37 = i43 + 1;
                    cCharAt13 = str.charAt(i43);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt13 & 8191) << i45;
                    i45 += 13;
                    i43 = i37;
                }
                iCharAt3 = i44 | (cCharAt13 << i45);
                i43 = i37;
            }
            if (iCharAt3 == 0) {
                lb50Var = lb50Var2;
                i9 = 0;
                i7 = 0;
                i5 = 0;
                i6 = 0;
                iCharAt = 0;
                iArr = pc60.j;
                i8 = 0;
            } else {
                int i46 = i43 + 1;
                int iCharAt4 = str.charAt(i43);
                if (iCharAt4 >= 55296) {
                    int i47 = iCharAt4 & 8191;
                    int i48 = 13;
                    while (true) {
                        i17 = i46 + 1;
                        cCharAt8 = str.charAt(i46);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i47 |= (cCharAt8 & 8191) << i48;
                        i48 += 13;
                        i46 = i17;
                    }
                    iCharAt4 = i47 | (cCharAt8 << i48);
                    i46 = i17;
                }
                int i49 = i46 + 1;
                int iCharAt5 = str.charAt(i46);
                if (iCharAt5 >= 55296) {
                    int i50 = iCharAt5 & 8191;
                    int i51 = 13;
                    while (true) {
                        i16 = i49 + 1;
                        cCharAt7 = str.charAt(i49);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt7 & 8191) << i51;
                        i51 += 13;
                        i49 = i16;
                    }
                    iCharAt5 = i50 | (cCharAt7 << i51);
                    i49 = i16;
                }
                int i52 = i49 + 1;
                int iCharAt6 = str.charAt(i49);
                if (iCharAt6 >= 55296) {
                    int i53 = iCharAt6 & 8191;
                    int i54 = 13;
                    while (true) {
                        i15 = i52 + 1;
                        cCharAt6 = str.charAt(i52);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i53 |= (cCharAt6 & 8191) << i54;
                        i54 += 13;
                        i52 = i15;
                    }
                    iCharAt6 = i53 | (cCharAt6 << i54);
                    i52 = i15;
                }
                int i55 = i52 + 1;
                int iCharAt7 = str.charAt(i52);
                if (iCharAt7 >= 55296) {
                    int i56 = iCharAt7 & 8191;
                    int i57 = 13;
                    while (true) {
                        i14 = i55 + 1;
                        cCharAt5 = str.charAt(i55);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i56 |= (cCharAt5 & 8191) << i57;
                        i57 += 13;
                        i55 = i14;
                    }
                    iCharAt7 = i56 | (cCharAt5 << i57);
                    i55 = i14;
                }
                int i58 = i55 + 1;
                iCharAt = str.charAt(i55);
                if (iCharAt >= 55296) {
                    int i59 = iCharAt & 8191;
                    int i60 = i58;
                    int i61 = 13;
                    while (true) {
                        i13 = i60 + 1;
                        cCharAt4 = str.charAt(i60);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i59 |= (cCharAt4 & 8191) << i61;
                        i61 += 13;
                        i60 = i13;
                    }
                    iCharAt = i59 | (cCharAt4 << i61);
                    i2 = i13;
                } else {
                    i2 = i58;
                }
                int i62 = i2 + 1;
                iCharAt2 = str.charAt(i2);
                if (iCharAt2 >= 55296) {
                    int i63 = iCharAt2 & 8191;
                    int i64 = i62;
                    int i65 = 13;
                    while (true) {
                        i12 = i64 + 1;
                        cCharAt3 = str.charAt(i64);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i63 |= (cCharAt3 & 8191) << i65;
                        i65 += 13;
                        i64 = i12;
                    }
                    iCharAt2 = i63 | (cCharAt3 << i65);
                    i3 = i12;
                } else {
                    i3 = i62;
                }
                int i66 = i3 + 1;
                int iCharAt8 = str.charAt(i3);
                if (iCharAt8 >= 55296) {
                    int i67 = iCharAt8 & 8191;
                    int i68 = i66;
                    int i69 = 13;
                    while (true) {
                        i11 = i68 + 1;
                        cCharAt2 = str.charAt(i68);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i67 |= (cCharAt2 & 8191) << i69;
                        i69 += 13;
                        i68 = i11;
                    }
                    iCharAt8 = i67 | (cCharAt2 << i69);
                    i4 = i11;
                } else {
                    i4 = i66;
                }
                int i70 = i4 + 1;
                int iCharAt9 = str.charAt(i4);
                if (iCharAt9 >= 55296) {
                    int i71 = iCharAt9 & 8191;
                    int i72 = i70;
                    int i73 = 13;
                    while (true) {
                        i10 = i72 + 1;
                        cCharAt = str.charAt(i72);
                        lb50Var = lb50Var2;
                        if (cCharAt < 55296) {
                            break;
                        }
                        i71 |= (cCharAt & 8191) << i73;
                        i73 += 13;
                        i72 = i10;
                        lb50Var2 = lb50Var;
                    }
                    iCharAt9 = i71 | (cCharAt << i73);
                    i70 = i10;
                } else {
                    lb50Var = lb50Var2;
                }
                i5 = iCharAt4 + iCharAt4 + iCharAt5;
                int[] iArr3 = new int[iCharAt9 + iCharAt2 + iCharAt8];
                int i74 = iCharAt7;
                i6 = iCharAt9;
                i7 = iCharAt6;
                iArr = iArr3;
                i8 = i74;
                i9 = iCharAt4;
                i43 = i70;
            }
            Unsafe unsafe = pc60.k;
            int i75 = i9;
            Object[] objArr2 = kg60VarD.c;
            Class<?> cls2 = lb50Var.getClass();
            int i76 = iCharAt2 + i6;
            int i77 = i7;
            int i78 = iCharAt + iCharAt;
            int[] iArr4 = new int[iCharAt * 3];
            Object[] objArr3 = new Object[i78];
            int i79 = i76;
            int i80 = i6;
            int i81 = 0;
            int i82 = 0;
            while (i43 < length) {
                int i83 = i43 + 1;
                int iCharAt10 = str.charAt(i43);
                int i84 = length;
                if (iCharAt10 >= 55296) {
                    int i85 = iCharAt10 & 8191;
                    int i86 = i83;
                    int i87 = 13;
                    while (true) {
                        i36 = i86 + 1;
                        cCharAt12 = str.charAt(i86);
                        objArr = objArr3;
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i85 |= (cCharAt12 & 8191) << i87;
                        i87 += 13;
                        i86 = i36;
                        objArr3 = objArr;
                    }
                    iCharAt10 = i85 | (cCharAt12 << i87);
                    i18 = i36;
                } else {
                    objArr = objArr3;
                    i18 = i83;
                }
                int i88 = i18 + 1;
                int iCharAt11 = str.charAt(i18);
                if (iCharAt11 >= 55296) {
                    int i89 = iCharAt11 & 8191;
                    int i90 = i88;
                    int i91 = 13;
                    while (true) {
                        i34 = i90 + 1;
                        cCharAt11 = str.charAt(i90);
                        i35 = i89;
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i89 = i35 | ((cCharAt11 & 8191) << i91);
                        i91 += 13;
                        i90 = i34;
                    }
                    iCharAt11 = i35 | (cCharAt11 << i91);
                    i19 = i34;
                } else {
                    i19 = i88;
                }
                int i92 = i76;
                if ((iCharAt11 & 1024) != 0) {
                    iArr[i81] = i82;
                    i81++;
                }
                int i93 = iCharAt11 & 255;
                int i94 = iCharAt10;
                int i95 = iCharAt11 & 2048;
                if (i93 >= 51) {
                    int i96 = i19 + 1;
                    int iCharAt12 = str.charAt(i19);
                    if (iCharAt12 >= 55296) {
                        int i97 = iCharAt12 & 8191;
                        int i98 = i96;
                        int i99 = 13;
                        while (true) {
                            i32 = i98 + 1;
                            cCharAt10 = str.charAt(i98);
                            i33 = i97;
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i97 = i33 | ((cCharAt10 & 8191) << i99);
                            i99 += 13;
                            i98 = i32;
                        }
                        iCharAt12 = i33 | (cCharAt10 << i99);
                        i27 = i32;
                    } else {
                        i27 = i96;
                    }
                    int i100 = iCharAt12;
                    int i101 = i93 - 51;
                    int i102 = i27;
                    if (i101 == 9 || i101 == 17) {
                        i28 = i5 + 1;
                        int i103 = i82 / 3;
                        objArr[i103 + i103 + 1] = objArr2[i5];
                    } else {
                        if (i101 != 12) {
                            i29 = i95;
                        } else if (kg60VarD.a() == 1 || i95 != 0) {
                            i28 = i5 + 1;
                            int i104 = i82 / 3;
                            objArr[i104 + i104 + 1] = objArr2[i5];
                        } else {
                            i29 = 0;
                        }
                        i30 = i100 + i100;
                        obj = objArr2[i30];
                        int i105 = i29;
                        if (obj instanceof Field) {
                            fieldB2 = (Field) obj;
                        } else {
                            fieldB2 = pc60.B(cls2, (String) obj);
                            objArr2[i30] = fieldB2;
                        }
                        int i106 = i5;
                        int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldB2);
                        i31 = i30 + 1;
                        obj2 = objArr2[i31];
                        if (obj2 instanceof Field) {
                            fieldB3 = (Field) obj2;
                        } else {
                            fieldB3 = pc60.B(cls2, (String) obj2);
                            objArr2[i31] = fieldB3;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldB3);
                        i24 = iObjectFieldOffset3;
                        i95 = i105;
                        i20 = i106;
                        i21 = i102;
                        i23 = 0;
                        i8 = i8;
                    }
                    i5 = i28;
                    i29 = i95;
                    i30 = i100 + i100;
                    obj = objArr2[i30];
                    int i107 = i29;
                    if (obj instanceof Field) {
                        fieldB2 = (Field) obj;
                    } else {
                        fieldB2 = pc60.B(cls2, (String) obj);
                        objArr2[i30] = fieldB2;
                    }
                    int i108 = i5;
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldB2);
                    i31 = i30 + 1;
                    obj2 = objArr2[i31];
                    if (obj2 instanceof Field) {
                        fieldB3 = (Field) obj2;
                    } else {
                        fieldB3 = pc60.B(cls2, (String) obj2);
                        objArr2[i31] = fieldB3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldB3);
                    i24 = iObjectFieldOffset4;
                    i95 = i107;
                    i20 = i108;
                    i21 = i102;
                    i23 = 0;
                    i8 = i8;
                } else {
                    int i109 = i5 + 1;
                    Field fieldB4 = pc60.B(cls2, (String) objArr2[i5]);
                    int i110 = i5;
                    if (i93 == 9 || i93 == 17) {
                        int i111 = i82 / 3;
                        objArr[i111 + i111 + 1] = fieldB4.getType();
                    } else {
                        if (i93 == 27 || i93 == 49) {
                            i26 = i110 + 2;
                            int i112 = i82 / 3;
                            objArr[i112 + i112 + 1] = objArr2[i109];
                            i20 = i26;
                        } else if (i93 == 12 || i93 == 30 || i93 == 44) {
                            i8 = i8;
                            if (kg60VarD.a() == 1 || i95 != 0) {
                                i26 = i110 + 2;
                                int i113 = i82 / 3;
                                objArr[i113 + i113 + 1] = objArr2[i109];
                                i20 = i26;
                            } else {
                                i20 = i109;
                                i95 = 0;
                            }
                        } else if (i93 == 50) {
                            int i114 = i110 + 2;
                            i80++;
                            iArr[i80] = i82;
                            int i115 = i82 / 3;
                            int i116 = i115 + i115;
                            objArr[i116] = objArr2[i109];
                            if (i95 != 0) {
                                objArr[i116 + 1] = objArr2[i114];
                                i20 = i110 + 3;
                            } else {
                                i20 = i114;
                                i95 = 0;
                            }
                            i8 = i8;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i93 > 17) {
                            i21 = i19;
                            i22 = 0;
                        } else {
                            int i117 = i19 + 1;
                            int iCharAt13 = str.charAt(i19);
                            if (iCharAt13 >= 55296) {
                                int i118 = iCharAt13 & 8191;
                                int i119 = 13;
                                while (true) {
                                    i25 = i117 + 1;
                                    cCharAt9 = str.charAt(i117);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i118 |= (cCharAt9 & 8191) << i119;
                                    i119 += 13;
                                    i117 = i25;
                                }
                                iCharAt13 = i118 | (cCharAt9 << i119);
                            } else {
                                i25 = i117;
                            }
                            int i120 = (iCharAt13 / 32) + i75 + i75;
                            Object obj3 = objArr2[i120];
                            if (obj3 instanceof Field) {
                                fieldB = (Field) obj3;
                            } else {
                                fieldB = pc60.B(cls2, (String) obj3);
                                objArr2[i120] = fieldB;
                            }
                            i22 = iCharAt13 % 32;
                            int i121 = i25;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldB);
                            i21 = i121;
                        }
                        if (i93 >= 18 || i93 > 49) {
                            i23 = i22;
                            i24 = iObjectFieldOffset;
                        } else {
                            iArr[i79] = iObjectFieldOffset;
                            i23 = i22;
                            i24 = iObjectFieldOffset;
                            i79++;
                        }
                    }
                    i20 = i109;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldB4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i21 = i19;
                        i22 = 0;
                    } else {
                        i21 = i19;
                        i22 = 0;
                    }
                    if (i93 >= 18) {
                        i23 = i22;
                        i24 = iObjectFieldOffset;
                    } else {
                        i23 = i22;
                        i24 = iObjectFieldOffset;
                    }
                }
                int i122 = i82 + 1;
                iArr4[i82] = i94;
                int i123 = i82 + 2;
                String str2 = str;
                iArr4[i122] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i95 != 0 ? Level.ALL_INT : 0) | (i93 << 20) | i24;
                i82 += 3;
                iArr4[i123] = (i23 << 20) | iObjectFieldOffset2;
                i43 = i21;
                i5 = i20;
                i76 = i92;
                length = i84;
                str = str2;
                objArr3 = objArr;
                i8 = i8;
            }
            pc60Var = new pc60(iArr4, objArr3, i77, i8, kg60VarD.a, iArr, i6, i76, l060Var3, dwxVar2);
        }
        zg60 zg60Var2 = (zg60) concurrentHashMap.putIfAbsent(cls, pc60Var);
        return zg60Var2 != null ? zg60Var2 : pc60Var;
    }
}
