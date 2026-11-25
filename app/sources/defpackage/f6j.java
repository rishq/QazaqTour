package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.bindgen.Value;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f6j {
    public static final /* synthetic */ int a = 0;

    public static final void A(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(613778790);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar2 = o7lVar;
            y8x y8xVar = y8x.a;
            int i5 = i3;
            bpy bpyVar = new bpy(R.string.wildfire_alert_danger);
            j8x j8xVar = j8x.Strong;
            m8x m8xVar = m8x.Sm;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            y8xVar.a(bpyVar, t8x.a, o7lVar2, j8xVar, m8xVar, bx8.I, false, wceVar, ((i5 << 6) & 896) | 27696, 192);
            o7lVar = o7lVar2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 9, i, i2, o7lVar);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zxp B(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1679954522:
                    if (str.equals("lottery_window")) {
                        return zxp.LotteryWindow;
                    }
                    break;
                case -873960692:
                    if (str.equals("ticket")) {
                        return zxp.Ticket;
                    }
                    break;
                case -790898485:
                    if (str.equals("lottery_window_day_use")) {
                        return zxp.LotteryWindowDayUse;
                    }
                    break;
                case 95346201:
                    if (str.equals("daily")) {
                        return zxp.Daily;
                    }
                    break;
                case 763012670:
                    if (str.equals("daily_day_use")) {
                        return zxp.DailyDayUse;
                    }
                    break;
                case 889932366:
                    if (str.equals("seasonal")) {
                        return zxp.Seasonal;
                    }
                    break;
                case 1167844627:
                    if (str.equals("quota_only")) {
                        return zxp.QuotaOnly;
                    }
                    break;
                case 1447774820:
                    if (str.equals("day_use")) {
                        return zxp.DayUse;
                    }
                    break;
            }
        }
        return zxp.Unknown;
    }

    public static LocalDate C(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = LocalDate.parse(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        return (LocalDate) fctVar;
    }

    public static final vcw D(vmh vmhVar) {
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        vcw vcwVar = od10VarG0 instanceof vcw ? (vcw) od10VarG0 : null;
        if (vcwVar != null) {
            return vcwVar;
        }
        lr6.i(vmhVar, "This is should be simple type: ");
        return null;
    }

    public static ZonedDateTime E(String str) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            fctVar = ZonedDateTime.parse(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        return (ZonedDateTime) fctVar;
    }

    public static final o7l F() {
        o7l o7lVarE = phw.e(l7l.b, 1.0f);
        zfx.b.getClass();
        float f = y29.G;
        return ut3.J0(ut3.H0(o7lVarE, f, 0.0f, 2), 0.0f, f, 0.0f, f, 5);
    }

    public static String G(xr3 xr3Var) {
        StringBuilder sb = new StringBuilder(xr3Var.size());
        for (int i = 0; i < xr3Var.size(); i++) {
            byte bD = xr3Var.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0196  */
    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    /* JADX WARN: Multi-variable type inference failed */
    public static fd00 H(id00 id00Var) {
        vie vieVar;
        Object fctVar;
        ZoneId zoneId;
        String str;
        wzp wzpVar;
        Object x0qVar;
        Iterator it;
        ArrayList arrayList;
        Object g0qVar;
        LocalDate localDateC;
        Object vxpVar;
        LocalDate localDateC2;
        id00Var.getClass();
        Long l = id00Var.a;
        txp txpVar = id00Var.o;
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        String str2 = id00Var.b;
        String str3 = id00Var.c;
        String str4 = id00Var.d;
        String str5 = id00Var.e;
        Double d = id00Var.f;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            Double d2 = id00Var.g;
            if (d2 != null) {
                vieVar = new vie(dDoubleValue, d2.doubleValue(), (n3l) null);
            } else {
                vieVar = null;
            }
        } else {
            vieVar = null;
        }
        String str6 = id00Var.h;
        if (str6 != null) {
            try {
                ect ectVar = gct.c;
                fctVar = ZoneId.of(str6);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            zoneId = (ZoneId) fctVar;
        } else {
            zoneId = null;
        }
        zxp zxpVarB = B(id00Var.i);
        zzp zzpVar = id00Var.j;
        if (zzpVar != null) {
            str = null;
            wzpVar = new wzp(zzpVar.a, zzpVar.b, zzpVar.c, zzpVar.d);
        } else {
            str = null;
            wzpVar = null;
        }
        nzp nzpVar = id00Var.k;
        String str7 = nzpVar != null ? nzpVar.a : str;
        kyp kypVar = id00Var.l;
        Object hypVar = kypVar != null ? new hyp(kypVar.a, kypVar.b, kypVar.c, kypVar.d) : str;
        fyp fypVar = id00Var.m;
        Object cypVar = fypVar != null ? new cyp(fypVar.a, fypVar.b) : str;
        List listB = txpVar.b();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listB.iterator();
        while (it2.hasNext()) {
            yxp yxpVar = (yxp) it2.next();
            yxpVar.getClass();
            Iterator it3 = it2;
            String str8 = yxpVar.a;
            if (str8 == null || (localDateC2 = C(str8)) == null) {
                vxpVar = str;
            } else {
                String str9 = yxpVar.e;
                ZonedDateTime zonedDateTimeE = str9 != null ? E(str9) : str;
                String str10 = yxpVar.f;
                ZonedDateTime zonedDateTimeE2 = str10 != null ? E(str10) : str;
                String str11 = yxpVar.g;
                ZonedDateTime zonedDateTimeE3 = str11 != null ? E(str11) : str;
                Integer num = yxpVar.h;
                Integer num2 = yxpVar.i;
                Boolean bool = yxpVar.j;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                String str12 = yxpVar.k;
                Long l2 = yxpVar.l;
                vxpVar = new vxp(localDateC2, zonedDateTimeE, zonedDateTimeE2, zonedDateTimeE3, num, num2, zBooleanValue, str12, l2 != null ? new a0q(l2.longValue()) : str, yxpVar.m);
            }
            if (vxpVar != null) {
                arrayList2.add(vxpVar);
            }
            it2 = it3;
            hypVar = hypVar;
            cypVar = cypVar;
        }
        hyp hypVar2 = hypVar;
        cyp cypVar2 = cypVar;
        List list = id00Var.p;
        ArrayList arrayList3 = new ArrayList();
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            qzp qzpVar = (qzp) it4.next();
            qzpVar.getClass();
            Long l3 = qzpVar.a;
            if (l3 != null) {
                arrayList = arrayList2;
                long jLongValue2 = l3.longValue();
                it = it4;
                String str13 = qzpVar.b;
                if (str13 != null && (localDateC = C(str13)) != null) {
                    String str14 = qzpVar.c;
                    g0qVar = new g0q(jLongValue2, localDateC, str14 != null ? E(str14) : str);
                }
                if (g0qVar != null) {
                    arrayList3.add(g0qVar);
                }
                arrayList2 = arrayList;
                it4 = it;
                str2 = str2;
            } else {
                it = it4;
                arrayList = arrayList2;
            }
            g0qVar = str;
            if (g0qVar != null) {
                arrayList3.add(g0qVar);
            }
            arrayList2 = arrayList;
            it4 = it;
            str2 = str2;
        }
        ArrayList arrayList4 = arrayList2;
        String str15 = str2;
        List<yxp> listB2 = txpVar.b();
        ArrayList arrayList5 = new ArrayList();
        for (yxp yxpVar2 : listB2) {
            String str16 = yxpVar2.b;
            LocalDate localDateC3 = str16 != null ? C(str16) : str;
            if (yxpVar2.a != null || localDateC3 == 0) {
                x0qVar = str;
            } else {
                String str17 = yxpVar2.c;
                LocalDate localDateC4 = str17 != null ? C(str17) : str;
                String str18 = yxpVar2.d;
                String str19 = yxpVar2.e;
                ZonedDateTime zonedDateTimeE4 = str19 != null ? E(str19) : str;
                String str20 = yxpVar2.f;
                ZonedDateTime zonedDateTimeE5 = str20 != null ? E(str20) : str;
                String str21 = yxpVar2.g;
                x0qVar = new x0q(localDateC3, localDateC4, str18, zonedDateTimeE4, zonedDateTimeE5, str21 != null ? E(str21) : str, yxpVar2.k);
            }
            if (x0qVar != null) {
                arrayList5.add(x0qVar);
            }
        }
        List list2 = id00Var.n;
        ArrayList arrayList6 = new ArrayList();
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            oyp oypVar = (oyp) it5.next();
            oypVar.getClass();
            String str22 = oypVar.a;
            if (str22 == null || StringsKt.T(str22)) {
                str22 = str;
            }
            String str23 = oypVar.b;
            LocalDate localDateC5 = str23 != null ? C(str23) : str;
            String str24 = oypVar.c;
            LocalDate localDateC6 = str24 != null ? C(str24) : str;
            ArrayList arrayList7 = arrayList3;
            Object lypVar = new lyp(str22, localDateC5, localDateC6);
            if (str22 == null && localDateC5 == 0 && localDateC6 == 0) {
                lypVar = str;
            }
            if (lypVar != null) {
                arrayList6.add(lypVar);
            }
            it5 = it5;
            arrayList3 = arrayList7;
        }
        ArrayList arrayList8 = arrayList3;
        boolean z = txpVar instanceof sxp;
        List<e0q> list3 = id00Var.q;
        ArrayList arrayList9 = new ArrayList();
        for (e0q e0qVar : list3) {
            e0qVar.getClass();
            Long l4 = e0qVar.a;
            Object b0qVar = l4 != null ? new b0q(l4.longValue(), e0qVar.b, B(e0qVar.c), e0qVar.d) : str;
            if (b0qVar != null) {
                arrayList9.add(b0qVar);
            }
        }
        return new fd00(jLongValue, str15, str3, str4, str5, vieVar, zoneId, zxpVarB, wzpVar, str7, hypVar2, cypVar2, arrayList4, arrayList8, arrayList5, arrayList6, z, arrayList9);
    }

    public static opv I(JSONObject jSONObject) {
        jSONObject.getClass();
        return new opv(jSONObject.optString("branch", null), jSONObject.optString("source", null), jSONObject.optString("version", null), jSONObject.optString("versionId", null));
    }

    public static String J(f6j f6jVar) {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(bArr);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    public static final ArrayList K(azg azgVar) {
        azgVar.getClass();
        bvh bvhVarN0 = ((ckj) azgVar).N0();
        boolean zQ = Q(bvhVarN0);
        List listP = bvhVarN0.p();
        ail ailVar = (ail) listP;
        ArrayList arrayList = new ArrayList(ailVar.b.d);
        int size = listP.size();
        for (int i = 0; i < size; i++) {
            bvh bvhVar = (bvh) ailVar.get(i);
            arrayList.add(zQ ? bvhVar.m() : bvhVar.n());
        }
        return arrayList;
    }

    public static guq L() {
        List listJ = iz4.j(fg9.REFERENCE_INDEX, fg9.ELEVATION);
        Double dValueOf = Double.valueOf(100000.0d);
        return new guq(listJ, iz4.j(dValueOf, dValueOf));
    }

    public static guq M() {
        List listJ = iz4.j(fg9.LATITUDE, fg9.LONGITUDE);
        Double dValueOf = Double.valueOf(100000.0d);
        return new guq(listJ, iz4.j(dValueOf, dValueOf));
    }

    public static long N(Animator animator) {
        return animator.getTotalDuration();
    }

    public static /* synthetic */ paz O(taz tazVar, String str, String str2, String str3, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return tazVar.h(str, str2, str3);
    }

    public static boolean P(MotionEvent motionEvent, int i) {
        return (motionEvent.getSource() & i) == i;
    }

    public static final boolean Q(bvh bvhVar) {
        int i = pok.a[bvhVar.H.d.ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 && i != 4) {
            if (i == 5) {
                bvh bvhVarW = bvhVar.w();
                if (bvhVarW != null) {
                    return Q(bvhVarW);
                }
                k530.l("no parent for idle node");
                return false;
            }
            k530.a();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006a A[PHI: r3
  0x006a: PHI (r3v6 int) = (r3v5 int), (r3v5 int), (r3v13 int) binds: [B:32:0x006e, B:37:0x007b, B:29:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object R(r1p r1pVar, hvt hvtVar, int i, q31 q31Var, yk6 yk6Var) {
        gvt gvtVar;
        int i2;
        int iMax;
        int i3;
        int i4 = i;
        if (yk6Var instanceof gvt) {
            gvtVar = (gvt) yk6Var;
            int i5 = gvtVar.l;
            if ((i5 & Level.ALL_INT) != 0) {
                gvtVar.l = i5 - Level.ALL_INT;
            } else {
                gvtVar = new gvt(yk6Var);
            }
        } else {
            gvtVar = new gvt(yk6Var);
        }
        Object objInvoke = gvtVar.k;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i6 = gvtVar.l;
        Integer num = null;
        if (i6 == 0) {
            hzg.W(objInvoke);
            Integer num2 = (Integer) r1pVar.a();
            int iIntValue = num2 != null ? num2.intValue() : 0;
            boolean z = r1pVar instanceof p1p;
            if (z) {
                i2 = ((p1p) r1pVar).a;
                if (iIntValue < i2) {
                    i2 = iIntValue;
                }
            } else {
                i2 = r1pVar.a;
            }
            if (z) {
                int i7 = ((p1p) r1pVar).a;
                if (iIntValue < i7) {
                    iMax = 0;
                } else {
                    iIntValue -= i7;
                    iMax = iIntValue;
                }
            } else if (r1pVar instanceof n1p) {
                iMax = iIntValue;
            } else {
                if (!(r1pVar instanceof q1p)) {
                    k530.a();
                    return null;
                }
                int i8 = i4 - ((q1p) r1pVar).a;
                if (iIntValue >= i8) {
                    iMax = Math.max(0, i8);
                } else {
                    iMax = iIntValue;
                }
            }
            int i9 = i2 + iMax > i4 ? i4 - iMax : i2;
            StringBuilder sb = new StringBuilder("SELECT * FROM ( ");
            fbu.s(i2, hvtVar.a, " ) LIMIT ", " OFFSET ", sb);
            sb.append(iMax);
            Object hvtVar2 = new hvt(sb.toString(), hvtVar.b);
            Object num3 = new Integer(i9);
            gvtVar.h = i4;
            gvtVar.i = i2;
            gvtVar.j = iMax;
            gvtVar.l = 1;
            objInvoke = q31Var.invoke(hvtVar2, num3, gvtVar);
            if (objInvoke == obj) {
                return obj;
            }
            i3 = i2;
        } else {
            if (i6 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iMax = gvtVar.j;
            i3 = gvtVar.i;
            i4 = gvtVar.h;
            hzg.W(objInvoke);
        }
        int i10 = iMax;
        List list = (List) objInvoke;
        int size = list.size() + i10;
        Integer num4 = (list.isEmpty() || list.size() < i3 || size >= i4) ? null : new Integer(size);
        if (i10 > 0 && !list.isEmpty()) {
            num = new Integer(i10);
        }
        return new u1p(list, num, num4, i10, Math.max(0, i4 - size));
    }

    public static final w49 S(b4e b4eVar) {
        Metadata metadata = (Metadata) b4eVar.getClass().getAnnotation(Metadata.class);
        if (metadata != null) {
            String[] strArrD1 = metadata.d1();
            if (strArrD1.length == 0) {
                strArrD1 = null;
            }
            if (strArrD1 != null) {
                Pair pairG = odh.g(strArrD1, metadata.d2());
                qch qchVar = (qch) pairG.b;
                xlr xlrVar = (xlr) pairG.c;
                b3l b3lVar = new b3l(metadata.mv(), (metadata.xi() & 8) != 0);
                Class<?> cls = b4eVar.getClass();
                vmr vmrVar = xlrVar.r;
                vmrVar.getClass();
                return new w49(t9a.c, (gcw) xa20.g(cls, ros.b, xlrVar, qchVar, new p410(vmrVar), b3lVar, los.b));
            }
        }
        return null;
    }

    public static final p8v T(o8v o8vVar, hso hsoVar, Function1 function1, rk5 rk5Var, int i) {
        hsoVar.getClass();
        wce wceVar = (wce) rk5Var;
        Activity activity = (Activity) wceVar.n(s3j.a);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = isg.y(h.b, wceVar);
            wceVar.R0(objO0);
        }
        to6 to6Var = (to6) objO0;
        foj fojVarV = q2j.V(function1, wceVar, (i >> 6) & 14);
        uhl uhlVarN0 = al6.N0(hsoVar, wceVar);
        boolean zH = wceVar.h(o8vVar) | wceVar.h(activity) | wceVar.h(to6Var) | wceVar.h(fojVarV);
        Object objO1 = wceVar.o0();
        if (zH || objO1 == pk5Var) {
            p8v p8vVar = new p8v(uhlVarN0, activity, o8vVar, to6Var, fojVarV);
            wceVar.R0(p8vVar);
            objO1 = p8vVar;
        }
        return (p8v) objO1;
    }

    public static final vmh U(vmh vmhVar, List list, zg1 zg1Var) {
        list.getClass();
        zg1Var.getClass();
        return W(vmhVar, list, zg1Var, 4);
    }

    public static final vcw V(vcw vcwVar, List list, t210 t210Var) {
        vcwVar.getClass();
        list.getClass();
        t210Var.getClass();
        if (list.isEmpty() && t210Var == vcwVar.a0()) {
            return vcwVar;
        }
        if (list.isEmpty()) {
            return vcwVar.j0(t210Var);
        }
        if (!(vcwVar instanceof jua)) {
            return isg.Z(t210Var, vcwVar.c0(), list, vcwVar.d0());
        }
        jua juaVar = (jua) vcwVar;
        y210 y210Var = juaVar.c;
        fua fuaVar = juaVar.d;
        mua muaVar = juaVar.e;
        boolean z = juaVar.g;
        String[] strArr = juaVar.h;
        return new jua(y210Var, fuaVar, muaVar, list, z, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static vmh W(vmh vmhVar, List list, zg1 zg1Var, int i) {
        if ((i & 2) != 0) {
            zg1Var = vmhVar.getAnnotations();
        }
        vmhVar.getClass();
        list.getClass();
        zg1Var.getClass();
        list.getClass();
        if ((list.isEmpty() || list == vmhVar.R()) && zg1Var == vmhVar.getAnnotations()) {
            return vmhVar;
        }
        t210 t210VarA0 = vmhVar.a0();
        if ((zg1Var instanceof l1d) && ((l1d) zg1Var).isEmpty()) {
            zg1Var = ofj.d;
        }
        t210 t210VarX = q2j.X(t210VarA0, zg1Var);
        od10 od10VarG0 = vmhVar.g0();
        if (od10VarG0 instanceof zad) {
            zad zadVar = (zad) od10VarG0;
            return isg.A(V(zadVar.c, list, t210VarX), V(zadVar.d, list, t210VarX));
        }
        if (od10VarG0 instanceof vcw) {
            return V((vcw) od10VarG0, list, t210VarX);
        }
        k530.a();
        return null;
    }

    public static /* synthetic */ vcw X(vcw vcwVar, List list, t210 t210Var, int i) {
        if ((i & 1) != 0) {
            list = vcwVar.R();
        }
        if ((i & 2) != 0) {
            t210Var = vcwVar.a0();
        }
        return V(vcwVar, list, t210Var);
    }

    public static void Y(Animator animator, long j) {
        ((AnimatorSet) animator).setCurrentPlayTime(j);
    }

    public static void Z(View view, View.OnClickListener onClickListener, boolean z) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z);
    }

    public static final void a(Boolean bool, Boolean bool2, Object obj, y3e y3eVar, rk5 rk5Var, int i) {
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(657301728);
        isg.l(bool, bool2, obj, new ezj(y3eVar, ((toj) wceVar.a).f, null, (byte) 2), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new mj9(bool, bool2, obj, y3eVar, i, (byte) 2);
    }

    public static final t7g a0(s7g s7gVar) {
        switch (s7gVar == null ? -1 : dkr.a[s7gVar.ordinal()]) {
            case 1:
                return t7g.c;
            case 2:
                return t7g.g;
            case 3:
                return t7g.h;
            case 4:
                return t7g.d;
            case 5:
                return t7g.e;
            case 6:
                return t7g.f;
            default:
                return t7g.c;
        }
    }

    public static final void b(Object obj, y3e y3eVar, rk5 rk5Var, int i) {
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-60174432);
        isg.k(wceVar, obj, new ezj(y3eVar, ((toj) wceVar.a).f, null, (byte) 0));
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new fzj(i, y3eVar, obj);
    }

    public static final ygk b0(x6d x6dVar) {
        h9g h9gVar;
        Double dValueOf = Double.valueOf(0.0d);
        x6dVar.getClass();
        String str = x6dVar.a;
        int i = x6dVar.b;
        t7g t7gVarA0 = a0(x6dVar.c);
        Boolean bool = x6dVar.d;
        lg3 lg3Var = new lg3(bool != null ? bool.booleanValue() : false);
        boolean zBooleanValue = false;
        Boolean bool2 = x6dVar.e;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        }
        lg3 lg3Var2 = new lg3(zBooleanValue);
        List listJ = x6dVar.f;
        if (listJ == null) {
            listJ = iz4.j(dValueOf, dValueOf);
        }
        List list = listJ;
        int i2 = dkr.b[x6dVar.g.ordinal()];
        if (i2 == 1) {
            h9gVar = h9g.c;
        } else if (i2 == 2) {
            h9gVar = h9g.d;
        } else if (i2 == 3) {
            h9gVar = h9g.e;
        } else {
            if (i2 != 4) {
                k530.a();
                return null;
            }
            h9gVar = h9g.f;
        }
        return new ygk(str, i, t7gVarA0, lg3Var, lg3Var2, list, h9gVar, new ml9(u84.R(new double[]{0.0d, 0.0d, 0.0d, 0.0d})));
    }

    public static final void c(Object obj, Object obj2, y3e y3eVar, rk5 rk5Var, int i) {
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(642277440);
        isg.m(obj, obj2, new ezj(y3eVar, ((toj) wceVar.a).f, null, (byte) 1), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(obj, obj2, y3eVar, i, (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00db  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:42:0x010b  */
    /* JADX WARN: Code duplicated, block: B:43:0x010e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0111  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    public static final fjk c0(mad madVar) {
        sud sudVar;
        sud sudVar2;
        Double d;
        double dDoubleValue;
        List list;
        vz4 vz4Var;
        long j;
        xhy xhyVar;
        int i;
        yhy yhyVar;
        madVar.getClass();
        jpy jpyVar = madVar.a;
        if (jpyVar instanceof hpy) {
            sudVar = new sud();
        } else if (jpyVar instanceof ipy) {
            b5c[] b5cVarArr = {yg8.C(p9d.TrailCount.getKey())};
            y4c y4cVar = new y4c("to-string");
            y4cVar.a(b5cVarArr[0]);
            sudVar = new sud((Value) y4cVar.c());
        } else if (jpyVar instanceof epy) {
            b5c[] b5cVarArr2 = {yg8.C(p9d.Cluster.getKey())};
            y4c y4cVar2 = new y4c("to-string");
            y4cVar2.a(b5cVarArr2[0]);
            sudVar = new sud((Value) y4cVar2.c());
        } else {
            if (!(jpyVar instanceof fpy)) {
                if (jpyVar instanceof gpy) {
                    sudVar2 = new sud((Value) yg8.C(((gpy) jpyVar).a.getKey()));
                } else {
                    sudVar = new sud();
                }
                cdx cdxVar = new cdx(a.c("AllTrails Aeonik Medium"));
                d = madVar.c;
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else {
                    dDoubleValue = 13.0d;
                }
                rl9 rl9Var = new rl9(dDoubleValue);
                list = madVar.d;
                if (list == null) {
                    list = y9a.b;
                }
                ml9 ml9Var = new ml9(list);
                lg3 lg3Var = new lg3(madVar.e.booleanValue());
                vz4Var = madVar.b;
                if (vz4Var != null) {
                    j = vz4Var.a;
                } else {
                    j = vz4.e;
                }
                s05 s05Var = new s05(j);
                Boolean bool = madVar.f;
                lg3 lg3Var2 = new lg3(bool != null ? bool.booleanValue() : false);
                xhyVar = madVar.g;
                if (xhyVar == null) {
                    i = -1;
                } else {
                    i = dkr.c[xhyVar.ordinal()];
                }
                switch (i) {
                    case 1:
                        yhyVar = yhy.c;
                        break;
                    case 2:
                        yhyVar = yhy.g;
                        break;
                    case 3:
                        yhyVar = yhy.h;
                        break;
                    case 4:
                        yhyVar = yhy.d;
                        break;
                    case 5:
                        yhyVar = yhy.e;
                        break;
                    case 6:
                        yhyVar = yhy.f;
                        break;
                    default:
                        yhyVar = yhy.c;
                        break;
                }
                return new fjk(sudVar2, s05Var, cdxVar, rl9Var, ml9Var, lg3Var, lg3Var2, yhyVar, null, null);
            }
            b5c[] b5cVarArr3 = {yg8.C(p9d.ClusterCount.getKey())};
            y4c y4cVar3 = new y4c("to-string");
            y4cVar3.a(b5cVarArr3[0]);
            sudVar = new sud((Value) y4cVar3.c());
        }
        sudVar2 = sudVar;
        cdx cdxVar2 = new cdx(a.c("AllTrails Aeonik Medium"));
        d = madVar.c;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 13.0d;
        }
        rl9 rl9Var2 = new rl9(dDoubleValue);
        list = madVar.d;
        if (list == null) {
            list = y9a.b;
        }
        ml9 ml9Var2 = new ml9(list);
        lg3 lg3Var3 = new lg3(madVar.e.booleanValue());
        vz4Var = madVar.b;
        if (vz4Var != null) {
            j = vz4Var.a;
        } else {
            j = vz4.e;
        }
        s05 s05Var2 = new s05(j);
        Boolean bool2 = madVar.f;
        lg3 lg3Var4 = new lg3(bool2 != null ? bool2.booleanValue() : false);
        xhyVar = madVar.g;
        if (xhyVar == null) {
            i = -1;
        } else {
            i = dkr.c[xhyVar.ordinal()];
        }
        switch (i) {
            case 1:
                yhyVar = yhy.c;
                break;
            case 2:
                yhyVar = yhy.g;
                break;
            case 3:
                yhyVar = yhy.h;
                break;
            case 4:
                yhyVar = yhy.d;
                break;
            case 5:
                yhyVar = yhy.e;
                break;
            case 6:
                yhyVar = yhy.f;
                break;
            default:
                yhyVar = yhy.c;
                break;
        }
        return new fjk(sudVar2, s05Var2, cdxVar2, rl9Var2, ml9Var2, lg3Var3, lg3Var4, yhyVar, null, null);
    }

    public static final void d(Object[] objArr, y3e y3eVar, rk5 rk5Var, int i) {
        y3eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-141429875);
        isg.n(Arrays.copyOf(objArr, objArr.length), new ezj(y3eVar, ((toj) wceVar.a).f, null, (byte) 3), wceVar);
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new w41(objArr, y3eVar, i, (byte) 5);
    }

    public static final cso d0(d9d d9dVar, rk5 rk5Var) {
        d9dVar.getClass();
        float f = d9dVar.c;
        if (f < 0.0f) {
            f = 0.0f;
        }
        float fA0 = cn1.a0(f, rk5Var);
        float f2 = d9dVar.d;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        float fA1 = cn1.a0(f2, rk5Var);
        float f3 = d9dVar.e;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        float fA2 = cn1.a0(f3, rk5Var);
        float f4 = d9dVar.b;
        return new cso(cn1.a0(f4 >= 0.0f ? f4 : 0.0f, rk5Var), fA0, fA1, fA2);
    }

    public static final void e(dhm dhmVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-958397559);
        int i2 = i | (wceVar.h(dhmVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            mok mokVarC = rj3.c(jy9.c, false);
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
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            zfx.b.getClass();
            o7l o7lVarN = yg8.n(l7lVar, jD, pwt.b(y29.n));
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarN, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            e78.d(wceVar, phw.g(l7lVar, f));
            String str = dhmVar.c;
            if (str == null) {
                wceVar.F0(1569039008);
                wceVar.w(false);
            } else {
                r(str, yjx.h(1569039009, R.string.navigator_mtac_image_content_description, wceVar), phw.n(l7lVar, 64.0f), wceVar, 384);
                wceVar.w(false);
            }
            float f2 = y29.E;
            e78.d(wceVar, phw.g(l7lVar, f2));
            vlf.u.y(dhmVar.b, null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 994);
            e78.d(wceVar, phw.g(l7lVar, f2));
            s(dhmVar.d, dhmVar.e, phw.e(l7lVar, 1.0f), wceVar, 384);
            e78.d(wceVar, phw.g(l7lVar, f));
            e78.d(wceVar, phw.g(l7lVar, f2));
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            jy9Var.E(new bpy(R.string.navigator_mtac_mark_completed), null, function0, o7lVarE, null, false, false, null, bx8.s, 0, 0, wceVar, ((i2 << 3) & 896) | 3120, 3824);
            wceVar = wceVar;
            float f3 = y29.C;
            jy9Var.B(new bpy(R.string.navigator_mtac_no_thanks), null, function1, ut3.J0(jwo.e(l7lVar, f3, wceVar, l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, f3, 7), null, false, false, null, 0, 0, wceVar, (i2 & 896) | 48, 4080);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) dhmVar, (Object) function0, (Object) function1, i, (byte) 12);
        }
    }

    public static String e0(double d) {
        return u.h("DownloadSizeMb(value=", d, ")");
    }

    public static final void f(dhm dhmVar, Function0 function0, Function1 function1, Function0 function2, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1264152401);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(dhmVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        byte b = 1;
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z = dhmVar != null;
            pk5 pk5Var = qk5.a;
            if (z) {
                wceVar.F0(2091209740);
                boolean z2 = (i2 & 896) == 256;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == pk5Var) {
                    objO0 = new ksk(function1, (byte) 29);
                    wceVar.R0(objO0);
                }
                yg8.b(0, 1, wceVar, (Function0) objO0, false);
                wceVar.w(false);
            } else {
                wceVar.F0(2091368305);
                wceVar.w(false);
            }
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(dhmVar, vlf.t);
                wceVar.R0(objO1);
            }
            uhl uhlVar = (uhl) objO1;
            boolean z3 = (i2 & 14) == 4;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new rhm(dhmVar, uhlVar, null, b2);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, dhmVar, (Function2) objO2);
            int i3 = i2 & 896;
            boolean z4 = i3 == 256;
            Object objO3 = wceVar.o0();
            if (z4 || objO3 == pk5Var) {
                objO3 = new qhm(function1, b2);
                wceVar.R0(objO3);
            }
            Function0 function3 = (Function0) objO3;
            b2 = i3 == 256 ? (byte) 1 : (byte) 0;
            Object objO4 = wceVar.o0();
            if (b2 != 0 || objO4 == pk5Var) {
                objO4 = new qhm(function1, b);
                wceVar.R0(objO4);
            }
            c5q.e(z, null, 0.0f, true, function3, (Function0) objO4, szr.K(-1559737955, wceVar, new kfm(uhlVar, function2, function0, function1)), wceVar, 1575936, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new omg((Object) dhmVar, function0, (Object) function1, function2, i, (byte) 14);
        }
    }

    public static int f0(rd50 rd50Var) {
        int iO = rd50Var.o();
        if (rd50Var.o() == 1684108385) {
            rd50Var.k(8);
            int i = iO - 16;
            if (i == 1) {
                return rd50Var.t();
            }
            if (i == 2) {
                return rd50Var.x();
            }
            if (i == 3) {
                return rd50Var.v();
            }
            if (i == 4 && (rd50Var.a[rd50Var.b] & 128) == 0) {
                return rd50Var.w();
            }
        }
        uwm.T("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x02ec  */
    public static final void g(pdo pdoVar, int i, rk5 rk5Var, int i2) {
        pdo pdoVar2;
        float f;
        qa0 qa0Var;
        final gx8 gx8Var;
        pk5 pk5Var;
        boolean zI;
        Object objO0;
        gx8 gx8Var2 = gx8.f;
        gx8 gx8Var3 = gx8.j;
        vlf vlfVar = vlf.t;
        pdoVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1328721614);
        int i3 = i2 | (wceVar.h(pdoVar) ? 4 : 2) | (wceVar.f(i) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar).g, wceVar);
            bx9 bx9Var = AndroidCompositionLocals_androidKt.a;
            float f2 = ((Configuration) wceVar.n(bx9Var)).screenWidthDp;
            float f3 = ((Configuration) wceVar.n(bx9Var)).screenHeightDp;
            float fM10getAccessibleSizeD9Ej5fM = a8g.SMALL.m10getAccessibleSizeD9Ej5fM() + 60.0f;
            zfx.b.getClass();
            float f4 = y29.I;
            float f5 = f2 - 32.0f;
            float fA = ((((f3 - fM10getAccessibleSizeD9Ej5fM) - (((gogVarJ.a() + f4) + 72.0f) + 2.0f)) * 0.5f) + fM10getAccessibleSizeD9Ej5fM) - (f5 / 2.0f);
            odo odoVar = odo.INSTANCE;
            boolean zEquals = pdoVar.equals(odoVar);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objO1 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO1 == pk5Var2) {
                objO1 = pdoVar.equals(odoVar) ? ndo.INSTANCE : odoVar;
                wceVar.R0(objO1);
            }
            pdo pdoVar3 = (pdo) objO1;
            boolean z2 = i4 == 4;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var2) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            boolean z3 = i4 == 4;
            Object objO3 = wceVar.o0();
            if (z3 || objO3 == pk5Var2) {
                objO3 = b.d(Boolean.TRUE, vlfVar);
                wceVar.R0(objO3);
            }
            uhl uhlVar2 = (uhl) objO3;
            boolean zH = wceVar.h(uhlVar) | wceVar.h(uhlVar2);
            Object objO4 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO4 == pk5Var2) {
                objO4 = new pu7(uhlVar, uhlVar2, continuation, b);
                wceVar.R0(objO4);
            }
            isg.k(wceVar, pdoVar, (Function2) objO4);
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            if (zEquals || !((Boolean) uhlVar2.getValue()).booleanValue()) {
                f = 1.0f;
                qa0Var = qa0Var2;
                wceVar.F0(-2064294774);
                wceVar.w(false);
            } else {
                wceVar.F0(-2064658993);
                qa0Var = qa0Var2;
                f = 1.0f;
                uwm.f(fA, f5, Boolean.TRUE, 300, wceVar, 27654, 0);
                wceVar = wceVar;
                wceVar.w(false);
            }
            ka3 ka3Var2 = jy9.j;
            fk3 fk3Var = fk3.a;
            o7l o7lVarJ0 = ut3.J0(phw.e(fk3Var.a(l7lVar, ka3Var2), f), 0.0f, 0.0f, 0.0f, ln1.s0(wceVar, i) + gogVarJ.a() + f4, 7);
            mok mokVarC2 = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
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
            o7l o7lVarN = phw.n(l7lVar, 72.0f);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            ka3 ka3Var3 = jy9.g;
            o7l o7lVarM = uq50.m(fk3Var.a(o7lVarI, ka3Var3), 2.0f, py8.d.d(wceVar), owtVar);
            mok mokVarC3 = rj3.c(ka3Var3, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarM);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(r26);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC3, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            if (Intrinsics.f(pdoVar3, odoVar)) {
                mx8 mx8Var = mx8.a;
                gx8Var = gx8Var3;
            } else {
                mx8 mx8Var2 = mx8.a;
                gx8Var = gx8Var2;
            }
            pdoVar2 = pdoVar;
            final gx8 gx8Var4 = Intrinsics.f(pdoVar2, odoVar) ? gx8Var3 : gx8Var2;
            boolean z4 = !((Boolean) uhlVar.getValue()).booleanValue();
            ipa ipaVar = ipa.b;
            j210 j210VarO0 = uq50.o0(600, 0, null, 6);
            boolean zI2 = wceVar.i(zEquals);
            Object objO5 = wceVar.o0();
            if (zI2) {
                pk5Var = pk5Var2;
            } else {
                pk5Var = pk5Var2;
                if (objO5 == pk5Var) {
                }
                w1b w1bVarQ = bpa.q(j210VarO0, (Function1) objO5);
                final byte b2 = 0;
                gh5 gh5VarK = szr.K(-255905124, wceVar, new y3e() { // from class: kdo
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b3 = b2;
                        x8g x8gVar = gx8Var;
                        od1 od1Var = (od1) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        switch (b3) {
                            case 0:
                                od1Var.getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    f6j.m(x8gVar, null, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                od1Var.getClass();
                                wce wceVar3 = (wce) rk5Var2;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    f6j.m(x8gVar, null, wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                });
                pk5 pk5Var3 = pk5Var;
                j740.g(z4, null, ipaVar, w1bVarQ, "ShutterOutgoing", gh5VarK, wceVar, 221184, 2);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                j210 j210VarO1 = uq50.o0(600, 0, null, 6);
                zI = wceVar.i(zEquals);
                objO0 = wceVar.o0();
                if (zI || objO0 == pk5Var3) {
                    objO0 = new vj2(zEquals, (byte) 12);
                    wceVar.R0(objO0);
                }
                final byte b3 = 1;
                j740.g(zBooleanValue, null, bpa.m(j210VarO1, (Function1) objO0), w1b.b, "ShutterIncoming", szr.K(-1879197421, wceVar, new y3e() { // from class: kdo
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        byte b4 = b3;
                        x8g x8gVar = gx8Var4;
                        od1 od1Var = (od1) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        switch (b4) {
                            case 0:
                                od1Var.getClass();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    f6j.m(x8gVar, null, wceVar2, 0);
                                } else {
                                    wceVar2.w0();
                                }
                                break;
                            default:
                                od1Var.getClass();
                                wce wceVar3 = (wce) rk5Var2;
                                if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                    f6j.m(x8gVar, null, wceVar3, 0);
                                } else {
                                    wceVar3.w0();
                                }
                                break;
                        }
                        return Unit.a;
                    }
                }), wceVar, 221184, 2);
                jwo.r(wceVar, true, true, true);
            }
            objO5 = new vj2(zEquals, (byte) 11);
            wceVar.R0(objO5);
            w1b w1bVarQ2 = bpa.q(j210VarO0, (Function1) objO5);
            final byte b4 = 0;
            gh5 gh5VarK2 = szr.K(-255905124, wceVar, new y3e() { // from class: kdo
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b5 = b4;
                    x8g x8gVar = gx8Var;
                    od1 od1Var = (od1) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    switch (b5) {
                        case 0:
                            od1Var.getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                f6j.m(x8gVar, null, wceVar2, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            od1Var.getClass();
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                f6j.m(x8gVar, null, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            });
            pk5 pk5Var4 = pk5Var;
            j740.g(z4, null, ipaVar, w1bVarQ2, "ShutterOutgoing", gh5VarK2, wceVar, 221184, 2);
            boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
            j210 j210VarO2 = uq50.o0(600, 0, null, 6);
            zI = wceVar.i(zEquals);
            objO0 = wceVar.o0();
            if (zI) {
                objO0 = new vj2(zEquals, (byte) 12);
                wceVar.R0(objO0);
            } else {
                objO0 = new vj2(zEquals, (byte) 12);
                wceVar.R0(objO0);
            }
            final byte b5 = 1;
            j740.g(zBooleanValue2, null, bpa.m(j210VarO2, (Function1) objO0), w1b.b, "ShutterIncoming", szr.K(-1879197421, wceVar, new y3e() { // from class: kdo
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    byte b6 = b5;
                    x8g x8gVar = gx8Var4;
                    od1 od1Var = (od1) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    switch (b6) {
                        case 0:
                            od1Var.getClass();
                            wce wceVar2 = (wce) rk5Var2;
                            if (wceVar2.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                f6j.m(x8gVar, null, wceVar2, 0);
                            } else {
                                wceVar2.w0();
                            }
                            break;
                        default:
                            od1Var.getClass();
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                                f6j.m(x8gVar, null, wceVar3, 0);
                            } else {
                                wceVar3.w0();
                            }
                            break;
                    }
                    return Unit.a;
                }
            }), wceVar, 221184, 2);
            jwo.r(wceVar, true, true, true);
        } else {
            pdoVar2 = pdoVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(pdoVar2, i, i2, (byte) 23);
        }
    }

    public static pu30 g0(int i, String str, rd50 rd50Var, boolean z, boolean z2) {
        int iF0 = f0(rd50Var);
        if (z2) {
            iF0 = Math.min(1, iF0);
        }
        if (iF0 >= 0) {
            return z ? new uu30(str, null, o160.v(Integer.toString(iF0))) : new nu30("und", str, Integer.toString(iF0));
        }
        uwm.T("MetadataUtil", "Failed to parse uint8 attribute: ".concat(gm3.f(i)));
        return null;
    }

    public static final void h(e1i e1iVar, tfg tfgVar, lse lseVar, mmu mmuVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-48751831);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(e1iVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(lseVar) : wceVar.j(lseVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(mmuVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            zfx.b.getClass();
            float f = y29.G;
            float f2 = y29.D;
            cso csoVar = new cso(f, f2, f, f2);
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && wceVar.j(lseVar))) | ((i2 & 7168) == 2048);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new qks(tfgVar, lseVar, mmuVar, (byte) 8);
                wceVar.R0(objO0);
            }
            p45.d(null, e1iVar, csoVar, null, null, null, false, null, (Function1) objO0, wceVar, (i2 << 3) & SyslogConstants.LOG_ALERT, 505);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) e1iVar, (Object) tfgVar, (Object) lseVar, (Object) mmuVar, i, (byte) 3);
        }
    }

    public static uu30 h0(int i, String str, rd50 rd50Var) {
        int iO = rd50Var.o();
        if (rd50Var.o() == 1684108385 && iO >= 22) {
            rd50Var.k(10);
            int iX = rd50Var.x();
            if (iX > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append(iX);
                String string = sb.toString();
                int iX2 = rd50Var.x();
                if (iX2 > 0) {
                    string = string + "/" + iX2;
                }
                return new uu30(str, null, o160.v(string));
            }
        }
        uwm.T("MetadataUtil", "Failed to parse index/count attribute: ".concat(gm3.f(i)));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0233  */
    /* JADX WARN: Code duplicated, block: B:104:0x0240  */
    /* JADX WARN: Code duplicated, block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099 A[PHI: r12
  0x0099: PHI (r12v26 int) = (r12v0 int), (r12v5 int), (r12v6 int) binds: [B:53:0x0097, B:63:0x00af, B:62:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:57:0x009e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f9  */
    public static final void i(final int i, final cpy cpyVar, final cpy cpyVar2, final cpy cpyVar3, o7l o7lVar, final Function0 function0, adt adtVar, float f, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        cpy cpyVar4;
        o7l o7lVar2;
        int i5;
        int i6;
        int iOrdinal;
        int i7;
        float f2;
        int i8;
        boolean z;
        final o7l o7lVar3;
        final adt adtVar2;
        final float f3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        adt adtVar3;
        vuh vuhVar;
        int i9;
        l7l l7lVar2;
        boolean z2;
        int i10;
        cpyVar.getClass();
        cpyVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1201212200);
        if ((i2 & 6) == 0) {
            i4 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(cpyVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            cpyVar4 = cpyVar2;
            i4 |= wceVar.h(cpyVar4) ? 256 : 128;
        } else {
            cpyVar4 = cpyVar2;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar.h(cpyVar3) ? 2048 : 1024;
        }
        int i11 = i3 & 16;
        if (i11 == 0) {
            if ((i2 & 24576) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar.h(o7lVar2) ? 16384 : 8192;
            }
            if ((196608 & i2) != 0) {
                if (wceVar.j(function0)) {
                    i10 = 131072;
                } else {
                    i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i4 |= i10;
            }
            i5 = i3 & 64;
            i6 = 1572864;
            if (i5 == 0) {
                i4 |= i6;
            } else if ((1572864 & i2) == 0) {
                if (adtVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = adtVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((12582912 & i2) == 0) {
                    f2 = f;
                    if (wceVar.e(f2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((4793491 & i4) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar.t0(i4 & 1, z)) {
                    l7lVar = l7l.b;
                    if (i11 != 0) {
                        o7lVar4 = l7lVar;
                    } else {
                        o7lVar4 = o7lVar2;
                    }
                    if (i5 != 0) {
                        adtVar3 = adt.Primary;
                    } else {
                        adtVar3 = adtVar;
                    }
                    if (i7 != 0) {
                        f2 = 96.0f;
                    } else {
                        f2 = f2;
                    }
                    o7l o7lVarF0 = ut3.F0(o7lVar4, 32.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarF0);
                    jk5.j0.getClass();
                    vuhVar = ik5.b;
                    wceVar.J0();
                    i9 = i4;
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
                    oo3.h(cn3.o0(i, wceVar, i9 & 14), null, phw.v(phw.r(ut3.J0(l7lVar, 0.0f, 64.0f, 0.0f, 0.0f, 13), f2), 3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                    vlf vlfVar = vlf.u;
                    vlfVar.y(cpyVar, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, ((i9 >> 3) & 14) | 24624, 0, 1000);
                    o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                    mx8 mx8Var = zfx.a;
                    vlfVar.C(cpyVar4, tiy.Size200, o7lVarJ0, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i9 >> 6) & 14) | 432, 0, 968);
                    wceVar = wceVar;
                    if (cpyVar3 == null) {
                        wceVar.F0(1356843348);
                        wceVar.w(false);
                        l7lVar2 = l7lVar;
                        z2 = true;
                    } else {
                        wceVar.F0(1356843349);
                        l7lVar2 = l7lVar;
                        int i12 = i9 >> 9;
                        z2 = true;
                        a3j.n(cpyVar3, adtVar3, function0, ut3.J0(l7lVar2, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar, (i12 & 896) | (i12 & 14) | 3072 | ((i9 >> 15) & SyslogConstants.LOG_ALERT), 0);
                        wceVar.w(false);
                    }
                    jwo.t(l7lVar2, 24.0f, wceVar, z2);
                    o7lVar3 = o7lVar4;
                    adtVar2 = adtVar3;
                } else {
                    wceVar.w0();
                    o7lVar3 = o7lVar2;
                    adtVar2 = adtVar;
                }
                f3 = f2;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: ddt
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            f6j.i(i, cpyVar, cpyVar2, cpyVar3, o7lVar3, function0, adtVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                            return Unit.a;
                        }
                    };
                }
            }
            i4 |= 12582912;
            f2 = f;
            if ((4793491 & i4) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i11 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    adtVar3 = adt.Primary;
                } else {
                    adtVar3 = adtVar;
                }
                if (i7 != 0) {
                    f2 = 96.0f;
                } else {
                    f2 = f2;
                }
                o7l o7lVarF1 = ut3.F0(o7lVar4, 32.0f);
                x05 x05VarA2 = v05.a(al6.d, jy9.p, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarF1);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                i9 = i4;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA2, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                oo3.h(cn3.o0(i, wceVar, i9 & 14), null, phw.v(phw.r(ut3.J0(l7lVar, 0.0f, 64.0f, 0.0f, 0.0f, 13), f2), 3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                vlf vlfVar2 = vlf.u;
                vlfVar2.y(cpyVar, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, ((i9 >> 3) & 14) | 24624, 0, 1000);
                o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                mx8 mx8Var2 = zfx.a;
                vlfVar2.C(cpyVar4, tiy.Size200, o7lVarJ1, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i9 >> 6) & 14) | 432, 0, 968);
                wceVar = wceVar;
                if (cpyVar3 == null) {
                    wceVar.F0(1356843348);
                    wceVar.w(false);
                    l7lVar2 = l7lVar;
                    z2 = true;
                } else {
                    wceVar.F0(1356843349);
                    l7lVar2 = l7lVar;
                    int i13 = i9 >> 9;
                    z2 = true;
                    a3j.n(cpyVar3, adtVar3, function0, ut3.J0(l7lVar2, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar, (i13 & 896) | (i13 & 14) | 3072 | ((i9 >> 15) & SyslogConstants.LOG_ALERT), 0);
                    wceVar.w(false);
                }
                jwo.t(l7lVar2, 24.0f, wceVar, z2);
                o7lVar3 = o7lVar4;
                adtVar2 = adtVar3;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                adtVar2 = adtVar;
            }
            f3 = f2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ddt
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f6j.i(i, cpyVar, cpyVar2, cpyVar3, o7lVar3, function0, adtVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 24576;
        o7lVar2 = o7lVar;
        if ((196608 & i2) != 0) {
            if (wceVar.j(function0)) {
                i10 = 131072;
            } else {
                i10 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i4 |= i10;
        }
        i5 = i3 & 64;
        i6 = 1572864;
        if (i5 == 0) {
            i4 |= i6;
        } else if ((1572864 & i2) == 0) {
            if (adtVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = adtVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i6 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i6 = 524288;
            }
            i4 |= i6;
        }
        i7 = i3 & 128;
        if (i7 != 0) {
            if ((12582912 & i2) == 0) {
                f2 = f;
                if (wceVar.e(f2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((4793491 & i4) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i4 & 1, z)) {
                l7lVar = l7l.b;
                if (i11 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                if (i5 != 0) {
                    adtVar3 = adt.Primary;
                } else {
                    adtVar3 = adtVar;
                }
                if (i7 != 0) {
                    f2 = 96.0f;
                } else {
                    f2 = f2;
                }
                o7l o7lVarF3 = ut3.F0(o7lVar4, 32.0f);
                x05 x05VarA3 = v05.a(al6.d, jy9.p, wceVar, 48);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF4 = e78.F(wceVar, o7lVarF3);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                i9 = i4;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA3, ik5.g);
                h7z.f(wceVar, q2qVarP3, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode3), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF4, ik5.d);
                oo3.h(cn3.o0(i, wceVar, i9 & 14), null, phw.v(phw.r(ut3.J0(l7lVar, 0.0f, 64.0f, 0.0f, 0.0f, 13), f2), 3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
                vlf vlfVar3 = vlf.u;
                vlfVar3.y(cpyVar, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, ((i9 >> 3) & 14) | 24624, 0, 1000);
                o7l o7lVarJ2 = ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                mx8 mx8Var3 = zfx.a;
                vlfVar3.C(cpyVar4, tiy.Size200, o7lVarJ2, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i9 >> 6) & 14) | 432, 0, 968);
                wceVar = wceVar;
                if (cpyVar3 == null) {
                    wceVar.F0(1356843348);
                    wceVar.w(false);
                    l7lVar2 = l7lVar;
                    z2 = true;
                } else {
                    wceVar.F0(1356843349);
                    l7lVar2 = l7lVar;
                    int i14 = i9 >> 9;
                    z2 = true;
                    a3j.n(cpyVar3, adtVar3, function0, ut3.J0(l7lVar2, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar, (i14 & 896) | (i14 & 14) | 3072 | ((i9 >> 15) & SyslogConstants.LOG_ALERT), 0);
                    wceVar.w(false);
                }
                jwo.t(l7lVar2, 24.0f, wceVar, z2);
                o7lVar3 = o7lVar4;
                adtVar2 = adtVar3;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
                adtVar2 = adtVar;
            }
            f3 = f2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: ddt
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        f6j.i(i, cpyVar, cpyVar2, cpyVar3, o7lVar3, function0, adtVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 12582912;
        f2 = f;
        if ((4793491 & i4) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i4 & 1, z)) {
            l7lVar = l7l.b;
            if (i11 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            if (i5 != 0) {
                adtVar3 = adt.Primary;
            } else {
                adtVar3 = adtVar;
            }
            if (i7 != 0) {
                f2 = 96.0f;
            } else {
                f2 = f2;
            }
            o7l o7lVarF5 = ut3.F0(o7lVar4, 32.0f);
            x05 x05VarA4 = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, o7lVarF5);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            i9 = i4;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA4, ik5.g);
            h7z.f(wceVar, q2qVarP4, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode4), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF6, ik5.d);
            oo3.h(cn3.o0(i, wceVar, i9 & 14), null, phw.v(phw.r(ut3.J0(l7lVar, 0.0f, 64.0f, 0.0f, 0.0f, 13), f2), 3), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            vlf vlfVar4 = vlf.u;
            vlfVar4.y(cpyVar, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, ((i9 >> 3) & 14) | 24624, 0, 1000);
            o7l o7lVarJ3 = ut3.J0(l7lVar, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            mx8 mx8Var4 = zfx.a;
            vlfVar4.C(cpyVar4, tiy.Size200, o7lVarJ3, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i9 >> 6) & 14) | 432, 0, 968);
            wceVar = wceVar;
            if (cpyVar3 == null) {
                wceVar.F0(1356843348);
                wceVar.w(false);
                l7lVar2 = l7lVar;
                z2 = true;
            } else {
                wceVar.F0(1356843349);
                l7lVar2 = l7lVar;
                int i15 = i9 >> 9;
                z2 = true;
                a3j.n(cpyVar3, adtVar3, function0, ut3.J0(l7lVar2, 0.0f, 24.0f, 0.0f, 0.0f, 13), wceVar, (i15 & 896) | (i15 & 14) | 3072 | ((i9 >> 15) & SyslogConstants.LOG_ALERT), 0);
                wceVar.w(false);
            }
            jwo.t(l7lVar2, 24.0f, wceVar, z2);
            o7lVar3 = o7lVar4;
            adtVar2 = adtVar3;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            adtVar2 = adtVar;
        }
        f3 = f2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ddt
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f6j.i(i, cpyVar, cpyVar2, cpyVar3, o7lVar3, function0, adtVar2, f3, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static uu30 i0(int i, String str, rd50 rd50Var) {
        int iO = rd50Var.o();
        if (rd50Var.o() == 1684108385) {
            rd50Var.k(8);
            return new uu30(str, null, o160.v(rd50Var.a(iO - 16)));
        }
        uwm.T("MetadataUtil", "Failed to parse text attribute: ".concat(gm3.f(i)));
        return null;
    }

    public static final void j(tfg tfgVar, lse lseVar, e1i e1iVar, umu umuVar, anu anuVar, mmu mmuVar, rk5 rk5Var, int i) {
        int i2;
        e1i e1iVar2;
        pk5 pk5Var;
        List list = tfgVar.b;
        lseVar.getClass();
        e1iVar.getClass();
        mmuVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1113804394);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(lseVar) : wceVar.j(lseVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            e1iVar2 = e1iVar;
            i2 |= wceVar.h(e1iVar2) ? 256 : 128;
        } else {
            e1iVar2 = e1iVar;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(umuVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(anuVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(mmuVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (!wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            wceVar.w0();
        } else if (umuVar.f && list.isEmpty()) {
            wceVar.F0(-1570271825);
            k(wceVar, 0);
            wceVar.w(false);
        } else if (list.isEmpty()) {
            wceVar.F0(-1570183134);
            int i3 = 458752 & i2;
            boolean z = i3 == 131072;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                pk5Var = pk5Var2;
                objO0 = new vau(0, mmuVar, mmu.class, "onNullStateClick", "onNullStateClick()V", 0, HttpConstants.CR);
                wceVar.R0(objO0);
            } else {
                pk5Var = pk5Var2;
            }
            dfh dfhVar = (dfh) objO0;
            boolean z2 = i3 == 131072;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                vau vauVar = new vau(0, mmuVar, mmu.class, "onPlusUpsellNullStateClick", "onPlusUpsellNullStateClick()V", 0, (byte) 14);
                wceVar.R0(vauVar);
                objO1 = vauVar;
            }
            vzd.g(anuVar, (Function0) dfhVar, (Function0) ((dfh) objO1), wceVar, (i2 >> 12) & 14);
            wceVar.w(false);
        } else {
            wceVar.F0(-1569942388);
            int i4 = i2 >> 6;
            int i5 = i2 << 3;
            h(e1iVar2, tfgVar, lseVar, mmuVar, wceVar, (i4 & 7168) | (i5 & 896) | (i4 & 14) | (i5 & SyslogConstants.LOG_ALERT));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr((Object) tfgVar, (Object) lseVar, (Object) e1iVar, (Object) umuVar, (Object) anuVar, (Object) mmuVar, i, (byte) 14);
        }
    }

    public static final void k(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-570916445);
        if (wceVar.t0(i & 1, i != 0)) {
            zfx.b.getClass();
            float f = y29.D;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13));
            jy9 jy9Var = al6.f;
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(l7lVar, f2, 0.0f, 2);
            x05 x05VarA = v05.a(jy9Var, jy9.p, wceVar, 54);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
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
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            elvVar.D(ax8.o, null, null, n8g.Medium, null, wceVar, 3120, 20);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.saved_parks_search_null_state_title), ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1000);
            vlfVar.I(new bpy(R.string.saved_parks_search_null_state_description), ut3.J0(l7lVar, 0.0f, y29.C, 0.0f, 0.0f, 13), new uhy(3), null, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 1000);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lus(i, (byte) 11);
        }
    }

    public static final void l(w2w w2wVar, float f, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        boolean z;
        e3o e3oVar = e3o.u;
        w2wVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1463791167);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar2.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.f(w2wVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarA = fk3Var.a(l7l.b, jy9.j);
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(o7lVarA, 0.0f, 0.0f, 0.0f, f + y29.G, 7);
            int i4 = x2w.a[w2wVar.ordinal()];
            pk5 pk5Var = qk5.a;
            if (i4 == 1) {
                bpy bpyVarH = yjx.h(1000051785, R.string.share_memory_saved_to_phone, wceVar2);
                c39 c39Var = c39.LONG;
                boolean z2 = true;
                bpy bpyVar = new bpy(R.string.share_memory_open);
                int i5 = i2 & 7168;
                boolean z3 = i5 == 2048;
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == pk5Var) {
                    objO0 = new jrr(function1, (byte) 23);
                    wceVar2.R0(objO0);
                }
                Function0 function0 = (Function0) objO0;
                if (i5 != 2048) {
                    z2 = false;
                }
                Object objO1 = wceVar2.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new jrr(function1, (byte) 24);
                    wceVar2.R0(objO1);
                }
                e3oVar.g(bpyVarH, function0, o7lVarJ0, c39Var, null, null, bpyVar, null, null, (Function0) objO1, null, false, wceVar2, 3072, 0, 3504);
                wceVar = wceVar2;
                wceVar.w(false);
            } else if (i4 == 2) {
                bpy bpyVarH2 = yjx.h(1000536749, R.string.copied, wceVar2);
                c39 c39Var2 = c39.SHORT;
                z = (i2 & 7168) == 2048;
                Object objO2 = wceVar2.o0();
                if (z || objO2 == pk5Var) {
                    objO2 = new jrr(function1, (byte) 25);
                    wceVar2.R0(objO2);
                }
                e3oVar.g(bpyVarH2, (Function0) objO2, o7lVarJ0, c39Var2, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            } else if (i4 == 3) {
                bpy bpyVarH3 = yjx.h(1000838906, R.string.share_copied_to_clipboard, wceVar2);
                c39 c39Var3 = c39.SHORT;
                z = (i2 & 7168) == 2048;
                Object objO3 = wceVar2.o0();
                if (z || objO3 == pk5Var) {
                    objO3 = new jrr(function1, (byte) 26);
                    wceVar2.R0(objO3);
                }
                e3oVar.g(bpyVarH3, (Function0) objO3, o7lVarJ0, c39Var3, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                if (i4 != 4) {
                    throw yjx.p(wceVar2, -2045951311, false);
                }
                bpy bpyVarH4 = yjx.h(1001158361, R.string.message_cannot_share_photo, wceVar2);
                c39 c39Var4 = c39.LONG;
                z = (i2 & 7168) == 2048;
                Object objO4 = wceVar2.o0();
                if (z || objO4 == pk5Var) {
                    objO4 = new jrr(function1, (byte) 27);
                    wceVar2.R0(objO4);
                }
                e3oVar.f(bpyVarH4, (Function0) objO4, o7lVarJ0, c39Var4, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wceVar = wceVar2;
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Enum) w2wVar, f, function1, i, (byte) 7);
        }
    }

    public static final void m(x8g x8gVar, o7l o7lVar, rk5 rk5Var, int i) {
        x8g x8gVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(827915565);
        int i2 = (wceVar.h(x8gVar) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.A;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = yg8.n(phw.n(ut3.F0(l7lVar, f), y29.J), py8.d.d(wceVar), pwt.a);
            mok mokVarC = rj3.c(jy9.g, false);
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
            x8gVar2 = x8gVar;
            ofj.p.o(x8gVar2, null, null, m8g.Large, null, wceVar, (i2 & 14) | 3120, 20);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            x8gVar2 = x8gVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(x8gVar2, o7lVar, i, (byte) 26);
        }
    }

    public static final void n(ez20 ez20Var, o7l o7lVar, rk5 rk5Var, int i) {
        ez20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1332172008);
        int i2 = (wceVar.h(ez20Var) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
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
            apy apyVar = ez20Var.a;
            uiy uiyVar = uiy.Size50;
            o29 o29Var = o29.d;
            vlfVar.I(apyVar, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            rj3.a(phw.g(phw.r(yg8.n(l7l.b, hz8.d.d(wceVar), bb20.k), 1.0f), y29.C), wceVar, 0);
            vlfVar.I(ez20Var.b, null, null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(ez20Var, o7lVar, i, (byte) 6);
        }
    }

    public static final void o(qbx qbxVar, boolean z, Function0 function0, Function1 function1, Function0 function2, Function1 function3, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(802339159);
        int i2 = i | (wceVar.h(qbxVar) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(-619036915, wceVar, new ibx(o7lVar, function3, qbxVar, function0, function2, z, function1)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ibx(qbxVar, z, function0, function1, function2, function3, o7lVar, i);
        }
    }

    public static final void p(tfg tfgVar, cpy cpyVar, Function1 function1, Function0 function0, Function1 function2, Function0 function3, rk5 rk5Var, int i) {
        qbx qbxVar;
        int i2;
        tfg tfgVar2 = tfgVar;
        function0.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-411301343);
        byte b = 2;
        int i3 = i | (wceVar.h(tfgVar2) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.g(5000L) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function0) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i3 & 1, (599187 & i3) != 599186)) {
            qbx qbxVarS = z7j.S(wceVar, tfgVar2.b.size());
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new qtw((byte) 15);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            Unit unit = Unit.a;
            int i4 = i3 & 7168;
            boolean zH = wceVar.h(uhlVar) | (i4 == 2048);
            Object objO1 = wceVar.o0();
            Continuation continuation = null;
            if (zH || objO1 == pk5Var) {
                objO1 = new pe7(b, uhlVar, continuation, function1);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
            boolean zH2 = wceVar.h(qbxVarS) | ((i3 & 14) == 4) | (i4 == 2048);
            Object objO2 = wceVar.o0();
            if (zH2 || objO2 == pk5Var) {
                k3v k3vVar = new k3v(qbxVarS, tfgVar, function1, continuation, (byte) 17);
                qbxVar = qbxVarS;
                tfgVar2 = tfgVar;
                i2 = i3;
                wceVar.R0(k3vVar);
                objO2 = k3vVar;
            } else {
                i2 = i3;
                qbxVar = qbxVarS;
            }
            isg.m(qbxVar, tfgVar2, (Function2) objO2, wceVar);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = b.a(0.0f);
                wceVar.R0(objO3);
            }
            fqw fqwVar = (fqw) objO3;
            zfx.b.getClass();
            j42 j42Var = new j42(y29.D, true, new b31((byte) 25));
            ia3 ia3Var = jy9.p;
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = o41.Z(phw.d(l7lVar, 1.0f));
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarZ);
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
            String strD0 = uq50.d0(wceVar, R.string.yir_story_carousel_previous_page_action);
            String strD1 = uq50.d0(wceVar, R.string.yir_story_carousel_next_page_action);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            vu9 vu9Var = wu9.c;
            qbx qbxVar2 = qbxVar;
            vzd.j(qbxVar2, function0, strD0, strD1, new uvh(1.0f, true), bb20.H0(5000L, cv9.MILLISECONDS), true, zBooleanValue, szr.K(-1753505727, wceVar, new o5w(qbxVar, function3, uhlVar, fqwVar, (byte) 1)), szr.K(-768171889, wceVar, new nb((Object) tfgVar2, (Object) cpyVar, (Object) fqwVar, (byte) 25)), wceVar, ((i2 >> 9) & SyslogConstants.LOG_ALERT) | 806879232, 256);
            de30 de30Var = (de30) CollectionsKt.W(qbxVar2.a.p(), tfgVar2);
            if (de30Var == null || !de30Var.a()) {
                de30Var = null;
            }
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.yir_share_cta);
            o7l o7lVarC = z0v.C(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.E, 7), de30Var == null);
            boolean zH3 = ((i2 & 458752) == 131072) | wceVar.h(de30Var);
            Object objO4 = wceVar.o0();
            if (zH3 || objO4 == pk5Var) {
                objO4 = new jbx(de30Var, function2);
                wceVar.R0(objO4);
            }
            jy9Var.E(bpyVar, null, (Function0) objO4, o7lVarC, null, false, false, null, null, 0, 0, wceVar, 48, 4080);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new row(tfgVar2, cpyVar, function1, function0, function2, function3, i);
        }
    }

    public static final void q(int i, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1170339763);
        int i2 = (wceVar.j(function1) ? 4 : 2) | i | 48;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new itz(function1, (byte) 22);
                wceVar.R0(objO0);
            }
            syi.b((Function0) objO0, wceVar, 48);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new br(function1, o7lVar, i, (byte) 3);
        }
    }

    public static final void r(String str, bpy bpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-50530901);
        int i2 = (wceVar.h(str) ? 4 : 2) | i | (wceVar.h(bpyVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            zfx.b.getClass();
            o7l o7lVarN = jq6.n(1.0f, yg8.n(hzg.i(o7lVar, pwt.b(y29.l)), ry8.d.d(wceVar), bb20.k), true);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = str;
            rcg rcgVarA = pcgVar.a();
            wceVar.F0(-1315539396);
            String strC = bpyVar.c(wceVar, (i2 >> 3) & 14);
            wceVar.w(false);
            p45.c(rcgVarA, strC, o7lVarN, null, ofj.g, wceVar, 1572864, 4024);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi(str, bpyVar, o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void s(lb10 lb10Var, lb10 lb10Var2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-426954334);
        int i2 = (wceVar.h(lb10Var) ? 4 : 2) | i | (wceVar.h(lb10Var2) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Serializable serializableH = chj.H(lb10Var, context, 1);
            ect ectVar = gct.c;
            if (serializableH instanceof fct) {
                serializableH = null;
            }
            String str = (String) serializableH;
            if (str == null) {
                str = "";
            }
            Serializable serializableH2 = chj.H(lb10Var2, context, 0);
            if (serializableH2 instanceof fct) {
                serializableH2 = null;
            }
            String str2 = (String) serializableH2;
            lwi.z(isg.H(new b5x(new apy(str), new bpy(R.string.navigator_stat_label_distance), null), new b5x(new apy(str2 != null ? str2 : ""), new bpy(R.string.elevation_gain_label), null)), o7lVar, wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) lb10Var, (Object) lb10Var2, (Object) o7lVar, i, (byte) 14);
        }
    }

    public static final void t(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1465309123);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        byte b = 16;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            bpy bpyVar = new bpy(R.string.menu_edit_list);
            boolean z = (i3 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new kw1(uhlVar, function0, (byte) 26);
                wceVar.R0(objO1);
            }
            bk6 bk6Var = new bk6(bpyVar, null, null, null, null, null, null, null, (Function0) objO1, 510);
            bpy bpyVar2 = new bpy(R.string.collab_list_delete_list);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new kw1(uhlVar, function1, (byte) 27);
                wceVar.R0(objO2);
            }
            tfg tfgVarG = isg.G(new dk6(0, isg.H(bk6Var, new bk6(bpyVar2, null, null, null, null, null, null, null, (Function0) objO2, 510))));
            int i4 = ok6.a;
            nk6 nk6Var = nk6.a;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new b000(uhlVar, b);
                wceVar.R0(objO3);
            }
            nk6Var.a(tfgVarG, null, null, null, uhlVar, (Function0) objO3, szr.K(1434178925, wceVar, new g71(uhlVar, HttpConstants.CR)), wceVar, 1794048, 14);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar2, i, (byte) 6);
        }
    }

    public static final void u(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1735026742);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.j(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            bpy bpyVar = new bpy(R.string.user_list_details_invite_collaborator_menu_item);
            boolean z = (i3 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new kw1(uhlVar, function0, (byte) 24);
                wceVar.R0(objO1);
            }
            bk6 bk6Var = new bk6(bpyVar, null, null, null, null, null, null, null, (Function0) objO1, 510);
            bpy bpyVar2 = new bpy(R.string.menu_share_list);
            boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new kw1(uhlVar, function1, (byte) 25);
                wceVar.R0(objO2);
            }
            tfg tfgVarG = isg.G(new dk6(0, isg.H(bk6Var, new bk6(bpyVar2, null, null, null, null, null, null, null, (Function0) objO2, 510))));
            int i4 = ok6.a;
            nk6 nk6Var = nk6.a;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new b000(uhlVar, (byte) 15);
                wceVar.R0(objO3);
            }
            nk6Var.a(tfgVarG, null, null, null, uhlVar, (Function0) objO3, szr.K(-1939191546, wceVar, new g71(uhlVar, (byte) 12)), wceVar, 1794048, 14);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar2, i, (byte) 5);
        }
    }

    public static final void v(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-292581665);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7lVar = l7l.b;
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            A(0, 1, wceVar, null);
            e78.d(wceVar, new uvh(1.0f, true));
            z(i3 & 14, 2, wceVar, null, function0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 28);
        }
    }

    public static final void w(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1711726642);
        byte b = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarF = F();
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarF);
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
            h7z.f(wceVar, o7lVarF2, ik5.d);
            v(i3 & 14, wceVar, null, function0);
            zfx.b.getClass();
            float f = y29.G;
            o7lVar = l7l.b;
            e78.d(wceVar, phw.g(o7lVar, f));
            bx9 bx9Var = biw.a;
            vlf.c.s(false, nw4.k, wceVar, 48, 1);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ru7(function0, o7lVar, i, b);
        }
    }

    public static final void x(s330 s330Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-576669364);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(s330Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function1 = function0;
            i2 |= wceVar.j(function1) ? 32 : 16;
        } else {
            function1 = function0;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            ea1 ea1Var = (ea1) wceVar.n(lm5.s);
            String str = s330Var.c;
            boolean z = !(str == null || StringsKt.T(str));
            o7l o7lVarF = F();
            wceVar.F0(-1003410150);
            wceVar.F0(212064437);
            wceVar.w(false);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xok(j39Var);
                wceVar.R0(objO0);
            }
            xok xokVar = (xok) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new x76();
                wceVar.R0(objO1);
            }
            x76 x76Var = (x76) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new n86(x76Var);
                wceVar.R0(objO3);
            }
            n86 n86Var = (n86) objO3;
            Object objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = b.d(Unit.a, jy9.B);
                wceVar.R0(objO4);
            }
            uhl uhlVar2 = (uhl) objO4;
            boolean zJ = wceVar.j(xokVar) | wceVar.f(257);
            Object objO5 = wceVar.o0();
            if (zJ || objO5 == pk5Var) {
                objO5 = new bk7(uhlVar2, xokVar, n86Var, uhlVar, (byte) 3);
                wceVar.R0(objO5);
            }
            mok mokVar = (mok) objO5;
            Object objO6 = wceVar.o0();
            byte b = 3;
            if (objO6 == pk5Var) {
                objO6 = new ck7(uhlVar, n86Var, b);
                wceVar.R0(objO6);
            }
            Function0 function2 = (Function0) objO6;
            boolean zJ2 = wceVar.j(xokVar);
            Object objO7 = wceVar.o0();
            if (zJ2 || objO7 == pk5Var) {
                objO7 = new dk7(xokVar, b);
                wceVar.R0(objO7);
            }
            bb20.e(yhv.c(o7lVarF, false, (Function1) objO7), szr.K(1200550679, wceVar, new n330(uhlVar2, x76Var, function2, function1, s330Var, z, ea1Var)), mokVar, wceVar, 48);
            wceVar.w(false);
            o7lVar2 = l7l.b;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((Object) s330Var, (b4e) function0, o7lVar2, i, (byte) 10);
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
    public static final void y(k330 k330Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        Function0 function1 = function0;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-817336622);
        byte b = 4;
        int i2 = i | (wceVar.h(k330Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            Context applicationContext = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            boolean zH = wceVar.h(applicationContext);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = ((p28) ((q330) ml6.D(q330.class, applicationContext))).v9;
                wceVar.R0(objO0);
            }
            String str = k330Var.a;
            ft ftVar = new ft((eor) objO0, b);
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            p330 p330Var = (p330) s9j.A(ol20VarA, tos.a.b(p330.class), str, ftVar, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
            boolean zJ = ((((i3 & 14) ^ 6) > 4 && wceVar.h(k330Var)) || (i3 & 6) == 4) | wceVar.j(p330Var);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new qh10(p330Var, k330Var, null, (byte) 14);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, k330Var, (Function2) objO1);
            uhl uhlVarU = hvo.u(p330Var.f, wceVar, 0);
            ks ksVarL = doj.L(f7w.MidExpanded, wceVar, 0);
            chg chgVar = chg.d;
            boolean zH2 = wceVar.h(uhlVarU);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            boolean z = zH2 | (i4 == 32);
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new z320(function1, uhlVarU, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            l7l l7lVar = l7l.b;
            chgVar.d(true, ksVarL, function0, l7lVar, null, null, null, null, (Function1) objO2, wceVar, ((i3 << 3) & 896) | 3078, 240);
            function1 = function0;
            boolean z2 = i4 == 32;
            Object objO3 = wceVar.o0();
            if (z2 || objO3 == pk5Var) {
                objO3 = new eaw(function1, (byte) 16);
                wceVar.R0(objO3);
            }
            yg8.b(0, 1, wceVar, (Function0) objO3, false);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((Object) k330Var, (b4e) function1, o7lVar2, i, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0079  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    public static final void z(int i, int i2, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i3;
        o7l o7lVar2;
        boolean z;
        f6s f6sVarE;
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(127636988);
        if ((i & 6) == 0) {
            i3 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i4 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                String strH = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar);
                int i5 = i3;
                vlf vlfVar = vlf.j;
                mx8 mx8Var = mx8.a;
                vlfVar.r(bx8.D, strH, strH, o7lVar3, false, a8g.SMALL, null, null, function0, wceVar, ((i5 << 6) & 7168) | 196608 | ((i5 << 24) & 234881024), 208);
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new iv00(function0, o7lVar2, i, i2);
            }
        }
        i3 |= 48;
        o7lVar2 = o7lVar;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i4 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            String strH2 = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar);
            int i6 = i3;
            vlf vlfVar2 = vlf.j;
            mx8 mx8Var2 = mx8.a;
            vlfVar2.r(bx8.D, strH2, strH2, o7lVar3, false, a8g.SMALL, null, null, function0, wceVar, ((i6 << 6) & 7168) | 196608 | ((i6 << 24) & 234881024), 208);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iv00(function0, o7lVar2, i, i2);
        }
    }
}
