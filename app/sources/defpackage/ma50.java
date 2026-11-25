package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.internal.wearable.zzbn;
import com.mapbox.maps.MapView;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ma50 implements le50 {
    public static final int[] h = new int[0];
    public static final Unsafe i;
    public final int[] a;
    public final Object[] b;
    public final v140 c;
    public final int[] d;
    public final int e;
    public final y350 f;
    public final gm50 g;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 3));
        } catch (Throwable unused) {
            unsafe = null;
        }
        i = unsafe;
    }

    public ma50(int[] iArr, Object[] objArr, v140 v140Var, int[] iArr2, int i2, y350 y350Var, gm50 gm50Var, ao40 ao40Var) {
        this.a = iArr;
        this.b = objArr;
        this.d = iArr2;
        this.e = i2;
        this.f = y350Var;
        this.g = gm50Var;
        this.c = v140Var;
    }

    public static boolean o(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof mu40) {
            return ((mu40) obj).k();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x023b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0242  */
    /* JADX WARN: Code duplicated, block: B:128:0x0258  */
    /* JADX WARN: Code duplicated, block: B:129:0x025b  */
    public static ma50 q(ud50 ud50Var, y350 y350Var, gm50 gm50Var, ao40 ao40Var) {
        int i2;
        int iCharAt;
        int iCharAt2;
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        int i11;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        int i15;
        int i16;
        Object[] objArr;
        int i17;
        char c;
        int iObjectFieldOffset;
        int i18;
        int iObjectFieldOffset2;
        Field fieldW;
        int i19;
        char cCharAt7;
        int i20;
        int i21;
        int i22;
        int i23;
        Object obj;
        Field fieldW2;
        int i24;
        Object obj2;
        Field fieldW3;
        int i25;
        char cCharAt8;
        int i26;
        int i27;
        char cCharAt9;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        if (!(ud50Var instanceof ud50)) {
            rbc.f();
            return null;
        }
        int i30 = ud50Var.d;
        String str = ud50Var.b;
        int length = str.length();
        char c2 = 55296;
        if (str.charAt(0) >= 55296) {
            int i31 = 1;
            while (true) {
                i2 = i31 + 1;
                if (str.charAt(i31) < 55296) {
                    break;
                }
                i31 = i2;
            }
        } else {
            i2 = 1;
        }
        int i32 = i2 + 1;
        int iCharAt3 = str.charAt(i2);
        if (iCharAt3 >= 55296) {
            int i33 = iCharAt3 & 8191;
            int i34 = 13;
            while (true) {
                i29 = i32 + 1;
                cCharAt11 = str.charAt(i32);
                if (cCharAt11 < 55296) {
                    break;
                }
                i33 |= (cCharAt11 & 8191) << i34;
                i34 += 13;
                i32 = i29;
            }
            iCharAt3 = i33 | (cCharAt11 << i34);
            i32 = i29;
        }
        if (iCharAt3 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            i3 = 0;
            i5 = 0;
            iArr = h;
            i4 = 0;
        } else {
            int i35 = i32 + 1;
            int iCharAt4 = str.charAt(i32);
            if (iCharAt4 >= 55296) {
                int i36 = iCharAt4 & 8191;
                int i37 = 13;
                while (true) {
                    i13 = i35 + 1;
                    cCharAt6 = str.charAt(i35);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i36 |= (cCharAt6 & 8191) << i37;
                    i37 += 13;
                    i35 = i13;
                }
                iCharAt4 = i36 | (cCharAt6 << i37);
                i35 = i13;
            }
            int i38 = i35 + 1;
            int iCharAt5 = str.charAt(i35);
            if (iCharAt5 >= 55296) {
                int i39 = iCharAt5 & 8191;
                int i40 = 13;
                while (true) {
                    i12 = i38 + 1;
                    cCharAt5 = str.charAt(i38);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i39 |= (cCharAt5 & 8191) << i40;
                    i40 += 13;
                    i38 = i12;
                }
                iCharAt5 = i39 | (cCharAt5 << i40);
                i38 = i12;
            }
            int i41 = i38 + 1;
            if (str.charAt(i38) >= 55296) {
                while (true) {
                    i11 = i41 + 1;
                    if (str.charAt(i41) < 55296) {
                        break;
                    }
                    i41 = i11;
                }
                i41 = i11;
            }
            int i42 = i41 + 1;
            if (str.charAt(i41) >= 55296) {
                while (true) {
                    i10 = i42 + 1;
                    if (str.charAt(i42) < 55296) {
                        break;
                    }
                    i42 = i10;
                }
                i42 = i10;
            }
            int i43 = i42 + 1;
            iCharAt = str.charAt(i42);
            if (iCharAt >= 55296) {
                int i44 = iCharAt & 8191;
                int i45 = 13;
                while (true) {
                    i9 = i43 + 1;
                    cCharAt4 = str.charAt(i43);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt4 & 8191) << i45;
                    i45 += 13;
                    i43 = i9;
                }
                iCharAt = i44 | (cCharAt4 << i45);
                i43 = i9;
            }
            int i46 = i43 + 1;
            iCharAt2 = str.charAt(i43);
            if (iCharAt2 >= 55296) {
                int i47 = iCharAt2 & 8191;
                int i48 = 13;
                while (true) {
                    i8 = i46 + 1;
                    cCharAt3 = str.charAt(i46);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt3 & 8191) << i48;
                    i48 += 13;
                    i46 = i8;
                }
                iCharAt2 = i47 | (cCharAt3 << i48);
                i46 = i8;
            }
            int i49 = i46 + 1;
            int iCharAt6 = str.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i7 = i49 + 1;
                    cCharAt2 = str.charAt(i49);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt2 & 8191) << i51;
                    i51 += 13;
                    i49 = i7;
                }
                iCharAt6 = i50 | (cCharAt2 << i51);
                i49 = i7;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i6 = i52 + 1;
                    cCharAt = str.charAt(i52);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i53 |= (cCharAt & 8191) << i54;
                    i54 += 13;
                    i52 = i6;
                }
                iCharAt7 = i53 | (cCharAt << i54);
                i52 = i6;
            }
            int i55 = iCharAt7 + iCharAt2 + iCharAt6;
            i3 = iCharAt4 + iCharAt4 + iCharAt5;
            i4 = iCharAt4;
            i32 = i52;
            iArr = new int[i55];
            i5 = iCharAt7;
        }
        Object[] objArr2 = ud50Var.c;
        Class<?> cls = ud50Var.a.getClass();
        int i56 = iCharAt2 + i5;
        int i57 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr3 = new Object[i57];
        int i58 = i5;
        int i59 = 0;
        int i60 = 0;
        while (i32 < length) {
            int i61 = i32 + 1;
            int iCharAt8 = str.charAt(i32);
            if (iCharAt8 >= c2) {
                int i62 = iCharAt8 & 8191;
                int i63 = i61;
                int i64 = 13;
                while (true) {
                    i28 = i63 + 1;
                    cCharAt10 = str.charAt(i63);
                    if (cCharAt10 < c2) {
                        break;
                    }
                    i62 |= (cCharAt10 & 8191) << i64;
                    i64 += 13;
                    i63 = i28;
                }
                iCharAt8 = i62 | (cCharAt10 << i64);
                i14 = i28;
            } else {
                i14 = i61;
            }
            int i65 = i14 + 1;
            int iCharAt9 = str.charAt(i14);
            if (iCharAt9 >= c2) {
                int i66 = iCharAt9 & 8191;
                int i67 = i65;
                int i68 = 13;
                while (true) {
                    i27 = i67 + 1;
                    cCharAt9 = str.charAt(i67);
                    i15 = i30;
                    if (cCharAt9 < 55296) {
                        break;
                    }
                    i66 |= (cCharAt9 & 8191) << i68;
                    i68 += 13;
                    i67 = i27;
                    i30 = i15;
                }
                iCharAt9 = i66 | (cCharAt9 << i68);
                i16 = i27;
            } else {
                i15 = i30;
                i16 = i65;
            }
            if ((iCharAt9 & 1024) != 0) {
                iArr[i59] = i60;
                i59++;
            }
            int i69 = iCharAt9 & 255;
            int i70 = length;
            Unsafe unsafe = i;
            int i71 = iCharAt8;
            if (i69 >= 51) {
                int i72 = i16 + 1;
                int iCharAt10 = str.charAt(i16);
                if (iCharAt10 >= 55296) {
                    int i73 = iCharAt10 & 8191;
                    int i74 = i72;
                    int i75 = 13;
                    while (true) {
                        i25 = i74 + 1;
                        cCharAt8 = str.charAt(i74);
                        i26 = i73;
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i73 = i26 | ((cCharAt8 & 8191) << i75);
                        i75 += 13;
                        i74 = i25;
                    }
                    iCharAt10 = i26 | (cCharAt8 << i75);
                    i21 = i25;
                } else {
                    i21 = i72;
                }
                int i76 = iCharAt10;
                int i77 = i69 - 51;
                int i78 = i21;
                if (i77 == 9 || i77 == 17) {
                    int i79 = i60 / 3;
                    i22 = i3 + 1;
                    objArr3[i79 + i79 + 1] = objArr2[i3];
                } else {
                    if (i77 == 12 && ((i15 & 1) != 0 || (iCharAt9 & 2048) != 0)) {
                        int i80 = i60 / 3;
                        i22 = i3 + 1;
                        objArr3[i80 + i80 + 1] = objArr2[i3];
                    }
                    i23 = i76 + i76;
                    obj = objArr2[i23];
                    if (obj instanceof Field) {
                        fieldW2 = (Field) obj;
                    } else {
                        fieldW2 = w(cls, (String) obj);
                        objArr2[i23] = fieldW2;
                    }
                    objArr = objArr3;
                    i17 = i4;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldW2);
                    i24 = i23 + 1;
                    obj2 = objArr2[i24];
                    if (obj2 instanceof Field) {
                        fieldW3 = (Field) obj2;
                    } else {
                        fieldW3 = w(cls, (String) obj2);
                        objArr2[i24] = fieldW3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW3);
                    str = str;
                    i32 = i78;
                    i18 = 0;
                    c = 55296;
                }
                i3 = i22;
                i23 = i76 + i76;
                obj = objArr2[i23];
                if (obj instanceof Field) {
                    fieldW2 = (Field) obj;
                } else {
                    fieldW2 = w(cls, (String) obj);
                    objArr2[i23] = fieldW2;
                }
                objArr = objArr3;
                i17 = i4;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldW2);
                i24 = i23 + 1;
                obj2 = objArr2[i24];
                if (obj2 instanceof Field) {
                    fieldW3 = (Field) obj2;
                } else {
                    fieldW3 = w(cls, (String) obj2);
                    objArr2[i24] = fieldW3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW3);
                str = str;
                i32 = i78;
                i18 = 0;
                c = 55296;
            } else {
                objArr = objArr3;
                i17 = i4;
                i3++;
                Field fieldW4 = w(cls, (String) objArr2[i3]);
                if (i69 == 9 || i69 == 17) {
                    int i81 = i60 / 3;
                    objArr[i81 + i81 + 1] = fieldW4.getType();
                } else {
                    if (i69 == 27 || i69 == 49) {
                        int i82 = i60 / 3;
                        i20 = i3 + 2;
                        objArr[i82 + i82 + 1] = objArr2[i3];
                    } else if (i69 == 12 || i69 == 30 || i69 == 44) {
                        if ((i15 & 1) != 0 || (iCharAt9 & 2048) != 0) {
                            int i83 = i60 / 3;
                            i20 = i3 + 2;
                            objArr[i83 + i83 + 1] = objArr2[i3];
                        }
                    } else if (i69 == 50) {
                        int i84 = i58 + 1;
                        iArr[i58] = i60;
                        int i85 = i60 / 3;
                        int i86 = i3 + 2;
                        int i87 = i85 + i85;
                        objArr[i87] = objArr2[i3];
                        if ((iCharAt9 & 2048) != 0) {
                            i3 += 3;
                            objArr[i87 + 1] = objArr2[i86];
                            i58 = i84;
                        } else {
                            i58 = i84;
                            i3 = i86;
                        }
                    }
                    i3 = i20;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldW4);
                if ((iCharAt9 & 4096) == 0 || i69 > 17) {
                    c = 55296;
                    iObjectFieldOffset = 1048575;
                    i18 = 0;
                } else {
                    int i88 = i16 + 1;
                    int iCharAt11 = str.charAt(i16);
                    if (iCharAt11 >= 55296) {
                        int i89 = iCharAt11 & 8191;
                        int i90 = 13;
                        while (true) {
                            i19 = i88 + 1;
                            cCharAt7 = str.charAt(i88);
                            if (cCharAt7 < 55296) {
                                break;
                            }
                            i89 |= (cCharAt7 & 8191) << i90;
                            i90 += 13;
                            i88 = i19;
                        }
                        iCharAt11 = i89 | (cCharAt7 << i90);
                        i88 = i19;
                    }
                    int i91 = (iCharAt11 / 32) + i17 + i17;
                    Object obj3 = objArr2[i91];
                    int i92 = iCharAt11;
                    if (obj3 instanceof Field) {
                        fieldW = (Field) obj3;
                    } else {
                        fieldW = w(cls, (String) obj3);
                        objArr2[i91] = fieldW;
                    }
                    i18 = i92 % 32;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldW);
                    i16 = i88;
                    c = 55296;
                }
                if (i69 >= 18 && i69 <= 49) {
                    iArr[i56] = iObjectFieldOffset3;
                    i56++;
                }
                i32 = i16;
                iObjectFieldOffset2 = iObjectFieldOffset3;
            }
            int i93 = i60 + 1;
            iArr2[i60] = i71;
            int i94 = i60 + 2;
            iArr2[i93] = ((iCharAt9 & 512) != 0 ? 536870912 : 0) | ((iCharAt9 & 256) != 0 ? 268435456 : 0) | ((iCharAt9 & 2048) != 0 ? Level.ALL_INT : 0) | (i69 << 20) | iObjectFieldOffset2;
            i60 += 3;
            iArr2[i94] = (i18 << 20) | iObjectFieldOffset;
            length = i70;
            c2 = c;
            i30 = i15;
            str = str;
            i4 = i17;
            objArr3 = objArr;
        }
        return new ma50(iArr2, objArr3, ud50Var.a, iArr, i5, y350Var, gm50Var, ao40Var);
    }

    public static int r(long j, Object obj) {
        return ((Integer) xo50.g(j, obj)).intValue();
    }

    public static int s(int i2) {
        return (i2 >>> 20) & 255;
    }

    public static long u(long j, Object obj) {
        return ((Long) xo50.g(j, obj)).longValue();
    }

    public static Field w(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sbW = rr4.w("Field ", str, " for ", name, " not found. Known fields are ");
            sbW.append(string);
            throw new RuntimeException(sbW.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[SYNTHETIC] */
    @Override // defpackage.le50
    public final void a(Object obj) {
        if (o(obj)) {
            if (obj instanceof mu40) {
                mu40 mu40Var = (mu40) obj;
                mu40Var.j();
                mu40Var.zza = 0;
                mu40Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iT = t(i2);
                int i3 = 1048575 & iT;
                int iS = s(iT);
                long j = i3;
                Unsafe unsafe = i;
                if (iS != 9) {
                    if (iS != 60 && iS != 68) {
                        switch (iS) {
                            case 17:
                                if (m(i2, obj)) {
                                    v(i2).a(unsafe.getObject(obj, j));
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
                                this.f.a(j, obj);
                                break;
                            case 50:
                                if (unsafe.getObject(obj, j) != null) {
                                    rbc.f();
                                    return;
                                }
                                break;
                                break;
                        }
                    } else if (p(iArr[i2], i2, obj)) {
                        v(i2).a(unsafe.getObject(obj, j));
                    }
                } else if (m(i2, obj)) {
                    v(i2).a(unsafe.getObject(obj, j));
                }
            }
            this.g.getClass();
            ul50 ul50Var = ((mu40) obj).zzc;
            if (ul50Var.e) {
                ul50Var.e = false;
            }
        }
    }

    @Override // defpackage.le50
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!o(obj)) {
            k530.l("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                xf50.p(this.g, obj, obj2);
                return;
            }
            int iT = t(i2);
            int i3 = iArr[i2];
            long j = iT & 1048575;
            switch (s(iT)) {
                case 0:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        dd10 dd10Var = xo50.c;
                        dd10Var.x(obj3, j, dd10Var.l(j, obj2));
                        k(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        dd10 dd10Var2 = xo50.c;
                        dd10Var2.A(obj3, j, dd10Var2.r(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.c.a.putLong(obj3, j, xo50.f(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.c.a.putLong(obj3, j, xo50.f(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.c.a.putLong(obj3, j, xo50.f(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        dd10 dd10Var3 = xo50.c;
                        dd10Var3.t(obj3, j, dd10Var3.C(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.i(obj3, j, xo50.g(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    i(i2, obj3, obj2);
                    continue;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.i(obj3, j, xo50.g(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.c.a.putLong(obj3, j, xo50.f(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (m(i2, obj2)) {
                        xo50.h(obj3, j, xo50.e(j, obj2));
                        k(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (m(i2, obj2)) {
                        obj3 = obj;
                        xo50.c.a.putLong(obj3, j, xo50.f(j, obj2));
                        k(i2, obj3);
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 17:
                    i(i2, obj, obj2);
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
                    this.f.b(obj, j, obj2);
                    break;
                case 50:
                    Class cls = xf50.a;
                    Object objG = xo50.g(j, obj);
                    Object objG2 = xo50.g(j, obj2);
                    if (objG == null) {
                        throw jwo.i(objG2);
                    }
                    rbc.f();
                    return;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case SyslogConstants.LOG_NEWS /* 56 */:
                case 57:
                case 58:
                case 59:
                    if (p(i3, i2, obj2)) {
                        xo50.i(obj, j, xo50.g(j, obj2));
                        xo50.h(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    j(i2, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (p(i3, i2, obj2)) {
                        xo50.i(obj, j, xo50.g(j, obj2));
                        xo50.h(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    j(i2, obj, obj2);
                    break;
            }
            obj3 = obj;
            i2 += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.le50
    public final mu40 c() {
        return (mu40) ((mu40) this.c).c(4, null);
    }

    @Override // defpackage.le50
    public final boolean d(Object obj) {
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.e) {
            int i7 = this.d[i5];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iT = t(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = i.getInt(obj, i10);
                }
                i3 = i4;
                i2 = i10;
            } else {
                int i12 = i4;
                i2 = i6;
                i3 = i12;
            }
            if ((268435456 & iT) == 0 || n(obj, i7, i2, i3, i11)) {
                int iS = s(iT);
                if (iS != 9 && iS != 17) {
                    if (iS != 27) {
                        if (iS == 60 || iS == 68) {
                            if (!p(i8, i7, obj) || v(i7).d(xo50.g(iT & 1048575, obj))) {
                            }
                        } else if (iS != 49) {
                            if (iS == 50) {
                                xo50.g(iT & 1048575, obj).getClass();
                                rbc.f();
                                return false;
                            }
                        }
                        i5++;
                        i6 = i2;
                        i4 = i3;
                    }
                    List list = (List) xo50.g(iT & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        le50 le50VarV = v(i7);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (le50VarV.d(list.get(i13))) {
                            }
                        }
                    }
                    i5++;
                    i6 = i2;
                    i4 = i3;
                } else if (!n(obj, i7, i2, i3, i11) || v(i7).d(xo50.g(iT & 1048575, obj))) {
                    i5++;
                    i6 = i2;
                    i4 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x0376  */
    /* JADX WARN: Code duplicated, block: B:228:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:231:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    @Override // defpackage.le50
    public final int e(v140 v140Var) {
        int i2;
        int i3;
        int iP;
        int i4;
        int iM;
        int i5;
        int iK;
        int iO;
        int i6;
        int iA;
        int iO2;
        int iA2;
        int iO3;
        int i7;
        int iO4;
        int size;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int i8;
        int i9;
        int i10;
        int iP2;
        int i11;
        int iM2;
        int i12;
        int iK2;
        int iO10;
        int i13;
        ma50 ma50Var = this;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int iA3 = 0;
        while (true) {
            int[] iArr = ma50Var.a;
            if (i16 >= iArr.length) {
                ma50Var.g.getClass();
                return ((mu40) v140Var).zzc.a() + iA3;
            }
            int iT = ma50Var.t(i16);
            int iS = s(iT);
            int i18 = iArr[i16];
            int i19 = iArr[i16 + 2];
            int i20 = i19 & i14;
            Unsafe unsafe = i;
            if (iS <= 17) {
                if (i20 != i15) {
                    i17 = i20 == i14 ? 0 : unsafe.getInt(v140Var, i20);
                    i15 = i20;
                }
                i2 = 1 << (i19 >>> 20);
            } else {
                i2 = 0;
            }
            int i21 = iT & i14;
            if (iS >= gr40.zzJ.zza()) {
                gr40.zzW.zza();
            }
            long j = i21;
            int iO11 = 4;
            switch (iS) {
                case 0:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 1:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 4, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 2:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        i3 = i18 << 3;
                        iP = qh40.p(unsafe.getLong(v140Var, j));
                        iA3 = n830.a(i3, iP, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 3:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        i3 = i18 << 3;
                        iP = qh40.p(unsafe.getLong(v140Var, j));
                        iA3 = n830.a(i3, iP, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 4:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        i4 = i18 << 3;
                        iM = qh40.m(unsafe.getInt(v140Var, j));
                        iA3 = n830.a(i4, iM, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 5:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 6:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 4, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 7:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 1, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 8:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        Object object = unsafe.getObject(v140Var, j);
                        if (object instanceof re40) {
                            i5 = i18 << 3;
                            Logger logger = qh40.e;
                            iK = ((re40) object).k();
                            iO = qh40.o(iK);
                            iA3 = n830.a(i5, iO + iK, iA3);
                        } else {
                            i4 = i18 << 3;
                            iM = qh40.n((String) object);
                            iA3 = n830.a(i4, iM, iA3);
                        }
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 9:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        Object object2 = unsafe.getObject(v140Var, j);
                        le50 le50VarV = ma50Var.v(i16);
                        Class cls = xf50.a;
                        i6 = i18 << 3;
                        Logger logger2 = qh40.e;
                        iA = ((v140) object2).a(le50VarV);
                        iO2 = qh40.o(iA);
                        iA3 = n830.a(i6, iO2 + iA, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 10:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        re40 re40Var = (re40) unsafe.getObject(v140Var, j);
                        i5 = i18 << 3;
                        Logger logger3 = qh40.e;
                        iK = re40Var.k();
                        iO = qh40.o(iK);
                        iA3 = n830.a(i5, iO + iK, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 11:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        i4 = i18 << 3;
                        iM = qh40.o(unsafe.getInt(v140Var, j));
                        iA3 = n830.a(i4, iM, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 12:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        i4 = i18 << 3;
                        iM = qh40.m(unsafe.getInt(v140Var, j));
                        iA3 = n830.a(i4, iM, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 13:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 4, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 14:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 15:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        int i22 = unsafe.getInt(v140Var, j);
                        iP = qh40.o(i18 << 3);
                        i3 = (i22 >> 31) ^ (i22 + i22);
                        iA3 = n830.a(i3, iP, iA3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 16:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        long j2 = unsafe.getLong(v140Var, j);
                        iA3 += qh40.p((j2 >> 63) ^ (j2 + j2)) + qh40.o(i18 << 3);
                    }
                    ma50Var = this;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 17:
                    if (ma50Var.n(v140Var, i16, i15, i17, i2)) {
                        v140 v140Var2 = (v140) unsafe.getObject(v140Var, j);
                        le50 le50VarV2 = ma50Var.v(i16);
                        Logger logger4 = qh40.e;
                        iA2 = v140Var2.a(le50VarV2);
                        iO3 = qh40.o(i18 << 3);
                        i8 = iO3 + iO3;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 18:
                    i7 = xf50.i(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 19:
                    i7 = xf50.h(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(v140Var, j);
                    Class cls2 = xf50.a;
                    if (list.size() == 0) {
                        iO4 = 0;
                    } else {
                        iO4 = (qh40.o(i18 << 3) * list.size()) + xf50.k(list);
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(v140Var, j);
                    Class cls3 = xf50.a;
                    size = list2.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.o(list2);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(v140Var, j);
                    Class cls4 = xf50.a;
                    size = list3.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.j(list3);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 23:
                    i7 = xf50.i(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 24:
                    i7 = xf50.h(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(v140Var, j);
                    Class cls5 = xf50.a;
                    int size2 = list4.size();
                    iA3 += size2 == 0 ? 0 : (qh40.o(i18 << 3) + 1) * size2;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(v140Var, j);
                    Class cls6 = xf50.a;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iO4 = 0;
                    } else {
                        boolean z = list5 instanceof k150;
                        iO4 = qh40.o(i18 << 3) * size3;
                        if (z) {
                            k150 k150Var = (k150) list5;
                            for (int i23 = 0; i23 < size3; i23++) {
                                Object objG = k150Var.g(i23);
                                if (objG instanceof re40) {
                                    int iK3 = ((re40) objG).k();
                                    iO4 = n830.a(iK3, iK3, iO4);
                                } else {
                                    iO4 = qh40.n((String) objG) + iO4;
                                }
                            }
                        } else {
                            for (int i24 = 0; i24 < size3; i24++) {
                                Object obj = list5.get(i24);
                                if (obj instanceof re40) {
                                    int iK4 = ((re40) obj).k();
                                    iO4 = n830.a(iK4, iK4, iO4);
                                } else {
                                    iO4 = qh40.n((String) obj) + iO4;
                                }
                            }
                        }
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(v140Var, j);
                    le50 le50VarV3 = ma50Var.v(i16);
                    Class cls7 = xf50.a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iO7 = 0;
                    } else {
                        iO7 = qh40.o(i18 << 3) * size4;
                        for (int i25 = 0; i25 < size4; i25++) {
                            int iA4 = ((v140) list6.get(i25)).a(le50VarV3);
                            iO7 = n830.a(iA4, iA4, iO7);
                        }
                    }
                    iA3 += iO7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(v140Var, j);
                    Class cls8 = xf50.a;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iO4 = 0;
                    } else {
                        iO4 = qh40.o(i18 << 3) * size5;
                        for (int i26 = 0; i26 < list7.size(); i26++) {
                            int iK5 = ((re40) list7.get(i26)).k();
                            iO4 = n830.a(iK5, iK5, iO4);
                        }
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(v140Var, j);
                    Class cls9 = xf50.a;
                    size = list8.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.n(list8);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(v140Var, j);
                    Class cls10 = xf50.a;
                    size = list9.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.g(list9);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    i7 = xf50.h(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 32:
                    i7 = xf50.i(i18, (List) unsafe.getObject(v140Var, j));
                    iA3 += i7;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list10 = (List) unsafe.getObject(v140Var, j);
                    Class cls11 = xf50.a;
                    size = list10.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.l(list10);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(v140Var, j);
                    Class cls12 = xf50.a;
                    size = list11.size();
                    if (size == 0) {
                        iO4 = 0;
                    } else {
                        iO5 = xf50.m(list11);
                        iO6 = qh40.o(i18 << 3);
                        iO4 = (iO6 * size) + iO5;
                    }
                    iA3 += iO4;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(v140Var, j);
                    Class cls13 = xf50.a;
                    iA2 = list12.size() * 8;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(v140Var, j);
                    Class cls14 = xf50.a;
                    iA2 = list13.size() * 4;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    iA2 = xf50.k((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    iA2 = xf50.o((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    iA2 = xf50.j((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(v140Var, j);
                    Class cls15 = xf50.a;
                    iA2 = list14.size() * 8;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(v140Var, j);
                    Class cls16 = xf50.a;
                    iA2 = list15.size() * 4;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(v140Var, j);
                    Class cls17 = xf50.a;
                    iA2 = list16.size();
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    iA2 = xf50.n((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 44:
                    iA2 = xf50.g((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(v140Var, j);
                    Class cls18 = xf50.a;
                    iA2 = list17.size() * 4;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(v140Var, j);
                    Class cls19 = xf50.a;
                    iA2 = list18.size() * 8;
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 47:
                    iA2 = xf50.l((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 48:
                    iA2 = xf50.m((List) unsafe.getObject(v140Var, j));
                    if (iA2 > 0) {
                        iO8 = qh40.o(iA2);
                        iO9 = qh40.o(i18 << 3);
                        i8 = iO9 + iO8;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(v140Var, j);
                    le50 le50VarV4 = ma50Var.v(i16);
                    Class cls20 = xf50.a;
                    int size6 = list19.size();
                    if (size6 == 0) {
                        i9 = 0;
                    } else {
                        i9 = 0;
                        for (int i27 = 0; i27 < size6; i27++) {
                            v140 v140Var3 = (v140) list19.get(i27);
                            Logger logger5 = qh40.e;
                            int iA5 = v140Var3.a(le50VarV4);
                            int iO12 = qh40.o(i18 << 3);
                            i9 += iO12 + iO12 + iA5;
                        }
                    }
                    iA3 += i9;
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(v140Var, j);
                    int i28 = i16 / 3;
                    Object obj2 = ma50Var.b[i28 + i28];
                    if (object3 == null) {
                        throw jwo.i(obj2);
                    }
                    rbc.f();
                    return 0;
                case 51:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 52:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i13 = i18 << 3;
                        iA3 = n830.a(i13, iO11, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 53:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i10 = i18 << 3;
                        iP2 = qh40.p(u(j, v140Var));
                        iA3 = n830.a(i10, iP2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 54:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i10 = i18 << 3;
                        iP2 = qh40.p(u(j, v140Var));
                        iA3 = n830.a(i10, iP2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 55:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i11 = i18 << 3;
                        iM2 = qh40.m(r(j, v140Var));
                        iA3 = n830.a(i11, iM2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 57:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i13 = i18 << 3;
                        iA3 = n830.a(i13, iO11, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 58:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        iA3 = n830.a(i18 << 3, 1, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 59:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        Object object4 = unsafe.getObject(v140Var, j);
                        if (object4 instanceof re40) {
                            i12 = i18 << 3;
                            Logger logger6 = qh40.e;
                            iK2 = ((re40) object4).k();
                            iO10 = qh40.o(iK2);
                            iA3 = n830.a(i12, iO10 + iK2, iA3);
                        } else {
                            i11 = i18 << 3;
                            iM2 = qh40.n((String) object4);
                            iA3 = n830.a(i11, iM2, iA3);
                        }
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        Object object5 = unsafe.getObject(v140Var, j);
                        le50 le50VarV5 = ma50Var.v(i16);
                        Class cls21 = xf50.a;
                        i6 = i18 << 3;
                        Logger logger7 = qh40.e;
                        iA = ((v140) object5).a(le50VarV5);
                        iO2 = qh40.o(iA);
                        iA3 = n830.a(i6, iO2 + iA, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 61:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        re40 re40Var2 = (re40) unsafe.getObject(v140Var, j);
                        i12 = i18 << 3;
                        Logger logger8 = qh40.e;
                        iK2 = re40Var2.k();
                        iO10 = qh40.o(iK2);
                        iA3 = n830.a(i12, iO10 + iK2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 62:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i11 = i18 << 3;
                        iM2 = qh40.o(r(j, v140Var));
                        iA3 = n830.a(i11, iM2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 63:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i11 = i18 << 3;
                        iM2 = qh40.m(r(j, v140Var));
                        iA3 = n830.a(i11, iM2, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 64:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        i13 = i18 << 3;
                        iA3 = n830.a(i13, iO11, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 65:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        iA3 = n830.a(i18 << 3, 8, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 66:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        int iR = r(j, v140Var);
                        iO11 = qh40.o(i18 << 3);
                        i13 = (iR >> 31) ^ (iR + iR);
                        iA3 = n830.a(i13, iO11, iA3);
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 67:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        long jU = u(j, v140Var);
                        i7 = qh40.p((jU >> 63) ^ (jU + jU)) + qh40.o(i18 << 3);
                        iA3 += i7;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                case 68:
                    if (ma50Var.p(i18, i16, v140Var)) {
                        v140 v140Var4 = (v140) unsafe.getObject(v140Var, j);
                        le50 le50VarV6 = ma50Var.v(i16);
                        Logger logger9 = qh40.e;
                        iA2 = v140Var4.a(le50VarV6);
                        iO3 = qh40.o(i18 << 3);
                        i8 = iO3 + iO3;
                        iA3 += i8 + iA2;
                    }
                    i16 += 3;
                    i14 = 1048575;
                    break;
                default:
                    i16 += 3;
                    i14 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.le50
    public final void f(Object obj, w030 w030Var) throws zzbn {
        int i2;
        boolean z;
        ma50 ma50Var = this;
        int[] iArr = ma50Var.a;
        int length = iArr.length;
        int i3 = 1048575;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iT = ma50Var.t(i5);
            int i6 = iArr[i5];
            int iS = s(iT);
            Unsafe unsafe = i;
            if (iS <= 17) {
                int i7 = iArr[i5 + 2];
                int i8 = i7 & 1048575;
                if (i8 != i3) {
                    i4 = i8 == 1048575 ? 0 : unsafe.getInt(obj, i8);
                    i3 = i8;
                }
                i2 = 1 << (i7 >>> 20);
            } else {
                i2 = 0;
            }
            long j = iT & 1048575;
            switch (iS) {
                case 0:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).f(i6, Double.doubleToRawLongBits(xo50.c.l(j, obj)));
                    }
                    break;
                case 1:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).d(i6, Float.floatToRawIntBits(xo50.c.r(j, obj)));
                    }
                    ma50Var = this;
                    break;
                case 2:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).k(i6, unsafe.getLong(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 3:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).k(i6, unsafe.getLong(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 4:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        int i9 = unsafe.getInt(obj, j);
                        qh40 qh40Var = (qh40) w030Var.c;
                        qh40Var.j(i6 << 3);
                        if (i9 >= 0) {
                            qh40Var.j(i9);
                        } else {
                            qh40Var.l(i9);
                        }
                    }
                    ma50Var = this;
                    break;
                case 5:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).f(i6, unsafe.getLong(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 6:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).d(i6, unsafe.getInt(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 7:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        boolean zC = xo50.c.C(j, obj);
                        qh40 qh40Var2 = (qh40) w030Var.c;
                        qh40Var2.j(i6 << 3);
                        qh40Var2.a(zC ? (byte) 1 : (byte) 0);
                    }
                    ma50Var = this;
                    break;
                case 8:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((qh40) w030Var.c).h(i6, (String) object);
                        } else {
                            ((qh40) w030Var.c).c(i6, (re40) object);
                        }
                    }
                    ma50Var = this;
                    break;
                case 9:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        w030Var.A(i6, unsafe.getObject(obj, j), ma50Var.v(i5));
                    }
                    break;
                case 10:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).c(i6, (re40) unsafe.getObject(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 11:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        int i10 = unsafe.getInt(obj, j);
                        qh40 qh40Var3 = (qh40) w030Var.c;
                        qh40Var3.j(i6 << 3);
                        qh40Var3.j(i10);
                    }
                    ma50Var = this;
                    break;
                case 12:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        int i11 = unsafe.getInt(obj, j);
                        qh40 qh40Var4 = (qh40) w030Var.c;
                        qh40Var4.j(i6 << 3);
                        if (i11 >= 0) {
                            qh40Var4.j(i11);
                        } else {
                            qh40Var4.l(i11);
                        }
                    }
                    ma50Var = this;
                    break;
                case 13:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).d(i6, unsafe.getInt(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 14:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        ((qh40) w030Var.c).f(i6, unsafe.getLong(obj, j));
                    }
                    ma50Var = this;
                    break;
                case 15:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        int i12 = unsafe.getInt(obj, j);
                        qh40 qh40Var5 = (qh40) w030Var.c;
                        qh40Var5.j(i6 << 3);
                        qh40Var5.j((i12 >> 31) ^ (i12 + i12));
                    }
                    ma50Var = this;
                    break;
                case 16:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((qh40) w030Var.c).k(i6, (j2 + j2) ^ (j2 >> 63));
                    }
                    ma50Var = this;
                    break;
                case 17:
                    if (ma50Var.n(obj, i5, i3, i4, i2)) {
                        w030Var.y(i6, unsafe.getObject(obj, j), ma50Var.v(i5));
                    }
                    break;
                case 18:
                    xf50.r(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 19:
                    xf50.v(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 20:
                    xf50.x(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 21:
                    xf50.e(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 22:
                    xf50.w(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 23:
                    xf50.u(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 24:
                    xf50.t(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    xf50.q(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    int i13 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = xf50.a;
                    if (list != null && !list.isEmpty()) {
                        qh40 qh40Var6 = (qh40) w030Var.c;
                        if (list instanceof k150) {
                            k150 k150Var = (k150) list;
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                Object objG = k150Var.g(i14);
                                if (objG instanceof String) {
                                    qh40Var6.h(i13, (String) objG);
                                } else {
                                    qh40Var6.c(i13, (re40) objG);
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < list.size(); i15++) {
                                qh40Var6.h(i13, (String) list.get(i15));
                            }
                        }
                    }
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    int i16 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    le50 le50VarV = ma50Var.v(i5);
                    Class cls2 = xf50.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i17 = 0; i17 < list2.size(); i17++) {
                            w030Var.A(i16, list2.get(i17), le50VarV);
                        }
                    }
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    int i18 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = xf50.a;
                    if (list3 != null && !list3.isEmpty()) {
                        w030Var.getClass();
                        for (int i19 = 0; i19 < list3.size(); i19++) {
                            ((qh40) w030Var.c).c(i18, (re40) list3.get(i19));
                        }
                    }
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    z = false;
                    xf50.d(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 30:
                    z = false;
                    xf50.s(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    z = false;
                    xf50.y(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 32:
                    z = false;
                    xf50.a(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    z = false;
                    xf50.b(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    z = false;
                    xf50.c(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    xf50.r(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    xf50.v(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    xf50.x(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    xf50.e(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    xf50.w(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 40:
                    xf50.u(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 41:
                    xf50.t(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    xf50.q(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    xf50.d(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 44:
                    xf50.s(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 45:
                    xf50.y(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 46:
                    xf50.a(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 47:
                    xf50.b(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 48:
                    xf50.c(iArr[i5], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 49:
                    int i20 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    le50 le50VarV2 = ma50Var.v(i5);
                    Class cls4 = xf50.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i21 = 0; i21 < list4.size(); i21++) {
                            w030Var.y(i20, list4.get(i21), le50VarV2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        int i22 = i5 / 3;
                        throw jwo.i(ma50Var.b[i22 + i22]);
                    }
                    break;
                case 51:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).f(i6, Double.doubleToRawLongBits(((Double) xo50.g(j, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).d(i6, Float.floatToRawIntBits(((Float) xo50.g(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).k(i6, u(j, obj));
                    }
                    break;
                case 54:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).k(i6, u(j, obj));
                    }
                    break;
                case 55:
                    if (ma50Var.p(i6, i5, obj)) {
                        int iR = r(j, obj);
                        qh40 qh40Var7 = (qh40) w030Var.c;
                        qh40Var7.j(i6 << 3);
                        if (iR >= 0) {
                            qh40Var7.j(iR);
                        } else {
                            qh40Var7.l(iR);
                        }
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).f(i6, u(j, obj));
                    }
                    break;
                case 57:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).d(i6, r(j, obj));
                    }
                    break;
                case 58:
                    if (ma50Var.p(i6, i5, obj)) {
                        boolean zBooleanValue = ((Boolean) xo50.g(j, obj)).booleanValue();
                        qh40 qh40Var8 = (qh40) w030Var.c;
                        qh40Var8.j(i6 << 3);
                        qh40Var8.a(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    break;
                case 59:
                    if (ma50Var.p(i6, i5, obj)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof String) {
                            ((qh40) w030Var.c).h(i6, (String) object2);
                        } else {
                            ((qh40) w030Var.c).c(i6, (re40) object2);
                        }
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (ma50Var.p(i6, i5, obj)) {
                        w030Var.A(i6, unsafe.getObject(obj, j), ma50Var.v(i5));
                    }
                    break;
                case 61:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).c(i6, (re40) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (ma50Var.p(i6, i5, obj)) {
                        int iR2 = r(j, obj);
                        qh40 qh40Var9 = (qh40) w030Var.c;
                        qh40Var9.j(i6 << 3);
                        qh40Var9.j(iR2);
                    }
                    break;
                case 63:
                    if (ma50Var.p(i6, i5, obj)) {
                        int iR3 = r(j, obj);
                        qh40 qh40Var10 = (qh40) w030Var.c;
                        qh40Var10.j(i6 << 3);
                        if (iR3 >= 0) {
                            qh40Var10.j(iR3);
                        } else {
                            qh40Var10.l(iR3);
                        }
                    }
                    break;
                case 64:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).d(i6, r(j, obj));
                    }
                    break;
                case 65:
                    if (ma50Var.p(i6, i5, obj)) {
                        ((qh40) w030Var.c).f(i6, u(j, obj));
                    }
                    break;
                case 66:
                    if (ma50Var.p(i6, i5, obj)) {
                        int iR4 = r(j, obj);
                        qh40 qh40Var11 = (qh40) w030Var.c;
                        qh40Var11.j(i6 << 3);
                        qh40Var11.j((iR4 >> 31) ^ (iR4 + iR4));
                    }
                    break;
                case 67:
                    if (ma50Var.p(i6, i5, obj)) {
                        long jU = u(j, obj);
                        ((qh40) w030Var.c).k(i6, (jU >> 63) ^ (jU + jU));
                    }
                    break;
                case 68:
                    if (ma50Var.p(i6, i5, obj)) {
                        w030Var.y(i6, unsafe.getObject(obj, j), ma50Var.v(i5));
                    }
                    break;
                default:
                    break;
            }
        }
        ma50Var.g.getClass();
        ((mu40) obj).zzc.b(w030Var);
    }

    @Override // defpackage.le50
    public final boolean g(mu40 mu40Var, mu40 mu40Var2) {
        boolean zF;
        int[] iArr = this.a;
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2 += 3) {
            int iT = t(i2);
            long j = iT & 1048575;
            switch (s(iT)) {
                case 0:
                    if (l(mu40Var, mu40Var2, i2)) {
                        dd10 dd10Var = xo50.c;
                        if (Double.doubleToLongBits(dd10Var.l(j, mu40Var)) == Double.doubleToLongBits(dd10Var.l(j, mu40Var2))) {
                            continue;
                            break;
                        }
                    }
                case 1:
                    if (l(mu40Var, mu40Var2, i2)) {
                        dd10 dd10Var2 = xo50.c;
                        if (Float.floatToIntBits(dd10Var2.r(j, mu40Var)) == Float.floatToIntBits(dd10Var2.r(j, mu40Var2))) {
                            continue;
                            break;
                        }
                    }
                case 2:
                    if (l(mu40Var, mu40Var2, i2) && xo50.f(j, mu40Var) == xo50.f(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 3:
                    if (l(mu40Var, mu40Var2, i2) && xo50.f(j, mu40Var) == xo50.f(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 4:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 5:
                    if (l(mu40Var, mu40Var2, i2) && xo50.f(j, mu40Var) == xo50.f(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 6:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 7:
                    if (l(mu40Var, mu40Var2, i2)) {
                        dd10 dd10Var3 = xo50.c;
                        if (dd10Var3.C(j, mu40Var) == dd10Var3.C(j, mu40Var2)) {
                            continue;
                            break;
                        }
                    }
                case 8:
                    if (l(mu40Var, mu40Var2, i2) && xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2))) {
                        continue;
                        break;
                    }
                    break;
                case 9:
                    if (l(mu40Var, mu40Var2, i2) && xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2))) {
                        continue;
                        break;
                    }
                    break;
                case 10:
                    if (l(mu40Var, mu40Var2, i2) && xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2))) {
                        continue;
                        break;
                    }
                    break;
                case 11:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 12:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 13:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 14:
                    if (l(mu40Var, mu40Var2, i2) && xo50.f(j, mu40Var) == xo50.f(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 15:
                    if (l(mu40Var, mu40Var2, i2) && xo50.e(j, mu40Var) == xo50.e(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 16:
                    if (l(mu40Var, mu40Var2, i2) && xo50.f(j, mu40Var) == xo50.f(j, mu40Var2)) {
                        continue;
                        break;
                    }
                    break;
                case 17:
                    if (l(mu40Var, mu40Var2, i2) && xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2))) {
                        continue;
                        break;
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
                    zF = xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2));
                    break;
                case 50:
                    zF = xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2));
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
                    long j2 = iArr[i2 + 2] & 1048575;
                    if (xo50.e(j2, mu40Var) == xo50.e(j2, mu40Var2) && xf50.f(xo50.g(j, mu40Var), xo50.g(j, mu40Var2))) {
                        continue;
                        break;
                    }
                    break;
                default:
                    continue;
                    break;
            }
            if (zF) {
            }
        }
        this.g.getClass();
        return mu40Var.zzc.equals(mu40Var2.zzc);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00db A[PHI: r3
  0x00db: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:84:0x01e8, B:42:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.le50
    public final int h(mu40 mu40Var) {
        int i2;
        long jDoubleToLongBits;
        int i3;
        int iFloatToIntBits;
        int i4;
        int[] iArr = this.a;
        int length = iArr.length;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6 += 3) {
            int iT = t(i6);
            int i7 = iArr[i6];
            long j = 1048575 & iT;
            int i8 = 1237;
            int iHashCode = 37;
            switch (s(iT)) {
                case 0:
                    i2 = i5 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(xo50.c.l(j, mu40Var));
                    Charset charset = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i3 = i5 * 53;
                    iFloatToIntBits = Float.floatToIntBits(xo50.c.r(j, mu40Var));
                    i5 = iFloatToIntBits + i3;
                    break;
                case 2:
                    i2 = i5 * 53;
                    jDoubleToLongBits = xo50.f(j, mu40Var);
                    Charset charset2 = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i2 = i5 * 53;
                    jDoubleToLongBits = xo50.f(j, mu40Var);
                    Charset charset3 = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 5:
                    i2 = i5 * 53;
                    jDoubleToLongBits = xo50.f(j, mu40Var);
                    Charset charset4 = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 7:
                    i4 = i5 * 53;
                    boolean zC = xo50.c.C(j, mu40Var);
                    Charset charset5 = ly40.a;
                    if (zC) {
                        i8 = 1231;
                    }
                    i5 = i8 + i4;
                    break;
                case 8:
                    i3 = i5 * 53;
                    iFloatToIntBits = ((String) xo50.g(j, mu40Var)).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 9:
                    Object objG = xo50.g(j, mu40Var);
                    if (objG != null) {
                        iHashCode = objG.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
                    break;
                case 10:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 11:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 12:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 13:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 14:
                    i2 = i5 * 53;
                    jDoubleToLongBits = xo50.f(j, mu40Var);
                    Charset charset6 = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.e(j, mu40Var);
                    i5 = iFloatToIntBits + i3;
                    break;
                case 16:
                    i2 = i5 * 53;
                    jDoubleToLongBits = xo50.f(j, mu40Var);
                    Charset charset7 = ly40.a;
                    i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    Object objG2 = xo50.g(j, mu40Var);
                    if (objG2 != null) {
                        iHashCode = objG2.hashCode();
                    }
                    i5 = (i5 * 53) + iHashCode;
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
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 50:
                    i3 = i5 * 53;
                    iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                    i5 = iFloatToIntBits + i3;
                    break;
                case 51:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) xo50.g(j, mu40Var)).doubleValue());
                        Charset charset8 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) xo50.g(j, mu40Var)).floatValue());
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 53:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(j, mu40Var);
                        Charset charset9 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(j, mu40Var);
                        Charset charset10 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(j, mu40Var);
                        Charset charset11 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 58:
                    if (p(i7, i6, mu40Var)) {
                        i4 = i5 * 53;
                        boolean zBooleanValue = ((Boolean) xo50.g(j, mu40Var)).booleanValue();
                        Charset charset12 = ly40.a;
                        if (zBooleanValue) {
                            i8 = 1231;
                        }
                        i5 = i8 + i4;
                    }
                    break;
                case 59:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = ((String) xo50.g(j, mu40Var)).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 61:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 62:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 63:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 64:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 65:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(j, mu40Var);
                        Charset charset13 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = r(j, mu40Var);
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
                case 67:
                    if (p(i7, i6, mu40Var)) {
                        i2 = i5 * 53;
                        jDoubleToLongBits = u(j, mu40Var);
                        Charset charset14 = ly40.a;
                        i5 = i2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (p(i7, i6, mu40Var)) {
                        i3 = i5 * 53;
                        iFloatToIntBits = xo50.g(j, mu40Var).hashCode();
                        i5 = iFloatToIntBits + i3;
                    }
                    break;
            }
        }
        this.g.getClass();
        return mu40Var.zzc.hashCode() + (i5 * 53);
    }

    public final void i(int i2, Object obj, Object obj2) {
        if (m(i2, obj2)) {
            long jT = t(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, jT);
            if (object == null) {
                k530.f(coi.g("Source subfield ", this.a[i2], " is present but null: ", obj2.toString()));
                return;
            }
            le50 le50VarV = v(i2);
            if (!m(i2, obj)) {
                if (o(object)) {
                    mu40 mu40VarC = le50VarV.c();
                    le50VarV.b(mu40VarC, object);
                    unsafe.putObject(obj, jT, mu40VarC);
                } else {
                    unsafe.putObject(obj, jT, object);
                }
                k(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jT);
            if (!o(object2)) {
                mu40 mu40VarC2 = le50VarV.c();
                le50VarV.b(mu40VarC2, object2);
                unsafe.putObject(obj, jT, mu40VarC2);
                object2 = mu40VarC2;
            }
            le50VarV.b(object2, object);
        }
    }

    public final void j(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (p(i3, i2, obj2)) {
            long jT = t(i2) & 1048575;
            Unsafe unsafe = i;
            Object object = unsafe.getObject(obj2, jT);
            if (object == null) {
                k530.f(coi.g("Source subfield ", iArr[i2], " is present but null: ", obj2.toString()));
                return;
            }
            le50 le50VarV = v(i2);
            if (!p(i3, i2, obj)) {
                if (o(object)) {
                    mu40 mu40VarC = le50VarV.c();
                    le50VarV.b(mu40VarC, object);
                    unsafe.putObject(obj, jT, mu40VarC);
                } else {
                    unsafe.putObject(obj, jT, object);
                }
                xo50.h(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jT);
            if (!o(object2)) {
                mu40 mu40VarC2 = le50VarV.c();
                le50VarV.b(mu40VarC2, object2);
                unsafe.putObject(obj, jT, mu40VarC2);
                object2 = mu40VarC2;
            }
            le50VarV.b(object2, object);
        }
    }

    public final void k(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = 1048575 & i3;
        if (j == 1048575) {
            return;
        }
        xo50.h(obj, j, (1 << (i3 >>> 20)) | xo50.e(j, obj));
    }

    public final boolean l(mu40 mu40Var, mu40 mu40Var2, int i2) {
        return m(i2, mu40Var) == m(i2, mu40Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean m(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j = i3 & 1048575;
        if (j != 1048575) {
            if (((1 << (i3 >>> 20)) & xo50.e(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iT = t(i2);
        long j2 = iT & 1048575;
        switch (s(iT)) {
            case 0:
                if (Double.doubleToRawLongBits(xo50.c.l(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(xo50.c.r(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (xo50.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (xo50.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (xo50.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return xo50.c.C(j2, obj);
            case 8:
                Object objG = xo50.g(j2, obj);
                if (objG instanceof String) {
                    if (((String) objG).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objG instanceof re40)) {
                    qfu.e();
                    return false;
                }
                if (re40.c.equals(objG)) {
                    return false;
                }
                return true;
            case 9:
                if (xo50.g(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (re40.c.equals(xo50.g(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (xo50.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (xo50.e(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (xo50.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (xo50.g(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean n(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return m(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final boolean p(int i2, int i3, Object obj) {
        return xo50.e((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    public final int t(int i2) {
        return this.a[i2 + 1];
    }

    public final le50 v(int i2) {
        int i3 = i2 / 3;
        int i4 = i3 + i3;
        Object[] objArr = this.b;
        le50 le50Var = (le50) objArr[i4];
        if (le50Var != null) {
            return le50Var;
        }
        le50 le50VarA = yc50.c.a((Class) objArr[i4 + 1]);
        objArr[i4] = le50VarA;
        return le50VarA;
    }
}
