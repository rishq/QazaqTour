package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.spi.ComponentTracker;
import com.qazaqtour.qazaqtour.R;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gsv implements tl6, px5, sjj, sg5, taz, abt, z530, nup, ac, i42, ur3, aj6 {
    public static f26 q;
    public final /* synthetic */ byte b;
    public static final gsv c = new gsv(0);
    public static final long[] d = {300000, 900000, ComponentTracker.DEFAULT_TIMEOUT, CoreConstants.MILLIS_IN_ONE_HOUR, 21600000, 43200000, CoreConstants.MILLIS_IN_ONE_DAY, 172800000, 259200000, CoreConstants.MILLIS_IN_ONE_WEEK, 1209600000, 1814400000, 2419200000L, 5184000000L, 7776000000L, 10368000000L, 12960000000L, 15552000000L, 31536000000L};
    public static final gsv e = new gsv(1);
    public static final gsv f = new gsv(2);
    public static final gsv g = new gsv(3);
    public static final pp8 h = new pp8();
    public static final gsv i = new gsv(5);
    public static final gsv j = new gsv(6);
    public static final gsv k = new gsv(7);
    public static final gsv l = new gsv(8);
    public static final orj m = new orj();
    public static final gsv n = new gsv(11);
    public static final gsv o = new gsv(12);
    public static final gsv p = new gsv(HttpConstants.CR);
    public static final gsv r = new gsv(14);
    public static final gsv s = new gsv(17);
    public static final gsv t = new gsv(18);
    public static final gsv u = new gsv(19);
    public static final gsv v = new gsv(20);
    public static final /* synthetic */ gsv w = new gsv(21);

    public /* synthetic */ gsv(byte b) {
        this.b = b;
    }

    public static Integer A(tfg tfgVar, n3l n3lVar) {
        double d2 = n3lVar.a;
        Iterator it = CollectionsKt.R0(tfgVar, 2, 1, false).iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            List list = (List) it.next();
            f3l f3lVar = (f3l) list.get(0);
            f3l f3lVar2 = (f3l) list.get(1);
            if (Double.compare(f3lVar.a(), d2) <= 0 && Double.compare(f3lVar2.a(), d2) > 0) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 <= -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf;
        }
        int size = tfgVar.size() - 1;
        Integer numValueOf2 = Integer.valueOf(size);
        if (size > -1) {
            return numValueOf2;
        }
        return null;
    }

    public static sy0 B(llw llwVar) {
        if (llwVar instanceof blw) {
            return new gmw(kh0.ExploreTab, Long.valueOf(((blw) llwVar).a));
        }
        if (llwVar instanceof clw) {
            return new gmw(kh0.SeeAllPage, Long.valueOf(((clw) llwVar).a));
        }
        if (llwVar.equals(dlw.a)) {
            return new hmw(kh0.ExploreTab);
        }
        if (llwVar instanceof hlw) {
            hlw hlwVar = (hlw) llwVar;
            return new mmw(kh0.ExploreTab, Long.valueOf(hlwVar.a), String.valueOf(hlwVar.b));
        }
        if (llwVar instanceof ilw) {
            ilw ilwVar = (ilw) llwVar;
            return new mmw(kh0.SeeAllPage, Long.valueOf(ilwVar.a), String.valueOf(ilwVar.b));
        }
        if (llwVar instanceof elw) {
            return new imw(((elw) llwVar).a);
        }
        if (llwVar instanceof klw) {
            return new nmw(String.valueOf(((klw) llwVar).a));
        }
        if (llwVar instanceof jlw) {
            return new rlw(String.valueOf(((jlw) llwVar).a));
        }
        if (llwVar instanceof flw) {
            it0 it0Var = it0.CellularDataNotAllowed;
            List list = ((flw) llwVar).a;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
            return new jmw(it0Var, arrayList);
        }
        if (!(llwVar instanceof glw)) {
            k530.a();
            return null;
        }
        it0 it0Var2 = it0.NetworkUnavailable;
        List list2 = ((glw) llwVar).a;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(String.valueOf(((Number) it2.next()).longValue()));
        }
        return new jmw(it0Var2, arrayList2);
    }

    public static Object C(List list) {
        list.getClass();
        try {
            ect ectVar = gct.c;
            List<ara> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (ara araVar : list2) {
                long j2 = araVar.e;
                long j3 = araVar.c;
                String str = araVar.d;
                str.getClass();
                arrayList.add(new rdp(j2, new qdp(j3, str), ""));
            }
            return new qip(arrayList);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static hm10 s(int i2, String str, List list, Function1 function1) {
        Object objM;
        char c2;
        char c3;
        xoy xoyVar;
        voy voyVar;
        voy voyVar2;
        char c4 = 1;
        char c5 = 0;
        boolean z = (i2 & 16) == 0;
        list.getClass();
        str.getClass();
        List<y20> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (y20 y20Var : list2) {
            String strA = y20Var.a();
            boolean z2 = y20Var instanceof e20;
            if (z2) {
                e20 e20Var = (e20) y20Var;
                apy apyVar = new apy(e20Var.b.b.c);
                apy apyVar2 = new apy(e20Var.c.c);
                apy apyVar3 = new apy(mri.J(e20Var, z));
                cpy[] cpyVarArr = new cpy[3];
                cpyVarArr[c5] = apyVar;
                cpyVarArr[c4] = apyVar2;
                cpyVarArr[2] = apyVar3;
                objM = new voy(R.string.mod_upsell_select_plan_discount_pricing, cpyVarArr);
            } else {
                objM = qri.M(y20Var, function1);
            }
            y20.Companion.getClass();
            nnx nnxVarC = b20.c(y20Var.a());
            mnx mnxVar = mnx.INSTANCE;
            if (!Intrinsics.f(nnxVarC, mnxVar) && !Intrinsics.f(nnxVarC, lnx.INSTANCE)) {
                k530.a();
                return null;
            }
            i1r i1rVarZ = chj.Z(b20.c(y20Var.a()));
            if (z2) {
                e20 e20Var2 = (e20) y20Var;
                m10 m10Var = e20Var2.b;
                c2 = c4;
                n20 n20Var = e20Var2.c;
                nnx nnxVarC2 = b20.c(e20Var2.a);
                c3 = c5;
                if (Intrinsics.f(nnxVarC2, lnx.INSTANCE)) {
                    apy apyVar4 = new apy(n20Var.c);
                    apy apyVar5 = new apy(m10Var.b.c);
                    cpy[] cpyVarArr2 = new cpy[2];
                    cpyVarArr2[c3] = apyVar4;
                    cpyVarArr2[c2] = apyVar5;
                    voyVar2 = new voy(R.string.mod_upsell_select_plan_peak_pricing_reminder, cpyVarArr2);
                } else {
                    if (!Intrinsics.f(nnxVarC2, mnxVar)) {
                        k530.a();
                        return null;
                    }
                    apy apyVar6 = new apy(n20Var.c);
                    apy apyVar7 = new apy(m10Var.b.c);
                    cpy[] cpyVarArr3 = new cpy[2];
                    cpyVarArr3[c3] = apyVar6;
                    cpyVarArr3[c2] = apyVar7;
                    voyVar2 = new voy(R.string.mod_upsell_select_plan_plus_pricing_reminder, cpyVarArr3);
                }
                xoyVar = null;
                voyVar = voyVar2;
            } else {
                c2 = c4;
                c3 = c5;
                xoyVar = null;
                voyVar = null;
            }
            arrayList.add(new gm10(strA, objM, xoyVar, i1rVarZ, voyVar));
            c4 = c2;
            c5 = c3;
        }
        return new hm10(str, arrayList);
    }

    public static final void x(Context context, String str, String str2) {
        Set set = qp6.a;
        if (set.contains(gsv.class)) {
            return;
        }
        try {
            context.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("fb_mobile_launch_source", "Unclassified");
            bundle.putString("fb_mobile_pckg_fp", c.t(context));
            bundle.putString("fb_mobile_app_cert_hash", eg4.K(context));
            ao1 ao1Var = new ao1(str, str2);
            y8c y8cVar = y8c.a;
            if (s620.b()) {
                ao1Var.d(bundle, "fb_mobile_activate_app");
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
            if (eo1.w() == zn1.EXPLICIT_ONLY || set.contains(ao1Var)) {
                return;
            }
            try {
                an1 an1Var = fn1.a;
                fn1.c(ajd.EXPLICIT);
            } catch (Throwable th) {
                qp6.a(ao1Var, th);
            }
        } catch (Throwable th2) {
            qp6.a(gsv.class, th2);
        }
    }

    public static final void z(String str, uy2 uy2Var, String str2) {
        Set set = qp6.a;
        if (set.contains(gsv.class) || uy2Var == null) {
            return;
        }
        try {
            Long l2 = (Long) uy2Var.e;
            long jLongValue = 0;
            if (l2 == null) {
                l2 = 0L;
            }
            long jLongValue2 = l2.longValue();
            gsv gsvVar = c;
            if (jLongValue2 < 0) {
                gsvVar.y();
                jLongValue2 = 0;
            }
            Long l3 = (Long) uy2Var.b;
            Long l4 = (Long) uy2Var.c;
            long jLongValue3 = l4 == null ? 0L : l4.longValue() - l3.longValue();
            if (jLongValue3 < 0) {
                gsvVar.y();
                jLongValue3 = 0;
            }
            Bundle bundle = new Bundle();
            bundle.putInt("fb_mobile_app_interruptions", uy2Var.a);
            Locale locale = Locale.ROOT;
            int i2 = 0;
            if (!set.contains(gsv.class)) {
                int i3 = 0;
                while (true) {
                    try {
                        long[] jArr = d;
                        if (i3 >= 19 || jArr[i3] >= jLongValue2) {
                            break;
                        } else {
                            i3++;
                        }
                    } catch (Throwable th) {
                        qp6.a(gsv.class, th);
                    }
                }
                i2 = i3;
            }
            bundle.putString("fb_mobile_time_between_sessions", String.format(locale, "session_quanta_%d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1)));
            evt evtVar = (evt) uy2Var.f;
            bundle.putString("fb_mobile_launch_source", evtVar == null ? "Unclassified" : evtVar.toString());
            Long l5 = (Long) uy2Var.c;
            if (l5 != null) {
                jLongValue = l5.longValue();
            }
            bundle.putLong("_logTime", jLongValue / 1000);
            ao1 ao1Var = new ao1(str, str2);
            double d2 = jLongValue3 / 1000.0d;
            y8c y8cVar = y8c.a;
            if (!s620.b() || qp6.a.contains(ao1Var)) {
                return;
            }
            try {
                ao1Var.e("fb_mobile_deactivate_app", Double.valueOf(d2), bundle, false, oi.b());
            } catch (Throwable th2) {
                qp6.a(ao1Var, th2);
            }
        } catch (Throwable th3) {
            qp6.a(gsv.class, th3);
        }
    }

    @Override // defpackage.tl6
    public Object Q(Object obj) {
        switch (this.b) {
            case 2:
                ((pbt) obj).close();
                return null;
            default:
                return Boolean.valueOf(((pbt) obj).string());
        }
    }

    @Override // defpackage.ur3
    public byte[] a(byte[] bArr, int i2, int i3) {
        return Arrays.copyOfRange(bArr, i2, i3 + i2);
    }

    @Override // defpackage.sjj
    public rjj build() {
        return h;
    }

    @Override // defpackage.aj6
    public qi6 d() {
        ri6 ri6VarCurrent = ri6.current();
        ri6VarCurrent.getClass();
        return new si6(ri6VarCurrent);
    }

    @Override // defpackage.i42
    public void f(j39 j39Var, int i2, int[] iArr, huh huhVar, int[] iArr2) {
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < length) {
            int i6 = iArr[i3];
            iArr2[i4] = i5;
            i5 += i6;
            i3++;
            i4++;
        }
    }

    @Override // defpackage.abt
    public iat g(iat iatVar, bbo bboVar) {
        switch (this.b) {
            case 19:
                return iatVar;
            default:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ((Bitmap) iatVar.get()).compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                iatVar.c();
                return new zc1(byteArrayOutputStream.toByteArray());
        }
    }

    @Override // defpackage.taz
    public paz h(String str, String str2, String str3) {
        str.getClass();
        return i6n.a;
    }

    @Override // defpackage.z530
    public v530 i(ContextWrapper contextWrapper, k39 k39Var) {
        jj3 jj3Var;
        Context baseContext = contextWrapper;
        while (true) {
            if (!(baseContext instanceof ContextWrapper)) {
                baseContext = contextWrapper;
                break;
            }
            if ((baseContext instanceof Activity) || (baseContext instanceof InputMethodService)) {
                break;
            }
            ContextWrapper contextWrapper2 = (ContextWrapper) baseContext;
            if (contextWrapper2.getBaseContext() == null) {
                break;
            }
            baseContext = contextWrapper2.getBaseContext();
            baseContext.getClass();
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            jj3.c0.getClass();
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                jj3Var = kj3.b;
            } else {
                jj3Var = i2 >= 29 ? evg.f : chg.e;
            }
            return new v530(new fj3(jj3Var.a(activity)), k39Var.h(activity));
        }
        if (!(baseContext instanceof InputMethodService) && !(baseContext instanceof Application)) {
            k530.l("Must provide a UiContext or Application Context");
            return null;
        }
        Object systemService = contextWrapper.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        defaultDisplay.getClass();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new v530(new Rect(0, 0, point.x, point.y), k39Var.h(contextWrapper));
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        Object objC = lxcVar.c(new ftr(fa10.class, Executor.class));
        objC.getClass();
        return oo3.J((Executor) objC);
    }

    @Override // defpackage.aj6
    public ej6 k() {
        return new fj6(new zl8("embrace-span-key"));
    }

    public void l(String str, float f2, Function0 function0, gh5 gh5Var, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(556866481);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str != null ? new qdg(str) : null) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.e(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.e(72.0f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(gh5Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            o7l o7lVarB = phw.b(ut3.u0(phw.e(o7lVar, 1.0f), czg.Min), 0.0f, 72.0f, 1);
            boolean z = (i3 & 7168) == 2048;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 27);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarB, false, null, null, (Function0) objO0, 15);
            owt owtVarB = pwt.b(12.0f);
            mx8 mx8Var = zfx.a;
            wceVar = wceVar2;
            eo1.b(o7lVarC, owtVarB, py8.d.d(wceVar2), 0L, null, f2, szr.K(-994859756, wceVar2, new dfp(str, gh5Var)), wceVar, ((i3 << 12) & 458752) | 1572864, 24);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new efp(this, str, f2, function0, gh5Var, o7lVar, i2);
        }
    }

    public void m(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        wce wceVar;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(628330659);
        int i3 = (wceVar2.j(function0) ? 4 : 2) | i2 | (wceVar2.j(function1) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function2) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar = wceVar2;
            ss4.i.a(new bpy(R.string.area_download_dialog_cancel_downloaded_area_title), new tb60(new bpy(R.string.area_download_dialog_cancel_downloaded_area_confirm_button), function0), new tb60(new bpy(R.string.area_download_dialog_cancel_downloaded_area_cancel_button), function1), null, null, new bpy(R.string.area_download_dialog_cancel_downloaded_area_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 6, 856);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) this, (Object) function0, (Object) function1, (Object) function2, i2, (byte) 0);
        }
    }

    public void n(ffp ffpVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        ffpVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(51307036);
        int i3 = (wceVar.h(ffpVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z = false;
            String str = ffpVar.b;
            float fM569getElevationD9Ej5fM = ffpVar.d.m569getElevationD9Ej5fM();
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            if ((i3 & 14) == 4) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new zd1(function1, ffpVar, b);
                wceVar.R0(objO0);
            }
            l(str, fM569getElevationD9Ej5fM, (Function0) objO0, szr.K(364434426, wceVar, new w5l(ffpVar, (byte) 24)), o7lVar, wceVar, ((i3 << 9) & 458752) | 1597440);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) this, (Object) ffpVar, (Object) function1, (Object) o7lVar, i2, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:45:0x0095  */
    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    public void o(gfp gfpVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        boolean z;
        o7l o7lVar3;
        f6s f6sVarE;
        o7l o7lVar4;
        int i5;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(63230467);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(gfpVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.j(function0) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (wceVar.h(this)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                if (i6 != 0) {
                    o7lVar4 = l7l.b;
                } else {
                    o7lVar4 = o7lVar2;
                }
                int i7 = ((i4 << 6) & 7168) | 24576;
                int i8 = i4 << 9;
                l(gfpVar.a, ma4.Subtle.m569getElevationD9Ej5fM(), function0, doj.f, o7lVar4, wceVar, i7 | (458752 & i8) | (i8 & 3670016));
                o7lVar3 = o7lVar4;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new oq4((Object) this, (Object) gfpVar, (Object) function0, o7lVar3, i2, i3, (byte) 7);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        if ((i2 & 3072) == 0) {
            if (wceVar.h(this)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            if (i6 != 0) {
                o7lVar4 = l7l.b;
            } else {
                o7lVar4 = o7lVar2;
            }
            int i9 = ((i4 << 6) & 7168) | 24576;
            int i10 = i4 << 9;
            l(gfpVar.a, ma4.Subtle.m569getElevationD9Ej5fM(), function0, doj.f, o7lVar4, wceVar, i9 | (458752 & i10) | (i10 & 3670016));
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq4((Object) this, (Object) gfpVar, (Object) function0, o7lVar3, i2, i3, (byte) 7);
        }
    }

    public void p(String str, zz1 zz1Var, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        int i3;
        Function0 function3;
        wce wceVar;
        cpy bpyVar;
        str.getClass();
        zz1Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-54869107);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.f(zz1Var.ordinal()) ? 32 : 16;
        }
        int i4 = i3 | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            function3 = function2;
            i4 |= wceVar2.j(function3) ? 16384 : 8192;
        } else {
            function3 = function2;
        }
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            ss4 ss4Var = ss4.i;
            bpy bpyVar2 = new bpy(zz1Var.getTitleText());
            int i5 = a02.a[zz1Var.ordinal()];
            if (i5 == 1) {
                bpyVar = new bpy(zz1Var.getDescriptionText());
            } else if (i5 == 2) {
                bpyVar = dpy.e(zz1Var.getDescriptionText(), new apy(str));
            } else {
                if (i5 != 3) {
                    k530.a();
                    return;
                }
                bpyVar = new bpy(zz1Var.getDescriptionText());
            }
            wceVar = wceVar2;
            ss4Var.a(bpyVar2, new tb60(new bpy(zz1Var.getPrimaryButtonText()), function0), new tb60(new bpy(zz1Var.getSecondaryButtonText()), function1), null, null, bpyVar, null, function3, null, null, wceVar, (i4 << 9) & 29360128, 6, 856);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) this, (Object) str, (Object) zz1Var, (Object) function0, (Object) function1, (Object) function2, i2, (byte) 1);
        }
    }

    public void q(Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i2) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(428430929);
        int i3 = i2 | (wceVar.j(function0) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ss4.i.a(new bpy(R.string.area_download_dialog_retry_download_title), new tb60(new bpy(R.string.area_download_dialog_retry_download_confirm_button), function0), new tb60(new bpy(R.string.area_download_dialog_retry_download_cancel_button), function1), null, null, new bpy(R.string.area_download_dialog_retry_download_description), null, function2, null, null, wceVar, (i3 << 15) & 29360128, 6, 856);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oa((Object) this, function0, (b4e) function1, (Object) function2, i2, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public void r(final int i2, final owt owtVar, o7l o7lVar, rk5 rk5Var, final int i3, final int i4) {
        final o7l o7lVar2;
        boolean z;
        f6s f6sVarE;
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1418720395);
        int i5 = (wceVar.f(i2) ? 4 : 2) | i3 | (wceVar.h(owtVar) ? 32 : 16);
        int i6 = i4 & 4;
        if (i6 == 0) {
            if ((i3 & 384) == 0) {
                o7lVar2 = o7lVar;
                i5 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i5 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i5 & 1, z)) {
                if (i6 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                b2p b2pVarO0 = cn3.o0(i2, wceVar, i5 & 14);
                yh6 yh6Var = ofj.g;
                float f2 = xbg.a;
                oo3.h(b2pVarO0, null, hzg.i(phw.o(o7lVar3, 30.0f, 40.0f), owtVar), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: wbg
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        this.b.r(i2, owtVar, o7lVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                        return Unit.a;
                    }
                };
            }
        }
        i5 |= 384;
        o7lVar2 = o7lVar;
        if ((i5 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i5 & 1, z)) {
            if (i6 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            b2p b2pVarO1 = cn3.o0(i2, wceVar, i5 & 14);
            yh6 yh6Var2 = ofj.g;
            float f3 = xbg.a;
            oo3.h(b2pVarO1, null, hzg.i(phw.o(o7lVar3, 30.0f, 40.0f), owtVar), null, yh6Var2, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: wbg
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    this.b.r(i2, owtVar, o7lVar2, (rk5) obj, p45.i0(i3 | 1), i4);
                    return Unit.a;
                }
            };
        }
    }

    @Override // defpackage.aj6
    public qi6 root() {
        ri6 ri6VarRoot = w1i.b.root();
        ri6VarRoot.getClass();
        return new si6(ri6VarRoot);
    }

    public String t(Context context) {
        if (!qp6.a.contains(this)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                String strJ = Intrinsics.j(packageManager.getPackageInfo(context.getPackageName(), 0).versionName, "PCKGCHKSUM;");
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0);
                String string = sharedPreferences.getString(strJ, null);
                if (string != null && string.length() == 32) {
                    return string;
                }
                String strY = pjf.y(context);
                if (strY == null) {
                    strY = pjf.x(packageManager.getApplicationInfo(context.getPackageName(), 0).sourceDir);
                }
                sharedPreferences.edit().putString(strJ, strY).apply();
                return strY;
            } catch (Exception unused) {
            } catch (Throwable th) {
                qp6.a(this, th);
            }
        }
        return null;
    }

    public String toString() {
        switch (this.b) {
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return "AbsoluteArrangement#Left";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    /* JADX WARN: Code duplicated, block: B:57:0x016c  */
    /* JADX WARN: Code duplicated, block: B:60:0x019b  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0205  */
    /* JADX WARN: Code duplicated, block: B:65:0x0209  */
    /* JADX WARN: Code duplicated, block: B:68:0x022c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0239  */
    /* JADX WARN: Code duplicated, block: B:74:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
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
    public void u(Function0 function0, o7l o7lVar, int i2, String str, rk5 rk5Var, int i3, int i4) {
        int i5;
        int i6;
        String str2;
        int i7;
        boolean z;
        o7l o7lVar2;
        String str3;
        int i8;
        f6s f6sVarE;
        String str4;
        ArrayList arrayList;
        String strB0;
        vuh vuhVar;
        boolean zH;
        Object objO0;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1485858141);
        int i9 = (i3 & 6) == 0 ? (wceVar.j(function0) ? 4 : 2) | i3 : i3;
        int i10 = i9 | 48;
        int i11 = i4 & 4;
        if (i11 == 0) {
            if ((i3 & 384) == 0) {
                i5 = i2;
                i10 |= wceVar.f(i5) ? 256 : 128;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    str2 = str;
                    if (wceVar.h(str2)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i10 |= i7;
                }
                if ((i10 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i10 & 1, z)) {
                    if (i11 != 0) {
                        i5 = 0;
                    }
                    if (i6 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    List listJ = iz4.j(uq50.d0(wceVar, R.string.layer_menu_content_description), str4);
                    arrayList = new ArrayList();
                    for (Object obj : listJ) {
                        if (!StringsKt.T((String) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
                    zfx.b.getClass();
                    owt owtVarB = pwt.b(y29.l);
                    ka3 ka3Var = jy9.c;
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    l7l l7lVar = l7l.b;
                    o7l o7lVarF = e78.F(wceVar, l7lVar);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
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
                    float f2 = xbg.a;
                    int i12 = i10;
                    String str5 = str4;
                    o7l o7lVarC = b.c(uq50.m(hzg.i(isg.X(phw.o(l7lVar, 48.0f, 40.0f), 8.0f, owtVarB, false, 28), owtVarB), 2.0f, py8.d.d(wceVar), owtVarB), false, uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), new put(0), function0, 9);
                    zH = wceVar.h(strB0);
                    objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new zac(strB0, (byte) 17);
                        wceVar.R0(objO0);
                    }
                    o7l o7lVarC2 = u2j.C(yhv.c(o7lVarC, false, (Function1) objO0), "image_layers_button", wceVar);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode2 = Long.hashCode(wceVar.T);
                    q2q q2qVarP2 = wceVar.p();
                    o7l o7lVarF2 = e78.F(wceVar, o7lVarC2);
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
                    gsv gsvVar = k;
                    gsvVar.r(2131232346, owtVarB, null, wceVar, 3072, 4);
                    gsvVar.r(2131232533, owtVarB, ln1.q0(l7lVar, 18.0f, 0.0f, 2), wceVar, 3456, 0);
                    wceVar.w(true);
                    o7l o7lVarA = fk3.a.a(l7lVar, jy9.e);
                    float f3 = xbg.b;
                    o7l o7lVarN = phw.n(ln1.p0(o7lVarA, f3, -f3), xbg.a);
                    mok mokVarC3 = rj3.c(jy9.g, false);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC3, wa1Var);
                    h7z.f(wceVar, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF3, wa1Var4);
                    e250.y(i5, (i12 >> 6) & 14, 2, wceVar, null);
                    wceVar.w(true);
                    wceVar.w(true);
                    str3 = str5;
                    o7lVar2 = l7lVar;
                } else {
                    wceVar.w0();
                    o7lVar2 = o7lVar;
                    str3 = str2;
                }
                i8 = i5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new d07(this, function0, o7lVar2, i8, str3, i3, i4, (byte) 1);
                }
            }
            i10 |= 3072;
            str2 = str;
            if ((i10 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i10 & 1, z)) {
                if (i11 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                List listJ2 = iz4.j(uq50.d0(wceVar, R.string.layer_menu_content_description), str4);
                arrayList = new ArrayList();
                while (r5.hasNext()) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
                zfx.b.getClass();
                owt owtVarB2 = pwt.b(y29.l);
                ka3 ka3Var2 = jy9.c;
                mok mokVarC4 = rj3.c(ka3Var2, false);
                int iHashCode4 = Long.hashCode(wceVar.T);
                q2q q2qVarP4 = wceVar.p();
                l7l l7lVar2 = l7l.b;
                o7l o7lVarF4 = e78.F(wceVar, l7lVar2);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var5 = ik5.g;
                h7z.f(wceVar, mokVarC4, wa1Var5);
                wa1 wa1Var6 = ik5.f;
                h7z.f(wceVar, q2qVarP4, wa1Var6);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                wa1 wa1Var7 = ik5.j;
                h7z.b(wceVar, numValueOf2, wa1Var7);
                qa0 qa0Var2 = ik5.k;
                h7z.e(wceVar, qa0Var2);
                wa1 wa1Var8 = ik5.d;
                h7z.f(wceVar, o7lVarF4, wa1Var8);
                float f4 = xbg.a;
                int i13 = i10;
                String str6 = str4;
                o7l o7lVarC3 = b.c(uq50.m(hzg.i(isg.X(phw.o(l7lVar2, 48.0f, 40.0f), 8.0f, owtVarB2, false, 28), owtVarB2), 2.0f, py8.d.d(wceVar), owtVarB2), false, uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), new put(0), function0, 9);
                zH = wceVar.h(strB0);
                objO0 = wceVar.o0();
                if (zH) {
                    objO0 = new zac(strB0, (byte) 17);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new zac(strB0, (byte) 17);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC4 = u2j.C(yhv.c(o7lVarC3, false, (Function1) objO0), "image_layers_button", wceVar);
                mok mokVarC5 = rj3.c(ka3Var2, false);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVarC4);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC5, wa1Var5);
                h7z.f(wceVar, q2qVarP5, wa1Var6);
                u.A(iHashCode5, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF5, wa1Var8);
                gsv gsvVar2 = k;
                gsvVar2.r(2131232346, owtVarB2, null, wceVar, 3072, 4);
                gsvVar2.r(2131232533, owtVarB2, ln1.q0(l7lVar2, 18.0f, 0.0f, 2), wceVar, 3456, 0);
                wceVar.w(true);
                o7l o7lVarA2 = fk3.a.a(l7lVar2, jy9.e);
                float f5 = xbg.b;
                o7l o7lVarN2 = phw.n(ln1.p0(o7lVarA2, f5, -f5), xbg.a);
                mok mokVarC6 = rj3.c(jy9.g, false);
                int iHashCode6 = Long.hashCode(wceVar.T);
                q2q q2qVarP6 = wceVar.p();
                o7l o7lVarF6 = e78.F(wceVar, o7lVarN2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC6, wa1Var5);
                h7z.f(wceVar, q2qVarP6, wa1Var6);
                u.A(iHashCode6, wceVar, wa1Var7, wceVar, qa0Var2);
                h7z.f(wceVar, o7lVarF6, wa1Var8);
                e250.y(i5, (i13 >> 6) & 14, 2, wceVar, null);
                wceVar.w(true);
                wceVar.w(true);
                str3 = str6;
                o7lVar2 = l7lVar2;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                str3 = str2;
            }
            i8 = i5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new d07(this, function0, o7lVar2, i8, str3, i3, i4, (byte) 1);
            }
        }
        i10 = i9 | 432;
        i5 = i2;
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                str2 = str;
                if (wceVar.h(str2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i10 |= i7;
            }
            if ((i10 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i10 & 1, z)) {
                if (i11 != 0) {
                    i5 = 0;
                }
                if (i6 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                List listJ3 = iz4.j(uq50.d0(wceVar, R.string.layer_menu_content_description), str4);
                arrayList = new ArrayList();
                while (r5.hasNext()) {
                    if (!StringsKt.T((String) obj)) {
                        arrayList.add(obj);
                    }
                }
                strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
                zfx.b.getClass();
                owt owtVarB3 = pwt.b(y29.l);
                ka3 ka3Var3 = jy9.c;
                mok mokVarC7 = rj3.c(ka3Var3, false);
                int iHashCode7 = Long.hashCode(wceVar.T);
                q2q q2qVarP7 = wceVar.p();
                l7l l7lVar3 = l7l.b;
                o7l o7lVarF7 = e78.F(wceVar, l7lVar3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var9 = ik5.g;
                h7z.f(wceVar, mokVarC7, wa1Var9);
                wa1 wa1Var10 = ik5.f;
                h7z.f(wceVar, q2qVarP7, wa1Var10);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                wa1 wa1Var11 = ik5.j;
                h7z.b(wceVar, numValueOf3, wa1Var11);
                qa0 qa0Var3 = ik5.k;
                h7z.e(wceVar, qa0Var3);
                wa1 wa1Var12 = ik5.d;
                h7z.f(wceVar, o7lVarF7, wa1Var12);
                float f6 = xbg.a;
                int i14 = i10;
                String str7 = str4;
                o7l o7lVarC5 = b.c(uq50.m(hzg.i(isg.X(phw.o(l7lVar3, 48.0f, 40.0f), 8.0f, owtVarB3, false, 28), owtVarB3), 2.0f, py8.d.d(wceVar), owtVarB3), false, uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), new put(0), function0, 9);
                zH = wceVar.h(strB0);
                objO0 = wceVar.o0();
                if (zH) {
                    objO0 = new zac(strB0, (byte) 17);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new zac(strB0, (byte) 17);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC6 = u2j.C(yhv.c(o7lVarC5, false, (Function1) objO0), "image_layers_button", wceVar);
                mok mokVarC8 = rj3.c(ka3Var3, false);
                int iHashCode8 = Long.hashCode(wceVar.T);
                q2q q2qVarP8 = wceVar.p();
                o7l o7lVarF8 = e78.F(wceVar, o7lVarC6);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC8, wa1Var9);
                h7z.f(wceVar, q2qVarP8, wa1Var10);
                u.A(iHashCode8, wceVar, wa1Var11, wceVar, qa0Var3);
                h7z.f(wceVar, o7lVarF8, wa1Var12);
                gsv gsvVar3 = k;
                gsvVar3.r(2131232346, owtVarB3, null, wceVar, 3072, 4);
                gsvVar3.r(2131232533, owtVarB3, ln1.q0(l7lVar3, 18.0f, 0.0f, 2), wceVar, 3456, 0);
                wceVar.w(true);
                o7l o7lVarA3 = fk3.a.a(l7lVar3, jy9.e);
                float f7 = xbg.b;
                o7l o7lVarN3 = phw.n(ln1.p0(o7lVarA3, f7, -f7), xbg.a);
                mok mokVarC9 = rj3.c(jy9.g, false);
                int iHashCode9 = Long.hashCode(wceVar.T);
                q2q q2qVarP9 = wceVar.p();
                o7l o7lVarF9 = e78.F(wceVar, o7lVarN3);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC9, wa1Var9);
                h7z.f(wceVar, q2qVarP9, wa1Var10);
                u.A(iHashCode9, wceVar, wa1Var11, wceVar, qa0Var3);
                h7z.f(wceVar, o7lVarF9, wa1Var12);
                e250.y(i5, (i14 >> 6) & 14, 2, wceVar, null);
                wceVar.w(true);
                wceVar.w(true);
                str3 = str7;
                o7lVar2 = l7lVar3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                str3 = str2;
            }
            i8 = i5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new d07(this, function0, o7lVar2, i8, str3, i3, i4, (byte) 1);
            }
        }
        i10 |= 3072;
        str2 = str;
        if ((i10 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i10 & 1, z)) {
            if (i11 != 0) {
                i5 = 0;
            }
            if (i6 != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            List listJ4 = iz4.j(uq50.d0(wceVar, R.string.layer_menu_content_description), str4);
            arrayList = new ArrayList();
            while (r5.hasNext()) {
                if (!StringsKt.T((String) obj)) {
                    arrayList.add(obj);
                }
            }
            strB0 = CollectionsKt.b0(arrayList, null, null, null, null, 63);
            zfx.b.getClass();
            owt owtVarB4 = pwt.b(y29.l);
            ka3 ka3Var4 = jy9.c;
            mok mokVarC10 = rj3.c(ka3Var4, false);
            int iHashCode10 = Long.hashCode(wceVar.T);
            q2q q2qVarP10 = wceVar.p();
            l7l l7lVar4 = l7l.b;
            o7l o7lVarF10 = e78.F(wceVar, l7lVar4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var13 = ik5.g;
            h7z.f(wceVar, mokVarC10, wa1Var13);
            wa1 wa1Var14 = ik5.f;
            h7z.f(wceVar, q2qVarP10, wa1Var14);
            Integer numValueOf4 = Integer.valueOf(iHashCode10);
            wa1 wa1Var15 = ik5.j;
            h7z.b(wceVar, numValueOf4, wa1Var15);
            qa0 qa0Var4 = ik5.k;
            h7z.e(wceVar, qa0Var4);
            wa1 wa1Var16 = ik5.d;
            h7z.f(wceVar, o7lVarF10, wa1Var16);
            float f8 = xbg.a;
            int i15 = i10;
            String str8 = str4;
            o7l o7lVarC7 = b.c(uq50.m(hzg.i(isg.X(phw.o(l7lVar4, 48.0f, 40.0f), 8.0f, owtVarB4, false, 28), owtVarB4), 2.0f, py8.d.d(wceVar), owtVarB4), false, uq50.d0(wceVar, R.string.tile_layer_selector_title_plural), new put(0), function0, 9);
            zH = wceVar.h(strB0);
            objO0 = wceVar.o0();
            if (zH) {
                objO0 = new zac(strB0, (byte) 17);
                wceVar.R0(objO0);
            } else {
                objO0 = new zac(strB0, (byte) 17);
                wceVar.R0(objO0);
            }
            o7l o7lVarC8 = u2j.C(yhv.c(o7lVarC7, false, (Function1) objO0), "image_layers_button", wceVar);
            mok mokVarC11 = rj3.c(ka3Var4, false);
            int iHashCode11 = Long.hashCode(wceVar.T);
            q2q q2qVarP11 = wceVar.p();
            o7l o7lVarF11 = e78.F(wceVar, o7lVarC8);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC11, wa1Var13);
            h7z.f(wceVar, q2qVarP11, wa1Var14);
            u.A(iHashCode11, wceVar, wa1Var15, wceVar, qa0Var4);
            h7z.f(wceVar, o7lVarF11, wa1Var16);
            gsv gsvVar4 = k;
            gsvVar4.r(2131232346, owtVarB4, null, wceVar, 3072, 4);
            gsvVar4.r(2131232533, owtVarB4, ln1.q0(l7lVar4, 18.0f, 0.0f, 2), wceVar, 3456, 0);
            wceVar.w(true);
            o7l o7lVarA4 = fk3.a.a(l7lVar4, jy9.e);
            float f9 = xbg.b;
            o7l o7lVarN4 = phw.n(ln1.p0(o7lVarA4, f9, -f9), xbg.a);
            mok mokVarC12 = rj3.c(jy9.g, false);
            int iHashCode12 = Long.hashCode(wceVar.T);
            q2q q2qVarP12 = wceVar.p();
            o7l o7lVarF12 = e78.F(wceVar, o7lVarN4);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC12, wa1Var13);
            h7z.f(wceVar, q2qVarP12, wa1Var14);
            u.A(iHashCode12, wceVar, wa1Var15, wceVar, qa0Var4);
            h7z.f(wceVar, o7lVarF12, wa1Var16);
            e250.y(i5, (i15 >> 6) & 14, 2, wceVar, null);
            wceVar.w(true);
            wceVar.w(true);
            str3 = str8;
            o7lVar2 = l7lVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            str3 = str2;
        }
        i8 = i5;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d07(this, function0, o7lVar2, i8, str3, i3, i4, (byte) 1);
        }
    }

    @Override // defpackage.nup
    public Object v(ict ictVar) {
        return Integer.valueOf(((h250) ictVar).c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v25 */
    public void w(final q0k q0kVar, final Function0 function0, final ks ksVar, o7l o7lVar, Function1 function1, fp9 fp9Var, float f2, rk5 rk5Var, final int i2, final int i3) {
        o7l o7lVar2;
        int i4;
        Function1 function2;
        int i5;
        int i6;
        float f3;
        int i7;
        fp9 fp9Var2;
        wce wceVar;
        f6s f6sVarE;
        Function2 function3;
        final Function1 function4;
        uhl uhlVar;
        Object q93Var;
        uhl uhlVar2;
        ?? r1;
        Window window;
        q0k q0kVar2;
        vlf vlfVar = vlf.t;
        function0.getClass();
        ksVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-18524348);
        int i8 = i2 | (wceVar2.h(q0kVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.h(ksVar) ? 256 : 128);
        int i9 = i3 & 8;
        if (i9 != 0) {
            i4 = i8 | 3072;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i8 | (wceVar2.h(o7lVar2) ? 2048 : 1024);
        }
        int i10 = i3 & 16;
        if (i10 != 0) {
            i5 = i4 | 24576;
            function2 = function1;
        } else {
            function2 = function1;
            i5 = i4 | (wceVar2.j(function2) ? 16384 : 8192);
        }
        int i11 = i3 & 32;
        if (i11 != 0) {
            i6 = i5 | 196608;
        } else {
            i6 = i5 | (wceVar2.h(fp9Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        }
        int i12 = i3 & 64;
        if (i12 != 0) {
            i7 = i6 | 1572864;
            f3 = f2;
        } else {
            f3 = f2;
            i7 = i6 | (wceVar2.e(f3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        if (wceVar2.t0(i7 & 1, (i7 & 599187) != 599186)) {
            final o7l o7lVar3 = i9 != 0 ? l7l.b : o7lVar2;
            pk5 pk5Var = qk5.a;
            if (i10 != 0) {
                Object objO0 = wceVar2.o0();
                Object obj = objO0;
                if (objO0 == pk5Var) {
                    cpg cpgVar = new cpg((byte) 15);
                    wceVar2.R0(cpgVar);
                    obj = cpgVar;
                }
                function4 = (Function1) obj;
            } else {
                function4 = function2;
            }
            final fp9 fp9Var3 = i11 != 0 ? null : fp9Var;
            if (i12 != 0) {
                f3 = 0.0f;
            }
            boolean z = q0kVar != null;
            Object objO1 = wceVar2.o0();
            Object obj2 = objO1;
            if (objO1 == pk5Var) {
                kqw kqwVarD = androidx.compose.runtime.b.d(q0kVar, vlfVar);
                wceVar2.R0(kqwVarD);
                obj2 = kqwVarD;
            }
            uhl uhlVar3 = (uhl) obj2;
            boolean z2 = (i7 & 14) == 4;
            Object objO2 = wceVar2.o0();
            Object obj3 = objO2;
            if (z2 || objO2 == pk5Var) {
                y2e y2eVar = new y2e((Object) q0kVar, (Object) uhlVar3, (byte) 25);
                wceVar2.R0(y2eVar);
                obj3 = y2eVar;
            }
            wceVar2.l0((Function0) obj3);
            Object objO3 = wceVar2.o0();
            Object obj4 = objO3;
            if (objO3 == pk5Var) {
                kqw kqwVarD2 = androidx.compose.runtime.b.d(Boolean.FALSE, vlfVar);
                wceVar2.R0(kqwVarD2);
                obj4 = kqwVarD2;
            }
            uhl uhlVar4 = (uhl) obj4;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i13 = i7;
            boolean zI = wceVar2.i(z) | ((i7 & 896) == 256);
            Object objO4 = wceVar2.o0();
            if (zI || objO4 == pk5Var) {
                uhlVar = uhlVar4;
                uhlVar2 = uhlVar3;
                r1 = 0;
                window = null;
                q93Var = new q93(z, (Object) ksVar, (Object) uhlVar, (Continuation) (false ? 1 : 0), (byte) 6);
                wceVar2.R0(q93Var);
            } else {
                uhlVar2 = uhlVar3;
                r1 = 0;
                uhlVar = uhlVar4;
                q93Var = objO4;
                window = null;
            }
            isg.k(wceVar2, boolValueOf, (Function2) q93Var);
            uhl uhlVarN0 = al6.N0(function4, wceVar2);
            yg8.b(i13 & SyslogConstants.LOG_ALERT, r1, wceVar2, function0, ((Boolean) uhlVar.getValue()).booleanValue());
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                wceVar2.F0(-2101752397);
                Activity activity = (Activity) wceVar2.n(s3j.a);
                if (activity != null) {
                    window = activity.getWindow();
                }
                boolean zJ = wceVar2.j(window) | wceVar2.h(uhlVarN0);
                Object objO5 = wceVar2.o0();
                Object obj5 = objO5;
                if (zJ || objO5 == pk5Var) {
                    uxd uxdVar = new uxd((Object) window, (Object) uhlVarN0, (byte) 26);
                    wceVar2.R0(uxdVar);
                    obj5 = uxdVar;
                }
                isg.f(window, (Function1) obj5, wceVar2);
                wceVar2.w(r1);
            } else {
                wceVar2.F0(-2101188290);
                wceVar2.w(r1);
            }
            if (q0kVar == null) {
                q0k q0kVar3 = (q0k) uhlVar2.getValue();
                if (q0kVar3 == null) {
                    f6sVarE = wceVar2.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    final byte b = 0;
                    final float f4 = f3;
                    function3 = new Function2(this, q0kVar, function0, ksVar, o7lVar3, function4, fp9Var3, f4, i2, i3, b) { // from class: vrh
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ gsv c;
                        public final /* synthetic */ q0k d;
                        public final /* synthetic */ Function0 e;
                        public final /* synthetic */ ks f;
                        public final /* synthetic */ o7l g;
                        public final /* synthetic */ Function1 h;
                        public final /* synthetic */ fp9 i;
                        public final /* synthetic */ float j;
                        public final /* synthetic */ byte k;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.b = b;
                            this.c = this;
                            this.k = i3;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            switch (this.b) {
                                case 0:
                                    ((Integer) obj7).getClass();
                                    int iI0 = p45.i0(12582913);
                                    this.c.w(this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj6, iI0, this.k);
                                    break;
                                default:
                                    ((Integer) obj7).getClass();
                                    int iI1 = p45.i0(12582913);
                                    this.c.w(this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj6, iI1, this.k);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                } else {
                    q0kVar2 = q0kVar3;
                }
                f6sVarE.d = function3;
            }
            q0kVar2 = q0kVar;
            function2 = function4;
            float f5 = f3;
            o7l o7lVar4 = o7lVar3;
            f3 = f5;
            fp9Var2 = fp9Var3;
            wce wceVar3 = wceVar2;
            b39.a(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1824687482, wceVar2, new ec4(ksVar, q0kVar2, function0, o7lVar4, uhlVar, f5, fp9Var3)), wceVar3, 3120, 4);
            o7lVar2 = o7lVar4;
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            fp9Var2 = fp9Var;
            wceVar = wceVar4;
        }
        final Function1 function5 = function2;
        final float f6 = f3;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            final o7l o7lVar5 = o7lVar2;
            final fp9 fp9Var4 = fp9Var2;
            function3 = new Function2(this, q0kVar, function0, ksVar, o7lVar5, function5, fp9Var4, f6, i2, i3, b2) { // from class: vrh
                public final /* synthetic */ byte b;
                public final /* synthetic */ gsv c;
                public final /* synthetic */ q0k d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ ks f;
                public final /* synthetic */ o7l g;
                public final /* synthetic */ Function1 h;
                public final /* synthetic */ fp9 i;
                public final /* synthetic */ float j;
                public final /* synthetic */ byte k;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.b = b2;
                    this.c = this;
                    this.k = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj7).getClass();
                            int iI0 = p45.i0(12582913);
                            this.c.w(this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj6, iI0, this.k);
                            break;
                        default:
                            ((Integer) obj7).getClass();
                            int iI1 = p45.i0(12582913);
                            this.c.w(this.d, this.e, this.f, this.g, this.h, this.i, this.j, (rk5) obj6, iI1, this.k);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function3;
        }
    }

    public void y() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            ug5 ug5Var = ahj.d;
            ug5.p(ohj.APP_EVENTS, "gsv", "Clock skew detected");
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    @Override // defpackage.sjj
    public sjj b() {
        return this;
    }

    @Override // defpackage.sjj
    public sjj e() {
        return this;
    }
}
