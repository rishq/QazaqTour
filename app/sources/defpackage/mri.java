package defpackage;

import android.content.Context;
import android.icu.text.NumberFormat;
import android.icu.util.Currency;
import android.net.Uri;
import android.text.format.DateUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.spi.CallerData;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.maps.MapInitOptions;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class mri {
    public static final cm5 A(bvh bvhVar, wl5 wl5Var) {
        ViewGroup.LayoutParams layoutParams = ua30.a;
        return new cm5(wl5Var, new w810(bvhVar));
    }

    public static final cm5 B(bvh bvhVar, wl5 wl5Var) {
        ViewGroup.LayoutParams layoutParams = ua30.a;
        return new cm5(wl5Var, new w810(bvhVar));
    }

    public static final long C(h0p h0pVar) {
        return gmk.c(h0pVar.d.d() * h0pVar.o()) + (((long) h0pVar.d.c()) * ((long) h0pVar.o()));
    }

    public static final ad0 D(axk axkVar) {
        int i = dyk.a[axkVar.ordinal()];
        if (i == 1) {
            return ad0.Carousel;
        }
        if (i == 2) {
            return ad0.Grid;
        }
        k530.a();
        return null;
    }

    public static final Class E(emv emvVar) {
        String strQ = c.q(emvVar.i(), CallerData.NA, "", false);
        try {
            return Class.forName(strQ);
        } catch (ClassNotFoundException unused) {
            if (StringsKt.L(strQ, ".", false)) {
                return Class.forName(new Regex("(\\.+)(?!.*\\.)").replace(strQ, "\\$"));
            }
            String strConcat = "Cannot find class with name \"" + emvVar.i() + "\". Ensure that the serialName for this argument is the default fully qualified name";
            if (emvVar.b() instanceof kmv) {
                strConcat = strConcat.concat(".\nIf the build is minified, try annotating the Enum class with \"androidx.annotation.Keep\" to ensure the Enum is not removed.");
            }
            k530.l(strConcat);
            return null;
        }
    }

    public static final x3f F(List list) {
        list.getClass();
        q0v q0vVar = (q0v) CollectionsKt.firstOrNull(list);
        if (q0vVar != null) {
            return q0vVar.d;
        }
        return null;
    }

    public static final String G(double d, String str) {
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(Currency.getInstance(str));
        int iA = gmk.a((d / 12.0d) * 100.0d);
        int i = iA % 2;
        String str2 = currencyInstance.format(((double) (iA + (i + ((((i ^ 2) & ((-i) | i)) >> 31) & 2) == 0 ? -1 : 0))) / 100.0d);
        str2.getClass();
        return str2;
    }

    public static final String H(m10 m10Var) {
        m10Var.getClass();
        n20 n20Var = m10Var.b;
        String str = n20Var.d;
        long j = n20Var.b;
        str.getClass();
        return G(j / 1000000.0f, str);
    }

    public static final String I(double d, String str) {
        str.getClass();
        Locale locale = Locale.getDefault();
        locale.getClass();
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.setCurrency(Currency.getInstance(str));
        String str2 = currencyInstance.format(d);
        str2.getClass();
        return str2;
    }

    public static final String J(e20 e20Var, boolean z) {
        e20Var.getClass();
        long j = e20Var.b.b.b;
        double d = e20Var.c.b / 1000000.0d;
        double d2 = j / 1000000.0d;
        return z ? String.valueOf((int) (100.0d - ((d / d2) * 100.0d))) : String.valueOf(gmk.a(100.0d - ((d / d2) * 100.0d)));
    }

    public static final String K(rkx rkxVar) {
        String strValueOf;
        rkxVar.getClass();
        hkx hkxVar = rkxVar.d;
        Long l = hkxVar.e;
        if (l != null && (strValueOf = String.valueOf(l.longValue())) != null) {
            return strValueOf;
        }
        Double d = hkxVar.f;
        if (d == null) {
            return null;
        }
        double dDoubleValue = d.doubleValue();
        double d2 = hkxVar.c;
        return rkxVar.j == dkx.ReiPartnership ? String.valueOf((int) (100.0d - ((dDoubleValue / d2) * 100.0d))) : String.valueOf(gmk.a(100.0d - ((dDoubleValue / d2) * 100.0d)));
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.time.ZonedDateTime] */
    public static final ZonedDateTime L(String str, String str2) {
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(str);
        if (str2 == null || !ZoneId.getAvailableZoneIds().contains(str2)) {
            zonedDateTime.getClass();
            return zonedDateTime;
        }
        ?? WithZoneSameInstant = zonedDateTime.withZoneSameInstant(ZoneId.of(str2));
        WithZoneSameInstant.getClass();
        return WithZoneSameInstant;
    }

    public static final boolean M(civ civVar) {
        whv whvVarK = civVar.k();
        return whvVarK.b.c(hiv.B);
    }

    public static final boolean N(msq msqVar) {
        return msqVar.c == 2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float O(idq idqVar, boolean z, s0g[] s0gVarArr, float f) {
        float f2 = Float.NaN;
        for (s0g s0gVar : s0gVarArr) {
            float fA = idqVar.a(s0gVar);
            if (Float.isNaN(f2)) {
                f2 = fA;
            } else if (z == (fA > f2)) {
                f2 = fA;
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static Instant P(String str) {
        if (str != null) {
            try {
                return (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str, new vty((byte) 2));
            } catch (DateTimeParseException e) {
                y.b("TimeUtil", "Error parsing date/time ".concat(str), e);
            }
        }
        return null;
    }

    public static String Q(Context context, String str) {
        Date date;
        Date date2 = new Date();
        context.getClass();
        str.getClass();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        try {
            date = simpleDateFormat.parse(str);
        } catch (ParseException e) {
            y.b("TimeUtil", "Error parsing time ".concat(str), e);
            date = null;
        }
        if (date == null) {
            return "";
        }
        long time = date2.getTime() - date.getTime();
        if (time < CoreConstants.MILLIS_IN_ONE_WEEK) {
            return DateUtils.getRelativeTimeSpanString(date.getTime(), date2.getTime(), 1000L, 0).toString();
        }
        if (time < 2592000000L) {
            int i = (int) (time / CoreConstants.MILLIS_IN_ONE_WEEK);
            return context.getResources().getQuantityString(R.plurals.weeks_ago, i, Integer.valueOf(i));
        }
        if (time >= 31536000000L) {
            return new SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(date);
        }
        int i2 = (int) (time / 2592000000L);
        return context.getResources().getQuantityString(R.plurals.months_ago, i2, Integer.valueOf(i2));
    }

    public static final z2s R(if30 if30Var, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1456098696);
        wif wifVar = new wif(3);
        int i = 0;
        Object[] objArr = new Object[0];
        fzq fzqVar = z2s.o;
        wceVar.G0(-223794607);
        boolean zI = wceVar.i(true);
        Object objO0 = wceVar.o0();
        if (zI || objO0 == qk5.a) {
            objO0 = new xh30(i, (byte) 12);
            wceVar.R0(objO0);
        }
        wceVar.w(false);
        z2s z2sVar = (z2s) al6.K0(objArr, fzqVar, null, (Function0) objO0, wceVar, 72, 4);
        z2sVar.getClass();
        ((nqw) z2sVar.e).setValue(if30Var);
        ((nqw) z2sVar.f).setValue(wifVar);
        huh huhVar = (huh) wceVar.n(lm5.n);
        huhVar.getClass();
        ((nqw) z2sVar.g).setValue(huhVar);
        wceVar.w(false);
        return z2sVar;
    }

    public static final void S(Comparable comparable, Comparable comparable2, String str) {
        comparable2.getClass();
        if (comparable.compareTo(comparable2) >= 0) {
            return;
        }
        throw new IllegalArgumentException((str + " must not be less than " + comparable2 + ", currently " + comparable + CoreConstants.DOT).toString());
    }

    public static final void T(Comparable comparable, Comparable comparable2, String str) {
        comparable2.getClass();
        if (comparable.compareTo(comparable2) <= 0) {
            return;
        }
        throw new IllegalArgumentException((str + " must not be more than " + comparable2 + ", currently " + comparable + CoreConstants.DOT).toString());
    }

    public static final String U(oeg oegVar, cdg cdgVar, y3e y3eVar) {
        oegVar.getClass();
        String str = oeg.a(oegVar, cdgVar.a(leg.b, null).c).p;
        if (y3eVar != null) {
            y3eVar.invoke(oegVar, str, cdgVar);
        }
        return str;
    }

    public static final String V(oeg oegVar, cdg cdgVar, y3e y3eVar) {
        oegVar.getClass();
        int i = cdgVar.a;
        int i2 = cdgVar.b;
        int i3 = ((i + 25) / 50) * 50;
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = ((i2 + 25) / 50) * 50;
        String str = oeg.a(oegVar, new xdg(i3, i4 >= 1 ? i4 : 1)).p;
        if (y3eVar != null) {
            y3eVar.invoke(oegVar, str, cdgVar);
        }
        return str;
    }

    public static final uri W(jri jriVar) {
        jriVar.getClass();
        return new uri(jriVar.e(), jriVar.c(), jriVar.g(), jriVar.f(), jriVar.i(), jriVar.d(), jriVar.j(), jriVar.b(), jriVar.h());
    }

    public static final jri X(uri uriVar) {
        return new jri(uriVar.getId(), uriVar.getDataUid(), uriVar.getRemoteId(), uriVar.getMapRemoteId(), uriVar.getStartTime(), uriVar.getEndTime(), uriVar.getTimeMarkedSafe(), uriVar.getActivityUid(), uriVar.getSessionUrl());
    }

    public static final jri Y(kvi kviVar) {
        String id;
        String uuid = kviVar.getUuid();
        Long lValueOf = Long.valueOf(kviVar.getRemoteId());
        Long atMapId = kviVar.getAtMapId();
        String startTime = kviVar.getStartTime();
        String endTime = kviVar.getEndTime();
        String timeMarkedSafe = kviVar.getTimeMarkedSafe();
        ggz activity = kviVar.getActivity();
        if (activity == null || (id = activity.getUid()) == null) {
            id = an.Hiking.getId();
        }
        return new jri(0L, uuid, lValueOf, atMapId, startTime, endTime, timeMarkedSafe, id, kviVar.getSessionUrl());
    }

    public static final uws Z(wzs wzsVar) {
        wzsVar.getClass();
        long j = wzsVar.a;
        vgt vgtVar = wzsVar.b;
        vq10 vq10Var = vgtVar.m;
        long j2 = vq10Var != null ? vq10Var.a : 0L;
        cpy cpyVarI = zfj.I(vq10Var != null ? vq10Var.c : null, vq10Var != null ? vq10Var.d : null);
        int i = vgtVar.h;
        return new uws(j, j2, cpyVarI, i != 0 ? Float.valueOf(i) : null, vgtVar.n.a, new apy(vgtVar.b), new tws(vgtVar.a, vgtVar.t), isg.H(new p6y[0]), false, null);
    }

    public static final void a(lj00 lj00Var, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(547494973);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lj00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarT = e78.T(l7lVar, "trail_details_average_rating");
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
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
            vlf vlfVar = vlf.u;
            apy apyVar = lj00Var.a;
            riy riyVar = riy.Size700;
            mx8 mx8Var = zfx.a;
            l29 l29Var = l29.d;
            vlfVar.y(apyVar, e78.T(l7lVar, "trail_details_average_rating_value"), null, l29Var, riyVar, null, null, 0, 0, null, wceVar, 24624, 0, 996);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            ofjVar.h(ex8.w, null, e78.T(ut3.J0(new tf20(jy9.n), 6.0f, 0.0f, 0.0f, 13.0f, 6), "trail_details_average_rating_star"), m8g.Medium, l29Var, wceVar, 3120, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y0y(lj00Var, i, (byte) 5);
        }
    }

    public static void a0(mgl mglVar, l8i l8iVar, Function1 function1) {
        l8iVar.getClass();
        ut3.l0(ln1.D0(new nhn(ut3.T0(l8iVar, mglVar), (byte) 2).m(300L).w(tvu.e), "WatchDebounced", null, null, new chy(function1, (byte) 21), 6), l8iVar);
    }

    public static final void b(int i, rk5 rk5Var, cpy cpyVar, String str, Function0 function0, boolean z) {
        int i2;
        Function0 function1;
        wce wceVar;
        o7l o7lVarT;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(149225745);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i2 |= wceVar2.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(str) ? 2048 : 1024;
        }
        if (!wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (z) {
            wceVar2.F0(293201674);
            egc egcVar = egc.p;
            siy siyVar = siy.Size100;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            o7l o7lVar = l7l.b;
            if (str != null && (o7lVarT = e78.T(o7lVar, str)) != null) {
                o7lVar = o7lVarT;
            }
            egcVar.k(cpyVar, siyVar, o7lVar, null, o29Var, null, null, null, false, function1, 0, 0, wceVar2, (i2 & 14) | 48 | ((i2 << 24) & 1879048192), 0, 3560);
            wceVar = wceVar2;
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            wceVar.F0(293502312);
            vlf vlfVar = vlf.u;
            viy viyVar = viy.Size100;
            mx8 mx8Var2 = zfx.a;
            vlfVar.J(cpyVar, null, null, o29.d, viyVar, 0, 0, null, null, null, wceVar, (i2 & 14) | 24576, 998);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wy4(cpyVar, function0, z, str, i);
        }
    }

    public static final void c(int i, dk2 dk2Var, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        wce wceVar;
        dk2Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1686035013);
        int i2 = i | (wceVar2.h(dk2Var) ? 4 : 2) | (wceVar2.h(o7lVar) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new vmd();
                wceVar2.R0(objO0);
            }
            vmd vmdVar = (vmd) objO0;
            trw trwVar = (trw) wceVar2.n(lm5.q);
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
            gw2 gw2Var = gw2.Password;
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            o7l o7lVarH = p45.H(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), vmdVar);
            int i3 = i2 & 896;
            boolean z = i3 == 256;
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new k5a(function1, (byte) 15);
                wceVar2.R0(objO1);
            }
            int i4 = i2 & 14;
            lwi.l(dk2Var, gw2Var, (Function1) objO1, o7lVarH, wceVar2, i4 | 48);
            jy9 jy9Var = jy9.r;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, y29.z, 0.0f, 0.0f, 13);
            bpy bpyVar = new bpy(R.string.auth_button_forgot_password);
            xp3 xp3Var = xp3.MEDIUM;
            boolean z2 = i3 == 256;
            Object objO2 = wceVar2.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new fsf(function1, (byte) 20);
                wceVar2.R0(objO2);
            }
            jy9Var.B(bpyVar, null, (Function0) objO2, o7lVarJ0, xp3Var, false, false, null, 0, 0, wceVar2, 24624, 4064);
            wceVar = wceVar2;
            wceVar.w(true);
            AccessibilityManager accessibilityManager = (AccessibilityManager) ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getSystemService(AccessibilityManager.class);
            if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                wceVar.F0(974662075);
                wceVar.w(false);
                f6s f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new q3a(dk2Var, o7lVar, function1, i, (byte) 2);
                    return;
                }
                return;
            }
            wceVar.F0(974749309);
            Boolean boolValueOf = Boolean.valueOf(dk2Var.b);
            boolean zH = wceVar.h(trwVar) | (i4 == 4);
            Object objO3 = wceVar.o0();
            if (zH || objO3 == pk5Var) {
                w3a w3aVar = new w3a(dk2Var, vmdVar, trwVar, null, (byte) 1);
                wceVar.R0(w3aVar);
                objO3 = w3aVar;
            }
            isg.k(wceVar, boolValueOf, (Function2) objO3);
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE2 = wceVar.E();
        if (f6sVarE2 != null) {
            f6sVarE2.d = new q3a(dk2Var, o7lVar, function1, i, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0177  */
    /* JADX WARN: Code duplicated, block: B:104:0x017b  */
    /* JADX WARN: Code duplicated, block: B:105:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:108:0x0184  */
    /* JADX WARN: Code duplicated, block: B:110:0x0187  */
    /* JADX WARN: Code duplicated, block: B:111:0x018a  */
    /* JADX WARN: Code duplicated, block: B:114:0x018f  */
    /* JADX WARN: Code duplicated, block: B:115:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:121:0x0204  */
    /* JADX WARN: Code duplicated, block: B:122:0x0206  */
    /* JADX WARN: Code duplicated, block: B:124:0x020a  */
    /* JADX WARN: Code duplicated, block: B:125:0x020c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0234  */
    /* JADX WARN: Code duplicated, block: B:132:0x0259  */
    /* JADX WARN: Code duplicated, block: B:134:0x026e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0294  */
    /* JADX WARN: Code duplicated, block: B:138:0x0325  */
    /* JADX WARN: Code duplicated, block: B:141:0x0389  */
    /* JADX WARN: Code duplicated, block: B:143:0x038e  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:147:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:151:0x04bc A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105  */
    /* JADX WARN: Code duplicated, block: B:83:0x0118  */
    /* JADX WARN: Code duplicated, block: B:93:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0144  */
    /* JADX WARN: Code duplicated, block: B:97:0x015b  */
    /* JADX WARN: Code duplicated, block: B:99:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [gh5] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [wce] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, rk5, wce] */
    /* JADX WARN: Type inference failed for: r31v3, types: [rk5] */
    /* JADX WARN: Type inference failed for: r34v7, types: [rk5] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13, types: [y3e] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [y3e] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v37, types: [y3e] */
    /* JADX WARN: Type inference failed for: r4v39, types: [y3e] */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [y3e] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [y3e] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v20, types: [y3e] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [y3e] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r7v16, types: [rek] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object, rek] */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, obk] */
    /* JADX WARN: Type inference failed for: r8v15, types: [obk] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [y3e] */
    public static final void d(o7l o7lVar, kj5 kj5Var, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, rek rekVar, obk obkVar, o5o o5oVar, s5o s5oVar, gh5 gh5Var, y3e y3eVar5, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        y3e y3eVar6;
        int i4;
        y3e y3eVar7;
        int i5;
        y3e y3eVar8;
        int i6;
        y3e y3eVar9;
        int i7;
        int i8;
        y3e y3eVar10;
        int i9;
        int i10;
        obk obkVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        pk5 pk5Var;
        l7l l7lVar;
        j39 j39Var;
        Object objO0;
        Object obj;
        int i15;
        y3e y3eVar11;
        y3e y3eVar12;
        y3e y3eVar13;
        wce wceVar;
        int i16;
        rek rekVar2;
        obk obkVar3;
        o5o o5oVar2;
        s5o s5oVar2;
        kj5 kj5Var2;
        int i17;
        ?? r3;
        ?? r5;
        obk obkVar4;
        o5o o5oVar3;
        ?? r6;
        ?? r9;
        rek rekVar3;
        ?? r11;
        o5o o5oVar4;
        Context context;
        Object objO1;
        boolean z;
        Object obj2;
        vuh vuhVar;
        boolean z2;
        y3e y3eVar14;
        ?? r4;
        o5o o5oVar5;
        s5o s5oVar3;
        kj5 kj5Var3;
        o7l o7lVar3;
        o7l o7lVar4;
        f6s f6sVarE;
        ?? r12;
        ?? r8;
        ?? r7;
        ?? r10;
        ?? r13;
        ?? r14;
        f6s f6sVarE2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-539221992);
        int i18 = i2 & 1;
        if (i18 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = (wceVar2.h(o7lVar2) ? 4 : 2) | i;
        }
        int i19 = i3 | 16;
        int i20 = i2 & 4;
        if (i20 == 0) {
            if ((i & 896) == 0) {
                y3eVar6 = y3eVar;
                i19 |= wceVar2.h(y3eVar6) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    y3eVar7 = y3eVar2;
                    if (wceVar2.h(y3eVar7)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i19 |= i5;
                    y3eVar8 = y3eVar7;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((57344 & i) == 0) {
                        y3eVar9 = y3eVar3;
                        if (wceVar2.h(y3eVar9)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i19 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((458752 & i) == 0) {
                            y3eVar10 = y3eVar4;
                            if (wceVar2.h(y3eVar10)) {
                                i9 = 131072;
                            } else {
                                i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                            }
                            i19 |= i9;
                        }
                        if ((i2 & 64) == 0 || !wceVar2.h(rekVar)) {
                            i10 = 524288;
                        } else {
                            i10 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        }
                        int i21 = i19 | i10;
                        if ((i2 & 128) == 0) {
                            obkVar2 = obkVar;
                            int i22 = wceVar2.h(obkVar2) ? 8388608 : 4194304;
                            i11 = i21 | i22;
                            i12 = i2 & 256;
                            if (i12 != 0) {
                                i11 |= 33554432;
                            }
                            i13 = i2 & 512;
                            if (i13 != 0) {
                                i11 |= 268435456;
                            }
                            if ((i2 & 768) != 768 && (1533916891 & i11) == 306783378 && wceVar2.W()) {
                                wceVar2.w0();
                                kj5Var3 = kj5Var;
                                r7 = rekVar;
                                s5oVar3 = s5oVar;
                                y3eVar14 = y3eVar5;
                                r8 = obkVar2;
                                o7lVar3 = o7lVar2;
                                r14 = y3eVar6;
                                r4 = y3eVar8;
                                r13 = y3eVar9;
                                r10 = y3eVar10;
                                o5oVar5 = o5oVar;
                                r12 = wceVar2;
                            } else {
                                wceVar2.y0();
                                i14 = i & 1;
                                pk5Var = qk5.a;
                                l7lVar = l7l.b;
                                if (i14 != 0 || wceVar2.R()) {
                                    if (i18 != 0) {
                                        o7lVar2 = l7lVar;
                                    }
                                    j39Var = (j39) wceVar2.n(lm5.h);
                                    wceVar2.G0(-492369756);
                                    objO0 = wceVar2.o0();
                                    if (objO0 == pk5Var) {
                                        kj5 kj5Var4 = new kj5(j39Var.b());
                                        wceVar2.R0(kj5Var4);
                                        obj = kj5Var4;
                                    } else {
                                        obj = objO0;
                                    }
                                    wceVar2.w(false);
                                    kj5 kj5Var5 = (kj5) obj;
                                    i15 = i11 & (-113);
                                    if (i20 != 0) {
                                        y3eVar6 = fi5.a;
                                    }
                                    if (i4 != 0) {
                                        y3eVar11 = fi5.b;
                                    } else {
                                        y3eVar11 = y3eVar8;
                                    }
                                    if (i6 != 0) {
                                        y3eVar12 = fi5.c;
                                    } else {
                                        y3eVar12 = y3eVar9;
                                    }
                                    if (i8 != 0) {
                                        y3eVar13 = fi5.d;
                                    } else {
                                        y3eVar13 = y3eVar10;
                                    }
                                    if ((i2 & 64) != 0) {
                                        wceVar2.G0(-135744814);
                                        i16 = 0;
                                        wce wceVar3 = wceVar2;
                                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                        wceVar3.w(false);
                                        i15 = i11 & (-3670129);
                                        wceVar = wceVar3;
                                    } else {
                                        wceVar = wceVar2;
                                        i16 = 0;
                                        rekVar2 = rekVar;
                                    }
                                    if ((i2 & 128) != 0) {
                                        wceVar.G0(-231233878);
                                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                        wceVar.w(i16);
                                        i15 &= -29360129;
                                    } else {
                                        obkVar3 = obkVar;
                                    }
                                    if (i12 != 0) {
                                        o5oVar2 = null;
                                    } else {
                                        o5oVar2 = o5oVar;
                                    }
                                    if (i13 != 0) {
                                        s5oVar2 = null;
                                    } else {
                                        s5oVar2 = s5oVar;
                                    }
                                    kj5Var2 = kj5Var5;
                                    i17 = i15;
                                    r3 = y3eVar6;
                                    r5 = y3eVar12;
                                    o7lVar2 = o7lVar2;
                                    obkVar4 = obkVar3;
                                    o5oVar3 = o5oVar2;
                                    r6 = y3eVar13;
                                    r9 = y3eVar11;
                                    rekVar3 = rekVar2;
                                    r11 = wceVar;
                                } else {
                                    wceVar2.w0();
                                    int i23 = i11 & (-113);
                                    if ((i2 & 64) != 0) {
                                        i23 = i11 & (-3670129);
                                    }
                                    if ((i2 & 128) != 0) {
                                        i23 &= -29360129;
                                    }
                                    obkVar4 = obkVar;
                                    s5oVar2 = s5oVar;
                                    r3 = y3eVar6;
                                    i17 = i23;
                                    r5 = y3eVar9;
                                    r6 = y3eVar10;
                                    rekVar3 = rekVar;
                                    r11 = wceVar2;
                                    kj5Var2 = kj5Var;
                                    o5oVar3 = o5oVar;
                                    r9 = y3eVar8;
                                }
                                r11.x();
                                o5oVar4 = o5oVar3;
                                r11.G0(658990358);
                                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                    o7lVar4 = o7lVar2;
                                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                    r11.w(false);
                                    f6sVarE = r11.E();
                                    if (f6sVarE == null) {
                                        return;
                                    }
                                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                    return;
                                }
                                o7l o7lVar5 = o7lVar2;
                                s5o s5oVar4 = s5oVar2;
                                r11.w(false);
                                r11.A0(658990505, kj5Var2);
                                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                                r11.G0(-492369756);
                                objO1 = r11.o0();
                                byte b = 3;
                                if (objO1 == pk5Var) {
                                    ck5.a.increment();
                                    kj5Var2.getClass();
                                    context.getClass();
                                    z = true;
                                    MapView mapView = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                    r11.R0(mapView);
                                    obj2 = mapView;
                                } else {
                                    z = true;
                                    obj2 = objO1;
                                }
                                r11.w(false);
                                MapView mapView2 = (MapView) obj2;
                                ghj.c(mapView2, r11, 8);
                                r11.G0(733328855);
                                uj3 uj3VarE = rj3.e(jy9.c, false, r11, 0);
                                r11.G0(-1323940314);
                                j39 j39Var2 = (j39) r11.n(lm5.h);
                                huh huhVar = (huh) r11.n(lm5.n);
                                zj20 zj20Var = (zj20) r11.n(lm5.t);
                                jk5.j0.getClass();
                                kj5 kj5Var6 = kj5Var2;
                                vuhVar = ik5.b;
                                obk obkVar5 = obkVar4;
                                boolean z3 = z;
                                rek rekVar4 = rekVar3;
                                ?? gh5Var2 = new gh5(z3, -2123382363, new hz6(o7lVar5, z3 ? (byte) 1 : (byte) 0));
                                r11.J0();
                                if (r11.S) {
                                    r11.o(vuhVar);
                                } else {
                                    r11.U0();
                                }
                                r11.y = false;
                                h7z.f(r11, uj3VarE, ik5.g);
                                h7z.f(r11, j39Var2, ik5.e);
                                h7z.f(r11, huhVar, ik5.h);
                                h7z.f(r11, zj20Var, ik5.i);
                                if (r11.z >= 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                r11.y = z2;
                                gh5Var2.invoke(new fiw(r11), r11, 0);
                                r11.G0(2058660585);
                                r11.G0(-2137368960);
                                r11.G0(-399701627);
                                szr.b(new jek(mapView2, b), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                                r3.invoke(new psj(mapView2), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                                r9.invoke(new x9k(mapView2), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                                r6.invoke(new npj(mapView2), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                                r11.w(false);
                                r11.w(false);
                                r11.w(false);
                                r11.w(true);
                                r11.w(false);
                                r11.w(false);
                                ?? r15 = rekVar4;
                                r11.A0(658991134, r15);
                                r15.a(mapView2, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                                r11.w(false);
                                ?? r16 = obkVar5;
                                r11.A0(658991220, r16);
                                r16.a(mapView2.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                                r11.w(false);
                                y3eVar14 = y3eVar5;
                                isg.k(r11, Unit.a, new zc6(mapView2, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar4, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                                r11.w(false);
                                r4 = r9;
                                o5oVar5 = o5oVar4;
                                s5oVar3 = s5oVar4;
                                kj5Var3 = kj5Var6;
                                o7lVar3 = o7lVar5;
                                r14 = r3;
                                r13 = r5;
                                r10 = r6;
                                r7 = r15;
                                r8 = r16;
                                r12 = r11;
                            }
                            f6sVarE2 = r12.E();
                            if (f6sVarE2 == null) {
                                return;
                            }
                            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                        }
                        obkVar2 = obkVar;
                        i11 = i21 | i22;
                        i12 = i2 & 256;
                        if (i12 != 0) {
                            i11 |= 33554432;
                        }
                        i13 = i2 & 512;
                        if (i13 != 0) {
                            i11 |= 268435456;
                        }
                        if ((i2 & 768) != 768) {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var7 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var7);
                                    obj = kj5Var7;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var8 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar4 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar4.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar4;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var8;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var9 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var9);
                                    obj = kj5Var9;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var10 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar5 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar5.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar5;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var10;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar6 = o7lVar2;
                            s5o s5oVar5 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b2 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView3 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView3);
                                obj2 = mapView3;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView4 = (MapView) obj2;
                            ghj.c(mapView4, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE2 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var3 = (j39) r11.n(lm5.h);
                            huh huhVar2 = (huh) r11.n(lm5.n);
                            zj20 zj20Var2 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var11 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar6 = obkVar4;
                            boolean z4 = z;
                            rek rekVar5 = rekVar3;
                            ?? gh5Var3 = new gh5(z4, -2123382363, new hz6(o7lVar6, z4 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE2, ik5.g);
                            h7z.f(r11, j39Var3, ik5.e);
                            h7z.f(r11, huhVar2, ik5.h);
                            h7z.f(r11, zj20Var2, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var3.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView4, b2), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView4), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView4), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView4), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r17 = rekVar5;
                            r11.A0(658991134, r17);
                            r17.a(mapView4, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r18 = obkVar6;
                            r11.A0(658991220, r18);
                            r18.a(mapView4.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView4, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar5, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar5;
                            kj5Var3 = kj5Var11;
                            o7lVar3 = o7lVar6;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r17;
                            r8 = r18;
                            r12 = r11;
                        } else {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var12 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var12);
                                    obj = kj5Var12;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var13 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar6 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar6.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar6;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var13;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var14 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var14);
                                    obj = kj5Var14;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var15 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar7 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar7.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar7;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var15;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar7 = o7lVar2;
                            s5o s5oVar6 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b3 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView5 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView5);
                                obj2 = mapView5;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView6 = (MapView) obj2;
                            ghj.c(mapView6, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE3 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var4 = (j39) r11.n(lm5.h);
                            huh huhVar3 = (huh) r11.n(lm5.n);
                            zj20 zj20Var3 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var16 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar7 = obkVar4;
                            boolean z5 = z;
                            rek rekVar6 = rekVar3;
                            ?? gh5Var4 = new gh5(z5, -2123382363, new hz6(o7lVar7, z5 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE3, ik5.g);
                            h7z.f(r11, j39Var4, ik5.e);
                            h7z.f(r11, huhVar3, ik5.h);
                            h7z.f(r11, zj20Var3, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var4.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView6, b3), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView6), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView6), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView6), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r19 = rekVar6;
                            r11.A0(658991134, r19);
                            r19.a(mapView6, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r110 = obkVar7;
                            r11.A0(658991220, r110);
                            r110.a(mapView6.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView6, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar6, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar6;
                            kj5Var3 = kj5Var16;
                            o7lVar3 = o7lVar7;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r19;
                            r8 = r110;
                            r12 = r11;
                        }
                        f6sVarE2 = r12.E();
                        if (f6sVarE2 == null) {
                            return;
                        }
                        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                    }
                    i19 |= 196608;
                    y3eVar10 = y3eVar4;
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    int i24 = i19 | i10;
                    if ((i2 & 128) == 0) {
                        obkVar2 = obkVar;
                        if (wceVar2.h(obkVar2)) {
                        }
                        i11 = i24 | i22;
                        i12 = i2 & 256;
                        if (i12 != 0) {
                            i11 |= 33554432;
                        }
                        i13 = i2 & 512;
                        if (i13 != 0) {
                            i11 |= 268435456;
                        }
                        if ((i2 & 768) != 768) {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var17 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var17);
                                    obj = kj5Var17;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var18 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar8 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar8.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar8;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var18;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var19 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var19);
                                    obj = kj5Var19;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var110 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar9 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar9.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar9;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var110;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar8 = o7lVar2;
                            s5o s5oVar7 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b4 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView7 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView7);
                                obj2 = mapView7;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView8 = (MapView) obj2;
                            ghj.c(mapView8, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE4 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var5 = (j39) r11.n(lm5.h);
                            huh huhVar4 = (huh) r11.n(lm5.n);
                            zj20 zj20Var4 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var111 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar8 = obkVar4;
                            boolean z6 = z;
                            rek rekVar7 = rekVar3;
                            ?? gh5Var5 = new gh5(z6, -2123382363, new hz6(o7lVar8, z6 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE4, ik5.g);
                            h7z.f(r11, j39Var5, ik5.e);
                            h7z.f(r11, huhVar4, ik5.h);
                            h7z.f(r11, zj20Var4, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var5.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView8, b4), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView8), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView8), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView8), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r111 = rekVar7;
                            r11.A0(658991134, r111);
                            r111.a(mapView8, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r112 = obkVar8;
                            r11.A0(658991220, r112);
                            r112.a(mapView8.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView8, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar7, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar7;
                            kj5Var3 = kj5Var111;
                            o7lVar3 = o7lVar8;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r111;
                            r8 = r112;
                            r12 = r11;
                        } else {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var112 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var112);
                                    obj = kj5Var112;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var113 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar10 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar10.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar10;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var113;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var114 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var114);
                                    obj = kj5Var114;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var115 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar11 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar11.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar11;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var115;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar9 = o7lVar2;
                            s5o s5oVar8 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b5 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView9 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView9);
                                obj2 = mapView9;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView10 = (MapView) obj2;
                            ghj.c(mapView10, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE5 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var6 = (j39) r11.n(lm5.h);
                            huh huhVar5 = (huh) r11.n(lm5.n);
                            zj20 zj20Var5 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var116 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar9 = obkVar4;
                            boolean z7 = z;
                            rek rekVar8 = rekVar3;
                            ?? gh5Var6 = new gh5(z7, -2123382363, new hz6(o7lVar9, z7 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE5, ik5.g);
                            h7z.f(r11, j39Var6, ik5.e);
                            h7z.f(r11, huhVar5, ik5.h);
                            h7z.f(r11, zj20Var5, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var6.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView10, b5), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView10), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView10), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView10), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r113 = rekVar8;
                            r11.A0(658991134, r113);
                            r113.a(mapView10, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r114 = obkVar9;
                            r11.A0(658991220, r114);
                            r114.a(mapView10.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView10, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar8, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar8;
                            kj5Var3 = kj5Var116;
                            o7lVar3 = o7lVar9;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r113;
                            r8 = r114;
                            r12 = r11;
                        }
                        f6sVarE2 = r12.E();
                        if (f6sVarE2 == null) {
                            return;
                        }
                        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                    }
                    obkVar2 = obkVar;
                    i11 = i24 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var117);
                                obj = kj5Var117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar12 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar12.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar12;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var119);
                                obj = kj5Var119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar13 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar13.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar13;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar10 = o7lVar2;
                        s5o s5oVar9 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b6 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11);
                            obj2 = mapView11;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView12 = (MapView) obj2;
                        ghj.c(mapView12, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE6 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var7 = (j39) r11.n(lm5.h);
                        huh huhVar6 = (huh) r11.n(lm5.n);
                        zj20 zj20Var6 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar10 = obkVar4;
                        boolean z8 = z;
                        rek rekVar9 = rekVar3;
                        ?? gh5Var7 = new gh5(z8, -2123382363, new hz6(o7lVar10, z8 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE6, ik5.g);
                        h7z.f(r11, j39Var7, ik5.e);
                        h7z.f(r11, huhVar6, ik5.h);
                        h7z.f(r11, zj20Var6, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var7.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView12, b6), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView12), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView12), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView12), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r115 = rekVar9;
                        r11.A0(658991134, r115);
                        r115.a(mapView12, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r116 = obkVar10;
                        r11.A0(658991220, r116);
                        r116.a(mapView12.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView12, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar9, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar9;
                        kj5Var3 = kj5Var1111;
                        o7lVar3 = o7lVar10;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r115;
                        r8 = r116;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1112);
                                obj = kj5Var1112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar14 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar14.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar14;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1114);
                                obj = kj5Var1114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar15 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar15.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar15;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar11 = o7lVar2;
                        s5o s5oVar10 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b7 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView13 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView13);
                            obj2 = mapView13;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView14 = (MapView) obj2;
                        ghj.c(mapView14, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE7 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var8 = (j39) r11.n(lm5.h);
                        huh huhVar7 = (huh) r11.n(lm5.n);
                        zj20 zj20Var7 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar11 = obkVar4;
                        boolean z9 = z;
                        rek rekVar10 = rekVar3;
                        ?? gh5Var8 = new gh5(z9, -2123382363, new hz6(o7lVar11, z9 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE7, ik5.g);
                        h7z.f(r11, j39Var8, ik5.e);
                        h7z.f(r11, huhVar7, ik5.h);
                        h7z.f(r11, zj20Var7, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var8.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView14, b7), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView14), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView14), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView14), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r117 = rekVar10;
                        r11.A0(658991134, r117);
                        r117.a(mapView14, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r118 = obkVar11;
                        r11.A0(658991220, r118);
                        r118.a(mapView14.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView14, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar10, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar10;
                        kj5Var3 = kj5Var1116;
                        o7lVar3 = o7lVar11;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r117;
                        r8 = r118;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                i19 |= 24576;
                y3eVar9 = y3eVar3;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        y3eVar10 = y3eVar4;
                        if (wceVar2.h(y3eVar10)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i19 |= i9;
                    }
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    int i25 = i19 | i10;
                    if ((i2 & 128) == 0) {
                        obkVar2 = obkVar;
                        if (wceVar2.h(obkVar2)) {
                        }
                        i11 = i25 | i22;
                        i12 = i2 & 256;
                        if (i12 != 0) {
                            i11 |= 33554432;
                        }
                        i13 = i2 & 512;
                        if (i13 != 0) {
                            i11 |= 268435456;
                        }
                        if ((i2 & 768) != 768) {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var1117 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var1117);
                                    obj = kj5Var1117;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var1118 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar16 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar16.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar16;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var1118;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var1119 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var1119);
                                    obj = kj5Var1119;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11110 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar17 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar17.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar17;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11110;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar12 = o7lVar2;
                            s5o s5oVar11 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b8 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView15 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView15);
                                obj2 = mapView15;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView16 = (MapView) obj2;
                            ghj.c(mapView16, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE8 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var9 = (j39) r11.n(lm5.h);
                            huh huhVar8 = (huh) r11.n(lm5.n);
                            zj20 zj20Var8 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var11111 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar12 = obkVar4;
                            boolean z10 = z;
                            rek rekVar11 = rekVar3;
                            ?? gh5Var9 = new gh5(z10, -2123382363, new hz6(o7lVar12, z10 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE8, ik5.g);
                            h7z.f(r11, j39Var9, ik5.e);
                            h7z.f(r11, huhVar8, ik5.h);
                            h7z.f(r11, zj20Var8, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var9.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView16, b8), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView16), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView16), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView16), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r119 = rekVar11;
                            r11.A0(658991134, r119);
                            r119.a(mapView16, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r1110 = obkVar12;
                            r11.A0(658991220, r1110);
                            r1110.a(mapView16.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView16, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar11;
                            kj5Var3 = kj5Var11111;
                            o7lVar3 = o7lVar12;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r119;
                            r8 = r1110;
                            r12 = r11;
                        } else {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11112 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11112);
                                    obj = kj5Var11112;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11113 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar18 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar18.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar18;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11113;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11114 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11114);
                                    obj = kj5Var11114;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11115 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar19 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar19.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar19;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11115;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar13 = o7lVar2;
                            s5o s5oVar12 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b9 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView17 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView17);
                                obj2 = mapView17;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView18 = (MapView) obj2;
                            ghj.c(mapView18, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE9 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var10 = (j39) r11.n(lm5.h);
                            huh huhVar9 = (huh) r11.n(lm5.n);
                            zj20 zj20Var9 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var11116 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar13 = obkVar4;
                            boolean z11 = z;
                            rek rekVar12 = rekVar3;
                            ?? gh5Var10 = new gh5(z11, -2123382363, new hz6(o7lVar13, z11 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE9, ik5.g);
                            h7z.f(r11, j39Var10, ik5.e);
                            h7z.f(r11, huhVar9, ik5.h);
                            h7z.f(r11, zj20Var9, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var10.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView18, b9), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView18), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView18), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView18), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r1111 = rekVar12;
                            r11.A0(658991134, r1111);
                            r1111.a(mapView18, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r1112 = obkVar13;
                            r11.A0(658991220, r1112);
                            r1112.a(mapView18.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView18, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar12, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar12;
                            kj5Var3 = kj5Var11116;
                            o7lVar3 = o7lVar13;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r1111;
                            r8 = r1112;
                            r12 = r11;
                        }
                        f6sVarE2 = r12.E();
                        if (f6sVarE2 == null) {
                            return;
                        }
                        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                    }
                    obkVar2 = obkVar;
                    i11 = i25 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11117);
                                obj = kj5Var11117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar110 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar110.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar110;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11119);
                                obj = kj5Var11119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar14 = o7lVar2;
                        s5o s5oVar13 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b10 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView19 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView19);
                            obj2 = mapView19;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView110 = (MapView) obj2;
                        ghj.c(mapView110, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE10 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var11 = (j39) r11.n(lm5.h);
                        huh huhVar10 = (huh) r11.n(lm5.n);
                        zj20 zj20Var10 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar14 = obkVar4;
                        boolean z12 = z;
                        rek rekVar13 = rekVar3;
                        ?? gh5Var11 = new gh5(z12, -2123382363, new hz6(o7lVar14, z12 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE10, ik5.g);
                        h7z.f(r11, j39Var11, ik5.e);
                        h7z.f(r11, huhVar10, ik5.h);
                        h7z.f(r11, zj20Var10, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var11.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView110, b10), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1113 = rekVar13;
                        r11.A0(658991134, r1113);
                        r1113.a(mapView110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1114 = obkVar14;
                        r11.A0(658991220, r1114);
                        r1114.a(mapView110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar13, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar13;
                        kj5Var3 = kj5Var111111;
                        o7lVar3 = o7lVar14;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1113;
                        r8 = r1114;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111112);
                                obj = kj5Var111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar112 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar112.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar112;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111114);
                                obj = kj5Var111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar113 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar113.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar113;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar15 = o7lVar2;
                        s5o s5oVar14 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b11 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView111);
                            obj2 = mapView111;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView112 = (MapView) obj2;
                        ghj.c(mapView112, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE11 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var12 = (j39) r11.n(lm5.h);
                        huh huhVar11 = (huh) r11.n(lm5.n);
                        zj20 zj20Var11 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar15 = obkVar4;
                        boolean z13 = z;
                        rek rekVar14 = rekVar3;
                        ?? gh5Var12 = new gh5(z13, -2123382363, new hz6(o7lVar15, z13 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE11, ik5.g);
                        h7z.f(r11, j39Var12, ik5.e);
                        h7z.f(r11, huhVar11, ik5.h);
                        h7z.f(r11, zj20Var11, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var12.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView112, b11), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1115 = rekVar14;
                        r11.A0(658991134, r1115);
                        r1115.a(mapView112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1116 = obkVar15;
                        r11.A0(658991220, r1116);
                        r1116.a(mapView112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar14, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar14;
                        kj5Var3 = kj5Var111116;
                        o7lVar3 = o7lVar15;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1115;
                        r8 = r1116;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                i19 |= 196608;
                y3eVar10 = y3eVar4;
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i26 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i26 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111117);
                                obj = kj5Var111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar114 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar114.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar114;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111119);
                                obj = kj5Var111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar115 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar115.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar115;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar16 = o7lVar2;
                        s5o s5oVar15 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b12 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView113);
                            obj2 = mapView113;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView114 = (MapView) obj2;
                        ghj.c(mapView114, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE12 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var13 = (j39) r11.n(lm5.h);
                        huh huhVar12 = (huh) r11.n(lm5.n);
                        zj20 zj20Var12 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar16 = obkVar4;
                        boolean z14 = z;
                        rek rekVar15 = rekVar3;
                        ?? gh5Var13 = new gh5(z14, -2123382363, new hz6(o7lVar16, z14 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE12, ik5.g);
                        h7z.f(r11, j39Var13, ik5.e);
                        h7z.f(r11, huhVar12, ik5.h);
                        h7z.f(r11, zj20Var12, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var13.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView114, b12), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1117 = rekVar15;
                        r11.A0(658991134, r1117);
                        r1117.a(mapView114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1118 = obkVar16;
                        r11.A0(658991220, r1118);
                        r1118.a(mapView114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar15, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar15;
                        kj5Var3 = kj5Var1111111;
                        o7lVar3 = o7lVar16;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1117;
                        r8 = r1118;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111112);
                                obj = kj5Var1111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar116 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar116.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar116;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111114);
                                obj = kj5Var1111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar117 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar117.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar117;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar17 = o7lVar2;
                        s5o s5oVar16 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b13 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView115);
                            obj2 = mapView115;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView116 = (MapView) obj2;
                        ghj.c(mapView116, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE13 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var14 = (j39) r11.n(lm5.h);
                        huh huhVar13 = (huh) r11.n(lm5.n);
                        zj20 zj20Var13 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar17 = obkVar4;
                        boolean z15 = z;
                        rek rekVar16 = rekVar3;
                        ?? gh5Var14 = new gh5(z15, -2123382363, new hz6(o7lVar17, z15 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE13, ik5.g);
                        h7z.f(r11, j39Var14, ik5.e);
                        h7z.f(r11, huhVar13, ik5.h);
                        h7z.f(r11, zj20Var13, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var14.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView116, b13), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1119 = rekVar16;
                        r11.A0(658991134, r1119);
                        r1119.a(mapView116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r11110 = obkVar17;
                        r11.A0(658991220, r11110);
                        r11110.a(mapView116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar16, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar16;
                        kj5Var3 = kj5Var1111116;
                        o7lVar3 = o7lVar17;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1119;
                        r8 = r11110;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i26 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111117);
                            obj = kj5Var1111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar118 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar118.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar118;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111119);
                            obj = kj5Var1111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar119 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar119.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar119;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar18 = o7lVar2;
                    s5o s5oVar17 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b14 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView117);
                        obj2 = mapView117;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView118 = (MapView) obj2;
                    ghj.c(mapView118, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE14 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var15 = (j39) r11.n(lm5.h);
                    huh huhVar14 = (huh) r11.n(lm5.n);
                    zj20 zj20Var14 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar18 = obkVar4;
                    boolean z16 = z;
                    rek rekVar17 = rekVar3;
                    ?? gh5Var15 = new gh5(z16, -2123382363, new hz6(o7lVar18, z16 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE14, ik5.g);
                    h7z.f(r11, j39Var15, ik5.e);
                    h7z.f(r11, huhVar14, ik5.h);
                    h7z.f(r11, zj20Var14, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var15.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView118, b14), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r11111 = rekVar17;
                    r11.A0(658991134, r11111);
                    r11111.a(mapView118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11112 = obkVar18;
                    r11.A0(658991220, r11112);
                    r11112.a(mapView118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar17, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar17;
                    kj5Var3 = kj5Var11111111;
                    o7lVar3 = o7lVar18;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r11111;
                    r8 = r11112;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111112);
                            obj = kj5Var11111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar1110 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar1110.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar1110;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111114);
                            obj = kj5Var11111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar1111 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar1111.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar1111;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar19 = o7lVar2;
                    s5o s5oVar18 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b15 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView119);
                        obj2 = mapView119;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView1110 = (MapView) obj2;
                    ghj.c(mapView1110, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE15 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var16 = (j39) r11.n(lm5.h);
                    huh huhVar15 = (huh) r11.n(lm5.n);
                    zj20 zj20Var15 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar19 = obkVar4;
                    boolean z17 = z;
                    rek rekVar18 = rekVar3;
                    ?? gh5Var16 = new gh5(z17, -2123382363, new hz6(o7lVar19, z17 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE15, ik5.g);
                    h7z.f(r11, j39Var16, ik5.e);
                    h7z.f(r11, huhVar15, ik5.h);
                    h7z.f(r11, zj20Var15, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var16.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView1110, b15), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView1110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView1110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView1110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r11113 = rekVar18;
                    r11.A0(658991134, r11113);
                    r11113.a(mapView1110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11114 = obkVar19;
                    r11.A0(658991220, r11114);
                    r11114.a(mapView1110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView1110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar18, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar18;
                    kj5Var3 = kj5Var11111116;
                    o7lVar3 = o7lVar19;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r11113;
                    r8 = r11114;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 3072;
            y3eVar8 = y3eVar2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    y3eVar9 = y3eVar3;
                    if (wceVar2.h(y3eVar9)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i19 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        y3eVar10 = y3eVar4;
                        if (wceVar2.h(y3eVar10)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i19 |= i9;
                    }
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    int i27 = i19 | i10;
                    if ((i2 & 128) == 0) {
                        obkVar2 = obkVar;
                        if (wceVar2.h(obkVar2)) {
                        }
                        i11 = i27 | i22;
                        i12 = i2 & 256;
                        if (i12 != 0) {
                            i11 |= 33554432;
                        }
                        i13 = i2 & 512;
                        if (i13 != 0) {
                            i11 |= 268435456;
                        }
                        if ((i2 & 768) != 768) {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11111117 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11111117);
                                    obj = kj5Var11111117;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11111118 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1112 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1112.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1112;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11111118;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11111119 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11111119);
                                    obj = kj5Var11111119;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var111111110 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1113 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1113.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1113;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var111111110;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar110 = o7lVar2;
                            s5o s5oVar19 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b16 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView1111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView1111);
                                obj2 = mapView1111;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView1112 = (MapView) obj2;
                            ghj.c(mapView1112, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE16 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var17 = (j39) r11.n(lm5.h);
                            huh huhVar16 = (huh) r11.n(lm5.n);
                            zj20 zj20Var16 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var111111111 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar110 = obkVar4;
                            boolean z18 = z;
                            rek rekVar19 = rekVar3;
                            ?? gh5Var17 = new gh5(z18, -2123382363, new hz6(o7lVar110, z18 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE16, ik5.g);
                            h7z.f(r11, j39Var17, ik5.e);
                            h7z.f(r11, huhVar16, ik5.h);
                            h7z.f(r11, zj20Var16, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var17.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView1112, b16), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView1112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView1112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView1112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r11115 = rekVar19;
                            r11.A0(658991134, r11115);
                            r11115.a(mapView1112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r11116 = obkVar110;
                            r11.A0(658991220, r11116);
                            r11116.a(mapView1112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView1112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar19, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar19;
                            kj5Var3 = kj5Var111111111;
                            o7lVar3 = o7lVar110;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r11115;
                            r8 = r11116;
                            r12 = r11;
                        } else {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var111111112 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var111111112);
                                    obj = kj5Var111111112;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var111111113 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1114 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1114.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1114;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var111111113;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var111111114 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var111111114);
                                    obj = kj5Var111111114;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var111111115 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1115 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1115.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1115;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var111111115;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar111 = o7lVar2;
                            s5o s5oVar110 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b17 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView1113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView1113);
                                obj2 = mapView1113;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView1114 = (MapView) obj2;
                            ghj.c(mapView1114, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE17 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var18 = (j39) r11.n(lm5.h);
                            huh huhVar17 = (huh) r11.n(lm5.n);
                            zj20 zj20Var17 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var111111116 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar111 = obkVar4;
                            boolean z19 = z;
                            rek rekVar110 = rekVar3;
                            ?? gh5Var18 = new gh5(z19, -2123382363, new hz6(o7lVar111, z19 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE17, ik5.g);
                            h7z.f(r11, j39Var18, ik5.e);
                            h7z.f(r11, huhVar17, ik5.h);
                            h7z.f(r11, zj20Var17, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var18.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView1114, b17), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView1114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView1114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView1114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r11117 = rekVar110;
                            r11.A0(658991134, r11117);
                            r11117.a(mapView1114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r11118 = obkVar111;
                            r11.A0(658991220, r11118);
                            r11118.a(mapView1114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView1114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar110, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar110;
                            kj5Var3 = kj5Var111111116;
                            o7lVar3 = o7lVar111;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r11117;
                            r8 = r11118;
                            r12 = r11;
                        }
                        f6sVarE2 = r12.E();
                        if (f6sVarE2 == null) {
                            return;
                        }
                        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                    }
                    obkVar2 = obkVar;
                    i11 = i27 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111117);
                                obj = kj5Var111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1116 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1116.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1116;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111119);
                                obj = kj5Var111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1117 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1117.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1117;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar112 = o7lVar2;
                        s5o s5oVar111 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b18 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1115);
                            obj2 = mapView1115;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView1116 = (MapView) obj2;
                        ghj.c(mapView1116, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE18 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var19 = (j39) r11.n(lm5.h);
                        huh huhVar18 = (huh) r11.n(lm5.n);
                        zj20 zj20Var18 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar112 = obkVar4;
                        boolean z110 = z;
                        rek rekVar111 = rekVar3;
                        ?? gh5Var19 = new gh5(z110, -2123382363, new hz6(o7lVar112, z110 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE18, ik5.g);
                        h7z.f(r11, j39Var19, ik5.e);
                        h7z.f(r11, huhVar18, ik5.h);
                        h7z.f(r11, zj20Var18, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var19.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView1116, b18), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView1116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView1116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView1116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r11119 = rekVar111;
                        r11.A0(658991134, r11119);
                        r11119.a(mapView1116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111110 = obkVar112;
                        r11.A0(658991220, r111110);
                        r111110.a(mapView1116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView1116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar111;
                        kj5Var3 = kj5Var1111111111;
                        o7lVar3 = o7lVar112;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r11119;
                        r8 = r111110;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111112);
                                obj = kj5Var1111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1118 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1118.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1118;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111114);
                                obj = kj5Var1111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1119 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1119.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1119;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar113 = o7lVar2;
                        s5o s5oVar112 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b19 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1117);
                            obj2 = mapView1117;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView1118 = (MapView) obj2;
                        ghj.c(mapView1118, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE19 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var110 = (j39) r11.n(lm5.h);
                        huh huhVar19 = (huh) r11.n(lm5.n);
                        zj20 zj20Var19 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar113 = obkVar4;
                        boolean z111 = z;
                        rek rekVar112 = rekVar3;
                        ?? gh5Var110 = new gh5(z111, -2123382363, new hz6(o7lVar113, z111 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE19, ik5.g);
                        h7z.f(r11, j39Var110, ik5.e);
                        h7z.f(r11, huhVar19, ik5.h);
                        h7z.f(r11, zj20Var19, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var110.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView1118, b19), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView1118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView1118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView1118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111 = rekVar112;
                        r11.A0(658991134, r111111);
                        r111111.a(mapView1118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111112 = obkVar113;
                        r11.A0(658991220, r111112);
                        r111112.a(mapView1118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView1118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar112, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar112;
                        kj5Var3 = kj5Var1111111116;
                        o7lVar3 = o7lVar113;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111;
                        r8 = r111112;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                i19 |= 196608;
                y3eVar10 = y3eVar4;
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i28 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i28 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111117);
                                obj = kj5Var1111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11110 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11110.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11110;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111119);
                                obj = kj5Var1111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar114 = o7lVar2;
                        s5o s5oVar113 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b110 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1119);
                            obj2 = mapView1119;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11110 = (MapView) obj2;
                        ghj.c(mapView11110, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE110 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var111 = (j39) r11.n(lm5.h);
                        huh huhVar110 = (huh) r11.n(lm5.n);
                        zj20 zj20Var110 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var11111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar114 = obkVar4;
                        boolean z112 = z;
                        rek rekVar113 = rekVar3;
                        ?? gh5Var111 = new gh5(z112, -2123382363, new hz6(o7lVar114, z112 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE110, ik5.g);
                        h7z.f(r11, j39Var111, ik5.e);
                        h7z.f(r11, huhVar110, ik5.h);
                        h7z.f(r11, zj20Var110, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var111.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11110, b110), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111113 = rekVar113;
                        r11.A0(658991134, r111113);
                        r111113.a(mapView11110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111114 = obkVar114;
                        r11.A0(658991220, r111114);
                        r111114.a(mapView11110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar113, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar113;
                        kj5Var3 = kj5Var11111111111;
                        o7lVar3 = o7lVar114;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111113;
                        r8 = r111114;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111112);
                                obj = kj5Var11111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11112 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11112.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11112;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111114);
                                obj = kj5Var11111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11113 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11113.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11113;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar115 = o7lVar2;
                        s5o s5oVar114 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b111 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11111);
                            obj2 = mapView11111;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11112 = (MapView) obj2;
                        ghj.c(mapView11112, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE111 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var112 = (j39) r11.n(lm5.h);
                        huh huhVar111 = (huh) r11.n(lm5.n);
                        zj20 zj20Var111 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var11111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar115 = obkVar4;
                        boolean z113 = z;
                        rek rekVar114 = rekVar3;
                        ?? gh5Var112 = new gh5(z113, -2123382363, new hz6(o7lVar115, z113 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE111, ik5.g);
                        h7z.f(r11, j39Var112, ik5.e);
                        h7z.f(r11, huhVar111, ik5.h);
                        h7z.f(r11, zj20Var111, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var112.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11112, b111), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111115 = rekVar114;
                        r11.A0(658991134, r111115);
                        r111115.a(mapView11112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111116 = obkVar115;
                        r11.A0(658991220, r111116);
                        r111116.a(mapView11112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar114, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar114;
                        kj5Var3 = kj5Var11111111116;
                        o7lVar3 = o7lVar115;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111115;
                        r8 = r111116;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i28 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111117);
                            obj = kj5Var11111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11114 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11114.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11114;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111119);
                            obj = kj5Var11111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11115 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11115.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11115;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar116 = o7lVar2;
                    s5o s5oVar115 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b112 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11113);
                        obj2 = mapView11113;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11114 = (MapView) obj2;
                    ghj.c(mapView11114, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE112 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var113 = (j39) r11.n(lm5.h);
                    huh huhVar112 = (huh) r11.n(lm5.n);
                    zj20 zj20Var112 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar116 = obkVar4;
                    boolean z114 = z;
                    rek rekVar115 = rekVar3;
                    ?? gh5Var113 = new gh5(z114, -2123382363, new hz6(o7lVar116, z114 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE112, ik5.g);
                    h7z.f(r11, j39Var113, ik5.e);
                    h7z.f(r11, huhVar112, ik5.h);
                    h7z.f(r11, zj20Var112, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var113.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11114, b112), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111117 = rekVar115;
                    r11.A0(658991134, r111117);
                    r111117.a(mapView11114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r111118 = obkVar116;
                    r11.A0(658991220, r111118);
                    r111118.a(mapView11114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar115, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar115;
                    kj5Var3 = kj5Var111111111111;
                    o7lVar3 = o7lVar116;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111117;
                    r8 = r111118;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111112);
                            obj = kj5Var111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11116 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11116.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11116;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111114);
                            obj = kj5Var111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11117 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11117.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11117;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar117 = o7lVar2;
                    s5o s5oVar116 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b113 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11115);
                        obj2 = mapView11115;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11116 = (MapView) obj2;
                    ghj.c(mapView11116, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE113 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var114 = (j39) r11.n(lm5.h);
                    huh huhVar113 = (huh) r11.n(lm5.n);
                    zj20 zj20Var113 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar117 = obkVar4;
                    boolean z115 = z;
                    rek rekVar116 = rekVar3;
                    ?? gh5Var114 = new gh5(z115, -2123382363, new hz6(o7lVar117, z115 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE113, ik5.g);
                    h7z.f(r11, j39Var114, ik5.e);
                    h7z.f(r11, huhVar113, ik5.h);
                    h7z.f(r11, zj20Var113, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var114.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11116, b113), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111119 = rekVar116;
                    r11.A0(658991134, r111119);
                    r111119.a(mapView11116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111110 = obkVar117;
                    r11.A0(658991220, r1111110);
                    r1111110.a(mapView11116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar116, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar116;
                    kj5Var3 = kj5Var111111111116;
                    o7lVar3 = o7lVar117;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111119;
                    r8 = r1111110;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 24576;
            y3eVar9 = y3eVar3;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    y3eVar10 = y3eVar4;
                    if (wceVar2.h(y3eVar10)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i19 |= i9;
                }
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i29 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i29 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111117);
                                obj = kj5Var111111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11118 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11118.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11118;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111119);
                                obj = kj5Var111111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11119 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11119.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11119;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar118 = o7lVar2;
                        s5o s5oVar117 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b114 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11117);
                            obj2 = mapView11117;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11118 = (MapView) obj2;
                        ghj.c(mapView11118, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE114 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var115 = (j39) r11.n(lm5.h);
                        huh huhVar114 = (huh) r11.n(lm5.n);
                        zj20 zj20Var114 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar118 = obkVar4;
                        boolean z116 = z;
                        rek rekVar117 = rekVar3;
                        ?? gh5Var115 = new gh5(z116, -2123382363, new hz6(o7lVar118, z116 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE114, ik5.g);
                        h7z.f(r11, j39Var115, ik5.e);
                        h7z.f(r11, huhVar114, ik5.h);
                        h7z.f(r11, zj20Var114, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var115.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11118, b114), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1111111 = rekVar117;
                        r11.A0(658991134, r1111111);
                        r1111111.a(mapView11118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1111112 = obkVar118;
                        r11.A0(658991220, r1111112);
                        r1111112.a(mapView11118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar117, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar117;
                        kj5Var3 = kj5Var1111111111111;
                        o7lVar3 = o7lVar118;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1111111;
                        r8 = r1111112;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111112);
                                obj = kj5Var1111111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111110 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111110.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111110;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111114);
                                obj = kj5Var1111111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111111 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111111.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111111;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar119 = o7lVar2;
                        s5o s5oVar118 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b115 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11119);
                            obj2 = mapView11119;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView111110 = (MapView) obj2;
                        ghj.c(mapView111110, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE115 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var116 = (j39) r11.n(lm5.h);
                        huh huhVar115 = (huh) r11.n(lm5.n);
                        zj20 zj20Var115 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar119 = obkVar4;
                        boolean z117 = z;
                        rek rekVar118 = rekVar3;
                        ?? gh5Var116 = new gh5(z117, -2123382363, new hz6(o7lVar119, z117 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE115, ik5.g);
                        h7z.f(r11, j39Var116, ik5.e);
                        h7z.f(r11, huhVar115, ik5.h);
                        h7z.f(r11, zj20Var115, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var116.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView111110, b115), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1111113 = rekVar118;
                        r11.A0(658991134, r1111113);
                        r1111113.a(mapView111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1111114 = obkVar119;
                        r11.A0(658991220, r1111114);
                        r1111114.a(mapView111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar118, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar118;
                        kj5Var3 = kj5Var1111111111116;
                        o7lVar3 = o7lVar119;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1111113;
                        r8 = r1111114;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i29 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111117);
                            obj = kj5Var1111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111112 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111112.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111112;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111119);
                            obj = kj5Var1111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111113 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111113.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111113;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1110 = o7lVar2;
                    s5o s5oVar119 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b116 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111);
                        obj2 = mapView111111;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111112 = (MapView) obj2;
                    ghj.c(mapView111112, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE116 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var117 = (j39) r11.n(lm5.h);
                    huh huhVar116 = (huh) r11.n(lm5.n);
                    zj20 zj20Var116 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1110 = obkVar4;
                    boolean z118 = z;
                    rek rekVar119 = rekVar3;
                    ?? gh5Var117 = new gh5(z118, -2123382363, new hz6(o7lVar1110, z118 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE116, ik5.g);
                    h7z.f(r11, j39Var117, ik5.e);
                    h7z.f(r11, huhVar116, ik5.h);
                    h7z.f(r11, zj20Var116, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var117.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111112, b116), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111115 = rekVar119;
                    r11.A0(658991134, r1111115);
                    r1111115.a(mapView111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111116 = obkVar1110;
                    r11.A0(658991220, r1111116);
                    r1111116.a(mapView111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar119, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar119;
                    kj5Var3 = kj5Var11111111111111;
                    o7lVar3 = o7lVar1110;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111115;
                    r8 = r1111116;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111112);
                            obj = kj5Var11111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111114 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111114.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111114;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111114);
                            obj = kj5Var11111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111115 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111115.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111115;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1111 = o7lVar2;
                    s5o s5oVar1110 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b117 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111113);
                        obj2 = mapView111113;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111114 = (MapView) obj2;
                    ghj.c(mapView111114, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE117 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var118 = (j39) r11.n(lm5.h);
                    huh huhVar117 = (huh) r11.n(lm5.n);
                    zj20 zj20Var117 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1111 = obkVar4;
                    boolean z119 = z;
                    rek rekVar1110 = rekVar3;
                    ?? gh5Var118 = new gh5(z119, -2123382363, new hz6(o7lVar1111, z119 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE117, ik5.g);
                    h7z.f(r11, j39Var118, ik5.e);
                    h7z.f(r11, huhVar117, ik5.h);
                    h7z.f(r11, zj20Var117, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var118.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111114, b117), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111117 = rekVar1110;
                    r11.A0(658991134, r1111117);
                    r1111117.a(mapView111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111118 = obkVar1111;
                    r11.A0(658991220, r1111118);
                    r1111118.a(mapView111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1110, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar1110;
                    kj5Var3 = kj5Var11111111111116;
                    o7lVar3 = o7lVar1111;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111117;
                    r8 = r1111118;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 196608;
            y3eVar10 = y3eVar4;
            if ((i2 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            int i210 = i19 | i10;
            if ((i2 & 128) == 0) {
                obkVar2 = obkVar;
                if (wceVar2.h(obkVar2)) {
                }
                i11 = i210 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111117);
                            obj = kj5Var11111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111116 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111116.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111116;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111119);
                            obj = kj5Var11111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111117 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111117.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111117;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1112 = o7lVar2;
                    s5o s5oVar1111 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b118 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111115);
                        obj2 = mapView111115;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111116 = (MapView) obj2;
                    ghj.c(mapView111116, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE118 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var119 = (j39) r11.n(lm5.h);
                    huh huhVar118 = (huh) r11.n(lm5.n);
                    zj20 zj20Var118 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1112 = obkVar4;
                    boolean z1110 = z;
                    rek rekVar1111 = rekVar3;
                    ?? gh5Var119 = new gh5(z1110, -2123382363, new hz6(o7lVar1112, z1110 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE118, ik5.g);
                    h7z.f(r11, j39Var119, ik5.e);
                    h7z.f(r11, huhVar118, ik5.h);
                    h7z.f(r11, zj20Var118, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var119.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111116, b118), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111119 = rekVar1111;
                    r11.A0(658991134, r1111119);
                    r1111119.a(mapView111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11111110 = obkVar1112;
                    r11.A0(658991220, r11111110);
                    r11111110.a(mapView111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar1111;
                    kj5Var3 = kj5Var111111111111111;
                    o7lVar3 = o7lVar1112;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111119;
                    r8 = r11111110;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111112);
                            obj = kj5Var111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111118 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111118.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111118;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111114);
                            obj = kj5Var111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111119 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111119.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111119;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1113 = o7lVar2;
                    s5o s5oVar1112 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b119 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111117);
                        obj2 = mapView111117;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111118 = (MapView) obj2;
                    ghj.c(mapView111118, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE119 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var1110 = (j39) r11.n(lm5.h);
                    huh huhVar119 = (huh) r11.n(lm5.n);
                    zj20 zj20Var119 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1113 = obkVar4;
                    boolean z1111 = z;
                    rek rekVar1112 = rekVar3;
                    ?? gh5Var1110 = new gh5(z1111, -2123382363, new hz6(o7lVar1113, z1111 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE119, ik5.g);
                    h7z.f(r11, j39Var1110, ik5.e);
                    h7z.f(r11, huhVar119, ik5.h);
                    h7z.f(r11, zj20Var119, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var1110.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111118, b119), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r11111111 = rekVar1112;
                    r11.A0(658991134, r11111111);
                    r11111111.a(mapView111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11111112 = obkVar1113;
                    r11.A0(658991220, r11111112);
                    r11111112.a(mapView111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1112, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar1112;
                    kj5Var3 = kj5Var111111111111116;
                    o7lVar3 = o7lVar1113;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r11111111;
                    r8 = r11111112;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            obkVar2 = obkVar;
            i11 = i210 | i22;
            i12 = i2 & 256;
            if (i12 != 0) {
                i11 |= 33554432;
            }
            i13 = i2 & 512;
            if (i13 != 0) {
                i11 |= 268435456;
            }
            if ((i2 & 768) != 768) {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111117 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111117);
                        obj = kj5Var111111111111117;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111118 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111110 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111110.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111110;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111118;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111119 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111119);
                        obj = kj5Var111111111111119;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111110 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111110;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1114 = o7lVar2;
                s5o s5oVar1113 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b1110 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView111119);
                    obj2 = mapView111119;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111110 = (MapView) obj2;
                ghj.c(mapView1111110, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE1110 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var1111 = (j39) r11.n(lm5.h);
                huh huhVar1110 = (huh) r11.n(lm5.n);
                zj20 zj20Var1110 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111111 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1114 = obkVar4;
                boolean z1112 = z;
                rek rekVar1113 = rekVar3;
                ?? gh5Var1111 = new gh5(z1112, -2123382363, new hz6(o7lVar1114, z1112 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE1110, ik5.g);
                h7z.f(r11, j39Var1111, ik5.e);
                h7z.f(r11, huhVar1110, ik5.h);
                h7z.f(r11, zj20Var1110, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var1111.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111110, b1110), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111113 = rekVar1113;
                r11.A0(658991134, r11111113);
                r11111113.a(mapView1111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111114 = obkVar1114;
                r11.A0(658991220, r11111114);
                r11111114.a(mapView1111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1113, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1113;
                kj5Var3 = kj5Var1111111111111111;
                o7lVar3 = o7lVar1114;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111113;
                r8 = r11111114;
                r12 = r11;
            } else {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111112 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111112);
                        obj = kj5Var1111111111111112;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111113 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111112 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111112.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111112;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111113;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111114 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111114);
                        obj = kj5Var1111111111111114;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111115 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111113 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111113.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111113;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111115;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1115 = o7lVar2;
                s5o s5oVar1114 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b1111 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView1111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView1111111);
                    obj2 = mapView1111111;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111112 = (MapView) obj2;
                ghj.c(mapView1111112, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE1111 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var1112 = (j39) r11.n(lm5.h);
                huh huhVar1111 = (huh) r11.n(lm5.n);
                zj20 zj20Var1111 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111116 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1115 = obkVar4;
                boolean z1113 = z;
                rek rekVar1114 = rekVar3;
                ?? gh5Var1112 = new gh5(z1113, -2123382363, new hz6(o7lVar1115, z1113 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE1111, ik5.g);
                h7z.f(r11, j39Var1112, ik5.e);
                h7z.f(r11, huhVar1111, ik5.h);
                h7z.f(r11, zj20Var1111, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var1112.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111112, b1111), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111115 = rekVar1114;
                r11.A0(658991134, r11111115);
                r11111115.a(mapView1111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111116 = obkVar1115;
                r11.A0(658991220, r11111116);
                r11111116.a(mapView1111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1114, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1114;
                kj5Var3 = kj5Var1111111111111116;
                o7lVar3 = o7lVar1115;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111115;
                r8 = r11111116;
                r12 = r11;
            }
            f6sVarE2 = r12.E();
            if (f6sVarE2 == null) {
                return;
            }
            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
        }
        i19 = i3 | 400;
        y3eVar6 = y3eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                y3eVar7 = y3eVar2;
                if (wceVar2.h(y3eVar7)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i19 |= i5;
                y3eVar8 = y3eVar7;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((57344 & i) == 0) {
                    y3eVar9 = y3eVar3;
                    if (wceVar2.h(y3eVar9)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i19 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((458752 & i) == 0) {
                        y3eVar10 = y3eVar4;
                        if (wceVar2.h(y3eVar10)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i19 |= i9;
                    }
                    if ((i2 & 64) == 0) {
                        i10 = 524288;
                    } else {
                        i10 = 524288;
                    }
                    int i211 = i19 | i10;
                    if ((i2 & 128) == 0) {
                        obkVar2 = obkVar;
                        if (wceVar2.h(obkVar2)) {
                        }
                        i11 = i211 | i22;
                        i12 = i2 & 256;
                        if (i12 != 0) {
                            i11 |= 33554432;
                        }
                        i13 = i2 & 512;
                        if (i13 != 0) {
                            i11 |= 268435456;
                        }
                        if ((i2 & 768) != 768) {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var1111111111111117 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var1111111111111117);
                                    obj = kj5Var1111111111111117;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var1111111111111118 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1111114 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1111114.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1111114;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var1111111111111118;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var1111111111111119 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var1111111111111119);
                                    obj = kj5Var1111111111111119;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11111111111111110 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1111115 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1111115.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1111115;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11111111111111110;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar1116 = o7lVar2;
                            s5o s5oVar1115 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b1112 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView1111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView1111113);
                                obj2 = mapView1111113;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView1111114 = (MapView) obj2;
                            ghj.c(mapView1111114, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE1112 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var1113 = (j39) r11.n(lm5.h);
                            huh huhVar1112 = (huh) r11.n(lm5.n);
                            zj20 zj20Var1112 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var11111111111111111 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar1116 = obkVar4;
                            boolean z1114 = z;
                            rek rekVar1115 = rekVar3;
                            ?? gh5Var1113 = new gh5(z1114, -2123382363, new hz6(o7lVar1116, z1114 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE1112, ik5.g);
                            h7z.f(r11, j39Var1113, ik5.e);
                            h7z.f(r11, huhVar1112, ik5.h);
                            h7z.f(r11, zj20Var1112, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var1113.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView1111114, b1112), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView1111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView1111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView1111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r11111117 = rekVar1115;
                            r11.A0(658991134, r11111117);
                            r11111117.a(mapView1111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r11111118 = obkVar1116;
                            r11.A0(658991220, r11111118);
                            r11111118.a(mapView1111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView1111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1115, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar1115;
                            kj5Var3 = kj5Var11111111111111111;
                            o7lVar3 = o7lVar1116;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r11111117;
                            r8 = r11111118;
                            r12 = r11;
                        } else {
                            wceVar2.y0();
                            i14 = i & 1;
                            pk5Var = qk5.a;
                            l7lVar = l7l.b;
                            if (i14 != 0) {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11111111111111112 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11111111111111112);
                                    obj = kj5Var11111111111111112;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11111111111111113 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1111116 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1111116.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1111116;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11111111111111113;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            } else {
                                if (i18 != 0) {
                                    o7lVar2 = l7lVar;
                                }
                                j39Var = (j39) wceVar2.n(lm5.h);
                                wceVar2.G0(-492369756);
                                objO0 = wceVar2.o0();
                                if (objO0 == pk5Var) {
                                    kj5 kj5Var11111111111111114 = new kj5(j39Var.b());
                                    wceVar2.R0(kj5Var11111111111111114);
                                    obj = kj5Var11111111111111114;
                                } else {
                                    obj = objO0;
                                }
                                wceVar2.w(false);
                                kj5 kj5Var11111111111111115 = (kj5) obj;
                                i15 = i11 & (-113);
                                if (i20 != 0) {
                                    y3eVar6 = fi5.a;
                                }
                                if (i4 != 0) {
                                    y3eVar11 = fi5.b;
                                } else {
                                    y3eVar11 = y3eVar8;
                                }
                                if (i6 != 0) {
                                    y3eVar12 = fi5.c;
                                } else {
                                    y3eVar12 = y3eVar9;
                                }
                                if (i8 != 0) {
                                    y3eVar13 = fi5.d;
                                } else {
                                    y3eVar13 = y3eVar10;
                                }
                                if ((i2 & 64) != 0) {
                                    wceVar2.G0(-135744814);
                                    i16 = 0;
                                    wce wceVar1111117 = wceVar2;
                                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                    wceVar1111117.w(false);
                                    i15 = i11 & (-3670129);
                                    wceVar = wceVar1111117;
                                } else {
                                    wceVar = wceVar2;
                                    i16 = 0;
                                    rekVar2 = rekVar;
                                }
                                if ((i2 & 128) != 0) {
                                    wceVar.G0(-231233878);
                                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                    wceVar.w(i16);
                                    i15 &= -29360129;
                                } else {
                                    obkVar3 = obkVar;
                                }
                                if (i12 != 0) {
                                    o5oVar2 = null;
                                } else {
                                    o5oVar2 = o5oVar;
                                }
                                if (i13 != 0) {
                                    s5oVar2 = null;
                                } else {
                                    s5oVar2 = s5oVar;
                                }
                                kj5Var2 = kj5Var11111111111111115;
                                i17 = i15;
                                r3 = y3eVar6;
                                r5 = y3eVar12;
                                o7lVar2 = o7lVar2;
                                obkVar4 = obkVar3;
                                o5oVar3 = o5oVar2;
                                r6 = y3eVar13;
                                r9 = y3eVar11;
                                rekVar3 = rekVar2;
                                r11 = wceVar;
                            }
                            r11.x();
                            o5oVar4 = o5oVar3;
                            r11.G0(658990358);
                            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                                o7lVar4 = o7lVar2;
                                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                                r11.w(false);
                                f6sVarE = r11.E();
                                if (f6sVarE == null) {
                                    return;
                                }
                                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                                return;
                            }
                            o7l o7lVar1117 = o7lVar2;
                            s5o s5oVar1116 = s5oVar2;
                            r11.w(false);
                            r11.A0(658990505, kj5Var2);
                            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                            r11.G0(-492369756);
                            objO1 = r11.o0();
                            byte b1113 = 3;
                            if (objO1 == pk5Var) {
                                ck5.a.increment();
                                kj5Var2.getClass();
                                context.getClass();
                                z = true;
                                MapView mapView1111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                                r11.R0(mapView1111115);
                                obj2 = mapView1111115;
                            } else {
                                z = true;
                                obj2 = objO1;
                            }
                            r11.w(false);
                            MapView mapView1111116 = (MapView) obj2;
                            ghj.c(mapView1111116, r11, 8);
                            r11.G0(733328855);
                            uj3 uj3VarE1113 = rj3.e(jy9.c, false, r11, 0);
                            r11.G0(-1323940314);
                            j39 j39Var1114 = (j39) r11.n(lm5.h);
                            huh huhVar1113 = (huh) r11.n(lm5.n);
                            zj20 zj20Var1113 = (zj20) r11.n(lm5.t);
                            jk5.j0.getClass();
                            kj5 kj5Var11111111111111116 = kj5Var2;
                            vuhVar = ik5.b;
                            obk obkVar1117 = obkVar4;
                            boolean z1115 = z;
                            rek rekVar1116 = rekVar3;
                            ?? gh5Var1114 = new gh5(z1115, -2123382363, new hz6(o7lVar1117, z1115 ? (byte) 1 : (byte) 0));
                            r11.J0();
                            if (r11.S) {
                                r11.o(vuhVar);
                            } else {
                                r11.U0();
                            }
                            r11.y = false;
                            h7z.f(r11, uj3VarE1113, ik5.g);
                            h7z.f(r11, j39Var1114, ik5.e);
                            h7z.f(r11, huhVar1113, ik5.h);
                            h7z.f(r11, zj20Var1113, ik5.i);
                            if (r11.z >= 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            r11.y = z2;
                            gh5Var1114.invoke(new fiw(r11), r11, 0);
                            r11.G0(2058660585);
                            r11.G0(-2137368960);
                            r11.G0(-399701627);
                            szr.b(new jek(mapView1111116, b1113), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                            r3.invoke(new psj(mapView1111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                            r9.invoke(new x9k(mapView1111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                            r6.invoke(new npj(mapView1111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                            r11.w(false);
                            r11.w(false);
                            r11.w(false);
                            r11.w(true);
                            r11.w(false);
                            r11.w(false);
                            ?? r11111119 = rekVar1116;
                            r11.A0(658991134, r11111119);
                            r11111119.a(mapView1111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            ?? r111111110 = obkVar1117;
                            r11.A0(658991220, r111111110);
                            r111111110.a(mapView1111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                            r11.w(false);
                            y3eVar14 = y3eVar5;
                            isg.k(r11, Unit.a, new zc6(mapView1111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1116, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                            r11.w(false);
                            r4 = r9;
                            o5oVar5 = o5oVar4;
                            s5oVar3 = s5oVar1116;
                            kj5Var3 = kj5Var11111111111111116;
                            o7lVar3 = o7lVar1117;
                            r14 = r3;
                            r13 = r5;
                            r10 = r6;
                            r7 = r11111119;
                            r8 = r111111110;
                            r12 = r11;
                        }
                        f6sVarE2 = r12.E();
                        if (f6sVarE2 == null) {
                            return;
                        }
                        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                    }
                    obkVar2 = obkVar;
                    i11 = i211 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111111111117);
                                obj = kj5Var11111111111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11111111111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111118 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111118.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111118;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11111111111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111111111119);
                                obj = kj5Var11111111111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111119 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111119.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111119;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar1118 = o7lVar2;
                        s5o s5oVar1117 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b1114 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1111117);
                            obj2 = mapView1111117;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView1111118 = (MapView) obj2;
                        ghj.c(mapView1111118, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE1114 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var1115 = (j39) r11.n(lm5.h);
                        huh huhVar1114 = (huh) r11.n(lm5.n);
                        zj20 zj20Var1114 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111111111111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar1118 = obkVar4;
                        boolean z1116 = z;
                        rek rekVar1117 = rekVar3;
                        ?? gh5Var1115 = new gh5(z1116, -2123382363, new hz6(o7lVar1118, z1116 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE1114, ik5.g);
                        h7z.f(r11, j39Var1115, ik5.e);
                        h7z.f(r11, huhVar1114, ik5.h);
                        h7z.f(r11, zj20Var1114, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var1115.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView1111118, b1114), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView1111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView1111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView1111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111111 = rekVar1117;
                        r11.A0(658991134, r111111111);
                        r111111111.a(mapView1111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111112 = obkVar1118;
                        r11.A0(658991220, r111111112);
                        r111111112.a(mapView1111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView1111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1117, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar1117;
                        kj5Var3 = kj5Var111111111111111111;
                        o7lVar3 = o7lVar1118;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111111;
                        r8 = r111111112;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111112);
                                obj = kj5Var111111111111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111110 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111110.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111110;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111114);
                                obj = kj5Var111111111111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111111 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111111.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111111;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar1119 = o7lVar2;
                        s5o s5oVar1118 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b1115 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1111119);
                            obj2 = mapView1111119;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11111110 = (MapView) obj2;
                        ghj.c(mapView11111110, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE1115 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var1116 = (j39) r11.n(lm5.h);
                        huh huhVar1115 = (huh) r11.n(lm5.n);
                        zj20 zj20Var1115 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111111111111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar1119 = obkVar4;
                        boolean z1117 = z;
                        rek rekVar1118 = rekVar3;
                        ?? gh5Var1116 = new gh5(z1117, -2123382363, new hz6(o7lVar1119, z1117 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE1115, ik5.g);
                        h7z.f(r11, j39Var1116, ik5.e);
                        h7z.f(r11, huhVar1115, ik5.h);
                        h7z.f(r11, zj20Var1115, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var1116.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11111110, b1115), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111113 = rekVar1118;
                        r11.A0(658991134, r111111113);
                        r111111113.a(mapView11111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111114 = obkVar1119;
                        r11.A0(658991220, r111111114);
                        r111111114.a(mapView11111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1118, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar1118;
                        kj5Var3 = kj5Var111111111111111116;
                        o7lVar3 = o7lVar1119;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111113;
                        r8 = r111111114;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                i19 |= 196608;
                y3eVar10 = y3eVar4;
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i212 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i212 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111117);
                                obj = kj5Var111111111111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111112 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111112.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111112;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111119);
                                obj = kj5Var111111111111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111113 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111113.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111113;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar11110 = o7lVar2;
                        s5o s5oVar1119 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b1116 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11111111);
                            obj2 = mapView11111111;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11111112 = (MapView) obj2;
                        ghj.c(mapView11111112, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE1116 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var1117 = (j39) r11.n(lm5.h);
                        huh huhVar1116 = (huh) r11.n(lm5.n);
                        zj20 zj20Var1116 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar11110 = obkVar4;
                        boolean z1118 = z;
                        rek rekVar1119 = rekVar3;
                        ?? gh5Var1117 = new gh5(z1118, -2123382363, new hz6(o7lVar11110, z1118 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE1116, ik5.g);
                        h7z.f(r11, j39Var1117, ik5.e);
                        h7z.f(r11, huhVar1116, ik5.h);
                        h7z.f(r11, zj20Var1116, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var1117.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11111112, b1116), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111115 = rekVar1119;
                        r11.A0(658991134, r111111115);
                        r111111115.a(mapView11111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111116 = obkVar11110;
                        r11.A0(658991220, r111111116);
                        r111111116.a(mapView11111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1119, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar1119;
                        kj5Var3 = kj5Var1111111111111111111;
                        o7lVar3 = o7lVar11110;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111115;
                        r8 = r111111116;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111111111112);
                                obj = kj5Var1111111111111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111114 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111114.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111114;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111111111114);
                                obj = kj5Var1111111111111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar11111115 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar11111115.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar11111115;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar11111 = o7lVar2;
                        s5o s5oVar11110 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b1117 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11111113);
                            obj2 = mapView11111113;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView11111114 = (MapView) obj2;
                        ghj.c(mapView11111114, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE1117 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var1118 = (j39) r11.n(lm5.h);
                        huh huhVar1117 = (huh) r11.n(lm5.n);
                        zj20 zj20Var1117 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar11111 = obkVar4;
                        boolean z1119 = z;
                        rek rekVar11110 = rekVar3;
                        ?? gh5Var1118 = new gh5(z1119, -2123382363, new hz6(o7lVar11111, z1119 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE1117, ik5.g);
                        h7z.f(r11, j39Var1118, ik5.e);
                        h7z.f(r11, huhVar1117, ik5.h);
                        h7z.f(r11, zj20Var1117, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var1118.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView11111114, b1117), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView11111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView11111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView11111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111117 = rekVar11110;
                        r11.A0(658991134, r111111117);
                        r111111117.a(mapView11111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111118 = obkVar11111;
                        r11.A0(658991220, r111111118);
                        r111111118.a(mapView11111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView11111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11110, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar11110;
                        kj5Var3 = kj5Var1111111111111111116;
                        o7lVar3 = o7lVar11111;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111117;
                        r8 = r111111118;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i212 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111117);
                            obj = kj5Var1111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111116 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111116.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111116;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111119);
                            obj = kj5Var1111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111117 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111117.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111117;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11112 = o7lVar2;
                    s5o s5oVar11111 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b1118 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11111115);
                        obj2 = mapView11111115;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111116 = (MapView) obj2;
                    ghj.c(mapView11111116, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE1118 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var1119 = (j39) r11.n(lm5.h);
                    huh huhVar1118 = (huh) r11.n(lm5.n);
                    zj20 zj20Var1118 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11112 = obkVar4;
                    boolean z11110 = z;
                    rek rekVar11111 = rekVar3;
                    ?? gh5Var1119 = new gh5(z11110, -2123382363, new hz6(o7lVar11112, z11110 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE1118, ik5.g);
                    h7z.f(r11, j39Var1119, ik5.e);
                    h7z.f(r11, huhVar1118, ik5.h);
                    h7z.f(r11, zj20Var1118, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var1119.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111116, b1118), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111111119 = rekVar11111;
                    r11.A0(658991134, r111111119);
                    r111111119.a(mapView11111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111110 = obkVar11112;
                    r11.A0(658991220, r1111111110);
                    r1111111110.a(mapView11111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11111, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11111;
                    kj5Var3 = kj5Var11111111111111111111;
                    o7lVar3 = o7lVar11112;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111111119;
                    r8 = r1111111110;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111112);
                            obj = kj5Var11111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111118 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111118.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111118;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111114);
                            obj = kj5Var11111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111119 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111119.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111119;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11113 = o7lVar2;
                    s5o s5oVar11112 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b1119 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11111117);
                        obj2 = mapView11111117;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111118 = (MapView) obj2;
                    ghj.c(mapView11111118, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE1119 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var11110 = (j39) r11.n(lm5.h);
                    huh huhVar1119 = (huh) r11.n(lm5.n);
                    zj20 zj20Var1119 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11113 = obkVar4;
                    boolean z11111 = z;
                    rek rekVar11112 = rekVar3;
                    ?? gh5Var11110 = new gh5(z11111, -2123382363, new hz6(o7lVar11113, z11111 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE1119, ik5.g);
                    h7z.f(r11, j39Var11110, ik5.e);
                    h7z.f(r11, huhVar1119, ik5.h);
                    h7z.f(r11, zj20Var1119, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var11110.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111118, b1119), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111111111 = rekVar11112;
                    r11.A0(658991134, r1111111111);
                    r1111111111.a(mapView11111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111112 = obkVar11113;
                    r11.A0(658991220, r1111111112);
                    r1111111112.a(mapView11111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11112, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11112;
                    kj5Var3 = kj5Var11111111111111111116;
                    o7lVar3 = o7lVar11113;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111111111;
                    r8 = r1111111112;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 24576;
            y3eVar9 = y3eVar3;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    y3eVar10 = y3eVar4;
                    if (wceVar2.h(y3eVar10)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i19 |= i9;
                }
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i213 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i213 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111111111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111111111111117);
                                obj = kj5Var11111111111111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var11111111111111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111111110 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111111110.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111111110;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var11111111111111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var11111111111111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var11111111111111111119);
                                obj = kj5Var11111111111111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111111111 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111111111.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111111111;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar11114 = o7lVar2;
                        s5o s5oVar11113 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b11110 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView11111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView11111119);
                            obj2 = mapView11111119;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView111111110 = (MapView) obj2;
                        ghj.c(mapView111111110, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE11110 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var11111 = (j39) r11.n(lm5.h);
                        huh huhVar11110 = (huh) r11.n(lm5.n);
                        zj20 zj20Var11110 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111111111111111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar11114 = obkVar4;
                        boolean z11112 = z;
                        rek rekVar11113 = rekVar3;
                        ?? gh5Var11111 = new gh5(z11112, -2123382363, new hz6(o7lVar11114, z11112 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE11110, ik5.g);
                        h7z.f(r11, j39Var11111, ik5.e);
                        h7z.f(r11, huhVar11110, ik5.h);
                        h7z.f(r11, zj20Var11110, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var11111.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView111111110, b11110), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView111111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView111111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView111111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1111111113 = rekVar11113;
                        r11.A0(658991134, r1111111113);
                        r1111111113.a(mapView111111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1111111114 = obkVar11114;
                        r11.A0(658991220, r1111111114);
                        r1111111114.a(mapView111111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView111111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11113, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar11113;
                        kj5Var3 = kj5Var111111111111111111111;
                        o7lVar3 = o7lVar11114;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1111111113;
                        r8 = r1111111114;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111111112);
                                obj = kj5Var111111111111111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111111112 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111111112.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111111112;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111111114);
                                obj = kj5Var111111111111111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar111111113 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar111111113.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar111111113;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar11115 = o7lVar2;
                        s5o s5oVar11114 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b11111 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView111111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView111111111);
                            obj2 = mapView111111111;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView111111112 = (MapView) obj2;
                        ghj.c(mapView111111112, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE11111 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var11112 = (j39) r11.n(lm5.h);
                        huh huhVar11111 = (huh) r11.n(lm5.n);
                        zj20 zj20Var11111 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var111111111111111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar11115 = obkVar4;
                        boolean z11113 = z;
                        rek rekVar11114 = rekVar3;
                        ?? gh5Var11112 = new gh5(z11113, -2123382363, new hz6(o7lVar11115, z11113 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE11111, ik5.g);
                        h7z.f(r11, j39Var11112, ik5.e);
                        h7z.f(r11, huhVar11111, ik5.h);
                        h7z.f(r11, zj20Var11111, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var11112.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView111111112, b11111), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView111111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView111111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView111111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r1111111115 = rekVar11114;
                        r11.A0(658991134, r1111111115);
                        r1111111115.a(mapView111111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r1111111116 = obkVar11115;
                        r11.A0(658991220, r1111111116);
                        r1111111116.a(mapView111111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView111111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11114, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar11114;
                        kj5Var3 = kj5Var111111111111111111116;
                        o7lVar3 = o7lVar11115;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r1111111115;
                        r8 = r1111111116;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i213 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111111111117);
                            obj = kj5Var111111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111114 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111114.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111114;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111111111119);
                            obj = kj5Var111111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111115 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111115.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111115;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11116 = o7lVar2;
                    s5o s5oVar11115 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b11112 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111113);
                        obj2 = mapView111111113;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111111114 = (MapView) obj2;
                    ghj.c(mapView111111114, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE11112 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var11113 = (j39) r11.n(lm5.h);
                    huh huhVar11112 = (huh) r11.n(lm5.n);
                    zj20 zj20Var11112 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var1111111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11116 = obkVar4;
                    boolean z11114 = z;
                    rek rekVar11115 = rekVar3;
                    ?? gh5Var11113 = new gh5(z11114, -2123382363, new hz6(o7lVar11116, z11114 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE11112, ik5.g);
                    h7z.f(r11, j39Var11113, ik5.e);
                    h7z.f(r11, huhVar11112, ik5.h);
                    h7z.f(r11, zj20Var11112, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var11113.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111111114, b11112), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111111117 = rekVar11115;
                    r11.A0(658991134, r1111111117);
                    r1111111117.a(mapView111111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111118 = obkVar11116;
                    r11.A0(658991220, r1111111118);
                    r1111111118.a(mapView111111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11115, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11115;
                    kj5Var3 = kj5Var1111111111111111111111;
                    o7lVar3 = o7lVar11116;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111111117;
                    r8 = r1111111118;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111112);
                            obj = kj5Var1111111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111116 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111116.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111116;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111114);
                            obj = kj5Var1111111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111117 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111117.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111117;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11117 = o7lVar2;
                    s5o s5oVar11116 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b11113 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111115);
                        obj2 = mapView111111115;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111111116 = (MapView) obj2;
                    ghj.c(mapView111111116, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE11113 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var11114 = (j39) r11.n(lm5.h);
                    huh huhVar11113 = (huh) r11.n(lm5.n);
                    zj20 zj20Var11113 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var1111111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11117 = obkVar4;
                    boolean z11115 = z;
                    rek rekVar11116 = rekVar3;
                    ?? gh5Var11114 = new gh5(z11115, -2123382363, new hz6(o7lVar11117, z11115 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE11113, ik5.g);
                    h7z.f(r11, j39Var11114, ik5.e);
                    h7z.f(r11, huhVar11113, ik5.h);
                    h7z.f(r11, zj20Var11113, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var11114.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111111116, b11113), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111111119 = rekVar11116;
                    r11.A0(658991134, r1111111119);
                    r1111111119.a(mapView111111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11111111110 = obkVar11117;
                    r11.A0(658991220, r11111111110);
                    r11111111110.a(mapView111111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11116, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11116;
                    kj5Var3 = kj5Var1111111111111111111116;
                    o7lVar3 = o7lVar11117;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111111119;
                    r8 = r11111111110;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 196608;
            y3eVar10 = y3eVar4;
            if ((i2 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            int i214 = i19 | i10;
            if ((i2 & 128) == 0) {
                obkVar2 = obkVar;
                if (wceVar2.h(obkVar2)) {
                }
                i11 = i214 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111117);
                            obj = kj5Var1111111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111118 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111118.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111118;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111119);
                            obj = kj5Var1111111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111119 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111119.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111119;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11118 = o7lVar2;
                    s5o s5oVar11117 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b11114 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111117);
                        obj2 = mapView111111117;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111111118 = (MapView) obj2;
                    ghj.c(mapView111111118, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE11114 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var11115 = (j39) r11.n(lm5.h);
                    huh huhVar11114 = (huh) r11.n(lm5.n);
                    zj20 zj20Var11114 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11118 = obkVar4;
                    boolean z11116 = z;
                    rek rekVar11117 = rekVar3;
                    ?? gh5Var11115 = new gh5(z11116, -2123382363, new hz6(o7lVar11118, z11116 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE11114, ik5.g);
                    h7z.f(r11, j39Var11115, ik5.e);
                    h7z.f(r11, huhVar11114, ik5.h);
                    h7z.f(r11, zj20Var11114, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var11115.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111111118, b11114), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r11111111111 = rekVar11117;
                    r11.A0(658991134, r11111111111);
                    r11111111111.a(mapView111111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11111111112 = obkVar11118;
                    r11.A0(658991220, r11111111112);
                    r11111111112.a(mapView111111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11117, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11117;
                    kj5Var3 = kj5Var11111111111111111111111;
                    o7lVar3 = o7lVar11118;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r11111111111;
                    r8 = r11111111112;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111112);
                            obj = kj5Var11111111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar1111111110 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar1111111110.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar1111111110;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111114);
                            obj = kj5Var11111111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar1111111111 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar1111111111.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar1111111111;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar11119 = o7lVar2;
                    s5o s5oVar11118 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b11115 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111119);
                        obj2 = mapView111111119;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView1111111110 = (MapView) obj2;
                    ghj.c(mapView1111111110, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE11115 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var11116 = (j39) r11.n(lm5.h);
                    huh huhVar11115 = (huh) r11.n(lm5.n);
                    zj20 zj20Var11115 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar11119 = obkVar4;
                    boolean z11117 = z;
                    rek rekVar11118 = rekVar3;
                    ?? gh5Var11116 = new gh5(z11117, -2123382363, new hz6(o7lVar11119, z11117 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE11115, ik5.g);
                    h7z.f(r11, j39Var11116, ik5.e);
                    h7z.f(r11, huhVar11115, ik5.h);
                    h7z.f(r11, zj20Var11115, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var11116.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView1111111110, b11115), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView1111111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView1111111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView1111111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r11111111113 = rekVar11118;
                    r11.A0(658991134, r11111111113);
                    r11111111113.a(mapView1111111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r11111111114 = obkVar11119;
                    r11.A0(658991220, r11111111114);
                    r11111111114.a(mapView1111111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView1111111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11118, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar11118;
                    kj5Var3 = kj5Var11111111111111111111116;
                    o7lVar3 = o7lVar11119;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r11111111113;
                    r8 = r11111111114;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            obkVar2 = obkVar;
            i11 = i214 | i22;
            i12 = i2 & 256;
            if (i12 != 0) {
                i11 |= 33554432;
            }
            i13 = i2 & 512;
            if (i13 != 0) {
                i11 |= 268435456;
            }
            if ((i2 & 768) != 768) {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var11111111111111111111117 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var11111111111111111111117);
                        obj = kj5Var11111111111111111111117;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var11111111111111111111118 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111112 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111112.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111112;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var11111111111111111111118;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var11111111111111111111119 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var11111111111111111111119);
                        obj = kj5Var11111111111111111111119;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111110 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111113 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111113.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111113;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111110;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar111110 = o7lVar2;
                s5o s5oVar11119 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b11116 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView1111111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView1111111111);
                    obj2 = mapView1111111111;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111111112 = (MapView) obj2;
                ghj.c(mapView1111111112, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE11116 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var11117 = (j39) r11.n(lm5.h);
                huh huhVar11116 = (huh) r11.n(lm5.n);
                zj20 zj20Var11116 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var111111111111111111111111 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar111110 = obkVar4;
                boolean z11118 = z;
                rek rekVar11119 = rekVar3;
                ?? gh5Var11117 = new gh5(z11118, -2123382363, new hz6(o7lVar111110, z11118 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE11116, ik5.g);
                h7z.f(r11, j39Var11117, ik5.e);
                h7z.f(r11, huhVar11116, ik5.h);
                h7z.f(r11, zj20Var11116, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var11117.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111111112, b11116), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111111115 = rekVar11119;
                r11.A0(658991134, r11111111115);
                r11111111115.a(mapView1111111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111116 = obkVar111110;
                r11.A0(658991220, r11111111116);
                r11111111116.a(mapView1111111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar11119, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar11119;
                kj5Var3 = kj5Var111111111111111111111111;
                o7lVar3 = o7lVar111110;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111111115;
                r8 = r11111111116;
                r12 = r11;
            } else {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111112 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111112);
                        obj = kj5Var111111111111111111111112;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111113 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111114 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111114.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111114;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111113;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111114 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111114);
                        obj = kj5Var111111111111111111111114;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111115 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111115 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111115.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111115;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111115;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar111111 = o7lVar2;
                s5o s5oVar111110 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b11117 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView1111111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView1111111113);
                    obj2 = mapView1111111113;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111111114 = (MapView) obj2;
                ghj.c(mapView1111111114, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE11117 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var11118 = (j39) r11.n(lm5.h);
                huh huhVar11117 = (huh) r11.n(lm5.n);
                zj20 zj20Var11117 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var111111111111111111111116 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar111111 = obkVar4;
                boolean z11119 = z;
                rek rekVar111110 = rekVar3;
                ?? gh5Var11118 = new gh5(z11119, -2123382363, new hz6(o7lVar111111, z11119 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE11117, ik5.g);
                h7z.f(r11, j39Var11118, ik5.e);
                h7z.f(r11, huhVar11117, ik5.h);
                h7z.f(r11, zj20Var11117, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var11118.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111111114, b11117), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111111117 = rekVar111110;
                r11.A0(658991134, r11111111117);
                r11111111117.a(mapView1111111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111118 = obkVar111111;
                r11.A0(658991220, r11111111118);
                r11111111118.a(mapView1111111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111110, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar111110;
                kj5Var3 = kj5Var111111111111111111111116;
                o7lVar3 = o7lVar111111;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111111117;
                r8 = r11111111118;
                r12 = r11;
            }
            f6sVarE2 = r12.E();
            if (f6sVarE2 == null) {
                return;
            }
            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
        }
        i19 |= 3072;
        y3eVar8 = y3eVar2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((57344 & i) == 0) {
                y3eVar9 = y3eVar3;
                if (wceVar2.h(y3eVar9)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i19 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((458752 & i) == 0) {
                    y3eVar10 = y3eVar4;
                    if (wceVar2.h(y3eVar10)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i19 |= i9;
                }
                if ((i2 & 64) == 0) {
                    i10 = 524288;
                } else {
                    i10 = 524288;
                }
                int i215 = i19 | i10;
                if ((i2 & 128) == 0) {
                    obkVar2 = obkVar;
                    if (wceVar2.h(obkVar2)) {
                    }
                    i11 = i215 | i22;
                    i12 = i2 & 256;
                    if (i12 != 0) {
                        i11 |= 33554432;
                    }
                    i13 = i2 & 512;
                    if (i13 != 0) {
                        i11 |= 268435456;
                    }
                    if ((i2 & 768) != 768) {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111111111117 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111111111117);
                                obj = kj5Var111111111111111111111117;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var111111111111111111111118 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111111116 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111111116.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111111116;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var111111111111111111111118;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var111111111111111111111119 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var111111111111111111111119);
                                obj = kj5Var111111111111111111111119;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111111111110 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111111117 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111111117.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111111117;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111111111110;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar111112 = o7lVar2;
                        s5o s5oVar111111 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b11118 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1111111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1111111115);
                            obj2 = mapView1111111115;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView1111111116 = (MapView) obj2;
                        ghj.c(mapView1111111116, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE11118 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var11119 = (j39) r11.n(lm5.h);
                        huh huhVar11118 = (huh) r11.n(lm5.n);
                        zj20 zj20Var11118 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111111111111111111 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar111112 = obkVar4;
                        boolean z111110 = z;
                        rek rekVar111111 = rekVar3;
                        ?? gh5Var11119 = new gh5(z111110, -2123382363, new hz6(o7lVar111112, z111110 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE11118, ik5.g);
                        h7z.f(r11, j39Var11119, ik5.e);
                        h7z.f(r11, huhVar11118, ik5.h);
                        h7z.f(r11, zj20Var11118, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var11119.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView1111111116, b11118), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView1111111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView1111111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView1111111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r11111111119 = rekVar111111;
                        r11.A0(658991134, r11111111119);
                        r11111111119.a(mapView1111111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111111110 = obkVar111112;
                        r11.A0(658991220, r111111111110);
                        r111111111110.a(mapView1111111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView1111111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111111, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar111111;
                        kj5Var3 = kj5Var1111111111111111111111111;
                        o7lVar3 = o7lVar111112;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r11111111119;
                        r8 = r111111111110;
                        r12 = r11;
                    } else {
                        wceVar2.y0();
                        i14 = i & 1;
                        pk5Var = qk5.a;
                        l7lVar = l7l.b;
                        if (i14 != 0) {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111111111111111112 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111111111111111112);
                                obj = kj5Var1111111111111111111111112;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111111111113 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111111118 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111111118.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111111118;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111111111113;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        } else {
                            if (i18 != 0) {
                                o7lVar2 = l7lVar;
                            }
                            j39Var = (j39) wceVar2.n(lm5.h);
                            wceVar2.G0(-492369756);
                            objO0 = wceVar2.o0();
                            if (objO0 == pk5Var) {
                                kj5 kj5Var1111111111111111111111114 = new kj5(j39Var.b());
                                wceVar2.R0(kj5Var1111111111111111111111114);
                                obj = kj5Var1111111111111111111111114;
                            } else {
                                obj = objO0;
                            }
                            wceVar2.w(false);
                            kj5 kj5Var1111111111111111111111115 = (kj5) obj;
                            i15 = i11 & (-113);
                            if (i20 != 0) {
                                y3eVar6 = fi5.a;
                            }
                            if (i4 != 0) {
                                y3eVar11 = fi5.b;
                            } else {
                                y3eVar11 = y3eVar8;
                            }
                            if (i6 != 0) {
                                y3eVar12 = fi5.c;
                            } else {
                                y3eVar12 = y3eVar9;
                            }
                            if (i8 != 0) {
                                y3eVar13 = fi5.d;
                            } else {
                                y3eVar13 = y3eVar10;
                            }
                            if ((i2 & 64) != 0) {
                                wceVar2.G0(-135744814);
                                i16 = 0;
                                wce wceVar1111111119 = wceVar2;
                                rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                                wceVar1111111119.w(false);
                                i15 = i11 & (-3670129);
                                wceVar = wceVar1111111119;
                            } else {
                                wceVar = wceVar2;
                                i16 = 0;
                                rekVar2 = rekVar;
                            }
                            if ((i2 & 128) != 0) {
                                wceVar.G0(-231233878);
                                obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                                wceVar.w(i16);
                                i15 &= -29360129;
                            } else {
                                obkVar3 = obkVar;
                            }
                            if (i12 != 0) {
                                o5oVar2 = null;
                            } else {
                                o5oVar2 = o5oVar;
                            }
                            if (i13 != 0) {
                                s5oVar2 = null;
                            } else {
                                s5oVar2 = s5oVar;
                            }
                            kj5Var2 = kj5Var1111111111111111111111115;
                            i17 = i15;
                            r3 = y3eVar6;
                            r5 = y3eVar12;
                            o7lVar2 = o7lVar2;
                            obkVar4 = obkVar3;
                            o5oVar3 = o5oVar2;
                            r6 = y3eVar13;
                            r9 = y3eVar11;
                            rekVar3 = rekVar2;
                            r11 = wceVar;
                        }
                        r11.x();
                        o5oVar4 = o5oVar3;
                        r11.G0(658990358);
                        if (((Boolean) r11.n(jog.a)).booleanValue()) {
                            o7lVar4 = o7lVar2;
                            baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                            r11.w(false);
                            f6sVarE = r11.E();
                            if (f6sVarE == null) {
                                return;
                            }
                            f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                            return;
                        }
                        o7l o7lVar111113 = o7lVar2;
                        s5o s5oVar111112 = s5oVar2;
                        r11.w(false);
                        r11.A0(658990505, kj5Var2);
                        context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                        r11.G0(-492369756);
                        objO1 = r11.o0();
                        byte b11119 = 3;
                        if (objO1 == pk5Var) {
                            ck5.a.increment();
                            kj5Var2.getClass();
                            context.getClass();
                            z = true;
                            MapView mapView1111111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                            r11.R0(mapView1111111117);
                            obj2 = mapView1111111117;
                        } else {
                            z = true;
                            obj2 = objO1;
                        }
                        r11.w(false);
                        MapView mapView1111111118 = (MapView) obj2;
                        ghj.c(mapView1111111118, r11, 8);
                        r11.G0(733328855);
                        uj3 uj3VarE11119 = rj3.e(jy9.c, false, r11, 0);
                        r11.G0(-1323940314);
                        j39 j39Var111110 = (j39) r11.n(lm5.h);
                        huh huhVar11119 = (huh) r11.n(lm5.n);
                        zj20 zj20Var11119 = (zj20) r11.n(lm5.t);
                        jk5.j0.getClass();
                        kj5 kj5Var1111111111111111111111116 = kj5Var2;
                        vuhVar = ik5.b;
                        obk obkVar111113 = obkVar4;
                        boolean z111111 = z;
                        rek rekVar111112 = rekVar3;
                        ?? gh5Var111110 = new gh5(z111111, -2123382363, new hz6(o7lVar111113, z111111 ? (byte) 1 : (byte) 0));
                        r11.J0();
                        if (r11.S) {
                            r11.o(vuhVar);
                        } else {
                            r11.U0();
                        }
                        r11.y = false;
                        h7z.f(r11, uj3VarE11119, ik5.g);
                        h7z.f(r11, j39Var111110, ik5.e);
                        h7z.f(r11, huhVar11119, ik5.h);
                        h7z.f(r11, zj20Var11119, ik5.i);
                        if (r11.z >= 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        r11.y = z2;
                        gh5Var111110.invoke(new fiw(r11), r11, 0);
                        r11.G0(2058660585);
                        r11.G0(-2137368960);
                        r11.G0(-399701627);
                        szr.b(new jek(mapView1111111118, b11119), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                        r3.invoke(new psj(mapView1111111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                        r9.invoke(new x9k(mapView1111111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                        r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                        r6.invoke(new npj(mapView1111111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                        r11.w(false);
                        r11.w(false);
                        r11.w(false);
                        r11.w(true);
                        r11.w(false);
                        r11.w(false);
                        ?? r111111111111 = rekVar111112;
                        r11.A0(658991134, r111111111111);
                        r111111111111.a(mapView1111111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        ?? r111111111112 = obkVar111113;
                        r11.A0(658991220, r111111111112);
                        r111111111112.a(mapView1111111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                        r11.w(false);
                        y3eVar14 = y3eVar5;
                        isg.k(r11, Unit.a, new zc6(mapView1111111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111112, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                        r11.w(false);
                        r4 = r9;
                        o5oVar5 = o5oVar4;
                        s5oVar3 = s5oVar111112;
                        kj5Var3 = kj5Var1111111111111111111111116;
                        o7lVar3 = o7lVar111113;
                        r14 = r3;
                        r13 = r5;
                        r10 = r6;
                        r7 = r111111111111;
                        r8 = r111111111112;
                        r12 = r11;
                    }
                    f6sVarE2 = r12.E();
                    if (f6sVarE2 == null) {
                        return;
                    }
                    f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
                }
                obkVar2 = obkVar;
                i11 = i215 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111111117);
                            obj = kj5Var1111111111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111110 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111110.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111110;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111111119);
                            obj = kj5Var1111111111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111111 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111111.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111111;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar111114 = o7lVar2;
                    s5o s5oVar111113 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111110 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView1111111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView1111111119);
                        obj2 = mapView1111111119;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111111110 = (MapView) obj2;
                    ghj.c(mapView11111111110, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111110 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111111 = (j39) r11.n(lm5.h);
                    huh huhVar111110 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111110 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar111114 = obkVar4;
                    boolean z111112 = z;
                    rek rekVar111113 = rekVar3;
                    ?? gh5Var111111 = new gh5(z111112, -2123382363, new hz6(o7lVar111114, z111112 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111110, ik5.g);
                    h7z.f(r11, j39Var111111, ik5.e);
                    h7z.f(r11, huhVar111110, ik5.h);
                    h7z.f(r11, zj20Var111110, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111111.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111111110, b111110), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111111111113 = rekVar111113;
                    r11.A0(658991134, r111111111113);
                    r111111111113.a(mapView11111111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r111111111114 = obkVar111114;
                    r11.A0(658991220, r111111111114);
                    r111111111114.a(mapView11111111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111113, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar111113;
                    kj5Var3 = kj5Var11111111111111111111111111;
                    o7lVar3 = o7lVar111114;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111111111113;
                    r8 = r111111111114;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111112);
                            obj = kj5Var11111111111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111112 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111112.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111112;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111114);
                            obj = kj5Var11111111111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111113 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111113.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111113;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar111115 = o7lVar2;
                    s5o s5oVar111114 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111111 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11111111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11111111111);
                        obj2 = mapView11111111111;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111111112 = (MapView) obj2;
                    ghj.c(mapView11111111112, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111111 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111112 = (j39) r11.n(lm5.h);
                    huh huhVar111111 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111111 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar111115 = obkVar4;
                    boolean z111113 = z;
                    rek rekVar111114 = rekVar3;
                    ?? gh5Var111112 = new gh5(z111113, -2123382363, new hz6(o7lVar111115, z111113 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111111, ik5.g);
                    h7z.f(r11, j39Var111112, ik5.e);
                    h7z.f(r11, huhVar111111, ik5.h);
                    h7z.f(r11, zj20Var111111, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111112.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111111112, b111111), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111111111115 = rekVar111114;
                    r11.A0(658991134, r111111111115);
                    r111111111115.a(mapView11111111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r111111111116 = obkVar111115;
                    r11.A0(658991220, r111111111116);
                    r111111111116.a(mapView11111111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111114, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar111114;
                    kj5Var3 = kj5Var11111111111111111111111116;
                    o7lVar3 = o7lVar111115;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111111111115;
                    r8 = r111111111116;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            i19 |= 196608;
            y3eVar10 = y3eVar4;
            if ((i2 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            int i216 = i19 | i10;
            if ((i2 & 128) == 0) {
                obkVar2 = obkVar;
                if (wceVar2.h(obkVar2)) {
                }
                i11 = i216 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111117);
                            obj = kj5Var11111111111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111114 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111114.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111114;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111119);
                            obj = kj5Var11111111111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111115 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111115.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111115;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar111116 = o7lVar2;
                    s5o s5oVar111115 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111112 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11111111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11111111113);
                        obj2 = mapView11111111113;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111111114 = (MapView) obj2;
                    ghj.c(mapView11111111114, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111112 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111113 = (j39) r11.n(lm5.h);
                    huh huhVar111112 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111112 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar111116 = obkVar4;
                    boolean z111114 = z;
                    rek rekVar111115 = rekVar3;
                    ?? gh5Var111113 = new gh5(z111114, -2123382363, new hz6(o7lVar111116, z111114 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111112, ik5.g);
                    h7z.f(r11, j39Var111113, ik5.e);
                    h7z.f(r11, huhVar111112, ik5.h);
                    h7z.f(r11, zj20Var111112, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111113.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111111114, b111112), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111111111117 = rekVar111115;
                    r11.A0(658991134, r111111111117);
                    r111111111117.a(mapView11111111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r111111111118 = obkVar111116;
                    r11.A0(658991220, r111111111118);
                    r111111111118.a(mapView11111111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111115, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar111115;
                    kj5Var3 = kj5Var111111111111111111111111111;
                    o7lVar3 = o7lVar111116;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111111111117;
                    r8 = r111111111118;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111111111111111112);
                            obj = kj5Var111111111111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111116 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111116.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111116;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var111111111111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var111111111111111111111111114);
                            obj = kj5Var111111111111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var111111111111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar11111111117 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar11111111117.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar11111111117;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var111111111111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar111117 = o7lVar2;
                    s5o s5oVar111116 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111113 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView11111111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView11111111115);
                        obj2 = mapView11111111115;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView11111111116 = (MapView) obj2;
                    ghj.c(mapView11111111116, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111113 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111114 = (j39) r11.n(lm5.h);
                    huh huhVar111113 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111113 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var111111111111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar111117 = obkVar4;
                    boolean z111115 = z;
                    rek rekVar111116 = rekVar3;
                    ?? gh5Var111114 = new gh5(z111115, -2123382363, new hz6(o7lVar111117, z111115 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111113, ik5.g);
                    h7z.f(r11, j39Var111114, ik5.e);
                    h7z.f(r11, huhVar111113, ik5.h);
                    h7z.f(r11, zj20Var111113, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111114.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView11111111116, b111113), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView11111111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView11111111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView11111111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r111111111119 = rekVar111116;
                    r11.A0(658991134, r111111111119);
                    r111111111119.a(mapView11111111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111111110 = obkVar111117;
                    r11.A0(658991220, r1111111111110);
                    r1111111111110.a(mapView11111111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView11111111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111116, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar111116;
                    kj5Var3 = kj5Var111111111111111111111111116;
                    o7lVar3 = o7lVar111117;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r111111111119;
                    r8 = r1111111111110;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            obkVar2 = obkVar;
            i11 = i216 | i22;
            i12 = i2 & 256;
            if (i12 != 0) {
                i11 |= 33554432;
            }
            i13 = i2 & 512;
            if (i13 != 0) {
                i11 |= 268435456;
            }
            if ((i2 & 768) != 768) {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111117 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111117);
                        obj = kj5Var111111111111111111111111117;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111111118 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar11111111118 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar11111111118.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar11111111118;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111111118;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111119 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111119);
                        obj = kj5Var111111111111111111111111119;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111110 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar11111111119 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar11111111119.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar11111111119;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111110;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar111118 = o7lVar2;
                s5o s5oVar111117 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b111114 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView11111111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView11111111117);
                    obj2 = mapView11111111117;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView11111111118 = (MapView) obj2;
                ghj.c(mapView11111111118, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE111114 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var111115 = (j39) r11.n(lm5.h);
                huh huhVar111114 = (huh) r11.n(lm5.n);
                zj20 zj20Var111114 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111111111111111111 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar111118 = obkVar4;
                boolean z111116 = z;
                rek rekVar111117 = rekVar3;
                ?? gh5Var111115 = new gh5(z111116, -2123382363, new hz6(o7lVar111118, z111116 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE111114, ik5.g);
                h7z.f(r11, j39Var111115, ik5.e);
                h7z.f(r11, huhVar111114, ik5.h);
                h7z.f(r11, zj20Var111114, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var111115.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView11111111118, b111114), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView11111111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView11111111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView11111111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r1111111111111 = rekVar111117;
                r11.A0(658991134, r1111111111111);
                r1111111111111.a(mapView11111111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r1111111111112 = obkVar111118;
                r11.A0(658991220, r1111111111112);
                r1111111111112.a(mapView11111111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView11111111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111117, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar111117;
                kj5Var3 = kj5Var1111111111111111111111111111;
                o7lVar3 = o7lVar111118;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r1111111111111;
                r8 = r1111111111112;
                r12 = r11;
            } else {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111111111111111112 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111111111111111112);
                        obj = kj5Var1111111111111111111111111112;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111113 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111110 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111110.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111110;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111113;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111111111111111114 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111111111111111114);
                        obj = kj5Var1111111111111111111111111114;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111115 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111111 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111111.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111111;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111115;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar111119 = o7lVar2;
                s5o s5oVar111118 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b111115 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView11111111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView11111111119);
                    obj2 = mapView11111111119;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView111111111110 = (MapView) obj2;
                ghj.c(mapView111111111110, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE111115 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var111116 = (j39) r11.n(lm5.h);
                huh huhVar111115 = (huh) r11.n(lm5.n);
                zj20 zj20Var111115 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111111111111111116 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar111119 = obkVar4;
                boolean z111117 = z;
                rek rekVar111118 = rekVar3;
                ?? gh5Var111116 = new gh5(z111117, -2123382363, new hz6(o7lVar111119, z111117 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE111115, ik5.g);
                h7z.f(r11, j39Var111116, ik5.e);
                h7z.f(r11, huhVar111115, ik5.h);
                h7z.f(r11, zj20Var111115, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var111116.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView111111111110, b111115), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView111111111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView111111111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView111111111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r1111111111113 = rekVar111118;
                r11.A0(658991134, r1111111111113);
                r1111111111113.a(mapView111111111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r1111111111114 = obkVar111119;
                r11.A0(658991220, r1111111111114);
                r1111111111114.a(mapView111111111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView111111111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111118, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar111118;
                kj5Var3 = kj5Var1111111111111111111111111116;
                o7lVar3 = o7lVar111119;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r1111111111113;
                r8 = r1111111111114;
                r12 = r11;
            }
            f6sVarE2 = r12.E();
            if (f6sVarE2 == null) {
                return;
            }
            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
        }
        i19 |= 24576;
        y3eVar9 = y3eVar3;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((458752 & i) == 0) {
                y3eVar10 = y3eVar4;
                if (wceVar2.h(y3eVar10)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i19 |= i9;
            }
            if ((i2 & 64) == 0) {
                i10 = 524288;
            } else {
                i10 = 524288;
            }
            int i217 = i19 | i10;
            if ((i2 & 128) == 0) {
                obkVar2 = obkVar;
                if (wceVar2.h(obkVar2)) {
                }
                i11 = i217 | i22;
                i12 = i2 & 256;
                if (i12 != 0) {
                    i11 |= 33554432;
                }
                i13 = i2 & 512;
                if (i13 != 0) {
                    i11 |= 268435456;
                }
                if ((i2 & 768) != 768) {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111111111117 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111111111117);
                            obj = kj5Var1111111111111111111111111117;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var1111111111111111111111111118 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111111112 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111111112.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111111112;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var1111111111111111111111111118;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var1111111111111111111111111119 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var1111111111111111111111111119);
                            obj = kj5Var1111111111111111111111111119;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111111110 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111111113 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111111113.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111111113;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111111110;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1111110 = o7lVar2;
                    s5o s5oVar111119 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111116 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111111111);
                        obj2 = mapView111111111111;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111111111112 = (MapView) obj2;
                    ghj.c(mapView111111111112, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111116 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111117 = (j39) r11.n(lm5.h);
                    huh huhVar111116 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111116 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111111111111 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1111110 = obkVar4;
                    boolean z111118 = z;
                    rek rekVar111119 = rekVar3;
                    ?? gh5Var111117 = new gh5(z111118, -2123382363, new hz6(o7lVar1111110, z111118 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111116, ik5.g);
                    h7z.f(r11, j39Var111117, ik5.e);
                    h7z.f(r11, huhVar111116, ik5.h);
                    h7z.f(r11, zj20Var111116, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111117.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111111111112, b111116), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111111111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111111111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111111111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111111111115 = rekVar111119;
                    r11.A0(658991134, r1111111111115);
                    r1111111111115.a(mapView111111111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111111116 = obkVar1111110;
                    r11.A0(658991220, r1111111111116);
                    r1111111111116.a(mapView111111111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111111111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar111119, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar111119;
                    kj5Var3 = kj5Var11111111111111111111111111111;
                    o7lVar3 = o7lVar1111110;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111111111115;
                    r8 = r1111111111116;
                    r12 = r11;
                } else {
                    wceVar2.y0();
                    i14 = i & 1;
                    pk5Var = qk5.a;
                    l7lVar = l7l.b;
                    if (i14 != 0) {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111111112 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111111112);
                            obj = kj5Var11111111111111111111111111112;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111111113 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111111114 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111111114.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111111114;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111111113;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    } else {
                        if (i18 != 0) {
                            o7lVar2 = l7lVar;
                        }
                        j39Var = (j39) wceVar2.n(lm5.h);
                        wceVar2.G0(-492369756);
                        objO0 = wceVar2.o0();
                        if (objO0 == pk5Var) {
                            kj5 kj5Var11111111111111111111111111114 = new kj5(j39Var.b());
                            wceVar2.R0(kj5Var11111111111111111111111111114);
                            obj = kj5Var11111111111111111111111111114;
                        } else {
                            obj = objO0;
                        }
                        wceVar2.w(false);
                        kj5 kj5Var11111111111111111111111111115 = (kj5) obj;
                        i15 = i11 & (-113);
                        if (i20 != 0) {
                            y3eVar6 = fi5.a;
                        }
                        if (i4 != 0) {
                            y3eVar11 = fi5.b;
                        } else {
                            y3eVar11 = y3eVar8;
                        }
                        if (i6 != 0) {
                            y3eVar12 = fi5.c;
                        } else {
                            y3eVar12 = y3eVar9;
                        }
                        if (i8 != 0) {
                            y3eVar13 = fi5.d;
                        } else {
                            y3eVar13 = y3eVar10;
                        }
                        if ((i2 & 64) != 0) {
                            wceVar2.G0(-135744814);
                            i16 = 0;
                            wce wceVar111111111115 = wceVar2;
                            rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                            wceVar111111111115.w(false);
                            i15 = i11 & (-3670129);
                            wceVar = wceVar111111111115;
                        } else {
                            wceVar = wceVar2;
                            i16 = 0;
                            rekVar2 = rekVar;
                        }
                        if ((i2 & 128) != 0) {
                            wceVar.G0(-231233878);
                            obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                            wceVar.w(i16);
                            i15 &= -29360129;
                        } else {
                            obkVar3 = obkVar;
                        }
                        if (i12 != 0) {
                            o5oVar2 = null;
                        } else {
                            o5oVar2 = o5oVar;
                        }
                        if (i13 != 0) {
                            s5oVar2 = null;
                        } else {
                            s5oVar2 = s5oVar;
                        }
                        kj5Var2 = kj5Var11111111111111111111111111115;
                        i17 = i15;
                        r3 = y3eVar6;
                        r5 = y3eVar12;
                        o7lVar2 = o7lVar2;
                        obkVar4 = obkVar3;
                        o5oVar3 = o5oVar2;
                        r6 = y3eVar13;
                        r9 = y3eVar11;
                        rekVar3 = rekVar2;
                        r11 = wceVar;
                    }
                    r11.x();
                    o5oVar4 = o5oVar3;
                    r11.G0(658990358);
                    if (((Boolean) r11.n(jog.a)).booleanValue()) {
                        o7lVar4 = o7lVar2;
                        baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                        r11.w(false);
                        f6sVarE = r11.E();
                        if (f6sVarE == null) {
                            return;
                        }
                        f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                        return;
                    }
                    o7l o7lVar1111111 = o7lVar2;
                    s5o s5oVar1111110 = s5oVar2;
                    r11.w(false);
                    r11.A0(658990505, kj5Var2);
                    context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                    r11.G0(-492369756);
                    objO1 = r11.o0();
                    byte b111117 = 3;
                    if (objO1 == pk5Var) {
                        ck5.a.increment();
                        kj5Var2.getClass();
                        context.getClass();
                        z = true;
                        MapView mapView111111111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                        r11.R0(mapView111111111113);
                        obj2 = mapView111111111113;
                    } else {
                        z = true;
                        obj2 = objO1;
                    }
                    r11.w(false);
                    MapView mapView111111111114 = (MapView) obj2;
                    ghj.c(mapView111111111114, r11, 8);
                    r11.G0(733328855);
                    uj3 uj3VarE111117 = rj3.e(jy9.c, false, r11, 0);
                    r11.G0(-1323940314);
                    j39 j39Var111118 = (j39) r11.n(lm5.h);
                    huh huhVar111117 = (huh) r11.n(lm5.n);
                    zj20 zj20Var111117 = (zj20) r11.n(lm5.t);
                    jk5.j0.getClass();
                    kj5 kj5Var11111111111111111111111111116 = kj5Var2;
                    vuhVar = ik5.b;
                    obk obkVar1111111 = obkVar4;
                    boolean z111119 = z;
                    rek rekVar1111110 = rekVar3;
                    ?? gh5Var111118 = new gh5(z111119, -2123382363, new hz6(o7lVar1111111, z111119 ? (byte) 1 : (byte) 0));
                    r11.J0();
                    if (r11.S) {
                        r11.o(vuhVar);
                    } else {
                        r11.U0();
                    }
                    r11.y = false;
                    h7z.f(r11, uj3VarE111117, ik5.g);
                    h7z.f(r11, j39Var111118, ik5.e);
                    h7z.f(r11, huhVar111117, ik5.h);
                    h7z.f(r11, zj20Var111117, ik5.i);
                    if (r11.z >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r11.y = z2;
                    gh5Var111118.invoke(new fiw(r11), r11, 0);
                    r11.G0(2058660585);
                    r11.G0(-2137368960);
                    r11.G0(-399701627);
                    szr.b(new jek(mapView111111111114, b111117), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                    r3.invoke(new psj(mapView111111111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                    r9.invoke(new x9k(mapView111111111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                    r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                    r6.invoke(new npj(mapView111111111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                    r11.w(false);
                    r11.w(false);
                    r11.w(false);
                    r11.w(true);
                    r11.w(false);
                    r11.w(false);
                    ?? r1111111111117 = rekVar1111110;
                    r11.A0(658991134, r1111111111117);
                    r1111111111117.a(mapView111111111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    ?? r1111111111118 = obkVar1111111;
                    r11.A0(658991220, r1111111111118);
                    r1111111111118.a(mapView111111111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                    r11.w(false);
                    y3eVar14 = y3eVar5;
                    isg.k(r11, Unit.a, new zc6(mapView111111111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111110, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                    r11.w(false);
                    r4 = r9;
                    o5oVar5 = o5oVar4;
                    s5oVar3 = s5oVar1111110;
                    kj5Var3 = kj5Var11111111111111111111111111116;
                    o7lVar3 = o7lVar1111111;
                    r14 = r3;
                    r13 = r5;
                    r10 = r6;
                    r7 = r1111111111117;
                    r8 = r1111111111118;
                    r12 = r11;
                }
                f6sVarE2 = r12.E();
                if (f6sVarE2 == null) {
                    return;
                }
                f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
            }
            obkVar2 = obkVar;
            i11 = i217 | i22;
            i12 = i2 & 256;
            if (i12 != 0) {
                i11 |= 33554432;
            }
            i13 = i2 & 512;
            if (i13 != 0) {
                i11 |= 268435456;
            }
            if ((i2 & 768) != 768) {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var11111111111111111111111111117 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var11111111111111111111111111117);
                        obj = kj5Var11111111111111111111111111117;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var11111111111111111111111111118 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111116 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111116.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111116;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var11111111111111111111111111118;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var11111111111111111111111111119 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var11111111111111111111111111119);
                        obj = kj5Var11111111111111111111111111119;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111111111110 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111117 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111117.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111117;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111111111110;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1111112 = o7lVar2;
                s5o s5oVar1111111 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b111118 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView111111111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView111111111115);
                    obj2 = mapView111111111115;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView111111111116 = (MapView) obj2;
                ghj.c(mapView111111111116, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE111118 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var111119 = (j39) r11.n(lm5.h);
                huh huhVar111118 = (huh) r11.n(lm5.n);
                zj20 zj20Var111118 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var111111111111111111111111111111 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1111112 = obkVar4;
                boolean z1111110 = z;
                rek rekVar1111111 = rekVar3;
                ?? gh5Var111119 = new gh5(z1111110, -2123382363, new hz6(o7lVar1111112, z1111110 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE111118, ik5.g);
                h7z.f(r11, j39Var111119, ik5.e);
                h7z.f(r11, huhVar111118, ik5.h);
                h7z.f(r11, zj20Var111118, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var111119.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView111111111116, b111118), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView111111111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView111111111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView111111111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r1111111111119 = rekVar1111111;
                r11.A0(658991134, r1111111111119);
                r1111111111119.a(mapView111111111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111111110 = obkVar1111112;
                r11.A0(658991220, r11111111111110);
                r11111111111110.a(mapView111111111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView111111111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111111, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1111111;
                kj5Var3 = kj5Var111111111111111111111111111111;
                o7lVar3 = o7lVar1111112;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r1111111111119;
                r8 = r11111111111110;
                r12 = r11;
            } else {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111111112 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111111112);
                        obj = kj5Var111111111111111111111111111112;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111111111113 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111118 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111118.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111118;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111111111113;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111111114 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111111114);
                        obj = kj5Var111111111111111111111111111114;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111111111115 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar111111111119 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar111111111119.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar111111111119;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111111111115;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1111113 = o7lVar2;
                s5o s5oVar1111112 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b111119 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView111111111117 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView111111111117);
                    obj2 = mapView111111111117;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView111111111118 = (MapView) obj2;
                ghj.c(mapView111111111118, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE111119 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var1111110 = (j39) r11.n(lm5.h);
                huh huhVar111119 = (huh) r11.n(lm5.n);
                zj20 zj20Var111119 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var111111111111111111111111111116 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1111113 = obkVar4;
                boolean z1111111 = z;
                rek rekVar1111112 = rekVar3;
                ?? gh5Var1111110 = new gh5(z1111111, -2123382363, new hz6(o7lVar1111113, z1111111 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE111119, ik5.g);
                h7z.f(r11, j39Var1111110, ik5.e);
                h7z.f(r11, huhVar111119, ik5.h);
                h7z.f(r11, zj20Var111119, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var1111110.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView111111111118, b111119), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView111111111118), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView111111111118), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView111111111118), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111111111111 = rekVar1111112;
                r11.A0(658991134, r11111111111111);
                r11111111111111.a(mapView111111111118, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111111112 = obkVar1111113;
                r11.A0(658991220, r11111111111112);
                r11111111111112.a(mapView111111111118.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView111111111118, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111112, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1111112;
                kj5Var3 = kj5Var111111111111111111111111111116;
                o7lVar3 = o7lVar1111113;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111111111111;
                r8 = r11111111111112;
                r12 = r11;
            }
            f6sVarE2 = r12.E();
            if (f6sVarE2 == null) {
                return;
            }
            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
        }
        i19 |= 196608;
        y3eVar10 = y3eVar4;
        if ((i2 & 64) == 0) {
            i10 = 524288;
        } else {
            i10 = 524288;
        }
        int i218 = i19 | i10;
        if ((i2 & 128) == 0) {
            obkVar2 = obkVar;
            if (wceVar2.h(obkVar2)) {
            }
            i11 = i218 | i22;
            i12 = i2 & 256;
            if (i12 != 0) {
                i11 |= 33554432;
            }
            i13 = i2 & 512;
            if (i13 != 0) {
                i11 |= 268435456;
            }
            if ((i2 & 768) != 768) {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111111117 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111111117);
                        obj = kj5Var111111111111111111111111111117;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var111111111111111111111111111118 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111111110 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111111110.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111111110;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var111111111111111111111111111118;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var111111111111111111111111111119 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var111111111111111111111111111119);
                        obj = kj5Var111111111111111111111111111119;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111111110 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111111111 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111111111.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111111111;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111111110;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1111114 = o7lVar2;
                s5o s5oVar1111113 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b1111110 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView111111111119 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView111111111119);
                    obj2 = mapView111111111119;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111111111110 = (MapView) obj2;
                ghj.c(mapView1111111111110, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE1111110 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var1111111 = (j39) r11.n(lm5.h);
                huh huhVar1111110 = (huh) r11.n(lm5.n);
                zj20 zj20Var1111110 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111111111111111111111 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1111114 = obkVar4;
                boolean z1111112 = z;
                rek rekVar1111113 = rekVar3;
                ?? gh5Var1111111 = new gh5(z1111112, -2123382363, new hz6(o7lVar1111114, z1111112 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE1111110, ik5.g);
                h7z.f(r11, j39Var1111111, ik5.e);
                h7z.f(r11, huhVar1111110, ik5.h);
                h7z.f(r11, zj20Var1111110, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var1111111.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111111111110, b1111110), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111111111110), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111111111110), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111111111110), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111111111113 = rekVar1111113;
                r11.A0(658991134, r11111111111113);
                r11111111111113.a(mapView1111111111110, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111111114 = obkVar1111114;
                r11.A0(658991220, r11111111111114);
                r11111111111114.a(mapView1111111111110.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111111111110, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111113, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1111113;
                kj5Var3 = kj5Var1111111111111111111111111111111;
                o7lVar3 = o7lVar1111114;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111111111113;
                r8 = r11111111111114;
                r12 = r11;
            } else {
                wceVar2.y0();
                i14 = i & 1;
                pk5Var = qk5.a;
                l7lVar = l7l.b;
                if (i14 != 0) {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111111111111111111112 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111111111111111111112);
                        obj = kj5Var1111111111111111111111111111112;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111111113 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111111112 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111111112.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111111112;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111111113;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                } else {
                    if (i18 != 0) {
                        o7lVar2 = l7lVar;
                    }
                    j39Var = (j39) wceVar2.n(lm5.h);
                    wceVar2.G0(-492369756);
                    objO0 = wceVar2.o0();
                    if (objO0 == pk5Var) {
                        kj5 kj5Var1111111111111111111111111111114 = new kj5(j39Var.b());
                        wceVar2.R0(kj5Var1111111111111111111111111111114);
                        obj = kj5Var1111111111111111111111111111114;
                    } else {
                        obj = objO0;
                    }
                    wceVar2.w(false);
                    kj5 kj5Var1111111111111111111111111111115 = (kj5) obj;
                    i15 = i11 & (-113);
                    if (i20 != 0) {
                        y3eVar6 = fi5.a;
                    }
                    if (i4 != 0) {
                        y3eVar11 = fi5.b;
                    } else {
                        y3eVar11 = y3eVar8;
                    }
                    if (i6 != 0) {
                        y3eVar12 = fi5.c;
                    } else {
                        y3eVar12 = y3eVar9;
                    }
                    if (i8 != 0) {
                        y3eVar13 = fi5.d;
                    } else {
                        y3eVar13 = y3eVar10;
                    }
                    if ((i2 & 64) != 0) {
                        wceVar2.G0(-135744814);
                        i16 = 0;
                        wce wceVar1111111111113 = wceVar2;
                        rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                        wceVar1111111111113.w(false);
                        i15 = i11 & (-3670129);
                        wceVar = wceVar1111111111113;
                    } else {
                        wceVar = wceVar2;
                        i16 = 0;
                        rekVar2 = rekVar;
                    }
                    if ((i2 & 128) != 0) {
                        wceVar.G0(-231233878);
                        obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                        wceVar.w(i16);
                        i15 &= -29360129;
                    } else {
                        obkVar3 = obkVar;
                    }
                    if (i12 != 0) {
                        o5oVar2 = null;
                    } else {
                        o5oVar2 = o5oVar;
                    }
                    if (i13 != 0) {
                        s5oVar2 = null;
                    } else {
                        s5oVar2 = s5oVar;
                    }
                    kj5Var2 = kj5Var1111111111111111111111111111115;
                    i17 = i15;
                    r3 = y3eVar6;
                    r5 = y3eVar12;
                    o7lVar2 = o7lVar2;
                    obkVar4 = obkVar3;
                    o5oVar3 = o5oVar2;
                    r6 = y3eVar13;
                    r9 = y3eVar11;
                    rekVar3 = rekVar2;
                    r11 = wceVar;
                }
                r11.x();
                o5oVar4 = o5oVar3;
                r11.G0(658990358);
                if (((Boolean) r11.n(jog.a)).booleanValue()) {
                    o7lVar4 = o7lVar2;
                    baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                    r11.w(false);
                    f6sVarE = r11.E();
                    if (f6sVarE == null) {
                        return;
                    }
                    f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                    return;
                }
                o7l o7lVar1111115 = o7lVar2;
                s5o s5oVar1111114 = s5oVar2;
                r11.w(false);
                r11.A0(658990505, kj5Var2);
                context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
                r11.G0(-492369756);
                objO1 = r11.o0();
                byte b1111111 = 3;
                if (objO1 == pk5Var) {
                    ck5.a.increment();
                    kj5Var2.getClass();
                    context.getClass();
                    z = true;
                    MapView mapView1111111111111 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                    r11.R0(mapView1111111111111);
                    obj2 = mapView1111111111111;
                } else {
                    z = true;
                    obj2 = objO1;
                }
                r11.w(false);
                MapView mapView1111111111112 = (MapView) obj2;
                ghj.c(mapView1111111111112, r11, 8);
                r11.G0(733328855);
                uj3 uj3VarE1111111 = rj3.e(jy9.c, false, r11, 0);
                r11.G0(-1323940314);
                j39 j39Var1111112 = (j39) r11.n(lm5.h);
                huh huhVar1111111 = (huh) r11.n(lm5.n);
                zj20 zj20Var1111111 = (zj20) r11.n(lm5.t);
                jk5.j0.getClass();
                kj5 kj5Var1111111111111111111111111111116 = kj5Var2;
                vuhVar = ik5.b;
                obk obkVar1111115 = obkVar4;
                boolean z1111113 = z;
                rek rekVar1111114 = rekVar3;
                ?? gh5Var1111112 = new gh5(z1111113, -2123382363, new hz6(o7lVar1111115, z1111113 ? (byte) 1 : (byte) 0));
                r11.J0();
                if (r11.S) {
                    r11.o(vuhVar);
                } else {
                    r11.U0();
                }
                r11.y = false;
                h7z.f(r11, uj3VarE1111111, ik5.g);
                h7z.f(r11, j39Var1111112, ik5.e);
                h7z.f(r11, huhVar1111111, ik5.h);
                h7z.f(r11, zj20Var1111111, ik5.i);
                if (r11.z >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                r11.y = z2;
                gh5Var1111112.invoke(new fiw(r11), r11, 0);
                r11.G0(2058660585);
                r11.G0(-2137368960);
                r11.G0(-399701627);
                szr.b(new jek(mapView1111111111112, b1111111), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
                r3.invoke(new psj(mapView1111111111112), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
                r9.invoke(new x9k(mapView1111111111112), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
                r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
                r6.invoke(new npj(mapView1111111111112), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
                r11.w(false);
                r11.w(false);
                r11.w(false);
                r11.w(true);
                r11.w(false);
                r11.w(false);
                ?? r11111111111115 = rekVar1111114;
                r11.A0(658991134, r11111111111115);
                r11111111111115.a(mapView1111111111112, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                ?? r11111111111116 = obkVar1111115;
                r11.A0(658991220, r11111111111116);
                r11111111111116.a(mapView1111111111112.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
                r11.w(false);
                y3eVar14 = y3eVar5;
                isg.k(r11, Unit.a, new zc6(mapView1111111111112, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111114, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
                r11.w(false);
                r4 = r9;
                o5oVar5 = o5oVar4;
                s5oVar3 = s5oVar1111114;
                kj5Var3 = kj5Var1111111111111111111111111111116;
                o7lVar3 = o7lVar1111115;
                r14 = r3;
                r13 = r5;
                r10 = r6;
                r7 = r11111111111115;
                r8 = r11111111111116;
                r12 = r11;
            }
            f6sVarE2 = r12.E();
            if (f6sVarE2 == null) {
                return;
            }
            f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
        }
        obkVar2 = obkVar;
        i11 = i218 | i22;
        i12 = i2 & 256;
        if (i12 != 0) {
            i11 |= 33554432;
        }
        i13 = i2 & 512;
        if (i13 != 0) {
            i11 |= 268435456;
        }
        if ((i2 & 768) != 768) {
            wceVar2.y0();
            i14 = i & 1;
            pk5Var = qk5.a;
            l7lVar = l7l.b;
            if (i14 != 0) {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                j39Var = (j39) wceVar2.n(lm5.h);
                wceVar2.G0(-492369756);
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    kj5 kj5Var1111111111111111111111111111117 = new kj5(j39Var.b());
                    wceVar2.R0(kj5Var1111111111111111111111111111117);
                    obj = kj5Var1111111111111111111111111111117;
                } else {
                    obj = objO0;
                }
                wceVar2.w(false);
                kj5 kj5Var1111111111111111111111111111118 = (kj5) obj;
                i15 = i11 & (-113);
                if (i20 != 0) {
                    y3eVar6 = fi5.a;
                }
                if (i4 != 0) {
                    y3eVar11 = fi5.b;
                } else {
                    y3eVar11 = y3eVar8;
                }
                if (i6 != 0) {
                    y3eVar12 = fi5.c;
                } else {
                    y3eVar12 = y3eVar9;
                }
                if (i8 != 0) {
                    y3eVar13 = fi5.d;
                } else {
                    y3eVar13 = y3eVar10;
                }
                if ((i2 & 64) != 0) {
                    wceVar2.G0(-135744814);
                    i16 = 0;
                    wce wceVar1111111111114 = wceVar2;
                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                    wceVar1111111111114.w(false);
                    i15 = i11 & (-3670129);
                    wceVar = wceVar1111111111114;
                } else {
                    wceVar = wceVar2;
                    i16 = 0;
                    rekVar2 = rekVar;
                }
                if ((i2 & 128) != 0) {
                    wceVar.G0(-231233878);
                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                    wceVar.w(i16);
                    i15 &= -29360129;
                } else {
                    obkVar3 = obkVar;
                }
                if (i12 != 0) {
                    o5oVar2 = null;
                } else {
                    o5oVar2 = o5oVar;
                }
                if (i13 != 0) {
                    s5oVar2 = null;
                } else {
                    s5oVar2 = s5oVar;
                }
                kj5Var2 = kj5Var1111111111111111111111111111118;
                i17 = i15;
                r3 = y3eVar6;
                r5 = y3eVar12;
                o7lVar2 = o7lVar2;
                obkVar4 = obkVar3;
                o5oVar3 = o5oVar2;
                r6 = y3eVar13;
                r9 = y3eVar11;
                rekVar3 = rekVar2;
                r11 = wceVar;
            } else {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                j39Var = (j39) wceVar2.n(lm5.h);
                wceVar2.G0(-492369756);
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    kj5 kj5Var1111111111111111111111111111119 = new kj5(j39Var.b());
                    wceVar2.R0(kj5Var1111111111111111111111111111119);
                    obj = kj5Var1111111111111111111111111111119;
                } else {
                    obj = objO0;
                }
                wceVar2.w(false);
                kj5 kj5Var11111111111111111111111111111110 = (kj5) obj;
                i15 = i11 & (-113);
                if (i20 != 0) {
                    y3eVar6 = fi5.a;
                }
                if (i4 != 0) {
                    y3eVar11 = fi5.b;
                } else {
                    y3eVar11 = y3eVar8;
                }
                if (i6 != 0) {
                    y3eVar12 = fi5.c;
                } else {
                    y3eVar12 = y3eVar9;
                }
                if (i8 != 0) {
                    y3eVar13 = fi5.d;
                } else {
                    y3eVar13 = y3eVar10;
                }
                if ((i2 & 64) != 0) {
                    wceVar2.G0(-135744814);
                    i16 = 0;
                    wce wceVar1111111111115 = wceVar2;
                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                    wceVar1111111111115.w(false);
                    i15 = i11 & (-3670129);
                    wceVar = wceVar1111111111115;
                } else {
                    wceVar = wceVar2;
                    i16 = 0;
                    rekVar2 = rekVar;
                }
                if ((i2 & 128) != 0) {
                    wceVar.G0(-231233878);
                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                    wceVar.w(i16);
                    i15 &= -29360129;
                } else {
                    obkVar3 = obkVar;
                }
                if (i12 != 0) {
                    o5oVar2 = null;
                } else {
                    o5oVar2 = o5oVar;
                }
                if (i13 != 0) {
                    s5oVar2 = null;
                } else {
                    s5oVar2 = s5oVar;
                }
                kj5Var2 = kj5Var11111111111111111111111111111110;
                i17 = i15;
                r3 = y3eVar6;
                r5 = y3eVar12;
                o7lVar2 = o7lVar2;
                obkVar4 = obkVar3;
                o5oVar3 = o5oVar2;
                r6 = y3eVar13;
                r9 = y3eVar11;
                rekVar3 = rekVar2;
                r11 = wceVar;
            }
            r11.x();
            o5oVar4 = o5oVar3;
            r11.G0(658990358);
            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                o7lVar4 = o7lVar2;
                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                r11.w(false);
                f6sVarE = r11.E();
                if (f6sVarE == null) {
                    return;
                }
                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                return;
            }
            o7l o7lVar1111116 = o7lVar2;
            s5o s5oVar1111115 = s5oVar2;
            r11.w(false);
            r11.A0(658990505, kj5Var2);
            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
            r11.G0(-492369756);
            objO1 = r11.o0();
            byte b1111112 = 3;
            if (objO1 == pk5Var) {
                ck5.a.increment();
                kj5Var2.getClass();
                context.getClass();
                z = true;
                MapView mapView1111111111113 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                r11.R0(mapView1111111111113);
                obj2 = mapView1111111111113;
            } else {
                z = true;
                obj2 = objO1;
            }
            r11.w(false);
            MapView mapView1111111111114 = (MapView) obj2;
            ghj.c(mapView1111111111114, r11, 8);
            r11.G0(733328855);
            uj3 uj3VarE1111112 = rj3.e(jy9.c, false, r11, 0);
            r11.G0(-1323940314);
            j39 j39Var1111113 = (j39) r11.n(lm5.h);
            huh huhVar1111112 = (huh) r11.n(lm5.n);
            zj20 zj20Var1111112 = (zj20) r11.n(lm5.t);
            jk5.j0.getClass();
            kj5 kj5Var11111111111111111111111111111111 = kj5Var2;
            vuhVar = ik5.b;
            obk obkVar1111116 = obkVar4;
            boolean z1111114 = z;
            rek rekVar1111115 = rekVar3;
            ?? gh5Var1111113 = new gh5(z1111114, -2123382363, new hz6(o7lVar1111116, z1111114 ? (byte) 1 : (byte) 0));
            r11.J0();
            if (r11.S) {
                r11.o(vuhVar);
            } else {
                r11.U0();
            }
            r11.y = false;
            h7z.f(r11, uj3VarE1111112, ik5.g);
            h7z.f(r11, j39Var1111113, ik5.e);
            h7z.f(r11, huhVar1111112, ik5.h);
            h7z.f(r11, zj20Var1111112, ik5.i);
            if (r11.z >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            r11.y = z2;
            gh5Var1111113.invoke(new fiw(r11), r11, 0);
            r11.G0(2058660585);
            r11.G0(-2137368960);
            r11.G0(-399701627);
            szr.b(new jek(mapView1111111111114, b1111112), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
            r3.invoke(new psj(mapView1111111111114), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
            r9.invoke(new x9k(mapView1111111111114), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
            r6.invoke(new npj(mapView1111111111114), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
            r11.w(false);
            r11.w(false);
            r11.w(false);
            r11.w(true);
            r11.w(false);
            r11.w(false);
            ?? r11111111111117 = rekVar1111115;
            r11.A0(658991134, r11111111111117);
            r11111111111117.a(mapView1111111111114, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
            r11.w(false);
            ?? r11111111111118 = obkVar1111116;
            r11.A0(658991220, r11111111111118);
            r11111111111118.a(mapView1111111111114.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
            r11.w(false);
            y3eVar14 = y3eVar5;
            isg.k(r11, Unit.a, new zc6(mapView1111111111114, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111115, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
            r11.w(false);
            r4 = r9;
            o5oVar5 = o5oVar4;
            s5oVar3 = s5oVar1111115;
            kj5Var3 = kj5Var11111111111111111111111111111111;
            o7lVar3 = o7lVar1111116;
            r14 = r3;
            r13 = r5;
            r10 = r6;
            r7 = r11111111111117;
            r8 = r11111111111118;
            r12 = r11;
        } else {
            wceVar2.y0();
            i14 = i & 1;
            pk5Var = qk5.a;
            l7lVar = l7l.b;
            if (i14 != 0) {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                j39Var = (j39) wceVar2.n(lm5.h);
                wceVar2.G0(-492369756);
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    kj5 kj5Var11111111111111111111111111111112 = new kj5(j39Var.b());
                    wceVar2.R0(kj5Var11111111111111111111111111111112);
                    obj = kj5Var11111111111111111111111111111112;
                } else {
                    obj = objO0;
                }
                wceVar2.w(false);
                kj5 kj5Var11111111111111111111111111111113 = (kj5) obj;
                i15 = i11 & (-113);
                if (i20 != 0) {
                    y3eVar6 = fi5.a;
                }
                if (i4 != 0) {
                    y3eVar11 = fi5.b;
                } else {
                    y3eVar11 = y3eVar8;
                }
                if (i6 != 0) {
                    y3eVar12 = fi5.c;
                } else {
                    y3eVar12 = y3eVar9;
                }
                if (i8 != 0) {
                    y3eVar13 = fi5.d;
                } else {
                    y3eVar13 = y3eVar10;
                }
                if ((i2 & 64) != 0) {
                    wceVar2.G0(-135744814);
                    i16 = 0;
                    wce wceVar1111111111116 = wceVar2;
                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                    wceVar1111111111116.w(false);
                    i15 = i11 & (-3670129);
                    wceVar = wceVar1111111111116;
                } else {
                    wceVar = wceVar2;
                    i16 = 0;
                    rekVar2 = rekVar;
                }
                if ((i2 & 128) != 0) {
                    wceVar.G0(-231233878);
                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                    wceVar.w(i16);
                    i15 &= -29360129;
                } else {
                    obkVar3 = obkVar;
                }
                if (i12 != 0) {
                    o5oVar2 = null;
                } else {
                    o5oVar2 = o5oVar;
                }
                if (i13 != 0) {
                    s5oVar2 = null;
                } else {
                    s5oVar2 = s5oVar;
                }
                kj5Var2 = kj5Var11111111111111111111111111111113;
                i17 = i15;
                r3 = y3eVar6;
                r5 = y3eVar12;
                o7lVar2 = o7lVar2;
                obkVar4 = obkVar3;
                o5oVar3 = o5oVar2;
                r6 = y3eVar13;
                r9 = y3eVar11;
                rekVar3 = rekVar2;
                r11 = wceVar;
            } else {
                if (i18 != 0) {
                    o7lVar2 = l7lVar;
                }
                j39Var = (j39) wceVar2.n(lm5.h);
                wceVar2.G0(-492369756);
                objO0 = wceVar2.o0();
                if (objO0 == pk5Var) {
                    kj5 kj5Var11111111111111111111111111111114 = new kj5(j39Var.b());
                    wceVar2.R0(kj5Var11111111111111111111111111111114);
                    obj = kj5Var11111111111111111111111111111114;
                } else {
                    obj = objO0;
                }
                wceVar2.w(false);
                kj5 kj5Var11111111111111111111111111111115 = (kj5) obj;
                i15 = i11 & (-113);
                if (i20 != 0) {
                    y3eVar6 = fi5.a;
                }
                if (i4 != 0) {
                    y3eVar11 = fi5.b;
                } else {
                    y3eVar11 = y3eVar8;
                }
                if (i6 != 0) {
                    y3eVar12 = fi5.c;
                } else {
                    y3eVar12 = y3eVar9;
                }
                if (i8 != 0) {
                    y3eVar13 = fi5.d;
                } else {
                    y3eVar13 = y3eVar10;
                }
                if ((i2 & 64) != 0) {
                    wceVar2.G0(-135744814);
                    i16 = 0;
                    wce wceVar1111111111117 = wceVar2;
                    rekVar2 = (rek) al6.K0(new Object[0], rek.e, null, new xh30((int) (false ? 1 : 0), (byte) 11), wceVar2, 72, 0);
                    wceVar1111111111117.w(false);
                    i15 = i11 & (-3670129);
                    wceVar = wceVar1111111111117;
                } else {
                    wceVar = wceVar2;
                    i16 = 0;
                    rekVar2 = rekVar;
                }
                if ((i2 & 128) != 0) {
                    wceVar.G0(-231233878);
                    obkVar3 = (obk) al6.K0(new Object[i16], obk.c, null, new xh30((int) i16, (byte) 10), wceVar, 72, 0);
                    wceVar.w(i16);
                    i15 &= -29360129;
                } else {
                    obkVar3 = obkVar;
                }
                if (i12 != 0) {
                    o5oVar2 = null;
                } else {
                    o5oVar2 = o5oVar;
                }
                if (i13 != 0) {
                    s5oVar2 = null;
                } else {
                    s5oVar2 = s5oVar;
                }
                kj5Var2 = kj5Var11111111111111111111111111111115;
                i17 = i15;
                r3 = y3eVar6;
                r5 = y3eVar12;
                o7lVar2 = o7lVar2;
                obkVar4 = obkVar3;
                o5oVar3 = o5oVar2;
                r6 = y3eVar13;
                r9 = y3eVar11;
                rekVar3 = rekVar2;
                r11 = wceVar;
            }
            r11.x();
            o5oVar4 = o5oVar3;
            r11.G0(658990358);
            if (((Boolean) r11.n(jog.a)).booleanValue()) {
                o7lVar4 = o7lVar2;
                baj.j(o7lVar4, 0L, 0, 0L, r11, i17 & 14);
                r11.w(false);
                f6sVarE = r11.E();
                if (f6sVarE == null) {
                    return;
                }
                f6sVarE.d = new rhk(o7lVar4, kj5Var2, r3, r9, r5, r6, rekVar3, obkVar4, o5oVar4, s5oVar2, gh5Var, y3eVar5, i, i2, (byte) 0);
                return;
            }
            o7l o7lVar1111117 = o7lVar2;
            s5o s5oVar1111116 = s5oVar2;
            r11.w(false);
            r11.A0(658990505, kj5Var2);
            context = (Context) r11.n(AndroidCompositionLocals_androidKt.b);
            r11.G0(-492369756);
            objO1 = r11.o0();
            byte b1111113 = 3;
            if (objO1 == pk5Var) {
                ck5.a.increment();
                kj5Var2.getClass();
                context.getClass();
                z = true;
                MapView mapView1111111111115 = new MapView(context, new MapInitOptions(context, kj5Var2.a, CollectionsKt.p0(MapInitOptions.INSTANCE.getDefaultPluginList(), w52.a0(new ojq[]{new mjq("MAPBOX_LIFECYCLE_PLUGIN_ID", null), new mjq("MAPBOX_LOGO_PLUGIN_ID", null), new mjq("MAPBOX_ATTRIBUTION_PLUGIN_ID", null), new mjq("MAPBOX_SCALEBAR_PLUGIN_ID", null), new mjq("MAPBOX_COMPASS_PLUGIN_ID", null)})), null, false, null, null, 1, kj5Var2.b));
                r11.R0(mapView1111111111115);
                obj2 = mapView1111111111115;
            } else {
                z = true;
                obj2 = objO1;
            }
            r11.w(false);
            MapView mapView1111111111116 = (MapView) obj2;
            ghj.c(mapView1111111111116, r11, 8);
            r11.G0(733328855);
            uj3 uj3VarE1111113 = rj3.e(jy9.c, false, r11, 0);
            r11.G0(-1323940314);
            j39 j39Var1111114 = (j39) r11.n(lm5.h);
            huh huhVar1111113 = (huh) r11.n(lm5.n);
            zj20 zj20Var1111113 = (zj20) r11.n(lm5.t);
            jk5.j0.getClass();
            kj5 kj5Var11111111111111111111111111111116 = kj5Var2;
            vuhVar = ik5.b;
            obk obkVar1111117 = obkVar4;
            boolean z1111115 = z;
            rek rekVar1111116 = rekVar3;
            ?? gh5Var1111114 = new gh5(z1111115, -2123382363, new hz6(o7lVar1111117, z1111115 ? (byte) 1 : (byte) 0));
            r11.J0();
            if (r11.S) {
                r11.o(vuhVar);
            } else {
                r11.U0();
            }
            r11.y = false;
            h7z.f(r11, uj3VarE1111113, ik5.g);
            h7z.f(r11, j39Var1111114, ik5.e);
            h7z.f(r11, huhVar1111113, ik5.h);
            h7z.f(r11, zj20Var1111113, ik5.i);
            if (r11.z >= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            r11.y = z2;
            gh5Var1111114.invoke(new fiw(r11), r11, 0);
            r11.G0(2058660585);
            r11.G0(-2137368960);
            r11.G0(-399701627);
            szr.b(new jek(mapView1111111111116, b1111113), phw.d(l7lVar, 1.0f), null, r11, 48, 4);
            r3.invoke(new psj(mapView1111111111116), r11, Integer.valueOf((i17 >> 3) & SyslogConstants.LOG_ALERT));
            r9.invoke(new x9k(mapView1111111111116), r11, Integer.valueOf((i17 >> 6) & SyslogConstants.LOG_ALERT));
            r5.invoke(new l5k(), r11, Integer.valueOf((i17 >> 9) & SyslogConstants.LOG_ALERT));
            r6.invoke(new npj(mapView1111111111116), r11, Integer.valueOf((i17 >> 12) & SyslogConstants.LOG_ALERT));
            r11.w(false);
            r11.w(false);
            r11.w(false);
            r11.w(true);
            r11.w(false);
            r11.w(false);
            ?? r11111111111119 = rekVar1111116;
            r11.A0(658991134, r11111111111119);
            r11111111111119.a(mapView1111111111116, r11, ((i17 >> 15) & SyslogConstants.LOG_ALERT) | 8);
            r11.w(false);
            ?? r111111111111110 = obkVar1111117;
            r11.A0(658991220, r111111111111110);
            r111111111111110.a(mapView1111111111116.getMapboxMapDeprecated(), r11, ((i17 >> 18) & SyslogConstants.LOG_ALERT) | 8);
            r11.w(false);
            y3eVar14 = y3eVar5;
            isg.k(r11, Unit.a, new zc6(mapView1111111111116, r11.c(), al6.N0(o5oVar4, r11), al6.N0(s5oVar1111116, r11), al6.N0(gh5Var, r11), al6.N0(y3eVar14, r11), null));
            r11.w(false);
            r4 = r9;
            o5oVar5 = o5oVar4;
            s5oVar3 = s5oVar1111116;
            kj5Var3 = kj5Var11111111111111111111111111111116;
            o7lVar3 = o7lVar1111117;
            r14 = r3;
            r13 = r5;
            r10 = r6;
            r7 = r11111111111119;
            r8 = r111111111111110;
            r12 = r11;
        }
        f6sVarE2 = r12.E();
        if (f6sVarE2 == null) {
            return;
        }
        f6sVarE2.d = new rhk(o7lVar3, kj5Var3, r14, r4, r13, r10, r7, r8, o5oVar5, s5oVar3, gh5Var, y3eVar14, i, i2, (byte) 1);
    }

    public static final void e(int i, int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1794007760);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = (wceVar.h(o7lVar2) ? 4 : 2) | i;
        }
        int i5 = i3 | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i5 & 1, (i5 & 19) != 18)) {
            o7lVar3 = i4 != 0 ? l7l.b : o7lVar2;
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            zj20 zj20Var = (zj20) wceVar.n(lm5.t);
            boolean zH = wceVar.h(view) | wceVar.h(zj20Var);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                zj20Var.c();
                objO0 = new svm(view);
                wceVar.R0(objO0);
            }
            p45.d(p45.X(o7lVar3, (svm) objO0, null), null, null, null, null, null, false, null, function1, wceVar, (i5 << 24) & 1879048192, 510);
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new og2(i, i2, o7lVar3, function1);
        }
    }

    public static final void f(ojl ojlVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        ojlVar.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(164374034);
        int i2 = (wceVar.h(ojlVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (ojlVar instanceof mjl) {
            wceVar.F0(604374666);
            mjl mjlVar = (mjl) ojlVar;
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new nam(function2, ojlVar, (byte) 27);
                wceVar.R0(objO0);
            }
            qri.f(mjlVar, function1, (Function0) objO0, wceVar, i2 & 126);
            wceVar.w(false);
        } else {
            if (!(ojlVar instanceof hjl) && !(ojlVar instanceof njl) && !(ojlVar instanceof ljl) && !(ojlVar instanceof gjl)) {
                throw yjx.p(wceVar, -950337436, false);
            }
            wceVar.F0(604786067);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) ojlVar, (Object) function1, (Object) function2, i, (byte) 28);
        }
    }

    public static final void g(jkp jkpVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar;
        float f;
        jkpVar.getClass();
        ueq ueqVar = jkpVar.c;
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1763911690);
        int i2 = i | (wceVar2.h(jkpVar) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (ueqVar instanceof teq) {
                f = ojp.a;
            } else {
                if (!(ueqVar instanceof seq)) {
                    k530.a();
                    return;
                }
                f = ojp.b;
            }
            float f2 = f;
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVar, y29.G, 0.0f, 2);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarH0);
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
            vlf vlfVar = vlf.u;
            float f3 = y29.I;
            l7l l7lVar = l7l.b;
            vlfVar.y(new apy(jkpVar.a), ut3.J0(l7lVar, 0.0f, f3, 0.0f, f2, 5), null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            wceVar = wceVar2;
            z7j.h(ueqVar, function0, null, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.H, 7);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            List list = jkpVar.b.b;
            wceVar.F0(-642051173);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                meq meqVar = (meq) obj;
                boolean zJ = wceVar.j(meqVar) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new o0o(function1, meqVar, (byte) 12);
                    wceVar.R0(objO0);
                }
                zfj.i(meqVar, (Function0) objO0, null, wceVar, 0);
                if (i4 < list.size()) {
                    wceVar.F0(-2123733462);
                    aij.h(6, 2, wceVar, null, false);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-2123655621);
                    wceVar.w(false);
                }
                i3 = i4;
            }
            function2 = function1;
            jwo.r(wceVar, false, true, true);
        } else {
            function2 = function1;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p((Object) jkpVar, (Object) function2, function0, (Object) o7lVar, i, (byte) 11);
        }
    }

    public static final void h(q4q q4qVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        q4qVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1124524107);
        int i2 = i | (wceVar.j(q4qVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            bpy bpyVar = new bpy(R.string.tagalong_pet_form_title);
            String str = q4qVar.a;
            Uri uri = q4qVar.b;
            if (uri == null) {
                uri = null;
            }
            j(bpyVar, str, uri != null ? new s3q(uri) : null, q4qVar.c, true ^ StringsKt.T(str), function0, function1, function2, function3, o7lVar, null, false, q4qVar.d, wceVar, (i2 << 12) & 2147418112, 0, 3072);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fm(q4qVar, function0, function1, function2, function3, o7lVar, i, (byte) 20);
        }
    }

    public static final void i(r4q r4qVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i) {
        u3q t3qVar;
        r4qVar.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1059039142);
        int i2 = i | (wceVar.j(r4qVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            bpy bpyVar = new bpy(R.string.tagalong_pet_form_edit_title);
            String str = r4qVar.b;
            Uri uri = r4qVar.d;
            if (uri != null) {
                t3qVar = new s3q(uri);
            } else {
                String str2 = r4qVar.c;
                if (str2.length() == 0) {
                    str2 = null;
                }
                t3qVar = str2 != null ? new t3q(str2) : null;
            }
            j(bpyVar, str, t3qVar, r4qVar.e, true ^ StringsKt.T(r4qVar.b), function0, function1, function2, function3, o7lVar, function4, r4qVar.f, false, wceVar, ((i2 << 12) & 268369920) | ((i2 << 9) & 1879048192), (i2 >> 15) & 14, 4096);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf(r4qVar, function0, function1, function2, function3, function4, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void j(final bpy bpyVar, final String str, final u3q u3qVar, final boolean z, final boolean z2, final Function0 function0, final Function1 function1, final Function1 function2, final Function0 function3, final o7l o7lVar, Function0 function4, boolean z3, boolean z4, rk5 rk5Var, final int i, final int i2, final int i3) {
        bpy bpyVar2;
        int i4;
        String str2;
        boolean z5;
        int i5;
        int i6;
        final Function0 function5;
        final boolean z6;
        final boolean z7;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1895006027);
        if ((i & 6) == 0) {
            bpyVar2 = bpyVar;
            i4 = (wceVar.h(bpyVar2) ? 4 : 2) | i;
        } else {
            bpyVar2 = bpyVar;
            i4 = i;
        }
        if ((i & 48) == 0) {
            str2 = str;
            i4 |= wceVar.h(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i & 384) == 0) {
            i4 |= (i & 512) == 0 ? wceVar.h(u3qVar) : wceVar.j(u3qVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i4 |= wceVar.i(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z5 = z2;
            i4 |= wceVar.i(z5) ? 16384 : 8192;
        } else {
            z5 = z2;
        }
        if ((i & 196608) == 0) {
            i4 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i & 1572864) == 0) {
            i4 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= wceVar.j(function2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i4 |= wceVar.j(function3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i4 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        int i7 = i3 & 1024;
        if (i7 != 0) {
            i5 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i5 = i2 | (wceVar.j(function4) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i8 = i3 & 2048;
        if (i8 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= wceVar.i(z3) ? 32 : 16;
        }
        int i9 = i5;
        int i10 = i3 & 4096;
        if (i10 != 0) {
            i6 = i9 | 384;
        } else {
            int i11 = i9;
            if ((i2 & 384) == 0) {
                i11 |= wceVar.i(z4) ? 256 : 128;
            }
            i6 = i11;
        }
        if (wceVar.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i6 & 147) == 146) ? false : true)) {
            Function0 function6 = i7 != 0 ? null : function4;
            boolean z8 = i8 != 0 ? false : z3;
            boolean z9 = i10 != 0 ? false : z4;
            wj wjVar = new wj((byte) 7);
            boolean z10 = (i4 & 29360128) == 8388608;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z10 || objO0 == pk5Var) {
                objO0 = new dep(function2, (byte) 3);
                wceVar.R0(objO0);
            }
            foj fojVarT = nh60.t(wjVar, (Function1) objO0, wceVar, 0);
            boolean zJ = wceVar.j(fojVarT);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new jsk(fojVarT, (byte) 2);
                wceVar.R0(objO1);
            }
            isi.s(bpyVar2, str2, u3qVar, z, z5, function0, (Function0) objO1, function1, function3, o7lVar, function6, z8, z9, wceVar, (524286 & i4) | ((i4 << 3) & 29360128) | (234881024 & i4) | (1879048192 & i4), i6 & 1022);
            z7 = z9;
            z6 = z8;
            function5 = function6;
        } else {
            wceVar.w0();
            function5 = function4;
            z6 = z3;
            z7 = z4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: r3q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    mri.j(bpyVar, str, u3qVar, z, z2, function0, function1, function2, function3, o7lVar, function5, z6, z7, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-60693028);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.recording_detail_recap_button);
            mx8 mx8Var = mx8.a;
            jy9Var.y(new bpy(R.string.recording_detail_recap_button), bpyVar, function0, phw.e(o7lVar, 1.0f), null, false, false, null, ex8.q, 0, 0, wceVar, (i2 << 6) & 896, 3824);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar, i, (byte) 24);
        }
    }

    public static final void l(f9v f9vVar, o7l o7lVar, rk5 rk5Var, int i) {
        f9vVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-997029612);
        int i2 = (wceVar.h(f9vVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (f9vVar instanceof c9v) {
                wceVar.F0(-367745746);
                cd2.g((c9v) f9vVar, wceVar, i2 & 126);
                wceVar.w(false);
            } else if (f9vVar instanceof d9v) {
                wceVar.F0(-367743727);
                oy2.e((d9v) f9vVar, wceVar, i2 & 126);
                wceVar.w(false);
            } else if (f9vVar instanceof e9v) {
                wceVar.F0(-367741780);
                d8j.y((e9v) f9vVar, wceVar, i2 & 126);
                wceVar.w(false);
            } else {
                if (!(f9vVar instanceof n1z)) {
                    throw yjx.p(wceVar, -367746932, false);
                }
                wceVar.F0(-367737607);
                n1z n1zVar = (n1z) f9vVar;
                cd2.g(new c9v(n1zVar.a, n1zVar.c, n1zVar.b, xp3.MEDIUM, 8.0f, 8.0f), wceVar, 48);
                wceVar.w(false);
            }
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(f9vVar, o7lVar, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:50:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:59:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0119  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void m(ykt yktVar, boolean z, Function1 function1, pjt pjtVar, int i, rk5 rk5Var, int i2, int i3) {
        int i4;
        int i5;
        byte b;
        boolean z2;
        int i6;
        f6s f6sVarE;
        int i7;
        Object objO0;
        pk5 pk5Var;
        Object objO1;
        Object objO2;
        uhl uhlVar;
        boolean z3;
        Object objO3;
        yktVar.getClass();
        function1.getClass();
        pjtVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-24263725);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.h(yktVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.f(pjtVar.ordinal()) ? 2048 : 1024;
        }
        int i8 = i3 & 16;
        if (i8 == 0) {
            if ((i2 & 24576) == 0) {
                i5 = i;
                i4 |= wceVar.f(i5) ? 16384 : 8192;
            }
            b = 1;
            if ((i4 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i4 & 1, z2)) {
                if (i8 != 0) {
                    i7 = -1;
                } else {
                    i7 = i5;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = new p3s(function1, b);
                    wceVar.R0(objO0);
                }
                skt sktVar = (skt) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = new lmt(function1);
                    wceVar.R0(objO1);
                }
                qnt qntVar = (qnt) objO1;
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO2);
                }
                uhlVar = (uhl) objO2;
                z3 = (i4 & 896) == 256;
                objO3 = wceVar.o0();
                if (z3 || objO3 == pk5Var) {
                    objO3 = new ou(function1, uhlVar, (byte) 8);
                    wceVar.R0(objO3);
                }
                int i9 = i7;
                shj.q(yktVar, (Function1) objO3, i9, z, szr.K(1505123078, wceVar, new lb((Object) yktVar, (Object) qntVar, (Object) pjtVar, (Object) sktVar, (Object) uhlVar, (byte) 16)), wceVar, (i4 & 14) | 24576 | ((i4 >> 6) & 896) | ((i4 << 6) & 7168), 0);
                i6 = i9;
            } else {
                wceVar.w0();
                i6 = i5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new zlt(yktVar, z, function1, pjtVar, i6, i2, i3);
            }
        }
        i4 |= 24576;
        i5 = i;
        b = 1;
        if ((i4 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i4 & 1, z2)) {
            if (i8 != 0) {
                i7 = -1;
            } else {
                i7 = i5;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new p3s(function1, b);
                wceVar.R0(objO0);
            }
            skt sktVar2 = (skt) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new lmt(function1);
                wceVar.R0(objO1);
            }
            qnt qntVar2 = (qnt) objO1;
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhlVar = (uhl) objO2;
            if ((i4 & 896) == 256) {
            }
            objO3 = wceVar.o0();
            if (z3) {
                objO3 = new ou(function1, uhlVar, (byte) 8);
                wceVar.R0(objO3);
            } else {
                objO3 = new ou(function1, uhlVar, (byte) 8);
                wceVar.R0(objO3);
            }
            int i10 = i7;
            shj.q(yktVar, (Function1) objO3, i10, z, szr.K(1505123078, wceVar, new lb((Object) yktVar, (Object) qntVar2, (Object) pjtVar, (Object) sktVar2, (Object) uhlVar, (byte) 16)), wceVar, (i4 & 14) | 24576 | ((i4 >> 6) & 896) | ((i4 << 6) & 7168), 0);
            i6 = i10;
        } else {
            wceVar.w0();
            i6 = i5;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zlt(yktVar, z, function1, pjtVar, i6, i2, i3);
        }
    }

    public static final void n(lj00 lj00Var, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        cpy bpyVar;
        int i3 = lj00Var.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1138543748);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lj00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            function2 = function1;
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        } else {
            function2 = function1;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 6.0f, 7);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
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
            int i4 = lj00Var.b;
            b(((i2 >> 3) & SyslogConstants.LOG_ALERT) | 3072, wceVar, dpy.f(uq50.V(R.plurals.nb_reviews, i4, new Object[]{Integer.valueOf(i4)}, wceVar)), "trail_details_reviews_count_link", function0, !z);
            e78.d(wceVar, phw.g(l7lVar, 7.0f));
            if (Intrinsics.g(i3, 0) > 0) {
                wceVar.F0(210193325);
                bpyVar = dpy.f(uq50.V(R.plurals.activities_plural, i3, new Object[]{Integer.valueOf(i3)}, wceVar));
                wceVar.w(false);
            } else {
                wceVar.F0(210461444);
                wceVar.w(false);
                bpyVar = new bpy(R.string.no_activities);
            }
            b(((i2 >> 6) & SyslogConstants.LOG_ALERT) | 3072, wceVar, bpyVar, "trail_details_activities_count_link", function2, !z && Intrinsics.g(i3, 0) > 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) lj00Var, z, (Object) function0, (Object) function1, i, (byte) 26);
        }
    }

    public static final void o(oeg oegVar, cdg cdgVar, String str, o7l o7lVar, ddg ddgVar, y3e y3eVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        int i4;
        ddg ddgVar2;
        o7l o7lVar3;
        y3e y3eVar2 = y3eVar;
        oegVar.getClass();
        String strU = oegVar.p;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(870669382);
        int i5 = (wceVar.j(oegVar) ? 4 : 2) | i | (wceVar.j(cdgVar) ? 32 : 16);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i5 | (wceVar.h(o7lVar2) ? 2048 : 1024);
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            i3 |= wceVar.f(ddgVar == null ? -1 : ddgVar.ordinal()) ? 16384 : 8192;
        }
        int i8 = 196608 | i3;
        int i9 = i2 & 64;
        if (i9 != 0) {
            i4 = i3 | 1769472;
        } else {
            i4 = (wceVar.h(y3eVar2 != null ? new vhw(y3eVar2) : null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | i8;
        }
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            o7l o7lVar4 = i6 != 0 ? l7l.b : o7lVar2;
            ddg ddgVar3 = i7 != 0 ? ddg.BestMatchSize : ddgVar;
            if (i9 != 0) {
                y3eVar2 = null;
            }
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            int i10 = whw.a[ddgVar3.ordinal()];
            if (i10 == 1) {
                strU = U(oegVar, cdgVar, y3eVar2);
            } else if (i10 != 2) {
                if (i10 != 3) {
                    k530.a();
                    return;
                }
                strU = V(oegVar, cdgVar, y3eVar2);
            } else if (y3eVar2 != null) {
                y3eVar2.invoke(oegVar, strU, cdgVar);
            }
            pcg pcgVar = new pcg(context);
            pcgVar.c = strU;
            pcgVar.e(cdgVar.a, cdgVar.b);
            p45.c(pcgVar.a(), str, o7lVar4, null, ofj.g, wceVar, 1572912 | ((i4 >> 3) & 896), 4024);
            ddgVar2 = ddgVar3;
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            ddgVar2 = ddgVar;
            o7lVar3 = o7lVar2;
        }
        y3e y3eVar3 = y3eVar2;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new tag(oegVar, cdgVar, str, o7lVar3, ddgVar2, y3eVar3, i, i2, (byte) 1);
        }
    }

    public static final void p(oeg oegVar, adg adgVar, o7l o7lVar, ddg ddgVar, y3e y3eVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        ddg ddgVar2;
        gh5 gh5Var = iym.i;
        gh5 gh5Var2 = iym.j;
        oegVar.getClass();
        String strU = oegVar.p;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1479381917);
        int i2 = i | (wceVar2.j(oegVar) ? 4 : 2) | (wceVar2.j(adgVar) ? 32 : 16) | 14352384 | (wceVar2.h(y3eVar != null ? new vhw(y3eVar) : null) ? 67108864 : 33554432);
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            ddgVar2 = ddg.BestMatchSize;
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            int i3 = whw.a[ddgVar2.ordinal()];
            if (i3 == 1) {
                strU = U(oegVar, adgVar, y3eVar);
            } else if (i3 != 2) {
                if (i3 != 3) {
                    k530.a();
                    return;
                }
                strU = V(oegVar, adgVar, y3eVar);
            } else if (y3eVar != null) {
                y3eVar.invoke(oegVar, strU, adgVar);
            }
            yh6 yh6Var = ofj.g;
            pcg pcgVar = new pcg(context);
            pcgVar.c = strU;
            pcgVar.e(adgVar.a, adgVar.b);
            rcg rcgVarA = pcgVar.a();
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            thj.s(rcgVarA, "Sized image", l7lVar, gh5Var, null, gh5Var2, null, null, null, yh6Var, wceVar, 1597872, 48, 128936);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
            ddgVar2 = ddgVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(oegVar, adgVar, o7lVar2, ddgVar2, y3eVar, i, (byte) 28);
        }
    }

    public static final void q(g1x g1xVar, rk5 rk5Var, int i) {
        fk3 fk3Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(781318908);
        int i2 = (wceVar.j(g1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            List list = g1xVar.a;
            d1x d1xVar = (d1x) CollectionsKt.W(0, list);
            n6p n6pVar = d1xVar != null ? d1xVar.c : null;
            d1x d1xVar2 = (d1x) CollectionsKt.W(1, list);
            n6p n6pVar2 = d1xVar2 != null ? d1xVar2.c : null;
            d1x d1xVar3 = (d1x) CollectionsKt.W(2, list);
            n6p n6pVar3 = d1xVar3 != null ? d1xVar3.c : null;
            d1x d1xVar4 = (d1x) CollectionsKt.W(3, list);
            n6p n6pVar4 = d1xVar4 != null ? d1xVar4.c : null;
            l7l l7lVar = l7l.b;
            o7l o7lVarQ0 = ln1.q0(phw.d(l7lVar, 1.0f), 0.0f, 36.0f, 1);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarQ0);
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
            fk3 fk3Var2 = fk3.a;
            if (n6pVar == null) {
                wceVar.F0(-55440425);
                wceVar.w(false);
                fk3Var = fk3Var2;
            } else {
                fk3Var = fk3Var2;
                p9q.n(n6pVar, fk3Var2.a(ln1.q0(a930.P(jwo.d(wceVar, -1248714390, 300, wceVar, l7lVar), -15.0f), 0.0f, -64.0f, 1), jy9.f), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar2 == null) {
                wceVar.F0(-55282728);
                wceVar.w(false);
            } else {
                p9q.n(n6pVar2, fk3Var.a(ln1.p0(a930.P(jwo.d(wceVar, -1248709303, 300, wceVar, l7lVar), -8.0f), 28.0f, -16.0f), jy9.d), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar3 == null) {
                wceVar.F0(-55125899);
                wceVar.w(false);
            } else {
                p9q.n(n6pVar3, fk3Var.a(ln1.p0(a930.P(jwo.d(wceVar, -1248704244, 300, wceVar, l7lVar), 15.0f), -24.0f, -36.0f), jy9.j), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar4 == null) {
                wceVar.F0(-54966280);
                wceVar.w(false);
            } else {
                p9q.n(n6pVar4, fk3Var.a(ln1.p0(a930.P(jwo.d(wceVar, -1248699095, 300, wceVar, l7lVar), -15.0f), 24.0f, 16.0f), jy9.h), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(g1xVar, i, (byte) 29);
        }
    }

    public static final void r(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        int i4;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1680028811);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            o7l o7lVar3 = i5 != 0 ? l7l.b : o7lVar;
            int i6 = i4;
            p2j.B(new bpy(R.string.trail_details_customize_route_card_title), new bpy(R.string.trail_details_customize_route_card_subtitle), o7lVar3, null, yzz.Peak, cvt.e, function0, wceVar, ((i6 << 3) & 896) | 221184 | ((i6 << 18) & 3670016), 8);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omz((byte) 1, i, i2, function0, o7lVar2);
        }
    }

    public static final void s(lj00 lj00Var, boolean z, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        Function0 function2;
        Function0 function3;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1645125228);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(lj00Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= wceVar.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i & 3072) == 0) {
            function3 = function1;
            i2 |= wceVar.j(function3) ? 2048 : 1024;
        } else {
            function3 = function1;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            ofj ofjVar = al6.h;
            ja3 ja3Var = jy9.n;
            o7l o7lVarT = e78.T(phw.e(o7lVar, 1.0f), "trail_details_reviews_header");
            idu iduVarA = hdu.a(ofjVar, ja3Var, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarT);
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
            a(lj00Var, wceVar, i2 & 14);
            n(lj00Var, z2, function2, function3, wceVar, i2 & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ac5((Object) lj00Var, z, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 12);
        }
    }

    public static final void t(String str, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1005075837);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            kmd kmdVar = (kmd) wceVar2.n(lm5.i);
            vlf vlfVar = vlf.v;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            bpy bpyVar = new bpy(R.string.trip_assistant_details_field_label);
            bpy bpyVar2 = new bpy(R.string.trip_assistant_details_field_placeholder);
            String str2 = str == null ? "" : str;
            fih fihVar = new fih(0, 0, 7, 119);
            boolean zJ = wceVar2.j(kmdVar);
            Object objO0 = wceVar2.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new tc00(kmdVar, (byte) 5);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            vlfVar.L(o7lVarE, bpyVar, str2, bpyVar2, fihVar, new dih((Function1) objO0, null, null, null, 62), 0, null, false, function1, null, null, wceVar, 196608, (i2 >> 3) & 14, 7048);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b4w(str, function1, o7lVar, i, (byte) 1);
        }
    }

    public static final void u(tfg tfgVar, Function1 function1, tfg tfgVar2, Function1 function2, String str, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-505463011);
        int i2 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.h(tfgVar2) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(str) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            v(R.string.trip_assistant_step_difficulty_title, 0, 2, wceVar, null);
            zfx.b.getClass();
            float f = y29.C;
            l7l l7lVar = l7l.b;
            w(i2 & 126, wceVar, tfgVar, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), function1);
            float f2 = y29.G;
            v(R.string.trip_assistant_step_features_title, 0, 0, wceVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13));
            x((i2 >> 6) & 126, wceVar, tfgVar2, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), function2);
            t(str, function3, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), wceVar, (i2 >> 12) & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) tfgVar, function1, (Object) tfgVar2, (Object) function2, str, (b4e) function3, (Object) o7lVar, i, (byte) 24);
        }
    }

    public static final void v(int i, int i2, int i3, rk5 rk5Var, o7l o7lVar) {
        o7l o7lVar2;
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1373557394);
        int i5 = (wceVar.f(i) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar.h(o7lVar2) ? 32 : 16);
        }
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            if (i6 != 0) {
                o7lVar2 = l7l.b;
            }
            vlf.u.J(new bpy(i), o7lVar2, null, null, viy.Size100, 0, 0, null, null, null, wceVar, (i4 & SyslogConstants.LOG_ALERT) | 24576, 1004);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zq(i, i2, i3, o7lVar2);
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
    public static final void w(int i, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function1 function1) {
        dx8 dx8Var;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1365956409);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b = 0;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.F0(1575891338);
            wra entries = yw00.getEntries();
            int iA = rjk.a(jz4.q(10, entries));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : entries) {
                yw00 yw00Var = (yw00) obj;
                yw00Var.getClass();
                String strH = cy3.h(mcj.X(yw00Var), 0, wceVar);
                int i4 = ju00.a[yw00Var.ordinal()];
                if (i4 == 1) {
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    dx8Var = dx8.j;
                } else if (i4 == i2) {
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    dx8Var = dx8.l;
                } else if (i4 != 3) {
                    k530.a();
                    return;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    dx8Var = dx8.k;
                }
                linkedHashMap.put(obj, new jl4(strH, dx8Var));
                i2 = 2;
            }
            wceVar.w(false);
            Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
            int iA2 = rjk.a(jz4.q(10, setEntrySet));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 < 16 ? 16 : iA2);
            for (Map.Entry entry : setEntrySet) {
                linkedHashMap2.put((jl4) entry.getValue(), (yw00) entry.getKey());
            }
            Iterable iterable = tfgVar == null ? y9a.b : tfgVar;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                jl4 jl4Var = (jl4) linkedHashMap.get((yw00) it.next());
                if (jl4Var != null) {
                    arrayList.add(jl4Var);
                }
            }
            bgg bggVarD0 = isg.d0(arrayList);
            egc egcVar = egc.j;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            tfg tfgVarC0 = isg.c0(linkedHashMap.values());
            boolean zJ = wceVar.j(linkedHashMap2) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new fw00(function1, linkedHashMap2, b);
                wceVar.R0(objO0);
            }
            egcVar.r(tfgVarC0, o7lVarE, (Function1) objO0, bggVarD0, c9g.b, wceVar, 196608, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a4w(tfgVar, function1, o7lVar, i, (byte) 1);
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
    public static final void x(int i, rk5 rk5Var, tfg tfgVar, o7l o7lVar, Function1 function1) {
        x8g x8gVar;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1844559241);
        int i2 = 2;
        int i3 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            wceVar.F0(-1200055540);
            wra entries = zw00.getEntries();
            int iA = rjk.a(jz4.q(10, entries));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : entries) {
                zw00 zw00Var = (zw00) obj;
                zw00Var.getClass();
                String strH = cy3.h(mcj.Y(zw00Var), 0, wceVar);
                int i4 = ju00.b[zw00Var.ordinal()];
                if (i4 == 1) {
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    x8gVar = hx8.o;
                } else if (i4 == i2) {
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    x8gVar = cx8.n;
                } else if (i4 == 3) {
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    x8gVar = cx8.v;
                } else if (i4 == 4) {
                    zfx.a.getClass();
                    mx8 mx8Var4 = mx8.a;
                    x8gVar = cx8.l;
                } else if (i4 != 5) {
                    k530.a();
                    return;
                } else {
                    zfx.a.getClass();
                    mx8 mx8Var5 = mx8.a;
                    x8gVar = cx8.A;
                }
                linkedHashMap.put(obj, new jl4(strH, x8gVar));
                i2 = 2;
            }
            wceVar.w(false);
            Set<Map.Entry> setEntrySet = linkedHashMap.entrySet();
            int iA2 = rjk.a(jz4.q(10, setEntrySet));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 < 16 ? 16 : iA2);
            for (Map.Entry entry : setEntrySet) {
                linkedHashMap2.put((jl4) entry.getValue(), (zw00) entry.getKey());
            }
            Iterable iterable = tfgVar == null ? y9a.b : tfgVar;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                jl4 jl4Var = (jl4) linkedHashMap.get((zw00) it.next());
                if (jl4Var != null) {
                    arrayList.add(jl4Var);
                }
            }
            bgg bggVarD0 = isg.d0(arrayList);
            egc egcVar = egc.j;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            tfg tfgVarC0 = isg.c0(linkedHashMap.values());
            boolean zJ = wceVar.j(linkedHashMap2) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new fw00(function1, linkedHashMap2, b);
                wceVar.R0(objO0);
            }
            egcVar.r(tfgVarC0, o7lVarE, (Function1) objO0, bggVarD0, c9g.b, wceVar, 196608, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a4w(tfgVar, function1, o7lVar, i, (byte) 2);
        }
    }

    public static final void y(guy guyVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-905961578);
        int i2 = i | (wceVar.h(guyVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            tfg tfgVarH = isg.H(new mbv(new bpy(R.string.trip_assistant_time_of_year_mode_by_month)), new mbv(new bpy(R.string.trip_assistant_time_of_year_mode_specific_dates)));
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.b(guyVar instanceof fuy ? 1 : 0);
                wceVar.R0(objO0);
            }
            hqw hqwVar = (hqw) objO0;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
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
            owt owtVar = qdv.a;
            elv elvVar = elv.q;
            int iG = hqwVar.g();
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new kht(hqwVar, HttpConstants.CR);
                wceVar.R0(objO1);
            }
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            float f = ew00.a;
            elvVar.N(tfgVarH, iG, (Function1) objO1, ut3.H0(o7lVarE2, f, 0.0f, 2), false, false, false, null, wceVar, 384, 240);
            if (hqwVar.g() == 1) {
                wceVar.F0(1493130731);
                fuy fuyVar = guyVar instanceof fuy ? (fuy) guyVar : null;
                zfx.b.getClass();
                aij.p(fuyVar, function1, ut3.J0(l7lVar, f, y29.E, f, 0.0f, 8), wceVar, i2 & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                wceVar.F0(1493143889);
                euy euyVar = guyVar instanceof euy ? (euy) guyVar : null;
                zfx.b.getClass();
                qej.G(euyVar, function1, ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13), wceVar, i2 & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zgy(guyVar, function1, o7lVar2, i, (byte) 21);
        }
    }

    public static byte z(long j) {
        ln1.s(j, "out of range: %s", (j >> 8) == 0);
        return (byte) j;
    }
}
