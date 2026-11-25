package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.c;
import com.alltrails.infra.unit.formatting.NoUnitFormatAvailableException;
import com.facebook.FacebookException;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.maps.LayerPosition;
import com.mapbox.maps.MapView;
import com.mapbox.maps.TransitionOptions;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.EOFException;
import java.io.Serializable;
import java.security.MessageDigest;
import java.time.DayOfWeek;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class chj {
    public static byte a = 3;
    public static final /* synthetic */ int b = 0;
    public static final /* synthetic */ int c = 0;
    public static final /* synthetic */ int d = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r13v4, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v3 */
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
    public static final void A(oiu oiuVar, vt00 vt00Var, qt00 qt00Var, boolean z, Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i) {
        int i2;
        Function1 function3;
        ?? r13;
        ?? r0;
        int i3;
        pk5 pk5Var;
        ?? r14;
        fk3 fk3Var;
        bpy bpyVar;
        l7l l7lVar;
        boolean z2;
        Object obj;
        ka3 ka3Var = jy9.j;
        vt00Var.getClass();
        qt00Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(449692955);
        int i4 = i & 6;
        fk3 fk3Var2 = fk3.a;
        if (i4 == 0) {
            i2 = (wceVar.h(fk3Var2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(oiuVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(vt00Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar.h(qt00Var) : wceVar.j(qt00Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function0) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function1) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            function3 = function2;
            i2 |= wceVar.j(function3) ? 8388608 : 4194304;
        } else {
            function3 = function2;
        }
        ?? r30 = 1;
        r30 = 1;
        if (wceVar.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            l7l l7lVar2 = l7l.b;
            if (z) {
                wceVar.F0(800267127);
                o7l o7lVarZ = o41.Z(fk3Var2.a(l7lVar2, ka3Var));
                zfx.b.getClass();
                s9j.s((i2 >> 12) & SyslogConstants.LOG_ALERT, wceVar, ut3.F0(o7lVarZ, y29.G), function0);
                wceVar.w(false);
            } else {
                wceVar.F0(800503719);
                wceVar.w(false);
            }
            o7l o7lVarZ2 = o41.Z(fk3Var2.a(l7lVar2, ka3Var));
            zfx.b.getClass();
            float f = y29.G;
            int i5 = i2 >> 15;
            r(oiuVar, function1, function3, ut3.J0(o7lVarZ2, 0.0f, 0.0f, 0.0f, f, 7), wceVar, ((i2 >> 3) & 14) | (i5 & SyslogConstants.LOG_ALERT) | (i5 & 896));
            wce wceVar2 = wceVar;
            boolean zEquals = vt00Var.equals(st00.a);
            pk5 pk5Var2 = qk5.a;
            if (zEquals) {
                wceVar2.F0(800930341);
                e3o e3oVar = e3o.u;
                bpy bpyVar2 = new bpy(R.string.trip_assistant_result_feedback_confirmation_toast);
                boolean z3 = (i2 & 7168) == 2048 || ((i2 & 4096) != 0 && wceVar2.j(qt00Var));
                Object objO0 = wceVar2.o0();
                if (z3 || objO0 == pk5Var2) {
                    i3 = i2;
                    fk3Var = fk3Var2;
                    bpyVar = bpyVar2;
                    l7lVar = l7lVar2;
                    z2 = false;
                    ou00 ou00Var = new ou00(0, qt00Var, qt00.class, "onFeedbackConfirmationDismiss", "onFeedbackConfirmationDismiss()V", 0, (byte) 12);
                    wceVar2.R0(ou00Var);
                    obj = ou00Var;
                } else {
                    i3 = i2;
                    fk3Var = fk3Var2;
                    l7lVar = l7lVar2;
                    z2 = false;
                    bpyVar = bpyVar2;
                    obj = objO0;
                }
                c39 c39Var = c39.LONG;
                o7l o7lVarJ0 = ut3.J0(o41.Z(fk3Var.a(l7lVar, ka3Var)), 0.0f, 0.0f, 0.0f, f, 7);
                pk5Var = pk5Var2;
                e3oVar.g(bpyVar, (Function0) ((dfh) obj), o7lVarJ0, c39Var, null, null, null, null, null, null, null, false, wceVar2, 3072, 0, 4080);
                wce wceVar3 = wceVar2;
                wceVar3.w(z2);
                r0 = z2;
                r14 = wceVar3;
            } else {
                r0 = 0;
                i3 = i2;
                pk5Var = pk5Var2;
                wceVar2.F0(801307239);
                wceVar2.w(false);
                r14 = wceVar2;
            }
            if (vt00Var instanceof ut00) {
                r14.F0(801380709);
                int i6 = i3;
                int i7 = i6 & 7168;
                ?? r15 = (i7 == 2048 || ((i6 & 4096) != 0 && r14.j(qt00Var))) ? 1 : r0;
                Object objO1 = r14.o0();
                Object obj2 = objO1;
                if (r15 != 0 || objO1 == pk5Var) {
                    nu00 nu00Var = new nu00(1, qt00Var, qt00.class, "onShareFeedbackSubmit", "onShareFeedbackSubmit(Ljava/lang/String;)V", 0, (byte) 7);
                    r14.R0(nu00Var);
                    obj2 = nu00Var;
                }
                Function1 function4 = (Function1) ((dfh) obj2);
                if (i7 != 2048 && ((i6 & 4096) == 0 || !r14.j(qt00Var))) {
                    r30 = r0;
                }
                Object objO2 = r14.o0();
                Object obj3 = objO2;
                if (r30 != 0 || objO2 == pk5Var) {
                    ou00 ou00Var2 = new ou00(0, qt00Var, qt00.class, "onShareFeedbackCancel", "onShareFeedbackCancel()V", 0, HttpConstants.CR);
                    r14.R0(ou00Var2);
                    obj3 = ou00Var2;
                }
                uhj.s(r0, r14, (Function0) ((dfh) obj3), function4);
                r14.w(r0);
                r13 = r14;
            } else {
                r14.F0(801567143);
                r14.w(r0);
                r13 = r14;
            }
        } else {
            wce wceVar4 = wceVar;
            wceVar4.w0();
            r13 = wceVar4;
        }
        f6s f6sVarE = r13.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sz5(oiuVar, vt00Var, qt00Var, z, function0, function1, function2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static final void B(Feature feature, gf00 gf00Var, cc10 cc10Var, Resources resources) {
        n3l n3lVar;
        double dJ;
        if (gf00Var == null) {
            n3lVar = null;
        } else if (gf00Var instanceof ef00) {
            n3lVar = new n3l(((ef00) gf00Var).q);
        } else if (gf00Var instanceof cf00) {
            n3lVar = new n3l(((cf00) gf00Var).p);
        } else {
            n3lVar = null;
        }
        if (n3lVar != null) {
            double d2 = n3lVar.a;
            if (cc10Var != null) {
                if (cc10Var instanceof q3l) {
                    dJ = n3l.i(d2);
                } else if (cc10Var instanceof ggg) {
                    dJ = n3l.j(d2);
                }
                feature.addStringProperty(p9d.TrailDistance.getKey(), cc10Var.f(resources, d2, dJ >= 9.5d ? bc10.WHOLE_NUMBER : bc10.SINGLE_PLACE));
                return;
            }
            k530.a();
        }
    }

    public static final uhl C(dol dolVar, rk5 rk5Var) {
        return ut3.c0(oo3.r(dolVar.b.r()), null, null, rk5Var, 48, 2);
    }

    public static void D(String str, String str2) {
        if (L(3, str)) {
            Log.d(str, str2);
        }
    }

    public static void E(String str, String str2, Throwable th) {
        if (L(3, str)) {
            Log.d(str, str2, th);
        }
    }

    public static void F(String str, String str2) {
        if (L(6, str)) {
            Log.e(str, str2);
        }
    }

    public static void G(String str, String str2, Throwable th) {
        if (L(6, str)) {
            Log.e(str, str2, th);
        }
    }

    public static final Serializable H(lb10 lb10Var, Context context, int i) {
        String string;
        context.getClass();
        double value = lb10Var.getValue();
        String strValueOf = value == 0.0d ? String.valueOf((int) value) : String.format(Locale.getDefault(), d6e.h(i, "%.", "f"), Arrays.copyOf(new Object[]{Float.valueOf((float) value)}, 1));
        if (lb10Var instanceof xih) {
            string = context.getString(R.string.distance_kilometers_label, strValueOf);
        } else if (lb10Var instanceof w3l) {
            string = context.getString(R.string.distance_miles_label, strValueOf);
        } else if (lb10Var instanceof n3l) {
            string = context.getString(R.string.distance_meters_label, strValueOf);
        } else if (lb10Var instanceof uc4) {
            string = context.getString(R.string.distance_centimeters_label, strValueOf);
        } else if (lb10Var instanceof a4l) {
            string = context.getString(R.string.distance_millimeters_label, strValueOf);
        } else if (lb10Var instanceof lqc) {
            string = context.getString(R.string.distance_feet_label, strValueOf);
        } else {
            string = lb10Var instanceof xhg ? context.getString(R.string.distance_inches_label, strValueOf) : null;
        }
        if (string != null) {
            ect ectVar = gct.c;
            return string;
        }
        ect ectVar2 = gct.c;
        return new fct(new NoUnitFormatAvailableException());
    }

    public static final String I(String str, cs4 cs4Var) {
        cs4Var.getClass();
        if (!N(str)) {
            lr6.k("Invalid Code Verifier.");
            return null;
        }
        if (cs4Var == cs4.PLAIN) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(Charsets.b);
            bytes.getClass();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (Exception e) {
            throw new FacebookException(e);
        }
    }

    public static final bpy J(DayOfWeek dayOfWeek) {
        dayOfWeek.getClass();
        switch (kp20.a[dayOfWeek.ordinal()]) {
            case 1:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_monday);
            case 2:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_tuesday);
            case 3:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_wednesday);
            case 4:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_thursday);
            case 5:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_friday);
            case 6:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_saturday);
            case 7:
                return new bpy(R.string.trail_advanced_conditions_week_calendar_sunday);
            default:
                k530.a();
                return null;
        }
    }

    public static void K(String str, String str2) {
        if (L(4, str)) {
            Log.i(str, str2);
        }
    }

    public static boolean L(int i, String str) {
        return a <= i || Log.isLoggable(str, i);
    }

    public static final boolean M(fm3 fm3Var) {
        fm3Var.getClass();
        try {
            fm3 fm3Var2 = new fm3();
            long j = fm3Var.c;
            long j2 = 64;
            if (j <= 64) {
                j2 = j;
            }
            fm3Var.e(fm3Var2, 0L, j2);
            for (int i = 0; i < 16 && !fm3Var2.x0(); i++) {
                int iY = fm3Var2.y();
                if (Character.isISOControl(iY) && !Character.isWhitespace(iY)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
        }
    }

    public static final boolean N(String str) {
        if (str.length() != 0 && str.length() >= 43 && str.length() <= 128) {
            return new Regex("^[-._~A-Za-z0-9]+$").f(str);
        }
        return false;
    }

    public static final o7l O(long j, tfv tfvVar, tgv tgvVar) {
        vfv vfvVar = new vfv(j, tfvVar, tgvVar);
        kl8 kl8Var = new kl8();
        kl8Var.d = tfvVar;
        kl8Var.e = tgvVar;
        kl8Var.c = j;
        kl8Var.b = 0L;
        y03 y03Var = new y03(kl8Var, vfvVar, (byte) 4);
        msq msqVar = owx.a;
        return new mwx(kl8Var, vfvVar, null, y03Var, 4);
    }

    public static final ixs P(h4o h4oVar, c cVar, q3c q3cVar, Function0 function0, Function1 function1, Function0 function2, rk5 rk5Var) {
        cVar.getClass();
        q3cVar.getClass();
        wce wceVar = (wce) rk5Var;
        boolean zG = wceVar.g(300L);
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (zG || objO0 == pk5Var) {
            objO0 = new aq4();
            wceVar.R0(objO0);
        }
        aq4 aq4Var = (aq4) objO0;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            ixs ixsVar = new ixs(cVar, function1, q3cVar, function2, aq4Var, function0, h4oVar);
            wceVar.R0(ixsVar);
            objO1 = ixsVar;
        }
        return (ixs) objO1;
    }

    public static final eov Q(pau pauVar) {
        pauVar.getClass();
        int i = qau.a[pauVar.ordinal()];
        if (i == 1) {
            return eov.Hiking;
        }
        if (i == 2) {
            return eov.RoadBiking;
        }
        if (i == 3) {
            return eov.MountainBiking;
        }
        if (i == 4) {
            return eov.ScenicDriving;
        }
        if (i == 5) {
            return eov.OffRoadDriving;
        }
        k530.a();
        return null;
    }

    public static final vfx R(i1r i1rVar) {
        i1rVar.getClass();
        int i = n1r.a[i1rVar.ordinal()];
        if (i == 1) {
            mx8 mx8Var = zfx.a;
            return oy8.d;
        }
        if (i == 2) {
            mx8 mx8Var2 = zfx.a;
            return ny8.d;
        }
        k530.a();
        return null;
    }

    public static final w8g S(i1r i1rVar) {
        i1rVar.getClass();
        int i = n1r.a[i1rVar.ordinal()];
        if (i == 1) {
            return new w8g(R.drawable.plus_icon);
        }
        if (i == 2) {
            return new w8g(R.drawable.peak_icon);
        }
        k530.a();
        return null;
    }

    public static final Instant T(String str) {
        Object fctVar;
        if (str == null) {
            return null;
        }
        try {
            ect ectVar = gct.c;
            fctVar = Instant.parse(str);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return (Instant) (fctVar instanceof fct ? null : fctVar);
    }

    public static final LinkedHashMap U(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final tov V(pau pauVar) {
        pauVar.getClass();
        int i = qau.a[pauVar.ordinal()];
        if (i == 1) {
            return tov.Hike;
        }
        if (i == 2) {
            return tov.RoadBike;
        }
        if (i == 3) {
            return tov.MountainBike;
        }
        if (i == 4) {
            return tov.ScenicDrive;
        }
        if (i == 5) {
            return tov.OffroadDrive;
        }
        k530.a();
        return null;
    }

    public static String W(int i) {
        return d6e.h(i, "TileCoordinate(value=", ")");
    }

    public static final uoy X(lb10 lb10Var, int i, int i2) {
        return dpy.e(i, new apy(lb10Var.getValue() == 0.0d ? "0" : String.format(Locale.getDefault(), d6e.h(i2, "%.", "f"), Arrays.copyOf(new Object[]{Double.valueOf(lb10Var.getValue())}, 1))));
    }

    public static final xfx Y(i1r i1rVar) {
        i1rVar.getClass();
        int i = n1r.a[i1rVar.ordinal()];
        if (i == 1) {
            mx8 mx8Var = zfx.a;
            return k29.d;
        }
        if (i == 2) {
            mx8 mx8Var2 = zfx.a;
            return i29.d;
        }
        k530.a();
        return null;
    }

    public static final i1r Z(nnx nnxVar) {
        nnxVar.getClass();
        if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            return i1r.Plus;
        }
        if (Intrinsics.f(nnxVar, lnx.INSTANCE)) {
            return i1r.Peak;
        }
        k530.a();
        return null;
    }

    public static final void a(int i, int i2, rk5 rk5Var, o7l o7lVar, Function1 function1) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(818137769);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            elj eljVarV = shj.V(i, wceVar, i3 & 14);
            o7l o7lVarE = phw.e(phw.s(o7lVar, 0.0f, 640.0f), 1.0f);
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new dep(function1, (byte) 6);
                wceVar.R0(objO0);
            }
            e78.b(eljVarV, eo1.F(o7lVarE, (Function1) objO0), true, 1, ofj.i, wceVar, 1573248, 1572864, 4128696);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ll(i, i2, o7lVar, function1);
        }
    }

    public static final ji20 a0(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -934348968) {
            if (str.equals("review")) {
                return ji20.Review;
            }
            return null;
        }
        if (iHashCode == 107868) {
            if (str.equals(b40.PRESENTATION_TYPE_MAP)) {
                return ji20.Map;
            }
            return null;
        }
        if (iHashCode == 98712316 && str.equals("guide")) {
            return ji20.Guide;
        }
        return null;
    }

    public static final void b(bpy bpyVar, tfg tfgVar, bgg bggVar, git gitVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(467671240);
        int i2 = i | (wceVar.h(bpyVar) ? 4 : 2) | (wceVar.h(tfgVar) ? 32 : 16) | (wceVar.h(bggVar) ? 256 : 128) | (wceVar.j(gitVar) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf.u.J(bpyVar, null, null, null, null, 0, 0, null, null, null, wceVar, i2 & 14, 1022);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            egc.j.r(tfgVar, null, gitVar, isg.d0(bggVar), null, wceVar, ((i2 >> 3) & 14) | 1572864 | (i2 & 7168), 38);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xjr((Object) bpyVar, (Object) tfgVar, (Object) bggVar, (Object) gitVar, i, (byte) 2);
        }
    }

    public static final si20 b0(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 65) {
            if (iHashCode != 68) {
                if (iHashCode == 80 && str.equals("P")) {
                    return si20.Pending;
                }
            } else if (str.equals("D")) {
                return si20.Deleted;
            }
        } else if (str.equals("A")) {
            return si20.Active;
        }
        return si20.Unknown;
    }

    public static final void c(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2133606159);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 << 3;
            e3o.u.f(new bpy(R.string.parks_passport_stamp_book_error_message), function0, o7lVar, c39.SHORT, null, null, null, null, null, null, null, false, wceVar, (i3 & SyslogConstants.LOG_ALERT) | 3072 | (i3 & 896), 0, 4080);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar, i, (byte) 24);
        }
    }

    public static void c0(String str, String str2) {
        if (L(5, str)) {
            Log.w(str, str2);
        }
    }

    public static final void d(String str, boolean z, Function1 function1, rk5 rk5Var, int i) {
        Function1 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-841636145);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            gjk gjkVar = gjk.g;
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            apy apyVarF = dpy.f(str);
            bpy bpyVar = new bpy(R.string.expandable_text_more_2);
            tiy tiyVar = tiy.Size200;
            viy viyVar = viy.Size200;
            int i3 = i2 & 896;
            boolean z2 = i3 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new qhm(function1, (byte) 22);
                wceVar.R0(objO0);
            }
            gjkVar.T0(apyVarF, bpyVar, z, (Function0) objO0, tiyVar, viyVar, o7lVarH0, null, null, null, 5, null, wceVar, ((i2 << 3) & 896) | 221184, 2944);
            if (z) {
                wceVar.F0(837347614);
                e78.d(wceVar, phw.g(l7lVar, y29.A));
                boolean z3 = i3 == 256;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    function2 = function1;
                    objO1 = new qhm(function2, (byte) 23);
                    wceVar.R0(objO1);
                } else {
                    function2 = function1;
                }
                o7l o7lVarC = b.c(l7lVar, false, null, null, (Function0) objO1, 15);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarC);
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
                bpy bpyVar2 = new bpy(R.string.expandable_text_less);
                o7l o7lVarH1 = ut3.H0(l7lVar, f, 0.0f, 2);
                boolean z4 = i3 == 256;
                Object objO2 = wceVar.o0();
                if (z4 || objO2 == pk5Var) {
                    objO2 = new qhm(function2, (byte) 24);
                    wceVar.R0(objO2);
                }
                vlfVar.t(bpyVar2, viyVar, b.c(o7lVarH1, false, null, null, (Function0) objO2, 15), false, null, null, null, l29.d, null, null, 0, 1, ujy.c, 0, wceVar, 48, 3456, 20216);
                wceVar = wceVar;
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(838013587);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sj7(str, z, function1, i);
        }
    }

    public static void d0(String str, String str2, Throwable th) {
        if (L(5, str)) {
            Log.w(str, str2, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b9 A[LOOP:3: B:98:0x02b3->B:100:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x0327 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x0328  */
    /* JADX WARN: Code duplicated, block: B:107:0x0333  */
    /* JADX WARN: Code duplicated, block: B:109:0x0337  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:56:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0108  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x0217 A[LOOP:0: B:87:0x0211->B:89:0x0217, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x0255 A[LOOP:1: B:91:0x024f->B:93:0x0255, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x029d  */
    public static final void e(String str, fkw fkwVar, tth tthVar, pfx pfxVar, rk5 rk5Var, int i, int i2) {
        fkw fkwVar2;
        int i3;
        tth tthVar2;
        int i4;
        int i5;
        pk5 pk5Var;
        byte b2;
        Object objO0;
        Object objO1;
        boolean z;
        toj tojVar;
        MapView mapView;
        w04 w04Var;
        Object objO2;
        fkw fkwVar3;
        tth tthVar3;
        f6s f6sVarE;
        int i6;
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1731234188);
        b1 b1Var = wceVar.a;
        byte b3 = 4;
        int i7 = (i & 14) == 0 ? (wceVar.h(str) ? 4 : 2) | i : i;
        if ((i2 & 2) != 0) {
            i7 |= 48;
        } else if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i7 |= wceVar.h(null) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 896) == 0) {
                fkwVar2 = fkwVar;
                i7 |= wceVar.h(fkwVar2) ? 256 : 128;
            }
            i3 = i2 & 8;
            if (i3 != 0) {
                if ((i & 7168) == 0) {
                    tthVar2 = tthVar;
                    if (wceVar.h(tthVar2)) {
                        i4 = 2048;
                    } else {
                        i4 = 1024;
                    }
                    i7 |= i4;
                }
                if ((57344 & i) == 0) {
                    if (wceVar.h(pfxVar)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i7 |= i6;
                }
                if ((i7 & 46811) == 9362 || !wceVar.W()) {
                    wceVar.y0();
                    i5 = i & 1;
                    pk5Var = qk5.a;
                    b2 = 0;
                    if (i5 != 0 || wceVar.R()) {
                        if (i8 != 0) {
                            wceVar.G0(-492369756);
                            objO1 = wceVar.o0();
                            if (objO1 == pk5Var) {
                                objO1 = new fkw();
                                wceVar.R0(objO1);
                            }
                            wceVar.w(false);
                            fkwVar2 = (fkw) objO1;
                        }
                        if (i3 != 0) {
                            wceVar.G0(-492369756);
                            objO0 = wceVar.o0();
                            if (objO0 == pk5Var) {
                                objO0 = new tth();
                                wceVar.R0(objO0);
                            }
                            wceVar.w(false);
                            tthVar2 = (tth) objO0;
                        }
                    } else {
                        wceVar.w0();
                    }
                    wceVar.x();
                    wceVar.A0(-2113191271, str);
                    z = b1Var instanceof toj;
                    if (z) {
                        tojVar = (toj) b1Var;
                    } else {
                        tojVar = null;
                    }
                    if (tojVar == null) {
                        k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                        return;
                    }
                    mapView = tojVar.f;
                    w04Var = new w04(str, tojVar, pfxVar, b3);
                    wceVar.G0(-548224868);
                    if (!z) {
                        al6.s0();
                        throw null;
                    }
                    wceVar.B0();
                    if (wceVar.S) {
                        wceVar.o(w04Var);
                    } else {
                        wceVar.U0();
                    }
                    uhl uhlVar = pfxVar.c;
                    uhl uhlVar2 = pfxVar.b;
                    uhl uhlVar3 = pfxVar.g;
                    uhl uhlVar4 = pfxVar.e;
                    uhl uhlVar5 = pfxVar.f;
                    uhl uhlVar6 = pfxVar.d;
                    h7z.h(wceVar, (yir) ((nqw) uhlVar).getValue(), new hfx(pfxVar, b2));
                    h7z.h(wceVar, (q82) ((nqw) uhlVar6).getValue(), new hfx(pfxVar, (byte) 1));
                    h7z.h(wceVar, (xwr) ((nqw) uhlVar5).getValue(), new hfx(pfxVar, (byte) 2));
                    h7z.h(wceVar, (arw) ((nqw) uhlVar4).getValue(), new hfx(pfxVar, (byte) 3));
                    h7z.h(wceVar, (khy) ((nqw) uhlVar3).getValue(), new hfx(pfxVar, (byte) 4));
                    h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
                    h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
                    wceVar.G0(2120739712);
                    ((q82) ((nqw) uhlVar6).getValue()).a(wceVar, 0);
                    ((xwr) ((nqw) uhlVar5).getValue()).a(wceVar, 0);
                    ((arw) ((nqw) uhlVar4).getValue()).a(wceVar, 0);
                    ((khy) ((nqw) uhlVar3).getValue()).a(wceVar, 0);
                    ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
                    wceVar.G0(-492369756);
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new cfx();
                        wceVar.R0(objO2);
                    }
                    wceVar.w(false);
                    wceVar.G0(1232120127);
                    wceVar.w(false);
                    wceVar.G0(1232120199);
                    for (Map.Entry entry : fkwVar2.a.entrySet()) {
                        wceVar.A0(-1523631302, entry.getKey());
                        shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                    wceVar.G0(1232120341);
                    for (Map.Entry entry2 : tthVar2.a.entrySet()) {
                        wceVar.A0(-1523631160, entry2.getKey());
                        ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                    wceVar.G0(1232120508);
                    for (Map.Entry entry3 : ((bfx) ((nqw) pfxVar.a).getValue()).a.entrySet()) {
                        for (Map.Entry entry4 : ((wgg) entry3.getValue()).a.entrySet()) {
                            wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                            egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                            wceVar.w(false);
                        }
                    }
                    wceVar.w(false);
                    wceVar.A0(1232120744, (dfx) ((nqw) uhlVar2).getValue());
                    ((dfx) ((nqw) uhlVar2).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
                    wceVar.w(false);
                    wceVar.w(false);
                    wceVar.w(true);
                    wceVar.w(false);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                fkwVar3 = fkwVar2;
                tthVar3 = tthVar2;
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                f6sVarE.d = new m81((byte) 2, i, i2, str, fkwVar3, tthVar3, pfxVar);
            }
            i7 |= 3072;
            tthVar2 = tthVar;
            if ((57344 & i) == 0) {
                if (wceVar.h(pfxVar)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i7 |= i6;
            }
            if ((i7 & 46811) == 9362) {
                wceVar.y0();
                i5 = i & 1;
                pk5Var = qk5.a;
                b2 = 0;
                if (i5 != 0) {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                } else {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                }
                wceVar.x();
                wceVar.A0(-2113191271, str);
                z = b1Var instanceof toj;
                if (z) {
                    tojVar = (toj) b1Var;
                } else {
                    tojVar = null;
                }
                if (tojVar == null) {
                    k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                    return;
                }
                mapView = tojVar.f;
                w04Var = new w04(str, tojVar, pfxVar, b3);
                wceVar.G0(-548224868);
                if (!z) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.S) {
                    wceVar.o(w04Var);
                } else {
                    wceVar.U0();
                }
                uhl uhlVar7 = pfxVar.c;
                uhl uhlVar8 = pfxVar.b;
                uhl uhlVar9 = pfxVar.g;
                uhl uhlVar10 = pfxVar.e;
                uhl uhlVar11 = pfxVar.f;
                uhl uhlVar12 = pfxVar.d;
                h7z.h(wceVar, (yir) ((nqw) uhlVar7).getValue(), new hfx(pfxVar, b2));
                h7z.h(wceVar, (q82) ((nqw) uhlVar12).getValue(), new hfx(pfxVar, (byte) 1));
                h7z.h(wceVar, (xwr) ((nqw) uhlVar11).getValue(), new hfx(pfxVar, (byte) 2));
                h7z.h(wceVar, (arw) ((nqw) uhlVar10).getValue(), new hfx(pfxVar, (byte) 3));
                h7z.h(wceVar, (khy) ((nqw) uhlVar9).getValue(), new hfx(pfxVar, (byte) 4));
                h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
                h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
                wceVar.G0(2120739712);
                ((q82) ((nqw) uhlVar12).getValue()).a(wceVar, 0);
                ((xwr) ((nqw) uhlVar11).getValue()).a(wceVar, 0);
                ((arw) ((nqw) uhlVar10).getValue()).a(wceVar, 0);
                ((khy) ((nqw) uhlVar9).getValue()).a(wceVar, 0);
                ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.G0(-492369756);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new cfx();
                    wceVar.R0(objO2);
                }
                wceVar.w(false);
                wceVar.G0(1232120127);
                wceVar.w(false);
                wceVar.G0(1232120199);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631302, entry.getKey());
                    shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120341);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631160, entry2.getKey());
                    ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120508);
                while (r1.hasNext()) {
                    while (r9.hasNext()) {
                        wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                        egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                wceVar.A0(1232120744, (dfx) ((nqw) uhlVar8).getValue());
                ((dfx) ((nqw) uhlVar8).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.y0();
                i5 = i & 1;
                pk5Var = qk5.a;
                b2 = 0;
                if (i5 != 0) {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                } else {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                }
                wceVar.x();
                wceVar.A0(-2113191271, str);
                z = b1Var instanceof toj;
                if (z) {
                    tojVar = (toj) b1Var;
                } else {
                    tojVar = null;
                }
                if (tojVar == null) {
                    k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                    return;
                }
                mapView = tojVar.f;
                w04Var = new w04(str, tojVar, pfxVar, b3);
                wceVar.G0(-548224868);
                if (!z) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.S) {
                    wceVar.o(w04Var);
                } else {
                    wceVar.U0();
                }
                uhl uhlVar13 = pfxVar.c;
                uhl uhlVar14 = pfxVar.b;
                uhl uhlVar15 = pfxVar.g;
                uhl uhlVar16 = pfxVar.e;
                uhl uhlVar17 = pfxVar.f;
                uhl uhlVar18 = pfxVar.d;
                h7z.h(wceVar, (yir) ((nqw) uhlVar13).getValue(), new hfx(pfxVar, b2));
                h7z.h(wceVar, (q82) ((nqw) uhlVar18).getValue(), new hfx(pfxVar, (byte) 1));
                h7z.h(wceVar, (xwr) ((nqw) uhlVar17).getValue(), new hfx(pfxVar, (byte) 2));
                h7z.h(wceVar, (arw) ((nqw) uhlVar16).getValue(), new hfx(pfxVar, (byte) 3));
                h7z.h(wceVar, (khy) ((nqw) uhlVar15).getValue(), new hfx(pfxVar, (byte) 4));
                h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
                h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
                wceVar.G0(2120739712);
                ((q82) ((nqw) uhlVar18).getValue()).a(wceVar, 0);
                ((xwr) ((nqw) uhlVar17).getValue()).a(wceVar, 0);
                ((arw) ((nqw) uhlVar16).getValue()).a(wceVar, 0);
                ((khy) ((nqw) uhlVar15).getValue()).a(wceVar, 0);
                ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.G0(-492369756);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new cfx();
                    wceVar.R0(objO2);
                }
                wceVar.w(false);
                wceVar.G0(1232120127);
                wceVar.w(false);
                wceVar.G0(1232120199);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631302, entry.getKey());
                    shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120341);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631160, entry2.getKey());
                    ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120508);
                while (r1.hasNext()) {
                    while (r9.hasNext()) {
                        wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                        egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                wceVar.A0(1232120744, (dfx) ((nqw) uhlVar14).getValue());
                ((dfx) ((nqw) uhlVar14).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
            }
            fkwVar3 = fkwVar2;
            tthVar3 = tthVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new m81((byte) 2, i, i2, str, fkwVar3, tthVar3, pfxVar);
        }
        i7 |= 384;
        fkwVar2 = fkwVar;
        i3 = i2 & 8;
        if (i3 != 0) {
            if ((i & 7168) == 0) {
                tthVar2 = tthVar;
                if (wceVar.h(tthVar2)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i7 |= i4;
            }
            if ((57344 & i) == 0) {
                if (wceVar.h(pfxVar)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i7 |= i6;
            }
            if ((i7 & 46811) == 9362) {
                wceVar.y0();
                i5 = i & 1;
                pk5Var = qk5.a;
                b2 = 0;
                if (i5 != 0) {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                } else {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                }
                wceVar.x();
                wceVar.A0(-2113191271, str);
                z = b1Var instanceof toj;
                if (z) {
                    tojVar = (toj) b1Var;
                } else {
                    tojVar = null;
                }
                if (tojVar == null) {
                    k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                    return;
                }
                mapView = tojVar.f;
                w04Var = new w04(str, tojVar, pfxVar, b3);
                wceVar.G0(-548224868);
                if (!z) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.S) {
                    wceVar.o(w04Var);
                } else {
                    wceVar.U0();
                }
                uhl uhlVar19 = pfxVar.c;
                uhl uhlVar110 = pfxVar.b;
                uhl uhlVar111 = pfxVar.g;
                uhl uhlVar112 = pfxVar.e;
                uhl uhlVar113 = pfxVar.f;
                uhl uhlVar114 = pfxVar.d;
                h7z.h(wceVar, (yir) ((nqw) uhlVar19).getValue(), new hfx(pfxVar, b2));
                h7z.h(wceVar, (q82) ((nqw) uhlVar114).getValue(), new hfx(pfxVar, (byte) 1));
                h7z.h(wceVar, (xwr) ((nqw) uhlVar113).getValue(), new hfx(pfxVar, (byte) 2));
                h7z.h(wceVar, (arw) ((nqw) uhlVar112).getValue(), new hfx(pfxVar, (byte) 3));
                h7z.h(wceVar, (khy) ((nqw) uhlVar111).getValue(), new hfx(pfxVar, (byte) 4));
                h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
                h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
                wceVar.G0(2120739712);
                ((q82) ((nqw) uhlVar114).getValue()).a(wceVar, 0);
                ((xwr) ((nqw) uhlVar113).getValue()).a(wceVar, 0);
                ((arw) ((nqw) uhlVar112).getValue()).a(wceVar, 0);
                ((khy) ((nqw) uhlVar111).getValue()).a(wceVar, 0);
                ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.G0(-492369756);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new cfx();
                    wceVar.R0(objO2);
                }
                wceVar.w(false);
                wceVar.G0(1232120127);
                wceVar.w(false);
                wceVar.G0(1232120199);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631302, entry.getKey());
                    shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120341);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631160, entry2.getKey());
                    ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120508);
                while (r1.hasNext()) {
                    while (r9.hasNext()) {
                        wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                        egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                wceVar.A0(1232120744, (dfx) ((nqw) uhlVar110).getValue());
                ((dfx) ((nqw) uhlVar110).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
            } else {
                wceVar.y0();
                i5 = i & 1;
                pk5Var = qk5.a;
                b2 = 0;
                if (i5 != 0) {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                } else {
                    if (i8 != 0) {
                        wceVar.G0(-492369756);
                        objO1 = wceVar.o0();
                        if (objO1 == pk5Var) {
                            objO1 = new fkw();
                            wceVar.R0(objO1);
                        }
                        wceVar.w(false);
                        fkwVar2 = (fkw) objO1;
                    }
                    if (i3 != 0) {
                        wceVar.G0(-492369756);
                        objO0 = wceVar.o0();
                        if (objO0 == pk5Var) {
                            objO0 = new tth();
                            wceVar.R0(objO0);
                        }
                        wceVar.w(false);
                        tthVar2 = (tth) objO0;
                    }
                }
                wceVar.x();
                wceVar.A0(-2113191271, str);
                z = b1Var instanceof toj;
                if (z) {
                    tojVar = (toj) b1Var;
                } else {
                    tojVar = null;
                }
                if (tojVar == null) {
                    k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                    return;
                }
                mapView = tojVar.f;
                w04Var = new w04(str, tojVar, pfxVar, b3);
                wceVar.G0(-548224868);
                if (!z) {
                    al6.s0();
                    throw null;
                }
                wceVar.B0();
                if (wceVar.S) {
                    wceVar.o(w04Var);
                } else {
                    wceVar.U0();
                }
                uhl uhlVar115 = pfxVar.c;
                uhl uhlVar116 = pfxVar.b;
                uhl uhlVar117 = pfxVar.g;
                uhl uhlVar118 = pfxVar.e;
                uhl uhlVar119 = pfxVar.f;
                uhl uhlVar1110 = pfxVar.d;
                h7z.h(wceVar, (yir) ((nqw) uhlVar115).getValue(), new hfx(pfxVar, b2));
                h7z.h(wceVar, (q82) ((nqw) uhlVar1110).getValue(), new hfx(pfxVar, (byte) 1));
                h7z.h(wceVar, (xwr) ((nqw) uhlVar119).getValue(), new hfx(pfxVar, (byte) 2));
                h7z.h(wceVar, (arw) ((nqw) uhlVar118).getValue(), new hfx(pfxVar, (byte) 3));
                h7z.h(wceVar, (khy) ((nqw) uhlVar117).getValue(), new hfx(pfxVar, (byte) 4));
                h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
                h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
                wceVar.G0(2120739712);
                ((q82) ((nqw) uhlVar1110).getValue()).a(wceVar, 0);
                ((xwr) ((nqw) uhlVar119).getValue()).a(wceVar, 0);
                ((arw) ((nqw) uhlVar118).getValue()).a(wceVar, 0);
                ((khy) ((nqw) uhlVar117).getValue()).a(wceVar, 0);
                ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.G0(-492369756);
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    objO2 = new cfx();
                    wceVar.R0(objO2);
                }
                wceVar.w(false);
                wceVar.G0(1232120127);
                wceVar.w(false);
                wceVar.G0(1232120199);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631302, entry.getKey());
                    shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120341);
                while (r1.hasNext()) {
                    wceVar.A0(-1523631160, entry2.getKey());
                    ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                    wceVar.w(false);
                }
                wceVar.w(false);
                wceVar.G0(1232120508);
                while (r1.hasNext()) {
                    while (r9.hasNext()) {
                        wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                        egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                        wceVar.w(false);
                    }
                }
                wceVar.w(false);
                wceVar.A0(1232120744, (dfx) ((nqw) uhlVar116).getValue());
                ((dfx) ((nqw) uhlVar116).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
                wceVar.w(false);
                wceVar.w(false);
                wceVar.w(true);
                wceVar.w(false);
                wceVar.w(false);
            }
            fkwVar3 = fkwVar2;
            tthVar3 = tthVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE == null) {
                return;
            }
            f6sVarE.d = new m81((byte) 2, i, i2, str, fkwVar3, tthVar3, pfxVar);
        }
        i7 |= 3072;
        tthVar2 = tthVar;
        if ((57344 & i) == 0) {
            if (wceVar.h(pfxVar)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i7 |= i6;
        }
        if ((i7 & 46811) == 9362) {
            wceVar.y0();
            i5 = i & 1;
            pk5Var = qk5.a;
            b2 = 0;
            if (i5 != 0) {
                if (i8 != 0) {
                    wceVar.G0(-492369756);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new fkw();
                        wceVar.R0(objO1);
                    }
                    wceVar.w(false);
                    fkwVar2 = (fkw) objO1;
                }
                if (i3 != 0) {
                    wceVar.G0(-492369756);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new tth();
                        wceVar.R0(objO0);
                    }
                    wceVar.w(false);
                    tthVar2 = (tth) objO0;
                }
            } else {
                if (i8 != 0) {
                    wceVar.G0(-492369756);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new fkw();
                        wceVar.R0(objO1);
                    }
                    wceVar.w(false);
                    fkwVar2 = (fkw) objO1;
                }
                if (i3 != 0) {
                    wceVar.G0(-492369756);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new tth();
                        wceVar.R0(objO0);
                    }
                    wceVar.w(false);
                    tthVar2 = (tth) objO0;
                }
            }
            wceVar.x();
            wceVar.A0(-2113191271, str);
            z = b1Var instanceof toj;
            if (z) {
                tojVar = (toj) b1Var;
            } else {
                tojVar = null;
            }
            if (tojVar == null) {
                k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                return;
            }
            mapView = tojVar.f;
            w04Var = new w04(str, tojVar, pfxVar, b3);
            wceVar.G0(-548224868);
            if (!z) {
                al6.s0();
                throw null;
            }
            wceVar.B0();
            if (wceVar.S) {
                wceVar.o(w04Var);
            } else {
                wceVar.U0();
            }
            uhl uhlVar1111 = pfxVar.c;
            uhl uhlVar1112 = pfxVar.b;
            uhl uhlVar1113 = pfxVar.g;
            uhl uhlVar1114 = pfxVar.e;
            uhl uhlVar1115 = pfxVar.f;
            uhl uhlVar1116 = pfxVar.d;
            h7z.h(wceVar, (yir) ((nqw) uhlVar1111).getValue(), new hfx(pfxVar, b2));
            h7z.h(wceVar, (q82) ((nqw) uhlVar1116).getValue(), new hfx(pfxVar, (byte) 1));
            h7z.h(wceVar, (xwr) ((nqw) uhlVar1115).getValue(), new hfx(pfxVar, (byte) 2));
            h7z.h(wceVar, (arw) ((nqw) uhlVar1114).getValue(), new hfx(pfxVar, (byte) 3));
            h7z.h(wceVar, (khy) ((nqw) uhlVar1113).getValue(), new hfx(pfxVar, (byte) 4));
            h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
            h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
            wceVar.G0(2120739712);
            ((q82) ((nqw) uhlVar1116).getValue()).a(wceVar, 0);
            ((xwr) ((nqw) uhlVar1115).getValue()).a(wceVar, 0);
            ((arw) ((nqw) uhlVar1114).getValue()).a(wceVar, 0);
            ((khy) ((nqw) uhlVar1113).getValue()).a(wceVar, 0);
            ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
            wceVar.G0(-492369756);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new cfx();
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            wceVar.G0(1232120127);
            wceVar.w(false);
            wceVar.G0(1232120199);
            while (r1.hasNext()) {
                wceVar.A0(-1523631302, entry.getKey());
                shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.G0(1232120341);
            while (r1.hasNext()) {
                wceVar.A0(-1523631160, entry2.getKey());
                ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.G0(1232120508);
            while (r1.hasNext()) {
                while (r9.hasNext()) {
                    wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                    egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            wceVar.A0(1232120744, (dfx) ((nqw) uhlVar1112).getValue());
            ((dfx) ((nqw) uhlVar1112).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
            wceVar.w(false);
            wceVar.w(false);
            wceVar.w(true);
            wceVar.w(false);
            wceVar.w(false);
        } else {
            wceVar.y0();
            i5 = i & 1;
            pk5Var = qk5.a;
            b2 = 0;
            if (i5 != 0) {
                if (i8 != 0) {
                    wceVar.G0(-492369756);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new fkw();
                        wceVar.R0(objO1);
                    }
                    wceVar.w(false);
                    fkwVar2 = (fkw) objO1;
                }
                if (i3 != 0) {
                    wceVar.G0(-492369756);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new tth();
                        wceVar.R0(objO0);
                    }
                    wceVar.w(false);
                    tthVar2 = (tth) objO0;
                }
            } else {
                if (i8 != 0) {
                    wceVar.G0(-492369756);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new fkw();
                        wceVar.R0(objO1);
                    }
                    wceVar.w(false);
                    fkwVar2 = (fkw) objO1;
                }
                if (i3 != 0) {
                    wceVar.G0(-492369756);
                    objO0 = wceVar.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new tth();
                        wceVar.R0(objO0);
                    }
                    wceVar.w(false);
                    tthVar2 = (tth) objO0;
                }
            }
            wceVar.x();
            wceVar.A0(-2113191271, str);
            z = b1Var instanceof toj;
            if (z) {
                tojVar = (toj) b1Var;
            } else {
                tojVar = null;
            }
            if (tojVar == null) {
                k530.f("Illegal use of Style composable outside of MapboxMapComposable");
                return;
            }
            mapView = tojVar.f;
            w04Var = new w04(str, tojVar, pfxVar, b3);
            wceVar.G0(-548224868);
            if (!z) {
                al6.s0();
                throw null;
            }
            wceVar.B0();
            if (wceVar.S) {
                wceVar.o(w04Var);
            } else {
                wceVar.U0();
            }
            uhl uhlVar1117 = pfxVar.c;
            uhl uhlVar1118 = pfxVar.b;
            uhl uhlVar1119 = pfxVar.g;
            uhl uhlVar11110 = pfxVar.e;
            uhl uhlVar11111 = pfxVar.f;
            uhl uhlVar11112 = pfxVar.d;
            h7z.h(wceVar, (yir) ((nqw) uhlVar1117).getValue(), new hfx(pfxVar, b2));
            h7z.h(wceVar, (q82) ((nqw) uhlVar11112).getValue(), new hfx(pfxVar, (byte) 1));
            h7z.h(wceVar, (xwr) ((nqw) uhlVar11111).getValue(), new hfx(pfxVar, (byte) 2));
            h7z.h(wceVar, (arw) ((nqw) uhlVar11110).getValue(), new hfx(pfxVar, (byte) 3));
            h7z.h(wceVar, (khy) ((nqw) uhlVar1119).getValue(), new hfx(pfxVar, (byte) 4));
            h7z.f(wceVar, (TransitionOptions) ((nqw) pfxVar.i).getValue(), giv.m);
            h7z.f(wceVar, (hex) ((nqw) pfxVar.j).getValue(), giv.n);
            wceVar.G0(2120739712);
            ((q82) ((nqw) uhlVar11112).getValue()).a(wceVar, 0);
            ((xwr) ((nqw) uhlVar11111).getValue()).a(wceVar, 0);
            ((arw) ((nqw) uhlVar11110).getValue()).a(wceVar, 0);
            ((khy) ((nqw) uhlVar1119).getValue()).a(wceVar, 0);
            ((i9i) ((nqw) pfxVar.h).getValue()).a(mapView.getMapboxMapDeprecated(), wceVar, 8);
            wceVar.G0(-492369756);
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new cfx();
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            wceVar.G0(1232120127);
            wceVar.w(false);
            wceVar.G0(1232120199);
            while (r1.hasNext()) {
                wceVar.A0(-1523631302, entry.getKey());
                shj.B((String) entry.getKey(), (Function2) entry.getValue(), wceVar, 0);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.G0(1232120341);
            while (r1.hasNext()) {
                wceVar.A0(-1523631160, entry2.getKey());
                ghj.y((LayerPosition) entry2.getKey(), (Function2) entry2.getValue(), wceVar, 8);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.G0(1232120508);
            while (r1.hasNext()) {
                while (r9.hasNext()) {
                    wceVar.A0(-1962711859, wceVar.b0(entry3.getKey(), entry4.getKey()));
                    egj.K((String) entry3.getKey(), (String) entry4.getKey(), (Value) entry4.getValue(), wceVar, 512);
                    wceVar.w(false);
                }
            }
            wceVar.w(false);
            wceVar.A0(1232120744, (dfx) ((nqw) uhlVar1118).getValue());
            ((dfx) ((nqw) uhlVar1118).getValue()).f(mapView.getMapboxMapDeprecated(), wceVar, 8);
            wceVar.w(false);
            wceVar.w(false);
            wceVar.w(true);
            wceVar.w(false);
            wceVar.w(false);
        }
        fkwVar3 = fkwVar2;
        tthVar3 = tthVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new m81((byte) 2, i, i2, str, fkwVar3, tthVar3, pfxVar);
    }

    public static void e0(ArrayList arrayList, nb40 nb40Var) {
        String str = (String) nb40Var.e();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        arrayList.add(str);
    }

    public static final void f(blq blqVar, int i, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1421536496);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(blqVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            float textSizeScale = blqVar.getTextSizeScale();
            int animationDurationMillis = blqVar.getAnimationDurationMillis();
            uz6 uz6Var = yw8.b;
            float fFloatValue = ((Number) ub1.b(textSizeScale, uq50.o0(animationDurationMillis, 0, uz6Var, 2), "Intro text", wceVar, 3072, 20).getValue()).floatValue();
            j740.g(blqVar.getTextTargetVisibility(), isg.W(o7lVar, fFloatValue, fFloatValue), bpa.f(uq50.o0(blqVar.getAnimationDurationMillis(), 0, uz6Var, 2), 2), null, null, szr.K(1054500632, wceVar, new vu1(i, b2)), wceVar, 196608, 24);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ll((byte) 1, i, i2, blqVar, o7lVar);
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
    public static final void g(t1w t1wVar, Function1 function1, rk5 rk5Var, int i) {
        t1wVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-259185904);
        int i2 = i | (wceVar.h(t1wVar) ? 4 : 2);
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b2 = 18;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new xtx();
                wceVar.R0(objO0);
            }
            xtx xtxVar = (xtx) objO0;
            Unit unit = Unit.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new ewj(function1, t1wVar, null, b2);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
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
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            ka3 ka3Var2 = jy9.g;
            fk3 fk3Var = fk3.a;
            o7l o7lVarN = jq6.n(t1wVar.c, phw.e(fk3Var.a(l7lVar, ka3Var2), 1.0f), false);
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
            di diVar = t1wVar.a;
            boolean z2 = i3 == 32;
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new k5a(function1, (byte) 22);
                wceVar.R0(objO2);
            }
            Function1 function2 = (Function1) objO2;
            boolean z3 = (i4 == 4) | (i3 == 32);
            Object objO3 = wceVar.o0();
            if (z3 || objO3 == pk5Var) {
                objO3 = new xfi((Object) function1, (Object) t1wVar, (byte) 18);
                wceVar.R0(objO3);
            }
            Function0 function0 = (Function0) objO3;
            boolean z4 = i3 == 32;
            Object objO4 = wceVar.o0();
            if (z4 || objO4 == pk5Var) {
                objO4 = new ksk(function1, (byte) 10);
                wceVar.R0(objO4);
            }
            iyi.f(diVar, xtxVar, function2, function0, (Function0) objO4, phw.d(l7lVar, 1.0f), wceVar, 196608);
            tfg tfgVar = t1wVar.b;
            boolean z5 = i3 == 32;
            Object objO5 = wceVar.o0();
            if (z5 || objO5 == pk5Var) {
                objO5 = new k5a(function1, (byte) 23);
                wceVar.R0(objO5);
            }
            thj.d(tfgVar, (Function1) objO5, true, null, wceVar, 384, 8);
            wceVar.w(true);
            p(phw.d(l7lVar, 1.0f), wceVar, 6);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.button_cancel);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            o29 o29Var = o29.d;
            o7l o7lVarJ0 = ut3.J0(fk3Var.a(l7lVar, jy9.j), 0.0f, 0.0f, 0.0f, y29.G, 7);
            boolean zH = wceVar.h(xtxVar) | (i3 == 32);
            Object objO6 = wceVar.o0();
            if (zH || objO6 == pk5Var) {
                objO6 = new xfi(xtxVar, function1);
                wceVar.R0(objO6);
            }
            vlfVar.I(bpyVar, ut3.F0(b.c(o7lVarJ0, false, null, null, (Function0) objO6, 15), y29.D), null, o29Var, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 996);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4((Object) t1wVar, (Object) function1, i, (byte) 8);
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
    public static final void h(a210 a210Var, c5t c5tVar, eqm eqmVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        boolean z;
        e3o e3oVar = e3o.u;
        c5tVar.getClass();
        eqmVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-452716131);
        int i2 = i | (wceVar2.h(a210Var) ? 4 : 2) | (wceVar2.h(c5tVar) ? 32 : 16) | (wceVar2.h(eqmVar) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.h(o7lVar) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            pk5 pk5Var = qk5.a;
            byte b2 = 6;
            if (a210Var != null) {
                wceVar2.F0(-1268492303);
                z = (i2 & 7168) == 2048;
                Object objO0 = wceVar2.o0();
                if (z || objO0 == pk5Var) {
                    objO0 = new qhm(function1, (byte) 5);
                    wceVar2.R0(objO0);
                }
                swi.p(a210Var, (Function0) objO0, o7lVar, wceVar2, ((i2 >> 6) & 896) | (i2 & 14));
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                cpy cpyVar = c5tVar.a;
                if (cpyVar == null || !c5tVar.c) {
                    wceVar = wceVar2;
                    if (cpyVar != null) {
                        wceVar.F0(-667817090);
                        cpy cpyVar2 = c5tVar.a;
                        c39 c39Var = c5tVar.b;
                        z = (i2 & 7168) == 2048;
                        Object objO1 = wceVar.o0();
                        if (z || objO1 == pk5Var) {
                            objO1 = new qhm(function1, (byte) 7);
                            wceVar.R0(objO1);
                        }
                        e3oVar.g(cpyVar2, (Function0) objO1, o7lVar, c39Var, null, null, null, null, null, null, null, false, wceVar, (i2 >> 6) & 896, 0, 4080);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else if (eqmVar.a != null) {
                        wceVar.F0(-667443943);
                        cpy cpyVar3 = eqmVar.a;
                        mx8 mx8Var = mx8.a;
                        ax8 ax8Var = ax8.l;
                        c39 c39Var2 = c39.LONG;
                        z = (i2 & 7168) == 2048;
                        Object objO2 = wceVar.o0();
                        if (z || objO2 == pk5Var) {
                            objO2 = new qhm(function1, (byte) 8);
                            wceVar.R0(objO2);
                        }
                        e3oVar.g(cpyVar3, (Function0) objO2, o7lVar, c39Var2, ax8Var, null, null, null, null, null, null, false, wceVar, ((i2 >> 6) & 896) | 3072, 0, 4064);
                        wceVar = wceVar;
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-667149691);
                        wceVar.w(false);
                    }
                } else {
                    wceVar2.F0(-668205923);
                    cpy cpyVar4 = c5tVar.a;
                    c39 c39Var3 = c5tVar.b;
                    z = (i2 & 7168) == 2048;
                    Object objO3 = wceVar2.o0();
                    if (z || objO3 == pk5Var) {
                        objO3 = new qhm(function1, b2);
                        wceVar2.R0(objO3);
                    }
                    e3oVar.f(cpyVar4, (Function0) objO3, o7lVar, c39Var3, null, null, null, null, null, null, null, false, wceVar2, (i2 >> 6) & 896, 0, 4080);
                    wceVar = wceVar2;
                    wceVar.w(false);
                }
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(a210Var, c5tVar, eqmVar, function1, o7lVar, i, (byte) 7);
        }
    }

    public static final void i(int i, int i2, rk5 rk5Var, int i3) {
        byte b2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(741032029);
        int i4 = (wceVar.f(i) ? 4 : 2) | i3 | (wceVar.f(i2) ? 32 : 16);
        if (wceVar.t0(i4 & 1, (i4 & 19) != 18)) {
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.A, true, new b31((byte) 25)), jy9.m, wceVar, 48);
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
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.s;
            o29 o29Var = o29.d;
            ofjVar.o(bx8Var, null, phw.n(l7lVar, 16.0f), null, o29Var, wceVar, 432, 8);
            b2 = 1;
            vlf.u.I(dpy.e(R.string.parks_passport_stamp_book_parks_visited_count, dpy.f(String.valueOf(i)), dpy.f(String.valueOf(i2))), null, null, o29Var, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            b2 = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdf(i, i2, b2, i3);
        }
    }

    public static final void j(Function0 function0, Function1 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1152157715);
        int i2 = i | (wceVar2.j(function0) ? 4 : 2) | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128) | 3072;
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            String string = ((Resources) wceVar2.n(AndroidCompositionLocals_androidKt.c)).getString(R.string.park_highlight_pass_sheet_passes_fees);
            string.getClass();
            egc egcVar = egc.w;
            f7w f7wVar = f7w.MidExpanded;
            Map mapE = sjk.e(new Pair(f7wVar, new l6w(340.0f + fA)), new Pair(f7w.Hidden, m6w.b));
            o7lVar2 = l7l.b;
            wceVar = wceVar2;
            egcVar.j(o7lVar2, szr.K(900254199, wceVar2, new ggm(function0, string, function1, (byte) 7)), mapE, false, f7wVar, null, null, null, null, null, function2, null, null, wceVar, 24630, (i2 >> 6) & 14, 7144);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new d5p(function0, function1, function2, o7lVar2, i);
        }
    }

    public static final void k(int i, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, Function0 function1) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-977267460);
        int i2 = i | (wceVar.j(function0) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | 3072;
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarI0 = ut3.I0(o7lVarE, f, f, f, y29.H);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.h(fx8.C, null, null, m8g.Large, z19.d, wceVar, 3120, 4);
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.park_highlight_pass_sheet_title);
            riy riyVar = riy.Size400;
            l29 l29Var = l29.d;
            float f2 = y29.E;
            vlfVar.y(bpyVar, ut3.J0(l7lVar, 0.0f, f2, 0.0f, 0.0f, 13), new uhy(3), l29Var, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 992);
            vlfVar.I(new bpy(R.string.park_highlight_pass_sheet_body), ut3.H0(l7lVar, 0.0f, f2, 1), new uhy(3), l29Var, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 992);
            jy9 jy9Var = jy9.r;
            jy9Var.E(new bpy(R.string.park_highlight_pass_sheet_get_pass), new bpy(R.string.park_highlight_pass_sheet_get_pass), function0, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13), null, false, false, null, null, 0, 0, wceVar, (i2 << 6) & 896, 4080);
            jy9Var.y(dpy.f(str), new apy(str), function1, ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13), null, false, false, null, null, 0, 0, wceVar, i2 & 896, 4080);
            wceVar = wceVar;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sdl(function0, str, function1, o7lVar2, i);
        }
    }

    public static final void l(String str, boolean z, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        int i2;
        String str2;
        ia3 ia3Var;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        vuh vuhVar;
        wa1 wa1Var4;
        int i3;
        boolean z2;
        cpy bpyVar;
        gh5 gh5Var2 = gh5Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(926285213);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(gh5Var2) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarE, y29.G, 0.0f, 2);
            j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
            ia3 ia3Var2 = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var2, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarH0);
            jk5.j0.getClass();
            vuh vuhVar2 = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar2);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, x05VarA, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var7);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var8);
            if (z) {
                wceVar.F0(-2102695468);
                y8x y8xVar = y8x.a;
                bpy bpyVar2 = new bpy(R.string.permit_reminder_set_badge);
                j8x j8xVar = j8x.Strong;
                m8x m8xVar = m8x.Sm;
                mx8 mx8Var = mx8.a;
                wa1Var3 = wa1Var7;
                wa1Var4 = wa1Var5;
                ia3Var = ia3Var2;
                wa1Var = wa1Var6;
                wa1Var2 = wa1Var8;
                vuhVar = vuhVar2;
                i3 = 0;
                y8xVar.a(bpyVar2, v8x.a, null, j8xVar, m8xVar, bx8.t, false, wceVar, 27696, 196);
                wceVar.w(false);
            } else {
                ia3Var = ia3Var2;
                wa1Var = wa1Var6;
                wa1Var2 = wa1Var8;
                wa1Var3 = wa1Var7;
                vuhVar = vuhVar2;
                wa1Var4 = wa1Var5;
                i3 = 0;
                wceVar.F0(-2102331249);
                wceVar.w(false);
            }
            x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar, i3);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7l.b);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var4);
            h7z.f(wceVar, q2qVarP2, wa1Var);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var2);
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.permit_information_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            if (str != null) {
                str2 = str;
                z2 = true;
                cpy[] cpyVarArr = new cpy[1];
                cpyVarArr[i3] = new apy(str2);
                bpyVar = dpy.e(R.string.permit_section_required, cpyVarArr);
            } else {
                z2 = true;
                str2 = str;
                bpyVar = new bpy(R.string.permit_section_required_unnamed);
            }
            vlfVar.C(bpyVar, tiy.Size200, null, null, null, o29.d, 0, 0, null, wceVar, 48, 0, 988);
            wceVar = wceVar;
            wceVar.w(z2);
            gh5Var2 = gh5Var;
            hza.i((i2 >> 9) & 14, gh5Var2, wceVar, z2);
        } else {
            str2 = str;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) str2, z, (Object) o7lVar, (b4e) gh5Var2, i, (byte) 19);
        }
    }

    public static final void m(c1q c1qVar, Function1 function1, Function0 function0, Function0 function2, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1620105002);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(c1qVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function2) ? 2048 : 1024;
        }
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 = i3 | 24576;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i3 | (wceVar.h(o7lVar2) ? 16384 : 8192);
        }
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            o7l o7lVar4 = i5 != 0 ? l7l.b : o7lVar2;
            if (c1qVar.equals(z0q.a)) {
                wceVar.F0(2142755022);
                wceVar.w(false);
            } else if (c1qVar instanceof a1q) {
                wceVar.F0(2142757222);
                a1q a1qVar = (a1q) c1qVar;
                l(a1qVar.a, a1qVar.b, o7lVar4, p9q.d, wceVar, ((i4 >> 6) & 896) | 3072);
                wceVar.w(false);
            } else {
                if (!(c1qVar instanceof b1q)) {
                    throw yjx.p(wceVar, 2142753801, false);
                }
                wceVar.F0(2142766102);
                b1q b1qVar = (b1q) c1qVar;
                l(b1qVar.a, b1qVar.c, o7lVar4, szr.K(186617277, wceVar, new d5p(c1qVar, function2, function0, function1)), wceVar, ((i4 >> 6) & 896) | 3072);
                wceVar.w(false);
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b((Object) c1qVar, (Object) function1, function0, (b4e) function2, o7lVar3, i, i2, (byte) 3);
        }
    }

    public static final void n(int i, int i2, int i3, rk5 rk5Var, Function0 function0) {
        int i4;
        vlf vlfVar = vlf.t;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1139002714);
        int i5 = i3 | (wceVar.f(i) ? 4 : 2) | (wceVar.f(i2) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128);
        if (wceVar.t0(i5 & 1, (i5 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k);
            ka3 ka3Var = jy9.g;
            mok mokVarC = rj3.c(ka3Var, false);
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
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(blq.Init, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = androidx.compose.runtime.b.d(new uug(0L), vlfVar);
                wceVar.R0(objO1);
            }
            uhl uhlVar2 = (uhl) objO1;
            Unit unit = Unit.a;
            boolean z = (i5 & 896) == 256;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new ibd(function0, uhlVar, null, (byte) 28);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit, (Function2) objO2);
            o7l o7lVarA = fk3.a.a(l7lVar, ka3Var);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new hip(uhlVar2, (byte) 5);
                wceVar.R0(objO3);
            }
            a(i2, ((i5 >> 3) & 14) | 48, wceVar, o7lVarA, (Function1) objO3);
            o7l o7lVarE = phw.e(phw.g(l7lVar, cn1.b0(wceVar, (int) (((uug) uhlVar2.getValue()).a & 4294967295L))), 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            if (4.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            e78.d(wceVar, new uvh(4.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 4.0f, true));
            if (6.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(6.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 6.0f, true);
            mok mokVarC2 = rj3.c(jy9.d, false);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, uvhVar);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC2, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            i4 = i;
            f((blq) uhlVar.getValue(), i4, ut3.J0(l7lVar, 48.0f, 24.0f, 48.0f, 0.0f, 8), wceVar, (i5 << 3) & SyslogConstants.LOG_ALERT);
            jwo.r(wceVar, true, true, true);
        } else {
            i4 = i;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new udf(i4, i2, function0, i3, (byte) 1);
        }
    }

    public static final void o(q0x q0xVar, y0x y0xVar, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, rk5 rk5Var, int i) {
        int i2;
        Function0 function5;
        Function0 function6;
        boolean z;
        int i3;
        boolean z2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1188150042);
        int i4 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i4 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(q0xVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(y0xVar) : wceVar.j(y0xVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function5 = function2;
        }
        if ((1572864 & i) == 0) {
            function6 = function3;
            i2 |= wceVar.j(function6) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function6 = function3;
        }
        if ((12582912 & i) == 0) {
            i2 |= wceVar.j(function4) ? 8388608 : 4194304;
        }
        int i5 = i2;
        if (wceVar.t0(i5 & 1, (i5 & 4793491) != 4793490)) {
            zfx.b.getClass();
            float f = y29.E;
            l7l l7lVar = l7l.b;
            e78.d(wceVar, phw.g(l7lVar, f));
            o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            uvh uvhVarC = sh5.c(wceVar, o7lVarF, ik5.d, 1.0f, true);
            int i6 = i5 >> 3;
            int i7 = i5 >> 6;
            v(q0xVar, function1, uvhVarC, wceVar, (i6 & 14) | (i7 & SyslogConstants.LOG_ALERT));
            if (q0xVar.b() > 0) {
                wceVar.F0(-966368400);
                jy9 jy9Var = jy9.r;
                bpy bpyVar = new bpy(R.string.share_title);
                w8g w8gVar = new w8g(R.drawable.ic_share);
                i3 = i7;
                o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, f, 0.0f, y29.C, 5);
                z2 = false;
                z = true;
                jy9Var.E(bpyVar, new bpy(R.string.button_share_click_label), function0, o7lVarJ0, null, false, false, null, w8gVar, 0, 0, wceVar, i3 & 896, 3824);
                l7lVar = l7lVar;
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                z = true;
                i3 = i7;
                z2 = false;
                wceVar.F0(-965956782);
                wceVar.w(false);
            }
            wceVar.w(z);
            uyb uybVar = q0xVar.c;
            boolean z3 = q0xVar.b;
            uyb uybVar2 = uyb.h;
            int i8 = (i3 & 57344) | (i6 & SyslogConstants.LOG_ALERT) | 8 | (i3 & 7168);
            boolean z4 = z2;
            iym.j(uybVar, y0xVar, z3, function5, function6, wceVar, i8);
            if (q0xVar.d) {
                wceVar.F0(1353911909);
                c((i5 >> 21) & 14, wceVar, fk3Var.a(l7lVar, jy9.j), function4);
                wceVar.w(z4);
            } else {
                wceVar.F0(1354068552);
                wceVar.w(z4);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) q0xVar, (Object) y0xVar, (Object) function1, (Object) function0, (Object) function2, (Object) function3, (Object) function4, i, (byte) 12);
        }
    }

    public static final void p(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-699931195);
        if (wceVar.t0(i & 1, (i & 3) != 2)) {
            jy9 jy9Var = al6.f;
            ia3 ia3Var = jy9.p;
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVar, vz4.c(py8.d.d(wceVar), 0.92f), bb20.k);
            x05 x05VarA = v05.a(jy9Var, ia3Var, wceVar, 54);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            hct.k.g(0, 0, wceVar, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.D, 7), l29.d);
            vlf.u.I(new bpy(R.string.memory_recap_generating), null, new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 994);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 26);
        }
    }

    public static final void q(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(513217319);
        if (wceVar.t0(i & 1, i != 0)) {
            bx9 bx9Var = biw.a;
            vlf.c.s(false, ml6.b, wceVar, 48, 1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gsn(i, (byte) 2);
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
    public static final void r(oiu oiuVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        e3o e3oVar = e3o.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(742645744);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(oiuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 2048 : 1024;
        }
        if (!wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (oiuVar instanceof niu) {
            bpy bpyVarH = yjx.h(783140148, R.string.trip_assistant_result_save_success_toast, wceVar2);
            c39 c39Var = c39.LONG;
            bpy bpyVar = new bpy(R.string.trip_assistant_result_go_to_list_action);
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hny((Object) function1, (Object) oiuVar, (byte) 22);
                wceVar2.R0(objO0);
            }
            e3oVar.g(bpyVarH, function0, o7lVar, c39Var, null, null, bpyVar, null, null, (Function0) objO0, null, false, wceVar2, (i2 & SyslogConstants.LOG_ALERT) | 3072 | ((i2 >> 3) & 896), 0, 3504);
            wceVar = wceVar2;
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            if (Intrinsics.f(oiuVar, miu.a)) {
                e3oVar.f(yjx.h(783579790, R.string.trip_assistant_result_save_error_toast, wceVar), function0, o7lVar, c39.LONG, null, null, null, null, null, null, null, false, wceVar, (i2 & SyslogConstants.LOG_ALERT) | 3072 | ((i2 >> 3) & 896), 0, 4080);
                wceVar.w(false);
            } else {
                if (oiuVar != null) {
                    throw yjx.p(wceVar, 717996654, false);
                }
                wceVar.F0(718021076);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s((Object) oiuVar, function0, (b4e) function1, (Object) o7lVar, i, (byte) 22);
        }
    }

    public static final void s(Function0 function0, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1607283023);
        int i2 = i | (wceVar.j(function0) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.observation_safety_not_available_in_your_language);
            l29 l29Var = l29.d;
            vlfVar.t(bpyVar, tiy.Size200, null, false, null, null, null, l29Var, null, null, 0, 1, null, 0, wceVar, 48, 384, 28412);
            bpy bpyVarG = jwo.g(l7lVar, y29.A, wceVar, R.string.observation_safety_show_in_english);
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 17);
                wceVar.R0(objO0);
            }
            vlfVar.t(bpyVarG, viy.Size200, b.c(l7lVar, false, null, null, (Function0) objO0, 15), false, null, null, null, l29Var, null, null, 0, 1, ujy.c, 0, wceVar, 48, 3456, 20216);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zw(function0, i, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void t(bpy bpyVar, ncw ncwVar, o7l o7lVar, Function0 function0, x8g x8gVar, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function1;
        int i4;
        x8g x8gVar2;
        int i5;
        boolean z;
        Function0 function2;
        f6s f6sVarE;
        Function0 function3;
        x8g x8gVar3;
        ncwVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1900543943);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(bpyVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.f(ncwVar.ordinal()) ? 32 : 16;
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
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    x8gVar2 = x8gVar;
                    if (wceVar.h(x8gVar2)) {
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
                    if (i6 != 0) {
                        function3 = null;
                    } else {
                        function3 = function1;
                    }
                    if (i4 != 0) {
                        x8gVar3 = null;
                    } else {
                        x8gVar3 = x8gVar2;
                    }
                    b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1642254575, wceVar, new bli((Object) o7lVar, (Object) ncwVar, (Object) x8gVar3, (Object) bpyVar, (Object) function3, (byte) 27)), wceVar, 3120, 4);
                    x8gVar2 = x8gVar3;
                    function2 = function3;
                } else {
                    wceVar.w0();
                    function2 = function1;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new bi(bpyVar, ncwVar, o7lVar, function2, x8gVar2, i, i2, HttpConstants.CR);
                }
            }
            i3 |= 24576;
            x8gVar2 = x8gVar;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i4 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1642254575, wceVar, new bli((Object) o7lVar, (Object) ncwVar, (Object) x8gVar3, (Object) bpyVar, (Object) function3, (byte) 27)), wceVar, 3120, 4);
                x8gVar2 = x8gVar3;
                function2 = function3;
            } else {
                wceVar.w0();
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(bpyVar, ncwVar, o7lVar, function2, x8gVar2, i, i2, HttpConstants.CR);
            }
        }
        i3 |= 3072;
        function1 = function0;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                x8gVar2 = x8gVar;
                if (wceVar.h(x8gVar2)) {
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
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (i4 != 0) {
                    x8gVar3 = null;
                } else {
                    x8gVar3 = x8gVar2;
                }
                b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1642254575, wceVar, new bli((Object) o7lVar, (Object) ncwVar, (Object) x8gVar3, (Object) bpyVar, (Object) function3, (byte) 27)), wceVar, 3120, 4);
                x8gVar2 = x8gVar3;
                function2 = function3;
            } else {
                wceVar.w0();
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bi(bpyVar, ncwVar, o7lVar, function2, x8gVar2, i, i2, HttpConstants.CR);
            }
        }
        i3 |= 24576;
        x8gVar2 = x8gVar;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i6 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (i4 != 0) {
                x8gVar3 = null;
            } else {
                x8gVar3 = x8gVar2;
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1642254575, wceVar, new bli((Object) o7lVar, (Object) ncwVar, (Object) x8gVar3, (Object) bpyVar, (Object) function3, (byte) 27)), wceVar, 3120, 4);
            x8gVar2 = x8gVar3;
            function2 = function3;
        } else {
            wceVar.w0();
            function2 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi(bpyVar, ncwVar, o7lVar, function2, x8gVar2, i, i2, HttpConstants.CR);
        }
    }

    public static final void u(y0x y0xVar, Function0 function0, rk5 rk5Var, int i) {
        y0x y0xVar2;
        boolean z;
        y0x y0xVar3 = y0xVar;
        y0xVar3.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1627317988);
        int i2 = i | (wceVar.j(y0xVar3) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            uhl uhlVarU = hvo.u(y0xVar3.f, wceVar, 0);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean z2 = i3 == 4 || wceVar.j(y0xVar3);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new lqw(y0xVar3, b2);
                wceVar.R0(objO0);
            }
            d0f.i(unit, null, (Function1) objO0, wceVar, 6);
            l7l l7lVar = l7l.b;
            o7l o7lVarZ = o41.Z(phw.d(l7lVar, 1.0f));
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.l;
            String strD0 = uq50.d0(wceVar, R.string.button_back_content_description);
            String strD1 = uq50.d0(wceVar, R.string.button_back_on_click_label);
            zfx.b.getClass();
            vlfVar.x(bx8Var, strD0, strD1, ga20.m(ut3.J0(l7lVar, y29.C, 0.0f, 0.0f, 0.0f, 14), 2.0f), false, null, null, null, function0, wceVar, (i2 << 21) & 234881024, 240);
            r0x r0xVar = (r0x) uhlVarU.getValue();
            if (r0xVar != null) {
                if (r0xVar instanceof p0x) {
                    wceVar.F0(-1473831976);
                    o7l o7lVarH0 = ut3.H0(l7lVar, y29.G, 0.0f, 2);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
                    x(0, 0, wceVar, ut3.J0(l7lVar, 0.0f, y29.I, 0.0f, 0.0f, 13));
                    pgj.r(wceVar, 0);
                    wceVar.w(true);
                    wceVar.w(false);
                    y0xVar3 = y0xVar;
                    i = i;
                    z = true;
                } else if (r0xVar instanceof q0x) {
                    wceVar.F0(-1473459511);
                    mok mokVarC2 = rj3.c(ka3Var, false);
                    int iHashCode3 = Long.hashCode(wceVar.T);
                    q2q q2qVarP3 = wceVar.p();
                    o7l o7lVarF3 = e78.F(wceVar, l7lVar);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC2, wa1Var);
                    h7z.f(wceVar, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF3, wa1Var4);
                    q0x q0xVar = (q0x) r0xVar;
                    boolean z3 = i3 == 4 || wceVar.j(y0xVar);
                    Object objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var) {
                        y0xVar2 = y0xVar;
                        z = true;
                        objO1 = new esu(1, y0xVar2, y0x.class, "onParkStampClick", "onParkStampClick-VmMkun8(J)V", 0, (byte) 25);
                        wceVar.R0(objO1);
                    } else {
                        y0xVar2 = y0xVar;
                        z = true;
                    }
                    Function1 function1 = (Function1) ((dfh) objO1);
                    boolean z4 = (i3 == 4 || wceVar.j(y0xVar2)) ? z : false;
                    Object objO2 = wceVar.o0();
                    if (z4 || objO2 == pk5Var) {
                        objO2 = new jsn(0, y0xVar2, y0x.class, "onShareClick", "onShareClick()Lkotlinx/coroutines/Job;", 8, HttpConstants.CR);
                        wceVar.R0(objO2);
                    }
                    Function0 function2 = (Function0) objO2;
                    boolean z5 = (i3 == 4 || wceVar.j(y0xVar2)) ? z : false;
                    Object objO3 = wceVar.o0();
                    if (z5 || objO3 == pk5Var) {
                        objO3 = new jxw(0, y0xVar2, y0x.class, "onScrimClick", "onScrimClick()V", 0, (byte) 4);
                        wceVar.R0(objO3);
                    }
                    Function0 function3 = (Function0) ((dfh) objO3);
                    boolean z6 = (i3 == 4 || wceVar.j(y0xVar2)) ? z : false;
                    Object objO4 = wceVar.o0();
                    if (z6 || objO4 == pk5Var) {
                        objO4 = new jxw(0, y0xVar2, y0x.class, "onSwipeDismiss", "onSwipeDismiss()V", 0, (byte) 5);
                        wceVar.R0(objO4);
                    }
                    Function0 function4 = (Function0) ((dfh) objO4);
                    boolean z7 = (i3 == 4 || wceVar.j(y0xVar2)) ? z : false;
                    Object objO5 = wceVar.o0();
                    if (z7 || objO5 == pk5Var) {
                        objO5 = new jxw(0, y0xVar2, y0x.class, "hideCollectErrorToast", "hideCollectErrorToast()V", 0, (byte) 6);
                        wceVar.R0(objO5);
                    }
                    o(q0xVar, y0xVar, function1, function2, function3, function4, (Function0) ((dfh) objO5), wceVar, ((i2 << 6) & 896) | 518);
                    y0xVar3 = y0xVar;
                    wceVar.w(z);
                    wceVar.w(false);
                }
                wceVar.w(z);
            }
            throw yjx.p(wceVar, 1060834137, false);
        }
        i = i;
        wceVar.w0();
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e4w(y0xVar3, function0, i, (byte) 8);
        }
    }

    public static final void v(q0x q0xVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1865271126);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(q0xVar) ? 4 : 2) | i;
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
            b5f b5fVar = new b5f(3);
            zfx.b.getClass();
            float f = y29.G;
            byte b3 = 25;
            j42 j42Var = new j42(f, true, new b31(b3));
            j42 j42Var2 = new j42(f, true, new b31(b3));
            cso csoVar = new cso(0.0f, y29.I, 0.0f, 0.0f);
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new mdw(q0xVar, function1, b2);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            cm60.o(b5fVar, o7lVar, null, csoVar, j42Var, j42Var2, null, false, null, (Function1) objO0, wceVar, (i2 >> 3) & SyslogConstants.LOG_ALERT, 0, 916);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((byte) 14, i, o7lVar, (Object) q0xVar, (Object) function1);
        }
    }

    public static final void w(Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1619584818);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), !szr.D(wceVar), null, szr.K(1709552488, wceVar, new fgp(function0, (byte) 21)), wceVar, 3072, 4);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 22);
        }
    }

    public static final void x(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        o7l o7lVar2;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(777147017);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = (wceVar.h(o7lVar2) ? 4 : 2) | i;
        }
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7l o7lVar3 = i4 != 0 ? l7l.b : o7lVar2;
            Locale locale = Resources.getSystem().getConfiguration().getLocales().get(0);
            locale.getClass();
            int i5 = Intrinsics.f(locale.getCountry(), "US") ? R.string.parks_passport_stamp_book_heading_us_locale : R.string.parks_passport_stamp_book_heading_non_us_locale;
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(uq50.d0(wceVar, i5));
            riy riyVar = riy.Size400;
            zfx.b.getClass();
            vlfVar.y(apyVarF, ut3.H0(o7lVar3, 0.0f, y29.D, 1), null, null, riyVar, null, null, 0, 0, null, wceVar, 24576, 0, 1004);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new e51((byte) 7, i, i2, o7lVar2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x013d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:114:0x015f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x0165  */
    /* JADX WARN: Code duplicated, block: B:120:0x017c A[LOOP:0: B:118:0x0176->B:120:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:124:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:132:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:135:0x01f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:139:0x020c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0224  */
    /* JADX WARN: Code duplicated, block: B:144:0x0227  */
    /* JADX WARN: Code duplicated, block: B:147:0x022e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x0230  */
    /* JADX WARN: Code duplicated, block: B:151:0x0235  */
    /* JADX WARN: Code duplicated, block: B:155:0x026f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0271  */
    /* JADX WARN: Code duplicated, block: B:159:0x029a  */
    /* JADX WARN: Code duplicated, block: B:160:0x029e  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:168:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:173:0x030b  */
    /* JADX WARN: Code duplicated, block: B:175:0x030f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0316  */
    /* JADX WARN: Code duplicated, block: B:181:0x0358  */
    /* JADX WARN: Code duplicated, block: B:183:0x037c  */
    /* JADX WARN: Code duplicated, block: B:186:0x038c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0399  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:45:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:49:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0104  */
    /* JADX WARN: Code duplicated, block: B:95:0x010d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:96:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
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
    public static final void y(tfg tfgVar, ofy ofyVar, gf00 gf00Var, boolean z, wcq wcqVar, boolean z2, mf00 mf00Var, rk5 rk5Var, int i, int i2) {
        boolean z3;
        int i3;
        int iOrdinal;
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        mf00 mf00Var2;
        int i8;
        boolean z5;
        wcq wcqVar2;
        boolean z6;
        mf00 mf00Var3;
        boolean z7;
        f6s f6sVarE;
        boolean z8;
        wcq wcqVar3;
        Context context;
        boolean z9;
        Object objO0;
        pk5 pk5Var;
        Object obj;
        cc10 cc10Var;
        Object objO1;
        String str;
        boolean zH;
        Object objO2;
        xje xjeVar;
        boolean z10;
        boolean zH2;
        Object objO3;
        ArrayList arrayList;
        Context context2;
        Object objO4;
        String str2;
        boolean zH3;
        Object objO5;
        boolean z11;
        boolean zH4;
        Object objO6;
        lje ljeVar;
        boolean z12;
        Object objO7;
        uhl uhlVar;
        float f;
        boolean zI;
        Object objO8;
        mf00 mf00Var4;
        if00 if00Var;
        mf00 mf00Var5;
        xje xjeVar2;
        mf00 mf00Var6;
        mf00 mf00Var7;
        long jD;
        tfgVar.getClass();
        ofyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1381243578);
        int i9 = (i & 6) == 0 ? (wceVar.h(tfgVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i9 |= (i & 64) == 0 ? wceVar.h(ofyVar) : wceVar.j(ofyVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i9 |= wceVar.h(gf00Var) ? 256 : 128;
        }
        int i10 = i2 & 8;
        if (i10 == 0) {
            if ((i & 3072) == 0) {
                z3 = z;
                i9 |= wceVar.i(z3) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                i9 |= 24576;
            } else if ((i & 24576) == 0) {
                if (wcqVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = wcqVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i9 |= i4;
            }
            i5 = i2 & 32;
            if (i5 != 0) {
                if ((196608 & i) == 0) {
                    z4 = z2;
                    if (wceVar.i(z4)) {
                        i6 = 131072;
                    } else {
                        i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i9 |= i6;
                }
                i7 = i2 & 64;
                if (i7 != 0) {
                    i9 |= 1572864;
                    mf00Var2 = mf00Var;
                } else {
                    mf00Var2 = mf00Var;
                    if ((i & 1572864) == 0) {
                        if (wceVar.h(mf00Var2)) {
                            i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i8 = 524288;
                        }
                        i9 |= i8;
                    }
                }
                if ((i9 & 599187) != 599186) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (wceVar.t0(i9 & 1, z5)) {
                    if (i10 != 0) {
                        z8 = true;
                    } else {
                        z8 = z3;
                    }
                    if (i3 != 0) {
                        wcqVar3 = wcq.Default;
                    } else {
                        wcqVar3 = wcqVar;
                    }
                    if (i5 != 0) {
                        z4 = false;
                    }
                    if (i7 != 0) {
                        mf00Var2 = null;
                    }
                    context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                    if ((i9 & 458752) == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (z9 || objO0 == pk5Var) {
                        if (z4) {
                            obj = q3l.a;
                        } else {
                            obj = ggg.a;
                        }
                        objO0 = obj;
                        wceVar.R0(objO0);
                    }
                    cc10Var = (cc10) objO0;
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var) {
                        objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    str = (String) objO1;
                    zH = wceVar.h(null);
                    objO2 = wceVar.o0();
                    if (zH || objO2 == pk5Var) {
                        objO2 = new xje(str);
                        Unit unit = Unit.a;
                        wceVar.R0(objO2);
                    }
                    xjeVar = (xje) objO2;
                    if ((i9 & 14) == 4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH2 = z10 | wceVar.h(cc10Var);
                    objO3 = wceVar.o0();
                    if (!zH2 || objO3 == pk5Var) {
                        arrayList = new ArrayList(jz4.q(10, tfgVar));
                        for (gf00 gf00Var2 : tfgVar.b) {
                            Context context3 = context;
                            Feature featureS = kf60.S(gf00Var2);
                            Resources resources = context3.getResources();
                            resources.getClass();
                            B(featureS, gf00Var2, cc10Var, resources);
                            arrayList.add(featureS);
                            context = context3;
                        }
                        context2 = context;
                        objO3 = new lje(new hfj(arrayList));
                        wceVar.R0(objO3);
                    } else {
                        context2 = context;
                    }
                    xjeVar.j((lje) objO3);
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    str2 = (String) objO4;
                    zH3 = wceVar.h(null);
                    objO5 = wceVar.o0();
                    if (zH3 || objO5 == pk5Var) {
                        objO5 = new xje(str2);
                        Unit unit2 = Unit.a;
                        wceVar.R0(objO5);
                    }
                    xje xjeVar3 = (xje) objO5;
                    if ((i9 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zH4 = z11 | wceVar.h(cc10Var);
                    objO6 = wceVar.o0();
                    if (zH4 || objO6 == pk5Var) {
                        if (gf00Var != null) {
                            Feature featureS2 = kf60.S(gf00Var);
                            Resources resources2 = context2.getResources();
                            resources2.getClass();
                            B(featureS2, gf00Var, cc10Var, resources2);
                            ljeVar = new lje(featureS2);
                        } else {
                            ljeVar = new lje("");
                        }
                        objO6 = ljeVar;
                        wceVar.R0(objO6);
                    }
                    xjeVar3.j((lje) objO6);
                    if ((57344 & i9) == 16384) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    objO7 = wceVar.o0();
                    if (z12 || objO7 == pk5Var) {
                        objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                        wceVar.R0(objO7);
                    }
                    uhlVar = (uhl) objO7;
                    f = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
                    zI = wceVar.i(((Boolean) uhlVar.getValue()).booleanValue()) | wceVar.e(f);
                    objO8 = wceVar.o0();
                    if (zI || objO8 == pk5Var) {
                        objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                        wceVar.R0(objO8);
                    }
                    lf00 lf00Var = (lf00) objO8;
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        mf00Var4 = mf00Var2;
                    } else {
                        mf00Var4 = null;
                    }
                    int i11 = (i9 << 12) & 458752;
                    wcq wcqVar4 = wcqVar3;
                    shj.H(lf00Var, f, zBooleanValue, xjeVar, mf00Var4, ofyVar, wceVar, i11);
                    if00Var = lf00Var.c;
                    boolean zBooleanValue2 = ((Boolean) uhlVar.getValue()).booleanValue();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        mf00Var5 = mf00Var2;
                    } else {
                        mf00Var5 = null;
                    }
                    iaj.J(lf00Var, f, zBooleanValue2, xjeVar, mf00Var5, ofyVar, wceVar, i11);
                    boolean zBooleanValue3 = ((Boolean) uhlVar.getValue()).booleanValue();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        xjeVar2 = xjeVar;
                        mf00Var6 = mf00Var2;
                    } else {
                        xjeVar2 = xjeVar;
                        mf00Var6 = null;
                    }
                    shj.w(lf00Var, f, zBooleanValue3, xjeVar3, mf00Var6, ofyVar, wceVar, i11);
                    boolean zBooleanValue4 = ((Boolean) uhlVar.getValue()).booleanValue();
                    if (((Boolean) uhlVar.getValue()).booleanValue()) {
                        mf00Var7 = mf00Var2;
                    } else {
                        mf00Var7 = null;
                    }
                    iaj.D(lf00Var, f, zBooleanValue4, xjeVar3, mf00Var7, ofyVar, wceVar, i11);
                    if (z8) {
                        wceVar.F0(1456965910);
                        mx8 mx8Var = zfx.a;
                        jD = kz8.d.d(wceVar);
                        s2l s2lVar = s2l.t;
                        String id = esh.Trails.getId();
                        int i12 = if00Var.a.a;
                        s7g s7gVar = s7g.CENTER;
                        Boolean bool = Boolean.FALSE;
                        x6d x6dVar = new x6d("trail_pin_cluster_image_id", i12, s7gVar, bool, null, null, 480);
                        List list = if00Var.b;
                        if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                            jD = vz4.e;
                        }
                        s2lVar.l(xjeVar2, new u6d(id, x6dVar, new mad(fpy.a, new vz4(jD), list, bool, null, 968)), wceVar, 0);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(1458047996);
                        wceVar.w(false);
                    }
                    wcqVar2 = wcqVar4;
                    z6 = z8;
                } else {
                    wceVar.w0();
                    wcqVar2 = wcqVar;
                    z6 = z3;
                }
                mf00Var3 = mf00Var2;
                z7 = z4;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ku7(tfgVar, ofyVar, gf00Var, z6, wcqVar2, z7, mf00Var3, i, i2);
                }
            }
            i9 |= 196608;
            z4 = z2;
            i7 = i2 & 64;
            if (i7 != 0) {
                i9 |= 1572864;
                mf00Var2 = mf00Var;
            } else {
                mf00Var2 = mf00Var;
                if ((i & 1572864) == 0) {
                    if (wceVar.h(mf00Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i9 |= i8;
                }
            }
            if ((i9 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i9 & 1, z5)) {
                if (i10 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i3 != 0) {
                    wcqVar3 = wcq.Default;
                } else {
                    wcqVar3 = wcqVar;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    mf00Var2 = null;
                }
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                if ((i9 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z9) {
                    if (z4) {
                        obj = q3l.a;
                    } else {
                        obj = ggg.a;
                    }
                    objO0 = obj;
                    wceVar.R0(objO0);
                } else {
                    if (z4) {
                        obj = q3l.a;
                    } else {
                        obj = ggg.a;
                    }
                    objO0 = obj;
                    wceVar.R0(objO0);
                }
                cc10Var = (cc10) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str = (String) objO1;
                zH = wceVar.h(null);
                objO2 = wceVar.o0();
                if (zH) {
                    objO2 = new xje(str);
                    Unit unit3 = Unit.a;
                    wceVar.R0(objO2);
                } else {
                    objO2 = new xje(str);
                    Unit unit4 = Unit.a;
                    wceVar.R0(objO2);
                }
                xjeVar = (xje) objO2;
                if ((i9 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zH2 = z10 | wceVar.h(cc10Var);
                objO3 = wceVar.o0();
                if (zH2) {
                    arrayList = new ArrayList(jz4.q(10, tfgVar));
                    while (r13.hasNext()) {
                        Context context4 = context;
                        Feature featureS3 = kf60.S(gf00Var2);
                        Resources resources3 = context4.getResources();
                        resources3.getClass();
                        B(featureS3, gf00Var2, cc10Var, resources3);
                        arrayList.add(featureS3);
                        context = context4;
                    }
                    context2 = context;
                    objO3 = new lje(new hfj(arrayList));
                    wceVar.R0(objO3);
                } else {
                    arrayList = new ArrayList(jz4.q(10, tfgVar));
                    while (r13.hasNext()) {
                        Context context5 = context;
                        Feature featureS4 = kf60.S(gf00Var2);
                        Resources resources4 = context5.getResources();
                        resources4.getClass();
                        B(featureS4, gf00Var2, cc10Var, resources4);
                        arrayList.add(featureS4);
                        context = context5;
                    }
                    context2 = context;
                    objO3 = new lje(new hfj(arrayList));
                    wceVar.R0(objO3);
                }
                xjeVar.j((lje) objO3);
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str2 = (String) objO4;
                zH3 = wceVar.h(null);
                objO5 = wceVar.o0();
                if (zH3) {
                    objO5 = new xje(str2);
                    Unit unit5 = Unit.a;
                    wceVar.R0(objO5);
                } else {
                    objO5 = new xje(str2);
                    Unit unit6 = Unit.a;
                    wceVar.R0(objO5);
                }
                xje xjeVar4 = (xje) objO5;
                if ((i9 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zH4 = z11 | wceVar.h(cc10Var);
                objO6 = wceVar.o0();
                if (zH4) {
                    if (gf00Var != null) {
                        Feature featureS5 = kf60.S(gf00Var);
                        Resources resources5 = context2.getResources();
                        resources5.getClass();
                        B(featureS5, gf00Var, cc10Var, resources5);
                        ljeVar = new lje(featureS5);
                    } else {
                        ljeVar = new lje("");
                    }
                    objO6 = ljeVar;
                    wceVar.R0(objO6);
                } else {
                    if (gf00Var != null) {
                        Feature featureS6 = kf60.S(gf00Var);
                        Resources resources6 = context2.getResources();
                        resources6.getClass();
                        B(featureS6, gf00Var, cc10Var, resources6);
                        ljeVar = new lje(featureS6);
                    } else {
                        ljeVar = new lje("");
                    }
                    objO6 = ljeVar;
                    wceVar.R0(objO6);
                }
                xjeVar4.j((lje) objO6);
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO7 = wceVar.o0();
                if (z12) {
                    objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                    wceVar.R0(objO7);
                } else {
                    objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                    wceVar.R0(objO7);
                }
                uhlVar = (uhl) objO7;
                f = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
                zI = wceVar.i(((Boolean) uhlVar.getValue()).booleanValue()) | wceVar.e(f);
                objO8 = wceVar.o0();
                if (zI) {
                    objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                    wceVar.R0(objO8);
                } else {
                    objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                    wceVar.R0(objO8);
                }
                lf00 lf00Var2 = (lf00) objO8;
                boolean zBooleanValue5 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var4 = mf00Var2;
                } else {
                    mf00Var4 = null;
                }
                int i13 = (i9 << 12) & 458752;
                wcq wcqVar5 = wcqVar3;
                shj.H(lf00Var2, f, zBooleanValue5, xjeVar, mf00Var4, ofyVar, wceVar, i13);
                if00Var = lf00Var2.c;
                boolean zBooleanValue6 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var5 = mf00Var2;
                } else {
                    mf00Var5 = null;
                }
                iaj.J(lf00Var2, f, zBooleanValue6, xjeVar, mf00Var5, ofyVar, wceVar, i13);
                boolean zBooleanValue7 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    xjeVar2 = xjeVar;
                    mf00Var6 = mf00Var2;
                } else {
                    xjeVar2 = xjeVar;
                    mf00Var6 = null;
                }
                shj.w(lf00Var2, f, zBooleanValue7, xjeVar4, mf00Var6, ofyVar, wceVar, i13);
                boolean zBooleanValue8 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var7 = mf00Var2;
                } else {
                    mf00Var7 = null;
                }
                iaj.D(lf00Var2, f, zBooleanValue8, xjeVar4, mf00Var7, ofyVar, wceVar, i13);
                if (z8) {
                    wceVar.F0(1456965910);
                    mx8 mx8Var2 = zfx.a;
                    jD = kz8.d.d(wceVar);
                    s2l s2lVar2 = s2l.t;
                    String id2 = esh.Trails.getId();
                    int i14 = if00Var.a.a;
                    s7g s7gVar2 = s7g.CENTER;
                    Boolean bool2 = Boolean.FALSE;
                    x6d x6dVar2 = new x6d("trail_pin_cluster_image_id", i14, s7gVar2, bool2, null, null, 480);
                    List list2 = if00Var.b;
                    if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                        jD = vz4.e;
                    }
                    s2lVar2.l(xjeVar2, new u6d(id2, x6dVar2, new mad(fpy.a, new vz4(jD), list2, bool2, null, 968)), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1458047996);
                    wceVar.w(false);
                }
                wcqVar2 = wcqVar5;
                z6 = z8;
            } else {
                wceVar.w0();
                wcqVar2 = wcqVar;
                z6 = z3;
            }
            mf00Var3 = mf00Var2;
            z7 = z4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(tfgVar, ofyVar, gf00Var, z6, wcqVar2, z7, mf00Var3, i, i2);
            }
        }
        i9 |= 3072;
        z3 = z;
        i3 = i2 & 16;
        if (i3 != 0) {
            i9 |= 24576;
        } else if ((i & 24576) == 0) {
            if (wcqVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = wcqVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i9 |= i4;
        }
        i5 = i2 & 32;
        if (i5 != 0) {
            if ((196608 & i) == 0) {
                z4 = z2;
                if (wceVar.i(z4)) {
                    i6 = 131072;
                } else {
                    i6 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i9 |= i6;
            }
            i7 = i2 & 64;
            if (i7 != 0) {
                i9 |= 1572864;
                mf00Var2 = mf00Var;
            } else {
                mf00Var2 = mf00Var;
                if ((i & 1572864) == 0) {
                    if (wceVar.h(mf00Var2)) {
                        i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i8 = 524288;
                    }
                    i9 |= i8;
                }
            }
            if ((i9 & 599187) != 599186) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (wceVar.t0(i9 & 1, z5)) {
                if (i10 != 0) {
                    z8 = true;
                } else {
                    z8 = z3;
                }
                if (i3 != 0) {
                    wcqVar3 = wcq.Default;
                } else {
                    wcqVar3 = wcqVar;
                }
                if (i5 != 0) {
                    z4 = false;
                }
                if (i7 != 0) {
                    mf00Var2 = null;
                }
                context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                if ((i9 & 458752) == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (z9) {
                    if (z4) {
                        obj = q3l.a;
                    } else {
                        obj = ggg.a;
                    }
                    objO0 = obj;
                    wceVar.R0(objO0);
                } else {
                    if (z4) {
                        obj = q3l.a;
                    } else {
                        obj = ggg.a;
                    }
                    objO0 = obj;
                    wceVar.R0(objO0);
                }
                cc10Var = (cc10) objO0;
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str = (String) objO1;
                zH = wceVar.h(null);
                objO2 = wceVar.o0();
                if (zH) {
                    objO2 = new xje(str);
                    Unit unit7 = Unit.a;
                    wceVar.R0(objO2);
                } else {
                    objO2 = new xje(str);
                    Unit unit8 = Unit.a;
                    wceVar.R0(objO2);
                }
                xjeVar = (xje) objO2;
                if ((i9 & 14) == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zH2 = z10 | wceVar.h(cc10Var);
                objO3 = wceVar.o0();
                if (zH2) {
                    arrayList = new ArrayList(jz4.q(10, tfgVar));
                    while (r13.hasNext()) {
                        Context context6 = context;
                        Feature featureS7 = kf60.S(gf00Var2);
                        Resources resources7 = context6.getResources();
                        resources7.getClass();
                        B(featureS7, gf00Var2, cc10Var, resources7);
                        arrayList.add(featureS7);
                        context = context6;
                    }
                    context2 = context;
                    objO3 = new lje(new hfj(arrayList));
                    wceVar.R0(objO3);
                } else {
                    arrayList = new ArrayList(jz4.q(10, tfgVar));
                    while (r13.hasNext()) {
                        Context context7 = context;
                        Feature featureS8 = kf60.S(gf00Var2);
                        Resources resources8 = context7.getResources();
                        resources8.getClass();
                        B(featureS8, gf00Var2, cc10Var, resources8);
                        arrayList.add(featureS8);
                        context = context7;
                    }
                    context2 = context;
                    objO3 = new lje(new hfj(arrayList));
                    wceVar.R0(objO3);
                }
                xjeVar.j((lje) objO3);
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str2 = (String) objO4;
                zH3 = wceVar.h(null);
                objO5 = wceVar.o0();
                if (zH3) {
                    objO5 = new xje(str2);
                    Unit unit9 = Unit.a;
                    wceVar.R0(objO5);
                } else {
                    objO5 = new xje(str2);
                    Unit unit10 = Unit.a;
                    wceVar.R0(objO5);
                }
                xje xjeVar5 = (xje) objO5;
                if ((i9 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zH4 = z11 | wceVar.h(cc10Var);
                objO6 = wceVar.o0();
                if (zH4) {
                    if (gf00Var != null) {
                        Feature featureS9 = kf60.S(gf00Var);
                        Resources resources9 = context2.getResources();
                        resources9.getClass();
                        B(featureS9, gf00Var, cc10Var, resources9);
                        ljeVar = new lje(featureS9);
                    } else {
                        ljeVar = new lje("");
                    }
                    objO6 = ljeVar;
                    wceVar.R0(objO6);
                } else {
                    if (gf00Var != null) {
                        Feature featureS10 = kf60.S(gf00Var);
                        Resources resources10 = context2.getResources();
                        resources10.getClass();
                        B(featureS10, gf00Var, cc10Var, resources10);
                        ljeVar = new lje(featureS10);
                    } else {
                        ljeVar = new lje("");
                    }
                    objO6 = ljeVar;
                    wceVar.R0(objO6);
                }
                xjeVar5.j((lje) objO6);
                if ((57344 & i9) == 16384) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO7 = wceVar.o0();
                if (z12) {
                    objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                    wceVar.R0(objO7);
                } else {
                    objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                    wceVar.R0(objO7);
                }
                uhlVar = (uhl) objO7;
                f = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
                zI = wceVar.i(((Boolean) uhlVar.getValue()).booleanValue()) | wceVar.e(f);
                objO8 = wceVar.o0();
                if (zI) {
                    objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                    wceVar.R0(objO8);
                } else {
                    objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                    wceVar.R0(objO8);
                }
                lf00 lf00Var3 = (lf00) objO8;
                boolean zBooleanValue9 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var4 = mf00Var2;
                } else {
                    mf00Var4 = null;
                }
                int i15 = (i9 << 12) & 458752;
                wcq wcqVar6 = wcqVar3;
                shj.H(lf00Var3, f, zBooleanValue9, xjeVar, mf00Var4, ofyVar, wceVar, i15);
                if00Var = lf00Var3.c;
                boolean zBooleanValue10 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var5 = mf00Var2;
                } else {
                    mf00Var5 = null;
                }
                iaj.J(lf00Var3, f, zBooleanValue10, xjeVar, mf00Var5, ofyVar, wceVar, i15);
                boolean zBooleanValue11 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    xjeVar2 = xjeVar;
                    mf00Var6 = mf00Var2;
                } else {
                    xjeVar2 = xjeVar;
                    mf00Var6 = null;
                }
                shj.w(lf00Var3, f, zBooleanValue11, xjeVar5, mf00Var6, ofyVar, wceVar, i15);
                boolean zBooleanValue12 = ((Boolean) uhlVar.getValue()).booleanValue();
                if (((Boolean) uhlVar.getValue()).booleanValue()) {
                    mf00Var7 = mf00Var2;
                } else {
                    mf00Var7 = null;
                }
                iaj.D(lf00Var3, f, zBooleanValue12, xjeVar5, mf00Var7, ofyVar, wceVar, i15);
                if (z8) {
                    wceVar.F0(1456965910);
                    mx8 mx8Var3 = zfx.a;
                    jD = kz8.d.d(wceVar);
                    s2l s2lVar3 = s2l.t;
                    String id3 = esh.Trails.getId();
                    int i16 = if00Var.a.a;
                    s7g s7gVar3 = s7g.CENTER;
                    Boolean bool3 = Boolean.FALSE;
                    x6d x6dVar3 = new x6d("trail_pin_cluster_image_id", i16, s7gVar3, bool3, null, null, 480);
                    List list3 = if00Var.b;
                    if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                        jD = vz4.e;
                    }
                    s2lVar3.l(xjeVar2, new u6d(id3, x6dVar3, new mad(fpy.a, new vz4(jD), list3, bool3, null, 968)), wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.F0(1458047996);
                    wceVar.w(false);
                }
                wcqVar2 = wcqVar6;
                z6 = z8;
            } else {
                wceVar.w0();
                wcqVar2 = wcqVar;
                z6 = z3;
            }
            mf00Var3 = mf00Var2;
            z7 = z4;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ku7(tfgVar, ofyVar, gf00Var, z6, wcqVar2, z7, mf00Var3, i, i2);
            }
        }
        i9 |= 196608;
        z4 = z2;
        i7 = i2 & 64;
        if (i7 != 0) {
            i9 |= 1572864;
            mf00Var2 = mf00Var;
        } else {
            mf00Var2 = mf00Var;
            if ((i & 1572864) == 0) {
                if (wceVar.h(mf00Var2)) {
                    i8 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i8 = 524288;
                }
                i9 |= i8;
            }
        }
        if ((i9 & 599187) != 599186) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (wceVar.t0(i9 & 1, z5)) {
            if (i10 != 0) {
                z8 = true;
            } else {
                z8 = z3;
            }
            if (i3 != 0) {
                wcqVar3 = wcq.Default;
            } else {
                wcqVar3 = wcqVar;
            }
            if (i5 != 0) {
                z4 = false;
            }
            if (i7 != 0) {
                mf00Var2 = null;
            }
            context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            if ((i9 & 458752) == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (z9) {
                if (z4) {
                    obj = q3l.a;
                } else {
                    obj = ggg.a;
                }
                objO0 = obj;
                wceVar.R0(objO0);
            } else {
                if (z4) {
                    obj = q3l.a;
                } else {
                    obj = ggg.a;
                }
                objO0 = obj;
                wceVar.R0(objO0);
            }
            cc10Var = (cc10) objO0;
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            str = (String) objO1;
            zH = wceVar.h(null);
            objO2 = wceVar.o0();
            if (zH) {
                objO2 = new xje(str);
                Unit unit11 = Unit.a;
                wceVar.R0(objO2);
            } else {
                objO2 = new xje(str);
                Unit unit12 = Unit.a;
                wceVar.R0(objO2);
            }
            xjeVar = (xje) objO2;
            if ((i9 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            zH2 = z10 | wceVar.h(cc10Var);
            objO3 = wceVar.o0();
            if (zH2) {
                arrayList = new ArrayList(jz4.q(10, tfgVar));
                while (r13.hasNext()) {
                    Context context8 = context;
                    Feature featureS11 = kf60.S(gf00Var2);
                    Resources resources11 = context8.getResources();
                    resources11.getClass();
                    B(featureS11, gf00Var2, cc10Var, resources11);
                    arrayList.add(featureS11);
                    context = context8;
                }
                context2 = context;
                objO3 = new lje(new hfj(arrayList));
                wceVar.R0(objO3);
            } else {
                arrayList = new ArrayList(jz4.q(10, tfgVar));
                while (r13.hasNext()) {
                    Context context9 = context;
                    Feature featureS12 = kf60.S(gf00Var2);
                    Resources resources12 = context9.getResources();
                    resources12.getClass();
                    B(featureS12, gf00Var2, cc10Var, resources12);
                    arrayList.add(featureS12);
                    context = context9;
                }
                context2 = context;
                objO3 = new lje(new hfj(arrayList));
                wceVar.R0(objO3);
            }
            xjeVar.j((lje) objO3);
            objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            str2 = (String) objO4;
            zH3 = wceVar.h(null);
            objO5 = wceVar.o0();
            if (zH3) {
                objO5 = new xje(str2);
                Unit unit13 = Unit.a;
                wceVar.R0(objO5);
            } else {
                objO5 = new xje(str2);
                Unit unit14 = Unit.a;
                wceVar.R0(objO5);
            }
            xje xjeVar6 = (xje) objO5;
            if ((i9 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            zH4 = z11 | wceVar.h(cc10Var);
            objO6 = wceVar.o0();
            if (zH4) {
                if (gf00Var != null) {
                    Feature featureS13 = kf60.S(gf00Var);
                    Resources resources13 = context2.getResources();
                    resources13.getClass();
                    B(featureS13, gf00Var, cc10Var, resources13);
                    ljeVar = new lje(featureS13);
                } else {
                    ljeVar = new lje("");
                }
                objO6 = ljeVar;
                wceVar.R0(objO6);
            } else {
                if (gf00Var != null) {
                    Feature featureS14 = kf60.S(gf00Var);
                    Resources resources14 = context2.getResources();
                    resources14.getClass();
                    B(featureS14, gf00Var, cc10Var, resources14);
                    ljeVar = new lje(featureS14);
                } else {
                    ljeVar = new lje("");
                }
                objO6 = ljeVar;
                wceVar.R0(objO6);
            }
            xjeVar6.j((lje) objO6);
            if ((57344 & i9) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            objO7 = wceVar.o0();
            if (z12) {
                objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                wceVar.R0(objO7);
            } else {
                objO7 = androidx.compose.runtime.b.d(Boolean.valueOf(wcqVar3 == wcq.Dynamic), vlf.t);
                wceVar.R0(objO7);
            }
            uhlVar = (uhl) objO7;
            f = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
            zI = wceVar.i(((Boolean) uhlVar.getValue()).booleanValue()) | wceVar.e(f);
            objO8 = wceVar.o0();
            if (zI) {
                objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                wceVar.R0(objO8);
            } else {
                objO8 = ghj.G(f, ((Boolean) uhlVar.getValue()).booleanValue());
                wceVar.R0(objO8);
            }
            lf00 lf00Var4 = (lf00) objO8;
            boolean zBooleanValue13 = ((Boolean) uhlVar.getValue()).booleanValue();
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                mf00Var4 = mf00Var2;
            } else {
                mf00Var4 = null;
            }
            int i17 = (i9 << 12) & 458752;
            wcq wcqVar7 = wcqVar3;
            shj.H(lf00Var4, f, zBooleanValue13, xjeVar, mf00Var4, ofyVar, wceVar, i17);
            if00Var = lf00Var4.c;
            boolean zBooleanValue14 = ((Boolean) uhlVar.getValue()).booleanValue();
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                mf00Var5 = mf00Var2;
            } else {
                mf00Var5 = null;
            }
            iaj.J(lf00Var4, f, zBooleanValue14, xjeVar, mf00Var5, ofyVar, wceVar, i17);
            boolean zBooleanValue15 = ((Boolean) uhlVar.getValue()).booleanValue();
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                xjeVar2 = xjeVar;
                mf00Var6 = mf00Var2;
            } else {
                xjeVar2 = xjeVar;
                mf00Var6 = null;
            }
            shj.w(lf00Var4, f, zBooleanValue15, xjeVar6, mf00Var6, ofyVar, wceVar, i17);
            boolean zBooleanValue16 = ((Boolean) uhlVar.getValue()).booleanValue();
            if (((Boolean) uhlVar.getValue()).booleanValue()) {
                mf00Var7 = mf00Var2;
            } else {
                mf00Var7 = null;
            }
            iaj.D(lf00Var4, f, zBooleanValue16, xjeVar6, mf00Var7, ofyVar, wceVar, i17);
            if (z8) {
                wceVar.F0(1456965910);
                mx8 mx8Var4 = zfx.a;
                jD = kz8.d.d(wceVar);
                s2l s2lVar4 = s2l.t;
                String id4 = esh.Trails.getId();
                int i18 = if00Var.a.a;
                s7g s7gVar4 = s7g.CENTER;
                Boolean bool4 = Boolean.FALSE;
                x6d x6dVar4 = new x6d("trail_pin_cluster_image_id", i18, s7gVar4, bool4, null, null, 480);
                List list4 = if00Var.b;
                if (!((Boolean) uhlVar.getValue()).booleanValue()) {
                    jD = vz4.e;
                }
                s2lVar4.l(xjeVar2, new u6d(id4, x6dVar4, new mad(fpy.a, new vz4(jD), list4, bool4, null, 968)), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1458047996);
                wceVar.w(false);
            }
            wcqVar2 = wcqVar7;
            z6 = z8;
        } else {
            wceVar.w0();
            wcqVar2 = wcqVar;
            z6 = z3;
        }
        mf00Var3 = mf00Var2;
        z7 = z4;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ku7(tfgVar, ofyVar, gf00Var, z6, wcqVar2, z7, mf00Var3, i, i2);
        }
    }

    public static final void z(int i, Function0 function0, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1944696512);
        int i3 = (wceVar.f(i) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, f, 0.0f, 2);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarH0, 0.0f, f2, 0.0f, 0.0f, 13);
            mok mokVarC = rj3.c(jy9.c, false);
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
            long jD = gz8.d.d(wceVar);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(uq50.m(l7lVar, 1.5f, jD, owtVar), owtVar);
            boolean z = (i3 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new k6k(function0, (byte) 18);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarI, false, null, null, (Function0) objO0, 15);
            float f3 = y29.C;
            o7l o7lVarV = phw.v(ut3.G0(o7lVarC, f2, f3), 3);
            idu iduVarA = hdu.a(new j42(f3, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarV);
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
            ofj.p.g(new k8g(new w8g(R.drawable.ic_denali_translation)), null, null, null, null, wceVar, 48, 28);
            vlf.u.J(new bpy(i), null, null, null, viy.Size100, 0, 0, null, null, null, wceVar, 24576, 1006);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(i, i2, function0);
        }
    }
}
