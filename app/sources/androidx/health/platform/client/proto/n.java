package androidx.health.platform.client.proto;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import defpackage.a730;
import defpackage.b6c;
import defpackage.c3;
import defpackage.coi;
import defpackage.ct10;
import defpackage.cwg;
import defpackage.cxp;
import defpackage.d6e;
import defpackage.db30;
import defpackage.dd10;
import defpackage.dg3;
import defpackage.e730;
import defpackage.el9;
import defpackage.fd10;
import defpackage.g5;
import defpackage.gzr;
import defpackage.i1f;
import defpackage.ic10;
import defpackage.iwu;
import defpackage.jzj;
import defpackage.k530;
import defpackage.kx50;
import defpackage.la20;
import defpackage.lnr;
import defpackage.ls4;
import defpackage.pnr;
import defpackage.psg;
import defpackage.qfu;
import defpackage.qij;
import defpackage.rbc;
import defpackage.rgi;
import defpackage.rr4;
import defpackage.sao;
import defpackage.t0n;
import defpackage.u1l;
import defpackage.v42;
import defpackage.vzj;
import defpackage.wr3;
import defpackage.wvc;
import defpackage.wvg;
import defpackage.xme;
import defpackage.ybd;
import defpackage.yzj;
import defpackage.ztg;
import defpackage.zvg;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n implements iwu {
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
    public final t0n j;
    public final rgi k;
    public final u l;
    public final yzj m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 1));
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public n(int[] iArr, Object[] objArr, int i, int i2, a aVar, boolean z, int[] iArr2, int i3, int i4, t0n t0nVar, rgi rgiVar, u uVar, b6c b6cVar, yzj yzjVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = z;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = t0nVar;
        this.k = rgiVar;
        this.l = uVar;
        this.e = aVar;
        this.m = yzjVar;
    }

    public static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbU = defpackage.u.u("Field ", str, " for ");
            sbU.append(cls.getName());
            sbU.append(" not found. Known fields are ");
            sbU.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbU.toString());
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static void M(int i, Object obj, kx50 kx50Var) throws CodedOutputStream$OutOfSpaceException {
        if (!(obj instanceof String)) {
            kx50Var.v(i, (wr3) obj);
            return;
        }
        ls4 ls4Var = (ls4) kx50Var.c;
        ls4Var.r(i, 2);
        ls4Var.q((String) obj);
    }

    public static void k(Object obj) {
        if (r(obj)) {
            return;
        }
        k530.l(rr4.j(obj, "Mutating immutable message: "));
    }

    public static int l(byte[] bArr, int i, int i2, a730 a730Var, Class cls, v42 v42Var) throws InvalidProtocolBufferException {
        switch (u1l.a[a730Var.ordinal()]) {
            case 1:
                int iH = psg.H(bArr, i, v42Var);
                v42Var.e = Boolean.valueOf(v42Var.d != 0);
                return iH;
            case 2:
                return psg.x(bArr, i, v42Var);
            case 3:
                v42Var.e = Double.valueOf(Double.longBitsToDouble(psg.z(i, bArr)));
                return i + 8;
            case 4:
            case 5:
                v42Var.e = Integer.valueOf(psg.y(i, bArr));
                return i + 4;
            case 6:
            case 7:
                v42Var.e = Long.valueOf(psg.z(i, bArr));
                return i + 8;
            case 8:
                v42Var.e = Float.valueOf(Float.intBitsToFloat(psg.y(i, bArr)));
                return i + 4;
            case 9:
            case 10:
            case 11:
                int iF = psg.F(bArr, i, v42Var);
                v42Var.e = Integer.valueOf(v42Var.c);
                return iF;
            case 12:
            case 13:
                int iH2 = psg.H(bArr, i, v42Var);
                v42Var.e = Long.valueOf(v42Var.d);
                return iH2;
            case 14:
                iwu iwuVarA = pnr.c.a(cls);
                l lVarD = iwuVarA.d();
                int iV = psg.V(lVarD, iwuVarA, bArr, i, i2, v42Var);
                iwuVarA.b(lVarD);
                v42Var.e = lVarD;
                return iV;
            case 15:
                int iF2 = psg.F(bArr, i, v42Var);
                v42Var.e = Integer.valueOf(sao.G(v42Var.c));
                return iF2;
            case 16:
                int iH3 = psg.H(bArr, i, v42Var);
                v42Var.e = Long.valueOf(sao.H(v42Var.d));
                return iH3;
            case 17:
                return psg.C(bArr, i, v42Var);
            default:
                k530.m("unsupported field type.");
                return 0;
        }
    }

    public static v p(Object obj) {
        l lVar = (l) obj;
        v vVar = lVar.unknownFields;
        if (vVar != v.f) {
            return vVar;
        }
        v vVarC = v.c();
        lVar.unknownFields = vVarC;
        return vVarC;
    }

    public static boolean r(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof l) {
            return ((l) obj).h();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x032e  */
    /* JADX WARN: Code duplicated, block: B:182:0x03b5  */
    public static n x(gzr gzrVar, t0n t0nVar, rgi rgiVar, u uVar, b6c b6cVar, yzj yzjVar) {
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i2;
        int i3;
        int[] iArr;
        int i4;
        char cCharAt;
        int i5;
        char cCharAt2;
        int i6;
        char cCharAt3;
        int i7;
        char cCharAt4;
        int i8;
        char cCharAt5;
        int i9;
        char cCharAt6;
        int i10;
        char cCharAt7;
        int i11;
        char cCharAt8;
        int i12;
        int i13;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i14;
        int i15;
        int i16;
        Field fieldE;
        int i17;
        char cCharAt9;
        int i18;
        Field fieldE2;
        Field fieldE3;
        int i19;
        char cCharAt10;
        int i20;
        int i21;
        char cCharAt11;
        int i22;
        int i23;
        char cCharAt12;
        int i24;
        int i25;
        char cCharAt13;
        if (!(gzrVar instanceof gzr)) {
            rbc.f();
            return null;
        }
        int i26 = 0;
        boolean z = ((gzrVar.d & 1) == 1 ? lnr.PROTO2 : lnr.PROTO3) == lnr.PROTO3;
        String str = gzrVar.b;
        int length = str.length();
        if (str.charAt(0) >= 55296) {
            int i27 = 1;
            while (true) {
                i = i27 + 1;
                if (str.charAt(i27) < 55296) {
                    break;
                }
                i27 = i;
            }
        } else {
            i = 1;
        }
        int i28 = i + 1;
        int iCharAt5 = str.charAt(i);
        if (iCharAt5 >= 55296) {
            int i29 = iCharAt5 & 8191;
            int i30 = 13;
            while (true) {
                i25 = i28 + 1;
                cCharAt13 = str.charAt(i28);
                if (cCharAt13 < 55296) {
                    break;
                }
                i29 |= (cCharAt13 & 8191) << i30;
                i30 += 13;
                i28 = i25;
            }
            iCharAt5 = i29 | (cCharAt13 << i30);
            i28 = i25;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i2 = 0;
            iCharAt4 = 0;
            iArr = n;
            i3 = 0;
        } else {
            int i31 = i28 + 1;
            int iCharAt6 = str.charAt(i28);
            if (iCharAt6 >= 55296) {
                int i32 = iCharAt6 & 8191;
                int i33 = 13;
                while (true) {
                    i11 = i31 + 1;
                    cCharAt8 = str.charAt(i31);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i32 |= (cCharAt8 & 8191) << i33;
                    i33 += 13;
                    i31 = i11;
                }
                iCharAt6 = i32 | (cCharAt8 << i33);
                i31 = i11;
            }
            int i34 = i31 + 1;
            int iCharAt7 = str.charAt(i31);
            if (iCharAt7 >= 55296) {
                int i35 = iCharAt7 & 8191;
                int i36 = 13;
                while (true) {
                    i10 = i34 + 1;
                    cCharAt7 = str.charAt(i34);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i35 |= (cCharAt7 & 8191) << i36;
                    i36 += 13;
                    i34 = i10;
                }
                iCharAt7 = i35 | (cCharAt7 << i36);
                i34 = i10;
            }
            int i37 = i34 + 1;
            iCharAt = str.charAt(i34);
            if (iCharAt >= 55296) {
                int i38 = iCharAt & 8191;
                int i39 = 13;
                while (true) {
                    i9 = i37 + 1;
                    cCharAt6 = str.charAt(i37);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt6 & 8191) << i39;
                    i39 += 13;
                    i37 = i9;
                }
                iCharAt = i38 | (cCharAt6 << i39);
                i37 = i9;
            }
            int i40 = i37 + 1;
            iCharAt2 = str.charAt(i37);
            if (iCharAt2 >= 55296) {
                int i41 = iCharAt2 & 8191;
                int i42 = 13;
                while (true) {
                    i8 = i40 + 1;
                    cCharAt5 = str.charAt(i40);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt5 & 8191) << i42;
                    i42 += 13;
                    i40 = i8;
                }
                iCharAt2 = i41 | (cCharAt5 << i42);
                i40 = i8;
            }
            int i43 = i40 + 1;
            int iCharAt8 = str.charAt(i40);
            if (iCharAt8 >= 55296) {
                int i44 = iCharAt8 & 8191;
                int i45 = 13;
                while (true) {
                    i7 = i43 + 1;
                    cCharAt4 = str.charAt(i43);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt4 & 8191) << i45;
                    i45 += 13;
                    i43 = i7;
                }
                iCharAt8 = i44 | (cCharAt4 << i45);
                i43 = i7;
            }
            int i46 = i43 + 1;
            iCharAt3 = str.charAt(i43);
            if (iCharAt3 >= 55296) {
                int i47 = iCharAt3 & 8191;
                int i48 = 13;
                while (true) {
                    i6 = i46 + 1;
                    cCharAt3 = str.charAt(i46);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt3 & 8191) << i48;
                    i48 += 13;
                    i46 = i6;
                }
                iCharAt3 = i47 | (cCharAt3 << i48);
                i46 = i6;
            }
            int i49 = i46 + 1;
            int iCharAt9 = str.charAt(i46);
            if (iCharAt9 >= 55296) {
                int i50 = iCharAt9 & 8191;
                int i51 = 13;
                while (true) {
                    i5 = i49 + 1;
                    cCharAt2 = str.charAt(i49);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt2 & 8191) << i51;
                    i51 += 13;
                    i49 = i5;
                }
                iCharAt9 = i50 | (cCharAt2 << i51);
                i49 = i5;
            }
            int i52 = i49 + 1;
            iCharAt4 = str.charAt(i49);
            if (iCharAt4 >= 55296) {
                int i53 = iCharAt4 & 8191;
                int i54 = i52;
                int i55 = 13;
                while (true) {
                    i4 = i54 + 1;
                    cCharAt = str.charAt(i54);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i53 |= (cCharAt & 8191) << i55;
                    i55 += 13;
                    i54 = i4;
                }
                iCharAt4 = i53 | (cCharAt << i55);
                i52 = i4;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt3 + iCharAt9];
            i2 = (iCharAt6 * 2) + iCharAt7;
            i3 = iCharAt8;
            iArr = iArr2;
            i26 = iCharAt6;
            i28 = i52;
        }
        Object[] objArr = gzrVar.c;
        Class<?> cls = gzrVar.a.getClass();
        int[] iArr3 = new int[i3 * 3];
        int i56 = i26;
        Object[] objArr2 = new Object[i3 * 2];
        int i57 = iCharAt3 + iCharAt4;
        int i58 = i57;
        int i59 = iCharAt4;
        int i60 = 0;
        int i61 = 0;
        while (i28 < length) {
            int i62 = i28 + 1;
            int iCharAt10 = str.charAt(i28);
            int i63 = length;
            if (iCharAt10 >= 55296) {
                int i64 = iCharAt10 & 8191;
                int i65 = i62;
                int i66 = 13;
                while (true) {
                    i23 = i65 + 1;
                    cCharAt12 = str.charAt(i65);
                    i24 = i64;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i64 = i24 | ((cCharAt12 & 8191) << i66);
                    i66 += 13;
                    i65 = i23;
                }
                iCharAt10 = i24 | (cCharAt12 << i66);
                i12 = i23;
            } else {
                i12 = i62;
            }
            int i67 = i12 + 1;
            int iCharAt11 = str.charAt(i12);
            int i68 = iCharAt10;
            if (iCharAt11 >= 55296) {
                int i69 = iCharAt11 & 8191;
                int i70 = i67;
                int i71 = 13;
                while (true) {
                    i21 = i70 + 1;
                    cCharAt11 = str.charAt(i70);
                    i22 = i69;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i69 = i22 | ((cCharAt11 & 8191) << i71);
                    i71 += 13;
                    i70 = i21;
                }
                iCharAt11 = i22 | (cCharAt11 << i71);
                i13 = i21;
            } else {
                i13 = i67;
            }
            int[] iArr4 = iArr3;
            int i72 = iCharAt11 & 255;
            Object[] objArr3 = objArr2;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i61] = i60;
                i61++;
            }
            Unsafe unsafe = o;
            Object[] objArr4 = objArr;
            if (i72 >= 51) {
                int i73 = i13 + 1;
                int iCharAt12 = str.charAt(i13);
                if (iCharAt12 >= 55296) {
                    int i74 = iCharAt12 & 8191;
                    int i75 = i73;
                    int i76 = 13;
                    while (true) {
                        i19 = i75 + 1;
                        cCharAt10 = str.charAt(i75);
                        i20 = i74;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i74 = i20 | ((cCharAt10 & 8191) << i76);
                        i76 += 13;
                        i75 = i19;
                    }
                    iCharAt12 = i20 | (cCharAt10 << i76);
                    i18 = i19;
                } else {
                    i18 = i73;
                }
                int i77 = iCharAt12;
                int i78 = i72 - 51;
                int i79 = i18;
                if (i78 == 9 || i78 == 17) {
                    objArr3[d6e.b(i60, 3, 2, 1)] = objArr4[i2];
                    i2++;
                } else if (i78 == 12 && !z) {
                    objArr3[d6e.b(i60, 3, 2, 1)] = objArr4[i2];
                    i2++;
                }
                int i80 = i77 * 2;
                Object obj = objArr4[i80];
                if (obj instanceof Field) {
                    fieldE2 = (Field) obj;
                } else {
                    fieldE2 = E(cls, (String) obj);
                    objArr4[i80] = fieldE2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                int i81 = i80 + 1;
                Object obj2 = objArr4[i81];
                if (obj2 instanceof Field) {
                    fieldE3 = (Field) obj2;
                } else {
                    fieldE3 = E(cls, (String) obj2);
                    objArr4[i81] = fieldE3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                i16 = iObjectFieldOffset3;
                iCharAt2 = iCharAt2;
                z = z;
                i14 = i79;
                i15 = 0;
            } else {
                iCharAt = iCharAt;
                int i82 = i2 + 1;
                Field fieldE4 = E(cls, (String) objArr4[i2]);
                if (i72 == 9 || i72 == 17) {
                    objArr3[d6e.b(i60, 3, 2, 1)] = fieldE4.getType();
                } else {
                    if (i72 == 27 || i72 == 49) {
                        iCharAt2 = iCharAt2;
                        z = z;
                        i2 += 2;
                        objArr3[d6e.b(i60, 3, 2, 1)] = objArr4[i82];
                    } else if (i72 == 12 || i72 == 30 || i72 == 44) {
                        if (!z) {
                            iCharAt2 = iCharAt2;
                            z = z;
                            i2 += 2;
                            objArr3[d6e.b(i60, 3, 2, 1)] = objArr4[i82];
                        }
                    } else if (i72 == 50) {
                        int i83 = i59 + 1;
                        iArr[i59] = i60;
                        int i84 = (i60 / 3) * 2;
                        int i85 = i2 + 2;
                        objArr3[i84] = objArr4[i82];
                        if ((iCharAt11 & 2048) != 0) {
                            objArr3[i84 + 1] = objArr4[i85];
                            i2 += 3;
                            iCharAt2 = iCharAt2;
                            z = z;
                            i59 = i83;
                        } else {
                            iCharAt2 = iCharAt2;
                            i2 = i85;
                            i59 = i83;
                            z = z;
                        }
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                    if ((iCharAt11 & 4096) == 4096 || i72 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i14 = i13;
                        i15 = 0;
                    } else {
                        i14 = i13 + 1;
                        int iCharAt13 = str.charAt(i13);
                        if (iCharAt13 >= 55296) {
                            int i86 = iCharAt13 & 8191;
                            int i87 = 13;
                            while (true) {
                                i17 = i14 + 1;
                                cCharAt9 = str.charAt(i14);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i86 |= (cCharAt9 & 8191) << i87;
                                i87 += 13;
                                i14 = i17;
                            }
                            iCharAt13 = i86 | (cCharAt9 << i87);
                            i14 = i17;
                        }
                        int i88 = (iCharAt13 / 32) + (i56 * 2);
                        Object obj3 = objArr4[i88];
                        if (obj3 instanceof Field) {
                            fieldE = (Field) obj3;
                        } else {
                            fieldE = E(cls, (String) obj3);
                            objArr4[i88] = fieldE;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                        i15 = iCharAt13 % 32;
                    }
                    if (i72 >= 18 && i72 <= 49) {
                        iArr[i58] = iObjectFieldOffset;
                        i58++;
                    }
                    i16 = iObjectFieldOffset;
                }
                i2 = i82;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i14 = i13;
                    i15 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i14 = i13;
                    i15 = 0;
                }
                if (i72 >= 18) {
                    iArr[i58] = iObjectFieldOffset;
                    i58++;
                }
                i16 = iObjectFieldOffset;
            }
            int i89 = i60 + 1;
            iArr4[i60] = i68;
            int i90 = i60 + 2;
            String str2 = str;
            iArr4[i89] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i72 << 20) | i16;
            i60 += 3;
            iArr4[i90] = (i15 << 20) | iObjectFieldOffset2;
            i28 = i14;
            iCharAt2 = iCharAt2;
            iArr3 = iArr4;
            length = i63;
            str = str2;
            objArr2 = objArr3;
            z = z;
            objArr = objArr4;
            iCharAt = iCharAt;
        }
        return new n(iArr3, objArr2, iCharAt, iCharAt2, gzrVar.a, z, iArr, iCharAt4, i57, t0nVar, rgiVar, uVar, b6cVar, yzjVar);
    }

    public static int y(long j, Object obj) {
        return ((Integer) fd10.j(obj, j)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) fd10.j(obj, j)).longValue();
    }

    public final int A(Object obj, byte[] bArr, int i, int i2, int i3, long j, v42 v42Var) throws InvalidProtocolBufferException {
        int iL;
        Object objN = n(i3);
        Unsafe unsafe = o;
        Object object = unsafe.getObject(obj, j);
        this.m.getClass();
        if (!((vzj) object).b) {
            vzj vzjVarC = vzj.c.c();
            yzj.b(vzjVarC, object);
            unsafe.putObject(obj, j, vzjVarC);
            object = vzjVarC;
        }
        xme xmeVar = ((jzj) objN).a;
        vzj vzjVar = (vzj) object;
        int iF = psg.F(bArr, i, v42Var);
        int i4 = v42Var.c;
        if (i4 < 0 || i4 > i2 - iF) {
            throw InvalidProtocolBufferException.d();
        }
        int i5 = iF + i4;
        Object obj2 = xmeVar.d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (iF < i5) {
            int iE = iF + 1;
            int i6 = bArr[iF];
            if (i6 < 0) {
                iE = psg.E(i6, iE, v42Var, bArr);
                i6 = v42Var.c;
            }
            int i7 = i6 >>> 3;
            int i8 = i6 & 7;
            if (i7 != 1) {
                if (i7 == 2 && i8 == ((a730) xmeVar.c).getWireType()) {
                    iL = l(bArr, iE, i2, (a730) xmeVar.c, obj2.getClass(), v42Var);
                    obj4 = v42Var.e;
                    iF = iL;
                } else {
                    iF = psg.c0(i6, bArr, iE, i2, v42Var);
                }
            } else if (i8 == ((a730) xmeVar.b).getWireType()) {
                iL = l(bArr, iE, i2, (a730) xmeVar.b, null, v42Var);
                obj3 = v42Var.e;
                iF = iL;
            } else {
                iF = psg.c0(i6, bArr, iE, i2, v42Var);
            }
        }
        if (iF != i5) {
            throw InvalidProtocolBufferException.c();
        }
        vzjVar.put(obj3, obj4);
        return i5;
    }

    public final int B(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, v42 v42Var) throws InvalidProtocolBufferException {
        int i9;
        int i10 = i8 + 2;
        int[] iArr = this.a;
        long j2 = iArr[i10] & 1048575;
        Unsafe unsafe = o;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(psg.z(i, bArr))));
                int i11 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i11;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(psg.y(i, bArr))));
                int i12 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i12;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iH = psg.H(bArr, i, v42Var);
                unsafe.putObject(obj, j, Long.valueOf(v42Var.d));
                unsafe.putInt(obj, j2, i4);
                return iH;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iF = psg.F(bArr, i, v42Var);
                unsafe.putObject(obj, j, Integer.valueOf(v42Var.c));
                unsafe.putInt(obj, j2, i4);
                return iF;
            case SyslogConstants.LOG_NEWS /* 56 */:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(psg.z(i, bArr)));
                int i13 = i + 8;
                unsafe.putInt(obj, j2, i4);
                return i13;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(psg.y(i, bArr)));
                int i14 = i + 4;
                unsafe.putInt(obj, j2, i4);
                return i14;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iH2 = psg.H(bArr, i, v42Var);
                unsafe.putObject(obj, j, Boolean.valueOf(v42Var.d != 0));
                unsafe.putInt(obj, j2, i4);
                return iH2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iF2 = psg.F(bArr, i, v42Var);
                int i15 = v42Var.c;
                if (i15 == 0) {
                    unsafe.putObject(obj, j, "");
                } else {
                    if ((i6 & 536870912) != 0) {
                        if (!la20.a.N(bArr, iF2, iF2 + i15)) {
                            throw InvalidProtocolBufferException.a();
                        }
                    }
                    unsafe.putObject(obj, j, new String(bArr, iF2, i15, cwg.a));
                    iF2 += i15;
                }
                unsafe.putInt(obj, j2, i4);
                return iF2;
            case MapView.DEFAULT_FPS /* 60 */:
                i9 = i;
                if (i5 == 2) {
                    Object objW = w(i4, i8, obj);
                    int iV = psg.V(objW, o(i8), bArr, i9, i2, v42Var);
                    unsafe.putObject(obj, J(i8) & 1048575, objW);
                    fd10.o(obj, iArr[i10] & 1048575, i4);
                    return iV;
                }
                return i9;
            case 61:
                i9 = i;
                if (i5 == 2) {
                    int iX = psg.x(bArr, i9, v42Var);
                    unsafe.putObject(obj, j, v42Var.e);
                    unsafe.putInt(obj, j2, i4);
                    return iX;
                }
                return i9;
            case 63:
                i9 = i;
                if (i5 == 0) {
                    int iF3 = psg.F(bArr, i9, v42Var);
                    int i16 = v42Var.c;
                    if (m(i8) != null && cxp.forNumber(i16) == null) {
                        p(obj).d(i3, Long.valueOf(i16));
                        return iF3;
                    }
                    unsafe.putObject(obj, j, Integer.valueOf(i16));
                    unsafe.putInt(obj, j2, i4);
                    return iF3;
                }
                return i9;
            case 66:
                i9 = i;
                if (i5 == 0) {
                    int iF4 = psg.F(bArr, i9, v42Var);
                    unsafe.putObject(obj, j, Integer.valueOf(sao.G(v42Var.c)));
                    unsafe.putInt(obj, j2, i4);
                    return iF4;
                }
                return i9;
            case 67:
                i9 = i;
                if (i5 == 0) {
                    int iH3 = psg.H(bArr, i9, v42Var);
                    unsafe.putObject(obj, j, Long.valueOf(sao.H(v42Var.d)));
                    unsafe.putInt(obj, j2, i4);
                    return iH3;
                }
                return i9;
            case 68:
                if (i5 == 3) {
                    Object objW2 = w(i4, i8, obj);
                    int iC = ((n) o(i8)).C(objW2, bArr, i, i2, (i3 & (-8)) | 4, v42Var);
                    v42Var.e = objW2;
                    unsafe.putObject(obj, J(i8) & 1048575, objW2);
                    fd10.o(obj, iArr[i10] & 1048575, i4);
                    return iC;
                }
            default:
                return i;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14281. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int C(java.lang.Object r30, byte[] r31, int r32, int r33, int r34, defpackage.v42 r35) throws androidx.health.platform.client.proto.InvalidProtocolBufferException {
        /*
            Method dump skipped, instruction units count: 1428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.platform.client.proto.n.C(java.lang.Object, byte[], int, int, int, v42):int");
    }

    public final int D(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j2, v42 v42Var) throws InvalidProtocolBufferException {
        int i8;
        int i9;
        int iG;
        Unsafe unsafe = o;
        zvg zvgVarO = (zvg) unsafe.getObject(obj, j2);
        if (!((g5) zvgVarO).b) {
            int size = zvgVarO.size();
            zvgVarO = zvgVarO.o(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j2, zvgVarO);
        }
        zvg zvgVar = zvgVarO;
        switch (i7) {
            case 18:
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                if (i5 == 2) {
                    el9 el9Var = (el9) zvgVar;
                    int iF = psg.F(bArr, i, v42Var);
                    int i10 = v42Var.c + iF;
                    while (iF < i10) {
                        el9Var.f(Double.longBitsToDouble(psg.z(iF, bArr)));
                        iF += 8;
                    }
                    if (iF == i10) {
                        return iF;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 1) {
                    return i;
                }
                el9 el9Var2 = (el9) zvgVar;
                el9Var2.f(Double.longBitsToDouble(psg.z(i, bArr)));
                int i11 = i + 8;
                while (i11 < i2) {
                    int iF2 = psg.F(bArr, i11, v42Var);
                    if (i3 != v42Var.c) {
                        return i11;
                    }
                    el9Var2.f(Double.longBitsToDouble(psg.z(iF2, bArr)));
                    i11 = iF2 + 8;
                }
                return i11;
            case 19:
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                if (i5 == 2) {
                    ybd ybdVar = (ybd) zvgVar;
                    int iF3 = psg.F(bArr, i, v42Var);
                    int i12 = v42Var.c + iF3;
                    while (iF3 < i12) {
                        ybdVar.f(Float.intBitsToFloat(psg.y(iF3, bArr)));
                        iF3 += 4;
                    }
                    if (iF3 == i12) {
                        return iF3;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 5) {
                    return i;
                }
                ybd ybdVar2 = (ybd) zvgVar;
                ybdVar2.f(Float.intBitsToFloat(psg.y(i, bArr)));
                int i13 = i + 4;
                while (i13 < i2) {
                    int iF4 = psg.F(bArr, i13, v42Var);
                    if (i3 != v42Var.c) {
                        return i13;
                    }
                    ybdVar2.f(Float.intBitsToFloat(psg.y(iF4, bArr)));
                    i13 = iF4 + 4;
                }
                return i13;
            case 20:
            case 21:
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                if (i5 == 2) {
                    qij qijVar = (qij) zvgVar;
                    int iF5 = psg.F(bArr, i, v42Var);
                    int i14 = v42Var.c + iF5;
                    while (iF5 < i14) {
                        iF5 = psg.H(bArr, iF5, v42Var);
                        qijVar.f(v42Var.d);
                    }
                    if (iF5 == i14) {
                        return iF5;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 0) {
                    return i;
                }
                qij qijVar2 = (qij) zvgVar;
                int iH = psg.H(bArr, i, v42Var);
                qijVar2.f(v42Var.d);
                while (iH < i2) {
                    int iF6 = psg.F(bArr, iH, v42Var);
                    if (i3 != v42Var.c) {
                        return iH;
                    }
                    iH = psg.H(bArr, iF6, v42Var);
                    qijVar2.f(v42Var.d);
                }
                return iH;
            case 22:
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                if (i5 != 2) {
                    return i5 == 0 ? psg.G(i3, bArr, i, i2, zvgVar, v42Var) : i;
                }
                ztg ztgVar = (ztg) zvgVar;
                int iF7 = psg.F(bArr, i, v42Var);
                int i15 = v42Var.c + iF7;
                while (iF7 < i15) {
                    iF7 = psg.F(bArr, iF7, v42Var);
                    ztgVar.f(v42Var.c);
                }
                if (iF7 == i15) {
                    return iF7;
                }
                throw InvalidProtocolBufferException.d();
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    qij qijVar3 = (qij) zvgVar;
                    int iF8 = psg.F(bArr, i, v42Var);
                    int i16 = v42Var.c + iF8;
                    while (iF8 < i16) {
                        qijVar3.f(psg.z(iF8, bArr));
                        iF8 += 8;
                    }
                    if (iF8 == i16) {
                        return iF8;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 1) {
                    return i;
                }
                qij qijVar4 = (qij) zvgVar;
                qijVar4.f(psg.z(i, bArr));
                int i17 = i + 8;
                while (i17 < i2) {
                    int iF9 = psg.F(bArr, i17, v42Var);
                    if (i3 != v42Var.c) {
                        return i17;
                    }
                    qijVar4.f(psg.z(iF9, bArr));
                    i17 = iF9 + 8;
                }
                return i17;
            case 24:
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
            case 41:
            case 45:
                if (i5 == 2) {
                    ztg ztgVar2 = (ztg) zvgVar;
                    int iF10 = psg.F(bArr, i, v42Var);
                    int i18 = v42Var.c + iF10;
                    while (iF10 < i18) {
                        ztgVar2.f(psg.y(iF10, bArr));
                        iF10 += 4;
                    }
                    if (iF10 == i18) {
                        return iF10;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 5) {
                    return i;
                }
                ztg ztgVar3 = (ztg) zvgVar;
                ztgVar3.f(psg.y(i, bArr));
                int i19 = i + 4;
                while (i19 < i2) {
                    int iF11 = psg.F(bArr, i19, v42Var);
                    if (i3 != v42Var.c) {
                        return i19;
                    }
                    ztgVar3.f(psg.y(iF11, bArr));
                    i19 = iF11 + 4;
                }
                return i19;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                if (i5 == 2) {
                    dg3 dg3Var = (dg3) zvgVar;
                    int iF12 = psg.F(bArr, i, v42Var);
                    int i20 = v42Var.c + iF12;
                    while (iF12 < i20) {
                        iF12 = psg.H(bArr, iF12, v42Var);
                        dg3Var.f(v42Var.d != 0);
                    }
                    if (iF12 == i20) {
                        return iF12;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 != 0) {
                    return i;
                }
                dg3 dg3Var2 = (dg3) zvgVar;
                int iH2 = psg.H(bArr, i, v42Var);
                dg3Var2.f(v42Var.d != 0);
                while (iH2 < i2) {
                    int iF13 = psg.F(bArr, iH2, v42Var);
                    if (i3 != v42Var.c) {
                        return iH2;
                    }
                    iH2 = psg.H(bArr, iF13, v42Var);
                    dg3Var2.f(v42Var.d != 0);
                }
                return iH2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (i5 != 2) {
                    return i;
                }
                if ((j & 536870912) == 0) {
                    int iF14 = psg.F(bArr, i, v42Var);
                    int i21 = v42Var.c;
                    if (i21 < 0) {
                        throw InvalidProtocolBufferException.b();
                    }
                    if (i21 == 0) {
                        zvgVar.add("");
                    } else {
                        zvgVar.add(new String(bArr, iF14, i21, cwg.a));
                        iF14 += i21;
                    }
                    while (iF14 < i2) {
                        int iF15 = psg.F(bArr, iF14, v42Var);
                        if (i3 != v42Var.c) {
                            return iF14;
                        }
                        iF14 = psg.F(bArr, iF15, v42Var);
                        int i22 = v42Var.c;
                        if (i22 < 0) {
                            throw InvalidProtocolBufferException.b();
                        }
                        if (i22 == 0) {
                            zvgVar.add("");
                        } else {
                            zvgVar.add(new String(bArr, iF14, i22, cwg.a));
                            iF14 += i22;
                        }
                    }
                    return iF14;
                }
                int iF16 = psg.F(bArr, i, v42Var);
                int i23 = v42Var.c;
                if (i23 < 0) {
                    throw InvalidProtocolBufferException.b();
                }
                if (i23 == 0) {
                    zvgVar.add("");
                } else {
                    int i24 = iF16 + i23;
                    if (!la20.a.N(bArr, iF16, i24)) {
                        throw InvalidProtocolBufferException.a();
                    }
                    zvgVar.add(new String(bArr, iF16, i23, cwg.a));
                    iF16 = i24;
                }
                while (iF16 < i2) {
                    int iF17 = psg.F(bArr, iF16, v42Var);
                    if (i3 != v42Var.c) {
                        return iF16;
                    }
                    iF16 = psg.F(bArr, iF17, v42Var);
                    int i25 = v42Var.c;
                    if (i25 < 0) {
                        throw InvalidProtocolBufferException.b();
                    }
                    if (i25 == 0) {
                        zvgVar.add("");
                    } else {
                        int i26 = iF16 + i25;
                        if (!la20.a.N(bArr, iF16, i26)) {
                            throw InvalidProtocolBufferException.a();
                        }
                        zvgVar.add(new String(bArr, iF16, i25, cwg.a));
                        iF16 = i26;
                    }
                }
                return iF16;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                i8 = i;
                if (i5 == 2) {
                    return psg.A(o(i6), i3, bArr, i8, i2, zvgVar, v42Var);
                }
                return i8;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                i8 = i;
                if (i5 == 2) {
                    int iF18 = psg.F(bArr, i8, v42Var);
                    int i27 = v42Var.c;
                    if (i27 < 0) {
                        throw InvalidProtocolBufferException.b();
                    }
                    if (i27 > bArr.length - iF18) {
                        throw InvalidProtocolBufferException.d();
                    }
                    if (i27 == 0) {
                        zvgVar.add(wr3.d);
                    } else {
                        zvgVar.add(wr3.k(bArr, iF18, i27));
                        iF18 += i27;
                    }
                    while (iF18 < i2) {
                        int iF19 = psg.F(bArr, iF18, v42Var);
                        if (i3 != v42Var.c) {
                            return iF18;
                        }
                        iF18 = psg.F(bArr, iF19, v42Var);
                        int i28 = v42Var.c;
                        if (i28 < 0) {
                            throw InvalidProtocolBufferException.b();
                        }
                        if (i28 > bArr.length - iF18) {
                            throw InvalidProtocolBufferException.d();
                        }
                        if (i28 == 0) {
                            zvgVar.add(wr3.d);
                        } else {
                            zvgVar.add(wr3.k(bArr, iF18, i28));
                            iF18 += i28;
                        }
                    }
                    return iF18;
                }
                return i8;
            case 30:
            case 44:
                i9 = i;
                if (i5 != 2) {
                    if (i5 == 0) {
                        iG = psg.G(i3, bArr, i9, i2, zvgVar, v42Var);
                    }
                    return i9;
                }
                ztg ztgVar4 = (ztg) zvgVar;
                iG = psg.F(bArr, i9, v42Var);
                int i29 = v42Var.c + iG;
                while (iG < i29) {
                    iG = psg.F(bArr, iG, v42Var);
                    ztgVar4.f(v42Var.c);
                }
                if (iG != i29) {
                    throw InvalidProtocolBufferException.d();
                }
                wvg wvgVarM = m(i6);
                Class cls = t.a;
                if (wvgVarM != null) {
                    int size2 = zvgVar.size();
                    v vVar = null;
                    int i30 = 0;
                    for (int i31 = 0; i31 < size2; i31++) {
                        Integer num = (Integer) zvgVar.get(i31);
                        int iIntValue = num.intValue();
                        if (cxp.forNumber(iIntValue) != null) {
                            if (i31 != i30) {
                                zvgVar.set(i30, num);
                            }
                            i30++;
                        } else {
                            u uVar = this.l;
                            if (vVar == null) {
                                ((ic10) uVar).getClass();
                                l lVar = (l) obj;
                                v vVarC = lVar.unknownFields;
                                if (vVarC == v.f) {
                                    vVarC = v.c();
                                    lVar.unknownFields = vVarC;
                                }
                                vVar = vVarC;
                            }
                            ((ic10) uVar).getClass();
                            vVar.d(i4 << 3, Long.valueOf(iIntValue));
                        }
                    }
                    if (i30 != size2) {
                        zvgVar.subList(i30, size2).clear();
                    }
                }
                return iG;
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
            case 47:
                i9 = i;
                if (i5 == 2) {
                    ztg ztgVar5 = (ztg) zvgVar;
                    int iF20 = psg.F(bArr, i9, v42Var);
                    int i32 = v42Var.c + iF20;
                    while (iF20 < i32) {
                        iF20 = psg.F(bArr, iF20, v42Var);
                        ztgVar5.f(sao.G(v42Var.c));
                    }
                    if (iF20 == i32) {
                        return iF20;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 == 0) {
                    ztg ztgVar6 = (ztg) zvgVar;
                    int iF21 = psg.F(bArr, i9, v42Var);
                    ztgVar6.f(sao.G(v42Var.c));
                    while (iF21 < i2) {
                        int iF22 = psg.F(bArr, iF21, v42Var);
                        if (i3 != v42Var.c) {
                            return iF21;
                        }
                        iF21 = psg.F(bArr, iF22, v42Var);
                        ztgVar6.f(sao.G(v42Var.c));
                    }
                    return iF21;
                }
                return i9;
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
            case 48:
                i9 = i;
                if (i5 == 2) {
                    qij qijVar5 = (qij) zvgVar;
                    int iF23 = psg.F(bArr, i9, v42Var);
                    int i33 = v42Var.c + iF23;
                    while (iF23 < i33) {
                        iF23 = psg.H(bArr, iF23, v42Var);
                        qijVar5.f(sao.H(v42Var.d));
                    }
                    if (iF23 == i33) {
                        return iF23;
                    }
                    throw InvalidProtocolBufferException.d();
                }
                if (i5 == 0) {
                    qij qijVar6 = (qij) zvgVar;
                    int iH3 = psg.H(bArr, i9, v42Var);
                    qijVar6.f(sao.H(v42Var.d));
                    while (iH3 < i2) {
                        int iF24 = psg.F(bArr, iH3, v42Var);
                        if (i3 != v42Var.c) {
                            return iH3;
                        }
                        iH3 = psg.H(bArr, iF24, v42Var);
                        qijVar6.f(sao.H(v42Var.d));
                    }
                    return iH3;
                }
                return i9;
            case 49:
                if (i5 == 3) {
                    iwu iwuVarO = o(i6);
                    int i34 = (i3 & (-8)) | 4;
                    l lVarD = iwuVarO.d();
                    n nVar = (n) iwuVarO;
                    int iC = nVar.C(lVarD, bArr, i, i2, i34, v42Var);
                    byte[] bArr2 = bArr;
                    int i35 = i34;
                    v42Var.e = lVarD;
                    iwuVarO.b(lVarD);
                    v42Var.e = lVarD;
                    zvgVar.add(lVarD);
                    while (iC < i2) {
                        int iF25 = psg.F(bArr2, iC, v42Var);
                        if (i3 != v42Var.c) {
                            return iC;
                        }
                        l lVarD2 = iwuVarO.d();
                        byte[] bArr3 = bArr2;
                        int i36 = i35;
                        iC = nVar.C(lVarD2, bArr3, iF25, i2, i36, v42Var);
                        v42Var.e = lVarD2;
                        iwuVarO.b(lVarD2);
                        v42Var.e = lVarD2;
                        zvgVar.add(lVarD2);
                        i35 = i36;
                        bArr2 = bArr3;
                    }
                    return iC;
                }
            default:
                return i;
        }
    }

    public final void F(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        fd10.o(obj, j, (1 << (i2 >>> 20)) | fd10.h(obj, j));
    }

    public final int G(int i, int i2) {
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

    public final void H(int i, Object obj, Object obj2) {
        o.putObject(obj, J(i) & 1048575, obj2);
        F(i, obj);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    public final void K(Object obj, kx50 kx50Var) throws CodedOutputStream$OutOfSpaceException {
        int i;
        int i2;
        int[] iArr = this.a;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 1048575;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iJ = J(i5);
            int i6 = iArr[i5];
            int I = I(iJ);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i7 = iArr[i5 + 2];
                i = 1048575;
                int i8 = i7 & 1048575;
                if (i8 != i4) {
                    i3 = unsafe.getInt(obj, i8);
                    i4 = i8;
                }
                i2 = 1 << (i7 >>> 20);
            } else {
                i = 1048575;
                i2 = 0;
            }
            long j = iJ & i;
            switch (I) {
                case 0:
                    if ((i2 & i3) != 0) {
                        kx50Var.w(fd10.c.c(j, obj), i6);
                    }
                    break;
                case 1:
                    if ((i2 & i3) != 0) {
                        kx50Var.C(i6, fd10.c.d(j, obj));
                    }
                    break;
                case 2:
                    if ((i2 & i3) != 0) {
                        kx50Var.F(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if ((i2 & i3) != 0) {
                        kx50Var.N(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if ((i2 & i3) != 0) {
                        kx50Var.E(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if ((i2 & i3) != 0) {
                        kx50Var.B(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if ((i2 & i3) != 0) {
                        kx50Var.z(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if ((i2 & i3) != 0) {
                        kx50Var.r(i6, fd10.c.a(j, obj));
                    }
                    break;
                case 8:
                    if ((i2 & i3) != 0) {
                        M(i6, unsafe.getObject(obj, j), kx50Var);
                    }
                    break;
                case 9:
                    if ((i2 & i3) != 0) {
                        kx50Var.G(i6, unsafe.getObject(obj, j), o(i5));
                    }
                    break;
                case 10:
                    if ((i2 & i3) != 0) {
                        kx50Var.v(i6, (wr3) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if ((i2 & i3) != 0) {
                        kx50Var.M(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if ((i2 & i3) != 0) {
                        kx50Var.x(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if ((i2 & i3) != 0) {
                        kx50Var.H(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if ((i2 & i3) != 0) {
                        kx50Var.I(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if ((i2 & i3) != 0) {
                        kx50Var.J(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 16:
                    if ((i2 & i3) != 0) {
                        kx50Var.K(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 17:
                    if ((i2 & i3) != 0) {
                        kx50Var.D(i6, unsafe.getObject(obj, j), o(i5));
                    }
                    break;
                case 18:
                    t.A(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 19:
                    t.E(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 20:
                    t.H(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 21:
                    t.P(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 22:
                    t.G(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 23:
                    t.D(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 24:
                    t.C(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    t.y(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    t.N(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    t.I(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, o(i5));
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    t.z(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    t.O(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 30:
                    t.B(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    t.J(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case 32:
                    t.K(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    t.L(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    t.M(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, false);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    t.A(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    t.E(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    t.H(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    t.P(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    t.G(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 40:
                    t.D(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 41:
                    t.C(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    t.y(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    t.O(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 44:
                    t.B(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 45:
                    t.J(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 46:
                    t.K(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 47:
                    t.L(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 48:
                    t.M(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, true);
                    break;
                case 49:
                    t.F(iArr[i5], (List) unsafe.getObject(obj, j), kx50Var, o(i5));
                    break;
                case 50:
                    L(kx50Var, i6, unsafe.getObject(obj, j), i5);
                    break;
                case 51:
                    if (s(i6, i5, obj)) {
                        kx50Var.w(((Double) fd10.j(obj, j)).doubleValue(), i6);
                    }
                    break;
                case 52:
                    if (s(i6, i5, obj)) {
                        kx50Var.C(i6, ((Float) fd10.j(obj, j)).floatValue());
                    }
                    break;
                case 53:
                    if (s(i6, i5, obj)) {
                        kx50Var.F(i6, z(j, obj));
                    }
                    break;
                case 54:
                    if (s(i6, i5, obj)) {
                        kx50Var.N(i6, z(j, obj));
                    }
                    break;
                case 55:
                    if (s(i6, i5, obj)) {
                        kx50Var.E(i6, y(j, obj));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (s(i6, i5, obj)) {
                        kx50Var.B(i6, z(j, obj));
                    }
                    break;
                case 57:
                    if (s(i6, i5, obj)) {
                        kx50Var.z(i6, y(j, obj));
                    }
                    break;
                case 58:
                    if (s(i6, i5, obj)) {
                        kx50Var.r(i6, ((Boolean) fd10.j(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(i6, i5, obj)) {
                        M(i6, unsafe.getObject(obj, j), kx50Var);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (s(i6, i5, obj)) {
                        kx50Var.G(i6, unsafe.getObject(obj, j), o(i5));
                    }
                    break;
                case 61:
                    if (s(i6, i5, obj)) {
                        kx50Var.v(i6, (wr3) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (s(i6, i5, obj)) {
                        kx50Var.M(i6, y(j, obj));
                    }
                    break;
                case 63:
                    if (s(i6, i5, obj)) {
                        kx50Var.x(i6, y(j, obj));
                    }
                    break;
                case 64:
                    if (s(i6, i5, obj)) {
                        kx50Var.H(i6, y(j, obj));
                    }
                    break;
                case 65:
                    if (s(i6, i5, obj)) {
                        kx50Var.I(i6, z(j, obj));
                    }
                    break;
                case 66:
                    if (s(i6, i5, obj)) {
                        kx50Var.J(i6, y(j, obj));
                    }
                    break;
                case 67:
                    if (s(i6, i5, obj)) {
                        kx50Var.K(i6, z(j, obj));
                    }
                    break;
                case 68:
                    if (s(i6, i5, obj)) {
                        kx50Var.D(i6, unsafe.getObject(obj, j), o(i5));
                    }
                    break;
            }
        }
        ((ic10) this.l).getClass();
        ((l) obj).unknownFields.e(kx50Var);
    }

    public final void L(kx50 kx50Var, int i, Object obj, int i2) {
        if (obj != null) {
            Object objN = n(i2);
            this.m.getClass();
            xme xmeVar = ((jzj) objN).a;
            ls4 ls4Var = (ls4) kx50Var.c;
            for (Map.Entry entry : ((vzj) obj).entrySet()) {
                ls4Var.r(i, 2);
                ls4Var.s(jzj.a(xmeVar, entry.getKey(), entry.getValue()));
                jzj.b(ls4Var, xmeVar, entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // defpackage.iwu
    public final void a(Object obj, Object obj2) {
        Object obj3;
        k(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                t.w(this.l, obj, obj2);
                return;
            }
            int iJ = J(i);
            long j = iJ & 1048575;
            int i2 = iArr[i];
            switch (I(iJ)) {
                case 0:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        dd10 dd10Var = fd10.c;
                        dd10Var.g(obj3, j, dd10Var.c(j, obj2));
                        F(i, obj3);
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        dd10 dd10Var2 = fd10.c;
                        dd10Var2.h(obj3, j, dd10Var2.d(j, obj2));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.c.a.putLong(obj3, j, fd10.i(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.c.a.putLong(obj3, j, fd10.i(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.c.a.putLong(obj3, j, fd10.i(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        dd10 dd10Var3 = fd10.c;
                        dd10Var3.e(obj3, j, dd10Var3.a(j, obj2));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.p(obj3, j, fd10.j(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    t(i, obj3, obj2);
                    continue;
                    i += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.p(obj3, j, fd10.j(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.c.a.putLong(obj3, j, fd10.i(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (q(i, obj2)) {
                        fd10.o(obj3, j, fd10.h(obj2, j));
                        F(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (q(i, obj2)) {
                        obj3 = obj;
                        fd10.c.a.putLong(obj3, j, fd10.i(obj2, j));
                        F(i, obj3);
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 17:
                    t(i, obj, obj2);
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
                    break;
                case 50:
                    Class cls = t.a;
                    Object objJ = fd10.j(obj, j);
                    Object objJ2 = fd10.j(obj2, j);
                    this.m.getClass();
                    fd10.p(obj, j, yzj.b(objJ, objJ2));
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
                    if (s(i2, i, obj2)) {
                        fd10.p(obj, j, fd10.j(obj2, j));
                        fd10.o(obj, iArr[i + 2] & 1048575, i2);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    u(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i2, i, obj2)) {
                        fd10.p(obj, j, fd10.j(obj2, j));
                        fd10.o(obj, iArr[i + 2] & 1048575, i2);
                    }
                    break;
                case 68:
                    u(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0057  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062 A[SYNTHETIC] */
    @Override // defpackage.iwu
    public final void b(Object obj) {
        if (r(obj)) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                lVar.o(Integer.MAX_VALUE);
                lVar.memoizedHashCode = 0;
                lVar.j();
            }
            int length = this.a.length;
            for (int i = 0; i < length; i += 3) {
                int iJ = J(i);
                long j = 1048575 & iJ;
                int I = I(iJ);
                Unsafe unsafe = o;
                if (I != 9) {
                    switch (I) {
                        case 17:
                            if (q(i, obj)) {
                                o(i).b(unsafe.getObject(obj, j));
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
                                ((vzj) object).b = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (q(i, obj)) {
                    o(i).b(unsafe.getObject(obj, j));
                }
            }
            ((ic10) this.l).getClass();
            ((l) obj).unknownFields.e = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:66:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:67:0x0101  */
    /* JADX WARN: Code duplicated, block: B:70:0x0105  */
    @Override // defpackage.iwu
    public final boolean c(Object obj) {
        int I;
        int i = 1048575;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean zQ = true;
            if (i2 >= this.h) {
                return true;
            }
            int i4 = this.g[i2];
            int[] iArr = this.a;
            int i5 = iArr[i4];
            int iJ = J(i4);
            int i6 = iArr[i4 + 2];
            int i7 = i6 & 1048575;
            int i8 = 1 << (i6 >>> 20);
            if (i7 != i) {
                if (i7 != 1048575) {
                    i3 = o.getInt(obj, i7);
                }
                i = i7;
            }
            if ((268435456 & iJ) == 0) {
                I = I(iJ);
                if (I != 9 || I == 17) {
                    if (i == 1048575) {
                        zQ = q(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zQ = false;
                    }
                    if (!zQ || o(i4).c(fd10.j(obj, iJ & 1048575))) {
                        i2++;
                    }
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (!s(i5, i4, obj) || o(i4).c(fd10.j(obj, iJ & 1048575))) {
                                i2++;
                            }
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object objJ = fd10.j(obj, iJ & 1048575);
                                this.m.getClass();
                                vzj vzjVar = (vzj) objJ;
                                if (!vzjVar.isEmpty() && ((a730) ((jzj) n(i4)).a.c).getJavaType() == e730.MESSAGE) {
                                    iwu iwuVarA = null;
                                    for (Object obj2 : vzjVar.values()) {
                                        if (iwuVarA == null) {
                                            iwuVarA = pnr.c.a(obj2.getClass());
                                        }
                                        if (!iwuVarA.c(obj2)) {
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    List list = (List) fd10.j(obj, iJ & 1048575);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        iwu iwuVarO = o(i4);
                        for (int i9 = 0; i9 < list.size(); i9++) {
                            if (iwuVarO.c(list.get(i9))) {
                            }
                        }
                    }
                    i2++;
                }
            } else {
                if (i == 1048575 ? q(i4, obj) : (i3 & i8) != 0) {
                    I = I(iJ);
                    if (I != 9) {
                    }
                    if (i == 1048575) {
                        zQ = q(i4, obj);
                    } else if ((i8 & i3) == 0) {
                        zQ = false;
                    }
                    if (!zQ) {
                        continue;
                    }
                    i2++;
                }
            }
            return false;
        }
    }

    @Override // defpackage.iwu
    public final l d() {
        this.j.getClass();
        return ((l) this.e).l();
    }

    @Override // defpackage.iwu
    public final void e(Object obj, kx50 kx50Var) throws CodedOutputStream$OutOfSpaceException {
        kx50Var.getClass();
        db30 db30Var = db30.ASCENDING;
        db30 db30Var2 = db30.DESCENDING;
        int[] iArr = this.a;
        u uVar = this.l;
        if (db30Var == db30Var2) {
            ((ic10) uVar).getClass();
            ((l) obj).unknownFields.e(kx50Var);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iJ = J(length);
                int i = iArr[length];
                switch (I(iJ)) {
                    case 0:
                        if (q(length, obj)) {
                            kx50Var.w(fd10.c.c(iJ & 1048575, obj), i);
                        }
                        break;
                    case 1:
                        if (q(length, obj)) {
                            kx50Var.C(i, fd10.c.d(iJ & 1048575, obj));
                        }
                        break;
                    case 2:
                        if (q(length, obj)) {
                            kx50Var.F(i, fd10.i(obj, iJ & 1048575));
                        }
                        break;
                    case 3:
                        if (q(length, obj)) {
                            kx50Var.N(i, fd10.i(obj, iJ & 1048575));
                        }
                        break;
                    case 4:
                        if (q(length, obj)) {
                            kx50Var.E(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 5:
                        if (q(length, obj)) {
                            kx50Var.B(i, fd10.i(obj, iJ & 1048575));
                        }
                        break;
                    case 6:
                        if (q(length, obj)) {
                            kx50Var.z(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 7:
                        if (q(length, obj)) {
                            kx50Var.r(i, fd10.c.a(iJ & 1048575, obj));
                        }
                        break;
                    case 8:
                        if (q(length, obj)) {
                            M(i, fd10.j(obj, iJ & 1048575), kx50Var);
                        }
                        break;
                    case 9:
                        if (q(length, obj)) {
                            kx50Var.G(i, fd10.j(obj, iJ & 1048575), o(length));
                        }
                        break;
                    case 10:
                        if (q(length, obj)) {
                            kx50Var.v(i, (wr3) fd10.j(obj, iJ & 1048575));
                        }
                        break;
                    case 11:
                        if (q(length, obj)) {
                            kx50Var.M(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 12:
                        if (q(length, obj)) {
                            kx50Var.x(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 13:
                        if (q(length, obj)) {
                            kx50Var.H(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 14:
                        if (q(length, obj)) {
                            kx50Var.I(i, fd10.i(obj, iJ & 1048575));
                        }
                        break;
                    case 15:
                        if (q(length, obj)) {
                            kx50Var.J(i, fd10.h(obj, iJ & 1048575));
                        }
                        break;
                    case 16:
                        if (q(length, obj)) {
                            kx50Var.K(i, fd10.i(obj, iJ & 1048575));
                        }
                        break;
                    case 17:
                        if (q(length, obj)) {
                            kx50Var.D(i, fd10.j(obj, iJ & 1048575), o(length));
                        }
                        break;
                    case 18:
                        t.A(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 19:
                        t.E(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 20:
                        t.H(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 21:
                        t.P(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 22:
                        t.G(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 23:
                        t.D(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 24:
                        t.C(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        t.y(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        t.N(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var);
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        t.I(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, o(length));
                        break;
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        t.z(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var);
                        break;
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        t.O(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 30:
                        t.B(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        t.J(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case 32:
                        t.K(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        t.L(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        t.M(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, false);
                        break;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        t.A(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        t.E(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        t.H(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        t.P(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        t.G(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 40:
                        t.D(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 41:
                        t.C(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        t.y(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        t.O(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 44:
                        t.B(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 45:
                        t.J(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 46:
                        t.K(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 47:
                        t.L(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 48:
                        t.M(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, true);
                        break;
                    case 49:
                        t.F(iArr[length], (List) fd10.j(obj, iJ & 1048575), kx50Var, o(length));
                        break;
                    case 50:
                        L(kx50Var, i, fd10.j(obj, iJ & 1048575), length);
                        break;
                    case 51:
                        if (s(i, length, obj)) {
                            kx50Var.w(((Double) fd10.j(obj, iJ & 1048575)).doubleValue(), i);
                        }
                        break;
                    case 52:
                        if (s(i, length, obj)) {
                            kx50Var.C(i, ((Float) fd10.j(obj, iJ & 1048575)).floatValue());
                        }
                        break;
                    case 53:
                        if (s(i, length, obj)) {
                            kx50Var.F(i, z(iJ & 1048575, obj));
                        }
                        break;
                    case 54:
                        if (s(i, length, obj)) {
                            kx50Var.N(i, z(iJ & 1048575, obj));
                        }
                        break;
                    case 55:
                        if (s(i, length, obj)) {
                            kx50Var.E(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        if (s(i, length, obj)) {
                            kx50Var.B(i, z(iJ & 1048575, obj));
                        }
                        break;
                    case 57:
                        if (s(i, length, obj)) {
                            kx50Var.z(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case 58:
                        if (s(i, length, obj)) {
                            kx50Var.r(i, ((Boolean) fd10.j(obj, iJ & 1048575)).booleanValue());
                        }
                        break;
                    case 59:
                        if (s(i, length, obj)) {
                            M(i, fd10.j(obj, iJ & 1048575), kx50Var);
                        }
                        break;
                    case MapView.DEFAULT_FPS /* 60 */:
                        if (s(i, length, obj)) {
                            kx50Var.G(i, fd10.j(obj, iJ & 1048575), o(length));
                        }
                        break;
                    case 61:
                        if (s(i, length, obj)) {
                            kx50Var.v(i, (wr3) fd10.j(obj, iJ & 1048575));
                        }
                        break;
                    case 62:
                        if (s(i, length, obj)) {
                            kx50Var.M(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case 63:
                        if (s(i, length, obj)) {
                            kx50Var.x(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case 64:
                        if (s(i, length, obj)) {
                            kx50Var.H(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case 65:
                        if (s(i, length, obj)) {
                            kx50Var.I(i, z(iJ & 1048575, obj));
                        }
                        break;
                    case 66:
                        if (s(i, length, obj)) {
                            kx50Var.J(i, y(iJ & 1048575, obj));
                        }
                        break;
                    case 67:
                        if (s(i, length, obj)) {
                            kx50Var.K(i, z(iJ & 1048575, obj));
                        }
                        break;
                    case 68:
                        if (s(i, length, obj)) {
                            kx50Var.D(i, fd10.j(obj, iJ & 1048575), o(length));
                        }
                        break;
                }
            }
            return;
        }
        if (!this.f) {
            K(obj, kx50Var);
            return;
        }
        int length2 = iArr.length;
        for (int i2 = 0; i2 < length2; i2 += 3) {
            int iJ2 = J(i2);
            int i3 = iArr[i2];
            switch (I(iJ2)) {
                case 0:
                    if (q(i2, obj)) {
                        kx50Var.w(fd10.c.c(iJ2 & 1048575, obj), i3);
                    }
                    break;
                case 1:
                    if (q(i2, obj)) {
                        kx50Var.C(i3, fd10.c.d(iJ2 & 1048575, obj));
                    }
                    break;
                case 2:
                    if (q(i2, obj)) {
                        kx50Var.F(i3, fd10.i(obj, iJ2 & 1048575));
                    }
                    break;
                case 3:
                    if (q(i2, obj)) {
                        kx50Var.N(i3, fd10.i(obj, iJ2 & 1048575));
                    }
                    break;
                case 4:
                    if (q(i2, obj)) {
                        kx50Var.E(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 5:
                    if (q(i2, obj)) {
                        kx50Var.B(i3, fd10.i(obj, iJ2 & 1048575));
                    }
                    break;
                case 6:
                    if (q(i2, obj)) {
                        kx50Var.z(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 7:
                    if (q(i2, obj)) {
                        kx50Var.r(i3, fd10.c.a(iJ2 & 1048575, obj));
                    }
                    break;
                case 8:
                    if (q(i2, obj)) {
                        M(i3, fd10.j(obj, iJ2 & 1048575), kx50Var);
                    }
                    break;
                case 9:
                    if (q(i2, obj)) {
                        kx50Var.G(i3, fd10.j(obj, iJ2 & 1048575), o(i2));
                    }
                    break;
                case 10:
                    if (q(i2, obj)) {
                        kx50Var.v(i3, (wr3) fd10.j(obj, iJ2 & 1048575));
                    }
                    break;
                case 11:
                    if (q(i2, obj)) {
                        kx50Var.M(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 12:
                    if (q(i2, obj)) {
                        kx50Var.x(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 13:
                    if (q(i2, obj)) {
                        kx50Var.H(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 14:
                    if (q(i2, obj)) {
                        kx50Var.I(i3, fd10.i(obj, iJ2 & 1048575));
                    }
                    break;
                case 15:
                    if (q(i2, obj)) {
                        kx50Var.J(i3, fd10.h(obj, iJ2 & 1048575));
                    }
                    break;
                case 16:
                    if (q(i2, obj)) {
                        kx50Var.K(i3, fd10.i(obj, iJ2 & 1048575));
                    }
                    break;
                case 17:
                    if (q(i2, obj)) {
                        kx50Var.D(i3, fd10.j(obj, iJ2 & 1048575), o(i2));
                    }
                    break;
                case 18:
                    t.A(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 19:
                    t.E(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 20:
                    t.H(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 21:
                    t.P(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 22:
                    t.G(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 23:
                    t.D(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 24:
                    t.C(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    t.y(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    t.N(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var);
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    t.I(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, o(i2));
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    t.z(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var);
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    t.O(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 30:
                    t.B(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    t.J(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case 32:
                    t.K(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    t.L(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    t.M(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, false);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    t.A(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    t.E(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    t.H(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    t.P(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    t.G(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 40:
                    t.D(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 41:
                    t.C(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    t.y(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    t.O(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 44:
                    t.B(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 45:
                    t.J(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 46:
                    t.K(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 47:
                    t.L(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 48:
                    t.M(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, true);
                    break;
                case 49:
                    t.F(iArr[i2], (List) fd10.j(obj, iJ2 & 1048575), kx50Var, o(i2));
                    break;
                case 50:
                    L(kx50Var, i3, fd10.j(obj, iJ2 & 1048575), i2);
                    break;
                case 51:
                    if (s(i3, i2, obj)) {
                        kx50Var.w(((Double) fd10.j(obj, iJ2 & 1048575)).doubleValue(), i3);
                    }
                    break;
                case 52:
                    if (s(i3, i2, obj)) {
                        kx50Var.C(i3, ((Float) fd10.j(obj, iJ2 & 1048575)).floatValue());
                    }
                    break;
                case 53:
                    if (s(i3, i2, obj)) {
                        kx50Var.F(i3, z(iJ2 & 1048575, obj));
                    }
                    break;
                case 54:
                    if (s(i3, i2, obj)) {
                        kx50Var.N(i3, z(iJ2 & 1048575, obj));
                    }
                    break;
                case 55:
                    if (s(i3, i2, obj)) {
                        kx50Var.E(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (s(i3, i2, obj)) {
                        kx50Var.B(i3, z(iJ2 & 1048575, obj));
                    }
                    break;
                case 57:
                    if (s(i3, i2, obj)) {
                        kx50Var.z(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case 58:
                    if (s(i3, i2, obj)) {
                        kx50Var.r(i3, ((Boolean) fd10.j(obj, iJ2 & 1048575)).booleanValue());
                    }
                    break;
                case 59:
                    if (s(i3, i2, obj)) {
                        M(i3, fd10.j(obj, iJ2 & 1048575), kx50Var);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (s(i3, i2, obj)) {
                        kx50Var.G(i3, fd10.j(obj, iJ2 & 1048575), o(i2));
                    }
                    break;
                case 61:
                    if (s(i3, i2, obj)) {
                        kx50Var.v(i3, (wr3) fd10.j(obj, iJ2 & 1048575));
                    }
                    break;
                case 62:
                    if (s(i3, i2, obj)) {
                        kx50Var.M(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case 63:
                    if (s(i3, i2, obj)) {
                        kx50Var.x(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case 64:
                    if (s(i3, i2, obj)) {
                        kx50Var.H(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case 65:
                    if (s(i3, i2, obj)) {
                        kx50Var.I(i3, z(iJ2 & 1048575, obj));
                    }
                    break;
                case 66:
                    if (s(i3, i2, obj)) {
                        kx50Var.J(i3, y(iJ2 & 1048575, obj));
                    }
                    break;
                case 67:
                    if (s(i3, i2, obj)) {
                        kx50Var.K(i3, z(iJ2 & 1048575, obj));
                    }
                    break;
                case 68:
                    if (s(i3, i2, obj)) {
                        kx50Var.D(i3, fd10.j(obj, iJ2 & 1048575), o(i2));
                    }
                    break;
            }
        }
        ((ic10) uVar).getClass();
        ((l) obj).unknownFields.e(kx50Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[PHI: r3
  0x00d7: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f0, B:41:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.iwu
    public final int f(l lVar) {
        int i;
        int iA;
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
                    iA = cwg.a(Double.doubleToLongBits(fd10.c.c(j, lVar)));
                    i3 = iA + i;
                    break;
                case 1:
                    i = i3 * 53;
                    iA = Float.floatToIntBits(fd10.c.d(j, lVar));
                    i3 = iA + i;
                    break;
                case 2:
                    i = i3 * 53;
                    iA = cwg.a(fd10.i(lVar, j));
                    i3 = iA + i;
                    break;
                case 3:
                    i = i3 * 53;
                    iA = cwg.a(fd10.i(lVar, j));
                    i3 = iA + i;
                    break;
                case 4:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 5:
                    i = i3 * 53;
                    iA = cwg.a(fd10.i(lVar, j));
                    i3 = iA + i;
                    break;
                case 6:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 7:
                    i2 = i3 * 53;
                    boolean zA = fd10.c.a(j, lVar);
                    Charset charset = cwg.a;
                    if (zA) {
                        i6 = 1231;
                    }
                    i3 = i6 + i2;
                    break;
                case 8:
                    i = i3 * 53;
                    iA = ((String) fd10.j(lVar, j)).hashCode();
                    i3 = iA + i;
                    break;
                case 9:
                    Object objJ = fd10.j(lVar, j);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i3 = (i3 * 53) + iHashCode;
                    break;
                case 10:
                    i = i3 * 53;
                    iA = fd10.j(lVar, j).hashCode();
                    i3 = iA + i;
                    break;
                case 11:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 12:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 13:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 14:
                    i = i3 * 53;
                    iA = cwg.a(fd10.i(lVar, j));
                    i3 = iA + i;
                    break;
                case 15:
                    i = i3 * 53;
                    iA = fd10.h(lVar, j);
                    i3 = iA + i;
                    break;
                case 16:
                    i = i3 * 53;
                    iA = cwg.a(fd10.i(lVar, j));
                    i3 = iA + i;
                    break;
                case 17:
                    Object objJ2 = fd10.j(lVar, j);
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
                    iA = fd10.j(lVar, j).hashCode();
                    i3 = iA + i;
                    break;
                case 50:
                    i = i3 * 53;
                    iA = fd10.j(lVar, j).hashCode();
                    i3 = iA + i;
                    break;
                case 51:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(Double.doubleToLongBits(((Double) fd10.j(lVar, j)).doubleValue()));
                        i3 = iA + i;
                    }
                    break;
                case 52:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = Float.floatToIntBits(((Float) fd10.j(lVar, j)).floatValue());
                        i3 = iA + i;
                    }
                    break;
                case 53:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(z(j, lVar));
                        i3 = iA + i;
                    }
                    break;
                case 54:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(z(j, lVar));
                        i3 = iA + i;
                    }
                    break;
                case 55:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(z(j, lVar));
                        i3 = iA + i;
                    }
                    break;
                case 57:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case 58:
                    if (s(i5, i4, lVar)) {
                        i2 = i3 * 53;
                        boolean zBooleanValue = ((Boolean) fd10.j(lVar, j)).booleanValue();
                        Charset charset2 = cwg.a;
                        if (zBooleanValue) {
                            i6 = 1231;
                        }
                        i3 = i6 + i2;
                    }
                    break;
                case 59:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = ((String) fd10.j(lVar, j)).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = fd10.j(lVar, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case 61:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = fd10.j(lVar, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
                case 62:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case 63:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case 64:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case 65:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(z(j, lVar));
                        i3 = iA + i;
                    }
                    break;
                case 66:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = y(j, lVar);
                        i3 = iA + i;
                    }
                    break;
                case 67:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = cwg.a(z(j, lVar));
                        i3 = iA + i;
                    }
                    break;
                case 68:
                    if (s(i5, i4, lVar)) {
                        i = i3 * 53;
                        iA = fd10.j(lVar, j).hashCode();
                        i3 = iA + i;
                    }
                    break;
            }
        }
        ((ic10) this.l).getClass();
        return lVar.unknownFields.hashCode() + (i3 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // defpackage.iwu
    public final boolean g(l lVar, l lVar2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i = 0;
        while (true) {
            boolean zX = true;
            if (i < length) {
                int iJ = J(i);
                long j = iJ & 1048575;
                switch (I(iJ)) {
                    case 0:
                        if (!j(lVar, lVar2, i)) {
                            zX = false;
                        } else {
                            dd10 dd10Var = fd10.c;
                            if (Double.doubleToLongBits(dd10Var.c(j, lVar)) != Double.doubleToLongBits(dd10Var.c(j, lVar2))) {
                                zX = false;
                            }
                        }
                        break;
                    case 1:
                        if (!j(lVar, lVar2, i)) {
                            zX = false;
                        } else {
                            dd10 dd10Var2 = fd10.c;
                            if (Float.floatToIntBits(dd10Var2.d(j, lVar)) != Float.floatToIntBits(dd10Var2.d(j, lVar2))) {
                                zX = false;
                            }
                        }
                        break;
                    case 2:
                        if (!j(lVar, lVar2, i) || fd10.i(lVar, j) != fd10.i(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 3:
                        if (!j(lVar, lVar2, i) || fd10.i(lVar, j) != fd10.i(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 4:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 5:
                        if (!j(lVar, lVar2, i) || fd10.i(lVar, j) != fd10.i(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 6:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 7:
                        if (!j(lVar, lVar2, i)) {
                            zX = false;
                        } else {
                            dd10 dd10Var3 = fd10.c;
                            if (dd10Var3.a(j, lVar) != dd10Var3.a(j, lVar2)) {
                                zX = false;
                            }
                        }
                        break;
                    case 8:
                        if (!j(lVar, lVar2, i) || !t.x(fd10.j(lVar, j), fd10.j(lVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 9:
                        if (!j(lVar, lVar2, i) || !t.x(fd10.j(lVar, j), fd10.j(lVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 10:
                        if (!j(lVar, lVar2, i) || !t.x(fd10.j(lVar, j), fd10.j(lVar2, j))) {
                            zX = false;
                        }
                        break;
                    case 11:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 12:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 13:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 14:
                        if (!j(lVar, lVar2, i) || fd10.i(lVar, j) != fd10.i(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 15:
                        if (!j(lVar, lVar2, i) || fd10.h(lVar, j) != fd10.h(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 16:
                        if (!j(lVar, lVar2, i) || fd10.i(lVar, j) != fd10.i(lVar2, j)) {
                            zX = false;
                        }
                        break;
                    case 17:
                        if (!j(lVar, lVar2, i) || !t.x(fd10.j(lVar, j), fd10.j(lVar2, j))) {
                            zX = false;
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
                        zX = t.x(fd10.j(lVar, j), fd10.j(lVar2, j));
                        break;
                    case 50:
                        zX = t.x(fd10.j(lVar, j), fd10.j(lVar2, j));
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
                        if (fd10.h(lVar, j2) != fd10.h(lVar2, j2) || !t.x(fd10.j(lVar, j), fd10.j(lVar2, j))) {
                            zX = false;
                        }
                        break;
                }
                if (zX) {
                    i += 3;
                }
            } else {
                ic10 ic10Var = (ic10) this.l;
                ic10Var.getClass();
                v vVar = lVar.unknownFields;
                ic10Var.getClass();
                if (vVar.equals(lVar2.unknownFields)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:222:0x0611 A[PHI: r7
  0x0611: PHI (r7v3 int) = 
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v8 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v11 int)
  (r7v2 int)
  (r7v12 int)
  (r7v2 int)
  (r7v13 int)
  (r7v2 int)
  (r7v14 int)
  (r7v2 int)
  (r7v15 int)
  (r7v2 int)
  (r7v16 int)
  (r7v2 int)
  (r7v17 int)
  (r7v2 int)
  (r7v18 int)
  (r7v2 int)
  (r7v19 int)
  (r7v2 int)
  (r7v20 int)
  (r7v2 int)
  (r7v21 int)
  (r7v2 int)
  (r7v22 int)
  (r7v2 int)
  (r7v23 int)
  (r7v2 int)
  (r7v24 int)
  (r7v2 int)
  (r7v25 int)
  (r7v26 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v32 int)
  (r7v2 int)
  (r7v2 int)
  (r7v33 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v2 int)
  (r7v40 int)
  (r7v2 int)
 binds: [B:216:0x05f8, B:384:0x0a69, B:381:0x0a4b, B:382:0x0a4d, B:378:0x0a3b, B:375:0x0a29, B:372:0x0a17, B:369:0x0a0c, B:366:0x0a00, B:363:0x09e9, B:360:0x09d0, B:357:0x09bc, B:348:0x0963, B:333:0x08ce, B:334:0x08d0, B:330:0x08b8, B:331:0x08ba, B:327:0x08a2, B:328:0x08a4, B:324:0x088c, B:325:0x088e, B:321:0x0876, B:322:0x0878, B:318:0x0860, B:319:0x0862, B:315:0x084a, B:316:0x084c, B:312:0x0834, B:313:0x0836, B:309:0x081c, B:310:0x081e, B:306:0x0806, B:307:0x0808, B:303:0x07f0, B:304:0x07f2, B:300:0x07da, B:301:0x07dc, B:297:0x07c4, B:298:0x07c6, B:294:0x07ae, B:295:0x07b0, B:292:0x07a1, B:283:0x0760, B:280:0x0753, B:277:0x073f, B:274:0x072b, B:271:0x0717, B:268:0x070b, B:265:0x06ff, B:260:0x06ee, B:257:0x06da, B:253:0x06c2, B:250:0x06a2, B:251:0x06a4, B:247:0x0690, B:244:0x067d, B:241:0x066a, B:238:0x065e, B:234:0x064f, B:230:0x0636, B:226:0x061b, B:221:0x0610, B:219:0x0600] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.iwu
    public final int h(l lVar) {
        u uVar;
        int i;
        int iH;
        int iJ;
        int iF;
        int iG;
        int iA;
        int iH2;
        int i2;
        char c;
        int iH3;
        int iJ2;
        int iE;
        int iH4;
        int iJ3;
        int iD;
        int iH5;
        int iG2;
        int iD2;
        int iE2;
        u uVar2 = this.l;
        yzj yzjVar = this.m;
        int i3 = 1048575;
        Unsafe unsafe = o;
        int i4 = 1;
        boolean z = this.f;
        int[] iArr = this.a;
        if (!z) {
            int i5 = 1048575;
            int i6 = 0;
            int iC = 0;
            int i7 = 0;
            while (i6 < iArr.length) {
                int iJ4 = J(i6);
                int i8 = iArr[i6];
                int I = I(iJ4);
                if (I <= 17) {
                    int i9 = iArr[i6 + 2];
                    int i10 = i9 & 1048575;
                    i = 1 << (i9 >>> 20);
                    uVar = uVar2;
                    if (i10 != i5) {
                        i7 = unsafe.getInt(lVar, i10);
                        i5 = i10;
                    }
                } else {
                    uVar = uVar2;
                    i = 0;
                }
                long j = iJ4 & 1048575;
                switch (I) {
                    case 0:
                        if ((i7 & i) != 0) {
                            iC = coi.c(i8, 8, iC);
                        }
                        break;
                    case 1:
                        if ((i7 & i) != 0) {
                            iC = coi.c(i8, 4, iC);
                        }
                        break;
                    case 2:
                        if ((i7 & i) != 0) {
                            long j2 = unsafe.getLong(lVar, j);
                            iH = ls4.h(i8);
                            iJ = ls4.j(j2);
                            iF = iJ + iH;
                            iC += iF;
                        }
                        break;
                    case 3:
                        if ((i7 & i) != 0) {
                            long j3 = unsafe.getLong(lVar, j);
                            iH = ls4.h(i8);
                            iJ = ls4.j(j3);
                            iF = iJ + iH;
                            iC += iF;
                        }
                        break;
                    case 4:
                        if ((i7 & i) != 0) {
                            iF = ls4.f(unsafe.getInt(lVar, j)) + ls4.h(i8);
                            iC += iF;
                        }
                        break;
                    case 5:
                        if ((i7 & i) != 0) {
                            iF = ls4.d(i8);
                            iC += iF;
                        }
                        break;
                    case 6:
                        if ((i7 & i) != 0) {
                            iF = ls4.c(i8);
                            iC += iF;
                        }
                        break;
                    case 7:
                        if ((i7 & i) != 0) {
                            iC = coi.c(i8, 1, iC);
                        }
                        break;
                    case 8:
                        if ((i7 & i) != 0) {
                            Object object = unsafe.getObject(lVar, j);
                            if (object instanceof wr3) {
                                int iH6 = ls4.h(i8);
                                int size = ((wr3) object).size();
                                iG = coi.d(size, size, iH6, iC);
                            } else {
                                iG = ls4.g((String) object) + ls4.h(i8) + iC;
                            }
                            iC = iG;
                        }
                        break;
                    case 9:
                        if ((i7 & i) != 0) {
                            Object object2 = unsafe.getObject(lVar, j);
                            iwu iwuVarO = o(i6);
                            Class cls = t.a;
                            int iH7 = ls4.h(i8);
                            int iA2 = ((a) object2).a(iwuVarO);
                            iC = coi.d(iA2, iA2, iH7, iC);
                        }
                        break;
                    case 10:
                        if ((i7 & i) != 0) {
                            iA = ls4.a(i8, (wr3) unsafe.getObject(lVar, j));
                            iC += iA;
                        }
                        break;
                    case 11:
                        if ((i7 & i) != 0) {
                            int i11 = unsafe.getInt(lVar, j);
                            iH2 = ls4.h(i8);
                            i2 = ls4.i(i11);
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 12:
                        if ((i7 & i) != 0) {
                            int i12 = unsafe.getInt(lVar, j);
                            iH2 = ls4.h(i8);
                            i2 = ls4.f(i12);
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 13:
                        if ((i7 & i) != 0) {
                            iC = coi.c(i8, 4, iC);
                        }
                        break;
                    case 14:
                        if ((i7 & i) != 0) {
                            c = '\b';
                            iC = coi.c(i8, 8, iC);
                        }
                        break;
                    case 15:
                        if ((i7 & i) != 0) {
                            int i13 = unsafe.getInt(lVar, j);
                            iH2 = ls4.h(i8);
                            i2 = ls4.i((i13 >> 31) ^ (i13 << 1));
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 16:
                        if ((i7 & i) != 0) {
                            long j4 = unsafe.getLong(lVar, j);
                            iH3 = ls4.h(i8);
                            iJ2 = ls4.j((j4 >> 63) ^ (j4 << 1));
                            iA = iJ2 + iH3;
                            iC += iA;
                        }
                        break;
                    case 17:
                        if ((i7 & i) != 0) {
                            iA = ls4.e(i8, (a) unsafe.getObject(lVar, j), o(i6));
                            iC += iA;
                        }
                        break;
                    case 18:
                        iA = t.f(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 19:
                        iA = t.d(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 20:
                        iA = t.j(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 21:
                        iA = t.t(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 22:
                        iA = t.h(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 23:
                        iA = t.f(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 24:
                        iA = t.d(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        List list = (List) unsafe.getObject(lVar, j);
                        Class cls2 = t.a;
                        int size2 = list.size();
                        iC += size2 == 0 ? 0 : (ls4.h(i8) + 1) * size2;
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        iA = t.q(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        iA = t.l(i8, (List) unsafe.getObject(lVar, j), o(i6));
                        iC += iA;
                        break;
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        iA = t.a(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        iA = t.r(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 30:
                        iA = t.b(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        iA = t.d(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case 32:
                        iA = t.f(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        iA = t.m(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        iA = t.o(i8, (List) unsafe.getObject(lVar, j));
                        iC += iA;
                        break;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        int iG3 = t.g((List) unsafe.getObject(lVar, j));
                        if (iG3 > 0) {
                            iC = coi.d(iG3, ls4.h(i8), iG3, iC);
                        }
                        break;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        int iE3 = t.e((List) unsafe.getObject(lVar, j));
                        if (iE3 > 0) {
                            iC = coi.d(iE3, ls4.h(i8), iE3, iC);
                        }
                        break;
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        int iK = t.k((List) unsafe.getObject(lVar, j));
                        if (iK > 0) {
                            iC = coi.d(iK, ls4.h(i8), iK, iC);
                        }
                        break;
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        int iU = t.u((List) unsafe.getObject(lVar, j));
                        if (iU > 0) {
                            iC = coi.d(iU, ls4.h(i8), iU, iC);
                        }
                        break;
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        int i14 = t.i((List) unsafe.getObject(lVar, j));
                        if (i14 > 0) {
                            iC = coi.d(i14, ls4.h(i8), i14, iC);
                        }
                        break;
                    case 40:
                        int iG4 = t.g((List) unsafe.getObject(lVar, j));
                        if (iG4 > 0) {
                            iC = coi.d(iG4, ls4.h(i8), iG4, iC);
                        }
                        break;
                    case 41:
                        int iE4 = t.e((List) unsafe.getObject(lVar, j));
                        if (iE4 > 0) {
                            iC = coi.d(iE4, ls4.h(i8), iE4, iC);
                        }
                        break;
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        List list2 = (List) unsafe.getObject(lVar, j);
                        Class cls3 = t.a;
                        int size3 = list2.size();
                        if (size3 > 0) {
                            iC = coi.d(size3, ls4.h(i8), size3, iC);
                        }
                        break;
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        int iS = t.s((List) unsafe.getObject(lVar, j));
                        if (iS > 0) {
                            iC = coi.d(iS, ls4.h(i8), iS, iC);
                        }
                        break;
                    case 44:
                        int iC2 = t.c((List) unsafe.getObject(lVar, j));
                        if (iC2 > 0) {
                            iC = coi.d(iC2, ls4.h(i8), iC2, iC);
                        }
                        break;
                    case 45:
                        int iE5 = t.e((List) unsafe.getObject(lVar, j));
                        if (iE5 > 0) {
                            iC = coi.d(iE5, ls4.h(i8), iE5, iC);
                        }
                        break;
                    case 46:
                        int iG5 = t.g((List) unsafe.getObject(lVar, j));
                        if (iG5 > 0) {
                            iC = coi.d(iG5, ls4.h(i8), iG5, iC);
                        }
                        break;
                    case 47:
                        int iN = t.n((List) unsafe.getObject(lVar, j));
                        if (iN > 0) {
                            iC = coi.d(iN, ls4.h(i8), iN, iC);
                        }
                        break;
                    case 48:
                        int iP = t.p((List) unsafe.getObject(lVar, j));
                        if (iP > 0) {
                            iC = coi.d(iP, ls4.h(i8), iP, iC);
                        }
                        break;
                    case 49:
                        List list3 = (List) unsafe.getObject(lVar, j);
                        iwu iwuVarO2 = o(i6);
                        Class cls4 = t.a;
                        int size4 = list3.size();
                        if (size4 == 0) {
                            iE = 0;
                        } else {
                            iE = 0;
                            for (int i15 = 0; i15 < size4; i15++) {
                                iE += ls4.e(i8, (a) list3.get(i15), iwuVarO2);
                            }
                        }
                        iC += iE;
                        break;
                    case 50:
                        Object object3 = unsafe.getObject(lVar, j);
                        Object objN = n(i6);
                        yzjVar.getClass();
                        iA = yzj.a(i8, object3, objN);
                        iC += iA;
                        break;
                    case 51:
                        if (s(i8, i6, lVar)) {
                            c = '\b';
                            iC = coi.c(i8, 8, iC);
                        }
                        break;
                    case 52:
                        if (s(i8, i6, lVar)) {
                            iC = coi.c(i8, 4, iC);
                        }
                        break;
                    case 53:
                        if (s(i8, i6, lVar)) {
                            long jZ = z(j, lVar);
                            iH3 = ls4.h(i8);
                            iJ2 = ls4.j(jZ);
                            iA = iJ2 + iH3;
                            iC += iA;
                        }
                        break;
                    case 54:
                        if (s(i8, i6, lVar)) {
                            long jZ2 = z(j, lVar);
                            iH3 = ls4.h(i8);
                            iJ2 = ls4.j(jZ2);
                            iA = iJ2 + iH3;
                            iC += iA;
                        }
                        break;
                    case 55:
                        if (s(i8, i6, lVar)) {
                            int iY = y(j, lVar);
                            iH2 = ls4.h(i8);
                            i2 = ls4.f(iY);
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        if (s(i8, i6, lVar)) {
                            iA = ls4.d(i8);
                            iC += iA;
                        }
                        break;
                    case 57:
                        if (s(i8, i6, lVar)) {
                            iA = ls4.c(i8);
                            iC += iA;
                        }
                        break;
                    case 58:
                        if (s(i8, i6, lVar)) {
                            iC = coi.c(i8, 1, iC);
                        }
                        break;
                    case 59:
                        if (s(i8, i6, lVar)) {
                            Object object4 = unsafe.getObject(lVar, j);
                            if (object4 instanceof wr3) {
                                int iH8 = ls4.h(i8);
                                int size5 = ((wr3) object4).size();
                                iG = coi.d(size5, size5, iH8, iC);
                            } else {
                                iG = ls4.g((String) object4) + ls4.h(i8) + iC;
                            }
                            iC = iG;
                        }
                        break;
                    case MapView.DEFAULT_FPS /* 60 */:
                        if (s(i8, i6, lVar)) {
                            Object object5 = unsafe.getObject(lVar, j);
                            iwu iwuVarO3 = o(i6);
                            Class cls5 = t.a;
                            int iH9 = ls4.h(i8);
                            int iA3 = ((a) object5).a(iwuVarO3);
                            iC = coi.d(iA3, iA3, iH9, iC);
                        }
                        break;
                    case 61:
                        if (s(i8, i6, lVar)) {
                            iA = ls4.a(i8, (wr3) unsafe.getObject(lVar, j));
                            iC += iA;
                        }
                        break;
                    case 62:
                        if (s(i8, i6, lVar)) {
                            int iY2 = y(j, lVar);
                            iH2 = ls4.h(i8);
                            i2 = ls4.i(iY2);
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 63:
                        if (s(i8, i6, lVar)) {
                            int iY3 = y(j, lVar);
                            iH2 = ls4.h(i8);
                            i2 = ls4.f(iY3);
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 64:
                        if (s(i8, i6, lVar)) {
                            iC = coi.c(i8, 4, iC);
                        }
                        break;
                    case 65:
                        if (s(i8, i6, lVar)) {
                            c = '\b';
                            iC = coi.c(i8, 8, iC);
                        }
                        break;
                    case 66:
                        if (s(i8, i6, lVar)) {
                            int iY4 = y(j, lVar);
                            iH2 = ls4.h(i8);
                            i2 = ls4.i((iY4 >> 31) ^ (iY4 << 1));
                            iA = i2 + iH2;
                            iC += iA;
                        }
                        break;
                    case 67:
                        if (s(i8, i6, lVar)) {
                            long jZ3 = z(j, lVar);
                            iH3 = ls4.h(i8);
                            iJ2 = ls4.j((jZ3 >> 63) ^ (jZ3 << 1));
                            iA = iJ2 + iH3;
                            iC += iA;
                        }
                        break;
                    case 68:
                        if (s(i8, i6, lVar)) {
                            iA = ls4.e(i8, (a) unsafe.getObject(lVar, j), o(i6));
                            iC += iA;
                        }
                        break;
                    default:
                        break;
                }
                i6 += 3;
                uVar2 = uVar;
            }
            ((ic10) uVar2).getClass();
            return lVar.unknownFields.b() + iC;
        }
        int i16 = 0;
        int iC3 = 0;
        while (i16 < iArr.length) {
            int iJ5 = J(i16);
            int I2 = I(iJ5);
            int i17 = iArr[i16];
            int i18 = i3;
            long j5 = iJ5 & i3;
            if (I2 >= wvc.DOUBLE_LIST_PACKED.id() && I2 <= wvc.SINT64_LIST_PACKED.id()) {
                int i19 = iArr[i16 + 2];
            }
            switch (I2) {
                case 0:
                    if (q(i16, lVar)) {
                        iC3 = coi.c(i17, 8, iC3);
                    }
                    break;
                case 1:
                    if (q(i16, lVar)) {
                        iC3 = coi.c(i17, 4, iC3);
                    }
                    break;
                case 2:
                    if (q(i16, lVar)) {
                        long jI = fd10.i(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j(jI);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 3:
                    if (q(i16, lVar)) {
                        long jI2 = fd10.i(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j(jI2);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 4:
                    if (q(i16, lVar)) {
                        int iH10 = fd10.h(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.f(iH10);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 5:
                    if (q(i16, lVar)) {
                        iD = ls4.d(i17);
                        iC3 += iD;
                    }
                    break;
                case 6:
                    if (q(i16, lVar)) {
                        iD = ls4.c(i17);
                        iC3 += iD;
                    }
                    break;
                case 7:
                    int i20 = i4;
                    if (q(i16, lVar)) {
                        iC3 = coi.c(i17, i20, iC3);
                    }
                    break;
                case 8:
                    if (q(i16, lVar)) {
                        Object objJ = fd10.j(lVar, j5);
                        if (objJ instanceof wr3) {
                            int iH11 = ls4.h(i17);
                            int size6 = ((wr3) objJ).size();
                            iD2 = coi.d(size6, size6, iH11, iC3);
                            iC3 = iD2;
                        } else {
                            iH5 = ls4.h(i17);
                            iG2 = ls4.g((String) objJ);
                            iC3 = iG2 + iH5 + iC3;
                        }
                    }
                    break;
                case 9:
                    if (q(i16, lVar)) {
                        Object objJ2 = fd10.j(lVar, j5);
                        iwu iwuVarO4 = o(i16);
                        Class cls6 = t.a;
                        int iH12 = ls4.h(i17);
                        int iA4 = ((a) objJ2).a(iwuVarO4);
                        iC3 = coi.d(iA4, iA4, iH12, iC3);
                    }
                    break;
                case 10:
                    if (q(i16, lVar)) {
                        iD = ls4.a(i17, (wr3) fd10.j(lVar, j5));
                        iC3 += iD;
                    }
                    break;
                case 11:
                    if (q(i16, lVar)) {
                        int iH13 = fd10.h(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.i(iH13);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 12:
                    if (q(i16, lVar)) {
                        int iH14 = fd10.h(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.f(iH14);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 13:
                    if (q(i16, lVar)) {
                        iC3 = coi.c(i17, 4, iC3);
                    }
                    break;
                case 14:
                    if (q(i16, lVar)) {
                        iC3 = coi.c(i17, 8, iC3);
                    }
                    break;
                case 15:
                    if (q(i16, lVar)) {
                        int iH15 = fd10.h(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.i((iH15 >> 31) ^ (iH15 << 1));
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 16:
                    int i21 = i4;
                    if (q(i16, lVar)) {
                        long jI3 = fd10.i(lVar, j5);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j((jI3 >> 63) ^ (jI3 << i21));
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 17:
                    if (q(i16, lVar)) {
                        iD = ls4.e(i17, (a) fd10.j(lVar, j5), o(i16));
                        iC3 += iD;
                    }
                    break;
                case 18:
                    iD = t.f(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 19:
                    iD = t.d(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 20:
                    iD = t.j(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 21:
                    iD = t.t(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 22:
                    iD = t.h(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 23:
                    iD = t.f(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 24:
                    iD = t.d(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) fd10.j(lVar, j5);
                    Class cls7 = t.a;
                    int size7 = list4.size();
                    iD = size7 == 0 ? 0 : (ls4.h(i17) + 1) * size7;
                    iC3 += iD;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    iD = t.q(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    iD = t.l(i17, (List) fd10.j(lVar, j5), o(i16));
                    iC3 += iD;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    iD = t.a(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    iD = t.r(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 30:
                    iD = t.b(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    iD = t.d(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case 32:
                    iD = t.f(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    iD = t.m(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    iD = t.o(i17, (List) fd10.j(lVar, j5));
                    iC3 += iD;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    int iG6 = t.g((List) unsafe.getObject(lVar, j5));
                    if (iG6 > 0) {
                        iC3 = coi.d(iG6, ls4.h(i17), iG6, iC3);
                    }
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    int iE6 = t.e((List) unsafe.getObject(lVar, j5));
                    if (iE6 > 0) {
                        iC3 = coi.d(iE6, ls4.h(i17), iE6, iC3);
                    }
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    int iK2 = t.k((List) unsafe.getObject(lVar, j5));
                    if (iK2 > 0) {
                        iC3 = coi.d(iK2, ls4.h(i17), iK2, iC3);
                    }
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    int iU2 = t.u((List) unsafe.getObject(lVar, j5));
                    if (iU2 > 0) {
                        iC3 = coi.d(iU2, ls4.h(i17), iU2, iC3);
                    }
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    int i22 = t.i((List) unsafe.getObject(lVar, j5));
                    if (i22 > 0) {
                        iC3 = coi.d(i22, ls4.h(i17), i22, iC3);
                    }
                    break;
                case 40:
                    int iG7 = t.g((List) unsafe.getObject(lVar, j5));
                    if (iG7 > 0) {
                        iC3 = coi.d(iG7, ls4.h(i17), iG7, iC3);
                    }
                    break;
                case 41:
                    int iE7 = t.e((List) unsafe.getObject(lVar, j5));
                    if (iE7 > 0) {
                        iC3 = coi.d(iE7, ls4.h(i17), iE7, iC3);
                    }
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list5 = (List) unsafe.getObject(lVar, j5);
                    Class cls8 = t.a;
                    int size8 = list5.size();
                    if (size8 > 0) {
                        iC3 = coi.d(size8, ls4.h(i17), size8, iC3);
                    }
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    int iS2 = t.s((List) unsafe.getObject(lVar, j5));
                    if (iS2 > 0) {
                        iC3 = coi.d(iS2, ls4.h(i17), iS2, iC3);
                    }
                    break;
                case 44:
                    int iC4 = t.c((List) unsafe.getObject(lVar, j5));
                    if (iC4 > 0) {
                        iC3 = coi.d(iC4, ls4.h(i17), iC4, iC3);
                    }
                    break;
                case 45:
                    int iE8 = t.e((List) unsafe.getObject(lVar, j5));
                    if (iE8 > 0) {
                        iC3 = coi.d(iE8, ls4.h(i17), iE8, iC3);
                    }
                    break;
                case 46:
                    int iG8 = t.g((List) unsafe.getObject(lVar, j5));
                    if (iG8 > 0) {
                        iC3 = coi.d(iG8, ls4.h(i17), iG8, iC3);
                    }
                    break;
                case 47:
                    int iN2 = t.n((List) unsafe.getObject(lVar, j5));
                    if (iN2 > 0) {
                        iC3 = coi.d(iN2, ls4.h(i17), iN2, iC3);
                    }
                    break;
                case 48:
                    int iP2 = t.p((List) unsafe.getObject(lVar, j5));
                    if (iP2 > 0) {
                        iC3 = coi.d(iP2, ls4.h(i17), iP2, iC3);
                    }
                    break;
                case 49:
                    List list6 = (List) fd10.j(lVar, j5);
                    iwu iwuVarO5 = o(i16);
                    Class cls9 = t.a;
                    int size9 = list6.size();
                    if (size9 == 0) {
                        iE2 = 0;
                    } else {
                        int i23 = 0;
                        iE2 = 0;
                        while (i23 < size9) {
                            iE2 = ls4.e(i17, (a) list6.get(i23), iwuVarO5) + iE2;
                            i23++;
                            i4 = i4;
                        }
                    }
                    iC3 = iE2 + iC3;
                    break;
                case 50:
                    Object objJ3 = fd10.j(lVar, j5);
                    Object objN2 = n(i16);
                    yzjVar.getClass();
                    iD = yzj.a(i17, objJ3, objN2);
                    iC3 += iD;
                    break;
                case 51:
                    if (s(i17, i16, lVar)) {
                        iC3 = coi.c(i17, 8, iC3);
                    }
                    break;
                case 52:
                    if (s(i17, i16, lVar)) {
                        iC3 = coi.c(i17, 4, iC3);
                    }
                    break;
                case 53:
                    if (s(i17, i16, lVar)) {
                        long jZ4 = z(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j(jZ4);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 54:
                    if (s(i17, i16, lVar)) {
                        long jZ5 = z(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j(jZ5);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 55:
                    if (s(i17, i16, lVar)) {
                        int iY5 = y(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.f(iY5);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (s(i17, i16, lVar)) {
                        iD = ls4.d(i17);
                        iC3 += iD;
                    }
                    break;
                case 57:
                    if (s(i17, i16, lVar)) {
                        iD = ls4.c(i17);
                        iC3 += iD;
                    }
                    break;
                case 58:
                    if (s(i17, i16, lVar)) {
                        iC3 = coi.c(i17, i4, iC3);
                    }
                    break;
                case 59:
                    if (s(i17, i16, lVar)) {
                        Object objJ4 = fd10.j(lVar, j5);
                        if (objJ4 instanceof wr3) {
                            int iH16 = ls4.h(i17);
                            int size10 = ((wr3) objJ4).size();
                            iD2 = coi.d(size10, size10, iH16, iC3);
                            iC3 = iD2;
                        } else {
                            iH5 = ls4.h(i17);
                            iG2 = ls4.g((String) objJ4);
                            iC3 = iG2 + iH5 + iC3;
                        }
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (s(i17, i16, lVar)) {
                        Object objJ5 = fd10.j(lVar, j5);
                        iwu iwuVarO6 = o(i16);
                        Class cls10 = t.a;
                        int iH17 = ls4.h(i17);
                        int iA5 = ((a) objJ5).a(iwuVarO6);
                        iC3 = coi.d(iA5, iA5, iH17, iC3);
                    }
                    break;
                case 61:
                    if (s(i17, i16, lVar)) {
                        iD = ls4.a(i17, (wr3) fd10.j(lVar, j5));
                        iC3 += iD;
                    }
                    break;
                case 62:
                    if (s(i17, i16, lVar)) {
                        int iY6 = y(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.i(iY6);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 63:
                    if (s(i17, i16, lVar)) {
                        int iY7 = y(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.f(iY7);
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 64:
                    if (s(i17, i16, lVar)) {
                        iC3 = coi.c(i17, 4, iC3);
                    }
                    break;
                case 65:
                    if (s(i17, i16, lVar)) {
                        iC3 = coi.c(i17, 8, iC3);
                    }
                    break;
                case 66:
                    if (s(i17, i16, lVar)) {
                        int iY8 = y(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.i((iY8 >> 31) ^ (iY8 << 1));
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 67:
                    if (s(i17, i16, lVar)) {
                        long jZ6 = z(j5, lVar);
                        iH4 = ls4.h(i17);
                        iJ3 = ls4.j((jZ6 >> 63) ^ (jZ6 << i4));
                        iC3 += iJ3 + iH4;
                    }
                    break;
                case 68:
                    if (s(i17, i16, lVar)) {
                        iD = ls4.e(i17, (a) fd10.j(lVar, j5), o(i16));
                        iC3 += iD;
                    }
                    break;
            }
            i16 += 3;
            i3 = i18;
            i4 = 1;
        }
        ((ic10) uVar2).getClass();
        return lVar.unknownFields.b() + iC3;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8701. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    @Override // defpackage.iwu
    public final void i(java.lang.Object r25, byte[] r26, int r27, int r28, defpackage.v42 r29) {
        /*
            Method dump skipped, instruction units count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.platform.client.proto.n.i(java.lang.Object, byte[], int, int, v42):void");
    }

    public final boolean j(l lVar, l lVar2, int i) {
        return q(i, lVar) == q(i, lVar2);
    }

    public final wvg m(int i) {
        return (wvg) this.b[d6e.b(i, 3, 2, 1)];
    }

    public final Object n(int i) {
        return this.b[(i / 3) * 2];
    }

    public final iwu o(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        iwu iwuVar = (iwu) objArr[i2];
        if (iwuVar != null) {
            return iwuVar;
        }
        iwu iwuVarA = pnr.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = iwuVarA;
        return iwuVarA;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[RETURN] */
    public final boolean q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & fd10.h(obj, j)) != 0) {
                return true;
            }
            return false;
        }
        int iJ = J(i);
        long j2 = iJ & 1048575;
        switch (I(iJ)) {
            case 0:
                if (Double.doubleToRawLongBits(fd10.c.c(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(fd10.c.d(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (fd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (fd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (fd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 7:
                return fd10.c.a(j2, obj);
            case 8:
                Object objJ = fd10.j(obj, j2);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof wr3) {
                    return !wr3.d.equals(objJ);
                }
                qfu.e();
                return false;
            case 9:
                if (fd10.j(obj, j2) != null) {
                    return true;
                }
                return false;
            case 10:
                return !wr3.d.equals(fd10.j(obj, j2));
            case 11:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (fd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (fd10.h(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (fd10.i(obj, j2) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (fd10.j(obj, j2) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean s(int i, int i2, Object obj) {
        return fd10.h(obj, (long) (this.a[i2 + 2] & 1048575)) == i;
    }

    public final void t(int i, Object obj, Object obj2) {
        if (q(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                i1f.e(this.a[i], obj2);
                return;
            }
            iwu iwuVarO = o(i);
            if (!q(i, obj)) {
                if (r(object)) {
                    l lVarD = iwuVarO.d();
                    iwuVarO.a(lVarD, object);
                    unsafe.putObject(obj, J, lVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                F(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!r(object2)) {
                l lVarD2 = iwuVarO.d();
                iwuVarO.a(lVarD2, object2);
                unsafe.putObject(obj, J, lVarD2);
                object2 = lVarD2;
            }
            iwuVarO.a(object2, object);
        }
    }

    public final void u(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                i1f.e(iArr[i], obj2);
                return;
            }
            iwu iwuVarO = o(i);
            if (!s(i2, i, obj)) {
                if (r(object)) {
                    l lVarD = iwuVarO.d();
                    iwuVarO.a(lVarD, object);
                    unsafe.putObject(obj, J, lVarD);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                fd10.o(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!r(object2)) {
                l lVarD2 = iwuVarO.d();
                iwuVarO.a(lVarD2, object2);
                unsafe.putObject(obj, J, lVarD2);
                object2 = lVarD2;
            }
            iwuVarO.a(object2, object);
        }
    }

    public final Object v(int i, Object obj) {
        iwu iwuVarO = o(i);
        long J = J(i) & 1048575;
        if (!q(i, obj)) {
            return iwuVarO.d();
        }
        Object object = o.getObject(obj, J);
        if (r(object)) {
            return object;
        }
        l lVarD = iwuVarO.d();
        if (object != null) {
            iwuVarO.a(lVarD, object);
        }
        return lVarD;
    }

    public final Object w(int i, int i2, Object obj) {
        iwu iwuVarO = o(i2);
        if (!s(i, i2, obj)) {
            return iwuVarO.d();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (r(object)) {
            return object;
        }
        l lVarD = iwuVarO.d();
        if (object != null) {
            iwuVarO.a(lVarD, object);
        }
        return lVarD;
    }
}
