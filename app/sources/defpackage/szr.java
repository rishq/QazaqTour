package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import androidx.compose.runtime.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.q;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.net.ProtocolException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class szr implements vaa, mzn {
    public static final Object b = new Object();
    public static final sya c = new sya(0);
    public static final d9h d = new d9h(2);
    public static final o210 e = new o210(new w020(1), new w020(18));
    public static final o210 f = new o210(new w020(2), new w020(3));
    public static final o210 g = new o210(new w020(4), new w020(5));
    public static final o210 h = new o210(new w020(6), new w020(7));
    public static final o210 i = new o210(new w020(8), new w020(9));
    public static final o210 j = new o210(new w020(10), new w020(11));
    public static final o210 k = new o210(new w020(12), new w020(HttpConstants.CR));
    public static final o210 l = new o210(new w020(14), new w020(15));
    public static final o210 m = new o210(new w020(16), new w020(17));

    public static String A(ceh cehVar) {
        cehVar.getClass();
        Map map = ulf.a;
        if (map.get(cehVar) == null) {
            i1f.w("Given recordType is not valid : ", cehVar, ".simpleName");
            return null;
        }
        return "android.permission.health.WRITE_" + ((String) map.getOrDefault(cehVar, ""));
    }

    public static boolean B() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean C(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || HttpHeaders.Names.PROXY_AUTHORIZATION.equalsIgnoreCase(str) || HttpHeaders.Names.TE.equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || HttpHeaders.Names.TRANSFER_ENCODING.equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static final boolean D(rk5 rk5Var) {
        return (((Configuration) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32;
    }

    public static final o7l E(vyh vyhVar, il3 il3Var, lbo lboVar) {
        return new qyh(vyhVar, il3Var, lboVar);
    }

    public static final ew3 F(ylr ylrVar) {
        int i2 = ylrVar == null ? -1 : knr.a[ylrVar.ordinal()];
        if (i2 == 1) {
            return ew3.DECLARATION;
        }
        if (i2 == 2) {
            return ew3.FAKE_OVERRIDE;
        }
        if (i2 != 3) {
            return i2 != 4 ? ew3.DECLARATION : ew3.SYNTHESIZED;
        }
        return ew3.DELEGATION;
    }

    public static void G(vly vlyVar, xjy xjyVar, eny enyVar, guh guhVar, pmy pmyVar, boolean z, e2o e2oVar) {
        zis zisVarB;
        if (z) {
            int iE = e2oVar.e(tny.e(vlyVar.b));
            h0x h0xVar = new h0x(xjyVar, (byte) 9);
            String str = jky.a;
            if (iE < enyVar.a.a.c.length()) {
                zisVarB = enyVar.b(iE);
            } else {
                zisVarB = iE != 0 ? enyVar.b(iE - 1) : new zis(0.0f, 0.0f, 1.0f, (int) (((uug) h0xVar.invoke()).a & 4294967295L));
            }
            float f2 = zisVarB.b;
            float f3 = zisVarB.a;
            long jV = guhVar.V((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
            zis zisVarE = cn1.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jV & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jV >> 32)))) << 32), (((long) Float.floatToRawIntBits(zisVarB.c - f3)) << 32) | (((long) Float.floatToRawIntBits(zisVarB.d - f2)) & 4294967295L));
            if (Intrinsics.f((pmy) pmyVar.a.b.get(), pmyVar)) {
                pmyVar.b.e(zisVarE);
            }
        }
    }

    public static pl1 H(String str) throws ProtocolException {
        aor aorVar;
        int i2;
        String strSubstring;
        if (c.t(str, "HTTP/1.", false)) {
            i2 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                aorVar = aor.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                aorVar = aor.HTTP_1_1;
            }
        } else {
            if (!c.t(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            aorVar = aor.HTTP_1_0;
            i2 = 4;
        }
        int i3 = i2 + 3;
        if (str.length() < i3) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int i4 = Integer.parseInt(str.substring(i2, i3));
            if (str.length() <= i3) {
                strSubstring = "";
            } else {
                if (str.charAt(i3) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                strSubstring = str.substring(i2 + 4);
            }
            return new pl1(aorVar, i4, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    public static final long I(long j2, long j3) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static Intent J(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        return Build.VERSION.SDK_INT >= 33 ? hj30.R(context, broadcastReceiver, intentFilter) : uf30.F(context, broadcastReceiver, intentFilter);
    }

    public static final gh5 K(int i2, rk5 rk5Var, b4e b4eVar) {
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = new gh5(true, i2, b4eVar);
            wceVar.R0(objO0);
        }
        gh5 gh5Var = (gh5) objO0;
        gh5Var.i(b4eVar);
        return gh5Var;
    }

    public static final zyu L(rk5 rk5Var) {
        Object[] objArr = new Object[0];
        boolean zF = ((wce) rk5Var).f(0);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (zF || objO0 == qk5.a) {
            objO0 = new a8j((byte) 12);
            wceVar.R0(objO0);
        }
        return (zyu) al6.L0(objArr, zyu.j, (Function0) objO0, wceVar, 0);
    }

    public static final boolean M(f6s f6sVar, f6s f6sVar2) {
        if (f6sVar == null) {
            return true;
        }
        if (f6sVar instanceof f6s) {
            return !f6sVar.a() || f6sVar == f6sVar2 || Intrinsics.f(f6sVar.c, f6sVar2.c);
        }
        return false;
    }

    public static void N(Activity activity, String[] strArr, int i2) {
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (TextUtils.isEmpty(strArr[i3])) {
                k530.l(u.p(new StringBuilder("Permission request for permissions "), Arrays.toString(strArr), " must not contain null or empty values"));
                return;
            }
            if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i3], "android.permission.POST_NOTIFICATIONS")) {
                hashSet.add(Integer.valueOf(i3));
            }
        }
        int size = hashSet.size();
        String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            int i4 = 0;
            for (int i5 = 0; i5 < strArr.length; i5++) {
                if (!hashSet.contains(Integer.valueOf(i5))) {
                    strArr2[i4] = strArr[i5];
                    i4++;
                }
            }
        }
        if (activity instanceof q) {
            ((q) activity).validateRequestPermissionsRequestCode(i2);
        }
        activity.requestPermissions(strArr, i2);
    }

    public static final ik20 O(bvh bvhVar) {
        ik20 ik20Var = bvhVar.p;
        if (ik20Var != null) {
            return ik20Var;
        }
        throw u.y("Required value was null.");
    }

    public static final long P(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static o7l Q(o7l o7lVar, zyu zyuVar, boolean z, boolean z2) {
        return nie.H(o7lVar, zyuVar, z2 ? lbo.Vertical : lbo.Horizontal, z, zyuVar.d).d(new pzu(zyuVar, z2));
    }

    public static void R(long j2, boolean z) {
        try {
            FirebaseCrashlytics.getInstance().setUserId(String.valueOf(j2));
            FirebaseCrashlytics.getInstance().setCustomKey("UserId", j2);
            FirebaseCrashlytics.getInstance().setCustomKey("UserIsPro", z);
            z3d.a().b("UserId", String.valueOf(j2));
            z3d.a().b("UserIsPro", String.valueOf(z));
        } catch (Throwable th) {
            y.b("FirebaseUserSetter", "Error setting user variables", th);
        }
    }

    public static boolean S(Activity activity, String str) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i2 >= 32) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return i2 == 31 ? hj30.S(activity, str) : activity.shouldShowRequestPermissionRationale(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public static final Object T(int i2, Object obj, bqd bqdVar, grd grdVar, int i3) {
        boolean z;
        boolean z2;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z3 = false;
        if ((i2 & 1) == 0 || Intrinsics.f(((uat) bqdVar).b, grdVar)) {
            z = false;
        } else {
            grd grdVar2 = grd.c;
            if (grdVar.compareTo(ml6.E()) < 0 || ((uat) bqdVar).b.compareTo(ml6.E()) >= 0) {
                z = false;
            } else {
                z = true;
            }
        }
        if ((i2 & 2) != 0) {
            ((uat) bqdVar).getClass();
            if (i3 == 0) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (!z2 && !z) {
            return obj;
        }
        int i4 = z ? grdVar.b : ((uat) bqdVar).b.b;
        if (!z2) {
            ((uat) bqdVar).getClass();
        } else if (i3 == 1) {
            z3 = true;
        }
        return e9j.C((Typeface) obj, i4, z3);
    }

    public static final void U(rk5 rk5Var, o7l o7lVar, int i2, j39 j39Var, l8i l8iVar, iqu iquVar, huh huhVar, q2q q2qVar) {
        jk5.j0.getClass();
        h7z.f(rk5Var, q2qVar, ik5.f);
        h7z.f(rk5Var, o7lVar, wa1.k);
        h7z.f(rk5Var, j39Var, wa1.l);
        h7z.f(rk5Var, l8iVar, wa1.m);
        h7z.f(rk5Var, iquVar, wa1.n);
        h7z.f(rk5Var, huhVar, wa1.o);
        h7z.f(rk5Var, Integer.valueOf(i2), ik5.j);
    }

    public static o7l V(o7l o7lVar, zyu zyuVar, int i2) {
        return Q(o7lVar, zyuVar, (i2 & 2) != 0, true);
    }

    public static final void b(Function1 function1, o7l o7lVar, Function1 function2, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        Function1 function3;
        ja1 ja1Var = ja1.k;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1783766393);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function2) ? 256 : 128;
        }
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar3 = o7lVar;
            Function1 function4 = i6 != 0 ? ja1Var : function2;
            d(function1, o7lVar3, null, ja1Var, function4, wceVar, (i4 & 14) | 3072 | (i4 & SyslogConstants.LOG_ALERT) | (57344 & (i4 << 6)), 4);
            o7lVar2 = o7lVar3;
            function3 = function4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            function3 = function2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l51(function1, o7lVar2, function3, i2, i3, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:0x011f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0123  */
    /* JADX WARN: Code duplicated, block: B:79:0x013a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:82:0x0147  */
    /* JADX WARN: Code duplicated, block: B:85:0x015f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0163  */
    /* JADX WARN: Code duplicated, block: B:90:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void d(Function1 function1, o7l o7lVar, Function1 function2, Function1 function3, Function1 function4, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        Function1 function5;
        int i5;
        Function1 function6;
        int i6;
        int i7;
        Function1 function7;
        int i8;
        boolean z;
        Function1 function8;
        f6s f6sVarE;
        int iHashCode;
        o7l o7lVarF;
        j39 j39Var;
        huh huhVar;
        q2q q2qVarP;
        l8i l8iVar;
        iqu iquVar;
        Function0 function0Q;
        Function0 function0Q2;
        Function1 function9 = ja1.k;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-180024211);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.j(function1) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar.h(o7lVar2) ? 32 : 16;
        } else {
            o7lVar2 = o7lVar;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                function5 = function2;
                i4 |= wceVar.j(function5) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    function6 = function3;
                    if (wceVar.j(function6)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        function7 = function4;
                        if (wceVar.j(function7)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i4 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (wceVar.t0(i4 & 1, z)) {
                        if (i9 != 0) {
                            function5 = null;
                        }
                        if (i5 != 0) {
                            function8 = function9;
                        } else {
                            function8 = function6;
                        }
                        if (i7 == 0) {
                            function9 = function7;
                        }
                        iHashCode = Long.hashCode(wceVar.N());
                        o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                        j39Var = (j39) wceVar.n(lm5.h);
                        huhVar = (huh) wceVar.n(lm5.n);
                        q2qVarP = wceVar.P();
                        l8iVar = (l8i) wceVar.n(s5j.a());
                        iquVar = (iqu) wceVar.n(n7j.a());
                        if (function5 != null) {
                            wceVar.F0(1313917368);
                            function0Q2 = q(function1, wceVar, i4 & 14);
                            if (wceVar.K() instanceof w810) {
                                al6.s0();
                                throw null;
                            }
                            wceVar.J0();
                            if (wceVar.U()) {
                                wceVar.o(function0Q2);
                            } else {
                                wceVar.U0();
                            }
                            U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                            h7z.f(wceVar, function5, va1.i);
                            h7z.f(wceVar, function9, va1.j);
                            h7z.f(wceVar, function8, va1.k);
                            wceVar.z();
                            wceVar.C();
                        } else {
                            wceVar.F0(1314774735);
                            function0Q = q(function1, wceVar, i4 & 14);
                            if (wceVar.K() instanceof w810) {
                                al6.s0();
                                throw null;
                            }
                            wceVar.B0();
                            if (wceVar.U()) {
                                wceVar.o(function0Q);
                            } else {
                                wceVar.U0();
                            }
                            U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                            h7z.f(wceVar, function9, wa1.i);
                            h7z.f(wceVar, function8, wa1.j);
                            wceVar.z();
                            wceVar.C();
                        }
                        function7 = function9;
                    } else {
                        wceVar.w0();
                        function8 = function6;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
                    }
                }
                i4 |= 24576;
                function7 = function4;
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i5 != 0) {
                        function8 = function9;
                    } else {
                        function8 = function6;
                    }
                    if (i7 == 0) {
                        function9 = function7;
                    }
                    iHashCode = Long.hashCode(wceVar.N());
                    o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                    j39Var = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    q2qVarP = wceVar.P();
                    l8iVar = (l8i) wceVar.n(s5j.a());
                    iquVar = (iqu) wceVar.n(n7j.a());
                    if (function5 != null) {
                        wceVar.F0(1313917368);
                        function0Q2 = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q2);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function5, va1.i);
                        h7z.f(wceVar, function9, va1.j);
                        h7z.f(wceVar, function8, va1.k);
                        wceVar.z();
                        wceVar.C();
                    } else {
                        wceVar.F0(1314774735);
                        function0Q = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.B0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function9, wa1.i);
                        h7z.f(wceVar, function8, wa1.j);
                        wceVar.z();
                        wceVar.C();
                    }
                    function7 = function9;
                } else {
                    wceVar.w0();
                    function8 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
                }
            }
            i4 |= 3072;
            function6 = function3;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function7 = function4;
                    if (wceVar.j(function7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i5 != 0) {
                        function8 = function9;
                    } else {
                        function8 = function6;
                    }
                    if (i7 == 0) {
                        function9 = function7;
                    }
                    iHashCode = Long.hashCode(wceVar.N());
                    o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                    j39Var = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    q2qVarP = wceVar.P();
                    l8iVar = (l8i) wceVar.n(s5j.a());
                    iquVar = (iqu) wceVar.n(n7j.a());
                    if (function5 != null) {
                        wceVar.F0(1313917368);
                        function0Q2 = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q2);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function5, va1.i);
                        h7z.f(wceVar, function9, va1.j);
                        h7z.f(wceVar, function8, va1.k);
                        wceVar.z();
                        wceVar.C();
                    } else {
                        wceVar.F0(1314774735);
                        function0Q = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.B0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function9, wa1.i);
                        h7z.f(wceVar, function8, wa1.j);
                        wceVar.z();
                        wceVar.C();
                    }
                    function7 = function9;
                } else {
                    wceVar.w0();
                    function8 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
                }
            }
            i4 |= 24576;
            function7 = function4;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                if (i5 != 0) {
                    function8 = function9;
                } else {
                    function8 = function6;
                }
                if (i7 == 0) {
                    function9 = function7;
                }
                iHashCode = Long.hashCode(wceVar.N());
                o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                j39Var = (j39) wceVar.n(lm5.h);
                huhVar = (huh) wceVar.n(lm5.n);
                q2qVarP = wceVar.P();
                l8iVar = (l8i) wceVar.n(s5j.a());
                iquVar = (iqu) wceVar.n(n7j.a());
                if (function5 != null) {
                    wceVar.F0(1313917368);
                    function0Q2 = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q2);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function5, va1.i);
                    h7z.f(wceVar, function9, va1.j);
                    h7z.f(wceVar, function8, va1.k);
                    wceVar.z();
                    wceVar.C();
                } else {
                    wceVar.F0(1314774735);
                    function0Q = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.B0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function9, wa1.i);
                    h7z.f(wceVar, function8, wa1.j);
                    wceVar.z();
                    wceVar.C();
                }
                function7 = function9;
            } else {
                wceVar.w0();
                function8 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
            }
        }
        i4 |= 384;
        function5 = function2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                function6 = function3;
                if (wceVar.j(function6)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    function7 = function4;
                    if (wceVar.j(function7)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    if (i9 != 0) {
                        function5 = null;
                    }
                    if (i5 != 0) {
                        function8 = function9;
                    } else {
                        function8 = function6;
                    }
                    if (i7 == 0) {
                        function9 = function7;
                    }
                    iHashCode = Long.hashCode(wceVar.N());
                    o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                    j39Var = (j39) wceVar.n(lm5.h);
                    huhVar = (huh) wceVar.n(lm5.n);
                    q2qVarP = wceVar.P();
                    l8iVar = (l8i) wceVar.n(s5j.a());
                    iquVar = (iqu) wceVar.n(n7j.a());
                    if (function5 != null) {
                        wceVar.F0(1313917368);
                        function0Q2 = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.J0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q2);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function5, va1.i);
                        h7z.f(wceVar, function9, va1.j);
                        h7z.f(wceVar, function8, va1.k);
                        wceVar.z();
                        wceVar.C();
                    } else {
                        wceVar.F0(1314774735);
                        function0Q = q(function1, wceVar, i4 & 14);
                        if (wceVar.K() instanceof w810) {
                            al6.s0();
                            throw null;
                        }
                        wceVar.B0();
                        if (wceVar.U()) {
                            wceVar.o(function0Q);
                        } else {
                            wceVar.U0();
                        }
                        U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                        h7z.f(wceVar, function9, wa1.i);
                        h7z.f(wceVar, function8, wa1.j);
                        wceVar.z();
                        wceVar.C();
                    }
                    function7 = function9;
                } else {
                    wceVar.w0();
                    function8 = function6;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
                }
            }
            i4 |= 24576;
            function7 = function4;
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                if (i5 != 0) {
                    function8 = function9;
                } else {
                    function8 = function6;
                }
                if (i7 == 0) {
                    function9 = function7;
                }
                iHashCode = Long.hashCode(wceVar.N());
                o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                j39Var = (j39) wceVar.n(lm5.h);
                huhVar = (huh) wceVar.n(lm5.n);
                q2qVarP = wceVar.P();
                l8iVar = (l8i) wceVar.n(s5j.a());
                iquVar = (iqu) wceVar.n(n7j.a());
                if (function5 != null) {
                    wceVar.F0(1313917368);
                    function0Q2 = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q2);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function5, va1.i);
                    h7z.f(wceVar, function9, va1.j);
                    h7z.f(wceVar, function8, va1.k);
                    wceVar.z();
                    wceVar.C();
                } else {
                    wceVar.F0(1314774735);
                    function0Q = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.B0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function9, wa1.i);
                    h7z.f(wceVar, function8, wa1.j);
                    wceVar.z();
                    wceVar.C();
                }
                function7 = function9;
            } else {
                wceVar.w0();
                function8 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
            }
        }
        i4 |= 3072;
        function6 = function3;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                function7 = function4;
                if (wceVar.j(function7)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i9 != 0) {
                    function5 = null;
                }
                if (i5 != 0) {
                    function8 = function9;
                } else {
                    function8 = function6;
                }
                if (i7 == 0) {
                    function9 = function7;
                }
                iHashCode = Long.hashCode(wceVar.N());
                o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
                j39Var = (j39) wceVar.n(lm5.h);
                huhVar = (huh) wceVar.n(lm5.n);
                q2qVarP = wceVar.P();
                l8iVar = (l8i) wceVar.n(s5j.a());
                iquVar = (iqu) wceVar.n(n7j.a());
                if (function5 != null) {
                    wceVar.F0(1313917368);
                    function0Q2 = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.J0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q2);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function5, va1.i);
                    h7z.f(wceVar, function9, va1.j);
                    h7z.f(wceVar, function8, va1.k);
                    wceVar.z();
                    wceVar.C();
                } else {
                    wceVar.F0(1314774735);
                    function0Q = q(function1, wceVar, i4 & 14);
                    if (wceVar.K() instanceof w810) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.B0();
                    if (wceVar.U()) {
                        wceVar.o(function0Q);
                    } else {
                        wceVar.U0();
                    }
                    U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                    h7z.f(wceVar, function9, wa1.i);
                    h7z.f(wceVar, function8, wa1.j);
                    wceVar.z();
                    wceVar.C();
                }
                function7 = function9;
            } else {
                wceVar.w0();
                function8 = function6;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
            }
        }
        i4 |= 24576;
        function7 = function4;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i9 != 0) {
                function5 = null;
            }
            if (i5 != 0) {
                function8 = function9;
            } else {
                function8 = function6;
            }
            if (i7 == 0) {
                function9 = function7;
            }
            iHashCode = Long.hashCode(wceVar.N());
            o7lVarF = e78.F(wceVar, sao.M(o7lVar2));
            j39Var = (j39) wceVar.n(lm5.h);
            huhVar = (huh) wceVar.n(lm5.n);
            q2qVarP = wceVar.P();
            l8iVar = (l8i) wceVar.n(s5j.a());
            iquVar = (iqu) wceVar.n(n7j.a());
            if (function5 != null) {
                wceVar.F0(1313917368);
                function0Q2 = q(function1, wceVar, i4 & 14);
                if (wceVar.K() instanceof w810) {
                    al6.s0();
                    throw null;
                }
                wceVar.J0();
                if (wceVar.U()) {
                    wceVar.o(function0Q2);
                } else {
                    wceVar.U0();
                }
                U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                h7z.f(wceVar, function5, va1.i);
                h7z.f(wceVar, function9, va1.j);
                h7z.f(wceVar, function8, va1.k);
                wceVar.z();
                wceVar.C();
            } else {
                wceVar.F0(1314774735);
                function0Q = q(function1, wceVar, i4 & 14);
                if (wceVar.K() instanceof w810) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.U()) {
                    wceVar.o(function0Q);
                } else {
                    wceVar.U0();
                }
                U(wceVar, o7lVarF, iHashCode, j39Var, l8iVar, iquVar, huhVar, q2qVarP);
                h7z.f(wceVar, function9, wa1.i);
                h7z.f(wceVar, function8, wa1.j);
                wceVar.z();
                wceVar.C();
            }
            function7 = function9;
        } else {
            wceVar.w0();
            function8 = function6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f61(function1, o7lVar2, function5, function8, function7, i2, i3);
        }
    }

    public static final void e(final int i2, rk5 rk5Var, final Function0 function0, final Function0 function1, final boolean z) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(9110979);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (!wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.w0();
        } else if (z) {
            wceVar.F0(842415109);
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, K(262644990, wceVar, new jd9(function0, function1, (byte) 3)), wceVar, 3072, 6);
            wceVar.C();
        } else {
            wceVar.F0(843147391);
            wceVar.C();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2(i2, function0, function1, z) { // from class: hjk
                public final /* synthetic */ boolean b;
                public final /* synthetic */ Function0 c;
                public final /* synthetic */ Function0 d;

                {
                    this.b = z;
                    this.c = function0;
                    this.d = function1;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    szr.e(p45.i0(1), (rk5) obj, this.c, this.d, this.b);
                    return Unit.a;
                }
            };
        }
    }

    public static void f(h4o h4oVar, l8i l8iVar, Function1 function1, int i2) {
        if ((i2 & 1) != 0) {
            l8iVar = null;
        }
        h4oVar.getClass();
        tml tmlVar = new tml(function1);
        if (l8iVar != null) {
            h4oVar.a(l8iVar, tmlVar);
            return;
        }
        b4o b4oVar = new b4o(tmlVar, new d4o(tmlVar));
        tmlVar.a.add(b4oVar);
        xul.a(h4oVar.b(), b4oVar);
    }

    public static float h(float[] fArr) {
        if (fArr.length < 6) {
            return 0.0f;
        }
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        float f5 = fArr[3];
        float f6 = fArr[4];
        float f7 = fArr[5];
        float f8 = (((((f4 * f7) + ((f3 * f6) + (f2 * f5))) - (f5 * f6)) - (f3 * f4)) - (f2 * f7)) * 0.5f;
        return f8 < 0.0f ? -f8 : f8;
    }

    public static final int i(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static final zis j(guh guhVar) {
        guh guhVarT = guhVar.T();
        return guhVarT != null ? guhVarT.A(guhVar, true) : new zis(0.0f, 0.0f, (int) (guhVar.g() >> 32), (int) (guhVar.g() & 4294967295L));
    }

    public static final zis k(guh guhVar, boolean z) {
        guh guhVarT = t(guhVar);
        float fG = (int) (guhVarT.g() >> 32);
        float fG2 = (int) (guhVarT.g() & 4294967295L);
        zis zisVarA = guhVarT.A(guhVar, z);
        float f2 = zisVarA.a;
        if (z) {
            if (f2 < 0.0f) {
                f2 = 0.0f;
            }
            if (f2 > fG) {
                f2 = fG;
            }
        }
        float f3 = zisVarA.b;
        if (z) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            if (f3 > fG2) {
                f3 = fG2;
            }
        }
        float f4 = zisVarA.c;
        if (z) {
            if (f4 < 0.0f) {
                f4 = 0.0f;
            }
            if (f4 <= fG) {
                fG = f4;
            }
            f4 = fG;
        }
        float f5 = zisVarA.d;
        if (z) {
            float f6 = f5 >= 0.0f ? f5 : 0.0f;
            if (f6 <= fG2) {
                fG2 = f6;
            }
            f5 = fG2;
        }
        if (f2 == f4 || f3 == f5) {
            return zis.e;
        }
        long jC = guhVarT.C((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jC2 = guhVarT.C((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        long jC3 = guhVarT.C((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
        long jC4 = guhVarT.C((((long) Float.floatToRawIntBits(f5)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jC >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jC2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jC4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jC3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (jC & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (jC2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (jC4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (jC3 & 4294967295L));
        return new zis(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static void l(Object obj, Object obj2) {
        if (obj == null) {
            k530.j(rr4.j(obj2, "null key in entry: null="));
        } else {
            if (obj2 != null) {
                return;
            }
            k530.j(d6e.n("null value in entry: ", "=null", obj));
        }
    }

    public static void m(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i2);
    }

    public static int n(Context context, String str) {
        if (str == null) {
            k530.j("permission must be non-null");
            return 0;
        }
        if (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        return NotificationManagerCompat.from(context).areNotificationsEnabled() ? 0 : -1;
    }

    public static vkf o(vkf vkfVar, vkf vkfVar2) {
        lb1 lb1Var = new lb1((byte) 4);
        int size = vkfVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strK = vkfVar.k(i2);
            String strP = vkfVar.p(i2);
            if ((!HttpHeaders.Names.WARNING.equalsIgnoreCase(strK) || !c.t(strP, "1", false)) && ("Content-Length".equalsIgnoreCase(strK) || "Content-Encoding".equalsIgnoreCase(strK) || "Content-Type".equalsIgnoreCase(strK) || !C(strK) || vkfVar2.f(strK) == null)) {
                lb1Var.h(strK, strP);
            }
        }
        int size2 = vkfVar2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            String strK2 = vkfVar2.k(i3);
            if (!"Content-Length".equalsIgnoreCase(strK2) && !"Content-Encoding".equalsIgnoreCase(strK2) && !"Content-Type".equalsIgnoreCase(strK2) && C(strK2)) {
                lb1Var.h(strK2, vkfVar2.p(i3));
            }
        }
        return lb1Var.k();
    }

    public static final gh5 p(int i2, rk5 rk5Var, b4e b4eVar) {
        gh5 gh5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.A0(Integer.rotateLeft(i2, 1), b);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            gh5Var = new gh5(true, i2, b4eVar);
            wceVar.R0(gh5Var);
        } else {
            objO0.getClass();
            gh5Var = (gh5) objO0;
            gh5Var.i(b4eVar);
        }
        wceVar.y();
        return gh5Var;
    }

    public static final Function0 q(Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        int iHashCode = Long.hashCode(wceVar.N());
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        a aVarC = wceVar.c();
        iju ijuVar = (iju) wceVar.n(kju.a);
        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
        boolean zJ = ((((i2 & 14) ^ 6) > 4 && wceVar.h(function1)) || (i2 & 6) == 4) | wceVar.j(context) | wceVar.j(aVarC) | wceVar.j(ijuVar) | wceVar.f(iHashCode) | wceVar.j(view);
        Object objO0 = wceVar.o0();
        if (zJ || objO0 == qk5.a) {
            xa1 xa1Var = new xa1(context, function1, aVarC, ijuVar, iHashCode, view);
            wceVar.R0(xa1Var);
            objO0 = xa1Var;
        }
        return (Function0) objO0;
    }

    public static final ExecutorService r(boolean z) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new gu5(z));
        executorServiceNewFixedThreadPool.getClass();
        return executorServiceNewFixedThreadPool;
    }

    public static final zt8 s(dnr dnrVar) {
        switch (dnrVar == null ? -1 : knr.b[dnrVar.ordinal()]) {
            case 1:
                z69 z69Var = a79.d;
                z69Var.getClass();
                return z69Var;
            case 2:
                z69 z69Var2 = a79.a;
                z69Var2.getClass();
                return z69Var2;
            case 3:
                z69 z69Var3 = a79.b;
                z69Var3.getClass();
                return z69Var3;
            case 4:
                z69 z69Var4 = a79.c;
                z69Var4.getClass();
                return z69Var4;
            case 5:
                z69 z69Var5 = a79.e;
                z69Var5.getClass();
                return z69Var5;
            case 6:
                z69 z69Var6 = a79.f;
                z69Var6.getClass();
                return z69Var6;
            default:
                z69 z69Var7 = a79.a;
                z69Var7.getClass();
                return z69Var7;
        }
    }

    public static final guh t(guh guhVar) {
        guh guhVar2;
        guh guhVarT = guhVar.T();
        while (true) {
            guh guhVar3 = guhVarT;
            guhVar2 = guhVar;
            guhVar = guhVar3;
            if (guhVar == null) {
                break;
            }
            guhVarT = guhVar.T();
        }
        w4n w4nVar = guhVar2 instanceof w4n ? (w4n) guhVar2 : null;
        if (w4nVar == null) {
            return guhVar2;
        }
        w4n w4nVar2 = w4nVar.r;
        while (true) {
            w4n w4nVar3 = w4nVar2;
            w4n w4nVar4 = w4nVar;
            w4nVar = w4nVar3;
            if (w4nVar == null) {
                return w4nVar4;
            }
            w4nVar2 = w4nVar.r;
        }
    }

    public static final jn4 u(dkl dklVar, int i2) {
        dklVar.getClass();
        return oie.x(dklVar.b(i2), dklVar.a(i2));
    }

    public static ColorStateList v(int i2, Context context) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        dbt dbtVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        ebt ebtVar = new ebt(resources, theme);
        synchronized (gbt.c) {
            try {
                SparseArray sparseArray = (SparseArray) gbt.b.get(ebtVar);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (dbtVar = (dbt) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (dbtVar.b.equals(resources.getConfiguration())) {
                        if (theme != null || dbtVar.c != 0) {
                            if (theme == null || dbtVar.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = dbtVar.a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = gbt.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = k05.a(resources, resources.getXml(i2), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i2, theme);
        }
        synchronized (gbt.c) {
            try {
                WeakHashMap weakHashMap = gbt.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(ebtVar);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(ebtVar, sparseArray2);
                }
                sparseArray2.append(i2, new dbt(colorStateListA, ebtVar.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static c9j w(String str) {
        return new c9j(str, "Error being handled by logging handler", (wb) null);
    }

    public static final w7i x(l8i l8iVar) {
        l8iVar.getClass();
        return vbh.B(l8iVar.getLifecycle());
    }

    public static final ckl y(dkl dklVar, int i2) {
        dklVar.getClass();
        return ckl.d(dklVar.getString(i2));
    }

    public static final Bitmap z(Bitmap bitmap, ms9 ms9Var) {
        bitmap.getClass();
        ms9Var.getClass();
        float blur = (float) ms9Var.getBlur();
        int iArgb = Color.argb((int) (ms9Var.getAlpha() * 255.0d), Color.red(-16777216), Color.green(-16777216), Color.blue(-16777216));
        int i2 = ms9Var.getIncludeRadius() ? 8 : 0;
        int iCeil = (int) Math.ceil((ms9Var.getBlur() * 2.0d) + ((double) bitmap.getWidth()));
        int iCeil2 = (int) Math.ceil((ms9Var.getBlur() * 2.0d) + ((double) (ms9Var.getDy() + bitmap.getHeight())) + ((double) i2));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight() + i2, Bitmap.Config.ALPHA_8);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        if (ms9Var.getIncludeRadius()) {
            float width = bitmap.getWidth() / 2.0f;
            float height = bitmap.getHeight() + blur;
            RectF rectF = new RectF(width - 20.0f, height - 6.0f, width + 20.0f, height + 6.0f);
            RadialGradient radialGradient = new RadialGradient(20.0f, 6.0f, 6.0f, iArgb, iArgb, Shader.TileMode.CLAMP);
            Paint paint2 = new Paint();
            paint2.setColor(iArgb);
            paint2.setShader(radialGradient);
            canvas.drawOval(rectF, paint2);
        }
        paint.reset();
        BlurMaskFilter blurMaskFilter = new BlurMaskFilter(blur, BlurMaskFilter.Blur.NORMAL);
        paint.setAntiAlias(true);
        paint.setColor(iArgb);
        paint.setMaskFilter(blurMaskFilter);
        paint.setFilterBitmap(true);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCeil, iCeil2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap2.getClass();
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        canvas2.drawBitmap(bitmapCreateBitmap, blur, ms9Var.getDy() + blur, paint);
        canvas2.drawBitmap(bitmap, blur, blur, (Paint) null);
        bitmapCreateBitmap.recycle();
        return bitmapCreateBitmap2;
    }
}
