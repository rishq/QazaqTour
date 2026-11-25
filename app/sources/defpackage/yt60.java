package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.internal.measurement.zzjc$zzb;
import com.google.android.gms.internal.measurement.zzkb;
import com.mapbox.maps.MapView;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.AccessController;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yt60 implements qu60 {
    public static final int[] i = new int[0];
    public static final Unsafe j;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final vn60 e;
    public final int[] f;
    public final int g;
    public final int h;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new c3((byte) 8));
        } catch (Throwable unused) {
            unsafe = null;
        }
        j = unsafe;
    }

    public yt60(int[] iArr, Object[] objArr, int i2, int i3, vn60 vn60Var, int[] iArr2, int i4, int i5, y060 y060Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i2;
        this.d = i3;
        this.f = iArr2;
        this.g = i4;
        this.h = i5;
        this.e = vn60Var;
    }

    public static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof dr60) {
            return ((dr60) obj).l();
        }
        return true;
    }

    public static Field n(Class cls, String str) {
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

    public static int t(long j2, Object obj) {
        return ((Integer) fv60.j(j2, obj)).intValue();
    }

    public static long x(long j2, Object obj) {
        return ((Long) fv60.j(j2, obj)).longValue();
    }

    public final Object A(int i2) {
        return this.b[(i2 / 3) << 1];
    }

    @Override // defpackage.qu60
    public final boolean a(Object obj) {
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.g) {
            int i7 = this.f[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int iS = s(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = j.getInt(obj, i10);
                }
                i3 = i5;
                i2 = i10;
            } else {
                int i12 = i5;
                i2 = i4;
                i3 = i12;
            }
            if ((268435456 & iS) == 0 || p(obj, i7, i2, i3, i11)) {
                int i13 = (267386880 & iS) >>> 20;
                if (i13 != 9 && i13 != 17) {
                    if (i13 != 27) {
                        if (i13 == 60 || i13 == 68) {
                            if (!u(i8, i7, obj) || z(i7).a(fv60.j(iS & 1048575, obj))) {
                            }
                        } else if (i13 != 49) {
                            if (i13 == 50 && !((dt60) fv60.j(iS & 1048575, obj)).isEmpty()) {
                                if (A(i7) == null) {
                                    throw new NoSuchMethodError();
                                }
                                rbc.f();
                                return false;
                            }
                        }
                        i6++;
                        i4 = i2;
                        i5 = i3;
                    }
                    List list = (List) fv60.j(iS & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        qu60 qu60VarZ = z(i7);
                        for (int i14 = 0; i14 < list.size(); i14++) {
                            if (qu60VarZ.a(list.get(i14))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i2;
                    i5 = i3;
                } else if (!p(obj, i7, i2, i3, i11) || z(i7).a(fv60.j(iS & 1048575, obj))) {
                    i6++;
                    i4 = i2;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.qu60
    public final dr60 b() {
        return (dr60) ((dr60) this.e).c(4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a  */
    @Override // defpackage.qu60
    public final boolean c(dr60 dr60Var, dr60 dr60Var2) {
        int[] iArr = this.a;
        int length = iArr.length;
        int i2 = 0;
        while (true) {
            boolean zV = true;
            if (i2 < length) {
                int iS = s(i2);
                long j2 = iS & 1048575;
                switch ((iS & 267386880) >>> 20) {
                    case 0:
                        if (!w(dr60Var, dr60Var2, i2)) {
                            zV = false;
                        } else {
                            dd10 dd10Var = fv60.c;
                            if (Double.doubleToLongBits(dd10Var.l(j2, dr60Var)) != Double.doubleToLongBits(dd10Var.l(j2, dr60Var2))) {
                                zV = false;
                            }
                        }
                        break;
                    case 1:
                        if (!w(dr60Var, dr60Var2, i2)) {
                            zV = false;
                        } else {
                            dd10 dd10Var2 = fv60.c;
                            if (Float.floatToIntBits(dd10Var2.r(j2, dr60Var)) != Float.floatToIntBits(dd10Var2.r(j2, dr60Var2))) {
                                zV = false;
                            }
                        }
                        break;
                    case 2:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.g(j2, dr60Var) != fv60.g(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 3:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.g(j2, dr60Var) != fv60.g(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 4:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 5:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.g(j2, dr60Var) != fv60.g(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 6:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 7:
                        if (!w(dr60Var, dr60Var2, i2)) {
                            zV = false;
                        } else {
                            dd10 dd10Var3 = fv60.c;
                            if (dd10Var3.u(j2, dr60Var) != dd10Var3.u(j2, dr60Var2)) {
                                zV = false;
                            }
                        }
                        break;
                    case 8:
                        if (!w(dr60Var, dr60Var2, i2) || !ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2))) {
                            zV = false;
                        }
                        break;
                    case 9:
                        if (!w(dr60Var, dr60Var2, i2) || !ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2))) {
                            zV = false;
                        }
                        break;
                    case 10:
                        if (!w(dr60Var, dr60Var2, i2) || !ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2))) {
                            zV = false;
                        }
                        break;
                    case 11:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 12:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 13:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 14:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.g(j2, dr60Var) != fv60.g(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 15:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.d(j2, dr60Var) != fv60.d(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 16:
                        if (!w(dr60Var, dr60Var2, i2) || fv60.g(j2, dr60Var) != fv60.g(j2, dr60Var2)) {
                            zV = false;
                        }
                        break;
                    case 17:
                        if (!w(dr60Var, dr60Var2, i2) || !ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2))) {
                            zV = false;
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
                        zV = ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2));
                        break;
                    case 50:
                        zV = ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2));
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
                        long j3 = iArr[i2 + 2] & 1048575;
                        if (fv60.d(j3, dr60Var) != fv60.d(j3, dr60Var2) || !ml6.V(fv60.j(j2, dr60Var), fv60.j(j2, dr60Var2))) {
                            zV = false;
                        }
                        break;
                }
                if (zV) {
                    i2 += 3;
                }
            } else if (dr60Var.zzb.equals(dr60Var2.zzb)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[SYNTHETIC] */
    @Override // defpackage.qu60
    public final void d(Object obj) {
        if (B(obj)) {
            if (obj instanceof dr60) {
                dr60 dr60Var = (dr60) obj;
                dr60Var.g(Integer.MAX_VALUE);
                dr60Var.zza = 0;
                dr60Var.k();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i2 = 0; i2 < length; i2 += 3) {
                int iS = s(i2);
                long j2 = 1048575 & iS;
                int i3 = (iS & 267386880) >>> 20;
                Unsafe unsafe = j;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 17:
                                if (v(i2, obj)) {
                                    z(i2).d(unsafe.getObject(obj, j2));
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
                                co60 co60Var = (co60) ((ks60) fv60.j(j2, obj));
                                if (co60Var.b) {
                                    co60Var.b = false;
                                }
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j2);
                                if (object != null) {
                                    ((dt60) object).b = false;
                                    unsafe.putObject(obj, j2, object);
                                }
                                break;
                        }
                    } else if (u(iArr[i2], i2, obj)) {
                        z(i2).d(unsafe.getObject(obj, j2));
                    }
                } else if (v(i2, obj)) {
                    z(i2).d(unsafe.getObject(obj, j2));
                }
            }
            dv60 dv60Var = ((dr60) obj).zzb;
            if (dv60Var.e) {
                dv60Var.e = false;
            }
        }
    }

    @Override // defpackage.qu60
    public final void e(Object obj, byte[] bArr, int i2, int i3, u42 u42Var) {
        k(obj, bArr, i2, i3, 0, u42Var);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d8 A[PHI: r3
  0x00d8: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x01f1, B:41:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qu60
    public final int f(dr60 dr60Var) {
        int i2;
        int iA;
        int i3;
        int[] iArr = this.a;
        int length = iArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5 += 3) {
            int iS = s(i5);
            int i6 = iArr[i5];
            long j2 = 1048575 & iS;
            int i7 = 1237;
            int iHashCode = 37;
            switch ((iS & 267386880) >>> 20) {
                case 0:
                    i2 = i4 * 53;
                    iA = hr60.a(Double.doubleToLongBits(fv60.c.l(j2, dr60Var)));
                    i4 = iA + i2;
                    break;
                case 1:
                    i2 = i4 * 53;
                    iA = Float.floatToIntBits(fv60.c.r(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 2:
                    i2 = i4 * 53;
                    iA = hr60.a(fv60.g(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 3:
                    i2 = i4 * 53;
                    iA = hr60.a(fv60.g(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 4:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 5:
                    i2 = i4 * 53;
                    iA = hr60.a(fv60.g(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 6:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 7:
                    i3 = i4 * 53;
                    boolean zU = fv60.c.u(j2, dr60Var);
                    Charset charset = hr60.a;
                    if (zU) {
                        i7 = 1231;
                    }
                    i4 = i7 + i3;
                    break;
                case 8:
                    i2 = i4 * 53;
                    iA = ((String) fv60.j(j2, dr60Var)).hashCode();
                    i4 = iA + i2;
                    break;
                case 9:
                    Object objJ = fv60.j(j2, dr60Var);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
                    break;
                case 10:
                    i2 = i4 * 53;
                    iA = fv60.j(j2, dr60Var).hashCode();
                    i4 = iA + i2;
                    break;
                case 11:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 12:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 13:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 14:
                    i2 = i4 * 53;
                    iA = hr60.a(fv60.g(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 15:
                    i2 = i4 * 53;
                    iA = fv60.d(j2, dr60Var);
                    i4 = iA + i2;
                    break;
                case 16:
                    i2 = i4 * 53;
                    iA = hr60.a(fv60.g(j2, dr60Var));
                    i4 = iA + i2;
                    break;
                case 17:
                    Object objJ2 = fv60.j(j2, dr60Var);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i4 = (i4 * 53) + iHashCode;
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
                    i2 = i4 * 53;
                    iA = fv60.j(j2, dr60Var).hashCode();
                    i4 = iA + i2;
                    break;
                case 50:
                    i2 = i4 * 53;
                    iA = fv60.j(j2, dr60Var).hashCode();
                    i4 = iA + i2;
                    break;
                case 51:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(Double.doubleToLongBits(((Double) fv60.j(j2, dr60Var)).doubleValue()));
                        i4 = iA + i2;
                    }
                    break;
                case 52:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = Float.floatToIntBits(((Float) fv60.j(j2, dr60Var)).floatValue());
                        i4 = iA + i2;
                    }
                    break;
                case 53:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(x(j2, dr60Var));
                        i4 = iA + i2;
                    }
                    break;
                case 54:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(x(j2, dr60Var));
                        i4 = iA + i2;
                    }
                    break;
                case 55:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(x(j2, dr60Var));
                        i4 = iA + i2;
                    }
                    break;
                case 57:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case 58:
                    if (u(i6, i5, dr60Var)) {
                        i3 = i4 * 53;
                        boolean zBooleanValue = ((Boolean) fv60.j(j2, dr60Var)).booleanValue();
                        Charset charset2 = hr60.a;
                        if (zBooleanValue) {
                            i7 = 1231;
                        }
                        i4 = i7 + i3;
                    }
                    break;
                case 59:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = ((String) fv60.j(j2, dr60Var)).hashCode();
                        i4 = iA + i2;
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = fv60.j(j2, dr60Var).hashCode();
                        i4 = iA + i2;
                    }
                    break;
                case 61:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = fv60.j(j2, dr60Var).hashCode();
                        i4 = iA + i2;
                    }
                    break;
                case 62:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case 63:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case 64:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case 65:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(x(j2, dr60Var));
                        i4 = iA + i2;
                    }
                    break;
                case 66:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = t(j2, dr60Var);
                        i4 = iA + i2;
                    }
                    break;
                case 67:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = hr60.a(x(j2, dr60Var));
                        i4 = iA + i2;
                    }
                    break;
                case 68:
                    if (u(i6, i5, dr60Var)) {
                        i2 = i4 * 53;
                        iA = fv60.j(j2, dr60Var).hashCode();
                        i4 = iA + i2;
                    }
                    break;
            }
        }
        return dr60Var.zzb.hashCode() + (i4 * 53);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x0358  */
    /* JADX WARN: Code duplicated, block: B:158:0x038a  */
    /* JADX WARN: Code duplicated, block: B:163:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:253:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:257:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
    @Override // defpackage.qu60
    public final int g(dr60 dr60Var) {
        int i2;
        int iT;
        int iR;
        int iT2;
        int iR2;
        int iM;
        int iT3;
        int iA;
        int iT4;
        int i3;
        int iT5;
        int iG;
        int size;
        int iT6;
        int size2;
        int iT7;
        int iS;
        int size3;
        int iK0;
        int iS2;
        int iS3;
        int i4;
        int i5;
        int size4;
        int iS4;
        int iT8;
        int iG2;
        int iT9;
        int iR3;
        int iT10;
        int iR4;
        int iT11;
        dr60 dr60Var2 = dr60Var;
        int i6 = 1048575;
        int i7 = 1048575;
        int i8 = 0;
        int i9 = 0;
        int iT12 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i8 >= iArr.length) {
                return dr60Var2.zzb.a() + iT12;
            }
            int iS5 = s(i8);
            int i10 = (267386880 & iS5) >>> 20;
            int i11 = iArr[i8];
            int i12 = iArr[i8 + 2];
            int i13 = i12 & i6;
            Unsafe unsafe = j;
            if (i10 <= 17) {
                if (i13 != i7) {
                    i9 = i13 == i6 ? 0 : unsafe.getInt(dr60Var2, i13);
                    i7 = i13;
                }
                i2 = 1 << (i12 >>> 20);
            } else {
                i2 = 0;
            }
            long j2 = iS5 & i6;
            if (i10 >= oq60.zza.zza()) {
                oq60.zzb.zza();
            }
            int iT13 = 4;
            switch (i10) {
                case 0:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 1:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 4, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 2:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        long j3 = unsafe.getLong(dr60Var2, j2);
                        iT = rp60.t(i11 << 3);
                        iR = rp60.r(j3);
                        iG = iR + iT;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 3:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        long j4 = unsafe.getLong(dr60Var2, j2);
                        iT = rp60.t(i11 << 3);
                        iR = rp60.r(j4);
                        iG = iR + iT;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 4:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        int i14 = unsafe.getInt(dr60Var2, j2);
                        iT2 = rp60.t(i11 << 3);
                        iR2 = rp60.r(i14);
                        iM = iR2 + iT2;
                        iT12 += iM;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 5:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 6:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 4, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 7:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 1, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 8:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        Object object = unsafe.getObject(dr60Var2, j2);
                        if (object instanceof yo60) {
                            iM = rp60.m(i11, (yo60) object);
                        } else {
                            iT2 = rp60.t(i11 << 3);
                            iR2 = rp60.h((String) object);
                            iM = iR2 + iT2;
                        }
                        iT12 += iM;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 9:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        Object object2 = unsafe.getObject(dr60Var2, j2);
                        qu60 qu60VarZ = z(i8);
                        iT3 = rp60.t(i11 << 3);
                        iA = ((vn60) object2).a(qu60VarZ);
                        iT4 = rp60.t(iA);
                        i5 = iT4 + iA + iT3;
                        iT12 += i5;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 10:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iM = rp60.m(i11, (yo60) unsafe.getObject(dr60Var2, j2));
                        iT12 += iM;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 11:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        i3 = unsafe.getInt(dr60Var2, j2);
                        iT5 = rp60.t(i11 << 3);
                        iT12 = n830.t(i3, iT5, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 12:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        int i15 = unsafe.getInt(dr60Var2, j2);
                        iT2 = rp60.t(i11 << 3);
                        iR2 = rp60.r(i15);
                        iM = iR2 + iT2;
                        iT12 += iM;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 13:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 4, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 14:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    dr60Var2 = dr60Var;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 15:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        int i16 = unsafe.getInt(dr60Var2, j2);
                        iT5 = rp60.t(i11 << 3);
                        i3 = (i16 >> 31) ^ (i16 << 1);
                        iT12 = n830.t(i3, iT5, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 16:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        long j5 = unsafe.getLong(dr60Var2, j2);
                        iT = rp60.t(i11 << 3);
                        iR = rp60.r((j5 >> 63) ^ (j5 << 1));
                        iG = iR + iT;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 17:
                    if (p(dr60Var2, i8, i7, i9, i2)) {
                        iG = rp60.g(i11, (vn60) unsafe.getObject(dr60Var2, j2), z(i8));
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 18:
                    size = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size == 0) {
                        i5 = 0;
                    } else {
                        iT6 = rp60.t(i11 << 3);
                        i5 = (iT6 + 8) * size;
                    }
                    iT12 += i5;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 19:
                    size2 = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size2 == 0) {
                        i4 = 0;
                    } else {
                        iT7 = rp60.t(i11 << 3);
                        i4 = (iT7 + 4) * size2;
                    }
                    iT12 += i4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(dr60Var2, j2);
                    if (list.size() == 0) {
                        iS = 0;
                    } else {
                        iS = (rp60.s(i11) * list.size()) + ml6.c0(list);
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list2.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.k0(list2);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list3.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.a0(list3);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 23:
                    size = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size == 0) {
                        i5 = 0;
                    } else {
                        iT6 = rp60.t(i11 << 3);
                        i5 = (iT6 + 8) * size;
                    }
                    iT12 += i5;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 24:
                    size2 = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size2 == 0) {
                        i4 = 0;
                    } else {
                        iT7 = rp60.t(i11 << 3);
                        i4 = (iT7 + 4) * size2;
                    }
                    iT12 += i4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    int size5 = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    iT12 += size5 == 0 ? 0 : (rp60.t(i11 << 3) + 1) * size5;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    List list4 = (List) unsafe.getObject(dr60Var2, j2);
                    int size6 = list4.size();
                    if (size6 == 0) {
                        iS = 0;
                    } else {
                        iS = rp60.s(i11) * size6;
                        if (list4 instanceof ss60) {
                            ss60 ss60Var = (ss60) list4;
                            for (int i17 = 0; i17 < size6; i17++) {
                                Object objB = ss60Var.b();
                                if (objB instanceof yo60) {
                                    int iN = ((yo60) objB).n();
                                    iS = n830.t(iN, iN, iS);
                                } else {
                                    iS = rp60.h((String) objB) + iS;
                                }
                            }
                        } else {
                            for (int i18 = 0; i18 < size6; i18++) {
                                Object obj = list4.get(i18);
                                if (obj instanceof yo60) {
                                    int iN2 = ((yo60) obj).n();
                                    iS = n830.t(iN2, iN2, iS);
                                } else {
                                    iS = rp60.h((String) obj) + iS;
                                }
                            }
                        }
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    List list5 = (List) unsafe.getObject(dr60Var2, j2);
                    qu60 qu60VarZ2 = z(i8);
                    int size7 = list5.size();
                    if (size7 == 0) {
                        iS3 = 0;
                    } else {
                        iS3 = rp60.s(i11) * size7;
                        for (int i19 = 0; i19 < size7; i19++) {
                            int iA2 = ((vn60) list5.get(i19)).a(qu60VarZ2);
                            iS3 = n830.t(iA2, iA2, iS3);
                        }
                    }
                    iT12 += iS3;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    List list6 = (List) unsafe.getObject(dr60Var2, j2);
                    int size8 = list6.size();
                    if (size8 == 0) {
                        iS = 0;
                    } else {
                        iS = rp60.s(i11) * size8;
                        for (int i20 = 0; i20 < list6.size(); i20++) {
                            int iN3 = ((yo60) list6.get(i20)).n();
                            iS = n830.t(iN3, iN3, iS);
                        }
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    List list7 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list7.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.i0(list7);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 30:
                    List list8 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list8.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.W(list8);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    size2 = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size2 == 0) {
                        i4 = 0;
                    } else {
                        iT7 = rp60.t(i11 << 3);
                        i4 = (iT7 + 4) * size2;
                    }
                    iT12 += i4;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 32:
                    size = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size == 0) {
                        i5 = 0;
                    } else {
                        iT6 = rp60.t(i11 << 3);
                        i5 = (iT6 + 8) * size;
                    }
                    iT12 += i5;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    List list9 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list9.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.e0(list9);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    List list10 = (List) unsafe.getObject(dr60Var2, j2);
                    size3 = list10.size();
                    if (size3 == 0) {
                        iS = 0;
                    } else {
                        iK0 = ml6.g0(list10);
                        iS2 = rp60.s(i11);
                        iS = (iS2 * size3) + iK0;
                    }
                    iT12 += iS;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 3;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 2;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    size4 = ml6.c0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    size4 = ml6.k0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    size4 = ml6.a0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 40:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 3;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 41:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 2;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size();
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    size4 = ml6.i0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 44:
                    size4 = ml6.W((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 45:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 2;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 46:
                    size4 = ((List) unsafe.getObject(dr60Var2, j2)).size() << 3;
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 47:
                    size4 = ml6.e0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 48:
                    size4 = ml6.g0((List) unsafe.getObject(dr60Var2, j2));
                    if (size4 > 0) {
                        iS4 = rp60.s(i11);
                        iT8 = rp60.t(size4);
                        i4 = iT8 + iS4 + size4;
                        iT12 += i4;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 49:
                    List list11 = (List) unsafe.getObject(dr60Var2, j2);
                    qu60 qu60VarZ3 = z(i8);
                    int size9 = list11.size();
                    if (size9 == 0) {
                        iG2 = 0;
                    } else {
                        iG2 = 0;
                        for (int i21 = 0; i21 < size9; i21++) {
                            iG2 += rp60.g(i11, (vn60) list11.get(i21), qu60VarZ3);
                        }
                    }
                    iT12 += iG2;
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 50:
                    dt60 dt60Var = (dt60) unsafe.getObject(dr60Var2, j2);
                    if (A(i8) != null) {
                        rbc.f();
                        return 0;
                    }
                    if (dt60Var.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = dt60Var.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw new NoSuchMethodError();
                        }
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 51:
                    if (u(i11, i8, dr60Var2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 52:
                    if (u(i11, i8, dr60Var2)) {
                        iT11 = i11 << 3;
                        iT12 = n830.t(iT11, iT13, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 53:
                    if (u(i11, i8, dr60Var2)) {
                        long jX = x(j2, dr60Var2);
                        iT9 = rp60.t(i11 << 3);
                        iR3 = rp60.r(jX);
                        iG = iR3 + iT9;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 54:
                    if (u(i11, i8, dr60Var2)) {
                        long jX2 = x(j2, dr60Var2);
                        iT9 = rp60.t(i11 << 3);
                        iR3 = rp60.r(jX2);
                        iG = iR3 + iT9;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 55:
                    if (u(i11, i8, dr60Var2)) {
                        int iT14 = t(j2, dr60Var2);
                        iT10 = rp60.t(i11 << 3);
                        iR4 = rp60.r(iT14);
                        iG = iR4 + iT10;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (u(i11, i8, dr60Var2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 57:
                    if (u(i11, i8, dr60Var2)) {
                        iT11 = i11 << 3;
                        iT12 = n830.t(iT11, iT13, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 58:
                    if (u(i11, i8, dr60Var2)) {
                        iT12 = n830.t(i11 << 3, 1, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 59:
                    if (u(i11, i8, dr60Var2)) {
                        Object object3 = unsafe.getObject(dr60Var2, j2);
                        if (object3 instanceof yo60) {
                            iG = rp60.m(i11, (yo60) object3);
                        } else {
                            iT10 = rp60.t(i11 << 3);
                            iR4 = rp60.h((String) object3);
                            iG = iR4 + iT10;
                        }
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (u(i11, i8, dr60Var2)) {
                        Object object4 = unsafe.getObject(dr60Var2, j2);
                        qu60 qu60VarZ4 = z(i8);
                        iT3 = rp60.t(i11 << 3);
                        iA = ((vn60) object4).a(qu60VarZ4);
                        iT4 = rp60.t(iA);
                        i5 = iT4 + iA + iT3;
                        iT12 += i5;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 61:
                    if (u(i11, i8, dr60Var2)) {
                        iG = rp60.m(i11, (yo60) unsafe.getObject(dr60Var2, j2));
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 62:
                    if (u(i11, i8, dr60Var2)) {
                        iT11 = t(j2, dr60Var2);
                        iT13 = rp60.t(i11 << 3);
                        iT12 = n830.t(iT11, iT13, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 63:
                    if (u(i11, i8, dr60Var2)) {
                        int iT15 = t(j2, dr60Var2);
                        iT10 = rp60.t(i11 << 3);
                        iR4 = rp60.r(iT15);
                        iG = iR4 + iT10;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 64:
                    if (u(i11, i8, dr60Var2)) {
                        iT11 = i11 << 3;
                        iT12 = n830.t(iT11, iT13, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 65:
                    if (u(i11, i8, dr60Var2)) {
                        iT12 = n830.t(i11 << 3, 8, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 66:
                    if (u(i11, i8, dr60Var2)) {
                        int iT16 = t(j2, dr60Var2);
                        iT13 = rp60.t(i11 << 3);
                        iT11 = (iT16 >> 31) ^ (iT16 << 1);
                        iT12 = n830.t(iT11, iT13, iT12);
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 67:
                    if (u(i11, i8, dr60Var2)) {
                        long jX3 = x(j2, dr60Var2);
                        iT9 = rp60.t(i11 << 3);
                        iR3 = rp60.r((jX3 >> 63) ^ (jX3 << 1));
                        iG = iR3 + iT9;
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                case 68:
                    if (u(i11, i8, dr60Var2)) {
                        iG = rp60.g(i11, (vn60) unsafe.getObject(dr60Var2, j2), z(i8));
                        iT12 += iG;
                    }
                    i8 += 3;
                    i6 = 1048575;
                    break;
                default:
                    i8 += 3;
                    i6 = 1048575;
                    break;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0061 A[PHI: r3
  0x0061: PHI (r3v19 int) = 
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v3 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
  (r3v1 int)
 binds: [B:16:0x005e, B:259:0x0742, B:237:0x069a, B:257:0x0722, B:252:0x0710, B:246:0x06df, B:243:0x06c3, B:234:0x0687, B:235:0x0689, B:231:0x0661, B:232:0x0663, B:228:0x0652, B:229:0x0654, B:225:0x0643, B:226:0x0645, B:222:0x0634, B:223:0x0636, B:219:0x0625, B:220:0x0627, B:216:0x0611, B:217:0x0613, B:213:0x05fb, B:214:0x05fd, B:210:0x05e8, B:211:0x05ea, B:200:0x0560, B:138:0x03eb, B:140:0x03f1, B:324:0x0061, B:130:0x03b0, B:132:0x03b6, B:323:0x0061, B:121:0x0349, B:120:0x033a, B:119:0x032b, B:118:0x031c, B:117:0x030d, B:116:0x02fe, B:115:0x02ef, B:114:0x02e0, B:113:0x02d1, B:112:0x02c2, B:111:0x02b3, B:110:0x02a4, B:109:0x0295, B:108:0x0286, B:101:0x026d, B:103:0x0273, B:322:0x0061, B:92:0x024d, B:89:0x0234, B:90:0x0236, B:86:0x021b, B:87:0x021d, B:83:0x020c, B:84:0x020e, B:80:0x01fd, B:81:0x01ff, B:77:0x01ee, B:78:0x01f0, B:74:0x01df, B:75:0x01e1, B:71:0x01d0, B:72:0x01d2, B:68:0x01b6, B:69:0x01b8, B:46:0x0110, B:66:0x0197, B:61:0x0185, B:55:0x0154, B:52:0x0138, B:43:0x00fd, B:44:0x00ff, B:40:0x00d8, B:41:0x00da, B:37:0x00ca, B:38:0x00cc, B:34:0x00bc, B:35:0x00be, B:31:0x00ae, B:32:0x00b0, B:28:0x00a0, B:29:0x00a2, B:25:0x008d, B:26:0x008f, B:22:0x007a, B:23:0x007c, B:19:0x0068, B:20:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.qu60
    public final void h(Object obj, w030 w030Var) throws zzjc$zzb {
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        yt60 yt60Var = this;
        w030Var.getClass();
        rp60 rp60Var = (rp60) w030Var.c;
        int[] iArr = yt60Var.a;
        int length = iArr.length;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int iS = yt60Var.s(i9);
            int i11 = iArr[i9];
            int i12 = (267386880 & iS) >>> 20;
            Unsafe unsafe = j;
            if (i12 <= 17) {
                int i13 = iArr[i9 + 2];
                int i14 = i13 & i7;
                if (i14 != i8) {
                    i10 = i14 == i7 ? 0 : unsafe.getInt(obj, i14);
                    i8 = i14;
                } else {
                    iS = iS;
                }
                int i15 = i10;
                i3 = i8;
                i4 = 1 << (i13 >>> 20);
                i2 = i15;
            } else {
                iS = iS;
                i2 = i10;
                i3 = i8;
                i4 = 0;
            }
            long j2 = iS & i7;
            switch (i12) {
                case 0:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.d(i11, Double.doubleToRawLongBits(fv60.c.l(j2, obj)));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 1:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.c(i11, Float.floatToRawIntBits(fv60.c.r(j2, obj)));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 2:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.k(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 3:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.k(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 4:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.j(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 5:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.d(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 6:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.c(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 7:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        boolean zU = fv60.c.u(j2, obj);
                        rp60Var.o(i11, 0);
                        rp60Var.a(zU ? (byte) 1 : (byte) 0);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 8:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        Object object = unsafe.getObject(obj, j2);
                        if (object instanceof String) {
                            String str = (String) object;
                            rp60Var.o(i11, 2);
                            byte[] bArr = rp60Var.b;
                            int i16 = rp60Var.d;
                            try {
                                int iT = rp60.t(str.length() * 3);
                                int iT2 = rp60.t(str.length());
                                if (iT2 == iT) {
                                    int i17 = i16 + iT2;
                                    rp60Var.d = i17;
                                    int iB = gv60.b(str, bArr, i17, rp60Var.f());
                                    rp60Var.d = i16;
                                    rp60Var.n((iB - i16) - iT2);
                                    rp60Var.d = iB;
                                } else {
                                    rp60Var.n(gv60.a(str));
                                    rp60Var.d = gv60.b(str, bArr, rp60Var.d, rp60Var.f());
                                }
                            } catch (iv60 e) {
                                rp60Var.d = i16;
                                rp60.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e);
                                byte[] bytes = str.getBytes(hr60.a);
                                try {
                                    rp60Var.n(bytes.length);
                                    rp60Var.p(bytes, 0, bytes.length);
                                } catch (IndexOutOfBoundsException e2) {
                                    throw new zzjc$zzb(e2);
                                }
                                break;
                            } catch (IndexOutOfBoundsException e3) {
                                throw new zzjc$zzb(e3);
                            }
                        } else {
                            yo60 yo60Var = (yo60) object;
                            rp60Var.o(i11, 2);
                            rp60Var.n(yo60Var.n());
                            rp60Var.p(yo60Var.c, yo60Var.p(), yo60Var.n());
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 9:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        w030Var.w(i11, unsafe.getObject(obj, j2), yt60Var.z(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 10:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        yo60 yo60Var2 = (yo60) unsafe.getObject(obj, j2);
                        rp60Var.o(i11, 2);
                        rp60Var.n(yo60Var2.n());
                        rp60Var.p(yo60Var2.c, yo60Var2.p(), yo60Var2.n());
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 11:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.q(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 12:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.j(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 13:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.c(i11, unsafe.getInt(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 14:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        rp60Var.d(i11, unsafe.getLong(obj, j2));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 15:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        int i18 = unsafe.getInt(obj, j2);
                        rp60Var.q(i11, (i18 >> 31) ^ (i18 << 1));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 16:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        long j3 = unsafe.getLong(obj, j2);
                        rp60Var.k(i11, (j3 >> 63) ^ (j3 << 1));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 17:
                    if (yt60Var.p(obj, i9, i3, i2, i4)) {
                        w030Var.u(i11, unsafe.getObject(obj, j2), yt60Var.z(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 18:
                    z = false;
                    ml6.X(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 19:
                    z = false;
                    ml6.d0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 20:
                    z = false;
                    ml6.h0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 21:
                    z = false;
                    ml6.p0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 22:
                    z = false;
                    ml6.f0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 23:
                    z = false;
                    ml6.b0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 24:
                    z = false;
                    ml6.Z(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    z = false;
                    ml6.T(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    int i19 = iArr[i9];
                    List list = (List) unsafe.getObject(obj, j2);
                    if (list == null || list.isEmpty()) {
                        i5 = i9;
                    } else {
                        byte[] bArr2 = rp60Var.b;
                        if (list instanceof ss60) {
                            ss60 ss60Var = (ss60) list;
                            int i20 = 0;
                            while (i20 < list.size()) {
                                Object objB = ss60Var.b();
                                if (objB instanceof String) {
                                    String str2 = (String) objB;
                                    rp60Var.o(i19, 2);
                                    int i21 = rp60Var.d;
                                    try {
                                        try {
                                            int iT3 = rp60.t(str2.length() * 3);
                                            i6 = i9;
                                            try {
                                                int iT4 = rp60.t(str2.length());
                                                if (iT4 == iT3) {
                                                    int i22 = i21 + iT4;
                                                    rp60Var.d = i22;
                                                    int iB2 = gv60.b(str2, bArr2, i22, rp60Var.f());
                                                    rp60Var.d = i21;
                                                    rp60Var.n((iB2 - i21) - iT4);
                                                    rp60Var.d = iB2;
                                                } else {
                                                    rp60Var.n(gv60.a(str2));
                                                    rp60Var.d = gv60.b(str2, bArr2, rp60Var.d, rp60Var.f());
                                                }
                                            } catch (iv60 e4) {
                                                e = e4;
                                                iv60 iv60Var = e;
                                                rp60Var.d = i21;
                                                rp60.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) iv60Var);
                                                byte[] bytes2 = str2.getBytes(hr60.a);
                                                try {
                                                    rp60Var.n(bytes2.length);
                                                    rp60Var.p(bytes2, 0, bytes2.length);
                                                } catch (IndexOutOfBoundsException e5) {
                                                    throw new zzjc$zzb(e5);
                                                }
                                            }
                                        } catch (iv60 e6) {
                                            e = e6;
                                            i6 = i9;
                                        }
                                    } catch (IndexOutOfBoundsException e7) {
                                        throw new zzjc$zzb(e7);
                                    }
                                } else {
                                    i6 = i9;
                                    yo60 yo60Var3 = (yo60) objB;
                                    rp60Var.o(i19, 2);
                                    rp60Var.n(yo60Var3.n());
                                    rp60Var.p(yo60Var3.c, yo60Var3.p(), yo60Var3.n());
                                }
                                i20++;
                                i9 = i6;
                            }
                            i5 = i9;
                        } else {
                            i5 = i9;
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                String str3 = (String) list.get(i23);
                                rp60Var.o(i19, 2);
                                int i24 = rp60Var.d;
                                try {
                                    int iT5 = rp60.t(str3.length() * 3);
                                    int iT6 = rp60.t(str3.length());
                                    if (iT6 == iT5) {
                                        int i25 = i24 + iT6;
                                        rp60Var.d = i25;
                                        int iB3 = gv60.b(str3, bArr2, i25, rp60Var.f());
                                        rp60Var.d = i24;
                                        rp60Var.n((iB3 - i24) - iT6);
                                        rp60Var.d = iB3;
                                    } else {
                                        rp60Var.n(gv60.a(str3));
                                        rp60Var.d = gv60.b(str3, bArr2, rp60Var.d, rp60Var.f());
                                    }
                                } catch (iv60 e8) {
                                    rp60Var.d = i24;
                                    rp60.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e8);
                                    byte[] bytes3 = str3.getBytes(hr60.a);
                                    try {
                                        rp60Var.n(bytes3.length);
                                        rp60Var.p(bytes3, 0, bytes3.length);
                                    } catch (IndexOutOfBoundsException e9) {
                                        throw new zzjc$zzb(e9);
                                    }
                                } catch (IndexOutOfBoundsException e10) {
                                    throw new zzjc$zzb(e10);
                                }
                            }
                        }
                    }
                    i9 = i5;
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    int i26 = iArr[i9];
                    List list2 = (List) unsafe.getObject(obj, j2);
                    qu60 qu60VarZ = yt60Var.z(i9);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i27 = 0; i27 < list2.size(); i27++) {
                            w030Var.w(i26, list2.get(i27), qu60VarZ);
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    int i28 = iArr[i9];
                    List list3 = (List) unsafe.getObject(obj, j2);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i29 = 0; i29 < list3.size(); i29++) {
                            yo60 yo60Var4 = (yo60) list3.get(i29);
                            rp60Var.o(i28, 2);
                            rp60Var.n(yo60Var4.n());
                            rp60Var.p(yo60Var4.c, yo60Var4.p(), yo60Var4.n());
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    z = false;
                    ml6.o0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 30:
                    z = false;
                    ml6.Y(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    z = false;
                    ml6.j0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 32:
                    z = false;
                    ml6.l0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    z = false;
                    ml6.m0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                    z = false;
                    ml6.n0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, false);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                    ml6.X(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                    ml6.d0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                    ml6.h0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                    ml6.p0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                    ml6.f0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 40:
                    ml6.b0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 41:
                    ml6.Z(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                    ml6.T(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case ct10.UUID_FIELD_NUMBER /* 43 */:
                    ml6.o0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 44:
                    ml6.Y(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 45:
                    ml6.j0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 46:
                    ml6.l0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 47:
                    ml6.m0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 48:
                    ml6.n0(iArr[i9], (List) unsafe.getObject(obj, j2), w030Var, true);
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 49:
                    int i30 = iArr[i9];
                    List list4 = (List) unsafe.getObject(obj, j2);
                    qu60 qu60VarZ2 = yt60Var.z(i9);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i31 = 0; i31 < list4.size(); i31++) {
                            w030Var.u(i30, list4.get(i31), qu60VarZ2);
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        if (yt60Var.A(i9) == null) {
                            throw new NoSuchMethodError();
                        }
                        rbc.f();
                        return;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 51:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.d(i11, Double.doubleToRawLongBits(((Double) fv60.j(j2, obj)).doubleValue()));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 52:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.c(i11, Float.floatToRawIntBits(((Float) fv60.j(j2, obj)).floatValue()));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 53:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.k(i11, x(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 54:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.k(i11, x(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 55:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.j(i11, t(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case SyslogConstants.LOG_NEWS /* 56 */:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.d(i11, x(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 57:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.c(i11, t(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 58:
                    if (yt60Var.u(i11, i9, obj)) {
                        boolean zBooleanValue = ((Boolean) fv60.j(j2, obj)).booleanValue();
                        rp60Var.o(i11, 0);
                        rp60Var.a(zBooleanValue ? (byte) 1 : (byte) 0);
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 59:
                    if (yt60Var.u(i11, i9, obj)) {
                        Object object2 = unsafe.getObject(obj, j2);
                        if (object2 instanceof String) {
                            String str4 = (String) object2;
                            rp60Var.o(i11, 2);
                            byte[] bArr3 = rp60Var.b;
                            int i32 = rp60Var.d;
                            try {
                                int iT7 = rp60.t(str4.length() * 3);
                                int iT8 = rp60.t(str4.length());
                                if (iT8 == iT7) {
                                    int i33 = i32 + iT8;
                                    rp60Var.d = i33;
                                    int iB4 = gv60.b(str4, bArr3, i33, rp60Var.f());
                                    rp60Var.d = i32;
                                    rp60Var.n((iB4 - i32) - iT8);
                                    rp60Var.d = iB4;
                                } else {
                                    rp60Var.n(gv60.a(str4));
                                    rp60Var.d = gv60.b(str4, bArr3, rp60Var.d, rp60Var.f());
                                }
                            } catch (iv60 e11) {
                                rp60Var.d = i32;
                                rp60.e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e11);
                                byte[] bytes4 = str4.getBytes(hr60.a);
                                try {
                                    rp60Var.n(bytes4.length);
                                    rp60Var.p(bytes4, 0, bytes4.length);
                                } catch (IndexOutOfBoundsException e12) {
                                    throw new zzjc$zzb(e12);
                                }
                                break;
                            } catch (IndexOutOfBoundsException e13) {
                                throw new zzjc$zzb(e13);
                            }
                        } else {
                            yo60 yo60Var5 = (yo60) object2;
                            rp60Var.o(i11, 2);
                            rp60Var.n(yo60Var5.n());
                            rp60Var.p(yo60Var5.c, yo60Var5.p(), yo60Var5.n());
                        }
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    if (yt60Var.u(i11, i9, obj)) {
                        w030Var.w(i11, unsafe.getObject(obj, j2), yt60Var.z(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 61:
                    if (yt60Var.u(i11, i9, obj)) {
                        yo60 yo60Var6 = (yo60) unsafe.getObject(obj, j2);
                        rp60Var.o(i11, 2);
                        rp60Var.n(yo60Var6.n());
                        rp60Var.p(yo60Var6.c, yo60Var6.p(), yo60Var6.n());
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 62:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.q(i11, t(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 63:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.j(i11, t(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 64:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.c(i11, t(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 65:
                    if (yt60Var.u(i11, i9, obj)) {
                        rp60Var.d(i11, x(j2, obj));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 66:
                    if (yt60Var.u(i11, i9, obj)) {
                        int iT9 = t(j2, obj);
                        rp60Var.q(i11, (iT9 >> 31) ^ (iT9 << 1));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 67:
                    if (yt60Var.u(i11, i9, obj)) {
                        long jX = x(j2, obj);
                        rp60Var.k(i11, (jX >> 63) ^ (jX << 1));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                case 68:
                    if (yt60Var.u(i11, i9, obj)) {
                        w030Var.u(i11, unsafe.getObject(obj, j2), yt60Var.z(i9));
                    }
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
                default:
                    i9 += 3;
                    i7 = 1048575;
                    yt60Var = this;
                    i8 = i3;
                    i10 = i2;
                    break;
            }
        }
        ((dr60) obj).zzb.d(w030Var);
    }

    @Override // defpackage.qu60
    public final void i(Object obj, Object obj2) {
        Object obj3;
        if (!B(obj)) {
            k530.l("Mutating immutable message: ".concat(String.valueOf(obj)));
            return;
        }
        obj2.getClass();
        int i2 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i2 >= iArr.length) {
                ml6.U(obj, obj2);
                return;
            }
            int iS = s(i2);
            long j2 = iS & 1048575;
            int i3 = iArr[i2];
            switch ((iS & 267386880) >>> 20) {
                case 0:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        dd10 dd10Var = fv60.c;
                        dd10Var.n(obj3, j2, dd10Var.l(j2, obj2));
                        q(i2, obj3);
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 1:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        dd10 dd10Var2 = fv60.c;
                        dd10Var2.o(obj3, j2, dd10Var2.r(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 2:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.c.a.putLong(obj3, j2, fv60.g(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 3:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.c.a.putLong(obj3, j2, fv60.g(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 4:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 5:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.c.a.putLong(obj3, j2, fv60.g(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 6:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 7:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        dd10 dd10Var3 = fv60.c;
                        dd10Var3.p(obj3, j2, dd10Var3.u(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 8:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.b(obj3, j2, fv60.j(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 9:
                    obj3 = obj;
                    o(i2, obj3, obj2);
                    continue;
                    i2 += 3;
                    obj = obj3;
                    break;
                case 10:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.b(obj3, j2, fv60.j(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 11:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 12:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 13:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 14:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.c.a.putLong(obj3, j2, fv60.g(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 15:
                    obj3 = obj;
                    if (v(i2, obj2)) {
                        fv60.a(obj3, j2, fv60.d(j2, obj2));
                        q(i2, obj3);
                    } else {
                        continue;
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 16:
                    if (v(i2, obj2)) {
                        obj3 = obj;
                        fv60.c.a.putLong(obj3, j2, fv60.g(j2, obj2));
                        q(i2, obj3);
                    }
                    i2 += 3;
                    obj = obj3;
                    break;
                case 17:
                    o(i2, obj, obj2);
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
                    ks60 ks60VarA = (ks60) fv60.j(j2, obj);
                    ks60 ks60Var = (ks60) fv60.j(j2, obj2);
                    int size = ks60VarA.size();
                    int size2 = ks60Var.size();
                    if (size > 0 && size2 > 0) {
                        if (!((co60) ks60VarA).b) {
                            ks60VarA = ks60VarA.a(size2 + size);
                        }
                        ks60VarA.addAll(ks60Var);
                    }
                    if (size > 0) {
                        ks60Var = ks60VarA;
                    }
                    fv60.b(obj, j2, ks60Var);
                    break;
                case 50:
                    fv60.b(obj, j2, b060.a(fv60.j(j2, obj), fv60.j(j2, obj2)));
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
                    if (u(i3, i2, obj2)) {
                        fv60.b(obj, j2, fv60.j(j2, obj2));
                        fv60.a(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    break;
                case MapView.DEFAULT_FPS /* 60 */:
                    r(i2, obj, obj2);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (u(i3, i2, obj2)) {
                        fv60.b(obj, j2, fv60.j(j2, obj2));
                        fv60.a(obj, iArr[i2 + 2] & 1048575, i3);
                    }
                    break;
                case 68:
                    r(i2, obj, obj2);
                    break;
            }
            obj3 = obj;
            i2 += 3;
            obj = obj3;
        }
    }

    public final int j(int i2, int i3) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i3 <= length) {
            int i4 = (length + i3) >>> 1;
            int i5 = i4 * 3;
            int i6 = iArr[i5];
            if (i2 == i6) {
                return i5;
            }
            if (i2 < i6) {
                length = i4 - 1;
            } else {
                i3 = i4 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0289 A[LOOP:23: B:98:0x0283->B:101:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:103:0x029c  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:120:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0320  */
    /* JADX WARN: Code duplicated, block: B:137:0x0324  */
    /* JADX WARN: Code duplicated, block: B:139:0x0338  */
    /* JADX WARN: Code duplicated, block: B:608:0x0e96 A[PHI: r4 r5 r6 r12 r15 r17 r35
  0x0e96: PHI (r4v162 u42) = (r4v127 u42), (r4v128 u42), (r4v129 u42), (r4v130 u42), (r4v131 u42), (r4v132 u42), (r4v146 u42), (r4v163 u42) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r5v130 byte[]) = 
  (r5v101 byte[])
  (r5v102 byte[])
  (r5v103 byte[])
  (r5v104 byte[])
  (r5v105 byte[])
  (r5v106 byte[])
  (r5v118 byte[])
  (r5v131 byte[])
 binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r6v116 int) = (r6v85 int), (r6v86 int), (r6v87 int), (r6v88 int), (r6v89 int), (r6v90 int), (r6v107 int), (r6v117 int) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r12v61 int) = (r12v28 int), (r12v29 int), (r12v30 int), (r12v31 int), (r12v32 int), (r12v33 int), (r12v48 int), (r12v62 int) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r15v86 int) = (r15v60 int), (r15v61 int), (r15v62 int), (r15v63 int), (r15v64 int), (r15v65 int), (r15v75 int), (r15v87 int) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r17v21 int) = (r17v3 int), (r17v4 int), (r17v5 int), (r17v6 int), (r17v7 int), (r17v8 int), (r17v13 int), (r17v22 int) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]
  0x0e96: PHI (r35v37 dv60) = (r35v18 dv60), (r35v19 dv60), (r35v20 dv60), (r35v21 dv60), (r35v22 dv60), (r35v23 dv60), (r35v29 dv60), (r35v38 dv60) binds: [B:606:0x0e7e, B:603:0x0e59, B:600:0x0e38, B:597:0x0e19, B:594:0x0dfa, B:591:0x0dda, B:543:0x0ca8, B:529:0x0c30] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:613:0x0ea3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:619:0x0eba  */
    /* JADX WARN: Code duplicated, block: B:696:0x0b9e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:699:0x0ed9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:734:0x02cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:737:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x0379 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:757:0x0b8b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:758:0x0e9b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:830:0x0293 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0276  */
    /* JADX WARN: Code duplicated, block: B:97:0x027e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0285  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int k(Object obj, byte[] bArr, int i2, int i3, int i4, u42 u42Var) {
        int[] iArr;
        int i5;
        Unsafe unsafe;
        Object obj2;
        dv60 dv60Var;
        int i6;
        int i7;
        int i8;
        dr60 dr60Var;
        dv60 dv60VarE;
        int i9;
        int i10;
        int i11;
        byte[] bArr2;
        Unsafe unsafe2;
        u42 u42Var2;
        int i12;
        Unsafe unsafe3;
        int iM;
        int i13;
        byte[] bArr3;
        u42 u42Var3;
        Object obj3;
        Unsafe unsafe4;
        int i14;
        int iM2;
        int i15;
        int i16;
        byte b;
        int i17;
        int i18;
        byte b2;
        byte b3;
        int i19;
        byte b4;
        byte[] bArr4;
        u42 u42Var4;
        Unsafe unsafe5;
        Unsafe unsafe6;
        dv60 dv60Var2;
        int i20;
        int i21;
        byte[] bArr5;
        Unsafe unsafe7;
        dv60 dv60Var3;
        u42 u42Var5;
        int i22;
        u42 u42Var6;
        int i23;
        int i24;
        int i25;
        dv60 dv60Var4;
        u42 u42Var7;
        int i26;
        int i27;
        dv60 dv60Var5;
        u42 u42Var8;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int iK;
        int i33;
        lr60 lr60Var;
        dv60 dv60VarE2;
        int i34;
        dt60 dt60Var;
        int i35;
        int i36;
        int i37;
        int iM3;
        u42 u42Var9;
        int i38;
        int iF;
        int iK2;
        yt60 yt60Var = this;
        Object obj4 = obj;
        byte[] bArr6 = bArr;
        i3 = i3;
        u42 u42Var10 = u42Var;
        if (!B(obj4)) {
            k530.l("Mutating immutable message: ".concat(String.valueOf(obj4)));
            return 0;
        }
        int iF2 = i2;
        int i39 = -1;
        int iJ = 0;
        int i40 = 1048575;
        int i41 = 0;
        int i42 = 0;
        while (true) {
            iArr = yt60Var.a;
            Unsafe unsafe8 = j;
            if (iF2 < i3) {
                int iC = iF2 + 1;
                int i43 = bArr6[iF2];
                if (i43 < 0) {
                    iC = jw50.c(i43, bArr6, iC, u42Var10);
                    i43 = u42Var10.a;
                }
                int i44 = iC;
                i42 = i43;
                int i45 = (i42 == true ? 1 : 0) >>> 3;
                boolean z = (i42 == true ? 1 : 0) & 7;
                int i46 = yt60Var.d;
                int i47 = yt60Var.c;
                iJ = i45 > i39 ? (i45 < i47 || i45 > i46) ? -1 : yt60Var.j(i45, iJ / 3) : (i45 < i47 || i45 > i46) ? -1 : yt60Var.j(i45, 0);
                dv60 dv60Var6 = dv60.f;
                if (iJ == -1) {
                    obj2 = obj4;
                    dv60Var = dv60Var6;
                    i6 = i44;
                    i5 = i41;
                    unsafe = unsafe8;
                    iArr = iArr;
                    iJ = 0;
                    i7 = i45;
                } else {
                    int i48 = iArr[iJ + 1];
                    int i49 = (i48 & 267386880) >>> 20;
                    long j2 = i48 & 1048575;
                    Unsafe unsafe9 = j;
                    String str = "";
                    if (i49 <= 17) {
                        int i50 = iArr[iJ + 2];
                        int i51 = 1 << (i50 >>> 20);
                        int i52 = i50 & 1048575;
                        if (i52 != i40) {
                            if (i40 != 1048575) {
                                unsafe8.putInt(obj4, i40, i41);
                            }
                            i9 = i52;
                            i10 = i52 == 1048575 ? 0 : unsafe8.getInt(obj4, i52);
                        } else {
                            i9 = i40;
                            i10 = i41;
                        }
                        switch (i49) {
                            case 0:
                                bArr2 = bArr;
                                u42Var2 = u42Var;
                                dv60Var6 = dv60Var6;
                                unsafe2 = unsafe8;
                                i42 = i42 == true ? 1 : 0;
                                i12 = i44;
                                if (z == 1) {
                                    fv60.c.n(obj4, j2, Double.longBitsToDouble(jw50.n(i12, bArr2)));
                                    iF2 = i12 + 8;
                                    bArr3 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr3;
                                    u42Var10 = u42Var2;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4 || i4 == 0) {
                                        dr60Var = (dr60) obj2;
                                        dv60VarE = dr60Var.zzb;
                                        if (dv60VarE == dv60Var) {
                                            dv60VarE = dv60.e();
                                            dr60Var.zzb = dv60VarE;
                                        }
                                        int iB = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                        yt60Var = this;
                                        u42Var10 = u42Var;
                                        i42 = i8 == true ? 1 : 0;
                                        iF2 = iB;
                                        i3 = i3;
                                        obj4 = obj2;
                                        i39 = i7;
                                        i41 = i5;
                                        bArr6 = bArr;
                                    } else {
                                        i3 = i3;
                                        i42 = i8;
                                        iF2 = i6;
                                        obj4 = obj2;
                                    }
                                }
                                break;
                            case 1:
                                bArr2 = bArr;
                                u42Var2 = u42Var;
                                dv60Var6 = dv60Var6;
                                unsafe2 = unsafe8;
                                i42 = i42 == true ? 1 : 0;
                                i12 = i44;
                                if (z == 5) {
                                    fv60.c.o(obj4, j2, Float.intBitsToFloat(jw50.j(i12, bArr2)));
                                    iF2 = i12 + 4;
                                    bArr3 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr3;
                                    u42Var10 = u42Var2;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB2 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB2;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 2:
                            case 3:
                                bArr2 = bArr;
                                u42Var2 = u42Var;
                                unsafe3 = unsafe8;
                                i42 = i42 == true ? 1 : 0;
                                i12 = i44;
                                if (z == 0) {
                                    iM = jw50.m(bArr2, i12, u42Var2);
                                    unsafe3.putLong(obj4, j2, u42Var2.b);
                                    i13 = i10 | i51;
                                    u42Var10 = u42Var2;
                                    bArr6 = bArr2;
                                    i39 = i45;
                                    i42 = i42 == true ? 1 : 0;
                                    i41 = i13;
                                    iF2 = iM;
                                    i40 = i9;
                                } else {
                                    unsafe2 = unsafe3;
                                    dv60Var6 = dv60Var6;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB3 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB3;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 4:
                            case 11:
                                bArr2 = bArr;
                                u42Var2 = u42Var;
                                unsafe3 = unsafe8;
                                i42 = i42 == true ? 1 : 0;
                                i12 = i44;
                                if (z == 0) {
                                    int iK3 = jw50.k(bArr2, i12, u42Var2);
                                    unsafe3.putInt(obj4, j2, u42Var2.a);
                                    bArr3 = bArr2;
                                    i41 = i10 | i51;
                                    iF2 = iK3;
                                    bArr6 = bArr3;
                                    u42Var10 = u42Var2;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    unsafe2 = unsafe3;
                                    dv60Var6 = dv60Var6;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB4 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB4;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 5:
                            case 14:
                                bArr2 = bArr;
                                Object obj5 = obj4;
                                i42 = i42 == true ? 1 : 0;
                                if (z == 1) {
                                    i12 = i44;
                                    obj4 = obj5;
                                    u42Var2 = u42Var;
                                    unsafe8.putLong(obj4, j2, jw50.n(i44, bArr2));
                                    iF2 = i12 + 8;
                                    bArr3 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr3;
                                    u42Var10 = u42Var2;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i12 = i44;
                                    obj4 = obj5;
                                    u42Var2 = u42Var;
                                    dv60Var6 = dv60Var6;
                                    unsafe2 = unsafe8;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB5 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB5;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 6:
                            case 13:
                                bArr2 = bArr;
                                u42Var3 = u42Var;
                                obj3 = obj4;
                                unsafe4 = unsafe8;
                                i14 = i44;
                                i42 = i42 == true ? 1 : 0;
                                if (z == 5) {
                                    unsafe4.putInt(obj3, j2, jw50.j(i14, bArr2));
                                    iM2 = i14 + 4;
                                    byte[] bArr7 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr7;
                                    u42Var10 = u42Var3;
                                    iF2 = iM2;
                                    obj4 = obj3;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i12 = i14;
                                    unsafe2 = unsafe4;
                                    obj4 = obj3;
                                    u42Var2 = u42Var3;
                                    dv60Var6 = dv60Var6;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB6 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB6;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 7:
                                bArr2 = bArr;
                                u42Var3 = u42Var;
                                obj3 = obj4;
                                unsafe4 = unsafe8;
                                i14 = i44;
                                i42 = i42 == true ? 1 : 0;
                                if (z == 0) {
                                    iM2 = jw50.m(bArr2, i14, u42Var3);
                                    fv60.c.p(obj3, j2, u42Var3.b != 0);
                                    byte[] bArr8 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr8;
                                    u42Var10 = u42Var3;
                                    iF2 = iM2;
                                    obj4 = obj3;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i12 = i14;
                                    unsafe2 = unsafe4;
                                    obj4 = obj3;
                                    u42Var2 = u42Var3;
                                    dv60Var6 = dv60Var6;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB7 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB7;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 8:
                                bArr2 = bArr;
                                u42Var3 = u42Var;
                                obj3 = obj4;
                                unsafe4 = unsafe8;
                                i14 = i44;
                                if (z == 2) {
                                    if ((i48 & 536870912) != 0) {
                                        iM2 = jw50.k(bArr2, i14, u42Var3);
                                        int i53 = u42Var3.a;
                                        if (i53 < 0) {
                                            throw zzkb.b();
                                        }
                                        if (i53 == 0) {
                                            u42Var3.c = "";
                                            i42 = i42 == true ? 1 : 0;
                                        } else {
                                            gv60.a.getClass();
                                            if ((iM2 | i53 | ((bArr2.length - iM2) - i53)) < 0) {
                                                ea20.k("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr2.length), Integer.valueOf(iM2), Integer.valueOf(i53)});
                                                return 0;
                                            }
                                            int i54 = iM2 + i53;
                                            char[] cArr = new char[i53];
                                            int i55 = 0;
                                            while (iM2 < i54) {
                                                byte b5 = bArr2[iM2];
                                                if (b5 >= 0) {
                                                    iM2++;
                                                    cArr[i55] = (char) b5;
                                                    i55++;
                                                } else {
                                                    while (iM2 < i54) {
                                                        i15 = iM2 + 1;
                                                        i16 = iM2;
                                                        b = bArr2[i16];
                                                        if (b >= 0) {
                                                            i19 = i55 + 1;
                                                            cArr[i55] = (char) b;
                                                            while (i15 < i54) {
                                                                b4 = bArr2[i15];
                                                                if (b4 >= 0) {
                                                                    i15++;
                                                                    cArr[i19] = (char) b4;
                                                                    i19++;
                                                                } else {
                                                                    i18 = i54;
                                                                    iM2 = i15;
                                                                    i17 = i42;
                                                                    i55 = i19;
                                                                }
                                                            }
                                                            i18 = i54;
                                                            iM2 = i15;
                                                            i17 = i42;
                                                            i55 = i19;
                                                        } else {
                                                            i17 = i42;
                                                            if (b >= -32) {
                                                                i18 = i54;
                                                                if (b >= -16) {
                                                                    if (i15 < i18 - 2) {
                                                                        throw zzkb.a();
                                                                    }
                                                                    b2 = bArr2[i15];
                                                                    int i56 = i16 + 3;
                                                                    byte b6 = bArr2[i16 + 2];
                                                                    int i57 = i16 + 4;
                                                                    byte b7 = bArr2[i56];
                                                                    int i58 = i55 + 1;
                                                                    if (!si40.c(b2)) {
                                                                        if ((((b2 + 112) + (b << 28)) >> 30) != 0 && !si40.c(b6) && !si40.c(b7)) {
                                                                            int i59 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b6 & 63) << 6) | (b7 & 63);
                                                                            cArr[i55] = (char) ((i59 >>> 10) + 55232);
                                                                            cArr[i58] = (char) ((i59 & 1023) + 56320);
                                                                            i55 += 2;
                                                                            iM2 = i57;
                                                                        }
                                                                    }
                                                                    throw zzkb.a();
                                                                }
                                                                if (i15 < i18 - 1) {
                                                                    throw zzkb.a();
                                                                }
                                                                int i60 = i16 + 2;
                                                                b3 = bArr2[i15];
                                                                int i61 = i16 + 3;
                                                                byte b8 = bArr2[i60];
                                                                int i62 = i55 + 1;
                                                                if (!si40.c(b3) || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || si40.c(b8)))) {
                                                                    throw zzkb.a();
                                                                }
                                                                cArr[i55] = (char) (((b & 15) << 12) | ((b3 & 63) << 6) | (b8 & 63));
                                                                i54 = i18;
                                                                iM2 = i61;
                                                                i55 = i62;
                                                            } else {
                                                                if (i15 < i54) {
                                                                    throw zzkb.a();
                                                                }
                                                                int i63 = i16 + 2;
                                                                byte b9 = bArr2[i15];
                                                                int i64 = i55 + 1;
                                                                int i65 = i54;
                                                                if (b >= -62 || si40.c(b9)) {
                                                                    throw zzkb.a();
                                                                }
                                                                cArr[i55] = (char) (((b & 31) << 6) | (b9 & 63));
                                                                i54 = i65;
                                                                iM2 = i63;
                                                                i55 = i64;
                                                            }
                                                            i42 = i17;
                                                        }
                                                        i54 = i18;
                                                        i42 = i17;
                                                    }
                                                    i42 = i42;
                                                    String str2 = new String(cArr, 0, i55);
                                                    u42Var3.c = str2;
                                                    str = str2;
                                                    iM2 = i54;
                                                }
                                            }
                                            while (iM2 < i54) {
                                                i15 = iM2 + 1;
                                                i16 = iM2;
                                                b = bArr2[i16];
                                                if (b >= 0) {
                                                    i19 = i55 + 1;
                                                    cArr[i55] = (char) b;
                                                    while (i15 < i54) {
                                                        b4 = bArr2[i15];
                                                        if (b4 >= 0) {
                                                            i15++;
                                                            cArr[i19] = (char) b4;
                                                            i19++;
                                                        } else {
                                                            i18 = i54;
                                                            iM2 = i15;
                                                            i17 = i42;
                                                            i55 = i19;
                                                        }
                                                    }
                                                    i18 = i54;
                                                    iM2 = i15;
                                                    i17 = i42;
                                                    i55 = i19;
                                                } else {
                                                    i17 = i42;
                                                    if (b >= -32) {
                                                        if (i15 < i54) {
                                                            throw zzkb.a();
                                                        }
                                                        int i66 = i16 + 2;
                                                        byte b10 = bArr2[i15];
                                                        int i67 = i55 + 1;
                                                        int i68 = i54;
                                                        if (b >= -62) {
                                                        }
                                                        throw zzkb.a();
                                                    }
                                                    i18 = i54;
                                                    if (b >= -16) {
                                                        if (i15 < i18 - 1) {
                                                            throw zzkb.a();
                                                        }
                                                        int i69 = i16 + 2;
                                                        b3 = bArr2[i15];
                                                        int i610 = i16 + 3;
                                                        byte b11 = bArr2[i69];
                                                        int i611 = i55 + 1;
                                                        if (si40.c(b3)) {
                                                        }
                                                        throw zzkb.a();
                                                    }
                                                    if (i15 < i18 - 2) {
                                                        throw zzkb.a();
                                                    }
                                                    b2 = bArr2[i15];
                                                    int i510 = i16 + 3;
                                                    byte b12 = bArr2[i16 + 2];
                                                    int i511 = i16 + 4;
                                                    byte b13 = bArr2[i510];
                                                    int i512 = i55 + 1;
                                                    if (!si40.c(b2)) {
                                                        if ((((b2 + 112) + (b << 28)) >> 30) != 0) {
                                                        }
                                                    }
                                                    throw zzkb.a();
                                                    i42 = i17;
                                                }
                                                i54 = i18;
                                                i42 = i17;
                                            }
                                            i42 = i42;
                                            String str3 = new String(cArr, 0, i55);
                                            u42Var3.c = str3;
                                            str = str3;
                                            iM2 = i54;
                                        }
                                    } else {
                                        i42 = i42 == true ? 1 : 0;
                                        iM2 = jw50.k(bArr2, i14, u42Var3);
                                        int i70 = u42Var3.a;
                                        if (i70 < 0) {
                                            throw zzkb.b();
                                        }
                                        if (i70 == 0) {
                                            u42Var3.c = "";
                                        } else {
                                            str = new String(bArr2, iM2, i70, hr60.a);
                                            u42Var3.c = str;
                                            iM2 += i70;
                                        }
                                    }
                                    unsafe4.putObject(obj3, j2, str);
                                    byte[] bArr9 = bArr2;
                                    i41 = i10 | i51;
                                    bArr6 = bArr9;
                                    u42Var10 = u42Var3;
                                    iF2 = iM2;
                                    obj4 = obj3;
                                    iJ = iJ;
                                    i40 = i9;
                                    i39 = i45;
                                    i42 = i42;
                                } else {
                                    i42 = i42 == true ? 1 : 0;
                                    i12 = i14;
                                    unsafe2 = unsafe4;
                                    obj4 = obj3;
                                    u42Var2 = u42Var3;
                                    dv60Var6 = dv60Var6;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB8 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB8;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 9:
                                i11 = i44;
                                if (z == 2) {
                                    Object objM = yt60Var.m(iJ, obj4);
                                    u42Var10 = u42Var;
                                    int iE = jw50.e(objM, yt60Var.z(iJ), bArr, i11, i3, u42Var10);
                                    unsafe9.putObject(obj, yt60Var.s(iJ) & 1048575, objM);
                                    yt60Var.q(iJ, obj);
                                    i41 = i10 | i51;
                                    bArr6 = bArr;
                                    i3 = i3;
                                    iF2 = iE;
                                    obj4 = obj;
                                    i40 = i9;
                                    i39 = i45;
                                } else {
                                    bArr2 = bArr;
                                    unsafe2 = unsafe8;
                                    u42Var2 = u42Var;
                                    dv60Var6 = dv60Var6;
                                    i12 = i11;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB9 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB9;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 10:
                                bArr4 = bArr;
                                u42Var4 = u42Var;
                                unsafe5 = unsafe8;
                                i11 = i44;
                                if (z == 2) {
                                    iF2 = jw50.f(bArr4, i11, u42Var4);
                                    unsafe5.putObject(obj4, j2, u42Var4.c);
                                    i3 = i3;
                                    u42Var10 = u42Var4;
                                    i40 = i9;
                                    i39 = i45;
                                    i41 = i10 | i51;
                                    bArr6 = bArr4;
                                    iJ = iJ;
                                } else {
                                    u42 u42Var11 = u42Var4;
                                    bArr2 = bArr4;
                                    u42Var2 = u42Var11;
                                    unsafe2 = unsafe5;
                                    i12 = i11;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB10 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB10;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 12:
                                bArr4 = bArr;
                                u42Var4 = u42Var;
                                unsafe5 = unsafe8;
                                i11 = i44;
                                if (z == 0) {
                                    iF2 = jw50.k(bArr4, i11, u42Var4);
                                    int i71 = u42Var4.a;
                                    lr60 lr60VarY = yt60Var.y(iJ);
                                    if ((i48 & ch.qos.logback.classic.Level.ALL_INT) == 0 || lr60VarY == null || lr60VarY.a(i71)) {
                                        unsafe5.putInt(obj4, j2, i71);
                                        i3 = i3;
                                        u42Var10 = u42Var4;
                                        i40 = i9;
                                        i39 = i45;
                                        i41 = i10 | i51;
                                        bArr6 = bArr4;
                                        iJ = iJ;
                                    } else {
                                        dr60 dr60Var2 = (dr60) obj4;
                                        dv60 dv60VarE3 = dr60Var2.zzb;
                                        if (dv60VarE3 == dv60Var6) {
                                            dv60VarE3 = dv60.e();
                                            dr60Var2.zzb = dv60VarE3;
                                        }
                                        dv60VarE3.c(i42 == true ? 1 : 0, Long.valueOf(i71));
                                        i3 = i3;
                                        bArr6 = bArr4;
                                        u42Var10 = u42Var4;
                                        iJ = iJ;
                                        i40 = i9;
                                        i39 = i45;
                                        i41 = i10;
                                    }
                                } else {
                                    u42 u42Var12 = u42Var4;
                                    bArr2 = bArr4;
                                    u42Var2 = u42Var12;
                                    unsafe2 = unsafe5;
                                    i12 = i11;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB11 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB11;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 15:
                                bArr4 = bArr;
                                u42Var4 = u42Var;
                                unsafe5 = unsafe8;
                                i11 = i44;
                                if (z == 0) {
                                    iF2 = jw50.k(bArr4, i11, u42Var4);
                                    unsafe5.putInt(obj4, j2, qx50.a(u42Var4.a));
                                    i3 = i3;
                                    u42Var10 = u42Var4;
                                    i40 = i9;
                                    i39 = i45;
                                    i41 = i10 | i51;
                                    bArr6 = bArr4;
                                    iJ = iJ;
                                } else {
                                    u42 u42Var13 = u42Var4;
                                    bArr2 = bArr4;
                                    u42Var2 = u42Var13;
                                    unsafe2 = unsafe5;
                                    i12 = i11;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB12 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB12;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 16:
                                i11 = i44;
                                if (z == 0) {
                                    iM = jw50.m(bArr, i11, u42Var);
                                    unsafe8.putLong(obj4, j2, qx50.b(u42Var.b));
                                    i13 = i10 | i51;
                                    bArr6 = bArr;
                                    u42Var10 = u42Var;
                                    i39 = i45;
                                    i41 = i13;
                                    iF2 = iM;
                                    i40 = i9;
                                } else {
                                    bArr2 = bArr;
                                    u42Var2 = u42Var;
                                    unsafe2 = unsafe8;
                                    i12 = i11;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB13 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB13;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            case 17:
                                if (z == 3) {
                                    Object objM2 = yt60Var.m(iJ, obj4);
                                    int iD = jw50.d(objM2, yt60Var.z(iJ), bArr, i44, i3, (i45 << 3) | 4, u42Var);
                                    unsafe9.putObject(obj4, yt60Var.s(iJ) & 1048575, objM2);
                                    yt60Var.q(iJ, obj4);
                                    i3 = i3;
                                    bArr6 = bArr;
                                    u42Var10 = u42Var;
                                    i40 = i9;
                                    i41 = i10 | i51;
                                    iF2 = iD;
                                    i39 = i45;
                                } else {
                                    bArr2 = bArr;
                                    u42Var2 = u42Var;
                                    dv60Var6 = dv60Var6;
                                    unsafe2 = unsafe8;
                                    i42 = i42 == true ? 1 : 0;
                                    i12 = i44;
                                    i4 = i4;
                                    dv60Var = dv60Var6;
                                    obj2 = obj4;
                                    u42Var = u42Var2;
                                    bArr = bArr2;
                                    iJ = iJ;
                                    unsafe = unsafe2;
                                    i6 = i12;
                                    i40 = i9;
                                    i7 = i45;
                                    i8 = i42;
                                    i5 = i10;
                                    if (i8 == i4) {
                                    }
                                    dr60Var = (dr60) obj2;
                                    dv60VarE = dr60Var.zzb;
                                    if (dv60VarE == dv60Var) {
                                        dv60VarE = dv60.e();
                                        dr60Var.zzb = dv60VarE;
                                    }
                                    int iB14 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                    yt60Var = this;
                                    u42Var10 = u42Var;
                                    i42 = i8 == true ? 1 : 0;
                                    iF2 = iB14;
                                    i3 = i3;
                                    obj4 = obj2;
                                    i39 = i7;
                                    i41 = i5;
                                    bArr6 = bArr;
                                }
                                break;
                            default:
                                bArr2 = bArr;
                                u42Var2 = u42Var;
                                dv60Var6 = dv60Var6;
                                unsafe2 = unsafe8;
                                i42 = i42 == true ? 1 : 0;
                                i12 = i44;
                                i4 = i4;
                                dv60Var = dv60Var6;
                                obj2 = obj4;
                                u42Var = u42Var2;
                                bArr = bArr2;
                                iJ = iJ;
                                unsafe = unsafe2;
                                i6 = i12;
                                i40 = i9;
                                i7 = i45;
                                i8 = i42;
                                i5 = i10;
                                if (i8 == i4) {
                                }
                                dr60Var = (dr60) obj2;
                                dv60VarE = dr60Var.zzb;
                                if (dv60VarE == dv60Var) {
                                    dv60VarE = dv60.e();
                                    dr60Var.zzb = dv60VarE;
                                }
                                int iB15 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                yt60Var = this;
                                u42Var10 = u42Var;
                                i42 = i8 == true ? 1 : 0;
                                iF2 = iB15;
                                i3 = i3;
                                obj4 = obj2;
                                i39 = i7;
                                i41 = i5;
                                bArr6 = bArr;
                                break;
                        }
                    } else {
                        Unsafe unsafe10 = unsafe8;
                        iArr = iArr;
                        i9 = i40;
                        if (i49 != 27) {
                            Object obj6 = obj4;
                            if (i49 <= 49) {
                                long j3 = i48;
                                ks60 ks60VarA = (ks60) unsafe10.getObject(obj6, j2);
                                if (!((co60) ks60VarA).b) {
                                    ks60VarA = ks60VarA.a(ks60VarA.size() << 1);
                                    unsafe10.putObject(obj6, j2, ks60VarA);
                                }
                                switch (i49) {
                                    case 18:
                                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                                        bArr5 = bArr;
                                        unsafe7 = unsafe10;
                                        dv60Var3 = dv60Var6;
                                        i42 = i42 == true ? 1 : 0;
                                        i5 = i41;
                                        i9 = i9;
                                        u42Var5 = u42Var;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z == 2) {
                                            rbc.f();
                                            return 0;
                                        }
                                        if (z == 1) {
                                            rbc.f();
                                            return 0;
                                        }
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB16 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB16;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                        break;
                                    case 19:
                                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                                        bArr5 = bArr;
                                        unsafe7 = unsafe10;
                                        dv60Var3 = dv60Var6;
                                        i42 = i42 == true ? 1 : 0;
                                        i5 = i41;
                                        i9 = i9;
                                        u42Var5 = u42Var;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z == 2) {
                                            rbc.f();
                                            return 0;
                                        }
                                        if (z == 5) {
                                            rbc.f();
                                            return 0;
                                        }
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB17 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB17;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                        break;
                                    case 20:
                                    case 21:
                                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                                        bArr5 = bArr;
                                        unsafe7 = unsafe10;
                                        dv60Var3 = dv60Var6;
                                        i42 = i42 == true ? 1 : 0;
                                        i5 = i41;
                                        i9 = i9;
                                        u42Var5 = u42Var;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z != 2) {
                                            if (z == 0) {
                                                vs60 vs60Var = (vs60) ks60VarA;
                                                iF2 = jw50.m(bArr5, i22, u42Var5);
                                                vs60Var.d(u42Var5.b);
                                                while (iF2 < i3) {
                                                    int iK4 = jw50.k(bArr5, iF2, u42Var5);
                                                    if (i42 == u42Var5.a) {
                                                        iF2 = jw50.m(bArr5, iK4, u42Var5);
                                                        vs60Var.d(u42Var5.b);
                                                    }
                                                }
                                            }
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB18 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB18;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            vs60 vs60Var2 = (vs60) ks60VarA;
                                            iF2 = jw50.k(bArr5, i22, u42Var5);
                                            int i72 = u42Var5.a + iF2;
                                            while (iF2 < i72) {
                                                iF2 = jw50.m(bArr5, iF2, u42Var5);
                                                vs60Var2.d(u42Var5.b);
                                            }
                                            if (iF2 != i72) {
                                                throw zzkb.d();
                                            }
                                        }
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB19 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB19;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case 22:
                                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                                        bArr5 = bArr;
                                        u42Var6 = u42Var;
                                        i23 = i44;
                                        unsafe7 = unsafe10;
                                        dv60Var3 = dv60Var6;
                                        i24 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i5 = i41;
                                        i9 = i9;
                                        if (z == 2) {
                                            jr60 jr60Var = (jr60) ks60VarA;
                                            iF2 = jw50.k(bArr5, i23, u42Var6);
                                            int i73 = u42Var6.a + iF2;
                                            while (iF2 < i73) {
                                                iF2 = jw50.k(bArr5, iF2, u42Var6);
                                                jr60Var.k(u42Var6.a);
                                            }
                                            if (iF2 != i73) {
                                                throw zzkb.d();
                                            }
                                            u42Var5 = u42Var6;
                                            i22 = i23;
                                            i42 = i24;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB110 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB110;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else if (z == 0) {
                                            int iA = jw50.a(i24 == true ? 1 : 0, bArr5, i23, i3, ks60VarA, u42Var6);
                                            i42 = i24 == true ? 1 : 0;
                                            i22 = i23;
                                            iF2 = iA;
                                            u42Var5 = u42Var6;
                                            i3 = i3;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB111 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB111;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            u42Var5 = u42Var6;
                                            i22 = i23;
                                            i42 = i24 == true ? 1 : 0;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB112 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB112;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        }
                                        break;
                                    case 23:
                                    case 32:
                                    case 40:
                                    case 46:
                                        i5 = i41;
                                        dv60 dv60Var7 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var6 = u42Var;
                                        i23 = i44;
                                        unsafe7 = unsafe10;
                                        i24 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z != 2) {
                                            dv60Var3 = dv60Var7;
                                            if (z != 1) {
                                                u42Var5 = u42Var6;
                                                i22 = i23;
                                                i42 = i24;
                                                iF2 = i22;
                                                if (iF2 == i22) {
                                                    obj2 = obj;
                                                    i4 = i4;
                                                    i6 = iF2;
                                                    bArr = bArr5;
                                                    u42Var = u42Var5;
                                                    iJ = iJ;
                                                    dv60Var = dv60Var3;
                                                    i8 = i42 == true ? 1 : 0;
                                                    i7 = i45;
                                                    i40 = i9;
                                                    unsafe = unsafe7;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB113 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB113;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    bArr6 = bArr5;
                                                    u42Var10 = u42Var5;
                                                    iJ = iJ;
                                                    i39 = i45;
                                                    i41 = i5;
                                                    i40 = i9;
                                                    obj4 = obj;
                                                }
                                            } else {
                                                vs60 vs60Var3 = (vs60) ks60VarA;
                                                vs60Var3.d(jw50.n(i23, bArr5));
                                                int i74 = i23 + 8;
                                                while (i74 < i3) {
                                                    int iK5 = jw50.k(bArr5, i74, u42Var6);
                                                    if (i24 == u42Var6.a) {
                                                        vs60Var3.d(jw50.n(iK5, bArr5));
                                                        i74 = iK5 + 8;
                                                    } else {
                                                        u42Var5 = u42Var6;
                                                        iF2 = i74;
                                                    }
                                                }
                                                u42Var5 = u42Var6;
                                                iF2 = i74;
                                            }
                                        } else {
                                            vs60 vs60Var4 = (vs60) ks60VarA;
                                            int iK6 = jw50.k(bArr5, i23, u42Var6);
                                            int i75 = u42Var6.a;
                                            int i76 = iK6 + i75;
                                            if (i76 > bArr5.length) {
                                                throw zzkb.d();
                                            }
                                            int i77 = (i75 / 8) + vs60Var4.d;
                                            long[] jArr = vs60Var4.c;
                                            if (i77 <= jArr.length) {
                                                i25 = iK6;
                                            } else if (jArr.length == 0) {
                                                vs60Var4.c = new long[Math.max(i77, 10)];
                                                i25 = iK6;
                                            } else {
                                                int length = jArr.length;
                                                while (length < i77) {
                                                    length = n830.c(length, 3, 2, 1, 10);
                                                    iK6 = iK6;
                                                    i77 = i77;
                                                }
                                                i25 = iK6;
                                                vs60Var4.c = Arrays.copyOf(vs60Var4.c, length);
                                            }
                                            iF2 = i25;
                                            while (iF2 < i76) {
                                                vs60Var4.d(jw50.n(iF2, bArr5));
                                                iF2 += 8;
                                                dv60Var7 = dv60Var7;
                                            }
                                            dv60Var3 = dv60Var7;
                                            if (iF2 != i76) {
                                                throw zzkb.d();
                                            }
                                            u42Var5 = u42Var6;
                                        }
                                        i22 = i23;
                                        i42 = i24;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB114 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB114;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case 24:
                                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                    case 41:
                                    case 45:
                                        i5 = i41;
                                        dv60Var4 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var7 = u42Var;
                                        i26 = i44;
                                        unsafe7 = unsafe10;
                                        i24 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z != 2) {
                                            if (z == 5) {
                                                jr60 jr60Var2 = (jr60) ks60VarA;
                                                jr60Var2.k(jw50.j(i26, bArr5));
                                                int i78 = i26 + 4;
                                                while (i78 < i3) {
                                                    int iK7 = jw50.k(bArr5, i78, u42Var7);
                                                    if (i24 == u42Var7.a) {
                                                        jr60Var2.k(jw50.j(iK7, bArr5));
                                                        i78 = iK7 + 4;
                                                    } else {
                                                        iF2 = i78;
                                                    }
                                                }
                                                iF2 = i78;
                                            }
                                            dv60Var3 = dv60Var4;
                                            i22 = i26;
                                            u42Var5 = u42Var7;
                                            i42 = i24;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB115 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB115;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            jr60 jr60Var3 = (jr60) ks60VarA;
                                            int iK8 = jw50.k(bArr5, i26, u42Var7);
                                            int i79 = u42Var7.a;
                                            int i80 = iK8 + i79;
                                            if (i80 > bArr5.length) {
                                                throw zzkb.d();
                                            }
                                            int i81 = (i79 / 4) + jr60Var3.d;
                                            int[] iArr2 = jr60Var3.c;
                                            if (i81 <= iArr2.length) {
                                                i27 = iK8;
                                            } else if (iArr2.length == 0) {
                                                jr60Var3.c = new int[Math.max(i81, 10)];
                                                i27 = iK8;
                                            } else {
                                                int length2 = iArr2.length;
                                                while (length2 < i81) {
                                                    length2 = n830.c(length2, 3, 2, 1, 10);
                                                    iK8 = iK8;
                                                    i81 = i81;
                                                }
                                                i27 = iK8;
                                                jr60Var3.c = Arrays.copyOf(jr60Var3.c, length2);
                                            }
                                            iF2 = i27;
                                            while (iF2 < i80) {
                                                jr60Var3.k(jw50.j(iF2, bArr5));
                                                iF2 += 4;
                                            }
                                            if (iF2 != i80) {
                                                throw zzkb.d();
                                            }
                                        }
                                        dv60Var3 = dv60Var4;
                                        i22 = i26;
                                        u42Var5 = u42Var7;
                                        i42 = i24;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB116 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB116;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                        i5 = i41;
                                        dv60Var4 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var7 = u42Var;
                                        i26 = i44;
                                        unsafe7 = unsafe10;
                                        i24 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z == 2) {
                                            rbc.f();
                                            return 0;
                                        }
                                        if (z == 0) {
                                            rbc.f();
                                            return 0;
                                        }
                                        dv60Var3 = dv60Var4;
                                        i22 = i26;
                                        u42Var5 = u42Var7;
                                        i42 = i24;
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB117 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB117;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                        break;
                                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                        i5 = i41;
                                        dv60Var4 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var7 = u42Var;
                                        i26 = i44;
                                        unsafe7 = unsafe10;
                                        i24 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z == 2) {
                                            if ((j3 & 536870912) == 0) {
                                                iF2 = jw50.k(bArr5, i26, u42Var7);
                                                int i82 = u42Var7.a;
                                                if (i82 < 0) {
                                                    throw zzkb.b();
                                                }
                                                if (i82 == 0) {
                                                    ks60VarA.add("");
                                                } else {
                                                    ks60VarA.add(new String(bArr5, iF2, i82, hr60.a));
                                                    iF2 += i82;
                                                }
                                                while (iF2 < i3) {
                                                    int iK9 = jw50.k(bArr5, iF2, u42Var7);
                                                    if (i24 == u42Var7.a) {
                                                        iF2 = jw50.k(bArr5, iK9, u42Var7);
                                                        int i83 = u42Var7.a;
                                                        if (i83 < 0) {
                                                            throw zzkb.b();
                                                        }
                                                        if (i83 == 0) {
                                                            ks60VarA.add("");
                                                        } else {
                                                            ks60VarA.add(new String(bArr5, iF2, i83, hr60.a));
                                                            iF2 += i83;
                                                        }
                                                    }
                                                }
                                            } else {
                                                iF2 = jw50.k(bArr5, i26, u42Var7);
                                                int i84 = u42Var7.a;
                                                if (i84 < 0) {
                                                    throw zzkb.b();
                                                }
                                                if (i84 == 0) {
                                                    ks60VarA.add("");
                                                } else {
                                                    int i85 = iF2 + i84;
                                                    if (!gv60.d(bArr5, iF2, i85)) {
                                                        throw zzkb.a();
                                                    }
                                                    ks60VarA.add(new String(bArr5, iF2, i84, hr60.a));
                                                    iF2 = i85;
                                                }
                                                while (iF2 < i3) {
                                                    int iK10 = jw50.k(bArr5, iF2, u42Var7);
                                                    if (i24 == u42Var7.a) {
                                                        iF2 = jw50.k(bArr5, iK10, u42Var7);
                                                        int i86 = u42Var7.a;
                                                        if (i86 < 0) {
                                                            throw zzkb.b();
                                                        }
                                                        if (i86 == 0) {
                                                            ks60VarA.add("");
                                                        } else {
                                                            int i87 = iF2 + i86;
                                                            if (!gv60.d(bArr5, iF2, i87)) {
                                                                throw zzkb.a();
                                                            }
                                                            ks60VarA.add(new String(bArr5, iF2, i86, hr60.a));
                                                            iF2 = i87;
                                                        }
                                                    }
                                                }
                                            }
                                            dv60Var3 = dv60Var4;
                                            i22 = i26;
                                            u42Var5 = u42Var7;
                                            i42 = i24;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB118 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB118;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        }
                                        dv60Var3 = dv60Var4;
                                        i22 = i26;
                                        u42Var5 = u42Var7;
                                        i42 = i24;
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB119 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB119;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                        i5 = i41;
                                        dv60Var5 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var8 = u42Var;
                                        i28 = i44;
                                        unsafe7 = unsafe10;
                                        i29 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z == 2) {
                                            iF2 = jw50.h(yt60Var.z(iJ), i29 == true ? 1 : 0, bArr5, i28, i3, ks60VarA, u42Var8);
                                            i42 = i29 == true ? 1 : 0;
                                            bArr5 = bArr5;
                                            i22 = i28;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                        } else {
                                            i42 = i29;
                                            i22 = i28;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                            iF2 = i22;
                                        }
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB1110 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB1110;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                        i5 = i41;
                                        dv60Var5 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var8 = u42Var;
                                        i28 = i44;
                                        unsafe7 = unsafe10;
                                        i29 = i42 == true ? 1 : 0;
                                        i3 = i3;
                                        i9 = i9;
                                        if (z == 2) {
                                            int iK11 = jw50.k(bArr5, i28, u42Var8);
                                            int i88 = u42Var8.a;
                                            if (i88 < 0) {
                                                throw zzkb.b();
                                            }
                                            if (i88 > bArr5.length - iK11) {
                                                throw zzkb.d();
                                            }
                                            if (i88 == 0) {
                                                ks60VarA.add(yo60.d);
                                            } else {
                                                ks60VarA.add(yo60.k(bArr5, iK11, i88));
                                                iK11 += i88;
                                            }
                                            while (iK11 < i3) {
                                                int iK12 = jw50.k(bArr5, iK11, u42Var8);
                                                if (i29 != u42Var8.a) {
                                                    i42 = i29 == true ? 1 : 0;
                                                    iF2 = iK11;
                                                    i22 = i28;
                                                    dv60Var3 = dv60Var5;
                                                    u42Var5 = u42Var8;
                                                    if (iF2 == i22) {
                                                        obj2 = obj;
                                                        i4 = i4;
                                                        i6 = iF2;
                                                        bArr = bArr5;
                                                        u42Var = u42Var5;
                                                        iJ = iJ;
                                                        dv60Var = dv60Var3;
                                                        i8 = i42 == true ? 1 : 0;
                                                        i7 = i45;
                                                        i40 = i9;
                                                        unsafe = unsafe7;
                                                        if (i8 == i4) {
                                                        }
                                                        dr60Var = (dr60) obj2;
                                                        dv60VarE = dr60Var.zzb;
                                                        if (dv60VarE == dv60Var) {
                                                            dv60VarE = dv60.e();
                                                            dr60Var.zzb = dv60VarE;
                                                        }
                                                        int iB1111 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                        yt60Var = this;
                                                        u42Var10 = u42Var;
                                                        i42 = i8 == true ? 1 : 0;
                                                        iF2 = iB1111;
                                                        i3 = i3;
                                                        obj4 = obj2;
                                                        i39 = i7;
                                                        i41 = i5;
                                                        bArr6 = bArr;
                                                    } else {
                                                        bArr6 = bArr5;
                                                        u42Var10 = u42Var5;
                                                        iJ = iJ;
                                                        i39 = i45;
                                                        i41 = i5;
                                                        i40 = i9;
                                                        obj4 = obj;
                                                    }
                                                    break;
                                                } else {
                                                    iK11 = jw50.k(bArr5, iK12, u42Var8);
                                                    int i89 = u42Var8.a;
                                                    if (i89 < 0) {
                                                        throw zzkb.b();
                                                    }
                                                    if (i89 > bArr5.length - iK11) {
                                                        throw zzkb.d();
                                                    }
                                                    if (i89 == 0) {
                                                        ks60VarA.add(yo60.d);
                                                    } else {
                                                        ks60VarA.add(yo60.k(bArr5, iK11, i89));
                                                        iK11 += i89;
                                                    }
                                                }
                                            }
                                            i42 = i29 == true ? 1 : 0;
                                            iF2 = iK11;
                                            i22 = i28;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1112 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1112;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        }
                                        i42 = i29;
                                        i22 = i28;
                                        dv60Var3 = dv60Var5;
                                        u42Var5 = u42Var8;
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB1113 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB1113;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case 30:
                                    case 44:
                                        i5 = i41;
                                        dv60Var5 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var8 = u42Var;
                                        unsafe7 = unsafe10;
                                        i30 = i42 == true ? 1 : 0;
                                        i9 = i9;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z != 2) {
                                            if (z == 0) {
                                                i31 = i30 == true ? 1 : 0;
                                                int iA2 = jw50.a(i31 == true ? 1 : 0, bArr5, i22, i3, ks60VarA, u42Var8);
                                                i3 = i3;
                                                i32 = i22;
                                                iK = iA2;
                                            }
                                            i42 = i30;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1114 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1114;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            jr60 jr60Var4 = (jr60) ks60VarA;
                                            iK = jw50.k(bArr5, i22, u42Var8);
                                            int i90 = u42Var8.a + iK;
                                            while (iK < i90) {
                                                iK = jw50.k(bArr5, iK, u42Var8);
                                                jr60Var4.k(u42Var8.a);
                                            }
                                            if (iK != i90) {
                                                throw zzkb.d();
                                            }
                                            i31 = i30 == true ? 1 : 0;
                                            i32 = i22;
                                        }
                                        lr60 lr60VarY2 = yt60Var.y(iJ);
                                        if (lr60VarY2 == null) {
                                            i33 = iK;
                                        } else {
                                            int size = ks60VarA.size();
                                            dv60 dv60Var8 = null;
                                            int i91 = 0;
                                            int i92 = 0;
                                            while (i91 < size) {
                                                int i93 = iK;
                                                Integer num = (Integer) ks60VarA.get(i91);
                                                dv60 dv60Var9 = dv60Var8;
                                                int iIntValue = num.intValue();
                                                if (lr60VarY2.a(iIntValue)) {
                                                    if (i91 != i92) {
                                                        ks60VarA.set(i92, num);
                                                    }
                                                    i92++;
                                                    lr60Var = lr60VarY2;
                                                    dv60Var8 = dv60Var9;
                                                    i34 = i91;
                                                } else {
                                                    if (dv60Var9 == null) {
                                                        dr60 dr60Var3 = (dr60) obj;
                                                        lr60Var = lr60VarY2;
                                                        dv60VarE2 = dr60Var3.zzb;
                                                        if (dv60VarE2 == dv60Var5) {
                                                            dv60VarE2 = dv60.e();
                                                            dr60Var3.zzb = dv60VarE2;
                                                        }
                                                    } else {
                                                        lr60Var = lr60VarY2;
                                                        dv60VarE2 = dv60Var9;
                                                    }
                                                    i34 = i91;
                                                    dv60VarE2.c(i45 << 3, Long.valueOf(iIntValue));
                                                    dv60Var8 = dv60VarE2;
                                                }
                                                i91 = i34 + 1;
                                                iK = i93;
                                                lr60VarY2 = lr60Var;
                                            }
                                            i33 = iK;
                                            if (i92 != size) {
                                                ks60VarA.subList(i92, size).clear();
                                            }
                                        }
                                        i42 = i31;
                                        i22 = i32;
                                        dv60Var3 = dv60Var5;
                                        iF2 = i33;
                                        u42Var5 = u42Var8;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB1115 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB1115;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                    case 47:
                                        i5 = i41;
                                        dv60Var5 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var8 = u42Var;
                                        unsafe7 = unsafe10;
                                        i30 = i42 == true ? 1 : 0;
                                        i9 = i9;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z != 2) {
                                            if (z == 0) {
                                                jr60 jr60Var5 = (jr60) ks60VarA;
                                                iF2 = jw50.k(bArr5, i22, u42Var8);
                                                jr60Var5.k(qx50.a(u42Var8.a));
                                                while (iF2 < i3) {
                                                    int iK13 = jw50.k(bArr5, iF2, u42Var8);
                                                    if (i30 == u42Var8.a) {
                                                        iF2 = jw50.k(bArr5, iK13, u42Var8);
                                                        jr60Var5.k(qx50.a(u42Var8.a));
                                                    }
                                                }
                                            }
                                            i42 = i30;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1116 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1116;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            jr60 jr60Var6 = (jr60) ks60VarA;
                                            iF2 = jw50.k(bArr5, i22, u42Var8);
                                            int i94 = u42Var8.a + iF2;
                                            while (iF2 < i94) {
                                                iF2 = jw50.k(bArr5, iF2, u42Var8);
                                                jr60Var6.k(qx50.a(u42Var8.a));
                                            }
                                            if (iF2 != i94) {
                                                throw zzkb.d();
                                            }
                                        }
                                        i42 = i30;
                                        dv60Var3 = dv60Var5;
                                        u42Var5 = u42Var8;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB1117 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB1117;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                    case 48:
                                        i5 = i41;
                                        dv60Var5 = dv60Var6;
                                        bArr5 = bArr;
                                        u42Var8 = u42Var;
                                        i30 = i42 == true ? 1 : 0;
                                        i9 = i9;
                                        i22 = i44;
                                        i3 = i3;
                                        if (z != 2) {
                                            unsafe7 = unsafe10;
                                            if (z == 0) {
                                                vs60 vs60Var5 = (vs60) ks60VarA;
                                                iF2 = jw50.m(bArr5, i22, u42Var8);
                                                vs60Var5.d(qx50.b(u42Var8.b));
                                                while (iF2 < i3) {
                                                    int iK14 = jw50.k(bArr5, iF2, u42Var8);
                                                    if (i30 == u42Var8.a) {
                                                        iF2 = jw50.m(bArr5, iK14, u42Var8);
                                                        vs60Var5.d(qx50.b(u42Var8.b));
                                                    }
                                                }
                                            }
                                            i42 = i30;
                                            dv60Var3 = dv60Var5;
                                            u42Var5 = u42Var8;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1118 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1118;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            vs60 vs60Var6 = (vs60) ks60VarA;
                                            iF2 = jw50.k(bArr5, i22, u42Var8);
                                            int i95 = u42Var8.a + iF2;
                                            while (iF2 < i95) {
                                                iF2 = jw50.m(bArr5, iF2, u42Var8);
                                                vs60Var6.d(qx50.b(u42Var8.b));
                                                unsafe10 = unsafe10;
                                            }
                                            unsafe7 = unsafe10;
                                            if (iF2 != i95) {
                                                throw zzkb.d();
                                            }
                                        }
                                        i42 = i30;
                                        dv60Var3 = dv60Var5;
                                        u42Var5 = u42Var8;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB1119 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB1119;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                    case 49:
                                        if (z == 3) {
                                            qu60 qu60VarZ = yt60Var.z(iJ);
                                            int i96 = ((i42 == true ? 1 : 0) & (-8)) | 4;
                                            dr60 dr60VarB = qu60VarZ.b();
                                            i5 = i41;
                                            byte[] bArr10 = bArr;
                                            int i97 = i44;
                                            i3 = i3;
                                            int iD2 = jw50.d(dr60VarB, qu60VarZ, bArr10, i97, i3, i96, u42Var);
                                            int i98 = i96;
                                            u42Var8 = u42Var;
                                            qu60VarZ.d(dr60VarB);
                                            u42Var8.c = dr60VarB;
                                            ks60VarA.add(dr60VarB);
                                            int i99 = iD2;
                                            while (true) {
                                                if (i99 < i3) {
                                                    int i100 = i97;
                                                    int iK15 = jw50.k(bArr10, i99, u42Var8);
                                                    int i101 = i98;
                                                    if (i42 == u42Var8.a) {
                                                        dr60 dr60VarB2 = qu60VarZ.b();
                                                        u42 u42Var14 = u42Var8;
                                                        int iD3 = jw50.d(dr60VarB2, qu60VarZ, bArr10, iK15, i3, i101, u42Var14);
                                                        qu60 qu60Var = qu60VarZ;
                                                        u42Var8 = u42Var14;
                                                        qu60Var.d(dr60VarB2);
                                                        u42Var8.c = dr60VarB2;
                                                        ks60VarA.add(dr60VarB2);
                                                        qu60VarZ = qu60Var;
                                                        i98 = i101;
                                                        bArr10 = bArr10;
                                                        i99 = iD3;
                                                        i97 = i100;
                                                        i9 = i9;
                                                    } else {
                                                        i22 = i100;
                                                    }
                                                } else {
                                                    i22 = i97;
                                                }
                                            }
                                            bArr5 = bArr10;
                                            iF2 = i99;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe7 = unsafe10;
                                            dv60Var3 = dv60Var6;
                                            u42Var5 = u42Var8;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11110 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11110;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        } else {
                                            i5 = i41;
                                            i9 = i9;
                                            bArr5 = bArr;
                                            i22 = i44;
                                            i42 = i42 == true ? 1 : 0;
                                            unsafe7 = unsafe10;
                                            i3 = i3;
                                            dv60Var3 = dv60Var6;
                                            u42Var5 = u42Var;
                                            iF2 = i22;
                                            if (iF2 == i22) {
                                                obj2 = obj;
                                                i4 = i4;
                                                i6 = iF2;
                                                bArr = bArr5;
                                                u42Var = u42Var5;
                                                iJ = iJ;
                                                dv60Var = dv60Var3;
                                                i8 = i42 == true ? 1 : 0;
                                                i7 = i45;
                                                i40 = i9;
                                                unsafe = unsafe7;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11111 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11111;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                bArr6 = bArr5;
                                                u42Var10 = u42Var5;
                                                iJ = iJ;
                                                i39 = i45;
                                                i41 = i5;
                                                i40 = i9;
                                                obj4 = obj;
                                            }
                                        }
                                        break;
                                    default:
                                        bArr5 = bArr;
                                        unsafe7 = unsafe10;
                                        dv60Var3 = dv60Var6;
                                        i42 = i42 == true ? 1 : 0;
                                        i5 = i41;
                                        i9 = i9;
                                        u42Var5 = u42Var;
                                        i22 = i44;
                                        i3 = i3;
                                        iF2 = i22;
                                        if (iF2 == i22) {
                                            obj2 = obj;
                                            i4 = i4;
                                            i6 = iF2;
                                            bArr = bArr5;
                                            u42Var = u42Var5;
                                            iJ = iJ;
                                            dv60Var = dv60Var3;
                                            i8 = i42 == true ? 1 : 0;
                                            i7 = i45;
                                            i40 = i9;
                                            unsafe = unsafe7;
                                            if (i8 == i4) {
                                            }
                                            dr60Var = (dr60) obj2;
                                            dv60VarE = dr60Var.zzb;
                                            if (dv60VarE == dv60Var) {
                                                dv60VarE = dv60.e();
                                                dr60Var.zzb = dv60VarE;
                                            }
                                            int iB11112 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                            yt60Var = this;
                                            u42Var10 = u42Var;
                                            i42 = i8 == true ? 1 : 0;
                                            iF2 = iB11112;
                                            i3 = i3;
                                            obj4 = obj2;
                                            i39 = i7;
                                            i41 = i5;
                                            bArr6 = bArr;
                                        } else {
                                            bArr6 = bArr5;
                                            u42Var10 = u42Var5;
                                            iJ = iJ;
                                            i39 = i45;
                                            i41 = i5;
                                            i40 = i9;
                                            obj4 = obj;
                                        }
                                        break;
                                }
                            } else {
                                i42 = i42 == true ? 1 : 0;
                                i20 = i9;
                                dv60Var2 = dv60Var6;
                                i21 = i44;
                                i5 = i41;
                                if (i49 != 50) {
                                    obj2 = obj;
                                    unsafe = unsafe10;
                                    int i102 = iJ + 2;
                                    long j4 = iArr[i102] & 1048575;
                                    switch (i49) {
                                        case 51:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 1) {
                                                unsafe.putObject(obj2, j2, Double.valueOf(Double.longBitsToDouble(jw50.n(i36, bArr))));
                                                iM3 = i36 + 8;
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11113 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11113;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i103 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i103 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 52:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 5) {
                                                unsafe.putObject(obj2, j2, Float.valueOf(Float.intBitsToFloat(jw50.j(i36, bArr))));
                                                iM3 = i36 + 4;
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11114 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11114;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i104 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i104 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 53:
                                        case 54:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 0) {
                                                iM3 = jw50.m(bArr, i36, u42Var);
                                                unsafe.putObject(obj2, j2, Long.valueOf(u42Var.b));
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11115 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11115;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i105 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i105 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 55:
                                        case 62:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 0) {
                                                iM3 = jw50.k(bArr, i36, u42Var);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(u42Var.a));
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11116 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11116;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i106 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i106 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case SyslogConstants.LOG_NEWS /* 56 */:
                                        case 65:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 1) {
                                                unsafe.putObject(obj2, j2, Long.valueOf(jw50.n(i36, bArr)));
                                                iM3 = i36 + 8;
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11117 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11117;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i107 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i107 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 57:
                                        case 64:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 5) {
                                                unsafe.putObject(obj2, j2, Integer.valueOf(jw50.j(i36, bArr)));
                                                iM3 = i36 + 4;
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                            } else {
                                                iF2 = i36;
                                            }
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB11118 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB11118;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i108 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i108 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 58:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 0) {
                                                iM3 = jw50.m(bArr, i36, u42Var);
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                unsafe.putObject(obj2, j2, Boolean.valueOf(u42Var.b != 0));
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iM3;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB11119 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB11119;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i109 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i109 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB111110 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB111110;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i1010 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i1010 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 59:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            if (z == 2) {
                                                int iK16 = jw50.k(bArr, i36, u42Var);
                                                int i110 = u42Var.a;
                                                if (i110 == 0) {
                                                    unsafe.putObject(obj2, j2, "");
                                                } else {
                                                    if ((i48 & 536870912) != 0 && !gv60.d(bArr, iK16, iK16 + i110)) {
                                                        throw zzkb.a();
                                                    }
                                                    unsafe.putObject(obj2, j2, new String(bArr, iK16, i110, hr60.a));
                                                    iK16 += i110;
                                                }
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iK16;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111111 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111111;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1011 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1011 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB111112 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB111112;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i1012 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i1012 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case MapView.DEFAULT_FPS /* 60 */:
                                            bArr = bArr;
                                            i7 = i45;
                                            if (z == 2) {
                                                Object objL = yt60Var.l(i7, iJ, obj2);
                                                int iE2 = jw50.e(objL, yt60Var.z(iJ), bArr, i21, i3, u42Var);
                                                bArr = bArr;
                                                u42Var = u42Var;
                                                unsafe9.putObject(obj2, yt60Var.s(iJ) & 1048575, objL);
                                                fv60.a(obj2, iArr[i102] & 1048575, i7);
                                                iF2 = iE2;
                                                i36 = i21;
                                                i37 = iJ;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111113 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111113;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1013 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1013 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            } else {
                                                u42Var = u42Var;
                                                i36 = i21;
                                                i37 = iJ;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                iF2 = i36;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111114 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111114;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1014 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1014 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            break;
                                        case 61:
                                            bArr = bArr;
                                            u42Var9 = u42Var;
                                            i38 = i21;
                                            i7 = i45;
                                            if (z == 2) {
                                                iF = jw50.f(bArr, i38, u42Var9);
                                                unsafe.putObject(obj2, j2, u42Var9.c);
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iF;
                                                i36 = i38;
                                                u42Var = u42Var9;
                                                i37 = iJ;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111115 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111115;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1015 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1015 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            i36 = i38;
                                            u42Var = u42Var9;
                                            i37 = iJ;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB111116 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB111116;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i1016 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i1016 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 63:
                                            bArr = bArr;
                                            u42Var9 = u42Var;
                                            dv60Var = dv60Var2;
                                            i38 = i21;
                                            i7 = i45;
                                            if (z == 0) {
                                                iF = jw50.k(bArr, i38, u42Var9);
                                                int i111 = u42Var9.a;
                                                lr60 lr60VarY3 = yt60Var.y(iJ);
                                                if (lr60VarY3 == null || lr60VarY3.a(i111)) {
                                                    dv60Var2 = dv60Var;
                                                    unsafe.putObject(obj2, j2, Integer.valueOf(i111));
                                                    unsafe.putInt(obj2, j4, i7);
                                                } else {
                                                    dr60 dr60Var4 = (dr60) obj2;
                                                    dv60 dv60VarE4 = dr60Var4.zzb;
                                                    dv60Var2 = dv60Var;
                                                    if (dv60VarE4 == dv60Var2) {
                                                        dv60VarE4 = dv60.e();
                                                        dr60Var4.zzb = dv60VarE4;
                                                    }
                                                    dv60VarE4.c(i42 == true ? 1 : 0, Long.valueOf(i111));
                                                }
                                                iF2 = iF;
                                                i36 = i38;
                                                u42Var = u42Var9;
                                                i37 = iJ;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111117 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111117;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1017 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1017 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            i36 = i38;
                                            u42Var = u42Var9;
                                            i37 = iJ;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB111118 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB111118;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i1018 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i1018 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 66:
                                            bArr = bArr;
                                            u42Var9 = u42Var;
                                            dv60Var = dv60Var2;
                                            i38 = i21;
                                            i7 = i45;
                                            if (z == 0) {
                                                iK2 = jw50.k(bArr, i38, u42Var9);
                                                unsafe.putObject(obj2, j2, Integer.valueOf(qx50.a(u42Var9.a)));
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iK2;
                                                i36 = i38;
                                                u42Var = u42Var9;
                                                i37 = iJ;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB111119 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB111119;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i1019 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i1019 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            i36 = i38;
                                            u42Var = u42Var9;
                                            i37 = iJ;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1111110 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1111110;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i10110 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i10110 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 67:
                                            bArr = bArr;
                                            u42Var9 = u42Var;
                                            i38 = i21;
                                            i7 = i45;
                                            if (z == 0) {
                                                iK2 = jw50.m(bArr, i38, u42Var9);
                                                dv60Var = dv60Var2;
                                                unsafe.putObject(obj2, j2, Long.valueOf(qx50.b(u42Var9.b)));
                                                unsafe.putInt(obj2, j4, i7);
                                                iF2 = iK2;
                                                i36 = i38;
                                                u42Var = u42Var9;
                                                i37 = iJ;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB1111111 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB1111111;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i10111 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i10111 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                            }
                                            i36 = i38;
                                            u42Var = u42Var9;
                                            i37 = iJ;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1111112 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1111112;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i10112 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i10112 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                        case 68:
                                            if (z == 3) {
                                                Object objL2 = yt60Var.l(i45, iJ, obj2);
                                                int iD4 = jw50.d(objL2, yt60Var.z(iJ), bArr, i21, i3, ((i42 == true ? 1 : 0) & (-8)) | 4, u42Var);
                                                bArr = bArr;
                                                unsafe9.putObject(obj2, yt60Var.s(iJ) & 1048575, objL2);
                                                fv60.a(obj2, iArr[i102] & 1048575, i45);
                                                iF2 = iD4;
                                                i36 = i21;
                                                u42Var = u42Var;
                                                i7 = i45;
                                                i37 = iJ;
                                                dv60Var = dv60Var2;
                                                i35 = i42 == true ? 1 : 0;
                                                i4 = i4;
                                                if (iF2 == i36) {
                                                    i6 = iF2;
                                                    i8 = i35;
                                                    iJ = i37;
                                                    i40 = i20;
                                                    if (i8 == i4) {
                                                    }
                                                    dr60Var = (dr60) obj2;
                                                    dv60VarE = dr60Var.zzb;
                                                    if (dv60VarE == dv60Var) {
                                                        dv60VarE = dv60.e();
                                                        dr60Var.zzb = dv60VarE;
                                                    }
                                                    int iB1111113 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                    yt60Var = this;
                                                    u42Var10 = u42Var;
                                                    i42 = i8 == true ? 1 : 0;
                                                    iF2 = iB1111113;
                                                    i3 = i3;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    i41 = i5;
                                                    bArr6 = bArr;
                                                } else {
                                                    int i10113 = i35;
                                                    yt60Var = this;
                                                    bArr6 = bArr;
                                                    i3 = i3;
                                                    u42Var10 = u42Var;
                                                    i42 = i10113 == true ? 1 : 0;
                                                    obj4 = obj2;
                                                    i39 = i7;
                                                    iJ = i37;
                                                    i41 = i5;
                                                    i40 = i20;
                                                }
                                                break;
                                            }
                                        default:
                                            bArr = bArr;
                                            u42Var = u42Var;
                                            dv60Var = dv60Var2;
                                            i35 = i42 == true ? 1 : 0;
                                            i36 = i21;
                                            i7 = i45;
                                            i37 = iJ;
                                            iF2 = i36;
                                            i4 = i4;
                                            if (iF2 == i36) {
                                                i6 = iF2;
                                                i8 = i35;
                                                iJ = i37;
                                                i40 = i20;
                                                if (i8 == i4) {
                                                }
                                                dr60Var = (dr60) obj2;
                                                dv60VarE = dr60Var.zzb;
                                                if (dv60VarE == dv60Var) {
                                                    dv60VarE = dv60.e();
                                                    dr60Var.zzb = dv60VarE;
                                                }
                                                int iB1111114 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                                                yt60Var = this;
                                                u42Var10 = u42Var;
                                                i42 = i8 == true ? 1 : 0;
                                                iF2 = iB1111114;
                                                i3 = i3;
                                                obj4 = obj2;
                                                i39 = i7;
                                                i41 = i5;
                                                bArr6 = bArr;
                                            } else {
                                                int i10114 = i35;
                                                yt60Var = this;
                                                bArr6 = bArr;
                                                i3 = i3;
                                                u42Var10 = u42Var;
                                                i42 = i10114 == true ? 1 : 0;
                                                obj4 = obj2;
                                                i39 = i7;
                                                iJ = i37;
                                                i41 = i5;
                                                i40 = i20;
                                            }
                                            break;
                                    }
                                } else {
                                    if (z == 2) {
                                        Object objA = yt60Var.A(iJ);
                                        Object object = unsafe10.getObject(obj, j2);
                                        if (!((dt60) object).b) {
                                            dt60 dt60Var2 = dt60.c;
                                            if (dt60Var2.isEmpty()) {
                                                dt60Var = new dt60();
                                            } else {
                                                dt60 dt60Var3 = new dt60(dt60Var2);
                                                dt60Var3.b = true;
                                                dt60Var = dt60Var3;
                                            }
                                            b060.a(dt60Var, object);
                                            unsafe10.putObject(obj, j2, dt60Var);
                                        }
                                        if (objA == null) {
                                            throw new NoSuchMethodError();
                                        }
                                        rbc.f();
                                        return 0;
                                    }
                                    obj2 = obj;
                                    unsafe6 = unsafe10;
                                }
                            }
                        } else if (z == 2) {
                            ks60 ks60VarA2 = (ks60) unsafe10.getObject(obj4, j2);
                            if (!((co60) ks60VarA2).b) {
                                int size2 = ks60VarA2.size();
                                ks60VarA2 = ks60VarA2.a(size2 == 0 ? 10 : size2 << 1);
                                unsafe10.putObject(obj4, j2, ks60VarA2);
                            }
                            i3 = i3;
                            iF2 = jw50.h(yt60Var.z(iJ), i42 == true ? 1 : 0, bArr, i44, i3, ks60VarA2, u42Var);
                            i42 = i42 == true ? 1 : 0;
                            obj4 = obj4;
                            bArr6 = bArr;
                            u42Var10 = u42Var;
                            i40 = i9;
                            i39 = i45;
                        } else {
                            unsafe6 = unsafe10;
                            obj2 = obj4;
                            dv60Var2 = dv60Var6;
                            i42 = i42 == true ? 1 : 0;
                            i5 = i41;
                            i20 = i9;
                            i21 = i44;
                        }
                        iJ = iJ;
                        dv60Var = dv60Var2;
                        i6 = i21;
                        i7 = i45;
                        i40 = i20;
                        unsafe = unsafe6;
                    }
                }
                i8 = i42;
                if (i8 == i4) {
                }
                dr60Var = (dr60) obj2;
                dv60VarE = dr60Var.zzb;
                if (dv60VarE == dv60Var) {
                    dv60VarE = dv60.e();
                    dr60Var.zzb = dv60VarE;
                }
                int iB1111115 = jw50.b(i8, bArr, i6, i3, dv60VarE, u42Var);
                yt60Var = this;
                u42Var10 = u42Var;
                i42 = i8 == true ? 1 : 0;
                iF2 = iB1111115;
                i3 = i3;
                obj4 = obj2;
                i39 = i7;
                i41 = i5;
                bArr6 = bArr;
            } else {
                i4 = i4;
                i5 = i41;
                unsafe = unsafe8;
                iArr = iArr;
            }
        }
        int i112 = i5;
        if (i40 != 1048575) {
            unsafe.putInt(obj4, i40, i112);
        }
        for (int i113 = this.g; i113 < this.h; i113++) {
            int i114 = this.f[i113];
            int i115 = iArr[i114];
            Object objJ = fv60.j(s(i114) & 1048575, obj4);
            if (objJ != null && y(i114) != null) {
                if (A(i114) == null) {
                    throw new NoSuchMethodError();
                }
                rbc.f();
                return 0;
            }
        }
        if (i4 == 0) {
            if (iF2 != i3) {
                throw zzkb.c();
            }
        } else if (iF2 > i3 || i42 != i4) {
            throw zzkb.c();
        }
        return iF2;
    }

    public final Object l(int i2, int i3, Object obj) {
        qu60 qu60VarZ = z(i3);
        if (!u(i2, i3, obj)) {
            return qu60VarZ.b();
        }
        Object object = j.getObject(obj, s(i3) & 1048575);
        if (B(object)) {
            return object;
        }
        dr60 dr60VarB = qu60VarZ.b();
        if (object != null) {
            qu60VarZ.i(dr60VarB, object);
        }
        return dr60VarB;
    }

    public final Object m(int i2, Object obj) {
        qu60 qu60VarZ = z(i2);
        long jS = s(i2) & 1048575;
        if (!v(i2, obj)) {
            return qu60VarZ.b();
        }
        Object object = j.getObject(obj, jS);
        if (B(object)) {
            return object;
        }
        dr60 dr60VarB = qu60VarZ.b();
        if (object != null) {
            qu60VarZ.i(dr60VarB, object);
        }
        return dr60VarB;
    }

    public final void o(int i2, Object obj, Object obj2) {
        if (v(i2, obj2)) {
            long jS = s(i2) & 1048575;
            Unsafe unsafe = j;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                k530.f(coi.g("Source subfield ", this.a[i2], " is present but null: ", String.valueOf(obj2)));
                return;
            }
            qu60 qu60VarZ = z(i2);
            if (!v(i2, obj)) {
                if (B(object)) {
                    dr60 dr60VarB = qu60VarZ.b();
                    qu60VarZ.i(dr60VarB, object);
                    unsafe.putObject(obj, jS, dr60VarB);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                q(i2, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!B(object2)) {
                dr60 dr60VarB2 = qu60VarZ.b();
                qu60VarZ.i(dr60VarB2, object2);
                unsafe.putObject(obj, jS, dr60VarB2);
                object2 = dr60VarB2;
            }
            qu60VarZ.i(object2, object);
        }
    }

    public final boolean p(Object obj, int i2, int i3, int i4, int i5) {
        if (i3 == 1048575) {
            return v(i2, obj);
        }
        return (i4 & i5) != 0;
    }

    public final void q(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = 1048575 & i3;
        if (j2 == 1048575) {
            return;
        }
        fv60.a(obj, j2, (1 << (i3 >>> 20)) | fv60.d(j2, obj));
    }

    public final void r(int i2, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i3 = iArr[i2];
        if (u(i3, i2, obj2)) {
            long jS = s(i2) & 1048575;
            Unsafe unsafe = j;
            Object object = unsafe.getObject(obj2, jS);
            if (object == null) {
                k530.f(coi.g("Source subfield ", iArr[i2], " is present but null: ", String.valueOf(obj2)));
                return;
            }
            qu60 qu60VarZ = z(i2);
            if (!u(i3, i2, obj)) {
                if (B(object)) {
                    dr60 dr60VarB = qu60VarZ.b();
                    qu60VarZ.i(dr60VarB, object);
                    unsafe.putObject(obj, jS, dr60VarB);
                } else {
                    unsafe.putObject(obj, jS, object);
                }
                fv60.a(obj, iArr[i2 + 2] & 1048575, i3);
                return;
            }
            Object object2 = unsafe.getObject(obj, jS);
            if (!B(object2)) {
                dr60 dr60VarB2 = qu60VarZ.b();
                qu60VarZ.i(dr60VarB2, object2);
                unsafe.putObject(obj, jS, dr60VarB2);
                object2 = dr60VarB2;
            }
            qu60VarZ.i(object2, object);
        }
    }

    public final int s(int i2) {
        return this.a[i2 + 1];
    }

    public final boolean u(int i2, int i3, Object obj) {
        return fv60.d((long) (this.a[i3 + 2] & 1048575), obj) == i2;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f7 A[RETURN] */
    public final boolean v(int i2, Object obj) {
        int i3 = this.a[i2 + 2];
        long j2 = i3 & 1048575;
        if (j2 != 1048575) {
            if (((1 << (i3 >>> 20)) & fv60.d(j2, obj)) != 0) {
                return true;
            }
            return false;
        }
        int iS = s(i2);
        long j3 = iS & 1048575;
        switch ((iS & 267386880) >>> 20) {
            case 0:
                if (Double.doubleToRawLongBits(fv60.c.l(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 1:
                if (Float.floatToRawIntBits(fv60.c.r(j3, obj)) != 0) {
                    return true;
                }
                return false;
            case 2:
                if (fv60.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 3:
                if (fv60.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 5:
                if (fv60.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 6:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 7:
                return fv60.c.u(j3, obj);
            case 8:
                Object objJ = fv60.j(j3, obj);
                if (objJ instanceof String) {
                    if (((String) objJ).isEmpty()) {
                        return false;
                    }
                    return true;
                }
                if (!(objJ instanceof yo60)) {
                    qfu.e();
                    return false;
                }
                if (yo60.d.equals(objJ)) {
                    return false;
                }
                return true;
            case 9:
                if (fv60.j(j3, obj) != null) {
                    return true;
                }
                return false;
            case 10:
                if (yo60.d.equals(fv60.j(j3, obj))) {
                    return false;
                }
                return true;
            case 11:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 12:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 13:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 14:
                if (fv60.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 15:
                if (fv60.d(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 16:
                if (fv60.g(j3, obj) != 0) {
                    return true;
                }
                return false;
            case 17:
                if (fv60.j(j3, obj) != null) {
                    return true;
                }
                return false;
            default:
                qfu.e();
                return false;
        }
    }

    public final boolean w(dr60 dr60Var, dr60 dr60Var2, int i2) {
        return v(i2, dr60Var) == v(i2, dr60Var2);
    }

    public final lr60 y(int i2) {
        return (lr60) this.b[((i2 / 3) << 1) + 1];
    }

    public final qu60 z(int i2) {
        int i3 = (i2 / 3) << 1;
        Object[] objArr = this.b;
        qu60 qu60Var = (qu60) objArr[i3];
        if (qu60Var != null) {
            return qu60Var;
        }
        qu60 qu60VarA = lu60.c.a((Class) objArr[i3 + 1]);
        objArr[i3] = qu60VarA;
        return qu60VarA;
    }
}
