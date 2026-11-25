package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.internal.play_billing.zzen;
import com.google.android.gms.internal.play_billing.zzfq;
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
public final class pc60 implements zg60 {
    public static final int[] j = new int[0];
    public static final Unsafe k;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final lb50 e;
    public final int[] f;
    public final int g;
    public final int h;
    public final l060 i;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 6));
        } catch (Throwable unused) {
            unsafe = null;
        }
        k = unsafe;
    }

    public pc60(int[] iArr, Object[] objArr, int i, int i2, lb50 lb50Var, int[] iArr2, int i3, int i4, l060 l060Var, dwx dwxVar) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = iArr2;
        this.g = i3;
        this.h = i4;
        this.i = l060Var;
        this.e = lb50Var;
    }

    public static Field B(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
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
            throw new RuntimeException(sbW.toString(), e);
        }
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ot50) {
            return ((ot50) obj).s();
        }
        return true;
    }

    public static int s(long j2, Object obj) {
        return ((Integer) tm60.g(j2, obj)).intValue();
    }

    public static int u(int i) {
        return (i >>> 20) & 255;
    }

    public static long w(long j2, Object obj) {
        return ((Long) tm60.g(j2, obj)).longValue();
    }

    public final Object A(int i, int i2, Object obj) {
        zg60 zg60VarY = y(i2);
        if (!q(i, i2, obj)) {
            return zg60VarY.c();
        }
        Object object = k.getObject(obj, v(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        ot50 ot50VarC = zg60VarY.c();
        if (object != null) {
            zg60VarY.b(ot50VarC, object);
        }
        return ot50VarC;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[SYNTHETIC] */
    @Override // defpackage.zg60
    public final void a(Object obj) {
        if (!p(obj)) {
            return;
        }
        if (obj instanceof ot50) {
            ot50 ot50Var = (ot50) obj;
            ot50Var.r();
            ot50Var.zza = 0;
            ot50Var.p();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                this.i.getClass();
                fm60 fm60Var = ((ot50) obj).zzc;
                if (fm60Var.e) {
                    fm60Var.e = false;
                    return;
                }
                return;
            }
            int iV = v(i);
            int i2 = 1048575 & iV;
            int iU = u(iV);
            long j2 = i2;
            Unsafe unsafe = k;
            if (iU != 9) {
                if (iU != 60 && iU != 68) {
                    switch (iU) {
                        case 17:
                            if (n(i, obj)) {
                                y(i).a(unsafe.getObject(obj, j2));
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
                            kc50 kc50Var = (kc50) ((fw50) tm60.g(j2, obj));
                            if (kc50Var.b) {
                                kc50Var.b = false;
                            }
                            break;
                        case 50:
                            Object object = unsafe.getObject(obj, j2);
                            if (object != null) {
                                ((p860) object).b = false;
                                unsafe.putObject(obj, j2, object);
                            }
                            break;
                    }
                } else if (q(iArr[i], i, obj)) {
                    y(i).a(unsafe.getObject(obj, j2));
                }
            } else if (n(i, obj)) {
                y(i).a(unsafe.getObject(obj, j2));
            }
            i += 3;
        }
    }

    @Override // defpackage.zg60
    public final void b(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            k530.l("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                bi60.o(obj, obj2);
                return;
            }
            int iV = v(i);
            int i2 = iV & 1048575;
            int iU = u(iV);
            int i3 = iArr[i];
            long j2 = i2;
            switch (iU) {
                case 0:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        dd10 dd10Var = tm60.c;
                        dd10Var.x(obj3, j2, dd10Var.l(j2, obj2));
                        l(i, obj3);
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        dd10 dd10Var2 = tm60.c;
                        dd10Var2.A(obj3, j2, dd10Var2.r(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.c.a.putLong(obj3, j2, tm60.f(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.c.a.putLong(obj3, j2, tm60.f(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.c.a.putLong(obj3, j2, tm60.f(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        dd10 dd10Var3 = tm60.c;
                        dd10Var3.t(obj3, j2, dd10Var3.C(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.j(obj3, j2, tm60.g(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    j(i, obj3, obj2);
                    continue;
                    i += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.j(obj3, j2, tm60.g(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.c.a.putLong(obj3, j2, tm60.f(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (n(i, obj2)) {
                        tm60.i(obj3, j2, tm60.e(j2, obj2));
                        l(i, obj3);
                    } else {
                        continue;
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        obj3 = obj;
                        tm60.c.a.putLong(obj3, j2, tm60.f(j2, obj2));
                        l(i, obj3);
                    }
                    i += 3;
                    obj = obj3;
                    break;
                case 17:
                    j(i, obj, obj2);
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
                    fw50 fw50VarM = (fw50) tm60.g(j2, obj);
                    fw50 fw50Var = (fw50) tm60.g(j2, obj2);
                    int size = fw50VarM.size();
                    int size2 = fw50Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((kc50) fw50VarM).b) {
                            fw50VarM = fw50VarM.m(size2 + size);
                        }
                        fw50VarM.addAll(fw50Var);
                    }
                    if (size > 0) {
                        fw50Var = fw50VarM;
                    }
                    tm60.j(obj, j2, fw50Var);
                    break;
                case 50:
                    l060 l060Var = bi60.a;
                    tm60.j(obj, j2, fz50.c(tm60.g(j2, obj), tm60.g(j2, obj2)));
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
                    if (q(i3, i, obj2)) {
                        tm60.j(obj, j2, tm60.g(j2, obj2));
                        tm60.i(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    k(i, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i3, i, obj2)) {
                        tm60.j(obj, j2, tm60.g(j2, obj2));
                        tm60.i(obj, iArr[i + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    k(i, obj, obj2);
                    break;
            }
            obj3 = obj;
            i += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.zg60
    public final ot50 c() {
        return ((ot50) this.e).k();
    }

    @Override // defpackage.zg60
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i4 < this.g) {
            int i6 = this.f[i4];
            int[] iArr = this.a;
            int i7 = iArr[i6];
            int iV = v(i6);
            int i8 = iArr[i6 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i5) {
                if (i9 != 1048575) {
                    i3 = k.getInt(obj, i9);
                }
                i2 = i3;
                i = i9;
            } else {
                int i11 = i3;
                i = i5;
                i2 = i11;
            }
            if ((268435456 & iV) == 0 || o(obj, i6, i, i2, i10)) {
                int iU = u(iV);
                if (iU != 9 && iU != 17) {
                    if (iU != 27) {
                        if (iU == 60 || iU == 68) {
                            if (!q(i7, i6, obj) || y(i6).d(tm60.g(iV & 1048575, obj))) {
                            }
                        } else if (iU != 49) {
                            if (iU == 50 && !((p860) tm60.g(iV & 1048575, obj)).isEmpty()) {
                                int i12 = i6 / 3;
                                throw jwo.i(this.b[i12 + i12]);
                            }
                        }
                        i4++;
                        i5 = i;
                        i3 = i2;
                    }
                    List list = (List) tm60.g(iV & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        zg60 zg60VarY = y(i6);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (zg60VarY.d(list.get(i13))) {
                            }
                        }
                    }
                    i4++;
                    i5 = i;
                    i3 = i2;
                } else if (!o(obj, i6, i, i2, i10) || y(i6).d(tm60.g(iV & 1048575, obj))) {
                    i4++;
                    i5 = i;
                    i3 = i2;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0366  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:231:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:234:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    @Override // defpackage.zg60
    public final int e(lb50 lb50Var) {
        int i;
        int iB;
        int iC;
        int iB2;
        int iK;
        int iB3;
        int iB4;
        int i2;
        int iB5;
        int iH;
        int i3;
        int iB6;
        int iB7;
        int size;
        int iN;
        int iB8;
        int iB9;
        int iB10;
        int size2;
        int iB11;
        int iB12;
        int iB13;
        int iC2;
        int iB14;
        int iK2;
        int iS;
        int iB15;
        int i4 = 1048575;
        int i5 = 1048575;
        int i6 = 0;
        int i7 = 0;
        int iQ = 0;
        while (true) {
            int[] iArr = this.a;
            if (i6 >= iArr.length) {
                return ((ot50) lb50Var).zzc.a() + iQ;
            }
            int iV = v(i6);
            int iU = u(iV);
            int i8 = iArr[i6];
            int i9 = iArr[i6 + 2];
            int i10 = i9 & i4;
            Unsafe unsafe = k;
            if (iU <= 17) {
                if (i10 != i5) {
                    i7 = i10 == i4 ? 0 : unsafe.getInt(lb50Var, i10);
                    i5 = i10;
                }
                i = 1 << (i9 >>> 20);
            } else {
                i = 0;
            }
            int i11 = iV & i4;
            if (iU >= wp50.zzJ.zza()) {
                wp50.zzW.zza();
            }
            long j2 = i11;
            switch (iU) {
                case 0:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 1:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 2:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        long j3 = unsafe.getLong(lb50Var, j2);
                        iB = yk50.b(i8 << 3);
                        iC = yk50.c(j3);
                        iH = iC + iB;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 3:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        long j4 = unsafe.getLong(lb50Var, j2);
                        iB = yk50.b(i8 << 3);
                        iC = yk50.c(j4);
                        iH = iC + iB;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 4:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        long j5 = unsafe.getInt(lb50Var, j2);
                        iB = yk50.b(i8 << 3);
                        iC = yk50.c(j5);
                        iH = iC + iB;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 5:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 6:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 7:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 1, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 8:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        int i12 = i8 << 3;
                        Object object = unsafe.getObject(lb50Var, j2);
                        if (object instanceof li50) {
                            iB2 = yk50.b(i12);
                            iK = ((li50) object).k();
                            iQ = n830.b(iK, iK, iB2, iQ);
                        } else {
                            iB = yk50.b(i12);
                            iC = yk50.a((String) object);
                            iH = iC + iB;
                            iQ += iH;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 9:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        Object object2 = unsafe.getObject(lb50Var, j2);
                        zg60 zg60VarY = y(i6);
                        l060 l060Var = bi60.a;
                        iB3 = yk50.b(i8 << 3);
                        iB4 = ((lb50) object2).b(zg60VarY);
                        iQ = n830.b(iB4, iB4, iB3, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 10:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        li50 li50Var = (li50) unsafe.getObject(lb50Var, j2);
                        iB2 = yk50.b(i8 << 3);
                        iK = li50Var.k();
                        iQ = n830.b(iK, iK, iB2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 11:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        i2 = unsafe.getInt(lb50Var, j2);
                        iB5 = yk50.b(i8 << 3);
                        iQ = n830.q(i2, iB5, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 12:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        long j6 = unsafe.getInt(lb50Var, j2);
                        iB = yk50.b(i8 << 3);
                        iC = yk50.c(j6);
                        iH = iC + iB;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 13:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 14:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 15:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        int i13 = unsafe.getInt(lb50Var, j2);
                        iB5 = yk50.b(i8 << 3);
                        i2 = (i13 >> 31) ^ (i13 + i13);
                        iQ = n830.q(i2, iB5, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 16:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        long j7 = unsafe.getLong(lb50Var, j2);
                        iB = yk50.b(i8 << 3);
                        iC = yk50.c((j7 >> 63) ^ (j7 + j7));
                        iH = iC + iB;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 17:
                    if (o(lb50Var, i6, i5, i7, i)) {
                        lb50 lb50Var2 = (lb50) unsafe.getObject(lb50Var, j2);
                        zg60 zg60VarY2 = y(i6);
                        int iB16 = yk50.b(i8 << 3);
                        i3 = iB16 + iB16;
                        iB6 = lb50Var2.b(zg60VarY2);
                        iH = iB6 + i3;
                        iQ += iH;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 18:
                    iH = bi60.h(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 19:
                    iH = bi60.g(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var2 = bi60.a;
                    if (list.size() == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = (yk50.b(i8 << 3) * list.size()) + bi60.j(list);
                    }
                    iQ += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var3 = bi60.a;
                    size = list2.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.n(list2);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var4 = bi60.a;
                    size = list3.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.i(list3);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 23:
                    iH = bi60.h(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 24:
                    iH = bi60.g(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    List list4 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var5 = bi60.a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iB7 = 0;
                    } else {
                        iB7 = (yk50.b(i8 << 3) + 1) * size3;
                    }
                    iQ += iB7;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list5 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var6 = bi60.a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iB9 = 0;
                    } else {
                        iB9 = yk50.b(i8 << 3) * size4;
                        if (list5 instanceof a260) {
                            a260 a260Var = (a260) list5;
                            for (int i14 = 0; i14 < size4; i14++) {
                                Object objB = a260Var.b();
                                if (objB instanceof li50) {
                                    int iK3 = ((li50) objB).k();
                                    iB9 = n830.q(iK3, iK3, iB9);
                                } else {
                                    iB9 = yk50.a((String) objB) + iB9;
                                }
                            }
                        } else {
                            for (int i15 = 0; i15 < size4; i15++) {
                                Object obj = list5.get(i15);
                                if (obj instanceof li50) {
                                    int iK4 = ((li50) obj).k();
                                    iB9 = n830.q(iK4, iK4, iB9);
                                } else {
                                    iB9 = yk50.a((String) obj) + iB9;
                                }
                            }
                        }
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list6 = (List) unsafe.getObject(lb50Var, j2);
                    zg60 zg60VarY3 = y(i6);
                    l060 l060Var7 = bi60.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iB10 = 0;
                    } else {
                        iB10 = yk50.b(i8 << 3) * size5;
                        for (int i16 = 0; i16 < size5; i16++) {
                            int iB17 = ((lb50) list6.get(i16)).b(zg60VarY3);
                            iB10 = n830.q(iB17, iB17, iB10);
                        }
                    }
                    iQ += iB10;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list7 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var8 = bi60.a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iB9 = 0;
                    } else {
                        iB9 = yk50.b(i8 << 3) * size6;
                        for (int i17 = 0; i17 < list7.size(); i17++) {
                            int iK5 = ((li50) list7.get(i17)).k();
                            iB9 = n830.q(iK5, iK5, iB9);
                        }
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list8 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var9 = bi60.a;
                    size = list8.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.m(list8);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var10 = bi60.a;
                    size = list9.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.f(list9);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    iH = bi60.g(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 32:
                    iH = bi60.h(i8, (List) unsafe.getObject(lb50Var, j2));
                    iQ += iH;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list10 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var11 = bi60.a;
                    size = list10.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.k(list10);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list11 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var12 = bi60.a;
                    size = list11.size();
                    if (size == 0) {
                        iB9 = 0;
                    } else {
                        iN = bi60.l(list11);
                        iB8 = yk50.b(i8 << 3);
                        iB9 = (iB8 * size) + iN;
                    }
                    iQ += iB9;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    List list12 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var13 = bi60.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    List list13 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var14 = bi60.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    size2 = bi60.j((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    size2 = bi60.n((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    size2 = bi60.i((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var15 = bi60.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var16 = bi60.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    List list16 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var17 = bi60.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    size2 = bi60.m((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 44:
                    size2 = bi60.f((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var18 = bi60.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(lb50Var, j2);
                    l060 l060Var19 = bi60.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 47:
                    size2 = bi60.k((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 48:
                    size2 = bi60.l((List) unsafe.getObject(lb50Var, j2));
                    if (size2 > 0) {
                        iB11 = yk50.b(i8 << 3);
                        iQ = n830.b(size2, iB11, size2, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(lb50Var, j2);
                    zg60 zg60VarY4 = y(i6);
                    l060 l060Var20 = bi60.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        iB12 = 0;
                    } else {
                        iB12 = 0;
                        for (int i18 = 0; i18 < size7; i18++) {
                            lb50 lb50Var3 = (lb50) list19.get(i18);
                            int iB18 = yk50.b(i8 << 3);
                            iB12 += lb50Var3.b(zg60VarY4) + iB18 + iB18;
                        }
                    }
                    iQ += iB12;
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 50:
                    int i19 = i6 / 3;
                    p860 p860Var = (p860) unsafe.getObject(lb50Var, j2);
                    if (this.b[i19 + i19] != null) {
                        rbc.f();
                        return 0;
                    }
                    if (p860Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = p860Var.entrySet().iterator();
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
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 52:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 53:
                    if (q(i8, i6, lb50Var)) {
                        long jW = w(j2, lb50Var);
                        iB13 = yk50.b(i8 << 3);
                        iC2 = yk50.c(jW);
                        iQ += iC2 + iB13;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 54:
                    if (q(i8, i6, lb50Var)) {
                        long jW2 = w(j2, lb50Var);
                        iB13 = yk50.b(i8 << 3);
                        iC2 = yk50.c(jW2);
                        iQ += iC2 + iB13;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 55:
                    if (q(i8, i6, lb50Var)) {
                        long jS = s(j2, lb50Var);
                        iB13 = yk50.b(i8 << 3);
                        iC2 = yk50.c(jS);
                        iQ += iC2 + iB13;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 57:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 58:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 1, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 59:
                    if (q(i8, i6, lb50Var)) {
                        int i20 = i8 << 3;
                        Object object3 = unsafe.getObject(lb50Var, j2);
                        if (object3 instanceof li50) {
                            iB14 = yk50.b(i20);
                            iK2 = ((li50) object3).k();
                            iQ = n830.b(iK2, iK2, iB14, iQ);
                        } else {
                            iB13 = yk50.b(i20);
                            iC2 = yk50.a((String) object3);
                            iQ += iC2 + iB13;
                        }
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (q(i8, i6, lb50Var)) {
                        Object object4 = unsafe.getObject(lb50Var, j2);
                        zg60 zg60VarY5 = y(i6);
                        l060 l060Var21 = bi60.a;
                        iB3 = yk50.b(i8 << 3);
                        iB4 = ((lb50) object4).b(zg60VarY5);
                        iQ = n830.b(iB4, iB4, iB3, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 61:
                    if (q(i8, i6, lb50Var)) {
                        li50 li50Var2 = (li50) unsafe.getObject(lb50Var, j2);
                        iB14 = yk50.b(i8 << 3);
                        iK2 = li50Var2.k();
                        iQ = n830.b(iK2, iK2, iB14, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 62:
                    if (q(i8, i6, lb50Var)) {
                        iS = s(j2, lb50Var);
                        iB15 = yk50.b(i8 << 3);
                        iQ = n830.q(iS, iB15, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 63:
                    if (q(i8, i6, lb50Var)) {
                        long jS2 = s(j2, lb50Var);
                        iB13 = yk50.b(i8 << 3);
                        iC2 = yk50.c(jS2);
                        iQ += iC2 + iB13;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 64:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 4, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 65:
                    if (q(i8, i6, lb50Var)) {
                        iQ = n830.q(i8 << 3, 8, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 66:
                    if (q(i8, i6, lb50Var)) {
                        int iS2 = s(j2, lb50Var);
                        iB15 = yk50.b(i8 << 3);
                        iS = (iS2 >> 31) ^ (iS2 + iS2);
                        iQ = n830.q(iS, iB15, iQ);
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 67:
                    if (q(i8, i6, lb50Var)) {
                        long jW3 = w(j2, lb50Var);
                        iB13 = yk50.b(i8 << 3);
                        iC2 = yk50.c((jW3 >> 63) ^ (jW3 + jW3));
                        iQ += iC2 + iB13;
                    }
                    i6 += 3;
                    i4 = 1048575;
                    break;
                case 68:
                    if (q(i8, i6, lb50Var)) {
                        lb50 lb50Var4 = (lb50) unsafe.getObject(lb50Var, j2);
                        zg60 zg60VarY6 = y(i6);
                        int iB19 = yk50.b(i8 << 3);
                        i3 = iB19 + iB19;
                        iB6 = lb50Var4.b(zg60VarY6);
                        iH = iB6 + i3;
                        iQ += iH;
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

    @Override // defpackage.zg60
    public final boolean f(ot50 ot50Var, ot50 ot50Var2) {
        boolean zE;
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i < iArr.length) {
                int iV = v(i);
                long j2 = iV & 1048575;
                switch (u(iV)) {
                    case 0:
                        if (m(ot50Var, ot50Var2, i)) {
                            dd10 dd10Var = tm60.c;
                            if (Double.doubleToLongBits(dd10Var.l(j2, ot50Var)) == Double.doubleToLongBits(dd10Var.l(j2, ot50Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 1:
                        if (m(ot50Var, ot50Var2, i)) {
                            dd10 dd10Var2 = tm60.c;
                            if (Float.floatToIntBits(dd10Var2.r(j2, ot50Var)) == Float.floatToIntBits(dd10Var2.r(j2, ot50Var2))) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 2:
                        if (m(ot50Var, ot50Var2, i) && tm60.f(j2, ot50Var) == tm60.f(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 3:
                        if (m(ot50Var, ot50Var2, i) && tm60.f(j2, ot50Var) == tm60.f(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 4:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 5:
                        if (m(ot50Var, ot50Var2, i) && tm60.f(j2, ot50Var) == tm60.f(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 6:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 7:
                        if (m(ot50Var, ot50Var2, i)) {
                            dd10 dd10Var3 = tm60.c;
                            if (dd10Var3.C(j2, ot50Var) == dd10Var3.C(j2, ot50Var2)) {
                                continue;
                                i += 3;
                            }
                        }
                        break;
                    case 8:
                        if (m(ot50Var, ot50Var2, i) && bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 9:
                        if (m(ot50Var, ot50Var2, i) && bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 10:
                        if (m(ot50Var, ot50Var2, i) && bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 11:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 12:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 13:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 14:
                        if (m(ot50Var, ot50Var2, i) && tm60.f(j2, ot50Var) == tm60.f(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 15:
                        if (m(ot50Var, ot50Var2, i) && tm60.e(j2, ot50Var) == tm60.e(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 16:
                        if (m(ot50Var, ot50Var2, i) && tm60.f(j2, ot50Var) == tm60.f(j2, ot50Var2)) {
                            continue;
                            i += 3;
                        }
                        break;
                    case 17:
                        if (m(ot50Var, ot50Var2, i) && bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2))) {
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
                        zE = bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2));
                        break;
                    case 50:
                        zE = bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2));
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
                        long j3 = iArr[i + 2] & 1048575;
                        if (tm60.e(j3, ot50Var) == tm60.e(j3, ot50Var2) && bi60.e(tm60.g(j2, ot50Var), tm60.g(j2, ot50Var2))) {
                            continue;
                            i += 3;
                        }
                        break;
                    default:
                        continue;
                        i += 3;
                        break;
                }
                if (zE) {
                    i += 3;
                }
            } else if (ot50Var.zzc.equals(ot50Var2.zzc)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.zg60
    public final void g(Object obj, fe20 fe20Var) throws zzen {
        int i;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (true) {
            int[] iArr = this.a;
            if (i3 >= iArr.length) {
                ((ot50) obj).zzc.d(fe20Var);
                return;
            }
            int iV = v(i3);
            int iU = u(iV);
            int i6 = iArr[i3];
            Unsafe unsafe = k;
            if (iU <= 17) {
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
            long j2 = iV & i2;
            switch (iU) {
                case 0:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).h(i6, Double.doubleToRawLongBits(tm60.c.l(j2, obj)));
                    }
                    break;
                case 1:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).f(i6, Float.floatToRawIntBits(tm60.c.r(j2, obj)));
                    }
                    break;
                case 2:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).p(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).p(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).j(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).h(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).f(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    if (!o(obj, i3, i5, i4, i)) {
                        continue;
                    } else {
                        byte bC = tm60.c.C(j2, obj);
                        yk50 yk50Var = (yk50) fe20Var.c;
                        yk50Var.o(i6 << 3);
                        int i9 = yk50Var.d;
                        try {
                            int i10 = i9 + 1;
                            try {
                                yk50Var.b[i9] = bC;
                                yk50Var.d = i10;
                            } catch (IndexOutOfBoundsException e) {
                                e = e;
                                i9 = i10;
                                throw new zzen(i9, yk50Var.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e2) {
                            e = e2;
                        }
                    }
                    break;
                case 8:
                    if (o(obj, i3, i5, i4, i)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            ((yk50) fe20Var.c).l(i6, (String) object);
                        } else {
                            ((yk50) fe20Var.c).e(i6, (li50) object);
                        }
                    }
                    break;
                case 9:
                    if (o(obj, i3, i5, i4, i)) {
                        fe20Var.h(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 10:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).e(i6, (li50) unsafe.getObject(obj, j2));
                    }
                    break;
                case 11:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).n(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).j(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 13:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).f(i6, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    if (o(obj, i3, i5, i4, i)) {
                        ((yk50) fe20Var.c).h(i6, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    if (o(obj, i3, i5, i4, i)) {
                        int i11 = unsafe.getInt(obj, j2);
                        ((yk50) fe20Var.c).n(i6, (i11 >> 31) ^ (i11 + i11));
                    }
                    break;
                case 16:
                    if (o(obj, i3, i5, i4, i)) {
                        long j3 = unsafe.getLong(obj, j2);
                        ((yk50) fe20Var.c).p(i6, (j3 >> 63) ^ (j3 + j3));
                    }
                    break;
                case 17:
                    if (o(obj, i3, i5, i4, i)) {
                        fe20Var.g(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 18:
                    bi60.q(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 19:
                    bi60.u(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 20:
                    bi60.w(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 21:
                    bi60.d(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 22:
                    bi60.v(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 23:
                    bi60.t(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 24:
                    bi60.s(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    bi60.p(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    int i12 = iArr[i3];
                    List list = (List) unsafe.getObject(obj, j2);
                    l060 l060Var = bi60.a;
                    if (list != null && !list.isEmpty()) {
                        yk50 yk50Var2 = (yk50) fe20Var.c;
                        if (list instanceof a260) {
                            a260 a260Var = (a260) list;
                            for (int i13 = 0; i13 < list.size(); i13++) {
                                Object objB = a260Var.b();
                                if (objB instanceof String) {
                                    yk50Var2.l(i12, (String) objB);
                                } else {
                                    yk50Var2.e(i12, (li50) objB);
                                }
                            }
                        } else {
                            for (int i14 = 0; i14 < list.size(); i14++) {
                                yk50Var2.l(i12, (String) list.get(i14));
                            }
                        }
                    }
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    int i15 = iArr[i3];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    zg60 zg60VarY = y(i3);
                    l060 l060Var2 = bi60.a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i16 = 0; i16 < list2.size(); i16++) {
                            fe20Var.h(i15, list2.get(i16), zg60VarY);
                        }
                    }
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    int i17 = iArr[i3];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    l060 l060Var3 = bi60.a;
                    if (list3 != null && !list3.isEmpty()) {
                        fe20Var.getClass();
                        for (int i18 = 0; i18 < list3.size(); i18++) {
                            ((yk50) fe20Var.c).e(i17, (li50) list3.get(i18));
                        }
                    }
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    bi60.c(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 30:
                    bi60.r(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    bi60.x(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case 32:
                    bi60.y(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    bi60.a(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    bi60.b(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, false);
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    bi60.q(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    bi60.u(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    bi60.w(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    bi60.d(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    bi60.v(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 40:
                    bi60.t(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 41:
                    bi60.s(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    bi60.p(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    bi60.c(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 44:
                    bi60.r(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 45:
                    bi60.x(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 46:
                    bi60.y(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 47:
                    bi60.a(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 48:
                    bi60.b(iArr[i3], (List) unsafe.getObject(obj, j2), fe20Var, true);
                    break;
                case 49:
                    int i19 = iArr[i3];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    zg60 zg60VarY2 = y(i3);
                    l060 l060Var4 = bi60.a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i20 = 0; i20 < list4.size(); i20++) {
                            fe20Var.g(i19, list4.get(i20), zg60VarY2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        int i21 = i3 / 3;
                        throw jwo.i(this.b[i21 + i21]);
                    }
                    break;
                    break;
                case 51:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).h(i6, Double.doubleToRawLongBits(((Double) tm60.g(j2, obj)).doubleValue()));
                    }
                    break;
                case 52:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).f(i6, Float.floatToRawIntBits(((Float) tm60.g(j2, obj)).floatValue()));
                    }
                    break;
                case 53:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).p(i6, w(j2, obj));
                    }
                    break;
                case 54:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).p(i6, w(j2, obj));
                    }
                    break;
                case 55:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).j(i6, s(j2, obj));
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).h(i6, w(j2, obj));
                    }
                    break;
                case 57:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).f(i6, s(j2, obj));
                    }
                    break;
                case 58:
                    if (!q(i6, i3, obj)) {
                        continue;
                    } else {
                        byte bBooleanValue = ((Boolean) tm60.g(j2, obj)).booleanValue();
                        yk50 yk50Var3 = (yk50) fe20Var.c;
                        yk50Var3.o(i6 << 3);
                        int i22 = yk50Var3.d;
                        try {
                            int i23 = i22 + 1;
                            try {
                                yk50Var3.b[i22] = bBooleanValue;
                                yk50Var3.d = i23;
                            } catch (IndexOutOfBoundsException e3) {
                                e = e3;
                                i22 = i23;
                                throw new zzen(i22, yk50Var3.c, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e4) {
                            e = e4;
                        }
                    }
                    break;
                case 59:
                    if (q(i6, i3, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            ((yk50) fe20Var.c).l(i6, (String) object2);
                        } else {
                            ((yk50) fe20Var.c).e(i6, (li50) object2);
                        }
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (q(i6, i3, obj)) {
                        fe20Var.h(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
                case 61:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).e(i6, (li50) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).n(i6, s(j2, obj));
                    }
                    break;
                case 63:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).j(i6, s(j2, obj));
                    }
                    break;
                case 64:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).f(i6, s(j2, obj));
                    }
                    break;
                case 65:
                    if (q(i6, i3, obj)) {
                        ((yk50) fe20Var.c).h(i6, w(j2, obj));
                    }
                    break;
                case 66:
                    if (q(i6, i3, obj)) {
                        int iS = s(j2, obj);
                        ((yk50) fe20Var.c).n(i6, (iS >> 31) ^ (iS + iS));
                    }
                    break;
                case 67:
                    if (q(i6, i3, obj)) {
                        long jW = w(j2, obj);
                        ((yk50) fe20Var.c).p(i6, (jW >> 63) ^ (jW + jW));
                    }
                    break;
                case 68:
                    if (q(i6, i3, obj)) {
                        fe20Var.g(i6, unsafe.getObject(obj, j2), y(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
    }

    @Override // defpackage.zg60
    public final void h(Object obj, byte[] bArr, int i, int i2, u42 u42Var) throws zzfq {
        r(obj, bArr, i, i2, 0, u42Var);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00db A[PHI: r1
  0x00db: PHI (r1v34 int) = (r1v10 int), (r1v35 int) binds: [B:85:0x01ea, B:43:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.zg60
    public final int i(ot50 ot50Var) {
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
                return ot50Var.zzc.hashCode() + (i6 * 53);
            }
            int iV = v(i5);
            int i7 = 1048575 & iV;
            int iU = u(iV);
            int i8 = iArr[i5];
            long j2 = i7;
            int i9 = 1237;
            int iHashCode = 37;
            switch (iU) {
                case 0:
                    i = i6 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(tm60.c.l(j2, ot50Var));
                    Charset charset = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 1:
                    i2 = i6 * 53;
                    iFloatToIntBits = Float.floatToIntBits(tm60.c.r(j2, ot50Var));
                    i6 = iFloatToIntBits + i2;
                    break;
                case 2:
                    i = i6 * 53;
                    jDoubleToLongBits = tm60.f(j2, ot50Var);
                    Charset charset2 = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 3:
                    i = i6 * 53;
                    jDoubleToLongBits = tm60.f(j2, ot50Var);
                    Charset charset3 = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 4:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 5:
                    i = i6 * 53;
                    jDoubleToLongBits = tm60.f(j2, ot50Var);
                    Charset charset4 = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 6:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 7:
                    i3 = i6 * 53;
                    boolean zC = tm60.c.C(j2, ot50Var);
                    Charset charset5 = ex50.a;
                    if (zC) {
                        i9 = 1231;
                    }
                    i6 = i9 + i3;
                    break;
                case 8:
                    i2 = i6 * 53;
                    iFloatToIntBits = ((String) tm60.g(j2, ot50Var)).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 9:
                    i4 = i6 * 53;
                    Object objG = tm60.g(j2, ot50Var);
                    if (objG != null) {
                        iHashCode = objG.hashCode();
                    }
                    i6 = i4 + iHashCode;
                    break;
                case 10:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 11:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 12:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 13:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 14:
                    i = i6 * 53;
                    jDoubleToLongBits = tm60.f(j2, ot50Var);
                    Charset charset6 = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 15:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.e(j2, ot50Var);
                    i6 = iFloatToIntBits + i2;
                    break;
                case 16:
                    i = i6 * 53;
                    jDoubleToLongBits = tm60.f(j2, ot50Var);
                    Charset charset7 = ex50.a;
                    i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    break;
                case 17:
                    i4 = i6 * 53;
                    Object objG2 = tm60.g(j2, ot50Var);
                    if (objG2 != null) {
                        iHashCode = objG2.hashCode();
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
                    iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 50:
                    i2 = i6 * 53;
                    iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                    i6 = iFloatToIntBits + i2;
                    break;
                case 51:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(((Double) tm60.g(j2, ot50Var)).doubleValue());
                        Charset charset8 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 52:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = Float.floatToIntBits(((Float) tm60.g(j2, ot50Var)).floatValue());
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 53:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = w(j2, ot50Var);
                        Charset charset9 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 54:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = w(j2, ot50Var);
                        Charset charset10 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 55:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = w(j2, ot50Var);
                        Charset charset11 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 57:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 58:
                    if (q(i8, i5, ot50Var)) {
                        i3 = i6 * 53;
                        boolean zBooleanValue = ((Boolean) tm60.g(j2, ot50Var)).booleanValue();
                        Charset charset12 = ex50.a;
                        if (zBooleanValue) {
                            i9 = 1231;
                        }
                        i6 = i9 + i3;
                    }
                    break;
                case 59:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = ((String) tm60.g(j2, ot50Var)).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 61:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 62:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 63:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 64:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 65:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = w(j2, ot50Var);
                        Charset charset13 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 66:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = s(j2, ot50Var);
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
                case 67:
                    if (q(i8, i5, ot50Var)) {
                        i = i6 * 53;
                        jDoubleToLongBits = w(j2, ot50Var);
                        Charset charset14 = ex50.a;
                        i6 = i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
                    }
                    break;
                case 68:
                    if (q(i8, i5, ot50Var)) {
                        i2 = i6 * 53;
                        iFloatToIntBits = tm60.g(j2, ot50Var).hashCode();
                        i6 = iFloatToIntBits + i2;
                    }
                    break;
            }
            i5 += 3;
        }
    }

    public final void j(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long jV = v(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, jV);
            if (object == null) {
                k530.f(coi.g("Source subfield ", this.a[i], " is present but null: ", obj2.toString()));
                return;
            }
            zg60 zg60VarY = y(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    ot50 ot50VarC = zg60VarY.c();
                    zg60VarY.b(ot50VarC, object);
                    unsafe.putObject(obj, jV, ot50VarC);
                } else {
                    unsafe.putObject(obj, jV, object);
                }
                l(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jV);
            if (!p(object2)) {
                ot50 ot50VarC2 = zg60VarY.c();
                zg60VarY.b(ot50VarC2, object2);
                unsafe.putObject(obj, jV, ot50VarC2);
                object2 = ot50VarC2;
            }
            zg60VarY.b(object2, object);
        }
    }

    public final void k(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long jV = v(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, jV);
            if (object == null) {
                k530.f(coi.g("Source subfield ", iArr[i], " is present but null: ", obj2.toString()));
                return;
            }
            zg60 zg60VarY = y(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    ot50 ot50VarC = zg60VarY.c();
                    zg60VarY.b(ot50VarC, object);
                    unsafe.putObject(obj, jV, ot50VarC);
                } else {
                    unsafe.putObject(obj, jV, object);
                }
                tm60.i(obj, iArr[i + 2] & 1048575, i2);
                return;
            }
            Object object2 = unsafe.getObject(obj, jV);
            if (!p(object2)) {
                ot50 ot50VarC2 = zg60VarY.c();
                zg60VarY.b(ot50VarC2, object2);
                unsafe.putObject(obj, jV, ot50VarC2);
                object2 = ot50VarC2;
            }
            zg60VarY.b(object2, object);
        }
    }

    public final void l(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        tm60.i(obj, j2, (1 << (i2 >>> 20)) | tm60.e(j2, obj));
    }

    public final boolean m(ot50 ot50Var, ot50 ot50Var2, int i) {
        return n(i, ot50Var) == n(i, ot50Var2);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6 A[RETURN] */
    public final boolean n(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            if (((1 << (i2 >>> 20)) & tm60.e(j2, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iV = v(i);
        long j3 = iV & 1048575;
        switch (u(iV)) {
            case 0:
                if (Double.doubleToRawLongBits(tm60.c.l(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(tm60.c.r(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (tm60.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (tm60.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (tm60.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return tm60.c.C(j3, obj);
            case 8:
                Object objG = tm60.g(j3, obj);
                if (objG instanceof String) {
                    if (((String) objG).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objG instanceof li50)) {
                    qfu.e();
                    return false;
                }
                if (li50.d.equals(objG)) {
                    return false;
                }
                return true;
            case 9:
                if (tm60.g(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (li50.d.equals(tm60.g(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (tm60.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (tm60.e(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (tm60.f(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (tm60.g(j3, obj) != null) {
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
        return tm60.e((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 38901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final int r(java.lang.Object r39, byte[] r40, int r41, int r42, int r43, defpackage.u42 r44) throws com.google.android.gms.internal.play_billing.zzfq {
        /*
            Method dump skipped, instruction units count: 3890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pc60.r(java.lang.Object, byte[], int, int, int, u42):int");
    }

    public final int t(int i, int i2) {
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

    public final int v(int i) {
        return this.a[i + 1];
    }

    public final dv50 x(int i) {
        int i2 = i / 3;
        return (dv50) this.b[i2 + i2 + 1];
    }

    public final zg60 y(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        zg60 zg60Var = (zg60) objArr[i3];
        if (zg60Var != null) {
            return zg60Var;
        }
        zg60 zg60VarB = jf60.c.b((Class) objArr[i3 + 1]);
        objArr[i3] = zg60VarB;
        return zg60VarB;
    }

    public final Object z(int i, Object obj) {
        zg60 zg60VarY = y(i);
        int iV = v(i) & 1048575;
        if (!n(i, obj)) {
            return zg60VarY.c();
        }
        Object object = k.getObject(obj, iV);
        if (p(object)) {
            return object;
        }
        ot50 ot50VarC = zg60VarY.c();
        if (object != null) {
            zg60VarY.b(ot50VarC, object);
        }
        return ot50VarC;
    }
}
