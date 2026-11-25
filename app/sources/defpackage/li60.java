package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgwz;
import com.mapbox.maps.MapView;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class li60 implements xi60 {
    public static final int[] k = new int[0];
    public static final Unsafe l;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final rg60 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final evg j;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 5));
        } catch (Throwable unused) {
            unsafe = null;
        }
        l = unsafe;
    }

    public li60(int[] iArr, Object[] objArr, int i, int i2, rg60 rg60Var, int[] iArr2, int i3, int i4, evg evgVar, a960 a960Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = rg60Var instanceof rh60;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = evgVar;
        this.e = rg60Var;
    }

    public static int B(long j, Object obj) {
        return ((Integer) cj60.h(j, obj)).intValue();
    }

    public static int D(int i) {
        return (i >>> 20) & 255;
    }

    public static long F(long j, Object obj) {
        return ((Long) cj60.h(j, obj)).longValue();
    }

    public static Field m(Class cls, String str) {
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

    public static void n(Object obj) {
        if (y(obj)) {
            return;
        }
        k530.l("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static boolean y(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof rh60) {
            return ((rh60) obj).u();
        }
        return true;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 33061. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int A(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, defpackage.u42 r41) throws com.google.android.gms.internal.ads.zzgwz {
        /*
            Method dump skipped, instruction units count: 3306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.li60.A(java.lang.Object, byte[], int, int, int, u42):int");
    }

    public final int C(int i, int i2) {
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

    public final int E(int i) {
        return this.a[i + 1];
    }

    public final vh60 G(int i) {
        int i2 = i / 3;
        return (vh60) this.b[i2 + i2 + 1];
    }

    public final xi60 H(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        xi60 xi60Var = (xi60) objArr[i3];
        if (xi60Var != null) {
            return xi60Var;
        }
        xi60 xi60VarA = si60.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = xi60VarA;
        return xi60VarA;
    }

    public final void I(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        Object objH = cj60.h(E(i) & 1048575, obj);
        if (objH == null || G(i) == null) {
            return;
        }
        J(i).getClass();
        rbc.f();
    }

    public final Object J(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083 A[SYNTHETIC] */
    @Override // defpackage.xi60
    public final void a(Object obj) {
        if (!y(obj)) {
            return;
        }
        if (obj instanceof rh60) {
            rh60 rh60Var = (rh60) obj;
            rh60Var.e(Integer.MAX_VALUE);
            rh60Var.zzq = 0;
            rh60Var.l();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.j.getClass();
                zi60 zi60Var = ((rh60) obj).zzt;
                if (zi60Var.e) {
                    zi60Var.e = false;
                    return;
                }
                return;
            }
            int iE = E(i);
            int i2 = 1048575 & iE;
            int iD = D(iE);
            long j = i2;
            Unsafe unsafe = l;
            if (iD != 9) {
                if (iD != 60 && iD != 68) {
                    switch (iD) {
                        case 17:
                            if (w(i, obj)) {
                                H(i).a(unsafe.getObject(obj, j));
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
                            sg60 sg60Var = (sg60) ((zh60) cj60.h(j, obj));
                            if (sg60Var.b) {
                                sg60Var.b = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j);
                            if (object != null) {
                                ((hi60) object).b = false;
                                unsafe.putObject(obj, j, object);
                            }
                            break;
                    }
                } else if (z(iArr[i], i, obj)) {
                    H(i).a(unsafe.getObject(obj, j));
                }
            } else if (w(i, obj)) {
                H(i).a(unsafe.getObject(obj, j));
            }
            i += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // defpackage.xi60
    public final void b(Object obj, Object obj2) {
        Object obj3;
        n(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                yi60.s(obj, obj2);
                return;
            }
            int iE = E(i);
            int i2 = 1048575 & iE;
            int iD = D(iE);
            int i3 = iArr[i];
            long j = i2;
            switch (iD) {
                case 0:
                    if (!w(i, obj2)) {
                        obj3 = obj;
                    } else {
                        dd10 dd10Var = cj60.c;
                        obj3 = obj;
                        dd10Var.B(obj3, j, dd10Var.q(j, obj2));
                        r(i, obj3);
                    }
                    break;
                case 1:
                    if (w(i, obj2)) {
                        dd10 dd10Var2 = cj60.c;
                        dd10Var2.D(obj, j, dd10Var2.s(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (w(i, obj2)) {
                        cj60.k(j, obj, cj60.g(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (w(i, obj2)) {
                        cj60.k(j, obj, cj60.g(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (w(i, obj2)) {
                        cj60.k(j, obj, cj60.g(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (w(i, obj2)) {
                        dd10 dd10Var3 = cj60.c;
                        dd10Var3.y(obj, j, dd10Var3.E(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (w(i, obj2)) {
                        cj60.l(obj, j, cj60.h(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    o(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (w(i, obj2)) {
                        cj60.l(obj, j, cj60.h(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (w(i, obj2)) {
                        cj60.k(j, obj, cj60.g(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (w(i, obj2)) {
                        cj60.j(obj, j, cj60.f(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (w(i, obj2)) {
                        cj60.k(j, obj, cj60.g(j, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    o(i, obj, obj2);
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
                    zh60 zh60VarG = (zh60) cj60.h(j, obj);
                    zh60 zh60Var = (zh60) cj60.h(j, obj2);
                    int size = zh60VarG.size();
                    int size2 = zh60Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((sg60) zh60VarG).b) {
                            zh60VarG = zh60VarG.g(size2 + size);
                        }
                        zh60VarG.addAll(zh60Var);
                    }
                    if (size > 0) {
                        zh60Var = zh60VarG;
                    }
                    cj60.l(obj, j, zh60Var);
                    obj3 = obj;
                    break;
                case 50:
                    evg evgVar = yi60.a;
                    cj60.l(obj, j, bz50.c(cj60.h(j, obj), cj60.h(j, obj2)));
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
                    if (z(i3, i, obj2)) {
                        cj60.l(obj, j, cj60.h(j, obj2));
                        s(i3, i, obj);
                    }
                    obj3 = obj;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    p(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (z(i3, i, obj2)) {
                        cj60.l(obj, j, cj60.h(j, obj2));
                        s(i3, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    p(i, obj, obj2);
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

    @Override // defpackage.xi60
    public final rh60 c() {
        return ((rh60) this.e).p();
    }

    /* JADX WARN: Code duplicated, block: B:189:0x06d2 A[LOOP:1: B:188:0x06d0->B:189:0x06d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:195:0x06eb A[LOOP:2: B:194:0x06e9->B:195:0x06eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:201:0x06bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x06d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.xi60
    public final void d(Object obj, m13 m13Var, jh60 jh60Var) throws Throwable {
        Object obj2;
        evg evgVar;
        Object obj3;
        Object obj4 = obj;
        zq3 zq3Var = (zq3) m13Var.d;
        int[] iArr = this.g;
        int i = this.i;
        int i2 = this.h;
        jh60Var.getClass();
        n(obj4);
        evg evgVar2 = this.j;
        Object objV = null;
        while (true) {
            try {
                int iC = m13Var.C();
                int iC2 = (iC < this.c || iC > this.d) ? -1 : C(iC, 0);
                if (iC2 < 0) {
                    if (iC == Integer.MAX_VALUE) {
                        while (i2 < i) {
                            I(iArr[i2], obj4, objV);
                            i2++;
                        }
                    } else {
                        if (objV == null) {
                            evgVar2.getClass();
                            objV = evg.V(obj4);
                        }
                        try {
                            evgVar2.getClass();
                            if (!evg.W(0, m13Var, objV)) {
                                while (i2 < i) {
                                    I(iArr[i2], obj4, objV);
                                    i2++;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            evgVar = evgVar2;
                            while (i2 < i) {
                                I(iArr[i2], obj4, objV);
                                i2++;
                            }
                            if (objV != null) {
                                evgVar.getClass();
                                ((rh60) obj4).zzt = (zi60) objV;
                            }
                            throw th;
                        }
                    }
                    evgVar = evgVar2;
                } else {
                    int iE = E(iC2);
                    try {
                        switch (D(iE)) {
                            case 0:
                                obj2 = objV;
                                evgVar = evgVar2;
                                int i3 = iE & 1048575;
                                m13Var.y(1);
                                try {
                                    try {
                                        cj60.c.B(obj, i3, zq3Var.h());
                                        obj4 = obj;
                                        r(iC2, obj4);
                                        evgVar2 = evgVar;
                                        objV = obj2;
                                    } catch (zzgwy unused) {
                                        obj4 = obj;
                                        objV = obj2;
                                        if (objV == null) {
                                            try {
                                                evgVar.getClass();
                                                objV = evg.V(obj4);
                                            } catch (Throwable th2) {
                                                th = th2;
                                                while (i2 < i) {
                                                    I(iArr[i2], obj4, objV);
                                                    i2++;
                                                }
                                                if (objV != null) {
                                                    evgVar.getClass();
                                                    ((rh60) obj4).zzt = (zi60) objV;
                                                }
                                                throw th;
                                            }
                                        }
                                        evgVar.getClass();
                                        if (!evg.W(0, m13Var, objV)) {
                                            while (i2 < i) {
                                                I(iArr[i2], obj4, objV);
                                                i2++;
                                            }
                                            if (objV != null) {
                                                evgVar.getClass();
                                                ((rh60) obj4).zzt = (zi60) objV;
                                            }
                                        }
                                        evgVar2 = evgVar;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        obj4 = obj;
                                        objV = obj2;
                                        while (i2 < i) {
                                            I(iArr[i2], obj4, objV);
                                            i2++;
                                        }
                                        if (objV != null) {
                                            evgVar.getClass();
                                            ((rh60) obj4).zzt = (zi60) objV;
                                        }
                                        throw th;
                                    }
                                } catch (zzgwy unused2) {
                                    obj4 = obj;
                                } catch (Throwable th4) {
                                    th = th4;
                                    obj4 = obj;
                                }
                                break;
                            case 1:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.c.D(obj4, iE & 1048575, zq3Var.i());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 2:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.k(iE & 1048575, obj4, zq3Var.t());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 3:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.k(iE & 1048575, obj4, zq3Var.w());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 4:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.j(obj4, iE & 1048575, zq3Var.n());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 5:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(1);
                                cj60.k(iE & 1048575, obj4, zq3Var.s());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 6:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.j(obj4, iE & 1048575, zq3Var.m());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 7:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.c.y(obj4, iE & 1048575, zq3Var.d());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 8:
                                obj2 = objV;
                                evgVar = evgVar2;
                                q(iE, m13Var, obj4);
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 9:
                                obj2 = objV;
                                evgVar = evgVar2;
                                rg60 rg60Var = (rg60) k(iC2, obj4);
                                xi60 xi60VarH = H(iC2);
                                m13Var.y(2);
                                m13Var.w(rg60Var, xi60VarH, jh60Var);
                                t(iC2, obj4, rg60Var);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 10:
                                obj2 = objV;
                                evgVar = evgVar2;
                                cj60.l(obj4, iE & 1048575, m13Var.D());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 11:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.j(obj4, iE & 1048575, zq3Var.r());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 12:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                int iL = zq3Var.l();
                                vh60 vh60VarG = G(iC2);
                                if (vh60VarG != null && !vh60VarG.a(iL)) {
                                    evg evgVar3 = yi60.a;
                                    if (obj2 == null) {
                                        evgVar.getClass();
                                        objV = evg.V(obj4);
                                    } else {
                                        objV = obj2;
                                    }
                                    evgVar.getClass();
                                    ((zi60) objV).c(iC << 3, Long.valueOf(iL));
                                    evgVar2 = evgVar;
                                }
                                cj60.j(obj4, iE & 1048575, iL);
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 13:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.j(obj4, iE & 1048575, zq3Var.o());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 14:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(1);
                                cj60.k(iE & 1048575, obj4, zq3Var.u());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 15:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.j(obj4, iE & 1048575, zq3Var.p());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 16:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.k(iE & 1048575, obj4, zq3Var.v());
                                r(iC2, obj4);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 17:
                                obj2 = objV;
                                evgVar = evgVar2;
                                rg60 rg60Var2 = (rg60) k(iC2, obj4);
                                xi60 xi60VarH2 = H(iC2);
                                m13Var.y(3);
                                m13Var.v(rg60Var2, xi60VarH2, jh60Var);
                                t(iC2, obj4, rg60Var2);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 18:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.G(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 19:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.j(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 20:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.m(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 21:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.u(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 22:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.l(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 23:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.i(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 24:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.I(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.E(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                obj2 = objV;
                                evgVar = evgVar2;
                                if ((536870912 & iE) != 0) {
                                    m13Var.s(r760.b(iE & 1048575, obj4), true);
                                } else {
                                    m13Var.s(r760.b(iE & 1048575, obj4), false);
                                }
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.n(r760.b(iE & 1048575, obj4), H(iC2), jh60Var);
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                obj2 = objV;
                                evgVar = evgVar2;
                                m13Var.F(r760.b(iE & 1048575, obj4));
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                obj2 = objV;
                                evgVar = evgVar2;
                                try {
                                    m13Var.t(r760.b(iE & 1048575, obj4));
                                    evgVar2 = evgVar;
                                    objV = obj2;
                                } catch (zzgwy unused3) {
                                    objV = obj2;
                                    if (objV == null) {
                                        evgVar.getClass();
                                        objV = evg.V(obj4);
                                    }
                                    evgVar.getClass();
                                    if (!evg.W(0, m13Var, objV)) {
                                        while (i2 < i) {
                                            I(iArr[i2], obj4, objV);
                                            i2++;
                                        }
                                        if (objV != null) {
                                            evgVar.getClass();
                                            ((rh60) obj4).zzt = (zi60) objV;
                                        }
                                    }
                                    evgVar2 = evgVar;
                                } catch (Throwable th5) {
                                    th = th5;
                                    objV = obj2;
                                    while (i2 < i) {
                                        I(iArr[i2], obj4, objV);
                                        i2++;
                                    }
                                    if (objV != null) {
                                        evgVar.getClass();
                                        ((rh60) obj4).zzt = (zi60) objV;
                                    }
                                    throw th;
                                }
                                break;
                            case 30:
                                zh60 zh60VarB = r760.b(iE & 1048575, obj4);
                                m13Var.H(zh60VarB);
                                objV = yi60.r(obj4, iC, zh60VarB, G(iC2), objV, evgVar2);
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                break;
                            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                m13Var.o(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 32:
                                m13Var.p(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                m13Var.q(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                m13Var.r(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                                m13Var.G(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                                m13Var.j(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                m13Var.m(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                m13Var.u(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                m13Var.l(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 40:
                                m13Var.i(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 41:
                                m13Var.I(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                m13Var.E(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case ct10.UUID_FIELD_NUMBER /* 43 */:
                                m13Var.t(r760.b(iE & 1048575, obj4));
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 44:
                                Object obj5 = objV;
                                evgVar = evgVar2;
                                try {
                                    zh60 zh60VarB2 = r760.b(iE & 1048575, obj4);
                                    m13Var.H(zh60VarB2);
                                    evgVar2 = evgVar;
                                    objV = yi60.r(obj4, iC, zh60VarB2, G(iC2), obj5, evgVar2);
                                } catch (Throwable th6) {
                                    th = th6;
                                    obj2 = obj5;
                                    objV = obj2;
                                    while (i2 < i) {
                                        I(iArr[i2], obj4, objV);
                                        i2++;
                                    }
                                    if (objV != null) {
                                        evgVar.getClass();
                                        ((rh60) obj4).zzt = (zi60) objV;
                                    }
                                    throw th;
                                }
                                break;
                            case 45:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.o(r760.b(iE & 1048575, obj4));
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 46:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.p(r760.b(iE & 1048575, obj4));
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 47:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.q(r760.b(iE & 1048575, obj4));
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 48:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.r(r760.b(iE & 1048575, obj4));
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 49:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.k(r760.b(iE & 1048575, obj4), H(iC2), jh60Var);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 50:
                                obj3 = objV;
                                evgVar = evgVar2;
                                Object objJ = J(iC2);
                                long jE = E(iC2) & 1048575;
                                Object objH = cj60.h(jE, obj4);
                                if (objH == null) {
                                    objH = hi60.c.a();
                                    cj60.l(obj4, jE, objH);
                                } else if (!((hi60) objH).b) {
                                    Object objA = hi60.c.a();
                                    bz50.c(objA, objH);
                                    cj60.l(obj4, jE, objA);
                                    objH = objA;
                                }
                                fbu.u(objJ);
                                throw null;
                            case 51:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(1);
                                cj60.l(obj4, iE & 1048575, Double.valueOf(zq3Var.h()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 52:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.l(obj4, iE & 1048575, Float.valueOf(zq3Var.i()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 53:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Long.valueOf(zq3Var.t()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 54:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Long.valueOf(zq3Var.w()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 55:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Integer.valueOf(zq3Var.n()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case SyslogConstants.LOG_NEWS /* 56 */:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(1);
                                cj60.l(obj4, iE & 1048575, Long.valueOf(zq3Var.s()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 57:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.l(obj4, iE & 1048575, Integer.valueOf(zq3Var.m()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 58:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Boolean.valueOf(zq3Var.d()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 59:
                                obj3 = objV;
                                evgVar = evgVar2;
                                q(iE, m13Var, obj4);
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case MapView.DEFAULT_FPS /* 60 */:
                                obj3 = objV;
                                evgVar = evgVar2;
                                rg60 rg60Var3 = (rg60) l(iC, iC2, obj4);
                                xi60 xi60VarH3 = H(iC2);
                                m13Var.y(2);
                                m13Var.w(rg60Var3, xi60VarH3, jh60Var);
                                u(iC, iC2, obj4, rg60Var3);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 61:
                                obj3 = objV;
                                evgVar = evgVar2;
                                cj60.l(obj4, iE & 1048575, m13Var.D());
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 62:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Integer.valueOf(zq3Var.r()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 63:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(0);
                                int iL2 = zq3Var.l();
                                vh60 vh60VarG2 = G(iC2);
                                if (vh60VarG2 != null && !vh60VarG2.a(iL2)) {
                                    evg evgVar4 = yi60.a;
                                    if (obj3 == null) {
                                        evgVar.getClass();
                                        objV = evg.V(obj4);
                                    } else {
                                        objV = obj3;
                                    }
                                    evgVar.getClass();
                                    ((zi60) objV).c(iC << 3, Long.valueOf(iL2));
                                    evgVar2 = evgVar;
                                }
                                cj60.l(obj4, iE & 1048575, Integer.valueOf(iL2));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 64:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(5);
                                cj60.l(obj4, iE & 1048575, Integer.valueOf(zq3Var.o()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 65:
                                obj3 = objV;
                                evgVar = evgVar2;
                                m13Var.y(1);
                                cj60.l(obj4, iE & 1048575, Long.valueOf(zq3Var.u()));
                                s(iC, iC2, obj4);
                                obj2 = obj3;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 66:
                                int i4 = iE & 1048575;
                                try {
                                    try {
                                        m13Var.y(0);
                                        obj3 = objV;
                                        evgVar = evgVar2;
                                        try {
                                            try {
                                                cj60.l(obj4, i4, Integer.valueOf(zq3Var.p()));
                                                s(iC, iC2, obj4);
                                                obj2 = obj3;
                                                evgVar2 = evgVar;
                                                objV = obj2;
                                            } catch (zzgwy unused4) {
                                                obj2 = obj3;
                                                objV = obj2;
                                                if (objV == null) {
                                                    evgVar.getClass();
                                                    objV = evg.V(obj4);
                                                }
                                                evgVar.getClass();
                                                if (!evg.W(0, m13Var, objV)) {
                                                    while (i2 < i) {
                                                        I(iArr[i2], obj4, objV);
                                                        i2++;
                                                    }
                                                    if (objV != null) {
                                                        evgVar.getClass();
                                                        ((rh60) obj4).zzt = (zi60) objV;
                                                    }
                                                }
                                                evgVar2 = evgVar;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            obj2 = obj3;
                                            objV = obj2;
                                            while (i2 < i) {
                                                I(iArr[i2], obj4, objV);
                                                i2++;
                                            }
                                            if (objV != null) {
                                                evgVar.getClass();
                                                ((rh60) obj4).zzt = (zi60) objV;
                                            }
                                            throw th;
                                        }
                                    } catch (zzgwy unused5) {
                                        obj3 = objV;
                                        evgVar = evgVar2;
                                        obj2 = obj3;
                                        objV = obj2;
                                        if (objV == null) {
                                            evgVar.getClass();
                                            objV = evg.V(obj4);
                                        }
                                        evgVar.getClass();
                                        if (!evg.W(0, m13Var, objV)) {
                                            while (i2 < i) {
                                                I(iArr[i2], obj4, objV);
                                                i2++;
                                            }
                                            if (objV != null) {
                                                evgVar.getClass();
                                                ((rh60) obj4).zzt = (zi60) objV;
                                            }
                                        }
                                        evgVar2 = evgVar;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    obj3 = objV;
                                    evgVar = evgVar2;
                                }
                                break;
                            case 67:
                                m13Var.y(0);
                                cj60.l(obj4, iE & 1048575, Long.valueOf(zq3Var.v()));
                                s(iC, iC2, obj4);
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            case 68:
                                rg60 rg60Var4 = (rg60) l(iC, iC2, obj4);
                                xi60 xi60VarH4 = H(iC2);
                                m13Var.y(3);
                                m13Var.v(rg60Var4, xi60VarH4, jh60Var);
                                u(iC, iC2, obj4, rg60Var4);
                                obj2 = objV;
                                evgVar = evgVar2;
                                evgVar2 = evgVar;
                                objV = obj2;
                                break;
                            default:
                                if (objV == null) {
                                    try {
                                        evgVar2.getClass();
                                        objV = evg.V(obj4);
                                    } catch (zzgwy unused6) {
                                        obj2 = objV;
                                        evgVar = evgVar2;
                                        objV = obj2;
                                        if (objV == null) {
                                            evgVar.getClass();
                                            objV = evg.V(obj4);
                                        }
                                        evgVar.getClass();
                                        if (!evg.W(0, m13Var, objV)) {
                                            while (i2 < i) {
                                                I(iArr[i2], obj4, objV);
                                                i2++;
                                            }
                                            if (objV != null) {
                                                evgVar.getClass();
                                                ((rh60) obj4).zzt = (zi60) objV;
                                            }
                                        }
                                        evgVar2 = evgVar;
                                    }
                                }
                                try {
                                    evgVar2.getClass();
                                    if (!evg.W(0, m13Var, objV)) {
                                        while (i2 < i) {
                                            I(iArr[i2], obj4, objV);
                                            i2++;
                                        }
                                        evgVar = evgVar2;
                                    }
                                } catch (zzgwy unused7) {
                                    evgVar = evgVar2;
                                    if (objV == null) {
                                        evgVar.getClass();
                                        objV = evg.V(obj4);
                                    }
                                    evgVar.getClass();
                                    if (!evg.W(0, m13Var, objV)) {
                                        while (i2 < i) {
                                            I(iArr[i2], obj4, objV);
                                            i2++;
                                        }
                                    }
                                    evgVar2 = evgVar;
                                }
                                break;
                        }
                    } catch (zzgwy unused8) {
                        obj2 = objV;
                        evgVar = evgVar2;
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                obj2 = objV;
                evgVar = evgVar2;
            }
        }
        if (objV != null) {
            evgVar.getClass();
            ((rh60) obj4).zzt = (zi60) objV;
        }
    }

    @Override // defpackage.xi60
    public final void e(Object obj, w030 w030Var) {
        int i;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                ((rh60) obj).zzt.d(w030Var);
                return;
            }
            int iE = E(i3);
            int iD = D(iE);
            int i6 = iArr[i3];
            Unsafe unsafe = l;
            if (iD <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = i8 == i2 ? 0 : unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iE & i2;
            switch (iD) {
                case 0:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).k(i6, Double.doubleToRawLongBits(cj60.c.q(j, obj)));
                    }
                    break;
                case 1:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).i(i6, Float.floatToRawIntBits(cj60.c.s(j, obj)));
                    }
                    break;
                case 2:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).t(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 3:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).t(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 4:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).m(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 5:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).k(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 6:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).i(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 7:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).f(i6, cj60.c.E(j, obj));
                    }
                    break;
                case 8:
                    if (x(obj, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            ((hh60) w030Var.c).p(i6, (String) object);
                        } else {
                            ((hh60) w030Var.c).g(i6, (bh60) object);
                        }
                    }
                    break;
                case 9:
                    if (x(obj, i3, i5, i4, i)) {
                        Object object2 = unsafe.getObject(obj, j);
                        xi60 xi60VarH = H(i3);
                        w030Var.getClass();
                        ((hh60) w030Var.c).o(i6, (rg60) object2, xi60VarH);
                    }
                    break;
                case 10:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).g(i6, (bh60) unsafe.getObject(obj, j));
                    }
                    break;
                case 11:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).r(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 12:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).m(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 13:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).i(i6, unsafe.getInt(obj, j));
                    }
                    break;
                case 14:
                    if (x(obj, i3, i5, i4, i)) {
                        ((hh60) w030Var.c).k(i6, unsafe.getLong(obj, j));
                    }
                    break;
                case 15:
                    if (x(obj, i3, i5, i4, i)) {
                        int i9 = unsafe.getInt(obj, j);
                        ((hh60) w030Var.c).r(i6, (i9 >> 31) ^ (i9 + i9));
                    }
                    break;
                case 16:
                    if (x(obj, i3, i5, i4, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        ((hh60) w030Var.c).t(i6, (j2 >> 63) ^ (j2 + j2));
                    }
                    break;
                case 17:
                    if (x(obj, i3, i5, i4, i)) {
                        w030Var.z(i6, unsafe.getObject(obj, j), H(i3));
                    }
                    break;
                case 18:
                    yi60.u(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 19:
                    yi60.y(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 20:
                    yi60.a(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 21:
                    yi60.g(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 22:
                    yi60.z(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 23:
                    yi60.x(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 24:
                    yi60.w(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    yi60.t(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    int i10 = iArr[i3];
                    List list = (List) unsafe.getObject(obj, j);
                    evg evgVar = yi60.a;
                    if (list != null && !list.isEmpty()) {
                        hh60 hh60Var = (hh60) w030Var.c;
                        if (list instanceof ei60) {
                            ei60 ei60Var = (ei60) list;
                            for (int i11 = 0; i11 < list.size(); i11++) {
                                Object objI = ei60Var.i();
                                if (objI instanceof String) {
                                    hh60Var.p(i10, (String) objI);
                                } else {
                                    hh60Var.g(i10, (bh60) objI);
                                }
                            }
                        } else {
                            for (int i12 = 0; i12 < list.size(); i12++) {
                                hh60Var.p(i10, (String) list.get(i12));
                            }
                        }
                    }
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    int i13 = iArr[i3];
                    List list2 = (List) unsafe.getObject(obj, j);
                    xi60 xi60VarH2 = H(i3);
                    evg evgVar2 = yi60.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            Object obj2 = list2.get(i14);
                            w030Var.getClass();
                            ((hh60) w030Var.c).o(i13, (rg60) obj2, xi60VarH2);
                        }
                    }
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    int i15 = iArr[i3];
                    List list3 = (List) unsafe.getObject(obj, j);
                    evg evgVar3 = yi60.a;
                    if (list3 != null && !list3.isEmpty()) {
                        w030Var.getClass();
                        for (int i16 = 0; i16 < list3.size(); i16++) {
                            ((hh60) w030Var.c).g(i15, (bh60) list3.get(i16));
                        }
                    }
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    yi60.f(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 30:
                    yi60.v(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    yi60.b(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case 32:
                    yi60.c(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    yi60.d(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    yi60.e(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, false);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    yi60.u(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    yi60.y(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    yi60.a(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    yi60.g(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    yi60.z(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 40:
                    yi60.x(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 41:
                    yi60.w(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    yi60.t(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    yi60.f(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 44:
                    yi60.v(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 45:
                    yi60.b(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 46:
                    yi60.c(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 47:
                    yi60.d(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 48:
                    yi60.e(iArr[i3], (List) unsafe.getObject(obj, j), w030Var, true);
                    break;
                case 49:
                    int i17 = iArr[i3];
                    List list4 = (List) unsafe.getObject(obj, j);
                    xi60 xi60VarH3 = H(i3);
                    evg evgVar4 = yi60.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i18 = 0; i18 < list4.size(); i18++) {
                            w030Var.z(i17, list4.get(i18), xi60VarH3);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        J(i3).getClass();
                        rbc.f();
                        return;
                    }
                    break;
                    break;
                case 51:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).k(i6, Double.doubleToRawLongBits(((Double) cj60.h(j, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).i(i6, Float.floatToRawIntBits(((Float) cj60.h(j, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).t(i6, F(j, obj));
                    }
                    break;
                case 54:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).t(i6, F(j, obj));
                    }
                    break;
                case 55:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).m(i6, B(j, obj));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).k(i6, F(j, obj));
                    }
                    break;
                case 57:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).i(i6, B(j, obj));
                    }
                    break;
                case 58:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).f(i6, ((Boolean) cj60.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (z(i6, i3, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            ((hh60) w030Var.c).p(i6, (String) object3);
                        } else {
                            ((hh60) w030Var.c).g(i6, (bh60) object3);
                        }
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (z(i6, i3, obj)) {
                        Object object4 = unsafe.getObject(obj, j);
                        xi60 xi60VarH4 = H(i3);
                        w030Var.getClass();
                        ((hh60) w030Var.c).o(i6, (rg60) object4, xi60VarH4);
                    }
                    break;
                case 61:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).g(i6, (bh60) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).r(i6, B(j, obj));
                    }
                    break;
                case 63:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).m(i6, B(j, obj));
                    }
                    break;
                case 64:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).i(i6, B(j, obj));
                    }
                    break;
                case 65:
                    if (z(i6, i3, obj)) {
                        ((hh60) w030Var.c).k(i6, F(j, obj));
                    }
                    break;
                case 66:
                    if (z(i6, i3, obj)) {
                        int iB = B(j, obj);
                        ((hh60) w030Var.c).r(i6, (iB >> 31) ^ (iB + iB));
                    }
                    break;
                case 67:
                    if (z(i6, i3, obj)) {
                        long jF = F(j, obj);
                        ((hh60) w030Var.c).t(i6, (jF >> 63) ^ (jF + jF));
                    }
                    break;
                case 68:
                    if (z(i6, i3, obj)) {
                        w030Var.z(i6, unsafe.getObject(obj, j), H(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
    }

    @Override // defpackage.xi60
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.h) {
            int i6 = this.g[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iE = E(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = l.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                int i11 = i3;
                i = i5;
                i2 = i11;
            }
            if ((268435456 & iE) == 0 || x(obj, i6, i, i2, i10)) {
                int iD = D(iE);
                if (iD != 9 && iD != 17) {
                    if (iD != 27) {
                        if (iD == 60 || iD == 68) {
                            if (!z(i7, i6, obj) || H(i6).f(cj60.h(iE & 1048575, obj))) {
                            }
                        } else if (iD != 49) {
                            if (iD == 50 && !((hi60) cj60.h(iE & 1048575, obj)).isEmpty()) {
                                J(i6).getClass();
                                rbc.f();
                                return false;
                            }
                        }
                        i4++;
                        i5 = i;
                        i3 = i2;
                    }
                    List list = (List) cj60.h(iE & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        xi60 xi60VarH = H(i6);
                        for (int i12 = 0; i12 < list.size(); i12++) {
                            if (xi60VarH.f(list.get(i12))) {
                            }
                        }
                    }
                    i4++;
                    i5 = i;
                    i3 = i2;
                } else if (!x(obj, i6, i, i2, i10) || H(i6).f(cj60.h(iE & 1048575, obj))) {
                    i4++;
                    i5 = i;
                    i3 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
  0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.xi60
    public final int g(rh60 rh60Var) {
        int i;
        long jDoubleToLongBits;
        int i2;
        int iFloatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i5 >= iArr.length) {
                return rh60Var.zzt.hashCode() + (i6 * 53);
            }
            int iE = E(i5);
            int i7 = 1048575 & iE;
            int iD = D(iE);
            int i8 = iArr[i5];
            long j = i7;
            int i9 = 1237;
            int iHashCode = 37;
            switch (iD) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(cj60.c.q(j, rh60Var));
                    Charset charset = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(cj60.c.s(j, rh60Var));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = cj60.g(j, rh60Var);
                    Charset charset2 = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = cj60.g(j, rh60Var);
                    Charset charset3 = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = cj60.g(j, rh60Var);
                    Charset charset4 = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean zE = cj60.c.E(j, rh60Var);
                    Charset charset5 = ai60.a;
                    if (zE) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) cj60.h(j, rh60Var)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objH = cj60.h(j, rh60Var);
                    if (objH != null) {
                        iHashCode = objH.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    jDoubleToLongBits = cj60.g(j, rh60Var);
                    Charset charset6 = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.f(j, rh60Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = cj60.g(j, rh60Var);
                    Charset charset7 = ai60.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objH2 = cj60.h(j, rh60Var);
                    if (objH2 != null) {
                        iHashCode = objH2.hashCode();
                    }
                    i6 = i4 + iHashCode;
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
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) cj60.h(j, rh60Var)).doubleValue());
                        Charset charset8 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) cj60.h(j, rh60Var)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = F(j, rh60Var);
                        Charset charset9 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = F(j, rh60Var);
                        Charset charset10 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = F(j, rh60Var);
                        Charset charset11 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (z(i8, i5, rh60Var)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) cj60.h(j, rh60Var)).booleanValue();
                        Charset charset12 = ai60.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) cj60.h(j, rh60Var)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = F(j, rh60Var);
                        Charset charset13 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = B(j, rh60Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (z(i8, i5, rh60Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = F(j, rh60Var);
                        Charset charset14 = ai60.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (z(i8, i5, rh60Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = cj60.h(j, rh60Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0365  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:235:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    @Override // defpackage.xi60
    public final int h(rh60 rh60Var) {
        int i;
        int iB;
        int iC;
        int iB2;
        int iN;
        int iB3;
        int iA;
        int i2;
        int iB4;
        int iK;
        int i3;
        int iA2;
        int iB5;
        int size;
        int iQ;
        int iB6;
        int iB7;
        int iB8;
        int size2;
        int iB9;
        int iA3;
        int iB10;
        int iC2;
        int iB11;
        int iN2;
        int iB12;
        int iB13;
        rh60 rh60Var2 = rh60Var;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iS = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                return rh60Var2.zzt.a() + iS;
            }
            int iE = E(i6);
            int iD = D(iE);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & i4;
            Unsafe unsafe = l;
            if (iD <= 17) {
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(rh60Var2, i10);
                    i5 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iE & i4;
            if (iD >= lh60.zzJ.zza()) {
                lh60.zzW.zza();
            }
            long j = i11;
            switch (iD) {
                case 0:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 2:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        long j2 = unsafe.getLong(rh60Var2, j);
                        iB = hh60.b(i8 << 3);
                        iC = hh60.c(j2);
                        iK = iC + iB;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 3:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        long j3 = unsafe.getLong(rh60Var2, j);
                        iB = hh60.b(i8 << 3);
                        iC = hh60.c(j3);
                        iK = iC + iB;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 4:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        long j4 = unsafe.getInt(rh60Var2, j);
                        iB = hh60.b(i8 << 3);
                        iC = hh60.c(j4);
                        iK = iC + iB;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 5:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 6:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 7:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 1, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 8:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(rh60Var2, j);
                        if (object instanceof bh60) {
                            iB2 = hh60.b(i12);
                            iN = ((bh60) object).n();
                            iS = n830.r(iN, iN, iB2, iS);
                        } else {
                            iB = hh60.b(i12);
                            iC = hh60.a((String) object);
                            iK = iC + iB;
                            iS += iK;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 9:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(rh60Var2, j);
                        xi60 xi60VarH = H(i6);
                        evg evgVar = yi60.a;
                        iB3 = hh60.b(i8 << 3);
                        iA = ((rg60) object2).a(xi60VarH);
                        iS = n830.r(iA, iA, iB3, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        bh60 bh60Var = (bh60) unsafe.getObject(rh60Var2, j);
                        iB2 = hh60.b(i8 << 3);
                        iN = bh60Var.n();
                        iS = n830.r(iN, iN, iB2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 11:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        i2 = unsafe.getInt(rh60Var2, j);
                        iB4 = hh60.b(i8 << 3);
                        iS = n830.s(i2, iB4, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 12:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        long j5 = unsafe.getInt(rh60Var2, j);
                        iB = hh60.b(i8 << 3);
                        iC = hh60.c(j5);
                        iK = iC + iB;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 13:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 14:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    rh60Var2 = rh60Var;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 15:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        int i13 = unsafe.getInt(rh60Var2, j);
                        iB4 = hh60.b(i8 << 3);
                        i2 = (i13 >> 31) ^ (i13 + i13);
                        iS = n830.s(i2, iB4, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 16:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        long j6 = unsafe.getLong(rh60Var2, j);
                        iB = hh60.b(i8 << 3);
                        iC = hh60.c((j6 >> 63) ^ (j6 + j6));
                        iK = iC + iB;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 17:
                    if (x(rh60Var2, i6, i5, i7, i)) {
                        rg60 rg60Var = (rg60) unsafe.getObject(rh60Var2, j);
                        xi60 xi60VarH2 = H(i6);
                        int iB14 = hh60.b(i8 << 3);
                        i3 = iB14 + iB14;
                        iA2 = rg60Var.a(xi60VarH2);
                        iK = iA2 + i3;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    iK = yi60.k(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 19:
                    iK = yi60.j(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar2 = yi60.a;
                    if (list.size() == 0) {
                        iB5 = 0;
                    } else {
                        iB5 = (hh60.b(i8 << 3) * list.size()) + yi60.m(list);
                    }
                    iS += iB5;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar3 = yi60.a;
                    size = list2.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.q(list2);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar4 = yi60.a;
                    size = list3.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.l(list3);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    iK = yi60.k(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    iK = yi60.j(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar5 = yi60.a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iB5 = 0;
                    } else {
                        iB5 = (hh60.b(i8 << 3) + 1) * size3;
                    }
                    iS += iB5;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar6 = yi60.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = hh60.b(i8 << 3) * size4;
                        if (list5 instanceof ei60) {
                            ei60 ei60Var = (ei60) list5;
                            for (int i14 = 0; i14 < size4; i14++) {
                                Object objI = ei60Var.i();
                                if (objI instanceof bh60) {
                                    int iN3 = ((bh60) objI).n();
                                    iB7 = n830.s(iN3, iN3, iB7);
                                } else {
                                    iB7 = hh60.a((String) objI) + iB7;
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < size4; i15++) {
                                Object obj = list5.get(i15);
                                if (obj instanceof bh60) {
                                    int iN4 = ((bh60) obj).n();
                                    iB7 = n830.s(iN4, iN4, iB7);
                                } else {
                                    iB7 = hh60.a((String) obj) + iB7;
                                }
                            }
                        }
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(rh60Var2, j);
                    xi60 xi60VarH3 = H(i6);
                    evg evgVar7 = yi60.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iB8 = 0;
                    } else {
                        iB8 = hh60.b(i8 << 3) * size5;
                        for (int i16 = 0; i16 < size5; i16++) {
                            int iA4 = ((rg60) list6.get(i16)).a(xi60VarH3);
                            iB8 = n830.s(iA4, iA4, iB8);
                        }
                    }
                    iS += iB8;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar8 = yi60.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = hh60.b(i8 << 3) * size6;
                        for (int i17 = 0; i17 < list7.size(); i17++) {
                            int iN5 = ((bh60) list7.get(i17)).n();
                            iB7 = n830.s(iN5, iN5, iB7);
                        }
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar9 = yi60.a;
                    size = list8.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.p(list8);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar10 = yi60.a;
                    size = list9.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.i(list9);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    iK = yi60.j(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    iK = yi60.k(i8, (List) unsafe.getObject(rh60Var2, j));
                    iS += iK;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list10 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar11 = yi60.a;
                    size = list10.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.n(list10);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar12 = yi60.a;
                    size = list11.size();
                    if (size == 0) {
                        iB7 = 0;
                    } else {
                        iQ = yi60.o(list11);
                        iB6 = hh60.b(i8 << 3);
                        iB7 = (iB6 * size) + iQ;
                    }
                    iS += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar13 = yi60.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar14 = yi60.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    size2 = yi60.m((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    size2 = yi60.q((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    size2 = yi60.l((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar15 = yi60.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar16 = yi60.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar17 = yi60.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    size2 = yi60.p((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    size2 = yi60.i((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar18 = yi60.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(rh60Var2, j);
                    evg evgVar19 = yi60.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    size2 = yi60.n((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 48:
                    size2 = yi60.o((List) unsafe.getObject(rh60Var2, j));
                    if (size2 > 0) {
                        iB9 = hh60.b(i8 << 3);
                        iS = n830.r(size2, iB9, size2, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(rh60Var2, j);
                    xi60 xi60VarH4 = H(i6);
                    evg evgVar20 = yi60.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iA3 = 0;
                    } else {
                        iA3 = 0;
                        for (int i18 = 0; i18 < size7; i18++) {
                            rg60 rg60Var2 = (rg60) list19.get(i18);
                            int iB15 = hh60.b(i8 << 3);
                            iA3 += rg60Var2.a(xi60VarH4) + iB15 + iB15;
                        }
                    }
                    iS += iA3;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    hi60 hi60Var = (hi60) unsafe.getObject(rh60Var2, j);
                    if (J(i6) != null) {
                        rbc.f();
                        return 0;
                    }
                    if (hi60Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = hi60Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 51:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (z(i8, i6, rh60Var2)) {
                        long jF = F(j, rh60Var2);
                        iB10 = hh60.b(i8 << 3);
                        iC2 = hh60.c(jF);
                        iS += iC2 + iB10;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (z(i8, i6, rh60Var2)) {
                        long jF2 = F(j, rh60Var2);
                        iB10 = hh60.b(i8 << 3);
                        iC2 = hh60.c(jF2);
                        iS += iC2 + iB10;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (z(i8, i6, rh60Var2)) {
                        long jB = B(j, rh60Var2);
                        iB10 = hh60.b(i8 << 3);
                        iC2 = hh60.c(jB);
                        iS += iC2 + iB10;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 1, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (z(i8, i6, rh60Var2)) {
                        int i19 = i8 << 3;
                        Object object3 = unsafe.getObject(rh60Var2, j);
                        if (object3 instanceof bh60) {
                            iB11 = hh60.b(i19);
                            iN2 = ((bh60) object3).n();
                            iS = n830.r(iN2, iN2, iB11, iS);
                        } else {
                            iB10 = hh60.b(i19);
                            iC2 = hh60.a((String) object3);
                            iS += iC2 + iB10;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (z(i8, i6, rh60Var2)) {
                        Object object4 = unsafe.getObject(rh60Var2, j);
                        xi60 xi60VarH5 = H(i6);
                        evg evgVar21 = yi60.a;
                        iB3 = hh60.b(i8 << 3);
                        iA = ((rg60) object4).a(xi60VarH5);
                        iS = n830.r(iA, iA, iB3, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (z(i8, i6, rh60Var2)) {
                        bh60 bh60Var2 = (bh60) unsafe.getObject(rh60Var2, j);
                        iB11 = hh60.b(i8 << 3);
                        iN2 = bh60Var2.n();
                        iS = n830.r(iN2, iN2, iB11, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (z(i8, i6, rh60Var2)) {
                        iB12 = B(j, rh60Var2);
                        iB13 = hh60.b(i8 << 3);
                        iS = n830.s(iB12, iB13, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 63:
                    if (z(i8, i6, rh60Var2)) {
                        long jB2 = B(j, rh60Var2);
                        iB10 = hh60.b(i8 << 3);
                        iC2 = hh60.c(jB2);
                        iS += iC2 + iB10;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 4, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (z(i8, i6, rh60Var2)) {
                        iS = n830.s(i8 << 3, 8, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (z(i8, i6, rh60Var2)) {
                        int iB16 = B(j, rh60Var2);
                        iB13 = hh60.b(i8 << 3);
                        iB12 = (iB16 >> 31) ^ (iB16 + iB16);
                        iS = n830.s(iB12, iB13, iS);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (z(i8, i6, rh60Var2)) {
                        long jF3 = F(j, rh60Var2);
                        iB10 = hh60.b(i8 << 3);
                        iC2 = hh60.c((jF3 >> 63) ^ (jF3 + jF3));
                        iS += iC2 + iB10;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (z(i8, i6, rh60Var2)) {
                        rg60 rg60Var3 = (rg60) unsafe.getObject(rh60Var2, j);
                        xi60 xi60VarH6 = H(i6);
                        int iB17 = hh60.b(i8 << 3);
                        i3 = iB17 + iB17;
                        iA2 = rg60Var3.a(xi60VarH6);
                        iK = iA2 + i3;
                        iS += iK;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                default:
                    i6 += 3;
                    i4 = 1048575;
                    break;
            }
        }
    }

    @Override // defpackage.xi60
    public final void i(Object obj, byte[] bArr, int i, int i2, u42 u42Var) throws zzgwz {
        A(obj, bArr, i, i2, 0, u42Var);
    }

    @Override // defpackage.xi60
    public final boolean j(rh60 rh60Var, rh60 rh60Var2) {
        boolean zH;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iE = E(i);
                long j = iE & 1048575;
                switch (D(iE)) {
                    case 0:
                        if (v(rh60Var, rh60Var2, i)) {
                            dd10 dd10Var = cj60.c;
                            if (Double.doubleToLongBits(dd10Var.q(j, rh60Var)) == Double.doubleToLongBits(dd10Var.q(j, rh60Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (v(rh60Var, rh60Var2, i)) {
                            dd10 dd10Var2 = cj60.c;
                            if (Float.floatToIntBits(dd10Var2.s(j, rh60Var)) == Float.floatToIntBits(dd10Var2.s(j, rh60Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (v(rh60Var, rh60Var2, i) && cj60.g(j, rh60Var) == cj60.g(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (v(rh60Var, rh60Var2, i) && cj60.g(j, rh60Var) == cj60.g(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (v(rh60Var, rh60Var2, i) && cj60.g(j, rh60Var) == cj60.g(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (v(rh60Var, rh60Var2, i)) {
                            dd10 dd10Var3 = cj60.c;
                            if (dd10Var3.E(j, rh60Var) == dd10Var3.E(j, rh60Var2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (v(rh60Var, rh60Var2, i) && yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (v(rh60Var, rh60Var2, i) && yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (v(rh60Var, rh60Var2, i) && yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (v(rh60Var, rh60Var2, i) && cj60.g(j, rh60Var) == cj60.g(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (v(rh60Var, rh60Var2, i) && cj60.f(j, rh60Var) == cj60.f(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (v(rh60Var, rh60Var2, i) && cj60.g(j, rh60Var) == cj60.g(j, rh60Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (v(rh60Var, rh60Var2, i) && yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2))) {
                            continue;
                            i += 3;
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
                        zH = yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2));
                        break;
                    case 50:
                        zH = yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2));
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
                        if (cj60.f(j2, rh60Var) == cj60.f(j2, rh60Var2) && yi60.h(cj60.h(j, rh60Var), cj60.h(j, rh60Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zH) {
                    i += 3;
                }
            } else if (rh60Var.zzt.equals(rh60Var2.zzt)) {
                return true;
            }
        }
        return false;
    }

    public final Object k(int i, Object obj) {
        xi60 xi60VarH = H(i);
        int iE = E(i) & 1048575;
        if (!w(i, obj)) {
            return xi60VarH.c();
        }
        Object object = l.getObject(obj, iE);
        if (y(object)) {
            return object;
        }
        rh60 rh60VarC = xi60VarH.c();
        if (object != null) {
            xi60VarH.b(rh60VarC, object);
        }
        return rh60VarC;
    }

    public final Object l(int i, int i2, Object obj) {
        xi60 xi60VarH = H(i2);
        if (!z(i, i2, obj)) {
            return xi60VarH.c();
        }
        Object object = l.getObject(obj, E(i2) & 1048575);
        if (y(object)) {
            return object;
        }
        rh60 rh60VarC = xi60VarH.c();
        if (object != null) {
            xi60VarH.b(rh60VarC, object);
        }
        return rh60VarC;
    }

    public final void o(int i, Object obj, Object obj2) {
        if (w(i, obj2)) {
            long jE = E(i) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(obj2, jE);
            if (object == null) {
                k530.f(coi.g("Source subfield ", this.a[i], " is present but null: ", obj2.toString()));
                return;
            }
            xi60 xi60VarH = H(i);
            if (!w(i, obj)) {
                if (y(object)) {
                    rh60 rh60VarC = xi60VarH.c();
                    xi60VarH.b(rh60VarC, object);
                    unsafe.putObject(obj, jE, rh60VarC);
                } else {
                    unsafe.putObject(obj, jE, object);
                }
                r(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jE);
            if (!y(object2)) {
                rh60 rh60VarC2 = xi60VarH.c();
                xi60VarH.b(rh60VarC2, object2);
                unsafe.putObject(obj, jE, rh60VarC2);
                object2 = rh60VarC2;
            }
            xi60VarH.b(object2, object);
        }
    }

    public final void p(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (z(i2, i, obj2)) {
            long jE = E(i) & 1048575;
            Unsafe unsafe = l;
            Object object = unsafe.getObject(obj2, jE);
            if (object == null) {
                k530.f(coi.g("Source subfield ", iArr[i], " is present but null: ", obj2.toString()));
                return;
            }
            xi60 xi60VarH = H(i);
            if (!z(i2, i, obj)) {
                if (y(object)) {
                    rh60 rh60VarC = xi60VarH.c();
                    xi60VarH.b(rh60VarC, object);
                    unsafe.putObject(obj, jE, rh60VarC);
                } else {
                    unsafe.putObject(obj, jE, object);
                }
                s(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jE);
            if (!y(object2)) {
                rh60 rh60VarC2 = xi60VarH.c();
                xi60VarH.b(rh60VarC2, object2);
                unsafe.putObject(obj, jE, rh60VarC2);
                object2 = rh60VarC2;
            }
            xi60VarH.b(object2, object);
        }
    }

    public final void q(int i, m13 m13Var, Object obj) throws zzgwy {
        zq3 zq3Var = (zq3) m13Var.d;
        long j = i & 1048575;
        if ((536870912 & i) != 0) {
            m13Var.y(2);
            cj60.l(obj, j, zq3Var.z());
        } else if (!this.f) {
            cj60.l(obj, j, m13Var.D());
        } else {
            m13Var.y(2);
            cj60.l(obj, j, zq3Var.y());
        }
    }

    public final void r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        cj60.j(obj, j, (1 << (i2 >>> 20)) | cj60.f(j, obj));
    }

    public final void s(int i, int i2, Object obj) {
        cj60.j(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final void t(int i, Object obj, Object obj2) {
        l.putObject(obj, E(i) & 1048575, obj2);
        r(i, obj);
    }

    public final void u(int i, int i2, Object obj, Object obj2) {
        l.putObject(obj, E(i2) & 1048575, obj2);
        s(i, i2, obj);
    }

    public final boolean v(rh60 rh60Var, rh60 rh60Var2, int i) {
        return w(i, rh60Var) == w(i, rh60Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean w(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = i2 & 1048575;
        if (j != 1048575) {
            if (((1 << (i2 >>> 20)) & cj60.f(j, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iE = E(i);
        long j2 = iE & 1048575;
        switch (D(iE)) {
            case 0:
                if (Double.doubleToRawLongBits(cj60.c.q(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(cj60.c.s(j2, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (cj60.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (cj60.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (cj60.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return cj60.c.E(j2, obj);
            case 8:
                Object objH = cj60.h(j2, obj);
                if (objH instanceof String) {
                    if (((String) objH).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objH instanceof bh60)) {
                    qfu.e();
                    return false;
                }
                if (bh60.c.equals(objH)) {
                    return false;
                }
                return true;
            case 9:
                if (cj60.h(j2, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (bh60.c.equals(cj60.h(j2, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (cj60.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (cj60.f(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (cj60.g(j2, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (cj60.h(j2, obj) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean x(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return w(i, obj);
        }
        return (i3 & i4) != 0;
    }

    public final boolean z(int i, int i2, Object obj) {
        return cj60.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }
}
