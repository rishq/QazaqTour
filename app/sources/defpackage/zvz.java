package defpackage;

import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.widget.TextView;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.bindgen.Value;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zvz {
    public static jq20 h;
    public static final gh5 a = new gh5(false, 40327265, new xx4((byte) 29));
    public static final gh5 b = new gh5(false, -35623005, new qh5(28));
    public static final gh5 c = new gh5(false, 345279867, new gi5(HttpConstants.CR));
    public static final gh5 d = new gh5(false, -837432295, new gi5(14));
    public static final gh5 e = new gh5(false, 163710479, new qi5((byte) 5));
    public static final ecf f = new ecf((Object) new fv5(), (byte) 4);
    public static final Object g = new Object();
    public static final fe20 i = new fe20(new s7x(), 10);

    public static final String A(String str, rk5 rk5Var) {
        bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
        wce wceVar = (wce) rk5Var;
        Configuration configuration = (Configuration) wceVar.n(bx9Var);
        return nw4.q(u84.O(((Configuration) wceVar.n(bx9Var)).screenWidthDp, wceVar), u84.O(Integer.max(configuration.screenHeightDp / 2, configuration.screenWidthDp), wceVar), str);
    }

    public static void B(Context context) {
        if (h == null) {
            jq20 jq20Var = new jq20(context);
            h = jq20Var;
            synchronized (jq20Var.a) {
                jq20Var.g = true;
            }
        }
    }

    public static final void C(ClipboardManager clipboardManager) {
        clipboardManager.clearPrimaryClip();
    }

    public static void D(Intent intent) {
        synchronized (g) {
            try {
                if (h != null && intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false)) {
                    intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                    h.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final String E(onx onxVar) {
        onxVar.getClass();
        if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
            return "SubscriptionTier.Free";
        }
        if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
            return "SubscriptionTier.Premium.Plus";
        }
        if (Intrinsics.f(onxVar, lnx.INSTANCE)) {
            return "SubscriptionTier.Premium.Peak";
        }
        k530.a();
        return null;
    }

    public static int F(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return hrd.a.a(context);
        }
        return 0;
    }

    public static final void G(wce wceVar, Function2 function2) {
        function2.getClass();
        p310.e(2, function2);
        function2.invoke(wceVar, 1);
    }

    public static final z7k H(uad uadVar) {
        uadVar.getClass();
        return new z7k(new p2d(uadVar.e.c, (byte) 19), new yx6(uadVar, (byte) 2), new yx6(uadVar, (byte) 3));
    }

    public static final List I(double d2, List list) {
        if (d2 == 1.0d) {
            return list;
        }
        List<Pair> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (Pair pair : list2) {
            double dDoubleValue = ((Number) pair.b).doubleValue();
            List list3 = (List) pair.c;
            Double dValueOf = Double.valueOf(dDoubleValue);
            List<Pair> list4 = list3;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list4));
            for (Pair pair2 : list4) {
                arrayList2.add(new Pair(Double.valueOf(((Number) pair2.b).doubleValue()), Double.valueOf(((Number) pair2.c).doubleValue() * d2)));
            }
            arrayList.add(new Pair(dValueOf, arrayList2));
        }
        return arrayList;
    }

    public static void J(Context context, j830 j830Var, Intent intent) {
        synchronized (g) {
            try {
                B(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                if (!booleanExtra) {
                    h.a();
                }
                j830Var.b(intent).addOnCompleteListener(new w920(intent));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final boolean K(bo20 bo20Var, bo20 bo20Var2, h1j h1jVar) {
        bo20Var.getClass();
        h1jVar.getClass();
        if (bo20Var2 == null) {
            return true;
        }
        if ((bo20Var2 instanceof zn20) && (bo20Var instanceof yn20)) {
            return true;
        }
        if ((bo20Var instanceof zn20) && (bo20Var2 instanceof yn20)) {
            return false;
        }
        return (bo20Var.c == bo20Var2.c && bo20Var.d == bo20Var2.d && bo20Var2.a(h1jVar) <= bo20Var.a(h1jVar)) ? false : true;
    }

    public static ComponentName L(Context context, Intent intent) {
        synchronized (g) {
            try {
                B(context);
                boolean booleanExtra = intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
                intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!booleanExtra) {
                    h.a();
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final xrj M(ag6 ag6Var, l8i l8iVar, prj prjVar, jb6 jb6Var, e30 e30Var, we6 we6Var, boolean z) {
        prjVar.getClass();
        jb6Var.getClass();
        return new xrj(ag6Var.b.a, ag6Var.c, l8iVar, prjVar, jb6Var, e30Var, we6Var, z);
    }

    public static void N(String str) {
        if (!P()) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.v("Ads", str);
            return;
        }
        fe20 fe20Var = i;
        Iterator itD = ((zz50) fe20Var.c).d(fe20Var, str);
        boolean z = true;
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return;
            }
            String str2 = (String) yz50Var.next();
            if (z) {
                Log.v("Ads", str2);
            } else {
                Log.v("Ads-cont", str2);
            }
            z = false;
        }
    }

    public static void O(String str, Throwable th) {
        if (P()) {
            Log.v("Ads", str, th);
        }
    }

    public static boolean P() {
        return Z(2) && ((Boolean) ec40.a.e()).booleanValue();
    }

    public static String Q(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length < 4) {
            return str;
        }
        return str + " @" + stackTrace[3].getLineNumber();
    }

    public static void R(String str) {
        if (!Z(3)) {
            return;
        }
        if (str.length() <= 4000) {
            Log.d("Ads", str);
            return;
        }
        fe20 fe20Var = i;
        Iterator itD = ((zz50) fe20Var.c).d(fe20Var, str);
        boolean z = true;
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return;
            }
            String str2 = (String) yz50Var.next();
            if (z) {
                Log.d("Ads", str2);
            } else {
                Log.d("Ads-cont", str2);
            }
            z = false;
        }
    }

    public static void S(String str, Throwable th) {
        if (Z(3)) {
            Log.d("Ads", str, th);
        }
    }

    public static void T(String str) {
        if (!Z(6)) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.e("Ads", str);
            return;
        }
        fe20 fe20Var = i;
        Iterator itD = ((zz50) fe20Var.c).d(fe20Var, str);
        boolean z = true;
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return;
            }
            String str2 = (String) yz50Var.next();
            if (z) {
                Log.e("Ads", str2);
            } else {
                Log.e("Ads-cont", str2);
            }
            z = false;
        }
    }

    public static void U(String str, Throwable th) {
        if (Z(6)) {
            Log.e("Ads", str, th);
        }
    }

    public static void V(String str) {
        if (!Z(4)) {
            return;
        }
        if (str.length() <= 4000) {
            Log.i("Ads", str);
            return;
        }
        fe20 fe20Var = i;
        Iterator itD = ((zz50) fe20Var.c).d(fe20Var, str);
        boolean z = true;
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return;
            }
            String str2 = (String) yz50Var.next();
            if (z) {
                Log.i("Ads", str2);
            } else {
                Log.i("Ads-cont", str2);
            }
            z = false;
        }
    }

    public static void W(String str) {
        if (!Z(5)) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.w("Ads", str);
            return;
        }
        fe20 fe20Var = i;
        Iterator itD = ((zz50) fe20Var.c).d(fe20Var, str);
        boolean z = true;
        while (true) {
            yz50 yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return;
            }
            String str2 = (String) yz50Var.next();
            if (z) {
                Log.w("Ads", str2);
            } else {
                Log.w("Ads-cont", str2);
            }
            z = false;
        }
    }

    public static void X(String str, Throwable th) {
        if (Z(5)) {
            Log.w("Ads", str, th);
        }
    }

    public static void Y(String str, Exception exc) {
        if (Z(5)) {
            if (exc != null) {
                X(Q(str), exc);
            } else {
                W(Q(str));
            }
        }
    }

    public static boolean Z(int i2) {
        return i2 >= 5 || Log.isLoggable("Ads", i2);
    }

    public static final void a(ah ahVar, pm9 pm9Var, boolean z, boolean z2, Function1 function1, ef efVar, ef efVar2, ef efVar3, ef efVar4, o7l o7lVar, rk5 rk5Var, int i2) {
        wa1 wa1Var;
        wa1 wa1Var2;
        wce wceVar;
        pm9Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1178651740);
        int i3 = i2 | (wceVar2.h(ahVar) ? 4 : 2) | (wceVar2.h(pm9Var) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192) | (wceVar2.j(efVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(efVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(efVar3) ? 8388608 : 4194304) | (wceVar2.j(efVar4) ? 67108864 : 33554432) | (wceVar2.h(o7lVar) ? 536870912 : 268435456);
        if (wceVar2.t0(i3 & 1, (i3 & 306783379) != 306783378)) {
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
            wa1 wa1Var3 = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var3);
            wa1 wa1Var4 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var5 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var5);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var6 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var6);
            int i4 = i3 >> 3;
            int i5 = i3 >> 6;
            b(ahVar, z, function1, efVar, efVar2, efVar4, z2, wceVar2, (i5 & 57344) | (i5 & 896) | (i3 & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i5 & 7168) | ((i3 >> 9) & 458752) | (3670016 & (i3 << 9)));
            float f2 = y29.D;
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar, f2));
            v(ahVar.c, ahVar.d, wceVar2, 0);
            String str = ahVar.m;
            if (str == null) {
                wceVar2.F0(-1544634131);
                wceVar2.w(false);
                wceVar = wceVar2;
                wa1Var = wa1Var5;
                wa1Var2 = wa1Var4;
            } else {
                wceVar2.F0(-1544634130);
                vlf vlfVar = vlf.u;
                uoy uoyVarE = dpy.e(R.string.map_attribution_preamble, new apy(str));
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                wa1Var = wa1Var5;
                wa1Var2 = wa1Var4;
                vlfVar.I(uoyVarE, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
                wceVar = wceVar2;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            ja3 ja3Var = jy9.m;
            ofj ofjVar = al6.h;
            o7l o7lVarE = phw.e(ut3.u0(l7lVar, czg.Min), 1.0f);
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, wa1Var3);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var6);
            wce wceVar3 = wceVar;
            u(ahVar.e, ahVar.f, ahVar.g, ahVar.h, ahVar.i, ahVar.j, null, wceVar3, 0);
            a8g a8gVar = a8g.MEDIUM;
            mx8 mx8Var2 = zfx.a;
            py8 py8Var = py8.d;
            float f3 = y29.E;
            yg8.f(pm9Var, py8Var, a8gVar, efVar3, ut3.J0(l7lVar, 0.0f, f3, f3, 0.0f, 9), false, wceVar3, (i4 & 14) | 384 | ((i3 >> 12) & 7168), 32);
            wceVar2 = wceVar3;
            wceVar2.w(true);
            wceVar2.w(true);
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xf(ahVar, pm9Var, z, z2, function1, efVar, efVar2, efVar3, efVar4, o7lVar, i2);
        }
    }

    public static final void b(ah ahVar, boolean z, Function1 function1, ef efVar, ef efVar2, ef efVar3, boolean z2, rk5 rk5Var, int i2) {
        int i3;
        ef efVar4;
        ef efVar5;
        boolean z3;
        boolean z4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-884564536);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(ahVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(efVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.j(efVar2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.j(efVar3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar.i(z2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            boolean z5 = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            boolean z6 = z5;
            byte b3 = 3;
            pk5 pk5Var = qk5.a;
            if (z6 || objO0 == pk5Var) {
                objO0 = new u8(ahVar, b3);
                wceVar.R0(objO0);
            }
            yp8 yp8VarB = k0p.b(0, 0, 3, wceVar, (Function0) objO0);
            boolean zH = wceVar.h(yp8VarB) | ((i3 & 896) == 256);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new dg(yp8VarB, function1, continuation, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, yp8VarB, (Function2) objO1);
            l7l l7lVar = l7l.b;
            o7l o7lVarI = hzg.i(jq6.n(1.0f, phw.e(l7lVar, 1.0f), false), pwt.b(y29.p));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarI);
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
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            int i4 = i3;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new z9((byte) 4);
                wceVar.R0(objO2);
            }
            ln1.c(yp8VarB, o7lVarD, null, null, 1, 0.0f, null, null, false, (Function1) objO2, null, null, null, szr.K(1207554639, wceVar, new zf(ahVar, (byte) 0)), wceVar, 24624, 24582, 15340);
            wceVar = wceVar;
            ka3 ka3Var = jy9.e;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarA, 0.0f, f2, f2, 0.0f, 9);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            boolean z7 = ahVar.k;
            String str = ahVar.b;
            if (z7) {
                wceVar.F0(2018402969);
                efVar4 = efVar2;
                s(efVar4, z2, null, wceVar, ((i4 >> 12) & 14) | ((i4 >> 15) & SyslogConstants.LOG_ALERT));
                z3 = false;
                wceVar.w(false);
            } else {
                efVar4 = efVar2;
                z3 = false;
                wceVar.F0(2018578832);
                wceVar.w(false);
            }
            if (ahVar.l) {
                wceVar.F0(2018629331);
                Object objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new u6((byte) 1);
                    wceVar.R0(objO3);
                }
                z4 = z3;
                la4.a(((i4 >> 3) & 14) | 3456 | ((i4 >> 12) & SyslogConstants.LOG_ALERT), wceVar, null, efVar3, (Function0) objO3, z, false);
                wceVar.w(z4);
            } else {
                z4 = z3;
                wceVar.F0(2018872464);
                wceVar.w(z4);
            }
            wceVar.w(true);
            if (ahVar.n) {
                wceVar.F0(511057608);
                ofj.v.k(yp8VarB, ut3.F0(fk3Var.a(l7lVar, jy9.j), f2), 0, null, gzo.a, 0.0f, 0.0f, wceVar, 24576, 108);
                wceVar = wceVar;
                wceVar.w(z4);
            } else {
                wceVar.F0(511325076);
                wceVar.w(z4);
            }
            if (str != null) {
                wceVar.F0(511372940);
                efVar5 = efVar;
                q(str, efVar5, wceVar, ((i4 >> 3) & 896) | 6);
                wceVar.w(z4);
            } else {
                efVar5 = efVar;
                wceVar.F0(511503636);
                wceVar.w(z4);
            }
            wceVar.w(true);
        } else {
            efVar4 = efVar2;
            efVar5 = efVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(ahVar, z, function1, efVar5, efVar4, efVar3, z2, i2);
        }
    }

    public static final void c(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i2) {
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(39448810);
        int i3 = i2 | (wceVar.h(cpyVar) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarI = hzg.i(phw.e(o7lVar, 1.0f), pwt.b(y29.l));
            mx8 mx8Var = zfx.a;
            o7l o7lVarG0 = ut3.G0(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), y29.E, y29.D);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.l, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = mx8.a;
            ex8 ex8Var = ex8.i;
            m8g m8gVar = m8g.ExtraSmall;
            l29 l29Var = l29.d;
            ofjVar.o(ex8Var, null, null, m8gVar, l29Var, wceVar, 3120, 4);
            vlf.u.I(cpyVar, null, null, l29Var, uiy.Size100, 0, 0, null, null, null, wceVar, (i3 & 14) | 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hy(cpyVar, o7lVar, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0138  */
    /* JADX WARN: Code duplicated, block: B:106:0x0143  */
    /* JADX WARN: Code duplicated, block: B:108:0x016f  */
    /* JADX WARN: Code duplicated, block: B:110:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0072  */
    /* JADX WARN: Code duplicated, block: B:40:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x008f A[PHI: r14
  0x008f: PHI (r14v17 int) = (r14v0 int), (r14v6 int), (r14v7 int) binds: [B:48:0x008d, B:58:0x00a7, B:57:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0094  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:87:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0107  */
    /* JADX WARN: Code duplicated, block: B:90:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0110  */
    /* JADX WARN: Code duplicated, block: B:93:0x0114  */
    /* JADX WARN: Code duplicated, block: B:94:0x0119  */
    /* JADX WARN: Code duplicated, block: B:96:0x011d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    public static final void d(final cpy cpyVar, final Function0 function0, final boolean z, o7l o7lVar, x8g x8gVar, e9g e9gVar, boolean z2, boolean z3, xp3 xp3Var, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        Function0 function1;
        o7l o7lVar2;
        int i5;
        x8g x8gVar2;
        int i6;
        int i7;
        int i8;
        boolean zJ;
        int i9;
        boolean z4;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z5;
        wce wceVar;
        final e9g e9gVar2;
        final xp3 xp3Var2;
        final o7l o7lVar3;
        final x8g x8gVar3;
        final boolean z6;
        final boolean z7;
        f6s f6sVarE;
        x8g x8gVar4;
        e9g e9gVar3;
        boolean z8;
        boolean z9;
        zp3 zp3Var;
        pl8 pl8VarA;
        c29 c29Var = c29.d;
        cpyVar.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(25176317);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i4 |= wceVar2.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.i(z) ? 256 : 128;
        }
        int i14 = i3 & 8;
        if (i14 == 0) {
            if ((i2 & 3072) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i2 & 24576) == 0) {
                    x8gVar2 = x8gVar;
                    if (wceVar2.h(x8gVar2)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 32;
                i8 = 196608;
                if (i7 == 0) {
                    i4 |= i8;
                } else if ((196608 & i2) == 0) {
                    if ((262144 & i2) == 0) {
                        zJ = wceVar2.h(e9gVar);
                    } else {
                        zJ = wceVar2.j(e9gVar);
                    }
                    if (zJ) {
                        i8 = 131072;
                    } else {
                        i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    if ((1572864 & i2) == 0) {
                        z4 = z2;
                        if (wceVar2.i(z4)) {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        if ((i2 & 12582912) == 0) {
                            if (wceVar2.i(z3)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                        i13 = i4 | 100663296;
                        if ((i13 & 38347923) != 38347922) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (wceVar2.t0(i13 & 1, z5)) {
                            if (i14 != 0) {
                                o7lVar2 = l7l.b;
                            }
                            if (i5 != 0) {
                                x8gVar4 = null;
                            } else {
                                x8gVar4 = x8gVar2;
                            }
                            if (i7 != 0) {
                                e9gVar3 = c9g.b;
                            } else {
                                e9gVar3 = e9gVar;
                            }
                            if (i9 != 0) {
                                z8 = true;
                            } else {
                                z8 = z4;
                            }
                            if (i11 != 0) {
                                z9 = false;
                            } else {
                                z9 = z3;
                            }
                            xp3 xp3Var3 = xp3.MEDIUM;
                            jy9 jy9Var = jy9.r;
                            if (z) {
                                mx8 mx8Var = zfx.a;
                                zp3Var = new zp3(b29.d, c29Var);
                            } else {
                                mx8 mx8Var2 = zfx.a;
                                zp3Var = new zp3(l29.d, c29Var);
                            }
                            if (z) {
                                wceVar2.F0(1482298381);
                                float f2 = bq3.a;
                                pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                                wceVar2.w(false);
                            } else {
                                wceVar2.F0(1482658570);
                                float f3 = bq3.a;
                                pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                                wceVar2.w(false);
                            }
                            int i15 = i13 >> 9;
                            boolean z10 = z8;
                            jy9Var.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var3, z10, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i15) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i15 & SyslogConstants.LOG_ALERT), 16640);
                            wceVar = wceVar2;
                            o7lVar3 = o7lVar2;
                            xp3Var2 = xp3Var3;
                            z6 = z10;
                            z7 = z9;
                            e9gVar2 = e9gVar3;
                            x8gVar3 = x8gVar4;
                        } else {
                            wceVar = wceVar2;
                            wceVar.w0();
                            e9gVar2 = e9gVar;
                            xp3Var2 = xp3Var;
                            o7lVar3 = o7lVar2;
                            x8gVar3 = x8gVar2;
                            z6 = z4;
                            z7 = z3;
                        }
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: yg3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i4 |= 12582912;
                    i13 = i4 | 100663296;
                    if ((i13 & 38347923) != 38347922) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i13 & 1, z5)) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if (i5 != 0) {
                            x8gVar4 = null;
                        } else {
                            x8gVar4 = x8gVar2;
                        }
                        if (i7 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z3;
                        }
                        xp3 xp3Var4 = xp3.MEDIUM;
                        jy9 jy9Var2 = jy9.r;
                        if (z) {
                            mx8 mx8Var3 = zfx.a;
                            zp3Var = new zp3(b29.d, c29Var);
                        } else {
                            mx8 mx8Var4 = zfx.a;
                            zp3Var = new zp3(l29.d, c29Var);
                        }
                        if (z) {
                            wceVar2.F0(1482298381);
                            float f4 = bq3.a;
                            pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(1482658570);
                            float f5 = bq3.a;
                            pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        }
                        int i16 = i13 >> 9;
                        boolean z11 = z8;
                        jy9Var2.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var4, z11, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i16) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i16 & SyslogConstants.LOG_ALERT), 16640);
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar2;
                        xp3Var2 = xp3Var4;
                        z6 = z11;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar3 = x8gVar4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        e9gVar2 = e9gVar;
                        xp3Var2 = xp3Var;
                        o7lVar3 = o7lVar2;
                        x8gVar3 = x8gVar2;
                        z6 = z4;
                        z7 = z3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: yg3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                z4 = z2;
                i11 = i3 & 128;
                if (i11 != 0) {
                    if ((i2 & 12582912) == 0) {
                        if (wceVar2.i(z3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                    i13 = i4 | 100663296;
                    if ((i13 & 38347923) != 38347922) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i13 & 1, z5)) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if (i5 != 0) {
                            x8gVar4 = null;
                        } else {
                            x8gVar4 = x8gVar2;
                        }
                        if (i7 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z3;
                        }
                        xp3 xp3Var5 = xp3.MEDIUM;
                        jy9 jy9Var3 = jy9.r;
                        if (z) {
                            mx8 mx8Var5 = zfx.a;
                            zp3Var = new zp3(b29.d, c29Var);
                        } else {
                            mx8 mx8Var6 = zfx.a;
                            zp3Var = new zp3(l29.d, c29Var);
                        }
                        if (z) {
                            wceVar2.F0(1482298381);
                            float f6 = bq3.a;
                            pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(1482658570);
                            float f7 = bq3.a;
                            pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        }
                        int i17 = i13 >> 9;
                        boolean z12 = z8;
                        jy9Var3.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var5, z12, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i17) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i17 & SyslogConstants.LOG_ALERT), 16640);
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar2;
                        xp3Var2 = xp3Var5;
                        z6 = z12;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar3 = x8gVar4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        e9gVar2 = e9gVar;
                        xp3Var2 = xp3Var;
                        o7lVar3 = o7lVar2;
                        x8gVar3 = x8gVar2;
                        z6 = z4;
                        z7 = z3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: yg3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var6 = xp3.MEDIUM;
                    jy9 jy9Var4 = jy9.r;
                    if (z) {
                        mx8 mx8Var7 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var8 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f8 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f9 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i18 = i13 >> 9;
                    boolean z13 = z8;
                    jy9Var4.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var6, z13, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i18) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i18 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var6;
                    z6 = z13;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 24576;
            x8gVar2 = x8gVar;
            i7 = i3 & 32;
            i8 = 196608;
            if (i7 == 0) {
                i4 |= i8;
            } else if ((196608 & i2) == 0) {
                if ((262144 & i2) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    if ((i2 & 12582912) == 0) {
                        if (wceVar2.i(z3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                    i13 = i4 | 100663296;
                    if ((i13 & 38347923) != 38347922) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i13 & 1, z5)) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if (i5 != 0) {
                            x8gVar4 = null;
                        } else {
                            x8gVar4 = x8gVar2;
                        }
                        if (i7 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z3;
                        }
                        xp3 xp3Var7 = xp3.MEDIUM;
                        jy9 jy9Var5 = jy9.r;
                        if (z) {
                            mx8 mx8Var9 = zfx.a;
                            zp3Var = new zp3(b29.d, c29Var);
                        } else {
                            mx8 mx8Var10 = zfx.a;
                            zp3Var = new zp3(l29.d, c29Var);
                        }
                        if (z) {
                            wceVar2.F0(1482298381);
                            float f10 = bq3.a;
                            pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(1482658570);
                            float f11 = bq3.a;
                            pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        }
                        int i19 = i13 >> 9;
                        boolean z14 = z8;
                        jy9Var5.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var7, z14, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i19) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i19 & SyslogConstants.LOG_ALERT), 16640);
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar2;
                        xp3Var2 = xp3Var7;
                        z6 = z14;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar3 = x8gVar4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        e9gVar2 = e9gVar;
                        xp3Var2 = xp3Var;
                        o7lVar3 = o7lVar2;
                        x8gVar3 = x8gVar2;
                        z6 = z4;
                        z7 = z3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: yg3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var8 = xp3.MEDIUM;
                    jy9 jy9Var6 = jy9.r;
                    if (z) {
                        mx8 mx8Var11 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var12 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f12 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f13 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i110 = i13 >> 9;
                    boolean z15 = z8;
                    jy9Var6.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var8, z15, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i110) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i110 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var8;
                    z6 = z15;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            z4 = z2;
            i11 = i3 & 128;
            if (i11 != 0) {
                if ((i2 & 12582912) == 0) {
                    if (wceVar2.i(z3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var9 = xp3.MEDIUM;
                    jy9 jy9Var7 = jy9.r;
                    if (z) {
                        mx8 mx8Var13 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var14 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f14 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f15 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i111 = i13 >> 9;
                    boolean z16 = z8;
                    jy9Var7.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var9, z16, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i111) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i111 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var9;
                    z6 = z16;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i13 = i4 | 100663296;
            if ((i13 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i13 & 1, z5)) {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                if (i7 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z3;
                }
                xp3 xp3Var10 = xp3.MEDIUM;
                jy9 jy9Var8 = jy9.r;
                if (z) {
                    mx8 mx8Var15 = zfx.a;
                    zp3Var = new zp3(b29.d, c29Var);
                } else {
                    mx8 mx8Var16 = zfx.a;
                    zp3Var = new zp3(l29.d, c29Var);
                }
                if (z) {
                    wceVar2.F0(1482298381);
                    float f16 = bq3.a;
                    pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1482658570);
                    float f17 = bq3.a;
                    pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                }
                int i112 = i13 >> 9;
                boolean z17 = z8;
                jy9Var8.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var10, z17, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i112) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i112 & SyslogConstants.LOG_ALERT), 16640);
                wceVar = wceVar2;
                o7lVar3 = o7lVar2;
                xp3Var2 = xp3Var10;
                z6 = z17;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                e9gVar2 = e9gVar;
                xp3Var2 = xp3Var;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
                z6 = z4;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: yg3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 3072;
        o7lVar2 = o7lVar;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i2 & 24576) == 0) {
                x8gVar2 = x8gVar;
                if (wceVar2.h(x8gVar2)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            i7 = i3 & 32;
            i8 = 196608;
            if (i7 == 0) {
                i4 |= i8;
            } else if ((196608 & i2) == 0) {
                if ((262144 & i2) == 0) {
                    zJ = wceVar2.h(e9gVar);
                } else {
                    zJ = wceVar2.j(e9gVar);
                }
                if (zJ) {
                    i8 = 131072;
                } else {
                    i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i8;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                if ((1572864 & i2) == 0) {
                    z4 = z2;
                    if (wceVar2.i(z4)) {
                        i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    if ((i2 & 12582912) == 0) {
                        if (wceVar2.i(z3)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                    i13 = i4 | 100663296;
                    if ((i13 & 38347923) != 38347922) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (wceVar2.t0(i13 & 1, z5)) {
                        if (i14 != 0) {
                            o7lVar2 = l7l.b;
                        }
                        if (i5 != 0) {
                            x8gVar4 = null;
                        } else {
                            x8gVar4 = x8gVar2;
                        }
                        if (i7 != 0) {
                            e9gVar3 = c9g.b;
                        } else {
                            e9gVar3 = e9gVar;
                        }
                        if (i9 != 0) {
                            z8 = true;
                        } else {
                            z8 = z4;
                        }
                        if (i11 != 0) {
                            z9 = false;
                        } else {
                            z9 = z3;
                        }
                        xp3 xp3Var11 = xp3.MEDIUM;
                        jy9 jy9Var9 = jy9.r;
                        if (z) {
                            mx8 mx8Var17 = zfx.a;
                            zp3Var = new zp3(b29.d, c29Var);
                        } else {
                            mx8 mx8Var18 = zfx.a;
                            zp3Var = new zp3(l29.d, c29Var);
                        }
                        if (z) {
                            wceVar2.F0(1482298381);
                            float f18 = bq3.a;
                            pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(1482658570);
                            float f19 = bq3.a;
                            pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                            wceVar2.w(false);
                        }
                        int i113 = i13 >> 9;
                        boolean z18 = z8;
                        jy9Var9.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var11, z18, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i113) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i113 & SyslogConstants.LOG_ALERT), 16640);
                        wceVar = wceVar2;
                        o7lVar3 = o7lVar2;
                        xp3Var2 = xp3Var11;
                        z6 = z18;
                        z7 = z9;
                        e9gVar2 = e9gVar3;
                        x8gVar3 = x8gVar4;
                    } else {
                        wceVar = wceVar2;
                        wceVar.w0();
                        e9gVar2 = e9gVar;
                        xp3Var2 = xp3Var;
                        o7lVar3 = o7lVar2;
                        x8gVar3 = x8gVar2;
                        z6 = z4;
                        z7 = z3;
                    }
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: yg3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                                return Unit.a;
                            }
                        };
                    }
                }
                i4 |= 12582912;
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var12 = xp3.MEDIUM;
                    jy9 jy9Var10 = jy9.r;
                    if (z) {
                        mx8 mx8Var19 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var110 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f110 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f111 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i114 = i13 >> 9;
                    boolean z19 = z8;
                    jy9Var10.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var12, z19, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i114) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i114 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var12;
                    z6 = z19;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            z4 = z2;
            i11 = i3 & 128;
            if (i11 != 0) {
                if ((i2 & 12582912) == 0) {
                    if (wceVar2.i(z3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var13 = xp3.MEDIUM;
                    jy9 jy9Var11 = jy9.r;
                    if (z) {
                        mx8 mx8Var111 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var112 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f112 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f113 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i115 = i13 >> 9;
                    boolean z110 = z8;
                    jy9Var11.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var13, z110, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i115) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i115 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var13;
                    z6 = z110;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i13 = i4 | 100663296;
            if ((i13 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i13 & 1, z5)) {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                if (i7 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z3;
                }
                xp3 xp3Var14 = xp3.MEDIUM;
                jy9 jy9Var12 = jy9.r;
                if (z) {
                    mx8 mx8Var113 = zfx.a;
                    zp3Var = new zp3(b29.d, c29Var);
                } else {
                    mx8 mx8Var114 = zfx.a;
                    zp3Var = new zp3(l29.d, c29Var);
                }
                if (z) {
                    wceVar2.F0(1482298381);
                    float f114 = bq3.a;
                    pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1482658570);
                    float f115 = bq3.a;
                    pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                }
                int i116 = i13 >> 9;
                boolean z111 = z8;
                jy9Var12.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var14, z111, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i116) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i116 & SyslogConstants.LOG_ALERT), 16640);
                wceVar = wceVar2;
                o7lVar3 = o7lVar2;
                xp3Var2 = xp3Var14;
                z6 = z111;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                e9gVar2 = e9gVar;
                xp3Var2 = xp3Var;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
                z6 = z4;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: yg3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 24576;
        x8gVar2 = x8gVar;
        i7 = i3 & 32;
        i8 = 196608;
        if (i7 == 0) {
            i4 |= i8;
        } else if ((196608 & i2) == 0) {
            if ((262144 & i2) == 0) {
                zJ = wceVar2.h(e9gVar);
            } else {
                zJ = wceVar2.j(e9gVar);
            }
            if (zJ) {
                i8 = 131072;
            } else {
                i8 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i8;
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            if ((1572864 & i2) == 0) {
                z4 = z2;
                if (wceVar2.i(z4)) {
                    i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                if ((i2 & 12582912) == 0) {
                    if (wceVar2.i(z3)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                i13 = i4 | 100663296;
                if ((i13 & 38347923) != 38347922) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar2.t0(i13 & 1, z5)) {
                    if (i14 != 0) {
                        o7lVar2 = l7l.b;
                    }
                    if (i5 != 0) {
                        x8gVar4 = null;
                    } else {
                        x8gVar4 = x8gVar2;
                    }
                    if (i7 != 0) {
                        e9gVar3 = c9g.b;
                    } else {
                        e9gVar3 = e9gVar;
                    }
                    if (i9 != 0) {
                        z8 = true;
                    } else {
                        z8 = z4;
                    }
                    if (i11 != 0) {
                        z9 = false;
                    } else {
                        z9 = z3;
                    }
                    xp3 xp3Var15 = xp3.MEDIUM;
                    jy9 jy9Var13 = jy9.r;
                    if (z) {
                        mx8 mx8Var115 = zfx.a;
                        zp3Var = new zp3(b29.d, c29Var);
                    } else {
                        mx8 mx8Var116 = zfx.a;
                        zp3Var = new zp3(l29.d, c29Var);
                    }
                    if (z) {
                        wceVar2.F0(1482298381);
                        float f116 = bq3.a;
                        pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1482658570);
                        float f117 = bq3.a;
                        pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                        wceVar2.w(false);
                    }
                    int i117 = i13 >> 9;
                    boolean z112 = z8;
                    jy9Var13.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var15, z112, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i117) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i117 & SyslogConstants.LOG_ALERT), 16640);
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    xp3Var2 = xp3Var15;
                    z6 = z112;
                    z7 = z9;
                    e9gVar2 = e9gVar3;
                    x8gVar3 = x8gVar4;
                } else {
                    wceVar = wceVar2;
                    wceVar.w0();
                    e9gVar2 = e9gVar;
                    xp3Var2 = xp3Var;
                    o7lVar3 = o7lVar2;
                    x8gVar3 = x8gVar2;
                    z6 = z4;
                    z7 = z3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: yg3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            i13 = i4 | 100663296;
            if ((i13 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i13 & 1, z5)) {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                if (i7 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z3;
                }
                xp3 xp3Var16 = xp3.MEDIUM;
                jy9 jy9Var14 = jy9.r;
                if (z) {
                    mx8 mx8Var117 = zfx.a;
                    zp3Var = new zp3(b29.d, c29Var);
                } else {
                    mx8 mx8Var118 = zfx.a;
                    zp3Var = new zp3(l29.d, c29Var);
                }
                if (z) {
                    wceVar2.F0(1482298381);
                    float f118 = bq3.a;
                    pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1482658570);
                    float f119 = bq3.a;
                    pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                }
                int i118 = i13 >> 9;
                boolean z113 = z8;
                jy9Var14.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var16, z113, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i118) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i118 & SyslogConstants.LOG_ALERT), 16640);
                wceVar = wceVar2;
                o7lVar3 = o7lVar2;
                xp3Var2 = xp3Var16;
                z6 = z113;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                e9gVar2 = e9gVar;
                xp3Var2 = xp3Var;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
                z6 = z4;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: yg3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        z4 = z2;
        i11 = i3 & 128;
        if (i11 != 0) {
            if ((i2 & 12582912) == 0) {
                if (wceVar2.i(z3)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            i13 = i4 | 100663296;
            if ((i13 & 38347923) != 38347922) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar2.t0(i13 & 1, z5)) {
                if (i14 != 0) {
                    o7lVar2 = l7l.b;
                }
                if (i5 != 0) {
                    x8gVar4 = null;
                } else {
                    x8gVar4 = x8gVar2;
                }
                if (i7 != 0) {
                    e9gVar3 = c9g.b;
                } else {
                    e9gVar3 = e9gVar;
                }
                if (i9 != 0) {
                    z8 = true;
                } else {
                    z8 = z4;
                }
                if (i11 != 0) {
                    z9 = false;
                } else {
                    z9 = z3;
                }
                xp3 xp3Var17 = xp3.MEDIUM;
                jy9 jy9Var15 = jy9.r;
                if (z) {
                    mx8 mx8Var119 = zfx.a;
                    zp3Var = new zp3(b29.d, c29Var);
                } else {
                    mx8 mx8Var1110 = zfx.a;
                    zp3Var = new zp3(l29.d, c29Var);
                }
                if (z) {
                    wceVar2.F0(1482298381);
                    float f1110 = bq3.a;
                    pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1482658570);
                    float f1111 = bq3.a;
                    pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                    wceVar2.w(false);
                }
                int i119 = i13 >> 9;
                boolean z114 = z8;
                jy9Var15.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var17, z114, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i119) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i119 & SyslogConstants.LOG_ALERT), 16640);
                wceVar = wceVar2;
                o7lVar3 = o7lVar2;
                xp3Var2 = xp3Var17;
                z6 = z114;
                z7 = z9;
                e9gVar2 = e9gVar3;
                x8gVar3 = x8gVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                e9gVar2 = e9gVar;
                xp3Var2 = xp3Var;
                o7lVar3 = o7lVar2;
                x8gVar3 = x8gVar2;
                z6 = z4;
                z7 = z3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: yg3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        i13 = i4 | 100663296;
        if ((i13 & 38347923) != 38347922) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar2.t0(i13 & 1, z5)) {
            if (i14 != 0) {
                o7lVar2 = l7l.b;
            }
            if (i5 != 0) {
                x8gVar4 = null;
            } else {
                x8gVar4 = x8gVar2;
            }
            if (i7 != 0) {
                e9gVar3 = c9g.b;
            } else {
                e9gVar3 = e9gVar;
            }
            if (i9 != 0) {
                z8 = true;
            } else {
                z8 = z4;
            }
            if (i11 != 0) {
                z9 = false;
            } else {
                z9 = z3;
            }
            xp3 xp3Var18 = xp3.MEDIUM;
            jy9 jy9Var16 = jy9.r;
            if (z) {
                mx8 mx8Var1111 = zfx.a;
                zp3Var = new zp3(b29.d, c29Var);
            } else {
                mx8 mx8Var1112 = zfx.a;
                zp3Var = new zp3(l29.d, c29Var);
            }
            if (z) {
                wceVar2.F0(1482298381);
                float f1112 = bq3.a;
                pl8VarA = bq3.a(iz8.d.d(wceVar2), z09.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                wceVar2.w(false);
            } else {
                wceVar2.F0(1482658570);
                float f1113 = bq3.a;
                pl8VarA = bq3.a(m09.d.d(wceVar2), l29.d.d(wceVar2), ey8.d.d(wceVar2), c29Var.d(wceVar2), wceVar2, 0);
                wceVar2.w(false);
            }
            int i1110 = i13 >> 9;
            boolean z115 = z8;
            jy9Var16.v(cpyVar, null, function1, zp3Var, pl8VarA, xp3Var18, z115, o7lVar2, null, z9, e9gVar3, x8gVar4, 2, 1, wceVar2, (i13 & 14) | 48 | ((i13 << 3) & 896) | (458752 & i1110) | (3670016 & i13) | ((i13 << 12) & 29360128) | (1879048192 & (i13 << 6)), ((i13 >> 15) & 14) | 3456 | (i1110 & SyslogConstants.LOG_ALERT), 16640);
            wceVar = wceVar2;
            o7lVar3 = o7lVar2;
            xp3Var2 = xp3Var18;
            z6 = z115;
            z7 = z9;
            e9gVar2 = e9gVar3;
            x8gVar3 = x8gVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            e9gVar2 = e9gVar;
            xp3Var2 = xp3Var;
            o7lVar3 = o7lVar2;
            x8gVar3 = x8gVar2;
            z6 = z4;
            z7 = z3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: yg3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zvz.d(cpyVar, function0, z, o7lVar3, x8gVar3, e9gVar2, z6, z7, xp3Var2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void e(int i2, rk5 rk5Var, o7l o7lVar, String str) {
        int i3;
        String str2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1693661380);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 432;
        byte b2 = 0;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            wceVar.F0(1409831668);
            wceVar.w(false);
            yh6 yh6Var = ofj.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            str2 = str;
            p45.c(str2, null, yg8.n(o7lVarD, ry8.d.d(wceVar), bb20.k), null, yh6Var, wceVar, (i4 & 14) | 1572864, 4024);
            o7lVar = l7lVar;
        } else {
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(str2, o7lVar, i2, b2);
        }
    }

    public static final void f(String str, yy4 yy4Var, Function0 function0, o7l o7lVar, cpy cpyVar, rk5 rk5Var, int i2, int i3) {
        cpy cpyVar2;
        int i4;
        cpy cpyVar3;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1549165446);
        int i5 = i2 | (wceVar.h(str) ? 4 : 2) | (wceVar.j(yy4Var) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        int i6 = i5 | 3072;
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 = i5 | 27648;
            cpyVar2 = cpyVar;
        } else {
            cpyVar2 = cpyVar;
            i4 = i6 | (wceVar.h(cpyVar2) ? 16384 : 8192);
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            if (i7 != 0) {
                cpyVar2 = null;
            }
            cpyVar3 = cpyVar2;
            w((i4 & 14) | ((i4 >> 3) & SyslogConstants.LOG_ALERT) | 3072 | (i4 & 57344), wceVar, cpyVar3, str, function0, ((Boolean) ut3.d0(yy4Var.e, wceVar, 0).getValue()).booleanValue());
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            cpyVar3 = cpyVar2;
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new uy4((byte) 0, i2, i3, str, yy4Var, function0, o7lVar2, cpyVar3);
        }
    }

    public static final void g(qa7 qa7Var, i1r i1rVar, o7l o7lVar, u1o u1oVar, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i2) {
        int i3;
        Function0 function3;
        Function1 function4;
        wce wceVar;
        qa7Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1279210804);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.f(qa7Var.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(i1rVar == null ? -1 : i1rVar.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            int i4 = i2 & 512;
            lwy lwyVar = lwy.b;
            i3 |= i4 == 0 ? wceVar2.h(lwyVar) : wceVar2.j(lwyVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(u1oVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            function3 = function0;
            i3 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function3 = function0;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar2.j(function1) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            function4 = function2;
            i3 |= wceVar2.j(function4) ? 8388608 : 4194304;
        } else {
            function4 = function2;
        }
        if (wceVar2.t0(i3 & 1, (4793491 & i3) != 4793490)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            boolean z = qa7Var != qa7.None || u1oVar.c;
            o7l o7lVarJ0 = ut3.J0(o7lVar, 0.0f, 0.0f, 0.0f, 32.0f, 7);
            Function0 function5 = u1oVar.b ? function3 : null;
            boolean z2 = ((i3 & 14) == 4) | ((3670016 & i3) == 1048576);
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new bp5((Object) qa7Var, (Object) function1, (byte) 14);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            boolean z3 = z;
            tsi.h(z3, (Function0) objO0, o7lVarJ0, false, i1rVar, function5, null, function4, wceVar, (i3 & 29360128) | ((i3 << 9) & 57344), 72);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) qa7Var, (Object) i1rVar, o7lVar, (Object) u1oVar, (b4e) function3, (b4e) function1, (b4e) function2, i2, (byte) 3);
        }
    }

    public static final void h(i1r i1rVar, o7l o7lVar, rk5 rk5Var, int i2) {
        i1rVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1997634080);
        int i3 = (wceVar.f(i1rVar.ordinal()) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            ja3 ja3Var = jy9.m;
            j42 j42Var = new j42(2.0f, true, new b31((byte) 25));
            mx8 mx8Var = zfx.a;
            o7l o7lVarE0 = ut3.E0(yg8.n(o7lVar, e19.d.d(wceVar), pwt.b(4.0f)), new cso(6.0f, 1.0f, 7.0f, 1.0f));
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            i1r.Companion.getClass();
            m1r m1rVarA = h1r.a(i1rVar);
            o7l o7lVarN = phw.n(l7l.b, 12.0f);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new y89((byte) 23);
                wceVar.R0(objO0);
            }
            m1rVarA.a(yhv.b(o7lVarN, (Function1) objO0), wceVar, 0);
            vlf.u.t(new bpy(R.string.plus_display_name), viy.Size100, null, false, null, null, null, b29.d, null, null, 0, 0, null, 0, wceVar, 48, 0, 32508);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0a(i1rVar, o7lVar, i2, (byte) 0);
        }
    }

    public static final void i(cpy cpyVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        cpy cpyVar2;
        int i3;
        wce wceVar;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-272933428);
        if ((i2 & 6) == 0) {
            cpyVar2 = cpyVar;
            i3 = (wceVar2.h(cpyVar2) ? 4 : 2) | i2;
        } else {
            cpyVar2 = cpyVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            int i5 = i3 << 3;
            wceVar = wceVar2;
            jy9.r.t(cpyVar2, cpyVar, function0, phw.e(o7lVar, 1.0f), null, false, false, null, null, 0, 0, wceVar, i4 | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896), 0, 4080);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) cpyVar, (Object) function0, (Object) o7lVar, i2, (byte) 0);
        }
    }

    public static final void j(String str, int i2, List list, t9c t9cVar, Long l, Function2 function2, rk5 rk5Var, int i3) {
        int i4;
        int i5;
        str.getClass();
        list.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1936318783);
        if ((i3 & 6) == 0) {
            i4 = (wceVar.h(str) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 = i2;
            i4 |= wceVar.f(i5) ? 32 : 16;
        } else {
            i5 = i2;
        }
        if ((i3 & 384) == 0) {
            i4 |= (i3 & 512) == 0 ? wceVar.h(list) : wceVar.j(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= wceVar.j(t9cVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= wceVar.h(l) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i4 & 1, (74899 & i4) != 74898)) {
            k(new vd20(0L, l != null ? l.longValue() : 14L, u.j("https://", str, "/wmts/overlay/fallFoliageHeatmap/{z}/{x}/{y}?key=", z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=")), "fall-foliage"), i5, list, t9cVar, 1.0d, function2, wceVar, (i4 & 458752) | (i4 & SyslogConstants.LOG_ALERT) | 24576 | (i4 & 896) | (i4 & 7168));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yl((byte) 2, i2, i3, str, list, t9cVar, l, function2);
        }
    }

    public static final void k(final vd20 vd20Var, final int i2, final List list, final t9c t9cVar, double d2, final Function2 function2, rk5 rk5Var, final int i3) {
        Function2 function3;
        wce wceVar;
        List list2;
        String str;
        b5c b5cVarC;
        b5c b5cVar;
        int i4;
        final double d3 = d2;
        String str2 = vd20Var.b;
        list.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(466553752);
        int i5 = (i3 & 6) == 0 ? (wceVar2.h(vd20Var) ? 4 : 2) | i3 : i3;
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.f(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= (i3 & 512) == 0 ? wceVar2.h(list) : wceVar2.j(list) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.j(t9cVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.d(d3) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            function3 = function2;
            i5 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function3 = function2;
        }
        if (wceVar2.t0(i5 & 1, (74899 & i5) != 74898)) {
            ce ceVar = new ce(vd20Var, (byte) 1);
            wceVar2.G0(-1894474827);
            int i6 = i5;
            ud20 ud20Var = (ud20) al6.K0(new Object[0], ud20.B, null, new ge(str2, ceVar, (byte) 12), wceVar2, 72, 0);
            wceVar2.w(false);
            pgj.j(str2, vd20Var.c, vd20Var.d, function3, true, Long.valueOf(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME), wceVar2, ((i6 >> 6) & 7168) | 221184, 0);
            wce wceVar3 = wceVar2;
            int i7 = i6 & SyslogConstants.LOG_ALERT;
            boolean z = i7 == 32;
            Object objO0 = wceVar3.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                y4c y4cVar = new y4c("coalesce");
                List list3 = lac.a;
                y4cVar.e("score_week" + i2);
                y4cVar.f(0.0d);
                Unit unit = Unit.a;
                objO0 = y4cVar.c();
                wceVar3.R0(objO0);
            }
            b5c b5cVar2 = (b5c) objO0;
            boolean z2 = i7 == 32;
            Object objO1 = wceVar3.o0();
            if (z2 || objO1 == pk5Var) {
                y4c y4cVar2 = new y4c(">");
                y4c y4cVar3 = new y4c("coalesce");
                List list4 = lac.a;
                y4cVar3.e("score_week" + i2);
                y4cVar3.f(0.0d);
                Unit unit2 = Unit.a;
                y4cVar2.b.add(y4cVar3.c());
                y4cVar2.f(1.0d);
                Unit unit3 = Unit.a;
                objO1 = y4cVar2.c();
                wceVar3.R0(objO1);
            }
            b5c b5cVar3 = (b5c) objO1;
            boolean zH = (i7 == 32) | wceVar3.h(t9cVar);
            Object objO2 = wceVar3.o0();
            if (zH || objO2 == pk5Var) {
                List list5 = t9cVar != null ? t9cVar.a : lac.a;
                if (t9cVar == null || (list2 = t9cVar.b) == null) {
                    list2 = lac.b;
                }
                if (t9cVar == null || (str = t9cVar.c) == null) {
                    str = "is_past_peak_week";
                }
                b5cVar2.getClass();
                list5.getClass();
                if (list2 == null) {
                    u9c u9cVar = new u9c(b5cVar2, list5);
                    a5c a5cVar = new a5c();
                    u9cVar.invoke(a5cVar);
                    b5cVarC = a5cVar.c();
                } else {
                    y4c y4cVar4 = new y4c("case");
                    cs csVar = new cs((Object) str, i2, (byte) 5);
                    y4c y4cVar5 = new y4c("coalesce");
                    csVar.invoke(y4cVar5);
                    b5c b5cVarC2 = y4cVar5.c();
                    ArrayList arrayList = y4cVar4.b;
                    arrayList.add(b5cVarC2);
                    u9c u9cVar2 = new u9c(b5cVar2, list2);
                    a5c a5cVar2 = new a5c();
                    u9cVar2.invoke(a5cVar2);
                    arrayList.add(a5cVar2.c());
                    u9c u9cVar3 = new u9c(b5cVar2, list5);
                    a5c a5cVar3 = new a5c();
                    u9cVar3.invoke(a5cVar3);
                    arrayList.add(a5cVar3.c());
                    Unit unit4 = Unit.a;
                    b5cVarC = y4cVar4.c();
                }
                objO2 = b5cVarC;
                wceVar3.R0(objO2);
            }
            b5c b5cVar4 = (b5c) objO2;
            boolean z3 = (i7 == 32) | ((i6 & 57344) == 16384);
            Object objO3 = wceVar3.o0();
            if (z3 || objO3 == pk5Var) {
                d3 = d2;
                List listI = I(d3, lac.d);
                b5cVar2.getClass();
                listI.getClass();
                u9c u9cVar4 = new u9c(listI, b5cVar2);
                a5c a5cVar4 = new a5c();
                u9cVar4.invoke(a5cVar4);
                objO3 = a5cVar4.c();
                wceVar3.R0(objO3);
            } else {
                d3 = d2;
            }
            b5c b5cVar5 = (b5c) objO3;
            boolean z4 = i7 == 32;
            Object objO4 = wceVar3.o0();
            if (z4 || objO4 == pk5Var) {
                List list6 = lac.c;
                b5cVar2.getClass();
                list6.getClass();
                u9c u9cVar5 = new u9c(b5cVar2, list6);
                a5c a5cVar5 = new a5c();
                u9cVar5.invoke(a5cVar5);
                objO4 = a5cVar5.c();
                wceVar3.R0(objO4);
            }
            b5c b5cVar6 = (b5c) objO4;
            Object objO5 = wceVar3.o0();
            if (objO5 == pk5Var) {
                a5c a5cVar6 = new a5c();
                a5cVar6.o();
                a5cVar6.n();
                Iterator it = lac.g.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    double dDoubleValue = ((Number) pair.b).doubleValue();
                    Iterator it2 = it;
                    double dDoubleValue2 = ((Number) pair.c).doubleValue();
                    a5cVar6.f(dDoubleValue);
                    a5cVar6.f(dDoubleValue2);
                    b5cVar2 = b5cVar2;
                    it = it2;
                }
                b5cVar = b5cVar2;
                Unit unit5 = Unit.a;
                objO5 = a5cVar6.c();
                wceVar3.R0(objO5);
            } else {
                b5cVar = b5cVar2;
            }
            b5c b5cVar7 = (b5c) objO5;
            wceVar3.F0(1681613280);
            List list7 = list;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list7) {
                if (!((tac) obj).e) {
                    arrayList2.add(obj);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                i4 = -492369756;
                if (!it3.hasNext()) {
                    break;
                }
                tac tacVar = (tac) it3.next();
                String str3 = tacVar.a;
                List list8 = list7;
                Object objD = d6e.d(-700871750, -492369756, wceVar3);
                if (objD == pk5Var) {
                    objD = new iyc();
                    wceVar3.R0(objD);
                }
                wceVar3.w(false);
                iyc iycVar = (iyc) objD;
                ((nqw) iycVar.F).setValue(new jdx(tacVar.b));
                b5c b5cVar8 = b5cVar7;
                Iterator it4 = it3;
                ((nqw) iycVar.D).setValue(new ujj(tacVar.c));
                Long l = tacVar.d;
                if (l != null) {
                    ((nqw) iycVar.E).setValue(new ujj(l.longValue()));
                    Unit unit6 = Unit.a;
                }
                ((nqw) iycVar.G).setValue(new lyc(b5cVar3));
                ((nqw) iycVar.e).setValue(new lg3(false));
                ((nqw) iycVar.i).setValue(new s05(b5cVar4));
                ((nqw) iycVar.n).setValue(new rl9(b5cVar5));
                ((nqw) iycVar.l).setValue(new rl9(1.0d));
                Unit unit7 = Unit.a;
                d0f.g(ud20Var, str3, iycVar, wceVar3, 8);
                wceVar3.w(false);
                list7 = list8;
                b5cVar7 = b5cVar8;
                it3 = it4;
            }
            List list9 = list7;
            b5c b5cVar9 = b5cVar7;
            wceVar3.w(false);
            ArrayList<tac> arrayList3 = new ArrayList();
            for (Object obj2 : list9) {
                if (((tac) obj2).e) {
                    arrayList3.add(obj2);
                }
            }
            for (tac tacVar2 : arrayList3) {
                List list10 = tacVar2.b.equals("h3_res7") ? lac.e : lac.f;
                String str4 = tacVar2.a;
                Object objD2 = d6e.d(986585308, i4, wceVar3);
                if (objD2 == pk5Var) {
                    objD2 = new ybi();
                    wceVar3.R0(objD2);
                }
                wceVar3.w(false);
                ybi ybiVar = (ybi) objD2;
                ((nqw) ybiVar.c0).setValue(new jdx(tacVar2.b));
                ((nqw) ybiVar.a0).setValue(new ujj(tacVar2.c));
                Long l2 = tacVar2.d;
                if (l2 != null) {
                    ((nqw) ybiVar.b0).setValue(new ujj(l2.longValue()));
                    Unit unit8 = Unit.a;
                }
                ((nqw) ybiVar.d0).setValue(new lyc(b5cVar3));
                ((nqw) ybiVar.r).setValue(new s05(b5cVar6));
                List listI2 = I(d3, list10);
                b5cVar.getClass();
                listI2.getClass();
                b5c b5cVar10 = b5cVar;
                u9c u9cVar6 = new u9c(listI2, b5cVar10);
                a5c a5cVar7 = new a5c();
                u9cVar6.invoke(a5cVar7);
                ((nqw) ybiVar.L).setValue(new rl9((Value) a5cVar7.c()));
                ((nqw) ybiVar.X).setValue(new rl9(b5cVar9));
                wce wceVar4 = wceVar3;
                ((nqw) ybiVar.B).setValue(new rl9(1.0d));
                Unit unit9 = Unit.a;
                yqk.l(r0, str4, ybiVar, wceVar4, 8);
                wceVar4.w(false);
                wceVar3 = wceVar4;
                b5cVar = b5cVar10;
                i4 = -492369756;
            }
            wceVar = wceVar3;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: kac
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    zvz.k(vd20Var, i2, list, t9cVar, d3, function2, (rk5) obj3, p45.i0(i3 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(final lge lgeVar, final o7l o7lVar, final long j, final float f2, rk5 rk5Var, final int i2) {
        int i3;
        float f3;
        lgeVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1472784108);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(lgeVar) : wceVar.j(lgeVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            f3 = f2;
            i3 |= wceVar.e(f3) ? 2048 : 1024;
        } else {
            f3 = f2;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            float fFloatValue = 270.0f * ((Number) ixr.h(Float.valueOf(lgeVar.getValue() / lgeVar.getStep()), new or4(0.0f, 1.0f))).floatValue();
            long j2 = lgeVar.getColor().a(wceVar, 0).a;
            boolean zG = ((((i4 & 896) ^ 384) > 256 && wceVar.g(j)) || (i4 & 384) == 256) | ((i4 & 7168) == 2048) | wceVar.g(j2) | wceVar.e(fFloatValue);
            Object objO0 = wceVar.o0();
            if (zG || objO0 == qk5.a) {
                g90 g90Var = new g90(j, f3, j2, fFloatValue);
                wceVar.R0(g90Var);
                objO0 = g90Var;
            }
            o41.a((i4 >> 3) & 14, wceVar, o7lVar, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: kge
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zvz.l(lgeVar, o7lVar, j, f2, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(e1i e1iVar, String str, Function0 function0, Function0 function1, rk5 rk5Var, int i2) {
        e1iVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-763994884);
        int i3 = i2 | (wceVar.h(e1iVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            int i4 = i3 & 14;
            w5x w5xVarO = ghj.O(e1iVar, wceVar, 4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(hzg.j(l7lVar), 1.0f);
            Configuration configuration = (Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a);
            o7l o7lVarJ = phw.j(o7lVarE, Integer.max(configuration.screenHeightDp / 2, configuration.screenWidthDp));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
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
            iyi.c(e1iVar, null, 0.0f, 0.0f, 0.0f, szr.K(1885662137, wceVar, new v94(str, (byte) 7)), wceVar, i4 | 1572912, 60);
            o7l o7lVarA = fk3.a.a(l7lVar, jy9.e);
            boolean zH = wceVar.h(w5xVarO);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new u03(w5xVarO, (byte) 12);
                wceVar.R0(objO0);
            }
            p510.C(function0, function1, ln1.Z(o7lVarA, (Function1) objO0), wceVar, (i3 >> 6) & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) e1iVar, (Object) str, function0, (Object) function1, i2, (byte) 25);
        }
    }

    public static final void n(erg ergVar, Function0 function0, pog pogVar, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function1;
        wce wceVar;
        o7l o7lVar2;
        ergVar.getClass();
        function0.getClass();
        pogVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1720530982);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar2.h(ergVar) : wceVar2.j(ergVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function1 = function0;
            i3 |= wceVar2.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(pogVar) : wceVar2.j(pogVar) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            zyu zyuVarL = szr.L(wceVar2);
            egc egcVar = egc.w;
            f7w f7wVar = f7w.Expanded;
            wceVar = wceVar2;
            egcVar.j(null, szr.K(570310262, wceVar2, new pk(zyuVarL, ergVar, pogVar)), sjk.e(new Pair(f7wVar, new o6w(0.9f)), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function1, null, null, wceVar, 25136, (i4 >> 3) & 14, 7145);
            o7lVar2 = l7l.b;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) ergVar, (Object) function0, (Object) pogVar, (Object) o7lVar2, i2, (byte) 1);
        }
    }

    public static final void o(ozu ozuVar, Function0 function0, rk5 rk5Var, int i2) {
        int i3;
        ozuVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(886088973);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? wceVar.h(ozuVar) : wceVar.j(ozuVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            boolean z = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar.j(ozuVar))) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new c2f((Object) ozuVar, (Object) function0, (Continuation) null, (byte) 26);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, ozuVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(ozuVar, function0, i2, (byte) 8);
        }
    }

    public static final void p(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(50870690);
        byte b2 = 2;
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            c8j.y(szr.K(534006237, wceVar, new cq5(z, function0, b2)), wceVar, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cq5(z, function0, i2, (byte) 3);
        }
    }

    public static final void q(String str, ef efVar, rk5 rk5Var, int i2) {
        int i3;
        ef efVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(641250310);
        int i4 = i2 & 6;
        fk3 fk3Var = fk3.a;
        if (i4 == 0) {
            i3 = (wceVar2.h(fk3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(efVar) ? 256 : 128;
        }
        int i5 = i3;
        byte b2 = 0;
        if (wceVar2.t0(i5 & 1, (i5 & 147) != 146)) {
            boolean z = (i5 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            w5x w5xVarB = ub1.b(((Boolean) uhlVar.getValue()).booleanValue() ? 1.0f : 0.0f, null, "MapInsetAlpha", wceVar2, 3072, 22);
            owt owtVarB = pwt.b(12.0f);
            String strD0 = uq50.d0(wceVar2, R.string.content_card_map_content_description);
            yh6 yh6Var = ofj.g;
            o7l o7lVarC = androidx.compose.foundation.b.c(hzg.i(phw.n(ut3.F0(a930.k(fk3Var.a(l7l.b, jy9.k), ((Number) w5xVarB.getValue()).floatValue()), y29.E), 72.0f), owtVarB), false, null, null, efVar, 15);
            mx8 mx8Var = zfx.a;
            o7l o7lVarM = uq50.m(o7lVarC, 2.0f, e19.d.d(wceVar2), owtVarB);
            boolean zH = wceVar2.h(uhlVar);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new vf(uhlVar, b2);
                wceVar2.R0(objO1);
            }
            efVar2 = efVar;
            p45.b(str, strD0, o7lVarM, null, null, (Function1) objO1, null, yh6Var, wceVar2, (i5 >> 3) & 14, 6, 64376);
            wceVar = wceVar2;
        } else {
            efVar2 = efVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s0(str, efVar2, i2, (byte) 2);
        }
    }

    public static final void r(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1021528421);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(phw.g(o7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarE, hz8.d.d(wceVar), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar, i2, (byte) 15);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void s(ef efVar, boolean z, o7l o7lVar, rk5 rk5Var, int i2) {
        ef efVar2;
        int i3;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(324938463);
        if ((i2 & 6) == 0) {
            efVar2 = efVar;
            i3 = i2 | (wceVar2.j(efVar2) ? 4 : 2);
        } else {
            efVar2 = efVar;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        int i4 = i3 | 384;
        boolean z2 = true;
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.TRUE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            eyv eyvVar = (eyv) wceVar2.n(o7j.a);
            if (eyvVar.a()) {
                wceVar2.F0(-614062749);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-614222275);
                Unit unit = Unit.a;
                boolean zJ = wceVar2.j(eyvVar);
                Object objO1 = wceVar2.o0();
                if (zJ || objO1 == pk5Var) {
                    objO1 = new e0((Object) eyvVar, (Object) uhlVar, (Continuation) null, (byte) 5);
                    wceVar2.R0(objO1);
                }
                isg.k(wceVar2, unit, (Function2) objO1);
                wceVar2.w(false);
            }
            if (!eyvVar.a() && z && ((Boolean) uhlVar.getValue()).booleanValue()) {
                z2 = false;
            }
            fb20 fb20Var = fb20.d;
            w8g w8gVar = new w8g(R.drawable.ic_share);
            String strH = cy3.h(R.string.share_memory_share_button_label, 0, wceVar2);
            a8g a8gVar = a8g.SMALL;
            zy4 zy4Var = zy4.EXTRA_SMALL;
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            fb20Var.v(w8gVar, strH, z2, l7lVar, efVar2, viy.Size100, a8gVar, null, zy4Var, false, 0.0f, null, wceVar, ((i4 << 3) & 7168) | 102432768 | ((i4 << 12) & 57344), 7808);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) efVar, z, (Object) o7lVar2, i2, (byte) 0);
        }
    }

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
    public static final void t(bpy bpyVar, apy apyVar, String str, rk5 rk5Var, int i2) {
        int i3;
        apy apyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(67402684);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(apyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(str) ? 256 : 128;
        }
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            int i4 = i3 & 14;
            String strC = bpyVar.c(wceVar, i4);
            boolean zH = ((i3 & 896) == 256) | wceVar.h(strC);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new uf(strC, str, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarB = yhv.b(l7l.b, (Function1) objO0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarB);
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
            vlf vlfVar = vlf.u;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, i4 | 24576, 0, 998);
            apyVar2 = apyVar;
            vlfVar.J(apyVar2, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, ((i3 >> 3) & 14) | 24576, 1006);
            wceVar.w(true);
        } else {
            apyVar2 = apyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe(bpyVar, apyVar2, str, i2);
        }
    }

    public static final void u(apy apyVar, String str, apy apyVar2, String str2, apy apyVar3, String str3, o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(525071166);
        int i3 = i2 | (wceVar.h(apyVar) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.h(apyVar2) ? 256 : 128) | (wceVar.h(str2) ? 2048 : 1024) | (wceVar.h(apyVar3) ? 16384 : 8192) | (wceVar.h(str3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | 1572864;
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            t(cy3.f(wceVar, o7lVarF, ik5.d, R.string.stats_length), apyVar, str, wceVar, (i3 << 3) & 1008);
            jy9 jy9Var = jy9.t;
            jy9Var.H(phw.g(l7lVar, 32.0f), null, 0.0f, wceVar, 6, 6);
            t(new bpy(R.string.content_card_elevation_gain_shortened), apyVar2, str2, wceVar, (i3 >> 3) & 1008);
            jy9Var.H(phw.g(l7lVar, 32.0f), null, 0.0f, wceVar, 6, 6);
            t(new bpy(R.string.content_card_time_caption), apyVar3, str3, wceVar, (i3 >> 9) & 1008);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf(apyVar, str, apyVar2, str2, apyVar3, str3, o7lVar2, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void v(apy apyVar, final SpannableString spannableString, rk5 rk5Var, int i2) {
        byte b2;
        wce wceVar;
        boolean z;
        boolean z2;
        Object obj;
        boolean z3;
        Object obj2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-242730572);
        int i3 = i2 | (wceVar2.h(apyVar) ? 4 : 2) | (wceVar2.j(spannableString) ? 32 : 16);
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, l7l.b);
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
            wce wceVar3 = wceVar2;
            vlf.u.y(apyVar, null, null, null, riy.Size200, null, null, 1, 2, null, wceVar3, (i3 & 14) | 113270784, 0, 622);
            if (spannableString != null) {
                wceVar3.F0(-970830151);
                boolean zJ = wceVar3.j(spannableString);
                Object objO0 = wceVar3.o0();
                pk5 pk5Var = qk5.a;
                if (zJ || objO0 == pk5Var) {
                    z2 = false;
                    final boolean z4 = false ? 1 : 0;
                    Function1 function1 = new Function1() { // from class: tf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            byte b3 = z4;
                            SpannableString spannableString2 = spannableString;
                            switch (b3) {
                                case 0:
                                    Context context = (Context) obj3;
                                    context.getClass();
                                    TextView textView = new TextView(context);
                                    textView.setText(spannableString2);
                                    textView.setTextAppearance(R.style.DenaliText_Text100_Secondary);
                                    textView.setLinksClickable(true);
                                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                                    return textView;
                                default:
                                    TextView textView2 = (TextView) obj3;
                                    textView2.getClass();
                                    textView2.setText(spannableString2);
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar3.R0(function1);
                    obj = function1;
                } else {
                    z2 = false;
                    obj = objO0;
                }
                Function1 function2 = (Function1) obj;
                boolean zJ2 = wceVar3.j(spannableString);
                Object objO1 = wceVar3.o0();
                if (zJ2 || objO1 == pk5Var) {
                    z3 = true;
                    final boolean z5 = true ? 1 : 0;
                    Function1 function3 = new Function1() { // from class: tf
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            byte b3 = z5;
                            SpannableString spannableString2 = spannableString;
                            switch (b3) {
                                case 0:
                                    Context context = (Context) obj3;
                                    context.getClass();
                                    TextView textView = new TextView(context);
                                    textView.setText(spannableString2);
                                    textView.setTextAppearance(R.style.DenaliText_Text100_Secondary);
                                    textView.setLinksClickable(true);
                                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                                    return textView;
                                default:
                                    TextView textView2 = (TextView) obj3;
                                    textView2.getClass();
                                    textView2.setText(spannableString2);
                                    return Unit.a;
                            }
                        }
                    };
                    wceVar3.R0(function3);
                    obj2 = function3;
                } else {
                    z3 = true;
                    obj2 = objO1;
                }
                szr.b(function2, null, (Function1) obj2, wceVar3, 0, 2);
                wceVar3.w(z2);
                z = z3;
            } else {
                z = true;
                wceVar3.F0(-970339080);
                wceVar3.w(false);
            }
            wceVar3.w(z);
            b2 = z;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            b2 = 1;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vc(apyVar, spannableString, i2, b2);
        }
    }

    public static final void w(int i2, rk5 rk5Var, final cpy cpyVar, final String str, Function0 function0, boolean z) {
        int i3;
        final cpy cpyVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1578254567);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        int i4 = i2 & 3072;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i3 |= wceVar.h(l7lVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(cpyVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            lr6 lr6Var = wx9.d;
            o7l o7lVarR = ut3.R(o7lVarE, uq50.o0(100, 0, lr6Var, 2), 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarR);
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
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            int i5 = i3;
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            final byte b2 = 0;
            final byte b3 = 1;
            vlfVar.r(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), ut3.G0(l7lVar, yg8.w(wceVar, R.dimen.space_300), yg8.w(wceVar, R.dimen.space_300)), false, a8g.SMALL, null, null, function0, wceVar, ((i5 << 21) & 234881024) | 196608, 208);
            j740.f(!z, null, bpa.f(uq50.o0(100, 0, lr6Var, 2), 2), bpa.g(uq50.o0(100, 0, lr6Var, 2), 2), null, szr.K(471262453, wceVar, new y3e() { // from class: vy4
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b4 = b2;
                    String str2 = str;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode3 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP3 = wceVar2.p();
                                l7l l7lVar2 = l7l.b;
                                o7l o7lVarF3 = e78.F(wceVar2, l7lVar2);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA2, ik5.g);
                                h7z.f(wceVar2, q2qVarP3, ik5.f);
                                h7z.b(wceVar2, Integer.valueOf(iHashCode3), ik5.j);
                                h7z.e(wceVar2, ik5.k);
                                h7z.f(wceVar2, o7lVarF3, ik5.d);
                                vlf vlfVar2 = vlf.u;
                                vlfVar2.t(new apy(str2), riy.Size300, l7lVar2, false, Boolean.FALSE, new tbi(0, qbi.b, 0), null, null, null, null, 0, 0, null, 0, wceVar2, 25008, 0, 32712);
                                cpy cpyVar3 = cpyVar;
                                if (cpyVar3 == null) {
                                    wceVar2.F0(-1607824446);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(-1607824445);
                                    mx8 mx8Var2 = zfx.a;
                                    vlfVar2.I(cpyVar3, null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
                                    wceVar2.w(false);
                                }
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                o7l o7lVarF0 = ut3.F0(l7l.b, yg8.w(wceVar3, R.dimen.space_300));
                                x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar3, 0);
                                int iHashCode4 = Long.hashCode(wceVar3.T);
                                q2q q2qVarP4 = wceVar3.p();
                                o7l o7lVarF4 = e78.F(wceVar3, o7lVarF0);
                                jk5.j0.getClass();
                                vuh vuhVar3 = ik5.b;
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar3);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, x05VarA3, ik5.g);
                                h7z.f(wceVar3, q2qVarP4, ik5.f);
                                h7z.b(wceVar3, Integer.valueOf(iHashCode4), ik5.j);
                                h7z.e(wceVar3, ik5.k);
                                h7z.f(wceVar3, o7lVarF4, ik5.d);
                                vlf vlfVar3 = vlf.u;
                                vlfVar3.y(new apy(str2), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar3, 24576, 0, 1006);
                                cpy cpyVar4 = cpyVar;
                                if (cpyVar4 == null) {
                                    wceVar3.F0(-866427690);
                                    wceVar3.w(false);
                                } else {
                                    wceVar3.F0(-866427689);
                                    mx8 mx8Var3 = zfx.a;
                                    vlfVar3.I(cpyVar4, null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                                    wceVar3.w(false);
                                }
                                wceVar3.w(true);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 1572870, 18);
            wceVar.w(true);
            cpyVar2 = cpyVar;
            j740.b(y05.a, z, null, bpa.f(uq50.o0(100, 0, lr6Var, 2), 2).a(bpa.e(null, null, 15)), bpa.g(uq50.o0(100, 0, lr6Var, 2), 2).a(bpa.l(null, null, 15)), null, szr.K(-235732007, wceVar, new y3e() { // from class: vy4
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b4 = b3;
                    String str2 = str;
                    switch (b4) {
                        case 0:
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
                                int iHashCode3 = Long.hashCode(wceVar2.T);
                                q2q q2qVarP3 = wceVar2.p();
                                l7l l7lVar2 = l7l.b;
                                o7l o7lVarF3 = e78.F(wceVar2, l7lVar2);
                                jk5.j0.getClass();
                                vuh vuhVar2 = ik5.b;
                                wceVar2.J0();
                                if (wceVar2.S) {
                                    wceVar2.o(vuhVar2);
                                } else {
                                    wceVar2.U0();
                                }
                                h7z.f(wceVar2, x05VarA2, ik5.g);
                                h7z.f(wceVar2, q2qVarP3, ik5.f);
                                h7z.b(wceVar2, Integer.valueOf(iHashCode3), ik5.j);
                                h7z.e(wceVar2, ik5.k);
                                h7z.f(wceVar2, o7lVarF3, ik5.d);
                                vlf vlfVar2 = vlf.u;
                                vlfVar2.t(new apy(str2), riy.Size300, l7lVar2, false, Boolean.FALSE, new tbi(0, qbi.b, 0), null, null, null, null, 0, 0, null, 0, wceVar2, 25008, 0, 32712);
                                cpy cpyVar3 = cpyVar2;
                                if (cpyVar3 == null) {
                                    wceVar2.F0(-1607824446);
                                    wceVar2.w(false);
                                } else {
                                    wceVar2.F0(-1607824445);
                                    mx8 mx8Var2 = zfx.a;
                                    vlfVar2.I(cpyVar3, null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
                                    wceVar2.w(false);
                                }
                                wceVar2.w(true);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            rk5 rk5Var3 = (rk5) obj2;
                            int iIntValue2 = ((Integer) obj3).intValue();
                            ((od1) obj).getClass();
                            wce wceVar3 = (wce) rk5Var3;
                            if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                                o7l o7lVarF0 = ut3.F0(l7l.b, yg8.w(wceVar3, R.dimen.space_300));
                                x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar3, 0);
                                int iHashCode4 = Long.hashCode(wceVar3.T);
                                q2q q2qVarP4 = wceVar3.p();
                                o7l o7lVarF4 = e78.F(wceVar3, o7lVarF0);
                                jk5.j0.getClass();
                                vuh vuhVar3 = ik5.b;
                                wceVar3.J0();
                                if (wceVar3.S) {
                                    wceVar3.o(vuhVar3);
                                } else {
                                    wceVar3.U0();
                                }
                                h7z.f(wceVar3, x05VarA3, ik5.g);
                                h7z.f(wceVar3, q2qVarP4, ik5.f);
                                h7z.b(wceVar3, Integer.valueOf(iHashCode4), ik5.j);
                                h7z.e(wceVar3, ik5.k);
                                h7z.f(wceVar3, o7lVarF4, ik5.d);
                                vlf vlfVar3 = vlf.u;
                                vlfVar3.y(new apy(str2), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar3, 24576, 0, 1006);
                                cpy cpyVar4 = cpyVar2;
                                if (cpyVar4 == null) {
                                    wceVar3.F0(-866427690);
                                    wceVar3.w(false);
                                } else {
                                    wceVar3.F0(-866427689);
                                    mx8 mx8Var3 = zfx.a;
                                    vlfVar3.I(cpyVar4, null, null, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 998);
                                    wceVar3.w(false);
                                }
                                wceVar3.w(true);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 1572870 | ((i5 >> 3) & SyslogConstants.LOG_ALERT), 18);
            wceVar = wceVar;
            r(null, wceVar, 0);
            wceVar.w(true);
        } else {
            cpyVar2 = cpyVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wy4(str, function0, z, cpyVar2, i2);
        }
    }

    public static tb20 z(int i2, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return new seh();
        }
        int i3 = i2 % 3;
        List listB0 = CollectionsKt.B0(list, new qeh(i3, (byte) 1));
        int size = listB0.size() / 2;
        double dB = ((xeh) listB0.get(size)).b(i3);
        while (size > 0 && ((xeh) listB0.get(size - 1)).b(i3) == dB) {
            size--;
        }
        int i4 = i2 + 1;
        return new ueh(z(i4, listB0.subList(0, size)), (xeh) listB0.get(size), i3, z(i4, listB0.subList(size + 1, listB0.size())));
    }

    public abstract boolean x(Object obj, Object obj2);

    public abstract boolean y(Object obj, Object obj2);
}
