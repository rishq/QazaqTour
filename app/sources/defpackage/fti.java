package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import android.os.Build;
import android.text.TextPaint;
import android.view.MenuItem;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.Style;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.io.Serializable;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fti {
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
    public static final void A(ae9 ae9Var, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar;
        int i2;
        bpy bpyVar;
        boolean z;
        Unit unit;
        ss4 ss4Var = ss4.i;
        ae9Var.getClass();
        cpy cpyVar = ae9Var.d;
        function0.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2078458480);
        int i3 = (wceVar2.h(ae9Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.j(function1) ? 256 : 128;
        }
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            bpy bpyVar2 = ae9Var.c;
            if (cpyVar == null) {
                wceVar2.F0(-1186766869);
                wceVar2.w(false);
                unit = null;
                i2 = i3;
                bpyVar = bpyVar2;
                z = false;
                wceVar = wceVar2;
            } else {
                wceVar2.F0(-1186766868);
                int i4 = i3;
                i2 = i4;
                wceVar = wceVar2;
                bpyVar = bpyVar2;
                z = false;
                ss4Var.a(ae9Var.a, new tb60(bpyVar2, function0), new tb60(cpyVar, function1), null, null, ae9Var.b, null, function1, null, null, wceVar, (i4 << 15) & 29360128, 0, 856);
                wceVar.w(false);
                unit = Unit.a;
            }
            if (unit == null) {
                wceVar.F0(-1186233761);
                wce wceVar3 = wceVar;
                ss4Var.k(ae9Var.a, new tb60(bpyVar, function0), null, ae9Var.b, null, function1, null, null, wceVar3, (i2 << 9) & 458752, 212);
                wceVar = wceVar3;
                wceVar.w(z);
            } else {
                wceVar.F0(238811358);
                wceVar.w(z);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gi7(ae9Var, function0, function1, i, (byte) 8);
        }
    }

    public static final void B(pz6 pz6Var, vn9 vn9Var, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        vn9Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-114061215);
        int i2 = i | (wceVar.j(pz6Var) ? 4 : 2) | (wceVar.h(vn9Var) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.h(o7lVar) ? 8388608 : 4194304);
        if (wceVar.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            zyu zyuVarL = szr.L(wceVar);
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(o7lVarE, y29.G, y29.E);
            boolean zH = ((i2 & 14) == 4 || wceVar.j(pz6Var)) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((i2 & 3670016) == 1048576) | wceVar.h(zyuVarL);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                n14 n14Var = new n14(zyuVarL, pz6Var, vn9Var, z, function0, function1, function2, function3);
                wceVar.R0(n14Var);
                objO0 = n14Var;
            }
            jq6.k(o7lVarG0, (Function2) objO0, wceVar, 0, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n14(pz6Var, vn9Var, z, function0, function1, function2, function3, o7lVar, i);
        }
    }

    public static final void C(h000 h000Var, z340 z340Var, Function0 function0, qlz qlzVar, dol dolVar, baw bawVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        z340 z340Var2;
        Function0 function1;
        dol dolVar2;
        wce wceVar;
        o7l o7lVar2;
        h000Var.getClass();
        function0.getClass();
        qlzVar.getClass();
        dolVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-245575184);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(h000Var) : wceVar2.j(h000Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z340Var2 = z340Var;
            i2 |= wceVar2.h(z340Var2) ? 32 : 16;
        } else {
            z340Var2 = z340Var;
        }
        if ((i & 384) == 0) {
            function1 = function0;
            i2 |= wceVar2.j(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(qlzVar) : wceVar2.j(qlzVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            dolVar2 = dolVar;
            i2 |= wceVar2.j(dolVar2) ? 16384 : 8192;
        } else {
            dolVar2 = dolVar;
        }
        if ((196608 & i) == 0) {
            i2 |= (i & 262144) == 0 ? wceVar2.h(bawVar) : wceVar2.j(bawVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i3 = 1572864 | i2;
        boolean z = false;
        if (wceVar2.t0(i3 & 1, (599187 & i3) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            boolean z2 = ((i3 & 14) == 4 || ((i3 & 8) != 0 && wceVar2.j(h000Var))) | ((i3 & SyslogConstants.LOG_ALERT) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048 || ((i3 & 4096) != 0 && wceVar2.j(qlzVar)));
            if ((458752 & i3) == 131072 || ((i3 & 262144) != 0 && wceVar2.j(bawVar))) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                gk gkVar = new gk(h000Var, z340Var2, function1, qlzVar, bawVar, (byte) 20);
                wceVar2.R0(gkVar);
                objO0 = gkVar;
            }
            wceVar = wceVar2;
            p45.i(dolVar2, "trail_details", o7lVarD, null, null, null, null, null, (Function1) objO0, wceVar, (i3 >> 12) & 14, 1016);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) h000Var, (Object) z340Var, (Object) function0, (Object) qlzVar, (Object) dolVar, (Object) bawVar, (Object) o7lVar2, i, (byte) 14);
        }
    }

    public static final void D(fl00 fl00Var, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1400260846);
        int i4 = (wceVar.h(fl00Var) ? 4 : 2) | i;
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
        } else {
            i3 = i4 | (wceVar.h(o7lVar) ? 32 : 16);
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            if (i5 != 0) {
                o7lVar = l7l.b;
            }
            o7l o7lVar3 = o7lVar;
            if (fl00Var instanceof dl00) {
                wceVar.F0(-1325904344);
                i(o7lVar3, wceVar, (i3 >> 3) & 14);
                wceVar.w(false);
            } else {
                if (!(fl00Var instanceof el00)) {
                    throw yjx.p(wceVar, -1325906073, false);
                }
                wceVar.F0(-1325902235);
                s2j.A(((el00) fl00Var).a, o7lVar3, 0, null, wceVar, i3 & SyslogConstants.LOG_ALERT, 12);
                wceVar.w(false);
            }
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((byte) 27, i, i2, fl00Var, o7lVar2);
        }
    }

    public static final void E(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1628829191);
        if (wceVar.t0(i & 1, i != 0)) {
            isg.b(AndroidCompositionLocals_androidKt.b.a(d8j.W(true, wceVar)), o2o.n, wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xhw(i, (byte) 2);
        }
    }

    public static final void F(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-611896853);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), true, null, szr.K(1448511137, wceVar, new hy(o7lVar, cpyVar)), wceVar, 3120, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bxt(cpyVar, o7lVar, i, (byte) 3);
        }
    }

    public static final void G(bfo bfoVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1730976202);
        int i3 = i & 6;
        y05 y05Var = y05.a;
        if (i3 == 0) {
            i2 = (wceVar.h(y05Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(bfoVar) ? 32 : 16;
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
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            c5q.g(y05Var.a(l7l.b, jy9.p), new j42(y29.C, true, new b31((byte) 25)), null, null, 0, 0, szr.K(542675077, wceVar, new lb((Object) bfoVar, (Object) function0, (Object) function3, (Object) function1, (Object) function2, (byte) 11)), wceVar, 1572864, 60);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) bfoVar, (Object) function0, (Object) function1, (Object) function2, (Object) function3, i, (byte) 29);
        }
    }

    public static final void H(List list, Object obj, oo00 oo00Var, oo00 oo00Var2, int i, int i2) {
        list.getClass();
        int[] iArrL0 = oo00Var != null ? oo00Var.a : null;
        int[] iArr = oo00Var2 != null ? oo00Var2.a : null;
        if (iArrL0 != null && iArr != null) {
            int[] iArrO = t52.o(iArrL0, iArr);
            LinkedHashSet linkedHashSet = new LinkedHashSet(rjk.a(iArrO.length));
            for (int i3 : iArrO) {
                linkedHashSet.add(Integer.valueOf(i3));
            }
            iArrL0 = CollectionsKt.L0(CollectionsKt.A0(CollectionsKt.M0(linkedHashSet)));
        } else if (iArrL0 == null && iArr != null) {
            iArrL0 = iArr;
        } else if (iArrL0 == null || iArr != null) {
            k530.l("Separator page expected adjacentPageBefore or adjacentPageAfter, but both were null.");
            return;
        }
        if (obj == null) {
            return;
        }
        list.add(new oo00(iArrL0, a.c(obj), i, a.c(Integer.valueOf(i2))));
    }

    public static Point I(LineString lineString, double d, String str) {
        List<Point> listCoordinates = lineString.coordinates();
        int i = 0;
        double dN = 0.0d;
        while (i < listCoordinates.size() && (d < dN || i != listCoordinates.size() - 1)) {
            if (dN >= d) {
                double d2 = d - dN;
                if (d2 == 0.0d) {
                    return listCoordinates.get(i);
                }
                return L(listCoordinates.get(i), d2, J(listCoordinates.get(i), listCoordinates.get(i - 1)) - 180.0d, str);
            }
            String str2 = str;
            Point point = listCoordinates.get(i);
            i++;
            dN += N(point, listCoordinates.get(i), str2);
            str = str2;
        }
        return listCoordinates.get(listCoordinates.size() - 1);
    }

    public static double J(Point point, Point point2) {
        double dA = m010.a(point.longitude());
        double dA2 = m010.a(point2.longitude());
        double dA3 = m010.a(point.latitude());
        double dA4 = m010.a(point2.latitude());
        double d = dA2 - dA;
        return ((Math.atan2(Math.cos(dA4) * Math.sin(d), (Math.sin(dA4) * Math.cos(dA3)) - (Math.cos(d) * (Math.cos(dA4) * Math.sin(dA3)))) % 6.283185307179586d) * 180.0d) / 3.141592653589793d;
    }

    public static final gti K(gti gtiVar, Resources resources, List list, hti htiVar, String str) {
        bti btiVar;
        String string;
        bti atiVar;
        List listQ;
        ati atiVar2 = gtiVar.a;
        zsi zsiVar = gtiVar.b;
        resources.getClass();
        list.getClass();
        htiVar.getClass();
        int[] iArr = eti.a;
        int i = iArr[htiVar.ordinal()];
        if (i == 1) {
            btiVar = atiVar2;
        } else {
            if (i != 2) {
                k530.a();
                return null;
            }
            btiVar = zsiVar;
        }
        if (btiVar != null && (listQ = btiVar.Q()) != null) {
            list = CollectionsKt.s0(listQ, list);
        }
        int i2 = iArr[htiVar.ordinal()];
        if (i2 == 1) {
            String string2 = list.size() == 1 ? resources.getString(R.string.live_share_cheer_one_contact, list.get(0)) : resources.getString(R.string.live_share_cheer_multiple_contacts);
            string2.getClass();
            int size = list.size();
            if (size != 1) {
                string = size != 2 ? resources.getString(R.string.live_share_cheer_detail_three_or_more_contacts, list.get(0), list.get(1)) : resources.getString(R.string.live_share_cheer_detail_two_contacts, list.get(0), list.get(1));
            } else {
                string = resources.getString(R.string.live_share_cheer_detail);
            }
            string.getClass();
            atiVar = new ati(string2, string, list);
        } else {
            if (i2 != 2) {
                k530.a();
                return null;
            }
            String string3 = list.size() == 1 ? resources.getString(R.string.live_share_check_one_contact, list.get(0)) : resources.getString(R.string.live_share_check_multiple_contacts);
            string3.getClass();
            DateTimeFormatter dateTimeFormatter = dti.i;
            String str2 = Instant.parse(str == null ? "" : str).atZone(ZoneId.systemDefault()).format(dti.i);
            str2.getClass();
            String string4 = list.size() > 1 ? resources.getString(R.string.live_share_check_detail_multiple_contacts, str2) : resources.getString(R.string.live_share_check_detail, str2, list.get(0));
            string4.getClass();
            atiVar = new zsi(string3, string4, list);
        }
        if (atiVar instanceof ati) {
            atiVar2 = (ati) atiVar;
        }
        if ((atiVar instanceof zsi) && str != null) {
            zsiVar = (zsi) atiVar;
        }
        return new gti(atiVar2, zsiVar);
    }

    public static Point L(Point point, double d, double d2, String str) {
        double dA = m010.a(point.longitude());
        double dA2 = m010.a(point.latitude());
        double dA3 = m010.a(d2);
        double dDoubleValue = d / ((Double) m010.a.get(str)).doubleValue();
        double dAsin = Math.asin((Math.cos(dA3) * Math.sin(dDoubleValue) * Math.cos(dA2)) + (Math.cos(dDoubleValue) * Math.sin(dA2)));
        return Point.fromLngLat((((Math.atan2(Math.cos(dA2) * (Math.sin(dDoubleValue) * Math.sin(dA3)), Math.cos(dDoubleValue) - (Math.sin(dAsin) * Math.sin(dA2))) + dA) % 6.283185307179586d) * 180.0d) / 3.141592653589793d, ((dAsin % 6.283185307179586d) * 180.0d) / 3.141592653589793d);
    }

    public static final Object M(wsq wsqVar, aky akyVar, Continuation continuation) {
        Object objA0 = al6.a0(new snc((Object) wsqVar, (Object) akyVar, (Continuation) null, (byte) 22), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    public static double N(Point point, Point point2, String str) {
        double dA = m010.a(point2.latitude() - point.latitude());
        double dA2 = m010.a(point2.longitude() - point.longitude());
        double dA3 = m010.a(point.latitude());
        double dA4 = m010.a(point2.latitude());
        double dCos = (Math.cos(dA4) * Math.cos(dA3) * Math.pow(Math.sin(dA2 / 2.0d), 2.0d)) + Math.pow(Math.sin(dA / 2.0d), 2.0d);
        return ((Double) m010.a.get(str)).doubleValue() * Math.atan2(Math.sqrt(dCos), Math.sqrt(1.0d - dCos)) * 2.0d;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    public static tfg O(List list) {
        x8g x8gVarH;
        list.getClass();
        List<h50> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (h50 h50Var : list2) {
            h50Var.getClass();
            long j = h50Var.b;
            apy apyVarF = dpy.f(h50Var.d);
            String strG = h50Var.g;
            if (strG == null) {
                strG = gn1.G(h50Var.k.b);
            } else {
                if (StringsKt.T(strG)) {
                    strG = null;
                }
                if (strG == null) {
                    strG = gn1.G(h50Var.k.b);
                }
            }
            apy apyVar = new apy(strG);
            g50 g50Var = h50Var.l;
            if (g50Var != null) {
                x8gVarH = mu20.h(g50Var);
            } else {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                x8gVarH = gx8.g;
            }
            arrayList.add(new gu20(j, apyVarF, apyVar, x8gVarH));
        }
        return isg.c0(arrayList);
    }

    public static final void P(CoroutineContext coroutineContext, Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        try {
            eo1.E(th);
        } catch (Throwable th2) {
            lza.a(th, th2);
            si3.E(coroutineContext, th);
        }
    }

    public static boolean Q(TextPaint textPaint, String str) {
        return textPaint.hasGlyph(str);
    }

    public static final int R(wml wmlVar) {
        return System.identityHashCode(wmlVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b0 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object S(defpackage.oo00 r10, defpackage.k1g r11, defpackage.yk6 r12) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fti.S(oo00, k1g, yk6):java.lang.Object");
    }

    public static double T(LineString lineString, String str) {
        List<Point> listCoordinates = lineString.coordinates();
        Point point = listCoordinates.get(0);
        double dN = 0.0d;
        int i = 1;
        while (i < listCoordinates.size()) {
            Point point2 = listCoordinates.get(i);
            dN += N(point, point2, str);
            i++;
            point = point2;
        }
        return dN;
    }

    public static void U(long j, h40 h40Var, vie vieVar) {
        g40 g40Var;
        String strZ = s39.z("Off_Track_Notification_Thrown");
        long j2 = 0;
        long j3 = h40Var != null ? h40Var.a : 0L;
        HashMap map = new HashMap();
        map.put(s39.z("map_id"), String.valueOf(j3));
        String strZ2 = s39.z(strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        long j4 = h40Var != null ? h40Var.b : 0L;
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("map_local_id"), String.valueOf(j4));
        s39 s39Var = new s39(strZ2, map2);
        if (h40Var != null && (g40Var = h40Var.e) != null) {
            j2 = g40Var.a;
        }
        uq50.e0(s39Var.U(j2, "trail_id").U(j / 60000, "off_track_notification_interval").V("off_track_notification_type", "notification").V("lat", vieVar != null ? qt8.c(vieVar.b) : null).V("long", vieVar != null ? qt8.c(vieVar.c) : null));
    }

    public static void V() {
        r01.d(s39.z("Off_Track_Notification_Suppressed"), null);
    }

    public static final String W(z58 z58Var, String str) {
        z58Var.getClass();
        String strD = z58Var.d(str);
        if (strD == null || strD.length() <= 0) {
            return null;
        }
        return strD;
    }

    public static final rcg X(Context context, long j, int i) {
        context.getClass();
        ri1.a.getClass();
        oeg oegVar = new oeg(ri1.a(context), d6e.j(j, "points_of_interest/", "/profile_photo"), new xdg(i, i), tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520);
        pcg pcgVar = new pcg(context);
        pcgVar.c = oegVar.p;
        pcgVar.e(i, i);
        return pcgVar.a();
    }

    public static void Y(MenuItem menuItem, char c, int i) {
        menuItem.setAlphabeticShortcut(c, i);
    }

    public static void Z(mnh mnhVar, ge3 ge3Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            j61.q0(mnhVar, ge3Var != null ? c31.g(ge3Var) : null);
        } else if (ge3Var == null) {
            mnhVar.setXfermode(null);
        } else {
            PorterDuff.Mode modeF = c5q.F(ge3Var);
            mnhVar.setXfermode(modeF != null ? new PorterDuffXfermode(modeF) : null);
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
    public static final void a(bfo bfoVar, Function0 function0, rk5 rk5Var, int i) {
        bfo bfoVar2;
        Function0 function1 = function0;
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1015990365);
        int i2 = i | (wceVar.h(bfoVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (!bfoVar.a) {
                bfoVar2 = bfoVar;
            } else if (bfoVar.b || bfoVar.c || bfoVar.d.b.isEmpty()) {
                jy9Var.y(yjx.h(-734200951, R.string.explore_clear_filters, wceVar), null, function1, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 24624, 4072);
                wceVar.w(false);
                function1 = function0;
            } else {
                bfoVar2 = bfoVar;
            }
            if (bfoVar2.a) {
                function1 = function0;
                jy9Var.E(yjx.h(-733881527, R.string.explore_clear_filters, wceVar), null, function1, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 24624, 4072);
                wceVar.w(false);
            } else {
                function1 = function0;
                wceVar.F0(-733639169);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(bfoVar, function1, i, (byte) 17);
        }
    }

    public static void a0(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setContentDescription(charSequence);
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0111  */
    public static final void b(vey veyVar, boolean z, vn9 vn9Var, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function4;
        Function0 function5;
        Function0 function6;
        Function0 function7;
        Float fValueOf;
        dx8 dx8Var = dx8.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1557548741);
        if ((i & 48) == 0) {
            i2 = (wceVar.f(veyVar.ordinal()) ? 32 : 16) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(vn9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function4 = function0;
            i2 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function4 = function0;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 8388608 : 4194304;
        } else {
            function5 = function2;
        }
        if ((100663296 & i) == 0) {
            function6 = function3;
            i2 |= wceVar.j(function6) ? 67108864 : 33554432;
        } else {
            function6 = function3;
        }
        if ((805306368 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 536870912 : 268435456;
        }
        if (wceVar.t0(i2 & 1, (306783377 & i2) != 306783376)) {
            switch (jfy.a[veyVar.ordinal()]) {
                case 1:
                case 2:
                    function7 = function4;
                    break;
                case 3:
                case 4:
                    function7 = function1;
                    break;
                case 5:
                    function7 = function5;
                    break;
                case 6:
                    function7 = function6;
                    break;
                default:
                    k530.a();
                    return;
            }
            if (vn9Var == null) {
                fValueOf = null;
            } else if (vn9Var instanceof rn9) {
                fValueOf = Float.valueOf(((rn9) vn9Var).a);
            } else if (vn9Var instanceof sn9) {
                fValueOf = Float.valueOf(0.0f);
            } else {
                fValueOf = null;
            }
            if (veyVar == vey.SavedHeart) {
                wceVar.F0(2139262495);
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                g(fx8.i, uq50.d0(wceVar, R.string.saved), "trail_details_saved_indicator", function7, wceVar, 3120);
                wceVar.w(false);
            } else if (veyVar == vey.DownloadedIndicator) {
                wceVar.F0(2139272525);
                mx8 mx8Var2 = mx8.a;
                g(dx8Var, uq50.d0(wceVar, R.string.trail_details_button_text_downloaded), "trail_details_downloaded_indicator", function7, wceVar, 3120);
                wceVar.w(false);
            } else {
                vey veyVar2 = vey.Download;
                if (veyVar != veyVar2 || fValueOf == null) {
                    wceVar.F0(2139297236);
                    h(veyVar, z, veyVar != veyVar2 || z2, function7, o7lVar, wceVar, ((i2 >> 3) & 126) | ((i2 >> 15) & 57344));
                    wceVar.w(false);
                } else {
                    wceVar.F0(1893313100);
                    String lowerCase = veyVar.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    o7l o7lVarT = e78.T(o7lVar, "trail_details_cta_".concat(lowerCase));
                    bpy bpyVar = new bpy(R.string.trail_details_button_text_download);
                    float fFloatValue = fValueOf.floatValue();
                    mx8 mx8Var3 = mx8.a;
                    r2j.m(new efr(bpyVar, fFloatValue, dx8Var, 24), function7, o7lVarT, wceVar, 8);
                    wceVar.w(false);
                }
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f87(veyVar, z, vn9Var, z2, function0, function1, function2, function3, o7lVar, i);
        }
    }

    public static void b0(MenuItem menuItem, ColorStateList colorStateList) {
        menuItem.setIconTintList(colorStateList);
    }

    public static final void c(pz6 pz6Var, vn9 vn9Var, boolean z, boolean z2, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        wce wceVar;
        o7l uvhVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1186209132);
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar2.h(pz6Var) : wceVar2.j(pz6Var) ? 4 : 2) | i : i;
        vn9 vn9Var2 = vn9Var;
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(vn9Var2) ? 32 : 16;
        }
        boolean z3 = z;
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        Function0 function4 = function0;
        if ((196608 & i) == 0) {
            i2 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        Function0 function5 = function1;
        if ((1572864 & i) == 0) {
            i2 |= wceVar2.j(function5) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        Function0 function6 = function2;
        if ((12582912 & i) == 0) {
            i2 |= wceVar2.j(function6) ? 8388608 : 4194304;
        }
        Function0 function7 = function3;
        if ((100663296 & i) == 0) {
            i2 |= wceVar2.j(function7) ? 67108864 : 33554432;
        }
        if (wceVar2.t0(i2 & 1, (38347923 & i2) != 38347922)) {
            zfx.b.getClass();
            int i3 = i2;
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar2, 48);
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
            h7z.f(wceVar2, iduVarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            wceVar2.F0(-984969415);
            for (rz6 rz6Var : pz6Var.a) {
                vey veyVar = rz6Var.a;
                boolean z4 = rz6Var.b;
                if (z4 && z2) {
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    uvhVar = new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                } else {
                    uvhVar = l7l.b;
                }
                o7l o7lVar2 = uvhVar;
                int i4 = i3 << 6;
                b(veyVar, z4, vn9Var2, z3, function4, function5, function6, function7, o7lVar2, wceVar2, (i4 & 57344) | (i4 & 7168) | 6 | (i3 & 458752) | (i3 & 3670016) | (i3 & 29360128) | (i3 & 234881024));
                vn9Var2 = vn9Var;
                z3 = z;
                function4 = function0;
                function5 = function1;
                function6 = function2;
                function7 = function3;
                wceVar2 = wceVar2;
            }
            wceVar = wceVar2;
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f87(pz6Var, vn9Var, z, z2, o7lVar, function0, function1, function2, function3, i);
        }
    }

    public static void c0(MenuItem menuItem, PorterDuff.Mode mode) {
        menuItem.setIconTintMode(mode);
    }

    public static final void d(boolean z, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1721526249);
        if ((i & 6) == 0) {
            i2 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (((Boolean) function0.invoke()).booleanValue() && z) {
            wceVar.F0(216138784);
            zfx.b.getClass();
            e78.d(wceVar, ut3.J0(l7l.b, 0.0f, y29.C, 0.0f, 0.0f, 13));
            vlf.u.C(new bpy(R.string.explore_no_trails_found_body), tiy.Size200, null, null, new uhy(3), null, 0, 0, null, wceVar, 48, 0, 1004);
            wceVar.w(false);
        } else {
            wceVar.F0(216426123);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rjm(z, function0, i);
        }
    }

    public static void d0(MenuItem menuItem, char c, int i) {
        menuItem.setNumericShortcut(c, i);
    }

    public static final void e(cpy cpyVar, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(158817852);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(cpyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar.w0();
        } else if (cpyVar == null) {
            wceVar.F0(-1711214109);
            mok mokVarC = rj3.c(jy9.g, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            E(wceVar, 0);
            wceVar.w(true);
            wceVar.w(false);
        } else {
            wceVar.F0(-1711073121);
            F(cpyVar, o7lVar, wceVar, i2 & 126);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bxt(cpyVar, o7lVar, i, b);
        }
    }

    public static void e0(MenuItem menuItem, CharSequence charSequence) {
        menuItem.setTooltipText(charSequence);
    }

    public static final void f(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1775462427);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf.u.y(new bpy(R.string.explore_no_trails_found_header), o7lVar, new uhy(3), null, ((Boolean) function0.invoke()).booleanValue() ? riy.Size400 : riy.Size200, null, null, 0, 0, null, wceVar, i2 & SyslogConstants.LOG_ALERT, 0, 1000);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 14);
        }
    }

    public static final int f0(ggz ggzVar) {
        ggzVar.getClass();
        String uid = ggzVar.getUid();
        if (uid == null) {
            return R.drawable.ic_denali_walking;
        }
        switch (uid.hashCode()) {
            case -2112168331:
                return !uid.equals("rock-climbing") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_rock_climbing;
            case -1669823330:
                return !uid.equals("bike-touring") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_biking_touring;
            case -1576515512:
                return !uid.equals("nature-trips") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_edu;
            case -1292779080:
                return !uid.equals("off-road-driving") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_ohv;
            case -1217273832:
                return !uid.equals("hiking") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_hiking;
            case -1039682722:
                return !uid.equals("horseback-riding") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_horseback;
            case -900565711:
                return !uid.equals("skiing") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_skiing_downhill;
            case -848436598:
                return !uid.equals("fishing") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_fishing;
            case -388811212:
                return !uid.equals("snowshoeing") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_snowshoeing;
            case -350125963:
                return !uid.equals("cross-country-skiing") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_skiing_cross_country;
            case -196487731:
                return !uid.equals("scenic-driving") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_scenic_driving;
            case -180325461:
                return !uid.equals("road-biking") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_biking_road;
            case -171797602:
                return !uid.equals("mountain-biking") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_biking_mtn;
            case -104526711:
                return !uid.equals("birding") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_bird_watching;
            case 178099248:
                return !uid.equals("via-ferrata") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_via_ferrata;
            case 549683649:
                return !uid.equals("camping") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_camping;
            case 551177314:
                return !uid.equals("backpacking") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_backpacking;
            case 1118815609:
                uid.equals("walking");
                return R.drawable.ic_denali_walking;
            case 1227130104:
                return !uid.equals("trail-running") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_running_trail;
            case 1550783935:
                return !uid.equals("running") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_running;
            case 2037530434:
                return !uid.equals("paddle-sports") ? R.drawable.ic_denali_walking : R.drawable.ic_denali_kayaking;
            default:
                return R.drawable.ic_denali_walking;
        }
    }

    public static final void g(x8g x8gVar, String str, String str2, Function0 function0, rk5 rk5Var, int i) {
        String str3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1460269863);
        int i2 = i | (wceVar.h(x8gVar) ? 4 : 2) | (wceVar.h(str) ? 256 : 128) | (wceVar.j(function0) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            str3 = str2;
            vlf.j.r(x8gVar, str, null, e78.T(l7l.b, str3), false, a8g.MEDIUM, a9g.b, null, function0, wceVar, (i2 & 14) | 196992 | ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 1572864 | ((i2 << 12) & 234881024), SyslogConstants.LOG_LOCAL2);
        } else {
            str3 = str2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) x8gVar, (Serializable) str, str3, function0, i, (byte) 29);
        }
    }

    public static ch10 g0(ch10 ch10Var, File file, et8 et8Var, g1s g1sVar, int i) {
        sng sngVar = new sng();
        Uri uri = ch10Var.b;
        File file2 = ch10Var.c;
        if ((i & 8) != 0) {
            file = ch10Var.d;
        }
        File file3 = file;
        int i2 = ch10Var.e;
        int i3 = ch10Var.f;
        boolean z = ch10Var.g;
        dt8 dt8Var = et8Var;
        if ((i & 128) != 0) {
            dt8Var = ch10Var.h;
        }
        dt8 dt8Var2 = dt8Var;
        c6x c6xVar = g1sVar;
        if ((i & 256) != 0) {
            c6xVar = ch10Var.i;
        }
        ch10Var.getClass();
        uri.getClass();
        file2.getClass();
        return new ch10(sngVar, uri, file2, file3, i2, i3, z, dt8Var2, c6xVar);
    }

    public static final void h(vey veyVar, boolean z, boolean z2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        int i3;
        x8g x8gVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1255267026);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(veyVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.i(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            String lowerCase = veyVar.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            o7l o7lVarT = e78.T(o7lVar, "trail_details_cta_".concat(lowerCase));
            int[] iArr = jfy.a;
            switch (iArr[veyVar.ordinal()]) {
                case 1:
                case 2:
                    i3 = R.string.trail_details_button_text_save;
                    break;
                case 3:
                case 4:
                    i3 = R.string.trail_details_button_text_download;
                    break;
                case 5:
                    i3 = R.string.trail_details_button_start;
                    break;
                case 6:
                    i3 = R.string.map;
                    break;
                default:
                    k530.a();
                    return;
            }
            bpy bpyVar = new bpy(i3);
            switch (iArr[veyVar.ordinal()]) {
                case 1:
                case 2:
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    x8gVar = fx8.i;
                    break;
                case 3:
                case 4:
                    mx8 mx8Var2 = mx8.a;
                    x8gVar = dx8.r;
                    break;
                case 5:
                    mx8 mx8Var3 = mx8.a;
                    x8gVar = ex8.k;
                    break;
                case 6:
                    mx8 mx8Var4 = mx8.a;
                    x8gVar = ex8.l;
                    break;
                default:
                    k530.a();
                    return;
            }
            wceVar = wceVar2;
            zvz.d(bpyVar, function0, z, o7lVarT, x8gVar, c9g.b, z2, false, null, wceVar, ((i2 >> 6) & SyslogConstants.LOG_ALERT) | 196608 | ((i2 << 3) & 896) | ((i2 << 12) & 3670016), 384);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(veyVar, z, z2, function0, o7lVar, i, (byte) 11);
        }
    }

    public static final void i(o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2106824241);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(new j42(32.0f, true, new b31((byte) 25)), jy9.o, wceVar, 6);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            t2j.d(wceVar, 0);
            t2j.d(wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qk4(o7lVar, i, HttpConstants.CR);
        }
    }

    public static final void j(p2x p2xVar, rk5 rk5Var, int i, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-456527970);
        if (((i | 3510 | (((i2 & 16) == 0 && wceVar.h(p2xVar)) ? 16384 : 8192)) & 46811) == 9362 && wceVar.W()) {
            wceVar.w0();
        } else {
            wceVar.y0();
            int i3 = i & 1;
            pk5 pk5Var = qk5.a;
            if (i3 != 0 && !wceVar.R()) {
                wceVar.w0();
            } else if ((i2 & 16) != 0) {
                Object objD = d6e.d(1283600379, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new p2x();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                p2xVar = (p2x) objD;
                p2xVar.getClass();
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.x();
            wceVar.G0(1618982084);
            boolean zH = wceVar.h(null) | wceVar.h(null) | wceVar.h(null);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == pk5Var) {
                objO0 = new vxr(1, (byte) 25);
                wceVar.R0(objO0);
            }
            wceVar.w(false);
            Function1 function1 = (Function1) objO0;
            function1.getClass();
            fkw fkwVar = new fkw();
            function1.invoke(fkwVar);
            bjk bjkVar = new bjk(p2xVar, (byte) 2);
            wceVar.G0(-1189601081);
            wceVar.G0(-492369756);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new pfx();
                wceVar.R0(objO1);
            }
            wceVar.w(false);
            bjkVar.invoke(objO1);
            wceVar.w(false);
            chj.e(Style.STANDARD, fkwVar, null, (pfx) objO1, wceVar, 54, 8);
            b1 b1Var = wceVar.a;
            toj tojVar = b1Var instanceof toj ? (toj) b1Var : null;
            if (tojVar == null) {
                k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                return;
            } else {
                wceVar.A0(975220419, (o2x) ((nqw) p2xVar.f).getValue());
                ((o2x) ((nqw) p2xVar.f).getValue()).f(tojVar.f.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new cjk(p2xVar, i, i2);
    }

    public static final void k(lwl lwlVar, Function2 function2, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        lwlVar.getClass();
        function2.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1566777716);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(lwlVar) : wceVar.j(lwlVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            boolean z = lwlVar.a;
            int i3 = i2 & 896;
            boolean z2 = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new bwl(function1, (byte) 0);
                wceVar.R0(objO0);
            }
            yg8.b(0, 0, wceVar, (Function0) ((dfh) objO0), z);
            boolean z3 = lwlVar.a;
            boolean z4 = i3 == 256;
            Object objO1 = wceVar.o0();
            if (z4 || objO1 == pk5Var) {
                objO1 = new bwl(function1, (byte) 1);
                wceVar.R0(objO1);
            }
            Function0 function0 = (Function0) ((dfh) objO1);
            boolean z5 = i3 == 256;
            Object objO2 = wceVar.o0();
            if (z5 || objO2 == pk5Var) {
                objO2 = new bwl(function1, (byte) 2);
                wceVar.R0(objO2);
            }
            c5q.e(z3, null, 0.0f, true, function0, (Function0) ((dfh) objO2), szr.K(2103448256, wceVar, new psi((Object) function1, (Object) lwlVar, (Object) function2, (byte) 10)), wceVar, 1575936, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) lwlVar, (Object) function2, (Object) function1, i, (byte) 29);
        }
    }

    public static final void l(final bfo bfoVar, final ffp ffpVar, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function1 function4, final Function0 function5, final float f, final Function0 function6, o7l o7lVar, rk5 rk5Var, final int i) {
        int i2;
        Function0 function7;
        Function0 function8;
        Function0 function9;
        final o7l o7lVar2;
        float fW;
        bfoVar.getClass();
        vyc vycVar = bfoVar.d;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function6.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1563292094);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(bfoVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(ffpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            function7 = function2;
            i2 |= wceVar.j(function7) ? 16384 : 8192;
        } else {
            function7 = function2;
        }
        if ((196608 & i) == 0) {
            function8 = function3;
            i2 |= wceVar.j(function8) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function8 = function3;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function9 = function5;
            i2 |= wceVar.j(function9) ? 8388608 : 4194304;
        } else {
            function9 = function5;
        }
        if ((i & 100663296) == 0) {
            i2 |= wceVar.e(f) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= wceVar.j(function6) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if (wceVar.t0(i3 & 1, (i3 & 306783379) != 306783378)) {
            float fMax = Math.max(0.0f, (f - 0.1f) * 1.1111112f);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f2, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            zfx.b.getClass();
            float f3 = y29.J;
            if (ffpVar == null) {
                wceVar.F0(-1479304788);
                fW = yg8.w(wceVar, R.dimen.collection_chip_height);
                wceVar.w(false);
            } else {
                wceVar.F0(-1479223010);
                wceVar.w(false);
                fW = 0.0f;
            }
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, p45.V(0.0f, fW + f3 + f3, fMax), 0.0f, 0.0f, 13));
            int i4 = i3 >> 3;
            n(ffpVar, function4, f, wceVar, (i4 & 14) | ((i3 >> 15) & SyslogConstants.LOG_ALERT) | ((i3 >> 18) & 896));
            f((i3 >> 27) & 14, wceVar, ut3.J0(l7lVar, 0.0f, y29.D, 0.0f, 0.0f, 13), function6);
            d(!vycVar.b.isEmpty(), function6, wceVar, (i3 >> 24) & SyslogConstants.LOG_ALERT);
            o7lVar2 = l7lVar;
            e78.d(wceVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13));
            if (!((Boolean) function6.invoke()).booleanValue() || vycVar.b.isEmpty()) {
                wceVar.F0(-1477866822);
                wceVar.w(false);
            } else {
                wceVar.F0(-1478255376);
                boolean zE = wceVar.e(fMax);
                Object objO0 = wceVar.o0();
                if (zE || objO0 == qk5.a) {
                    objO0 = new x48(fMax, (byte) 4);
                    wceVar.R0(objO0);
                }
                v5g.s(vycVar, function1, fMax, ln1.Z(o7lVar2, (Function1) objO0), wceVar, i4 & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            }
            G(bfoVar, function0, function7, function8, function9, wceVar, (i4 & 57344) | ((i3 << 3) & SyslogConstants.LOG_ALERT) | 6 | (i4 & 896) | (i4 & 7168) | (458752 & (i3 >> 6)));
            e78.d(wceVar, ut3.J0(o7lVar2, 0.0f, f2, 0.0f, 0.0f, 13));
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: h4n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fti.l(bfoVar, ffpVar, function1, function0, function2, function3, function4, function5, f, function6, o7lVar2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void m(bpy bpyVar, bpy bpyVar2, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1575795694);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(bpyVar2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            vlf vlfVar = vlf.u;
            vlfVar.y(bpyVar, null, new uhy(3), l29.d, riy.Size400, null, null, 0, 0, null, wceVar, (i2 & 14) | 24576, 0, 994);
            vlfVar.C(bpyVar2, tiy.Size200, null, null, new uhy(3), o29.d, 0, 0, null, wceVar, ((i2 >> 3) & 14) | 48, 0, 972);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) bpyVar, (Object) bpyVar2, (Object) o7lVar2, i, (byte) 24);
        }
    }

    public static final void n(ffp ffpVar, Function1 function1, float f, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1647115576);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ffpVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            wceVar.w0();
        } else if (ffpVar != null) {
            wceVar.F0(-781018809);
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = pqw.b(new fm9(f, (byte) 1));
                wceVar.R0(objO0);
            }
            j740.g(((Boolean) ((w5x) objO0).getValue()).booleanValue(), null, bpa.e(null, null, 15), bpa.l(null, null, 15), null, szr.K(-1239723413, wceVar, new sbe(ffpVar, function1, (byte) 26)), wceVar, 200064, 18);
            wceVar.w(false);
        } else {
            wceVar.F0(-780339382);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gc4((Object) ffpVar, (Object) function1, f, i, (byte) 3);
        }
    }

    public static final void o(final a7q a7qVar, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5, rk5 rk5Var, final int i) {
        a7q a7qVar2;
        f6s f6sVarE;
        Function2 function6;
        String strC0;
        String strV;
        String strD;
        Function0 function7;
        String strD2;
        Function0 function8;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1101124465);
        int i2 = i | (wceVar.h(a7qVar) ? 4 : 2) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.j(function3) ? 16384 : 8192) | (wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            if (a7qVar == null) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function6 = new Function2(a7qVar, function0, function1, function2, function3, function4, function5, i, b) { // from class: v6q
                    public final /* synthetic */ byte b;
                    public final /* synthetic */ a7q c;
                    public final /* synthetic */ Function0 d;
                    public final /* synthetic */ Function0 e;
                    public final /* synthetic */ Function0 f;
                    public final /* synthetic */ Function0 g;
                    public final /* synthetic */ Function0 h;
                    public final /* synthetic */ Function0 i;

                    {
                        this.b = b;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        switch (this.b) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iI0 = p45.i0(1572913);
                                fti.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iI1 = p45.i0(1572913);
                                fti.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI1);
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                a7qVar2 = a7qVar;
                ss4 ss4Var = ss4.i;
                y6q y6qVar = y6q.a;
                boolean zEquals = a7qVar2.equals(y6qVar);
                x6q x6qVar = x6q.a;
                if (zEquals) {
                    strC0 = hza.d(wceVar, 1902400563, R.string.review_photos_auto_upload_permission_dialog_title, wceVar, false);
                } else if (a7qVar2.equals(x6qVar)) {
                    strC0 = hza.d(wceVar, 1902404658, R.string.review_photos_auto_upload_no_photos_dialog_title, wceVar, false);
                } else {
                    if (!(a7qVar2 instanceof z6q) && !(a7qVar2 instanceof w6q)) {
                        throw yjx.p(wceVar, 1902398795, false);
                    }
                    wceVar.F0(1902410914);
                    strC0 = uq50.c0(R.string.review_photos_pick_or_auto_upload_dialog_photos_title, new Object[]{25}, wceVar);
                    wceVar.w(false);
                }
                apy apyVarF = dpy.f(strC0);
                if (a7qVar2.equals(y6qVar)) {
                    strV = hza.d(wceVar, 657887194, R.string.review_photos_auto_upload_permission_dialog_subtitle, wceVar, false);
                } else if (a7qVar2.equals(x6qVar)) {
                    strV = hza.d(wceVar, 657891385, R.string.review_photos_auto_upload_no_photos_dialog_subtitle, wceVar, false);
                } else if (a7qVar2 instanceof z6q) {
                    strV = hza.d(wceVar, 657895927, R.string.review_photos_pick_or_auto_upload_dialog_subtitle, wceVar, false);
                } else {
                    if (!(a7qVar2 instanceof w6q)) {
                        throw yjx.p(wceVar, 657885517, false);
                    }
                    wceVar.F0(657900426);
                    strV = uq50.V(R.plurals.review_photos_pick_or_auto_upload_dialog_photos_subtitle, 0, new Object[]{0}, wceVar);
                    wceVar.w(false);
                }
                apy apyVarF2 = dpy.f(strV);
                if (a7qVar2.equals(y6qVar)) {
                    strD = hza.d(wceVar, -527153482, R.string.review_photos_auto_upload_permission_dialog_settings_cta, wceVar, false);
                } else if (a7qVar2.equals(x6qVar)) {
                    strD = hza.d(wceVar, -527149158, R.string.review_photos_auto_upload_no_photos_dialog_select_photos_cta, wceVar, false);
                } else if (a7qVar2 instanceof z6q) {
                    strD = hza.d(wceVar, -527144328, R.string.review_photos_pick_or_auto_upload_dialog_select_photos_cta, wceVar, false);
                } else {
                    if (!(a7qVar2 instanceof w6q)) {
                        throw yjx.p(wceVar, -527155229, false);
                    }
                    strD = hza.d(wceVar, -527139638, R.string.review_photos_pick_or_auto_upload_dialog_yes, wceVar, false);
                }
                apy apyVarF3 = dpy.f(strD);
                boolean z = a7qVar2 instanceof w6q;
                if (z) {
                    function7 = function5;
                } else if ((a7qVar2 instanceof z6q) || a7qVar2.equals(x6qVar)) {
                    function7 = function3;
                } else {
                    if (!a7qVar2.equals(y6qVar)) {
                        k530.a();
                        return;
                    }
                    function7 = function1;
                }
                tb60 tb60Var = new tb60(apyVarF3, function7);
                if (a7qVar2.equals(y6qVar)) {
                    strD2 = hza.d(wceVar, -1542103763, R.string.review_photos_auto_upload_permission_dialog_manual_upload_cta, wceVar, false);
                } else if (a7qVar2.equals(x6qVar)) {
                    strD2 = hza.d(wceVar, -1542099293, R.string.review_photos_auto_upload_no_photos_dialog_skip_cta, wceVar, false);
                } else if (a7qVar2 instanceof z6q) {
                    strD2 = hza.d(wceVar, -1542094747, R.string.review_photos_pick_or_auto_upload_dialog_show_all_cta, wceVar, false);
                } else {
                    if (!z) {
                        throw yjx.p(wceVar, -1542105525, false);
                    }
                    strD2 = hza.d(wceVar, -1542090213, R.string.review_photos_pick_or_auto_upload_dialog_no, wceVar, false);
                }
                apy apyVarF4 = dpy.f(strD2);
                if (z || a7qVar2.equals(x6qVar)) {
                    function8 = function0;
                } else if (a7qVar2.equals(y6qVar)) {
                    function8 = function2;
                } else {
                    if (!(a7qVar2 instanceof z6q)) {
                        k530.a();
                        return;
                    }
                    function8 = function4;
                }
                ss4Var.a(apyVarF, tb60Var, new tb60(apyVarF4, function8), null, null, apyVarF2, null, function0, null, null, wceVar, 12582912, 0, 856);
            }
            f6sVarE.d = function6;
        }
        a7qVar2 = a7qVar;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b2 = 1;
            final a7q a7qVar3 = a7qVar2;
            function6 = new Function2(a7qVar3, function0, function1, function2, function3, function4, function5, i, b2) { // from class: v6q
                public final /* synthetic */ byte b;
                public final /* synthetic */ a7q c;
                public final /* synthetic */ Function0 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ Function0 g;
                public final /* synthetic */ Function0 h;
                public final /* synthetic */ Function0 i;

                {
                    this.b = b2;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    switch (this.b) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(1572913);
                            fti.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iI1 = p45.i0(1572913);
                            fti.o(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (rk5) obj, iI1);
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function6;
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
    public static final void p(bfo bfoVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        jy9 jy9Var = jy9.r;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(512154931);
        int i2 = i | (wceVar.h(bfoVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024);
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (bfoVar.c) {
            jy9Var.E(yjx.h(1883969068, R.string.no_results_clear_search_button_text, wceVar), null, function0, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 << 3) & 896) | 24624, 4072);
            wceVar.w(false);
        } else if (bfoVar.b) {
            jy9Var.E(yjx.h(1884296180, R.string.no_results_zoom_out_button_text, wceVar), null, function1, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, (i2 & 896) | 24624, 4072);
            wceVar.w(false);
        } else if (bfoVar.d.b.isEmpty()) {
            jy9Var.E(yjx.h(1884628965, R.string.no_results_start_new_search_button_text, wceVar), null, function2, null, xp3.MEDIUM, false, false, null, null, 0, 0, wceVar, ((i2 >> 3) & 896) | 24624, 4072);
            wceVar.w(false);
        } else {
            wceVar.F0(1884890543);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iqf((Object) bfoVar, (Object) function0, (Object) function1, (Object) function2, i, (byte) 25);
        }
    }

    public static final void q(i6r i6rVar, Function1 function1, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        Object obj;
        boolean z;
        i6rVar.getClass();
        function1.getClass();
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1154826469);
        int i2 = (wceVar2.j(i6rVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if (wceVar2.t0(i3 & 1, (i3 & 1171) != 1170)) {
            w7r w7rVar = i6rVar.c;
            l7l l7lVar = l7l.b;
            if (w7rVar == null) {
                wceVar2.F0(-746976881);
                wceVar2.w(false);
                wceVar = wceVar2;
                l7lVar = l7lVar;
            } else {
                wceVar2.F0(-746976880);
                if (i6rVar.b) {
                    wceVar2.F0(-1651431860);
                    WeakHashMap weakHashMap = p530.x;
                    float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
                    int iG0 = (int) ln1.G0(fA, wceVar2);
                    zfx.b.getClass();
                    int iG1 = (int) ln1.G0(y29.G, wceVar2);
                    int iG2 = (int) ln1.G0(((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp, wceVar2);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = b.b(iG2);
                        wceVar2.R0(objO0);
                    }
                    hqw hqwVar = (hqw) objO0;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = b.d(Boolean.FALSE, vlf.t);
                        wceVar2.R0(objO1);
                    }
                    egc egcVar = egc.w;
                    f7w f7wVar = f7w.Expanded;
                    wceVar2.F0(1609318257);
                    float fS0 = ln1.s0(wceVar2, hqwVar.g());
                    wceVar2.w(false);
                    z = false;
                    egcVar.j(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, fA, 7), szr.K(1752309840, wceVar2, new e6r(i6rVar, w7rVar, function1, iG1, iG0, (uhl) objO1, hqwVar)), sjk.e(new Pair(f7wVar, new l6w(fS0)), new Pair(f7w.Hidden, m6w.b)), false, f7wVar, null, null, null, null, null, function0, null, null, wceVar2, 24624, (i3 >> 6) & 14, 7144);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    z = false;
                    wceVar.F0(-1649572325);
                    wceVar.w(false);
                }
                wceVar.w(z);
            }
            obj = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) i6rVar, (Object) function1, function0, obj, i, (byte) 11);
        }
    }

    public static final void r(com.alltrails.invalid.localmunity.service.privacy.a aVar, w7r w7rVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(793851243);
        int i4 = (wceVar.j(aVar) ? 4 : 2) | i | (wceVar.j(w7rVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i4 |= wceVar.j(function1) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 = i4 | 3072;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 2048 : 1024);
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            o7l o7lVar4 = i5 != 0 ? l7l.b : o7lVar2;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(aVar, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            o7l o7lVarE = phw.e(o7lVar4, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            boolean zJ = wceVar.j(w7rVar) | ((i3 & 896) == 256);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new voi((Object) w7rVar, (Object) uhlVar, (Object) function1, (byte) 25);
                wceVar.R0(objO1);
            }
            p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO1, wceVar, 0, 510);
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((Object) aVar, (Object) w7rVar, (b4e) function1, (Object) o7lVar3, i, i2, (byte) 7);
        }
    }

    public static final void s(b7r b7rVar, com.alltrails.invalid.localmunity.service.privacy.a aVar, Function1 function1, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1389371248);
        int i2 = i | (wceVar.j(b7rVar) ? 4 : 2) | (wceVar.j(aVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            ja3 ja3Var = jy9.m;
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(l7l.b, 0.0f, y29.G, 1);
            idu iduVarA = hdu.a(al6.b, ja3Var, wceVar, 48);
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
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fb20 fb20Var = fb20.n;
            boolean zF = Intrinsics.f(aVar, b7rVar.c);
            uvh uvhVar = new uvh(1.0f, true);
            boolean zJ = wceVar.j(b7rVar);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new o0o(function1, b7rVar, (byte) 26);
                wceVar.R0(objO0);
            }
            fb20Var.u(zF, (Function0) objO0, uvhVar, false, null, null, false, szr.K(1026968739, wceVar, new f8q(b7rVar, (byte) 11)), wceVar, 14155776, 56);
            x8g x8gVar = b7rVar.d;
            if (x8gVar == null) {
                wceVar.F0(1485602727);
                wceVar.w(false);
            } else {
                wceVar.F0(1485602728);
                ofj.p.r(x8gVar, uq50.d0(wceVar, b7rVar.b), null, null, wceVar, 0, 28);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) b7rVar, (Object) aVar, (b4e) function1, i, (byte) 8);
        }
    }

    public static final void t(vh7 vh7Var, o7l o7lVar, Function0 function0, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        vh7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(999625297);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(vh7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            boolean zEquals = vh7Var.equals(sh7.a);
            boolean z = !zEquals;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(vh7Var, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean zI = wceVar.i(z) | ((i3 & 14) == 4);
            Object objO1 = wceVar.o0();
            if (zI || objO1 == pk5Var) {
                objO1 = new rb2(z, (Object) vh7Var, (Object) uhlVar, (byte) 10);
                wceVar.R0(objO1);
            }
            wceVar.l0((Function0) objO1);
            vh7 vh7Var2 = !zEquals ? vh7Var : (vh7) uhlVar.getValue();
            ipa ipaVarF = bpa.f(null, 3);
            w1b w1bVarG = bpa.g(null, 3);
            gh5 gh5VarK = szr.K(-1807403911, wceVar, new xun(vh7Var2, function0, (byte) 9));
            int i4 = (i3 & SyslogConstants.LOG_ALERT) | 200064;
            l7l l7lVar = l7l.b;
            j740.g(z, l7lVar, ipaVarF, w1bVarG, null, gh5VarK, wceVar, i4, 16);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) vh7Var, (Object) o7lVar2, (Object) function0, i, (byte) 24);
        }
    }

    public static final void u(dol dolVar, r3t r3tVar, i5t i5tVar, Function1 function1, Function0 function0, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        wce wceVar;
        dolVar.getClass();
        r3tVar.getClass();
        i5tVar.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1813638063);
        int i2 = i | (wceVar2.j(dolVar) ? 4 : 2) | (wceVar2.h(i5tVar) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function0) ? 16384 : 8192) | (wceVar2.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar2.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarD = phw.d(o41.Z(l7l.b), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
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
            tsi.p((i2 >> 15) & 14, wceVar2, null, function2);
            uvh uvhVar = new uvh(1.0f, true);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ais((byte) 17);
                wceVar2.R0(objO0);
            }
            Function1 function4 = (Function1) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = new ais((byte) 18);
                wceVar2.R0(objO1);
            }
            Function1 function5 = (Function1) objO1;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new ais((byte) 19);
                wceVar2.R0(objO2);
            }
            Function1 function6 = (Function1) objO2;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new ais((byte) 20);
                wceVar2.R0(objO3);
            }
            Function1 function7 = (Function1) objO3;
            boolean z = ((i2 & 896) == 256) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((3670016 & i2) == 1048576);
            Object objO4 = wceVar2.o0();
            if (z || objO4 == pk5Var) {
                wbl wblVar = new wbl(i5tVar, function1, function0, function3, (byte) 12);
                wceVar2.R0(wblVar);
                objO4 = wblVar;
            }
            p45.h(dolVar, r3tVar, uvhVar, null, null, function4, function5, function6, function7, (Function1) objO4, wceVar2, (i2 & 14) | 920125488, 1080);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yf((Object) dolVar, (Object) r3tVar, (Object) i5tVar, (Object) function1, (Object) function0, (b4e) function2, (Object) function3, i, (byte) 18);
        }
    }

    public static final void v(yot yotVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(297661436);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(yotVar) : wceVar.j(yotVar) ? 4 : 2) | i;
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
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarD = phw.d(o7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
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
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ka3 ka3Var = jy9.g;
            fk3 fk3Var = fk3.a;
            o7l o7lVarA = fk3Var.a(o7lVarE, ka3Var);
            ia3 ia3Var = jy9.p;
            zfx.b.getClass();
            float f = y29.E;
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarA);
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
            int i3 = i2;
            elv.i.D(yotVar.d, null, null, n8g.Large, null, wceVar, 3120, 20);
            m(yotVar.a, yotVar.b, null, wceVar, 0);
            o7l o7lVarE2 = phw.e(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7), 1.0f);
            x05 x05VarA2 = v05.a(new j42(f, true, new b31((byte) 25)), ia3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarE2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            jy9 jy9Var = jy9.r;
            jy9Var.E(yotVar.c, null, function0, null, null, false, false, null, null, 0, 0, wceVar, ((i3 << 3) & 896) | 48, 4088);
            wceVar = wceVar;
            cpy cpyVar = yotVar.e;
            if (cpyVar == null) {
                wceVar.F0(1577687532);
                wceVar.w(false);
            } else {
                wceVar.F0(1577687533);
                jy9Var.y(cpyVar, null, function1, null, null, false, false, null, null, 0, 0, wceVar, (i3 & 896) | 48, 4088);
                wceVar = wceVar;
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
            cpy cpyVar2 = yotVar.f;
            if (cpyVar2 == null) {
                wceVar.F0(741006792);
                wceVar.w(false);
            } else {
                wceVar.F0(741006793);
                wce wceVar2 = wceVar;
                vlf.u.I(cpyVar2, ut3.J0(fk3Var.a(l7lVar, jy9.j), 0.0f, 0.0f, 0.0f, y29.H, 7), new uhy(3), o29.d, uiy.Size100, 0, 0, null, null, null, wceVar2, 24576, 0, 992);
                wceVar = wceVar2;
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) yotVar, function0, (b4e) function1, (Object) o7lVar, i, (byte) 1);
        }
    }

    public static final void w(int i, rk5 rk5Var, o7l o7lVar, String str) {
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1693716216);
        int i2 = i | 6 | (wceVar2.h(str) ? 32 : 16);
        byte b = 18;
        if (wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            vlf vlfVar = vlf.u;
            cpy apyVar = str != null ? new apy(str) : new bpy(R.string.recent_searches);
            uiy uiyVar = uiy.Size100;
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = new gru(b);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarE, false, (Function1) objO0);
            zfx.b.getClass();
            float f = y29.E;
            wceVar = wceVar2;
            vlfVar.t(apyVar, uiyVar, ut3.I0(o7lVarC, f, y29.G, f, y29.C), false, null, null, null, null, null, null, 0, 0, null, 0, wceVar, 48, 0, 32760);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe4(o7lVar2, str, i, (byte) 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0264  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:54:0x009d  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:74:0x0174  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:96:0x0217  */
    /* JADX WARN: Code duplicated, block: B:99:0x0260  */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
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
    public static final void x(ce30 ce30Var, cpy cpyVar, o7l o7lVar, Function0 function0, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function1;
        boolean z;
        Function0 function2;
        Function2 function3;
        f6s f6sVarE;
        pk5 pk5Var;
        Function0 function4;
        vuh vuhVar;
        wa1 wa1Var;
        boolean z2;
        l7l l7lVar;
        boolean z3;
        ufx ufxVar;
        boolean z4;
        vz4 vz4VarA;
        Object objO0;
        Function0 function5;
        fk3 fk3Var;
        wa1 wa1Var2;
        vuh vuhVar2;
        Function0 function6;
        l7l l7lVar2;
        ?? r0;
        int i4;
        boolean z5;
        Object objO1;
        Function0 function7;
        boolean z6;
        Object objO2;
        Object objO3;
        int i5;
        cpy cpyVar2 = cpyVar;
        gh5 gh5Var2 = gh5Var;
        ce30Var.getClass();
        tc30 tc30Var = ce30Var.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2134489409);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(ce30Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(cpyVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                function1 = function0;
                i3 |= wceVar.j(function1) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (wceVar.j(gh5Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                pk5Var = qk5.a;
                if (i6 != 0) {
                    objO3 = wceVar.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new kqv((byte) 23);
                        wceVar.R0(objO3);
                    }
                    function4 = (Function0) objO3;
                } else {
                    function4 = function1;
                }
                zfx.b.getClass();
                j42 j42Var = new j42(y29.G, true, new b31((byte) 25));
                ia3 ia3Var = jy9.p;
                o7l o7lVarD = phw.d(o7lVar, 1.0f);
                x05 x05VarA = v05.a(j42Var, ia3Var, wceVar, 48);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarD);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar, x05VarA, wa1Var);
                wa1 wa1Var3 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var3);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var4 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var4);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var5 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var5);
                if (tc30Var != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                l7lVar = l7l.b;
                z3 = z2;
                o7l o7lVarI = hzg.i(phd.b(1.0f, phw.e(l7lVar, 1.0f), true), pwt.b(y29.m));
                ufxVar = ce30Var.c;
                if (ufxVar == null) {
                    wceVar.F0(-1438485274);
                    wceVar.w(false);
                    vz4VarA = null;
                    z4 = false;
                } else {
                    z4 = false;
                    wceVar.F0(1893259899);
                    vz4VarA = ufxVar.a(wceVar, 0);
                    wceVar.w(false);
                }
                vz4 vz4Var = vz4VarA;
                objO0 = wceVar.o0();
                if (objO0 == pk5Var) {
                    objO0 = d1.h;
                    wceVar.R0(objO0);
                }
                o7l o7lVarR = yg8.R(o7lVarI, vz4Var, (Function2) objO0);
                ka3 ka3Var = jy9.c;
                mok mokVarC = rj3.c(ka3Var, z4);
                function5 = function4;
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarR);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var3);
                u.A(iHashCode2, wceVar, wa1Var4, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var5);
                fk3Var = fk3.a;
                if (z3) {
                    wceVar.F0(-2092603244);
                    String str = tc30Var.a;
                    String str2 = tc30Var.b;
                    yh6 yh6Var = ofj.g;
                    l7lVar2 = l7lVar;
                    o7l o7lVarB = fk3Var.b(l7lVar2);
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO1 = wceVar.o0();
                    if (!z5 || objO1 == pk5Var) {
                        function7 = function5;
                        objO1 = new zik(function7, (byte) 18);
                        wceVar.R0(objO1);
                    } else {
                        function7 = function5;
                    }
                    Function1 function8 = (Function1) objO1;
                    if (i4 == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO2 = wceVar.o0();
                    if (z6 || objO2 == pk5Var) {
                        objO2 = new zik(function7, (byte) 19);
                        wceVar.R0(objO2);
                    }
                    Function1 function9 = (Function1) objO2;
                    function6 = function7;
                    vuhVar2 = vuhVar;
                    r0 = 0;
                    wa1Var2 = wa1Var;
                    p45.b(str, str2, o7lVarB, null, null, function8, function9, yh6Var, wceVar, 0, 6, 64120);
                    wceVar.w(false);
                } else {
                    i3 = i3;
                    wa1Var2 = wa1Var;
                    vuhVar2 = vuhVar;
                    function6 = function5;
                    l7lVar2 = l7lVar;
                    r0 = 0;
                    wceVar.F0(-2092235088);
                    wceVar.w(false);
                    function6.invoke();
                }
                o7l o7lVarQ = yg8.Q(fk3Var.b(l7lVar2), z3, new o1r((byte) 19), wceVar, r0);
                mok mokVarC2 = rj3.c(ka3Var, r0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarQ);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC2, wa1Var2);
                h7z.f(wceVar, q2qVarP3, wa1Var3);
                u.A(iHashCode3, wceVar, wa1Var4, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var5);
                Function2 function10 = gh5Var;
                function10.invoke(wceVar, Integer.valueOf((i3 >> 12) & 14));
                wceVar.w(true);
                wceVar.w(true);
                cpyVar2 = cpyVar;
                e(cpyVar2, phw.e(l7lVar2, 1.0f), wceVar, ((i3 >> 3) & 14) | 48);
                wceVar.w(true);
                function2 = function6;
                function3 = function10;
            } else {
                wceVar.w0();
                function2 = function1;
                function3 = gh5Var2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi((Object) ce30Var, (Object) cpyVar2, o7lVar, function2, (Object) function3, i, i2, (byte) 14);
            }
        }
        i3 |= 3072;
        function1 = function0;
        if ((i & 24576) == 0) {
            if (wceVar.j(gh5Var2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            pk5Var = qk5.a;
            if (i6 != 0) {
                objO3 = wceVar.o0();
                if (objO3 == pk5Var) {
                    objO3 = new kqv((byte) 23);
                    wceVar.R0(objO3);
                }
                function4 = (Function0) objO3;
            } else {
                function4 = function1;
            }
            zfx.b.getClass();
            j42 j42Var2 = new j42(y29.G, true, new b31((byte) 25));
            ia3 ia3Var2 = jy9.p;
            o7l o7lVarD2 = phw.d(o7lVar, 1.0f);
            x05 x05VarA2 = v05.a(j42Var2, ia3Var2, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarD2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar, x05VarA2, wa1Var);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            if (tc30Var != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            l7lVar = l7l.b;
            z3 = z2;
            o7l o7lVarI2 = hzg.i(phd.b(1.0f, phw.e(l7lVar, 1.0f), true), pwt.b(y29.m));
            ufxVar = ce30Var.c;
            if (ufxVar == null) {
                wceVar.F0(-1438485274);
                wceVar.w(false);
                vz4VarA = null;
                z4 = false;
            } else {
                z4 = false;
                wceVar.F0(1893259899);
                vz4VarA = ufxVar.a(wceVar, 0);
                wceVar.w(false);
            }
            vz4 vz4Var2 = vz4VarA;
            objO0 = wceVar.o0();
            if (objO0 == pk5Var) {
                objO0 = d1.h;
                wceVar.R0(objO0);
            }
            o7l o7lVarR2 = yg8.R(o7lVarI2, vz4Var2, (Function2) objO0);
            ka3 ka3Var2 = jy9.c;
            mok mokVarC3 = rj3.c(ka3Var2, z4);
            function5 = function4;
            int iHashCode5 = Long.hashCode(wceVar.T);
            q2q q2qVarP5 = wceVar.p();
            o7l o7lVarF5 = e78.F(wceVar, o7lVarR2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC3, wa1Var);
            h7z.f(wceVar, q2qVarP5, wa1Var6);
            u.A(iHashCode5, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF5, wa1Var8);
            fk3Var = fk3.a;
            if (z3) {
                wceVar.F0(-2092603244);
                String str3 = tc30Var.a;
                String str4 = tc30Var.b;
                yh6 yh6Var2 = ofj.g;
                l7lVar2 = l7lVar;
                o7l o7lVarB2 = fk3Var.b(l7lVar2);
                i4 = i3 & 7168;
                if (i4 == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO1 = wceVar.o0();
                if (z5) {
                    function7 = function5;
                    objO1 = new zik(function7, (byte) 18);
                    wceVar.R0(objO1);
                } else {
                    function7 = function5;
                    objO1 = new zik(function7, (byte) 18);
                    wceVar.R0(objO1);
                }
                Function1 function11 = (Function1) objO1;
                if (i4 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO2 = wceVar.o0();
                if (z6) {
                    objO2 = new zik(function7, (byte) 19);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new zik(function7, (byte) 19);
                    wceVar.R0(objO2);
                }
                Function1 function12 = (Function1) objO2;
                function6 = function7;
                vuhVar2 = vuhVar;
                r0 = 0;
                wa1Var2 = wa1Var;
                p45.b(str3, str4, o7lVarB2, null, null, function11, function12, yh6Var2, wceVar, 0, 6, 64120);
                wceVar.w(false);
            } else {
                i3 = i3;
                wa1Var2 = wa1Var;
                vuhVar2 = vuhVar;
                function6 = function5;
                l7lVar2 = l7lVar;
                r0 = 0;
                wceVar.F0(-2092235088);
                wceVar.w(false);
                function6.invoke();
            }
            o7l o7lVarQ2 = yg8.Q(fk3Var.b(l7lVar2), z3, new o1r((byte) 19), wceVar, r0);
            mok mokVarC4 = rj3.c(ka3Var2, r0);
            int iHashCode6 = Long.hashCode(wceVar.T);
            q2q q2qVarP6 = wceVar.p();
            o7l o7lVarF6 = e78.F(wceVar, o7lVarQ2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC4, wa1Var2);
            h7z.f(wceVar, q2qVarP6, wa1Var6);
            u.A(iHashCode6, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF6, wa1Var8);
            Function2 function13 = gh5Var;
            function13.invoke(wceVar, Integer.valueOf((i3 >> 12) & 14));
            wceVar.w(true);
            wceVar.w(true);
            cpyVar2 = cpyVar;
            e(cpyVar2, phw.e(l7lVar2, 1.0f), wceVar, ((i3 >> 3) & 14) | 48);
            wceVar.w(true);
            function2 = function6;
            function3 = function13;
        } else {
            wceVar.w0();
            function2 = function1;
            function3 = gh5Var2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((Object) ce30Var, (Object) cpyVar2, o7lVar, function2, (Object) function3, i, i2, (byte) 14);
        }
    }

    public static final void y(int i, int i2, rk5 rk5Var, o7l o7lVar, cpy cpyVar, cpy cpyVar2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1300747985);
        int i3 = i2 | (wceVar2.f(i) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(cpyVar) ? 32 : 16;
        }
        int i4 = i3 | (wceVar2.h(cpyVar2) ? 256 : 128) | (wceVar2.h(o7lVar) ? 2048 : 1024);
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            zfx.b.getClass();
            float f = y29.A;
            float f2 = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVar, f2, f, f2, f2);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarI0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var4);
            l7l l7lVar = l7l.b;
            o7l o7lVarA = fk3.a.a(phw.x(l7lVar, 3), jy9.g);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarA);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            ja3 ja3Var = jy9.n;
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            o7l o7lVarV = phw.v(l7lVar, 3);
            idu iduVarA = hdu.a(j42Var, ja3Var, wceVar2, 48);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, o7lVarV);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(String.valueOf(i));
            uhy uhyVar = new uhy(5);
            riy riyVar = riy.Size300;
            float f3 = qbi.d;
            vlfVar.y(apyVarF, null, uhyVar, null, riyVar, null, new tbi(0, f3, 0), 0, 1, null, wceVar2, 100687872, 0, 682);
            vlf vlfVar2 = vlfVar;
            wce wceVar3 = wceVar2;
            if (cpyVar == null) {
                wceVar3.F0(111144223);
                wceVar3.w(false);
            } else {
                wceVar3.F0(111144224);
                vlfVar2.y(cpyVar, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, 2.0f, 7), null, null, riy.Size100, null, new tbi(17, f3, 0), 0, 1, null, wceVar3, ((i4 >> 3) & 14) | 100687920, 0, 684);
                vlfVar2 = vlfVar2;
                wceVar3 = wceVar3;
                Unit unit = Unit.a;
                wceVar3.w(false);
            }
            wceVar3.w(true);
            wce wceVar4 = wceVar3;
            vlfVar2.t(cpyVar2, uiy.Size50, null, false, null, null, null, w09.d, null, null, 0, 1, null, 0, wceVar4, ((i4 >> 6) & 14) | 48, 384, 28412);
            wceVar = wceVar4;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1(i, cpyVar, cpyVar2, o7lVar, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0123  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:68:? A[RETURN, SYNTHETIC] */
    public static final void z(v1x v1xVar, final boolean z, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        boolean z2;
        o7l o7lVar3;
        f6s f6sVarE;
        l7l l7lVar;
        o7l o7lVar4;
        final long j;
        boolean zE;
        Object objO0;
        vuh vuhVar;
        long j2;
        boolean zE2;
        Object objO1;
        v1xVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1904739946);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(v1xVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.i(z) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar.t0(i3 & 1, z2)) {
                l7lVar = l7l.b;
                if (i4 != 0) {
                    o7lVar4 = l7lVar;
                } else {
                    o7lVar4 = o7lVar2;
                }
                o7l o7lVarW = phw.w(o7lVar4, 3);
                int i5 = i3 << 6;
                o7lVarW.getClass();
                mx8 mx8Var = zfx.a;
                hz8 hz8Var = hz8.d;
                j = hz8Var.a(wceVar, 0).a;
                zE = ((((i5 & 7168) ^ 3072) <= 2048 && wceVar.i(z)) || (i5 & 3072) == 2048) | wceVar.e(1.0f) | wceVar.g(j);
                objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zE || objO0 == pk5Var) {
                    objO0 = new Function1() { // from class: c1x
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            yr9 yr9Var = (yr9) obj;
                            yr9Var.getClass();
                            float fX0 = yr9Var.x0(1.0f);
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32))) << 32);
                            long j3 = j;
                            yr9.O0(yr9Var, j3, jFloatToRawIntBits, jFloatToRawIntBits2, fX0, 0, null, 496);
                            if (z) {
                                yr9.O0(yr9Var, j3, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), fX0, 0, null, 496);
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                }
                o7l o7lVarX = yg8.x(o7lVarW, (Function1) objO0);
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarX);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                idu iduVarA = hdu.a(al6.g, jy9.m, wceVar, 54);
                o7l o7lVar5 = o7lVar4;
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
                int i6 = v1xVar.a;
                cpy cpyVar = v1xVar.b;
                bpy bpyVar = new bpy(R.string.stats_distance);
                kdu kduVar = kdu.a;
                y(i6, 0, wceVar, kduVar.a(1.0f, l7lVar, true), cpyVar, bpyVar);
                int i7 = v1xVar.e;
                yoy yoyVar = new yoy(R.plurals.user_stats_activities_plural, i7);
                o7l o7lVarA = kduVar.a(1.0f, l7lVar, true);
                o7lVarA.getClass();
                j2 = hz8Var.a(wceVar, 0).a;
                zE2 = wceVar.e(1.0f) | wceVar.g(j2);
                objO1 = wceVar.o0();
                if (zE2 || objO1 == pk5Var) {
                    objO1 = new f9s(j2, (byte) 16);
                    wceVar.R0(objO1);
                }
                y(i7, 48, wceVar, yg8.x(o7lVarA, (Function1) objO1), null, yoyVar);
                y(v1xVar.c, 0, wceVar, kduVar.a(1.0f, l7lVar, true), v1xVar.d, new bpy(R.string.stats_time));
                wceVar.w(true);
                wceVar.w(true);
                o7lVar3 = o7lVar5;
            } else {
                wceVar.w0();
                o7lVar3 = o7lVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new w1x(v1xVar, z, o7lVar3, i, i2);
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        if ((i3 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar.t0(i3 & 1, z2)) {
            l7lVar = l7l.b;
            if (i4 != 0) {
                o7lVar4 = l7lVar;
            } else {
                o7lVar4 = o7lVar2;
            }
            o7l o7lVarW2 = phw.w(o7lVar4, 3);
            int i8 = i3 << 6;
            o7lVarW2.getClass();
            mx8 mx8Var2 = zfx.a;
            hz8 hz8Var2 = hz8.d;
            j = hz8Var2.a(wceVar, 0).a;
            zE = ((((i8 & 7168) ^ 3072) <= 2048 && wceVar.i(z)) || (i8 & 3072) == 2048) | wceVar.e(1.0f) | wceVar.g(j);
            objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (zE) {
                objO0 = new Function1() { // from class: c1x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        float fX0 = yr9Var.x0(1.0f);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32))) << 32);
                        long j3 = j;
                        yr9.O0(yr9Var, j3, jFloatToRawIntBits, jFloatToRawIntBits2, fX0, 0, null, 496);
                        if (z) {
                            yr9.O0(yr9Var, j3, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), fX0, 0, null, 496);
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            } else {
                objO0 = new Function1() { // from class: c1x
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        float fX0 = yr9Var.x0(1.0f);
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32))) << 32);
                        long j3 = j;
                        yr9.O0(yr9Var, j3, jFloatToRawIntBits, jFloatToRawIntBits2, fX0, 0, null, 496);
                        if (z) {
                            yr9.O0(yr9Var, j3, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L)))) & 4294967295L), fX0, 0, null, 496);
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            o7l o7lVarX2 = yg8.x(o7lVarW2, (Function1) objO0);
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarX2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, x05VarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            idu iduVarA2 = hdu.a(al6.g, jy9.m, wceVar, 54);
            o7l o7lVar6 = o7lVar4;
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            int i9 = v1xVar.a;
            cpy cpyVar2 = v1xVar.b;
            bpy bpyVar2 = new bpy(R.string.stats_distance);
            kdu kduVar2 = kdu.a;
            y(i9, 0, wceVar, kduVar2.a(1.0f, l7lVar, true), cpyVar2, bpyVar2);
            int i10 = v1xVar.e;
            yoy yoyVar2 = new yoy(R.plurals.user_stats_activities_plural, i10);
            o7l o7lVarA2 = kduVar2.a(1.0f, l7lVar, true);
            o7lVarA2.getClass();
            j2 = hz8Var2.a(wceVar, 0).a;
            zE2 = wceVar.e(1.0f) | wceVar.g(j2);
            objO1 = wceVar.o0();
            if (zE2) {
                objO1 = new f9s(j2, (byte) 16);
                wceVar.R0(objO1);
            } else {
                objO1 = new f9s(j2, (byte) 16);
                wceVar.R0(objO1);
            }
            y(i10, 48, wceVar, yg8.x(o7lVarA2, (Function1) objO1), null, yoyVar2);
            y(v1xVar.c, 0, wceVar, kduVar2.a(1.0f, l7lVar, true), v1xVar.d, new bpy(R.string.stats_time));
            wceVar.w(true);
            wceVar.w(true);
            o7lVar3 = o7lVar6;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w1x(v1xVar, z, o7lVar3, i, i2);
        }
    }
}
