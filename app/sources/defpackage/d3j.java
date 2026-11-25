package defpackage;

import android.content.Context;
import android.net.Uri;
import android.opengl.Matrix;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.db.database.user.UserDatabase;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.security.MessageDigest;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d3j {
    public static final /* synthetic */ int a = 0;

    public static final p3 A(fgh fghVar, fgh fghVar2, boolean z) {
        vmh vmhVarA;
        fghVar.getClass();
        fghVar2.getClass();
        if (!e4y.a) {
            p3 p3Var = (p3) fghVar;
            p3 p3Var2 = (p3) fghVar2;
            return p3Var.equals(p3Var2) ? p3Var : new yad(p3Var, p3Var2, z, null);
        }
        vmh vmhVar = ((b69) fghVar).c;
        vmhVar.getClass();
        vcw vcwVar = (vcw) vmhVar;
        vmh vmhVar2 = ((b69) fghVar2).c;
        vmhVar2.getClass();
        vcw vcwVar2 = (vcw) vmhVar2;
        if (z) {
            vmhVarA = new rzr(vcwVar, vcwVar2);
            xmh.a.b(vcwVar, vcwVar2);
        } else {
            vmhVarA = isg.A(vcwVar, vcwVar2);
        }
        return new b69(vmhVarA, null);
    }

    public static duq B(String str, huq huqVar) {
        str.getClass();
        ArrayList<euq> arrayList = new ArrayList();
        int length = str.length();
        long[] jArr = new long[2];
        int i = 0;
        long j = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            long j2 = 0;
            int i4 = 0;
            while (true) {
                i++;
                long jCharAt = str.charAt(i) - '?';
                j2 |= (jCharAt & 31) << i4;
                i4 += 5;
                if (jCharAt < 32) {
                    break;
                }
                i = i;
            }
            j++;
            long j3 = ((1 & j2) != 0 ? ~(j2 >> 1) : j2 >> 1) + jArr[i2];
            jArr[i2] = j3;
            arrayList.add(new euq(j3 / huqVar.b()[i2].doubleValue(), i3, i2));
            if (j < 2 || j % 2 != 0) {
                i2++;
            } else {
                i3++;
                i2 = 0;
            }
        }
        duq duqVar = new duq((arrayList.size() + 1) / 2, huqVar);
        for (euq euqVar : arrayList) {
            int i5 = euqVar.a;
            int i6 = euqVar.b;
            double d = euqVar.c;
            if (i5 + 1 > duqVar.b) {
                k530.d(fbu.f(i5, "Invalid row number:"));
                return null;
            }
            if (i6 + 1 > 2) {
                k530.d(fbu.f(i6, "Invalid col number:"));
                return null;
            }
            duqVar.a[i5][i6] = d;
        }
        return duqVar;
    }

    /* JADX WARN: Code duplicated, block: B:161:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0135  */
    /* JADX WARN: Code duplicated, block: B:32:0x0143 A[LOOP:2: B:28:0x0133->B:32:0x0143, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x03e1 -> B:139:0x03f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object C(defpackage.swx r36, defpackage.sm3 r37, defpackage.mo00 r38, defpackage.ke20 r39, defpackage.x23 r40) {
        /*
            Method dump skipped, instruction units count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d3j.C(swx, sm3, mo00, ke20, x23):java.lang.Object");
    }

    public static InvocationHandler D() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, WebView.getWebViewClassLoader()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static final dfh E(Collection collection, Method method) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            aeh aehVar = (aeh) it.next();
            if (aehVar instanceof dfh) {
                dfh dfhVar = (dfh) aehVar;
                if (Intrinsics.f(dfhVar.getName(), method.getName()) && Intrinsics.f(L(dfhVar), method)) {
                    return dfhVar;
                }
            }
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            aeh aehVar2 = (aeh) it2.next();
            if (aehVar2 instanceof dfh) {
                dfh dfhVar2 = (dfh) aehVar2;
                if (!Intrinsics.f(dfhVar2.getName(), method.getName()) && Intrinsics.f(L(dfhVar2), method)) {
                    return dfhVar2;
                }
            }
        }
        return null;
    }

    public static final String F(Double d) {
        double dDoubleValue = d.doubleValue();
        if (Math.abs(dDoubleValue) >= 100.0d) {
            return String.valueOf(b3j.H(dDoubleValue, 1));
        }
        if (Math.abs(dDoubleValue) >= 1.0d) {
            return String.valueOf(b3j.H(dDoubleValue, 2));
        }
        if (dDoubleValue == -0.0d) {
            return "0.00";
        }
        return Math.abs(dDoubleValue) >= 0.0d ? String.valueOf(b3j.H(dDoubleValue, 3)) : String.valueOf(b3j.H(dDoubleValue, 2));
    }

    public static String G(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            sb.append(String.format(Locale.US, "%02x", Arrays.copyOf(new Object[]{Integer.valueOf(b & 255)}, 1)));
        }
        String string = sb.toString();
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = string.toUpperCase(locale);
        upperCase.getClass();
        return upperCase;
    }

    public static UserDatabase H(Context context, g0r g0rVar, ofy ofyVar) {
        int i;
        g0rVar.getClass();
        ofyVar.getClass();
        if (UserDatabase.l == null) {
            synchronized (tos.a.b(UserDatabase.class)) {
                try {
                    if (UserDatabase.l == null) {
                        hvp hvpVar = new hvp("UserDatabase", "Creating instance");
                        byte b = 1;
                        IntRange intRange = new IntRange(1, 39, 1);
                        byte b2 = 10;
                        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
                        Iterator it = intRange.iterator();
                        while (true) {
                            i = 40;
                            if (!((oug) it).d) {
                                break;
                            }
                            arrayList.add(new ht10(((hug) it).nextInt(), 40, ofyVar));
                        }
                        hvpVar.e("Migrations constructed");
                        File databasePath = context.getDatabasePath("qazaqtour");
                        byte b3 = 0;
                        if (!databasePath.exists()) {
                            hvpVar.e("Collections.emptyMap()DB does not exist, copying template to " + databasePath);
                            try {
                                InputStream inputStreamOpen = context.getAssets().open(String.format("databases/qazaqtour", Arrays.copyOf(new Object[0], 0)));
                                inputStreamOpen.getClass();
                                FileOutputStream fileOutputStream = new FileOutputStream(databasePath);
                                a930.x(inputStreamOpen, fileOutputStream);
                                fileOutputStream.close();
                                fileOutputStream.flush();
                            } catch (Throwable th) {
                                tfj.k(ofyVar.a(), "UserDatabase", "Error copying template DB", th, null, null, 24);
                            }
                            hvpVar.e("Template copy complete");
                        }
                        yut yutVarB = bb20.B(context, UserDatabase.class, "qazaqtour");
                        avt avtVar = avt.WRITE_AHEAD_LOGGING;
                        avtVar.getClass();
                        yutVarB.j = avtVar;
                        yutVarB.d.add(new jd8(ofyVar, (byte) 1));
                        ht10[] ht10VarArr = (ht10[]) arrayList.toArray(new ht10[0]);
                        yutVarB.a((r3l[]) Arrays.copyOf(ht10VarArr, ht10VarArr.length));
                        yutVarB.a(new xt(i, 41, ofyVar, (byte) 15));
                        yutVarB.a(new ht10(41, 42, ofyVar));
                        int i2 = 43;
                        yutVarB.a(new xt(42, i2, ofyVar, (byte) 7));
                        yutVarB.a(new xt(i2, 44, ofyVar, (byte) 17));
                        yutVarB.a(new ht10(44, 45, ofyVar));
                        yutVarB.a(new ht10(45, 46, ofyVar));
                        yutVarB.a(new xt(46, 47, ofyVar, (byte) 14));
                        yutVarB.a(new ht10(47, 48, ofyVar));
                        yutVarB.a(new xt(48, 49, ofyVar, b2));
                        yutVarB.a(new ht10(49, 50, ofyVar));
                        yutVarB.a(new ht10(50, 51, ofyVar));
                        yutVarB.a(new ht10(51, 52, ofyVar));
                        yutVarB.a(new ht10(52, 53, ofyVar));
                        yutVarB.a(new ht10(53, 54, ofyVar));
                        yutVarB.a(new jt10(54, 55, ofyVar));
                        yutVarB.a(new ht10(55, 56, ofyVar));
                        yutVarB.a(new it10(56, 57, ofyVar));
                        yutVarB.a(new ht10(57, 58, ofyVar));
                        yutVarB.a(new ht10(58, 59, ofyVar));
                        yutVarB.a(new ht10(59, 60, ofyVar));
                        yutVarB.a(new ht10(60, 61, ofyVar));
                        yutVarB.a(new xt(61, 62, ofyVar, (byte) 16));
                        yutVarB.a(new ht10(62, 63, ofyVar));
                        yutVarB.a(new xt(63, 64, ofyVar, (byte) 6));
                        yutVarB.a(new ht10(64, 65, ofyVar));
                        yutVarB.a(new ht10(65, 66, ofyVar));
                        yutVarB.a(new ht10(66, 67, ofyVar));
                        yutVarB.a(new ht10(67, 68, ofyVar));
                        yutVarB.a(new ht10(68, 69, ofyVar));
                        yutVarB.a(new ht10(69, 70, ofyVar));
                        yutVarB.a(new ht10(70, 71, ofyVar));
                        yutVarB.a(new ht10(71, 72, ofyVar));
                        yutVarB.a(new ht10(72, 73, ofyVar));
                        int i3 = 74;
                        yutVarB.a(new xt(73, i3, ofyVar, HttpConstants.CR));
                        yutVarB.a(new nr6(i3, 75, b3));
                        yutVarB.a(new ht10(75, 76, ofyVar));
                        int i4 = 77;
                        yutVarB.a(new xt(76, i4, ofyVar, (byte) 12));
                        yutVarB.a(new xt(i4, 78, ofyVar, (byte) 11));
                        yutVarB.a(new ns(ofyVar));
                        yutVarB.a(new xis(ofyVar));
                        byte b4 = 2;
                        yutVarB.a(new os(ofyVar, (byte) 2));
                        yutVarB.a(new os(ofyVar, (byte) 3));
                        yutVarB.a(new os(ofyVar, (byte) 7));
                        yutVarB.a(new os(ofyVar, (byte) 9));
                        int i5 = 85;
                        yutVarB.a(new nr6(84, i5, b));
                        yutVarB.a(new nr6(i5, 86, b4));
                        yutVarB.a(new os(ofyVar, (byte) 10));
                        yutVarB.a(new os(ofyVar, (byte) 12));
                        int i6 = 89;
                        yutVarB.a(new xt(88, i6, ofyVar, (byte) 8));
                        yutVarB.a(new xt(i6, 90, ofyVar, (byte) 9));
                        yutVarB.a(new os(ofyVar, (byte) 11));
                        yutVarB.a(new os(ofyVar, (byte) 6));
                        yutVarB.a(new ht10(92, 93, ofyVar));
                        yutVarB.a(new os(ofyVar, (byte) 0));
                        yutVarB.a(new os(ofyVar, (byte) 8));
                        yutVarB.a(new os(ofyVar, (byte) 4));
                        yutVarB.a(new os(ofyVar, (byte) 5));
                        int i7 = 98;
                        yutVarB.a(new xt(97, i7, ofyVar, (byte) 4));
                        yutVarB.a(new xt(i7, 99, ofyVar, b));
                        yutVarB.a(new jb8((byte) 28));
                        int i8 = 101;
                        yutVarB.a(new xt(100, i8, ofyVar, (byte) 5));
                        yutVarB.a(new xt(i8, 102, ofyVar, b3));
                        yutVarB.a(new os(ofyVar, (byte) 1));
                        yutVarB.a(new xt(103, SyslogConstants.LOG_AUDIT, ofyVar, (byte) 3));
                        yutVarB.a(new ht10(SyslogConstants.LOG_AUDIT, 105, ofyVar));
                        yutVarB.a(new xt(105, 106, ofyVar, b4));
                        yutVarB.a(new ht10(106, 107, ofyVar));
                        UserDatabase.l = (UserDatabase) yutVarB.b();
                        hvpVar.b("DB Instance available");
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return UserDatabase.l;
    }

    public static String I() {
        return v7v.a;
    }

    public static final Constructor J(dfh dfhVar) {
        yw3 yw3VarV;
        dfhVar.getClass();
        dos dosVarA = xa20.a(dfhVar);
        Member memberB = (dosVarA == null || (yw3VarV = dosVarA.v()) == null) ? null : yw3VarV.b();
        if (memberB instanceof Constructor) {
            return (Constructor) memberB;
        }
        return null;
    }

    public static final Field K(dgh dghVar) {
        dghVar.getClass();
        ios iosVarC = xa20.c(dghVar);
        if (iosVarC != null) {
            return iosVarC.w();
        }
        return null;
    }

    public static final Method L(dfh dfhVar) {
        yw3 yw3VarV;
        dfhVar.getClass();
        dos dosVarA = xa20.a(dfhVar);
        f6h f6hVar = dosVarA instanceof f6h ? (f6h) dosVarA : null;
        if (f6hVar != null) {
            return f6hVar.J();
        }
        Member memberB = (dosVarA == null || (yw3VarV = dosVarA.v()) == null) ? null : yw3VarV.b();
        if (memberB instanceof Method) {
            return (Method) memberB;
        }
        return null;
    }

    public static final Type M(fgh fghVar) {
        fghVar.getClass();
        return p510.T(fghVar);
    }

    public static final dfh N(Method method) throws InvocationTargetException {
        tfh tfhVar;
        Object next;
        dfh dfhVarE;
        if (Modifier.isStatic(method.getModifiers())) {
            Class<?> declaringClass = method.getDeclaringClass();
            declaringClass.getClass();
            jos josVarF = cn3.F(declaringClass);
            Method declaredMethod = null;
            blh blhVar = josVarF != null ? (blh) josVarF.b.d : null;
            int i = blhVar == null ? -1 : cos.a[blhVar.ordinal()];
            if (i == 1 || i == 2 || i == 3) {
                Class<?> declaringClass2 = method.getDeclaringClass();
                declaringClass2.getClass();
                tfhVar = new tfh(declaringClass2);
            } else {
                tfhVar = null;
            }
            if (tfhVar != null) {
                mos mosVar = ((sfh) tfhVar.d.getValue()).g;
                dgh dghVar = sfh.h[2];
                Object objInvoke = mosVar.invoke();
                objInvoke.getClass();
                return E((Collection) objInvoke, method);
            }
            Class<?> declaringClass3 = method.getDeclaringClass();
            declaringClass3.getClass();
            Iterator it = tos.a.b(declaringClass3).e().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((ceh) next).l());
            ceh cehVar = (ceh) next;
            if (cehVar != null) {
                Class clsE = vbh.E(cehVar);
                String name = method.getName();
                name.getClass();
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class[] clsArr = (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length);
                evd evdVar = xa20.a;
                try {
                    declaredMethod = clsE.getDeclaredMethod(name, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                } catch (NoSuchMethodException unused) {
                }
                if (declaredMethod != null && (dfhVarE = E(cvt.v(cehVar), declaredMethod)) != null) {
                    return dfhVarE;
                }
            }
        }
        Class<?> declaringClass4 = method.getDeclaringClass();
        declaringClass4.getClass();
        return E(cvt.v(tos.a.b(declaringClass4)), method);
    }

    public static int O(kbo kboVar, ibo iboVar, String str, lsv lsvVar, int i) {
        int iIntValue;
        if ((i & 2) != 0) {
            str = null;
        }
        Function0 c3nVar = lsvVar;
        if ((i & 4) != 0) {
            c3nVar = new c3n((byte) 19);
        }
        kboVar.getClass();
        iboVar.getClass();
        synchronized (kboVar.b) {
            if (jbo.a[iboVar.ordinal()] == 1) {
                iboVar = ibo.SESSION;
            }
            ibo iboVar2 = iboVar;
            String str2 = null;
            String scopeKey = iboVar2.getScopeKey();
            int i2 = -1;
            if (scopeKey != null && str == null) {
                return -1;
            }
            if (scopeKey != null) {
                try {
                    if (!Intrinsics.f(((t4w) kboVar.a).e(scopeKey), str)) {
                        str2 = str;
                    }
                } catch (Throwable unused) {
                }
            }
            if (str2 == null) {
                Integer numD = ((t4w) kboVar.a).d(iboVar2.getKey());
                iIntValue = numD != null ? numD.intValue() + 1 : ((Number) c3nVar.invoke()).intValue();
            } else {
                iIntValue = ((Number) c3nVar.invoke()).intValue();
            }
            int i3 = iIntValue;
            ((t4w) kboVar.a).b(new ur((Object) scopeKey, (Object) str2, (Object) iboVar2, i3, (byte) 4));
            i2 = i3;
            return i2;
        }
    }

    public static final long P(long j, float f) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : vz4.c(j, vz4.d(j) * f);
    }

    public static void Q(float f, float[] fArr) {
        Matrix.translateM(fArr, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(fArr, 0, f, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.5f, -0.5f, 0.0f);
    }

    public static void R(float[] fArr) {
        Matrix.translateM(fArr, 0, 0.0f, 0.5f, 0.0f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        Matrix.translateM(fArr, 0, -0.0f, -0.5f, 0.0f);
    }

    public static final pal S(nal nalVar) {
        ybx ybxVar;
        nalVar.getClass();
        YearMonth yearMonth = nalVar.a;
        njj njjVar = new njj(-3L, 3L);
        ArrayList arrayList = new ArrayList(jz4.q(10, njjVar));
        Iterator it = njjVar.iterator();
        while (((ljj) it).c) {
            YearMonth yearMonthPlusMonths = yearMonth.plusMonths(((yij) it).nextLong());
            yearMonthPlusMonths.getClass();
            if (yearMonthPlusMonths.compareTo(yearMonth) < 0) {
                ybxVar = ybx.Past;
            } else {
                ybxVar = yearMonthPlusMonths.equals(yearMonth) ? ybx.Present : ybx.Future;
            }
            String displayName = yearMonthPlusMonths.getMonth().getDisplayName(TextStyle.SHORT, Locale.getDefault());
            displayName.getClass();
            arrayList.add(new oup(ybxVar, new apy(displayName), nalVar.c.contains(yearMonthPlusMonths), yearMonthPlusMonths.equals(yearMonth)));
        }
        return new pal(nalVar.b, arrayList);
    }

    public static final tfg T(le00 le00Var, Context context, k6q k6qVar, g800 g800Var) {
        List list = le00Var.b;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            o8z o8zVar = null;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            q9q q9qVar = (q9q) obj;
            int iA = g800Var.a(i);
            Integer numValueOf = Integer.valueOf(iA);
            if (iA < 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                q9qVar.getClass();
                o8zVar = new o8z(o2o.F(q9qVar.d, context, k6qVar), (float) q9qVar.a, iIntValue);
            }
            if (o8zVar != null) {
                arrayList.add(o8zVar);
            }
            i = i2;
        }
        return isg.c0(arrayList);
    }

    public static String U(float f) {
        return u.i("Pixel(value=", f, ")");
    }

    public static hys V(AbstractSafeParcelable abstractSafeParcelable) {
        return new hys(abstractSafeParcelable.getClass().getSimpleName());
    }

    public static final void a(tfg tfgVar, cku ckuVar, e1i e1iVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1877851362);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ckuVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(e1iVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.D;
            cso csoVar = new cso(f, f2, f, f2);
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new lgt(tfgVar, ckuVar, (byte) 22);
                wceVar.R0(objO0);
            }
            p45.d(null, e1iVar, csoVar, null, null, null, false, null, (Function1) objO0, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT, 505);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) tfgVar, (Object) ckuVar, (Object) e1iVar, i, (byte) 6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(final guj gujVar, final int i, final boolean z, final boolean z2, vh7 vh7Var, final adv advVar, final tcv tcvVar, final Function0 function0, Function0 function1, final Function0 function2, final Function0 function3, Function0 function4, final Function0 function5, final Function0 function6, final Function1 function7, final Function0 function8, final boolean z3, xq1 xq1Var, rk5 rk5Var, final int i2) {
        final Function0 function9;
        wce wceVar;
        ?? r7;
        wce wceVar2;
        final vh7 vh7Var2 = vh7Var;
        final Function0 function10 = function4;
        xq1 xq1Var2 = xq1Var;
        gujVar.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(2006274829);
        int i3 = i2 | (wceVar3.h(gujVar) ? 4 : 2) | (wceVar3.f(i) ? 32 : 16) | (wceVar3.i(z) ? 256 : 128) | (wceVar3.i(z2) ? 2048 : 1024) | (wceVar3.h(vh7Var2) ? 16384 : 8192);
        boolean zH = wceVar3.h(advVar);
        int i4 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        int i5 = i3 | (zH ? 131072 : 65536) | (wceVar3.h(tcvVar) ? 1048576 : 524288) | (wceVar3.j(function0) ? 8388608 : 4194304) | (wceVar3.j(function1) ? 67108864 : 33554432) | (wceVar3.j(function2) ? 536870912 : 268435456);
        int i6 = (wceVar3.j(function3) ? 4 : 2) | (wceVar3.j(function10) ? 32 : 16) | (wceVar3.j(function5) ? 256 : 128) | (wceVar3.j(function6) ? 2048 : 1024) | (wceVar3.j(function7) ? 16384 : 8192);
        if (wceVar3.j(function8)) {
            i4 = 131072;
        }
        int i7 = i6 | i4 | (wceVar3.i(z3) ? 1048576 : 524288) | (wceVar3.h(xq1Var2) ? 8388608 : 4194304);
        if (wceVar3.t0(i5 & 1, ((i5 & 306783379) == 306783378 && (i7 & 4793491) == 4793490) ? false : true)) {
            wceVar3.y0();
            if ((i2 & 1) != 0 && !wceVar3.R()) {
                wceVar3.w0();
            }
            wceVar3.x();
            View view = (View) wceVar3.n(AndroidCompositionLocals_androidKt.f);
            l7l l7lVar = l7l.b;
            o7l o7lVarF0 = ut3.F0(ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, cn1.b0(wceVar3, dpy.c(view)), 0.0f, 0.0f, 13), 16.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar3.T);
            q2q q2qVarP = wceVar3.p();
            o7l o7lVarF = e78.F(wceVar3, o7lVarF0);
            jk5.j0.getClass();
            Function0 function11 = ik5.b;
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function11);
            } else {
                wceVar3.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar3, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar3, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar3, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar3, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar3, o7lVarF, wa1Var4);
            vlf vlfVar = vlf.j;
            String strD0 = uq50.d0(wceVar3, R.string.accessibility_custom_routes_close_button_onclicklabel);
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.MEDIUM;
            String strD1 = uq50.d0(wceVar3, R.string.accessibility_custom_routes_close_button_content_description);
            y7g y7gVar = y7g.b;
            int i8 = i5 << 3;
            vlfVar.x(bx8Var, strD1, strD0, o7lVarA, false, a8gVar, null, y7gVar, function0, wceVar3, (i8 & 234881024) | 12779520, 80);
            j740.g(advVar.c, fk3Var.a(l7lVar, jy9.d), bpa.f(null, 3), bpa.g(null, 3), null, szr.K(639529711, wceVar3, new kzh((Object) advVar, (Object) tcvVar, (Object) function7, (Object) function8, (byte) 18)), wceVar3, 200064, 16);
            o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.e);
            x05 x05VarA = v05.a(new j42(y29.D, true, new b31((byte) 25)), jy9.q, wceVar3, 48);
            int iHashCode2 = Long.hashCode(wceVar3.T);
            q2q q2qVarP2 = wceVar3.p();
            o7l o7lVarF2 = e78.F(wceVar3, o7lVarA2);
            wceVar3.J0();
            if (wceVar3.S) {
                wceVar3.o(function11);
            } else {
                wceVar3.U0();
            }
            h7z.f(wceVar3, x05VarA, wa1Var);
            h7z.f(wceVar3, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar3, wa1Var3, wceVar3, qa0Var);
            h7z.f(wceVar3, o7lVarF2, wa1Var4);
            if (z3) {
                wceVar3.F0(816196996);
                float f = xbg.a;
                gsv.k.u(function6, null, i, null, wceVar3, ((i7 >> 9) & 14) | (i8 & 896), 10);
                vlfVar.x(ex8.s, uq50.d0(wceVar3, R.string.accessibility_custom_routes_search_button_content_description), uq50.d0(wceVar3, R.string.accessibility_custom_routes_search_button_onclicklabel), null, false, null, null, y7gVar, function5, wceVar3, ((i7 << 18) & 234881024) | 12582912, SyslogConstants.LOG_CLOCK);
                wce wceVar4 = wceVar3;
                r7 = 0;
                wceVar4.w(false);
                wceVar2 = wceVar4;
            } else {
                r7 = 0;
                wceVar3.F0(816837828);
                e0t.k.L(function6, function5, null, i, null, wceVar3, ((i7 >> 9) & 14) | 196608 | ((i7 >> 3) & SyslogConstants.LOG_ALERT) | ((i5 << 6) & 7168));
                wce wceVar5 = wceVar3;
                wceVar5.w(false);
                wceVar2 = wceVar5;
            }
            if (xq1Var == null) {
                wceVar2.F0(817100273);
                wceVar2.w(r7);
                xq1Var2 = xq1Var;
            } else {
                wceVar2.F0(817100274);
                xq1Var2 = xq1Var;
                wq60.b(xq1Var2, null, wceVar2, r7);
                Unit unit = Unit.a;
                wceVar2.w(r7);
            }
            wce wceVar6 = wceVar2;
            e0t.j.K(iz4.j(new f8g(gx8.u, uq50.d0(wceVar2, R.string.accessibility_custom_routes_undo_button_content_description), uq50.d0(wceVar2, R.string.accessibility_custom_routes_undo_button_onclicklabel), function2, z, null, 96), new f8g(ex8.r, uq50.d0(wceVar2, R.string.accessibility_custom_routes_redo_button_content_description), uq50.d0(wceVar2, R.string.accessibility_custom_routes_redo_button_onclicklabel), function3, z2, null, 96)), null, g8g.Vertical, null, true, wceVar6, 24960, 10);
            vh7Var2 = vh7Var;
            function10 = function4;
            fti.t(vh7Var2, null, function10, wceVar6, ((i5 >> 12) & 14) | ((i7 << 3) & 896));
            function9 = function1;
            j740.b(y05.a, gujVar.d, null, bpa.f(null, 3), bpa.g(null, 3), null, szr.K(-1243105607, wceVar6, new wji(function9, gujVar, (byte) 1)), wceVar6, 1600518, 18);
            wce wceVar7 = wceVar6;
            wceVar7.w(true);
            wceVar7.w(true);
            wceVar = wceVar7;
        } else {
            function9 = function1;
            wce wceVar8 = wceVar3;
            wceVar8.w0();
            wceVar = wceVar8;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final xq1 xq1Var3 = xq1Var2;
            f6sVarE.d = new Function2(i, z, z2, vh7Var2, advVar, tcvVar, function0, function9, function2, function3, function10, function5, function6, function7, function8, z3, xq1Var3, i2) { // from class: duj
                public final /* synthetic */ int c;
                public final /* synthetic */ boolean d;
                public final /* synthetic */ boolean e;
                public final /* synthetic */ vh7 f;
                public final /* synthetic */ adv g;
                public final /* synthetic */ tcv h;
                public final /* synthetic */ Function0 i;
                public final /* synthetic */ Function0 j;
                public final /* synthetic */ Function0 k;
                public final /* synthetic */ Function0 l;
                public final /* synthetic */ Function0 m;
                public final /* synthetic */ Function0 n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ Function1 p;
                public final /* synthetic */ Function0 q;
                public final /* synthetic */ boolean r;
                public final /* synthetic */ xq1 s;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    d3j.b(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static final void c(gh5 gh5Var, o7l o7lVar, r7w r7wVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(695412918);
        int i2 = i | 3456;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            r7wVar = r7w.Rounded;
            wceVar.F0(-1875733628);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new voh(gh5Var, r7wVar);
                wceVar.R0(objO0);
            }
            jq6.k(null, (Function2) objO0, wceVar, 0, 1);
            wceVar.w(false);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        r7w r7wVar2 = r7wVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) gh5Var, (Object) o7lVar2, (Object) r7wVar2, i, (byte) 1);
        }
    }

    public static final void d(bs bsVar, h7f h7fVar, Function0 function0, Function1 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2031752120);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(bsVar) : wceVar.j(bsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(h7fVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function2) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(h7fVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (h7fVar != null) {
                uhlVar.setValue(h7fVar);
            }
            bsVar.d(null, null, null, null, szr.K(-873425206, wceVar, new kfm(uhlVar, function0, function1, function2)), wceVar, 24576 | ((i2 << 15) & 458752), 15);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) bsVar, (Object) h7fVar, (Object) function0, (Object) function1, (Object) function2, i, (byte) 28);
        }
    }

    public static final void e(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1330636950);
        if (wceVar.t0(i & 1, i != 0)) {
            jy9 jy9Var = al6.f;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
            x05 x05VarA = v05.a(jy9Var, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            elv elvVar = elv.i;
            mx8 mx8Var = mx8.a;
            elvVar.D(ax8.r, null, ut3.J0(l7lVar, 0.0f, y29.J, 0.0f, y29.H, 5), n8g.Medium, null, wceVar, 3120, 16);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.park_details_null_state_title), null, new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
            vlfVar.C(new bpy(R.string.park_details_null_state_title_null_state_description), tiy.Size200, ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1000);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 18);
        }
    }

    public static final void f(e1i e1iVar, y8p y8pVar, p7p p7pVar, ahz ahzVar, Function1 function1, int i, rk5 rk5Var, int i2) {
        int i3;
        y8p y8pVar2;
        p7p p7pVar2;
        Function1 function2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1763748398);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(e1iVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            y8pVar2 = y8pVar;
            i3 |= wceVar2.h(y8pVar2) ? 32 : 16;
        } else {
            y8pVar2 = y8pVar;
        }
        if ((i2 & 384) == 0) {
            p7pVar2 = p7pVar;
            i3 |= wceVar2.h(p7pVar2) ? 256 : 128;
        } else {
            p7pVar2 = p7pVar;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar2.h(ahzVar) : wceVar2.j(ahzVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            function2 = function1;
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        } else {
            function2 = function1;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.f(i) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3;
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            o7l o7lVarC = phw.c(l7l.b, 1.0f);
            float fB0 = cn1.b0(wceVar2, i);
            WeakHashMap weakHashMap = p530.x;
            cso csoVarN = ut3.N(0.0f, fB0, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 5);
            boolean z = ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((57344 & i4) == 16384) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048 || ((i4 & 4096) != 0 && wceVar2.j(ahzVar)));
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                wbl wblVar = new wbl(y8pVar2, function2, p7pVar2, ahzVar, (byte) 6);
                wceVar2.R0(wblVar);
                objO0 = wblVar;
            }
            wceVar = wceVar2;
            p45.d(o7lVarC, e1iVar, csoVarN, null, null, null, false, null, (Function1) objO0, wceVar, ((i4 << 3) & SyslogConstants.LOG_ALERT) | 6, 504);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yl(e1iVar, y8pVar, p7pVar, ahzVar, function1, i, i2);
        }
    }

    public static final void g(y8p y8pVar, p7p p7pVar, ahz ahzVar, rk5 rk5Var, int i) {
        y8p y8pVar2;
        p7p p7pVar2;
        wce wceVar;
        pk5 pk5Var;
        int i2;
        Object objB;
        y8pVar.getClass();
        p7pVar.getClass();
        ahzVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(847355431);
        int i3 = i | (wceVar2.h(y8pVar) ? 4 : 2) | (wceVar2.h(p7pVar) ? 32 : 16) | (wceVar2.h(ahzVar) ? 256 : 128);
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = i4 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                f5p f5pVar = new f5p(0, p7pVar, p7p.class, "onBackClick", "onBackClick()V", 0, (byte) 2);
                wceVar2.R0(f5pVar);
                objO0 = f5pVar;
            } else {
                pk5Var = pk5Var2;
            }
            yg8.b(0, 1, wceVar2, (Function0) ((dfh) objO0), false);
            l7l l7lVar = l7l.b;
            o7l o7lVarY = o41.Y(phw.d(l7lVar, 1.0f));
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarY, py8.d.d(wceVar2), bb20.k);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = pqw.b(new sd1(e1iVarA, HttpConstants.CR));
                wceVar2.R0(objO1);
            }
            w5x w5xVar = (w5x) objO1;
            w5x w5xVarO = ghj.O(e1iVarA, wceVar2, 0);
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = b.b(0);
                wceVar2.R0(objO2);
            }
            hqw hqwVar = (hqw) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = b.b(0);
                wceVar2.R0(objO3);
            }
            hqw hqwVar2 = (hqw) objO3;
            boolean zF = wceVar2.f(y8pVar.f.b.size());
            Object objO4 = wceVar2.o0();
            if (zF || objO4 == pk5Var) {
                i2 = i4;
                objB = pqw.b(new f32(y8pVar, hqwVar2, hqwVar, w5xVarO, (byte) 19));
                wceVar2.R0(objB);
            } else {
                i2 = i4;
                objB = objO4;
            }
            w5x w5xVar2 = (w5x) objB;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                objO5 = new g32(hqwVar2, (byte) 25);
                wceVar2.R0(objO5);
            }
            int i5 = i3 << 3;
            f(e1iVarA, y8pVar, p7pVar, ahzVar, (Function1) objO5, hqwVar.g(), wceVar2, (i5 & 7168) | (i5 & SyslogConstants.LOG_ALERT) | 24576 | (i5 & 896));
            y8pVar2 = y8pVar;
            lpu lpuVar = y8pVar2.e;
            float fFloatValue = ((Number) w5xVar2.getValue()).floatValue();
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = new g32(hqwVar, (byte) 26);
                wceVar2.R0(objO6);
            }
            int i6 = i2;
            r9j.s(lpuVar, p7pVar, fFloatValue, (Function1) objO6, null, null, wceVar2, i2 | 3072, 48);
            if (y8pVar2.i) {
                wceVar2.F0(-1739659236);
                boolean z2 = !((Boolean) w5xVar.getValue()).booleanValue();
                boolean z3 = i6 == 32;
                Object objO7 = wceVar2.o0();
                if (z3 || objO7 == pk5Var) {
                    f5p f5pVar2 = new f5p(0, p7pVar, p7p.class, "onMapCtaClick", "onMapCtaClick()V", 0, (byte) 3);
                    p7pVar2 = p7pVar;
                    wceVar2.R0(f5pVar2);
                    objO7 = f5pVar2;
                } else {
                    p7pVar2 = p7pVar;
                }
                zfx.b.getClass();
                float f = y29.H;
                o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                WeakHashMap weakHashMap = p530.x;
                sao.n(z2, (Function0) ((dfh) objO7), f, ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar2).g, wceVar2).a(), 7), wceVar2, 6, 0);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                p7pVar2 = p7pVar;
                wceVar = wceVar2;
                wceVar.F0(-1739254655);
                wceVar.w(false);
            }
            h(y8pVar2.h, p7pVar2, wceVar, i6);
            wceVar.w(true);
        } else {
            y8pVar2 = y8pVar;
            p7pVar2 = p7pVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k8p(y8pVar2, p7pVar2, ahzVar, i, (byte) 0);
        }
    }

    public static final void h(v7p v7pVar, p7p p7pVar, rk5 rk5Var, int i) {
        p7p p7pVar2;
        wce wceVar;
        pk5 pk5Var;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1751049651);
        int i2 = (wceVar2.h(v7pVar) ? 4 : 2) | i | (wceVar2.h(p7pVar) ? 32 : 16);
        if (!wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            p7pVar2 = p7pVar;
            wceVar = wceVar2;
            wceVar.w0();
        } else if (v7pVar instanceof t7p) {
            wceVar2.F0(868470673);
            wceVar2.w(false);
            p7pVar2 = p7pVar;
            wceVar = wceVar2;
        } else {
            if (!(v7pVar instanceof u7p)) {
                throw yjx.p(wceVar2, 868469461, false);
            }
            wceVar2.F0(1152854080);
            elv elvVar = elv.n;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            boolean z = i3 == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                f5p f5pVar = new f5p(0, p7pVar, p7p.class, "onRemoveDownloadDialogConfirm", "onRemoveDownloadDialogConfirm()V", 0, (byte) 4);
                wceVar2.R0(f5pVar);
                objO0 = f5pVar;
            } else {
                pk5Var = pk5Var2;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean z2 = i3 == 32;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                f5p f5pVar2 = new f5p(0, p7pVar, p7p.class, "onRemoveDownloadDialogDismiss", "onRemoveDownloadDialogDismiss()V", 0, (byte) 5);
                wceVar2.R0(f5pVar2);
                objO1 = f5pVar2;
            }
            Function0 function1 = (Function0) ((dfh) objO1);
            boolean z3 = i3 == 32;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                f5p f5pVar3 = new f5p(0, p7pVar, p7p.class, "onRemoveDownloadDialogDismiss", "onRemoveDownloadDialogDismiss()V", 0, (byte) 6);
                p7pVar2 = p7pVar;
                wceVar2.R0(f5pVar3);
                objO2 = f5pVar3;
            } else {
                p7pVar2 = p7pVar;
            }
            wceVar = wceVar2;
            elvVar.F(function0, function1, (Function0) ((dfh) objO2), ((u7p) v7pVar).a, wceVar, 24576);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(v7pVar, p7pVar2, i, (byte) 3);
        }
    }

    public static final void i(final float f, o7l o7lVar, rk5 rk5Var, final int i, final int i2) {
        final o7l o7lVar2;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(124249416);
        int i4 = (wceVar.e(f) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new exq((byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarG = phw.g(phw.e(yhv.b(o7lVar2, (Function1) objO0), 1.0f), 16.0f);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarG, owtVar);
            mx8 mx8Var = zfx.a;
            long jD = wy8.d.d(wceVar);
            ejs ejsVar = bb20.k;
            o7l o7lVarN = yg8.n(o7lVarI, jD, ejsVar);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarN);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            rj3.a(yg8.n(hzg.i(phw.g(phw.e(phw.t(l7lVar, 16.0f, 0.0f, 2), f), 16.0f), owtVar), jz8.d.d(wceVar), ejsVar), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(f, o7lVar2, i, i2) { // from class: hir
                public final /* synthetic */ float b;
                public final /* synthetic */ o7l c;
                public final /* synthetic */ byte d;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.d = i2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(1);
                    d3j.i(this.b, this.c, (rk5) obj, iI0, this.d);
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(iir iirVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        char c;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-409220320);
        int i5 = i | (wceVar.j(iirVar) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
        } else {
            i3 = i5 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar3 = i6 != 0 ? l7lVar : o7lVar;
            int i7 = iirVar.a;
            xhr xhrVar = iirVar.c;
            int i8 = iirVar.b;
            float fC = ixr.c(i8 > 0 ? i7 / i8 : 0.0f, 0.0f, 1.0f);
            boolean z = 1 <= i8 && i8 <= i7;
            owt owtVarB = pwt.b(y29.n);
            String strC = dpy.i(R.plurals.saved_list_progress_completed, i7, dpy.f(String.valueOf(i7)), dpy.f(String.valueOf(i8))).c(wceVar, 0);
            o7l o7lVarE = phw.e(o7lVar3, 1.0f);
            o7lVarE.getClass();
            o7l o7lVarX = isg.X(o7lVarE, 12.0f, owtVarB, false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarX, ry8.d.d(wceVar), owtVarB);
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarN, f, f, f, y29.G);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            o7l o7lVar4 = o7lVar3;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            boolean z2 = z;
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.l, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            boolean zH = wceVar.h(strC);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new nln(strC, (byte) 11);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(uvhVar, true, (Function1) objO0);
            idu iduVarA2 = hdu.a(new j42(6.0f, true, new b31((byte) 25)), jy9.n, wceVar, 54);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarC);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            if (z2) {
                wceVar.F0(1309436448);
                ofj ofjVar = ofj.p;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 3.0f, 7);
                m8g m8gVar = m8g.ExtraSmall;
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                ofjVar.h(bx8.s, null, o7lVarJ0, m8gVar, l29.d, wceVar, 3504, 0);
                c = 0;
                wceVar.w(false);
            } else {
                c = 0;
                wceVar.F0(1309792576);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(String.valueOf(i7));
            apy apyVarF2 = dpy.f(String.valueOf(i8));
            cpy[] cpyVarArr = new cpy[2];
            cpyVarArr[c] = apyVarF;
            cpyVarArr[1] = apyVarF2;
            vlfVar.y(dpy.e(R.string.saved_list_progress_fraction, cpyVarArr), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 3.0f, 7);
            yoy yoyVar = new yoy(R.plurals.saved_list_progress_completed_label, i7);
            riy riyVar = riy.Size100;
            vlfVar.y(yoyVar, o7lVarJ1, null, null, riyVar, null, null, 0, 0, null, wceVar, 24624, 0, 1004);
            wceVar = wceVar;
            j740.f(iirVar.d, null, null, null, null, eg4.g, wceVar, 1572870, 30);
            wceVar.w(true);
            if (r23 != 0) {
                if (r23 instanceof vhr) {
                    wceVar.F0(-405425046);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else {
                    if (r23 instanceof whr) {
                        wceVar.F0(316836754);
                        vlfVar.y(((whr) xhrVar).a, new tf20(jy9.m), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
                        wceVar = wceVar;
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else if (r23 instanceof uhr) {
                        wceVar.F0(317203391);
                        uhr uhrVar = r23;
                        egc.p.x(uhrVar.a, null, null, null, uhrVar.b, 1, 0, wceVar, 196608, 78);
                        wceVar = wceVar;
                        i4 = 0;
                        wceVar.w(false);
                        Unit unit3 = Unit.a;
                    }
                    wceVar.w(true);
                    i(fC, null, wceVar, i4, 2);
                    wceVar.w(true);
                    o7lVar2 = o7lVar4;
                }
                i4 = 0;
                wceVar.w(true);
                i(fC, null, wceVar, i4, 2);
                wceVar.w(true);
                o7lVar2 = o7lVar4;
            }
            throw yjx.p(wceVar, -405426851, false);
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 20, i, i2, iirVar, o7lVar2);
        }
    }

    public static final void k(Function0 function0, rk5 rk5Var, int i) {
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(698082720);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            function1 = function0;
            l3j.q(function1, ut3.H0(phw.d(yg8.n(l7l.b, ry8.d.d(wceVar), bb20.k), 1.0f), 76.0f, 0.0f, 2), 0, R.string.gallery_retry_image_message, 0, wceVar, i2 & 14, 20);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function1, i, (byte) 15);
        }
    }

    public static final void l(tfg tfgVar, iku ikuVar, cku ckuVar, e1i e1iVar, rk5 rk5Var, int i, int i2) {
        int i3;
        e1i e1iVarA;
        int i4;
        pk5 pk5Var;
        Function0 function0;
        cku ckuVar2 = ckuVar;
        ckuVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1184841010);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(ikuVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(ckuVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                e1iVarA = e1iVar;
                int i5 = wceVar.h(e1iVarA) ? 2048 : 1024;
                i3 |= i5;
            } else {
                e1iVarA = e1iVar;
            }
            i3 |= i5;
        } else {
            e1iVarA = e1iVar;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                e1iVarA = h1i.a(0, 0, wceVar, 3);
                i3 &= -7169;
            }
            wceVar.x();
            if (tfgVar.b.isEmpty()) {
                wceVar.F0(1557534664);
                int i6 = i3 & 896;
                boolean z = i6 == 256;
                Object objO0 = wceVar.o0();
                pk5 pk5Var2 = qk5.a;
                if (z || objO0 == pk5Var2) {
                    i4 = i6;
                    pk5Var = pk5Var2;
                    vau vauVar = new vau(0, ckuVar2, cku.class, "onNavigateToExplore", "onNavigateToExplore()V", 0, (byte) 6);
                    wceVar.R0(vauVar);
                    objO0 = vauVar;
                } else {
                    i4 = i6;
                    pk5Var = pk5Var2;
                }
                Function0 function1 = (Function0) ((dfh) objO0);
                boolean z2 = i4 == 256;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    function0 = function1;
                    ckuVar2 = ckuVar;
                    objO1 = new vau(0, ckuVar2, cku.class, "onNavigateToExplore", "onNavigateToExplore()V", 0, (byte) 7);
                    wceVar.R0(objO1);
                } else {
                    ckuVar2 = ckuVar;
                    function0 = function1;
                }
                vzd.g(ikuVar, function0, (Function0) ((dfh) objO1), wceVar, (i3 >> 3) & 14);
                wceVar.w(false);
            } else {
                wceVar.F0(1557780587);
                int i7 = i3 & 14;
                int i8 = i3 >> 3;
                a(tfgVar, ckuVar2, e1iVarA, wceVar, (i8 & 896) | i7 | (i8 & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        e1i e1iVar2 = e1iVarA;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((byte) 9, i, i2, (Object) tfgVar, (Object) ikuVar, (Object) ckuVar2, (Object) e1iVar2);
        }
    }

    public static final void m(Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1559696291);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(658295724, wceVar, new s5p(function1, (byte) 11)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p1m(function1, i, b);
        }
    }

    public static final void n(u1w u1wVar, w5x w5xVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1872024226);
        int i2 = (wceVar.h(u1wVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(w5xVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            if (u1wVar != null) {
                if (u1wVar instanceof s1w) {
                    wceVar.F0(-576008056);
                    ghj.d((s1w) u1wVar, function1, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 14));
                    wceVar.w(false);
                } else if (u1wVar instanceof r1w) {
                    wceVar.F0(-676224496);
                    zwk.a((r1w) u1wVar, function1, w5xVar, wceVar, ((i2 << 3) & 896) | (i2 & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else if (u1wVar instanceof t1w) {
                    wceVar.F0(-575996574);
                    chj.g((t1w) u1wVar, function1, wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | (i2 & 14));
                    wceVar.w(false);
                }
            }
            throw yjx.p(wceVar, -576009867, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(u1wVar, w5xVar, function1, i, (byte) 7);
        }
    }

    public static final void o(p1w p1wVar, rk5 rk5Var, int i) {
        p1w p1wVar2;
        p1wVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1093342480);
        int i2 = (wceVar.j(p1wVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            p1wVar2 = p1wVar;
            b39.b(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(579600033, wceVar, new xjr((Object) hvo.u(p1wVar.D, wceVar, 0), (Object) p1wVar2, (Object) ut3.d0(p1wVar.F, wceVar, 0), (Object) ut3.d0(p1wVar.E, wceVar, 0), (byte) 19)), wceVar, 3120, 4);
        } else {
            p1wVar2 = p1wVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(p1wVar2, i, (byte) 17);
        }
    }

    public static final void p(v1w v1wVar, m0w m0wVar, w5x w5xVar, Function1 function1, rk5 rk5Var, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(992755031);
        byte b = 4;
        int i2 = i | (wceVar.h(v1wVar) ? 4 : 2) | (wceVar.h(m0wVar) ? 32 : 16) | (wceVar.h(w5xVar) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            boolean zJ = wceVar.j(view);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new p9e(view, b);
                wceVar.R0(objO0);
            }
            wceVar.l0((Function0) objO0);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(yg8.n(l7lVar, jD, ejsVar), 1.0f);
            WeakHashMap weakHashMap = p530.x;
            o7l o7lVarE0 = ut3.E0(o7lVarD, uq50.j(wsy.a(wceVar).l, wceVar));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (v1wVar != null) {
                if (v1wVar instanceof q1w) {
                    wceVar.F0(-303811558);
                    m(function1, wceVar, (i2 >> 9) & 14);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else if (v1wVar instanceof u1w) {
                    wceVar.F0(-303807565);
                    int i3 = i2 >> 3;
                    n((u1w) v1wVar, w5xVar, function1, wceVar, (i2 & 14) | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 896));
                    wceVar.w(false);
                    Unit unit2 = Unit.a;
                }
                if (m0wVar.b) {
                    wceVar.F0(-827866708);
                    ka3 ka3Var = jy9.g;
                    o7l o7lVarN = yg8.n(phw.d(l7lVar, 1.0f), vz4.c(jD, 0.92f), ejsVar);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, wa1Var);
                    h7z.f(wceVar, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF2, wa1Var4);
                    hct.k.g(0, 2, wceVar, null, l29.d);
                    z2 = true;
                    wceVar.w(true);
                    z = false;
                    wceVar.w(false);
                } else {
                    z = false;
                    z2 = true;
                    wceVar.F0(-827544463);
                    wceVar.w(false);
                }
                if (m0wVar.a) {
                    wceVar.F0(-827456857);
                    e3o e3oVar = e3o.u;
                    bpy bpyVar = new bpy(R.string.share_memory_generic_error);
                    mx8 mx8Var2 = mx8.a;
                    bx8 bx8Var = bx8.I;
                    boolean z4 = z2;
                    c39 c39Var = c39.SHORT;
                    o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                    boolean z5 = (i2 & 7168) == 2048 ? z4 : z;
                    Object objO1 = wceVar.o0();
                    if (z5 || objO1 == pk5Var) {
                        objO1 = new jrr(function1, (byte) 19);
                        wceVar.R0(objO1);
                    }
                    z3 = z4;
                    e3oVar.g(bpyVar, (Function0) objO1, o7lVarA, c39Var, bx8Var, null, null, null, null, null, null, false, wceVar, 3072, 0, 4064);
                    wceVar = wceVar;
                    wceVar.w(z);
                } else {
                    z3 = z2;
                    wceVar.F0(-827129807);
                    wceVar.w(z);
                }
                wceVar.w(z3);
            }
            throw yjx.p(wceVar, -303813383, false);
        }
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) v1wVar, (Object) m0wVar, (Object) w5xVar, (Object) function1, i, (byte) 20);
        }
    }

    public static final void q(t7k t7kVar, String str, rk5 rk5Var, int i) {
        int i2;
        t7kVar.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-128107095);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(t7kVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            String strB = t7kVar.b();
            Uri uri = Uri.parse("https://" + str + "/wmts/weather/" + strB + "/snowDepth/{z}/{x}/{y}.webp");
            uri.getClass();
            String string = uri.buildUpon().appendQueryParameter("snodas", "true").build().toString();
            string.getClass();
            wxr wxrVar = (wxr) al6.L0(new Object[]{strB}, wxr.B, new ya20("overlay.snowDepth", new nln(string, (byte) 24), 500.0d), wceVar, 0);
            Object objD = d6e.d(-1064542226, -492369756, wceVar);
            if (objD == qk5.a) {
                objD = new mxr();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            mxr mxrVar = (mxr) objD;
            ((nqw) mxrVar.v).setValue(new rl9(0.55d));
            Unit unit = Unit.a;
            egj.y(wxrVar, "overlay.snowDepth", mxrVar, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yxq(t7kVar, str, i, b);
        }
    }

    public static final void r(rux ruxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(36518670);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(ruxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.surface_type_title);
            riy riyVar = riy.Size300;
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), null, null, riyVar, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            b3j.j(ruxVar, null, wceVar2, i2 & 14, 2);
            jy9.r.y(new bpy(R.string.terrain_show_on_map_button_text), new bpy(R.string.terrain_show_on_map_button_text), function0, phw.e(ut3.J0(l7lVar, 0.0f, y29.G, 0.0f, 0.0f, 13), 1.0f), null, false, false, null, null, 0, 0, wceVar2, (i2 << 3) & 896, 4080);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hux(ruxVar, function0, o7lVar, i, (byte) 0);
        }
    }

    public static final void s(rux ruxVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-763988332);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(ruxVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(hzg.i(o7lVarE, pwt.b(y29.m)), ry8.d.d(wceVar2), bb20.k);
            float f = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarN, f, 0.0f, f, f, 2);
            byte b = 25;
            x05 x05VarA = v05.a(new j42(y29.B, true, new b31(b)), jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            o7l o7lVarE2 = phw.e(l7l.b, 1.0f);
            int i3 = i2;
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31(b)), jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf.u.y(new bpy(R.string.surface_type_title), new uvh(1.0f, true), null, null, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            jy9.r.y(new bpy(R.string.terrain_show_on_map_button_text), new bpy(R.string.terrain_show_on_map_button_text), function0, null, xp3.SMALL, false, false, null, null, 0, 0, wceVar2, ((i3 << 3) & 896) | 24576, 4072);
            wceVar = wceVar2;
            wceVar.w(true);
            l3j.v(ruxVar, null, wceVar, i3 & 14);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hux(ruxVar, function0, o7lVar, i, (byte) 1);
        }
    }

    public static final void t(final sux suxVar, final jux juxVar, final Function0 function0, final o7l o7lVar, rk5 rk5Var, final int i) {
        f6s f6sVarE;
        Function2 function2;
        suxVar.getClass();
        juxVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-313064738);
        int i2 = (wceVar.h(suxVar) ? 4 : 2) | i | (wceVar.f(juxVar.ordinal()) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (suxVar instanceof rux) {
                int i3 = iux.a[juxVar.ordinal()];
                if (i3 == 1) {
                    wceVar.F0(-207492423);
                    zfx.b.getClass();
                    r((rux) suxVar, function0, ut3.H0(o7lVar, 0.0f, y29.G, 1), wceVar, (i2 & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else {
                    if (i3 != 2) {
                        throw yjx.p(wceVar, -207493858, false);
                    }
                    wceVar.F0(-207483913);
                    zfx.b.getClass();
                    s((rux) suxVar, function0, ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, y29.G, 7), wceVar, (i2 & 14) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                }
            } else {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function2 = new Function2(suxVar, juxVar, function0, o7lVar, i, b) { // from class: gux
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ sux c;
                    public final /* synthetic */ jux d;
                    public final /* synthetic */ Function0 e;
                    public final /* synthetic */ o7l f;

                    {
                        this.b = b;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(1);
                                d3j.t(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(1);
                                d3j.t(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            function2 = new Function2(suxVar, juxVar, function0, o7lVar, i, b2) { // from class: gux
                public final /* synthetic */ byte b;
                public final /* synthetic */ sux c;
                public final /* synthetic */ jux d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ o7l f;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1);
                            d3j.t(this.c, this.d, this.e, this.f, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1);
                            d3j.t(this.c, this.d, this.e, this.f, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public static final void u(Float f, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-807701907);
        int i2 = (wceVar.h(f) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = e19.d.d(wceVar);
            o7l o7lVarN = phw.n(o7lVar, 32.0f);
            if (f == null) {
                wceVar.F0(1187555964);
                mgr.b(o7lVarN, jD, 3.0f, 0L, 0, wceVar, 384, 24);
                wceVar.w(false);
            } else {
                wceVar.F0(-1840303006);
                mgr.a(((Number) ub1.b(ixr.c(f.floatValue(), 0.0f, 1.0f), null, "videoUploadProgress", wceVar, 3072, 22).getValue()).floatValue(), o7lVarN, jD, 3.0f, 0L, wceVar, 3072);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(f, o7lVar, i, (byte) 25);
        }
    }

    public static final float v(float f, lxx lxxVar) {
        return Float.isNaN(f) ? ((Number) lxxVar.invoke()).floatValue() : f;
    }

    public static cm10 w(y20 y20Var, boolean z) {
        uoy uoyVar;
        cpy bpyVar;
        y20Var.getClass();
        y20.Companion.getClass();
        nnx nnxVarC = b20.c(y20Var.a());
        if (nnxVarC != null) {
            if (nnxVarC instanceof mnx) {
                if (y20Var instanceof u20) {
                    bpyVar = new bpy(R.string.mod_upsell_primary_button_standard_plus_peak);
                } else if (y20Var instanceof x20) {
                    bpyVar = new bpy(R.string.mod_upsell_primary_button_trial_offer);
                } else {
                    if (!(y20Var instanceof e20)) {
                        k530.a();
                        return null;
                    }
                    uoyVar = new uoy(R.string.mod_upsell_primary_button_promo_plus_peak, dpy.f(mri.J((e20) y20Var, false)));
                    bpyVar = uoyVar;
                }
            } else if (nnxVarC instanceof lnx) {
                if (y20Var instanceof u20) {
                    bpyVar = z ? new bpy(R.string.mod_upsell_primary_button_upgrade_to_peak) : new bpy(R.string.mod_upsell_primary_button_standard_peak);
                } else if (y20Var instanceof x20) {
                    bpyVar = new bpy(R.string.mod_upsell_primary_button_trial_offer);
                } else {
                    if (!(y20Var instanceof e20)) {
                        k530.a();
                        return null;
                    }
                    uoyVar = new uoy(R.string.mod_upsell_primary_button_promo_peak, dpy.f(mri.J((e20) y20Var, false)));
                    bpyVar = uoyVar;
                }
            }
            bpy bpyVar2 = new bpy(R.string.mod_upsell_sticky_subtitle_default);
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            return new cm10(bpyVar, bpyVar2, 48);
        }
        k530.a();
        return null;
    }

    public static cm10 x(y20 y20Var, boolean z) {
        bpy bpyVar;
        y20Var.getClass();
        if (!z) {
            return new cm10(new bpy(R.string.mod_upsell_primary_button_claim_discount), null, SyslogConstants.LOG_CLOCK);
        }
        y20.Companion.getClass();
        nnx nnxVarC = b20.c(y20Var.a());
        if (Intrinsics.f(nnxVarC, lnx.INSTANCE)) {
            bpyVar = new bpy(R.string.mod_upsell_primary_button_standard_peak);
        } else {
            if (!Intrinsics.f(nnxVarC, mnx.INSTANCE)) {
                k530.a();
                return null;
            }
            bpyVar = new bpy(R.string.mod_upsell_primary_button_standard_plus_peak);
        }
        bpy bpyVar2 = new bpy(R.string.mod_upsell_sticky_subtitle_default);
        mx8 mx8Var = zfx.a;
        l29 l29Var = l29.d;
        return new cm10(bpyVar, bpyVar2, 48);
    }

    public static String y(Context context, String str, String str2) {
        context.getClass();
        if (str != null) {
            InputStream inputStreamOpen = null;
            if (StringsKt.L(str, "assets", false)) {
                try {
                    ect ectVar = gct.c;
                    inputStreamOpen = context.getAssets().open(str.substring(StringsKt.R(str, "://", 0, false, 6) + 3));
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                }
            } else {
                try {
                    ect ectVar3 = gct.c;
                    inputStreamOpen = new FileInputStream(str);
                } catch (Throwable unused2) {
                    ect ectVar4 = gct.c;
                }
            }
            try {
                if (inputStreamOpen != null) {
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStreamOpen.read(bArr, 0, 8192);
                            if (i == -1) {
                                byte[] bArrDigest = messageDigest.digest();
                                bArrDigest.getClass();
                                String strG = G(bArrDigest);
                                inputStreamOpen.close();
                                return strG;
                            }
                            messageDigest.update(bArr, 0, i);
                            ect ectVar5 = gct.c;
                            return str2;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            vbh.o(inputStreamOpen, th);
                            throw th2;
                        }
                    }
                }
            } catch (Throwable unused3) {
                ect ectVar6 = gct.c;
                return str2;
            }
        }
        return str2;
    }

    public static final p3 z(fgh fghVar) {
        fghVar.getClass();
        if (!e4y.a) {
            kcw kcwVar = (kcw) fghVar;
            peh pehVar = kcwVar.c;
            ceh cehVar = pehVar instanceof ceh ? (ceh) pehVar : null;
            if (cehVar != null) {
                return new kcw(pehVar, kcwVar.d, kcwVar.e, kcwVar.f, kcwVar.g, kcwVar.h, kcwVar.i, kcwVar.j, fp3.a(cehVar), null);
            }
            ktg.o(fghVar, "Non-class type cannot be a mutable collection type: ");
            return null;
        }
        vmh vmhVar = ((b69) fghVar).c;
        if (!(vmhVar instanceof vcw)) {
            bwm.s(fghVar, "Non-simple type cannot be a mutable collection type: ");
            return null;
        }
        do4 do4VarC = vmhVar.c0().C();
        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar == null) {
            i1f.i(fghVar, "Non-class type cannot be a mutable collection type: ");
            return null;
        }
        vcw vcwVar = (vcw) vmhVar;
        String str = v6h.a;
        int i = y69.a;
        fvd fvdVarF = w69.f(x9lVar);
        fvdVarF.getClass();
        evd evdVar = (evd) v6h.k.get(fvdVarF);
        if (evdVar == null) {
            i1f.i(x9lVar, "Not a readonly collection: ");
            return null;
        }
        x9l x9lVarJ = y69.i(x9lVar).d().j(evdVar);
        x9lVarJ.getClass();
        y210 y210VarF = x9lVarJ.f();
        y210VarF.getClass();
        t210 t210VarA0 = vcwVar.a0();
        List listR = vcwVar.R();
        boolean zD0 = vcwVar.d0();
        t210VarA0.getClass();
        listR.getClass();
        return new b69(isg.Z(t210VarA0, y210VarF, listR, zD0), null);
    }
}
