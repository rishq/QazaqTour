package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.mapbox.geojson.Point;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.c;
import kotlinx.serialization.SerializationException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zti implements dnl {
    public static final Rect A(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        j61.c0(textPaint2, charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            j61.c0(textPaint, charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    public static final int B(rkx rkxVar) {
        rkxVar.getClass();
        int days = (int) Duration.between(ZonedDateTime.now(), rkxVar.a).toDays();
        if (days < 0) {
            return 0;
        }
        return days;
    }

    public static Intent C(Context context) {
        return new Intent(context, (Class<?>) LiveShareNotificationService.class);
    }

    public static Intent D(Context context, long j, xy9 xy9Var) {
        xy9Var.getClass();
        Intent intentPutExtra = new Intent(context, (Class<?>) ReportIssueActivity.class).putExtra("REMOTE_ID", j).putExtra("REPORT_TYPE", xy9Var);
        intentPutExtra.getClass();
        return intentPutExtra;
    }

    public static final int E(IntRange intRange) {
        return intRange.c;
    }

    public static final int F(IntRange intRange) {
        return intRange.b;
    }

    public static final cpy G(xot xotVar, wce wceVar) {
        if (xotVar != null) {
            if (xotVar instanceof uot) {
                wceVar.F0(-931828399);
                wceVar.w(false);
                return ((uot) xotVar).a;
            }
            if (xotVar instanceof vot) {
                wceVar.F0(-931826142);
                int i = ((vot) xotVar).a;
                apy apyVarF = dpy.f(uq50.V(R.plurals.nb_reviews, i, new Object[]{Integer.valueOf(i)}, wceVar));
                wceVar.w(false);
                return apyVarF;
            }
            if (xotVar instanceof wot) {
                wceVar.F0(-931818913);
                wot wotVar = (wot) xotVar;
                int i2 = wotVar.a;
                apy apyVarF2 = dpy.f(uq50.V(R.plurals.plural_reviews_mention, i2, new Object[]{Integer.valueOf(i2), wotVar.b}, wceVar));
                wceVar.w(false);
                return apyVarF2;
            }
        }
        throw yjx.p(wceVar, -931830505, false);
    }

    public static final long H(long j) {
        if (j < 0) {
            wu9.c.getClass();
            return wu9.e;
        }
        wu9.c.getClass();
        return wu9.d;
    }

    public static final String I(Context context, long j, int i) {
        context.getClass();
        ri1.a.getClass();
        return new oeg(ri1.a(context), d6e.j(j, "points_of_interest/", "/profile_photo"), new xdg(i, i), tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public static final Class J(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            return J(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            upperBounds.getClass();
            Object objW = w52.w(upperBounds);
            objW.getClass();
            return J((Type) objW);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            genericComponentType.getClass();
            return J(genericComponentType);
        }
        StringBuilder sb = new StringBuilder("type should be an instance of Class<?>, GenericArrayType, ParametrizedType or WildcardType, but actual argument ");
        sb.append(type);
        sb.append(" has type ");
        k530.l(fbu.g(tos.a, type.getClass(), sb));
        return null;
    }

    public static void K(ufy ufyVar, String str, long j, long j2, hta htaVar, sfy sfyVar, d5a d5aVar, Map map, List list, int i) {
        Map map2;
        hta htaVar2 = (i & 8) != 0 ? null : htaVar;
        sfy sfyVar2 = (i & 16) != 0 ? null : sfyVar;
        d5a d5aVar2 = (i & 32) != 0 ? d4a.c : d5aVar;
        boolean z = (i & 64) != 0;
        boolean z2 = (i & 128) == 0;
        if ((i & 256) != 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            map2 = aaaVar;
        } else {
            map2 = map;
        }
        List list2 = (i & 512) != 0 ? y9a.b : list;
        ufyVar.getClass();
        str.getClass();
        d5aVar2.getClass();
        map2.getClass();
        list2.getClass();
        if (sfyVar2 == null) {
            sfyVar2 = null;
        }
        ufyVar.b.f(str, j, j2, sfyVar2 != null ? sfyVar2.a : null, d5aVar2, z, z2, map2, list2, htaVar2);
        fru fruVar = ufyVar.e;
        if (fruVar != null) {
            fruVar.invoke();
        }
    }

    public static final egh L(xzo xzoVar, Class cls, List list) throws IllegalAccessException, InvocationTargetException {
        egh[] eghVarArr = (egh[]) list.toArray(new egh[0]);
        egh eghVarV = isg.v(cls, (egh[]) Arrays.copyOf(eghVarArr, eghVarArr.length));
        if (eghVarV != null) {
            return eghVarV;
        }
        uos uosVar = tos.a;
        ceh cehVarB = uosVar.b(cls);
        egh eghVar = (egh) m5r.a.get(cehVarB);
        if (eghVar != null) {
            return eghVar;
        }
        egh eghVarB = xzoVar.b(cehVarB, list);
        if (eghVarB != null) {
            return eghVarB;
        }
        if (cls.isInterface()) {
            return new xuq(uosVar.b(cls));
        }
        return null;
    }

    public static final j89 M(long j, long j2) {
        return new j89("Resources", d6e.B(jdk.a(j), " / ", jdk.a(j2)), j < j2 ? l9a.Caution : l9a.Normal);
    }

    public static final tmk N(CoroutineContext coroutineContext, Function2 function2) {
        if (coroutineContext.get(hct.j) == null) {
            return new tmk(new qoi(coroutineContext, function2, (byte) 21));
        }
        bwm.s(coroutineContext, "Maybe context cannot contain job in it.Its lifecycle should be managed via Disposable handle. Had ");
        return null;
    }

    public static final long O(long j, long j2, cv9 cv9Var) {
        long j3 = j - j2;
        if (((j3 ^ j) & (~(j3 ^ j2))) >= 0) {
            return bb20.H0(j3, cv9Var);
        }
        cv9 cv9Var2 = cv9.MILLISECONDS;
        if (cv9Var.compareTo(cv9Var2) >= 0) {
            return wu9.s(H(j3));
        }
        cv9Var2.getClass();
        long jConvert = cv9Var.getTimeUnit$kotlin_stdlib().convert(1L, cv9Var2.getTimeUnit$kotlin_stdlib());
        long j4 = (j / jConvert) - (j2 / jConvert);
        long j5 = (j % jConvert) - (j2 % jConvert);
        vu9 vu9Var = wu9.c;
        return wu9.n(bb20.H0(j4, cv9Var2), bb20.H0(j5, cv9Var));
    }

    public static final egh P(xzo xzoVar, Type type) {
        xzoVar.getClass();
        type.getClass();
        egh eghVarQ = Q(xzoVar, type, true);
        if (eghVarQ != null) {
            return eghVarQ;
        }
        Class clsJ = J(type);
        clsJ.getClass();
        throw new SerializationException(yg8.S(tos.a.b(clsJ)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r7 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        if (r7 == null) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.egh Q(defpackage.xzo r7, java.lang.reflect.Type r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zti.Q(xzo, java.lang.reflect.Type, boolean):egh");
    }

    public static void R(List list, int i, int i2, double d, ArrayList arrayList) {
        int i3 = 0;
        double d2 = d;
        for (int i4 = i + 1; i4 < i2; i4++) {
            Point point = (Point) list.get(i4);
            Point point2 = (Point) list.get(i);
            Point point3 = (Point) list.get(i2);
            double dLatitude = point2.latitude();
            double dLongitude = point2.longitude();
            double dLatitude2 = point3.latitude() - dLatitude;
            double dLongitude2 = point3.longitude() - dLongitude;
            if (dLatitude2 != 0.0d || dLongitude2 != 0.0d) {
                double dLongitude3 = (((point.longitude() - dLongitude) * dLongitude2) + ((point.latitude() - dLatitude) * dLatitude2)) / ((dLongitude2 * dLongitude2) + (dLatitude2 * dLatitude2));
                if (dLongitude3 > 1.0d) {
                    dLatitude = point3.latitude();
                    dLongitude = point3.longitude();
                } else if (dLongitude3 > 0.0d) {
                    dLatitude += dLatitude2 * dLongitude3;
                    dLongitude += dLongitude2 * dLongitude3;
                }
            }
            double dLatitude3 = point.latitude() - dLatitude;
            double dLongitude4 = point.longitude() - dLongitude;
            double d3 = (dLongitude4 * dLongitude4) + (dLatitude3 * dLatitude3);
            if (d3 > d2) {
                i3 = i4;
                d2 = d3;
            }
        }
        if (d2 > d) {
            if (i3 - i > 1) {
                R(list, i, i3, d, arrayList);
            }
            int i5 = i3;
            arrayList.add((Point) list.get(i5));
            if (i2 - i5 > 1) {
                R(list, i5, i2, d, arrayList);
            }
        }
    }

    public static final vmh S(t310 t310Var) {
        t310Var.getClass();
        eh8 eh8VarH = t310Var.h();
        eh8VarH.getClass();
        byte b = 0;
        if (eh8VarH instanceof eo4) {
            List parameters = ((eo4) eh8VarH).f().getParameters();
            parameters.getClass();
            List list = parameters;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((t310) it.next()).f());
            }
            List upperBounds = t310Var.getUpperBounds();
            upperBounds.getClass();
            int i = y69.a;
            z9l z9lVarC = w69.c(t310Var);
            z9lVarC.getClass();
            zkh zkhVarD = z9lVarC.d();
            vmh vmhVarH = new m410(new s2x(arrayList, b)).h((vmh) CollectionsKt.U(upperBounds), sc20.OUT_VARIANCE);
            return vmhVarH == null ? zkhVarD.n() : vmhVarH;
        }
        if (!(eh8VarH instanceof q4e)) {
            k530.l("Unsupported descriptor type to build star projection type based on type parameters of it");
            return null;
        }
        List typeParameters = ((q4e) eh8VarH).getTypeParameters();
        typeParameters.getClass();
        List list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((t310) it2.next()).f());
        }
        List upperBounds2 = t310Var.getUpperBounds();
        upperBounds2.getClass();
        int i2 = y69.a;
        z9l z9lVarC2 = w69.c(t310Var);
        z9lVarC2.getClass();
        zkh zkhVarD2 = z9lVarC2.d();
        vmh vmhVarH2 = new m410(new s2x(arrayList2, b)).h((vmh) CollectionsKt.U(upperBounds2), sc20.OUT_VARIANCE);
        return vmhVarH2 == null ? zkhVarD2.n() : vmhVarH2;
    }

    public static sfy T(ufy ufyVar, axu axuVar, long j, String str, String str2, Long l, int i) {
        if ((i & 4) != 0) {
            str = axuVar.b;
        }
        String str3 = str;
        s7a s7aVar = null;
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            l = null;
        }
        ufyVar.getClass();
        axuVar.getClass();
        str3.getClass();
        s9j qvwVar = l != null ? new qvw(l.longValue()) : pvw.a;
        if (str2 != null) {
            l44 l44Var = ufyVar.b;
            l44Var.getClass();
            s7aVar = (s7a) ((ConcurrentHashMap) ((euw) l44Var.b).c).get(str2);
        }
        s7a s7aVarP = r9j.P(ufyVar.b, str3, s7aVar, Long.valueOf(j), axuVar.a, false, qvwVar, 16);
        for (Map.Entry entry : axuVar.a().entrySet()) {
            s7aVarP.q((String) entry.getKey(), (String) entry.getValue());
        }
        fru fruVar = ufyVar.e;
        if (fruVar != null) {
            fruVar.invoke();
        }
        return new sfy(s7aVarP, new qfy(ufyVar, (byte) 1));
    }

    public static sfy U(ufy ufyVar, String str, long j, sfy sfyVar, d5a d5aVar, int i) {
        if ((i & 4) != 0) {
            sfyVar = null;
        }
        d5a d5aVar2 = (i & 8) != 0 ? d4a.c : d5aVar;
        ufyVar.getClass();
        str.getClass();
        d5aVar2.getClass();
        if (sfyVar == null) {
            sfyVar = null;
        }
        return new sfy(r9j.P(ufyVar.b, str, sfyVar != null ? sfyVar.a : null, Long.valueOf(j), d5aVar2, false, null, 80), new qfy(ufyVar, (byte) 0));
    }

    public static final m80 V(ysb ysbVar) {
        ysbVar.getClass();
        c80 c80Var = new c80(0, 0);
        h80 h80Var = ysbVar.i;
        wu9.c.getClass();
        return new m80(new i80(c80Var, 0L, h80Var, 0L, ysbVar.j, 0), k6i.a(ysbVar.d));
    }

    public static String W(String str) {
        return "initial_".concat(str);
    }

    public static final String X(String str) {
        if (str == null) {
            return "undefined";
        }
        String strQuote = JSONObject.quote(str);
        strQuote.getClass();
        return c.q(c.q(strQuote, "\u2028", "\\u2028", false), "\u2029", "\\u2029", false);
    }

    public static String Y(String str) {
        return d6e.B("ColorRgb(value=", str, ")");
    }

    public static final void Z(dol dolVar, bpz bpzVar) {
        dolVar.getClass();
        if (bpzVar instanceof zoz) {
            dol.d(dolVar, d6e.i(((zoz) bpzVar).a, "trail_details/"), null, 6);
            return;
        }
        byte b = 4;
        if (bpzVar instanceof apz) {
            long j = ((apz) bpzVar).a;
            dol.d(dolVar, d6e.i(j, "trail_reviews/"), uhj.C(new ttz((byte) 3)), 4);
        } else if (bpzVar instanceof xoz) {
            dol.d(dolVar, d6e.i(((xoz) bpzVar).a, "trail_filter/"), null, 6);
        } else if (bpzVar instanceof yoz) {
            dol.d(dolVar, "recent_reviews", uhj.C(new ttz(b)), 4);
        } else {
            k530.a();
        }
    }

    public static final boolean a0(y3v y3vVar) {
        y3vVar.getClass();
        if (y3vVar != null) {
            if ((y3vVar instanceof o3v) || (y3vVar instanceof t3v) || (y3vVar instanceof u3v) || (y3vVar instanceof q3v)) {
                return true;
            }
            if ((y3vVar instanceof s3v) || (y3vVar instanceof p3v) || (y3vVar instanceof w3v) || (y3vVar instanceof n3v) || (y3vVar instanceof r3v) || (y3vVar instanceof x3v)) {
                return false;
            }
        }
        k530.a();
        return false;
    }

    public static final void b(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1520882818);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            function2 = function1;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function1;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            b2p b2pVarO0 = cn3.o0(R.drawable.illustration_denali_shroom, wceVar, 0);
            l7l l7lVar = l7l.b;
            oo3.h(b2pVarO0, "", ut3.J0(l7lVar, 0.0f, 68.0f, 0.0f, 0.0f, 13), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            vlf vlfVar = vlf.u;
            int i3 = i2;
            vlfVar.y(new bpy(R.string.no_reviews_card_title), ut3.J0(l7lVar, 24.0f, 16.0f, 24.0f, 0.0f, 8), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24576, 0, 1000);
            bpy bpyVar = new bpy(R.string.no_reviews_card_description);
            tiy tiyVar = tiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.C(bpyVar, tiyVar, ut3.J0(l7lVar, 24.0f, 16.0f, 24.0f, 0.0f, 8), null, new uhy(3), o29.d, 0, 0, null, wceVar, 48, 0, 968);
            jy9.r.E(new bpy(R.string.review_trail), null, function0, ut3.J0(l7lVar, 0.0f, 18.0f, 0.0f, 0.0f, 13), null, false, false, null, null, 0, 0, wceVar, ((i3 << 6) & 896) | 3120, 4080);
            egc.p.k(new bpy(R.string.suggest_edit), siy.Size100, ut3.J0(l7lVar, 0.0f, 24.0f, 0.0f, 66.0f, 5), null, null, null, null, null, false, function2, 0, 0, wceVar, ((i3 << 24) & 1879048192) | 432, 0, 3576);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t9f(function0, function1, o7lVar, i, (byte) 3);
        }
    }

    public static final void c(rk5 rk5Var, int i) {
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2146913416);
        if (wceVar.t0(i & 1, i != 0)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            zfx.b.getClass();
            owt owtVarB = pwt.b(y29.n);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(yg8.n(l7lVar, jD, owtVarB), 0.9f);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(ut3.J0(o7lVarE, 0.0f, f, 0.0f, y29.H, 5), f, 0.0f, 2);
            x05 x05VarA = v05.a(new j42(f, true, new b31((byte) 25)), jy9.p, wceVar, 48);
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
            hct.k.g(0, 0, wceVar, ut3.J0(l7lVar, 0.0f, f, 0.0f, 0.0f, 13), l29.d);
            b = 1;
            vlf.u.y(new bpy(R.string.upload_route_dialog), phw.e(l7lVar, 1.0f), new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24624, 0, 1000);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, b);
        }
    }

    public static final void d(zhl zhlVar, uhl uhlVar, zyu zyuVar, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1077393800);
        int i2 = i | (wceVar.h(zhlVar) ? 4 : 2) | (wceVar.h(zyuVar) ? 256 : 128) | (wceVar.h(o7lVar) ? 2048 : 1024) | (wceVar.j(gh5Var) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            pp00 pp00VarP = hzg.P(zhlVar, "DropDownMenu", wceVar, (i2 & 14) | 48);
            o210 o210Var = szr.e;
            df1 df1Var = pp00VarP.a;
            uhl uhlVar2 = pp00VarP.d;
            boolean zBooleanValue = ((Boolean) df1Var.j0()).booleanValue();
            wceVar.F0(-1833869404);
            float f = zBooleanValue ? 1.0f : 0.8f;
            wceVar.w(false);
            Float fValueOf = Float.valueOf(f);
            nqw nqwVar = (nqw) uhlVar2;
            boolean zBooleanValue2 = ((Boolean) nqwVar.getValue()).booleanValue();
            wceVar.F0(-1833869404);
            float f2 = zBooleanValue2 ? 1.0f : 0.8f;
            wceVar.w(false);
            Float fValueOf2 = Float.valueOf(f2);
            gp00 gp00VarF = pp00VarP.f();
            wceVar.F0(445475263);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            j210 j210VarO0 = gp00VarF.c(bool, bool2) ? uq50.o0(SyslogConstants.LOG_CLOCK, 0, wx9.b, 2) : uq50.o0(1, 74, null, 4);
            wceVar.w(false);
            ip00 ip00VarR = hzg.r(pp00VarP, fValueOf, fValueOf2, j210VarO0, o210Var, wceVar, 0);
            boolean zBooleanValue3 = ((Boolean) pp00VarP.a.j0()).booleanValue();
            wceVar.F0(-1578341192);
            float f3 = zBooleanValue3 ? 1.0f : 0.0f;
            wceVar.w(false);
            Float fValueOf3 = Float.valueOf(f3);
            boolean zBooleanValue4 = ((Boolean) nqwVar.getValue()).booleanValue();
            wceVar.F0(-1578341192);
            float f4 = zBooleanValue4 ? 1.0f : 0.0f;
            wceVar.w(false);
            Float fValueOf4 = Float.valueOf(f4);
            gp00 gp00VarF2 = pp00VarP.f();
            wceVar.F0(701003475);
            j210 j210VarO1 = gp00VarF2.c(bool, bool2) ? uq50.o0(30, 0, null, 6) : uq50.o0(75, 0, null, 6);
            wceVar.w(false);
            ip00 ip00VarR2 = hzg.r(pp00VarP, fValueOf3, fValueOf4, j210VarO1, o210Var, wceVar, 0);
            boolean zH = wceVar.h(ip00VarR) | wceVar.h(ip00VarR2);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                b = 1;
                objO0 = new slk(uhlVar, ip00VarR, ip00VarR2, b);
                wceVar.R0(objO0);
            } else {
                b = 1;
            }
            eo1.b(ln1.Z(l7l.b, (Function1) objO0), null, 0L, 0L, null, 8.0f, szr.K(-707086267, wceVar, new tlk(o7lVar, zyuVar, gh5Var, b)), wceVar, 1769472, 30);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h71(zhlVar, uhlVar, zyuVar, o7lVar, gh5Var, i);
        }
    }

    public static final void e(Function0 function0, o7l o7lVar, aso asoVar, lgl lglVar, y3e y3eVar, rk5 rk5Var, int i) {
        int i2;
        lgl lglVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-674391690);
        byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(true) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(asoVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            lglVar2 = lglVar;
            i2 |= wceVar.h(lglVar2) ? 16384 : 8192;
        } else {
            lglVar2 = lglVar;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(y3eVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            o7l o7lVarE0 = ut3.E0(phw.q(phw.e(b.b(o7lVar, lglVar2, kut.a(6, 0L, true), true, null, null, function0, 24), 1.0f), 112.0f, 48.0f, 280.0f, 0.0f, 8), asoVar);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
            int iQ0 = al6.q0(wceVar);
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
            wa1 wa1Var = ik5.j;
            if (wceVar.S || !Intrinsics.f(wceVar.o0(), Integer.valueOf(iQ0))) {
                u.z(iQ0, wceVar, iQ0, wa1Var);
            }
            h7z.f(wceVar, o7lVarF, ik5.d);
            wmy.a(((q510) wceVar.n(r510.b)).g, szr.K(-77738101, wceVar, new ek1(y3eVar, b)), wceVar, 48);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob(function0, o7lVar, asoVar, lglVar, y3eVar, i);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1126468328);
        if (wceVar.t0(i & 1, i != 0)) {
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            gx8 gx8Var = gx8.l;
            e19 e19Var = e19.d;
            m8g m8gVar = m8g.Small;
            o7l o7lVarN = yg8.n(hzg.i(l7l.b, pwt.a), k09.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            ofjVar.o(gx8Var, null, ut3.F0(o7lVarN, y29.D), m8gVar, e19Var, wceVar, 3120, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, (byte) 12);
        }
    }

    public static final void g(x8g x8gVar, rk5 rk5Var, int i, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1812026324);
        int i3 = (((i2 & 1) == 0 && wceVar.h(x8gVar)) ? 4 : 2) | i;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
                if ((i2 & 1) != 0) {
                    i3 &= -15;
                }
            } else if ((i2 & 1) != 0) {
                zfx.a.getClass();
                mx8 mx8Var = mx8.a;
                x8gVar = gx8.g;
                i3 &= -15;
            }
            x8g x8gVar2 = x8gVar;
            wceVar.x();
            ofj ofjVar = ofj.p;
            mx8 mx8Var2 = zfx.a;
            e19 e19Var = e19.d;
            m8g m8gVar = m8g.Small;
            o7l o7lVarN = yg8.n(hzg.i(l7l.b, pwt.a), k09.d.d(wceVar), bb20.k);
            zfx.b.getClass();
            ofjVar.h(x8gVar2, null, ut3.F0(o7lVarN, y29.D), m8gVar, e19Var, wceVar, (i3 & 14) | 3120, 0);
            x8gVar = x8gVar2;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ah8(x8gVar, i, i2);
        }
    }

    public static final void h(List list, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(112526175);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                g1m g1mVar = (g1m) it.next();
                String strH = cy3.h(g1mVar.c, 0, wceVar);
                o7l o7lVarH0 = ut3.H0(phw.e(l7l.b, 1.0f), 0.0f, y29.E, 1);
                boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(g1mVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new xfi((Object) function1, (Object) g1mVar, (byte) 28);
                    wceVar.R0(objO0);
                }
                i(g1mVar, u2j.B(b.c(o7lVarH0, false, null, null, (Function0) objO0, 15), new c860(strH, (byte) 3), wceVar, 0), wceVar, 8);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new q07(list, function1, i, b);
        }
    }

    public static final void i(g1m g1mVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(81648277);
        int i2 = (wceVar.j(g1mVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            int i3 = (i2 & 14) | 8;
            l(g1mVar, wceVar, i3);
            j(g1mVar, wceVar, i3);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(g1mVar, o7lVar, i, (byte) 27);
        }
    }

    public static final void j(g1m g1mVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1704344928);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(g1mVar) : wceVar.j(g1mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, l7l.b);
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
            g1mVar.a(uiy.Size200, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 70);
            ofj ofjVar = ofj.p;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            ofjVar.o(bx8.z, null, null, null, null, wceVar, 48, 28);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g0m(g1mVar, i, b);
        }
    }

    public static final void k(List list, boolean z, bgg bggVar, boolean z2, Function1 function1, Function1 function2, Function1 function3, rk5 rk5Var, int i) {
        int i2;
        boolean z3;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-69506229);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(list) : wceVar.j(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(bggVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarE);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            int i3 = i2;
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
            if (z) {
                wceVar.F0(1490151973);
                h(list, function1, wceVar, (i3 & 14) | ((i3 >> 9) & SyslogConstants.LOG_ALERT));
                z3 = false;
                wceVar.w(false);
            } else {
                z3 = false;
                wceVar.F0(1490301889);
                wceVar.w(false);
            }
            if (z && z2) {
                wceVar.F0(1490373654);
                jy9 jy9Var = jy9.t;
                float f = y29.G;
                jy9Var.C(phw.e(ut3.H0(p510.V(l7lVar, f), 0.0f, f, 1), 1.0f), null, 0.0f, wceVar, 0, 6);
                wceVar.w(z3);
            } else {
                wceVar.F0(1490630241);
                wceVar.w(z3);
            }
            if (z2) {
                wceVar.F0(1490678446);
                int i4 = i3 >> 12;
                p(bggVar, function2, function3, wceVar, ((i3 >> 6) & 14) | (i4 & SyslogConstants.LOG_ALERT) | (i4 & 896));
                wceVar.w(z3);
            } else {
                wceVar.F0(1490911969);
                wceVar.w(z3);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ag(list, z, bggVar, z2, function1, function2, function3, i);
        }
    }

    public static final void l(g1m g1mVar, rk5 rk5Var, int i) {
        int i2;
        byte b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1948804423);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(g1mVar) : wceVar.j(g1mVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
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
            ofj.p.o(new w8g(g1mVar.b), null, null, null, null, wceVar, 48, 28);
            b = 1;
            vlf.u.I(new bpy(g1mVar.c), ut3.J0(l7lVar, 12.0f, 0.0f, 0.0f, 0.0f, 14), null, null, null, 0, 0, null, null, null, wceVar, 48, 0, 1020);
            wceVar.w(true);
        } else {
            b = 1;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g0m(g1mVar, i, b);
        }
    }

    public static final void m(int i, uiy uiyVar, rk5 rk5Var, int i2) {
        int i3;
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1030970060);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.f(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.f(uiyVar.ordinal()) ? 32 : 16;
        }
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3;
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7l.b, 12.0f, 0.0f, 2);
            bpy bpyVar = new bpy(i);
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, o7lVarH0, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, ((i4 << 9) & 57344) | 48, 0, 996);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new h0m(i, uiyVar, i2);
        }
    }

    public static final void n(String str, uiy uiyVar, rk5 rk5Var, int i) {
        int i2;
        str.getClass();
        uiyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1579010353);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.f(uiyVar.ordinal()) ? 32 : 16;
        }
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2;
            vlf vlfVar = vlf.u;
            o7l o7lVarH0 = ut3.H0(l7l.b, 12.0f, 0.0f, 2);
            apy apyVar = new apy(str);
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVar, o7lVarH0, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, ((i3 << 9) & 57344) | 48, 0, 996);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(str, uiyVar, i, (byte) 17);
        }
    }

    public static final void o(uhs uhsVar, int i, int i2, boolean z, Function2 function2, boolean z2, rk5 rk5Var, int i3) {
        Function2 function3;
        uhs uhsVar2;
        wce wceVar;
        l7l l7lVar;
        boolean z3;
        uhsVar.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(533745666);
        byte b = 4;
        int i4 = i3 | (wceVar2.f(uhsVar.ordinal()) ? 4 : 2) | (wceVar2.f(i) ? 32 : 16) | (wceVar2.f(i2) ? 256 : 128) | (wceVar2.i(z) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192) | (wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i4 & 1, (74899 & i4) != 74898)) {
            l7l l7lVar2 = l7l.b;
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar2, 1.0f), 0.0f, 0.0f, 0.0f, y29.E, 7);
            int i5 = i4 & 57344;
            int i6 = i4 & 14;
            boolean z4 = (i5 == 16384) | (i6 == 4);
            int i7 = i4 & 7168;
            boolean z5 = z4 | (i7 == 2048);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z5 || objO0 == pk5Var) {
                objO0 = new rb2(function2, uhsVar, z, b);
                wceVar2.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarJ0, false, null, null, (Function0) objO0, 15);
            ja3 ja3Var = jy9.m;
            idu iduVarA = hdu.a(al6.h, ja3Var, wceVar2, 54);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar2, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1 wa1Var4 = ik5.d;
            uvh uvhVarC = sh5.c(wceVar2, o7lVarF, wa1Var4, 1.0f, true);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, uvhVarC);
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
            idu iduVarA2 = hdu.a(al6.b, ja3Var, wceVar2, 48);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, l7lVar2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.I(new bpy(i), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
            if (z2) {
                wceVar2.F0(-1437157946);
                oz2 oz2Var = oz2.New;
                oz2Var.getClass();
                l7lVar = l7lVar2;
                new owm((Object) oz2Var, (byte) 7).X(6, 0, wceVar2, ut3.J0(l7lVar, 8.0f, 0.0f, 0.0f, 0.0f, 14));
                wceVar2.w(false);
            } else {
                l7lVar = l7lVar2;
                wceVar2.F0(-1437008030);
                wceVar2.w(false);
            }
            wceVar2.w(true);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, 4.0f, 0.0f, 0.0f, 13);
            l7l l7lVar3 = l7lVar;
            bpy bpyVar = new bpy(i2);
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, o7lVarJ1, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar2, 24624, 0, 996);
            wceVar = wceVar2;
            wceVar.w(true);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, l7lVar3);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var);
            h7z.f(wceVar, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF4, wa1Var4);
            evg evgVar = evg.t;
            o7l o7lVarH0 = ut3.H0(l7lVar3, y29.D, 0.0f, 2);
            boolean z6 = (i6 == 4) | (i5 == 16384) | (i7 == 2048);
            Object objO1 = wceVar.o0();
            if (z6 || objO1 == pk5Var) {
                uhsVar2 = uhsVar;
                z3 = z;
                function3 = function2;
                objO1 = new e43((Object) function3, (Object) uhsVar2, z3, (byte) 3);
                wceVar.R0(objO1);
            } else {
                uhsVar2 = uhsVar;
                z3 = z;
                function3 = function2;
            }
            evgVar.j(z3, (Function1) objO1, o7lVarH0, wceVar, (i4 >> 9) & 14, 0);
            wceVar.w(true);
            wceVar.w(true);
        } else {
            function3 = function2;
            uhsVar2 = uhsVar;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i0m(uhsVar2, i, i2, z, function3, z2, i3);
        }
    }

    public static final void p(bgg bggVar, Function1 function1, Function1 function2, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(87727781);
        int i2 = (i & 6) == 0 ? (wceVar.h(bggVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function2) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Unit unit = Unit.a;
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new k5a(function2, (byte) 28);
                wceVar.R0(objO0);
            }
            d0f.i(unit, null, (Function1) objO0, wceVar, 6);
            int i3 = i2;
            vlf.u.y(new bpy(R.string.navigator_bottom_sheet_navigation_settings), ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, 24.0f, 7), null, null, riy.Size300, null, null, 0, 0, Boolean.TRUE, wceVar, 805330992, 0, 492);
            wceVar = wceVar;
            for (awl awlVar : bggVar.b) {
                uhs uhsVarD = awlVar.d();
                int iA = awlVar.a();
                int iC = awlVar.c();
                boolean zIsEnabled = awlVar.isEnabled();
                boolean z2 = (i3 & SyslogConstants.LOG_ALERT) == 32;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    objO1 = new de(function1, (byte) 22);
                    wceVar.R0(objO1);
                }
                o(uhsVarD, iA, iC, zIsEnabled, (Function2) objO1, awlVar.b(), wceVar, 0);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) bggVar, (Object) function1, (Object) function2, i, (byte) 0);
        }
    }

    public static final void q(Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1572049455);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            owt owtVar = ujt.a;
            o7l o7lVarN = yg8.n(isg.X(o7lVar, 8.0f, owtVar, false, 28), ujt.a(wceVar), owtVar);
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
            b(function0, function1, phw.e(l7l.b, 1.0f), wceVar, (i2 & SyslogConstants.LOG_ALERT) | (i2 & 14) | 384);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new b1e(function0, function1, o7lVar, i, (byte) 2);
        }
    }

    public static final void r(String str, yiy yiyVar, fdi fdiVar, Function1 function1, fp9 fp9Var, rk5 rk5Var, int i) {
        wce wceVar;
        l7l l7lVar;
        yiyVar.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-848224307);
        int i2 = i | (wceVar2.h(str) ? 4 : 2) | (wceVar2.h(yiyVar) ? 32 : 16) | (wceVar2.h(fdiVar) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.h(fp9Var) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            float fW = yg8.w(wceVar2, R.dimen.space_300);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar2, fW, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            if (fp9Var == null) {
                wceVar2.F0(-1680014360);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-1680014359);
                jwo.t(l7lVar2, fp9Var.b, wceVar2, false);
            }
            ml6.n(szr.K(-1365709292, wceVar2, new p0o(str, yiyVar, function1, (byte) 25)), wceVar2, 6);
            if (fdiVar == null) {
                wceVar2.F0(-1679688488);
                wceVar2.w(false);
                wceVar = wceVar2;
                l7lVar = l7lVar2;
            } else {
                wceVar2.F0(-1679688487);
                e78.d(wceVar2, phw.g(l7lVar2, yg8.w(wceVar2, R.dimen.space_300)));
                jy9 jy9Var = jy9.r;
                apy apyVar = new apy(fdiVar.a);
                boolean zJ = ((i2 & 7168) == 2048) | wceVar2.j(fdiVar);
                Object objO0 = wceVar2.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new eep(fdiVar, function1);
                    wceVar2.R0(objO0);
                }
                l7lVar = l7lVar2;
                jy9Var.y(apyVar, null, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar2, 48, 4088);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            e78.d(wceVar, phw.g(l7lVar, yg8.w(wceVar, R.dimen.space_200)));
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(str, yiyVar, fdiVar, function1, fp9Var, i, (byte) 10);
        }
    }

    public static final void s(Set set, Function1 function1, Function1 function2, Function0 function0, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        Function1 function3;
        Function1 function4;
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        o7l o7lVar4;
        set.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(201075886);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(set) : wceVar.j(set) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            function3 = function1;
            i3 |= wceVar.j(function3) ? 32 : 16;
        } else {
            function3 = function1;
        }
        if ((i & 384) == 0) {
            function4 = function2;
            i3 |= wceVar.j(function4) ? 256 : 128;
        } else {
            function4 = function2;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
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
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            Object[] objArr = new Object[0];
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ryp((byte) 6);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar, 48);
            tfg tfgVarC0 = isg.c0(set);
            if (tfgVarC0.b.isEmpty()) {
                wceVar.F0(-1227280853);
                uwm.b(((i4 >> 9) & 14) | 48, wceVar, phw.d(l7lVar, 1.0f), function0);
                wceVar.w(false);
                o7lVar4 = o7lVar2;
            } else {
                wceVar.F0(-1227104556);
                j42 j42Var = new j42(y29.C, false, null);
                ja3 ja3Var = jy9.m;
                o7l o7lVarE = phw.e(o7lVar2, 1.0f);
                boolean zH = ((i4 & 896) == 256) | ((i4 & 7168) == 2048) | wceVar.h(tfgVarC0) | ((i4 & SyslogConstants.LOG_ALERT) == 32) | wceVar.h(uhlVar);
                Object objO1 = wceVar.o0();
                if (zH || objO1 == pk5Var) {
                    gk gkVar = new gk(tfgVarC0, function3, function4, function0, uhlVar, (byte) 14);
                    wceVar.R0(gkVar);
                    objO1 = gkVar;
                }
                o7lVar4 = o7lVar2;
                p45.f(o7lVarE, null, null, j42Var, ja3Var, null, false, null, (Function1) objO1, wceVar, 196608, 462);
                wceVar.w(false);
            }
            o7lVar3 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y4b((Object) set, (Object) function1, (Object) function2, (Object) function0, o7lVar3, i, i2, (byte) 4);
        }
    }

    public static final void t(m1i m1iVar, xot xotVar, Function1 function1, e1i e1iVar, boolean z, ket ketVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(227786578);
        int i2 = (wceVar.h(ketVar) ? 1048576 : 524288) | i | (wceVar.j(m1iVar) ? 4 : 2) | (wceVar.h(xotVar) ? 32 : 16) | (wceVar.j(function1) ? 256 : 128) | (wceVar.h(e1iVar) ? 16384 : 8192) | (wceVar.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        boolean z2 = true;
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            wceVar.y0();
            if ((i & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            ia3 ia3Var = jy9.p;
            boolean z3 = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4 || wceVar.j(m1iVar)) | ((i2 & 896) == 256) | ((458752 & i2) == 131072);
            if ((((3670016 & i2) ^ 1572864) <= 1048576 || !wceVar.j(ketVar)) && (i2 & 1572864) != 1048576) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objO0 = wceVar.o0();
            if (z4 || objO0 == qk5.a) {
                m0c m0cVar = new m0c(m1iVar, xotVar, function1, z, ketVar, (byte) 3);
                wceVar.R0(m0cVar);
                objO0 = m0cVar;
            }
            p45.d(l7l.b, e1iVar, null, null, ia3Var, null, false, null, (Function1) objO0, wceVar, 196614 | ((i2 >> 9) & SyslogConstants.LOG_ALERT), 476);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia0(m1iVar, xotVar, function1, e1iVar, z, ketVar, i);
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
    public static final void u(final apy apyVar, final tfg tfgVar, final Function1 function1, final Function1 function2, final Function1 function3, final o7l o7lVar, rk5 rk5Var, final int i) {
        int i2;
        final Function1 function4;
        final Function1 function5;
        final Function1 function6;
        f6s f6sVarE;
        Function2 function7;
        int i3;
        l7l l7lVar;
        final byte b;
        Object obj;
        Object obj2;
        Object obj3;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-573718070);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(apyVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(tfgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            if (tfgVar.b.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function7 = new Function2() { // from class: v4s
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        byte b3 = b2;
                        int i4 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj5).getClass();
                                zti.u(apyVar, tfgVar, function1, function2, function3, o7lVar, (rk5) obj4, p45.i0(i4 | 1));
                                break;
                            default:
                                ((Integer) obj5).getClass();
                                zti.u(apyVar, tfgVar, function1, function2, function3, o7lVar, (rk5) obj4, p45.i0(i4 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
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
                int i4 = i2 & 14;
                int length = apyVar.c(wceVar, i4).length();
                l7l l7lVar2 = l7l.b;
                if (length > 0) {
                    wceVar.F0(2133684704);
                    int i5 = i2;
                    vlf vlfVar = vlf.u;
                    riy riyVar = riy.Size200;
                    zfx.b.getClass();
                    b = 0;
                    l7lVar = l7lVar2;
                    i3 = i5;
                    vlfVar.y(apyVar, ut3.G0(l7lVar2, y29.E, y29.C), null, null, riyVar, null, null, 2, 1, null, wceVar, i4 | 113270784, 0, 620);
                    wceVar.w(false);
                } else {
                    i3 = i2;
                    l7lVar = l7lVar2;
                    b = 0;
                    wceVar.F0(2134046350);
                    wceVar.w(false);
                }
                final c4s c4sVar = (c4s) CollectionsKt.U(tfgVar);
                int i6 = i3;
                int i7 = (wceVar.h(c4sVar) ? 1 : 0) | ((i6 & 7168) == 2048 ? (byte) 1 : b);
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (i7 != 0 || objO0 == pk5Var) {
                    function5 = function2;
                    Function0 function0 = new Function0() { // from class: w4s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b;
                            c4s c4sVar2 = c4sVar;
                            Function1 function8 = function5;
                            switch (b3) {
                                case 0:
                                    function8.invoke(c4sVar2.a);
                                    break;
                                case 1:
                                    function8.invoke(c4sVar2.a);
                                    break;
                                default:
                                    function8.invoke(c4sVar2.a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function0);
                    obj = function0;
                } else {
                    function5 = function2;
                    obj = objO0;
                }
                Function0 function8 = (Function0) obj;
                int i8 = (wceVar.h(c4sVar) ? 1 : 0) | ((57344 & i6) == 16384 ? (byte) 1 : b);
                Object objO1 = wceVar.o0();
                if (i8 != 0 || objO1 == pk5Var) {
                    function6 = function3;
                    final byte b3 = 1;
                    Function0 function9 = new Function0() { // from class: w4s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            c4s c4sVar2 = c4sVar;
                            Function1 function10 = function6;
                            switch (b4) {
                                case 0:
                                    function10.invoke(c4sVar2.a);
                                    break;
                                case 1:
                                    function10.invoke(c4sVar2.a);
                                    break;
                                default:
                                    function10.invoke(c4sVar2.a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function9);
                    obj2 = function9;
                } else {
                    function6 = function3;
                    obj2 = objO1;
                }
                Function0 function10 = (Function0) obj2;
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarH0 = ut3.H0(o7lVarE2, y29.E, 0.0f, 2);
                y60 y60Var = c4sVar.a;
                int i9 = (wceVar.h(c4sVar) ? 1 : 0) | ((i6 & 896) == 256 ? (byte) 1 : b);
                Object objO2 = wceVar.o0();
                if (i9 != 0 || objO2 == pk5Var) {
                    function4 = function1;
                    final byte b4 = 2;
                    Function0 function11 = new Function0() { // from class: w4s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            c4s c4sVar2 = c4sVar;
                            Function1 function12 = function4;
                            switch (b5) {
                                case 0:
                                    function12.invoke(c4sVar2.a);
                                    break;
                                case 1:
                                    function12.invoke(c4sVar2.a);
                                    break;
                                default:
                                    function12.invoke(c4sVar2.a);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(function11);
                    obj3 = function11;
                } else {
                    function4 = function1;
                    obj3 = objO2;
                }
                bti.m(c4sVar, function8, function10, oy2.C(o7lVarH0, y60Var, (Function0) obj3), wceVar, 0);
                wceVar.w(true);
            }
            f6sVarE.d = function7;
        }
        function4 = function1;
        function5 = function2;
        function6 = function3;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b5 = 1;
            final Function1 function12 = function5;
            final Function1 function13 = function6;
            final Function1 function14 = function4;
            function7 = new Function2() { // from class: v4s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    byte b6 = b5;
                    int i10 = i;
                    switch (b6) {
                        case 0:
                            ((Integer) obj5).getClass();
                            zti.u(apyVar, tfgVar, function14, function12, function13, o7lVar, (rk5) obj4, p45.i0(i10 | 1));
                            break;
                        default:
                            ((Integer) obj5).getClass();
                            zti.u(apyVar, tfgVar, function14, function12, function13, o7lVar, (rk5) obj4, p45.i0(i10 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function7;
        }
    }

    public static final void v(final m1i m1iVar, final xot xotVar, final boolean z, final boolean z2, final tfg tfgVar, final Function1 function1, final Function0 function0, final Function0 function2, final Function1 function3, o7l o7lVar, final e1i e1iVar, final boolean z3, final ket ketVar, rk5 rk5Var, int i, int i2) {
        int i3;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(2027317091);
        int i4 = i | (wceVar2.j(m1iVar) ? 4 : 2) | (wceVar2.h(xotVar) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.i(z2) ? 2048 : 1024) | (wceVar2.h(tfgVar) ? 16384 : 8192) | (wceVar2.j(function1) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function0) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function2) ? 8388608 : 4194304) | (wceVar2.j(function3) ? 67108864 : 33554432) | (wceVar2.h(o7lVar) ? 536870912 : 268435456);
        if ((i2 & 6) == 0) {
            i3 = i2 | (wceVar2.h(e1iVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z3) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar2.h(ketVar) : wceVar2.j(ketVar) ? 256 : 128;
        }
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            wceVar2.y0();
            if ((i & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
            }
            wceVar2.x();
            wceVar = wceVar2;
            keh.f(m1iVar.e().a, o7lVar, uq50.o0(300, 0, null, 6), "refreshLoadStateCrossFadeTransition", szr.K(-1033341435, wceVar2, new y3e() { // from class: zot
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    c1j c1jVar = (c1j) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    ((Integer) obj3).getClass();
                    c1jVar.getClass();
                    boolean z4 = c1jVar instanceof z0j;
                    l7l l7lVar = l7l.b;
                    final m1i m1iVar2 = m1iVar;
                    final Function1 function4 = function3;
                    pk5 pk5Var = qk5.a;
                    final byte b = 0;
                    if (z4) {
                        wce wceVar3 = (wce) rk5Var2;
                        wceVar3.F0(2051046737);
                        if (((z0j) c1jVar).b instanceof ust) {
                            wceVar3.F0(2051086262);
                            boolean zJ = wceVar3.j(m1iVar2) | wceVar3.h(function4);
                            Object objO0 = wceVar3.o0();
                            if (zJ || objO0 == pk5Var) {
                                objO0 = new Function0() { // from class: apt
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b) {
                                            case 0:
                                                m1iVar2.f();
                                                function4.invoke(new oot(sot.RETRY, tot.OFFLINE_ERROR));
                                                break;
                                            default:
                                                m1iVar2.f();
                                                function4.invoke(new oot(sot.RETRY, tot.GENERAL_ERROR));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar3.R0(objO0);
                            }
                            Function0 function5 = (Function0) objO0;
                            boolean zH = wceVar3.h(function4);
                            Object objO1 = wceVar3.o0();
                            if (zH || objO1 == pk5Var) {
                                objO1 = new jrr(function4, HttpConstants.CR);
                                wceVar3.R0(objO1);
                            }
                            tsi.r(0, wceVar3, oy2.C(l7lVar, null, (Function0) objO1), function5);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(2052233014);
                            boolean zJ2 = wceVar3.j(m1iVar2) | wceVar3.h(function4);
                            Object objO2 = wceVar3.o0();
                            if (zJ2 || objO2 == pk5Var) {
                                final byte b2 = 1;
                                objO2 = new Function0() { // from class: apt
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        switch (b2) {
                                            case 0:
                                                m1iVar2.f();
                                                function4.invoke(new oot(sot.RETRY, tot.OFFLINE_ERROR));
                                                break;
                                            default:
                                                m1iVar2.f();
                                                function4.invoke(new oot(sot.RETRY, tot.GENERAL_ERROR));
                                                break;
                                        }
                                        return Unit.a;
                                    }
                                };
                                wceVar3.R0(objO2);
                            }
                            Function0 function6 = (Function0) objO2;
                            boolean zH2 = wceVar3.h(function4);
                            Object objO3 = wceVar3.o0();
                            if (zH2 || objO3 == pk5Var) {
                                objO3 = new jrr(function4, (byte) 14);
                                wceVar3.R0(objO3);
                            }
                            tsi.q(0, wceVar3, oy2.C(l7lVar, null, (Function0) objO3), function6);
                            wceVar3.w(false);
                        }
                        wceVar3.w(false);
                    } else if (c1jVar instanceof a1j) {
                        wce wceVar4 = (wce) rk5Var2;
                        wceVar4.F0(-903593049);
                        bti.q(null, wceVar4, 0);
                        wceVar4.w(false);
                    } else {
                        if (!(c1jVar instanceof b1j)) {
                            throw yjx.p((wce) rk5Var2, -903667536, false);
                        }
                        wce wceVar5 = (wce) rk5Var2;
                        wceVar5.F0(-903587256);
                        boolean z5 = z2;
                        e1i e1iVar2 = e1iVar;
                        if (z5 && m1iVar2.c() == 0) {
                            wceVar5.F0(-903587554);
                            z0v.k(3072, wceVar5, tfgVar, e1iVar2, null);
                            wceVar5.w(false);
                        } else {
                            xot xotVar2 = xotVar;
                            if (z5) {
                                wceVar5.F0(2053843433);
                                z0v.l(m1iVar2, zti.G(xotVar2, wceVar5), null, e1iVar2, wceVar5, 24584);
                                wceVar5.w(false);
                            } else if (m1iVar2.c() == 0) {
                                wceVar5.F0(2054267079);
                                boolean zH3 = wceVar5.h(function4);
                                Object objO4 = wceVar5.o0();
                                if (zH3 || objO4 == pk5Var) {
                                    objO4 = new jrr(function4, (byte) 15);
                                    wceVar5.R0(objO4);
                                }
                                o7l o7lVarC = oy2.C(l7lVar, null, (Function0) objO4);
                                Function0 function7 = function0;
                                boolean zH4 = wceVar5.h(function7) | wceVar5.h(function4);
                                Object objO5 = wceVar5.o0();
                                if (zH4 || objO5 == pk5Var) {
                                    objO5 = new p07(function7, function4, (byte) 9);
                                    wceVar5.R0(objO5);
                                }
                                Function0 function8 = (Function0) objO5;
                                Function0 function9 = function2;
                                boolean zH5 = wceVar5.h(function9) | wceVar5.h(function4);
                                Object objO6 = wceVar5.o0();
                                if (zH5 || objO6 == pk5Var) {
                                    objO6 = new p07(function9, function4, (byte) 10);
                                    wceVar5.R0(objO6);
                                }
                                isi.A(z, function8, (Function0) objO6, o7lVarC, wceVar5, 0);
                                wceVar5.w(false);
                            } else {
                                wceVar5.F0(-903510053);
                                zti.t(m1iVar2, xotVar2, function1, e1iVar2, z3, ketVar, wceVar5, 3080);
                                wceVar5 = wceVar5;
                                wceVar5.w(false);
                            }
                        }
                        wceVar5.w(false);
                    }
                    return Unit.a;
                }
            }), wceVar, ((i4 >> 24) & SyslogConstants.LOG_ALERT) | 28032, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new inb(m1iVar, xotVar, z, z2, tfgVar, function1, function0, function2, function3, o7lVar, e1iVar, z3, ketVar, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:112:0x027d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0280  */
    /* JADX WARN: Code duplicated, block: B:116:0x0288  */
    /* JADX WARN: Code duplicated, block: B:118:0x028c  */
    /* JADX WARN: Code duplicated, block: B:119:0x028f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x030d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0310  */
    /* JADX WARN: Code duplicated, block: B:128:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x031f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0332  */
    /* JADX WARN: Code duplicated, block: B:135:0x0335  */
    /* JADX WARN: Code duplicated, block: B:138:0x033d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x033f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0350  */
    /* JADX WARN: Code duplicated, block: B:145:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x035a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void w(stt sttVar, wlt wltVar, float f, e000 e000Var, c6x c6xVar, c6x c6xVar2, c6x c6xVar3, o7l o7lVar, ket ketVar, rk5 rk5Var, int i) {
        wce wceVar;
        e000 e000Var2;
        o7l o7lVar2;
        o7l o7lVar3;
        Object gmqVar;
        l8i l8iVar;
        int i2;
        int i3;
        pk5 pk5Var;
        int i4;
        int i5;
        pk5 pk5Var2;
        pk5 pk5Var3;
        pk5 pk5Var4;
        int i6;
        Object objO0;
        pk5 pk5Var5;
        pk5 pk5Var6;
        int i7;
        Object objO1;
        Continuation continuation;
        int i8;
        Object objO2;
        int i9;
        Object objO3;
        pk5 pk5Var7;
        wltVar.getClass();
        c6xVar.getClass();
        c6xVar2.getClass();
        c6xVar3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1000862179);
        int i10 = i | (wceVar2.j(sttVar) ? 4 : 2) | (wceVar2.j(wltVar) ? 32 : 16) | (wceVar2.e(f) ? 256 : 128) | (wceVar2.h(e000Var) ? 2048 : 1024) | (wceVar2.h(c6xVar) ? 16384 : 8192) | (wceVar2.h(c6xVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.h(c6xVar3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | 12582912 | (wceVar2.h(ketVar) ? 67108864 : 33554432);
        if (wceVar2.t0(i10 & 1, (38347923 & i10) != 38347922)) {
            wceVar2.y0();
            if ((i & 1) == 0 || wceVar2.R()) {
                o7lVar3 = l7l.b;
            } else {
                wceVar2.w0();
                o7lVar3 = o7lVar;
            }
            wceVar2.x();
            m1i m1iVarA = p1i.a(sttVar.r, wceVar2);
            uhl uhlVarD0 = ut3.d0(sttVar.o, wceVar2, 0);
            o7l o7lVar4 = o7lVar3;
            uhl uhlVarC0 = ut3.c0(sttVar.p, Boolean.FALSE, null, wceVar2, 48, 2);
            uhl uhlVarD1 = ut3.d0(c6xVar, wceVar2, (i10 >> 12) & 14);
            uhl uhlVarD2 = ut3.d0(c6xVar2, wceVar2, (i10 >> 15) & 14);
            uhl uhlVarD3 = ut3.d0(sttVar.q, wceVar2, 0);
            int i11 = i10 >> 18;
            uhl uhlVarD4 = ut3.d0(c6xVar3, wceVar2, i11 & 14);
            WeakHashMap weakHashMap = p530.x;
            gog gogVarJ = uq50.j(wsy.a(wceVar2).g, wceVar2);
            e1i e1iVarA = h1i.a(0, 0, wceVar2, 3);
            Object objO4 = wceVar2.o0();
            pk5 pk5Var8 = qk5.a;
            if (objO4 == pk5Var8) {
                objO4 = pqw.b(new sd1(e1iVarA, (byte) 16));
                wceVar2.R0(objO4);
            }
            w5x w5xVar = (w5x) objO4;
            l8i l8iVar2 = (l8i) wceVar2.n(s5j.a);
            boolean zJ = wceVar2.j(l8iVar2) | ((i10 & SyslogConstants.LOG_ALERT) == 32 || wceVar2.j(wltVar)) | wceVar2.j(m1iVarA);
            Object objO5 = wceVar2.o0();
            Continuation continuation2 = null;
            if (zJ || objO5 == pk5Var8) {
                l8iVar = l8iVar2;
                i2 = i11;
                i3 = 0;
                gmqVar = new gmq((Object) l8iVar, (Object) wltVar, (Object) m1iVarA, continuation2, (byte) 18);
                wceVar2.R0(gmqVar);
            } else {
                gmqVar = objO5;
                i2 = i11;
                l8iVar = l8iVar2;
                i3 = 0;
            }
            isg.k(wceVar2, l8iVar, (Function2) gmqVar);
            xot xotVar = (xot) uhlVarD0.getValue();
            boolean zBooleanValue = ((Boolean) uhlVarC0.getValue()).booleanValue();
            boolean z = (((Boolean) uhlVarD2.getValue()).booleanValue() && ((Boolean) uhlVarD3.getValue()).booleanValue()) ? 1 : i3;
            ktt kttVar = (ktt) uhlVarD4.getValue();
            jtt jttVar = kttVar instanceof jtt ? (jtt) kttVar : null;
            tfg tfgVarH = jttVar != null ? jttVar.a : isg.H(new ykt[i3]);
            int i12 = i10 & 7168;
            int i13 = i12 != 2048 ? i3 : 1;
            Object objO6 = wceVar2.o0();
            if (i13 != 0 || objO6 == pk5Var8) {
                pk5Var = pk5Var8;
                i4 = i3;
                i5 = 2048;
                sfs sfsVar = new sfs(1, e000Var, e000.class, "onReviewEvent", "onReviewEvent(Lcom/alltrails/reviews/ui/reviewitem/model/ReviewItemEvent;)V", 0, (byte) 19);
                wceVar2.R0(sfsVar);
                objO6 = sfsVar;
            } else {
                i5 = 2048;
                pk5Var = pk5Var8;
                i4 = i3;
            }
            dfh dfhVar = (dfh) objO6;
            int i14 = i12 != i5 ? i4 : 1;
            Object objO7 = wceVar2.o0();
            if (i14 != 0) {
                pk5Var2 = pk5Var;
                pbs pbsVar = new pbs(0, e000Var, e000.class, "onClearSearchClick", "onClearSearchClick()V", 0, (byte) 16);
                wceVar2.R0(pbsVar);
                objO7 = pbsVar;
            } else {
                pk5 pk5Var9 = pk5Var;
                if (objO7 == pk5Var9) {
                    pk5Var = pk5Var9;
                    pk5Var2 = pk5Var;
                    pbs pbsVar2 = new pbs(0, e000Var, e000.class, "onClearSearchClick", "onClearSearchClick()V", 0, (byte) 16);
                    wceVar2.R0(pbsVar2);
                    objO7 = pbsVar2;
                } else {
                    pk5Var2 = pk5Var9;
                }
            }
            dfh dfhVar2 = (dfh) objO7;
            int i15 = i12 != i5 ? i4 : 1;
            Object objO8 = wceVar2.o0();
            if (i15 == 0) {
                pk5 pk5Var10 = pk5Var2;
                if (objO8 == pk5Var10) {
                    pk5Var3 = pk5Var10;
                } else {
                    pk5Var4 = pk5Var10;
                }
                dfh dfhVar3 = (dfh) objO8;
                if (i12 != i5) {
                    i6 = i4;
                } else {
                    i6 = 1;
                }
                objO0 = wceVar2.o0();
                if (i6 == 0) {
                    pk5Var7 = pk5Var4;
                    if (objO0 == pk5Var7) {
                        pk5Var5 = pk5Var7;
                    } else {
                        e000Var2 = e000Var;
                        pk5Var6 = pk5Var7;
                    }
                    o7l o7lVarD = phw.d(o7lVar4, 1.0f);
                    float fD = gogVarJ.d() + f;
                    float fA = gogVarJ.a();
                    zfx.b.getClass();
                    float f2 = y29.G;
                    v(m1iVarA, xotVar, zBooleanValue, z, tfgVarH, (Function1) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function1) ((dfh) objO0), ut3.I0(o7lVarD, f2, fD, f2, fA), e1iVarA, ((Boolean) uhlVarD1.getValue()).booleanValue(), ketVar, wceVar2, 8, i2 & 896);
                    wceVar = wceVar2;
                    Boolean bool = (Boolean) w5xVar.getValue();
                    bool.getClass();
                    if (i12 != i5) {
                        i7 = i4;
                    } else {
                        i7 = 1;
                    }
                    objO1 = wceVar.o0();
                    pk5 pk5Var11 = pk5Var6;
                    if (i7 == 0 || objO1 == pk5Var11) {
                        continuation = null;
                        objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                        wceVar.R0(objO1);
                    } else {
                        continuation = null;
                    }
                    isg.k(wceVar, bool, (Function2) objO1);
                    Unit unit = Unit.a;
                    if (i12 != i5) {
                        i8 = i4;
                    } else {
                        i8 = 1;
                    }
                    objO2 = wceVar.o0();
                    if (i8 == 0 || objO2 == pk5Var11) {
                        objO2 = new sno(e000Var2, continuation, (byte) 17);
                        wceVar.R0(objO2);
                    }
                    isg.k(wceVar, unit, (Function2) objO2);
                    i9 = i12 != i5 ? i4 : 1;
                    objO3 = wceVar.o0();
                    if (i9 == 0 || objO3 == pk5Var11) {
                        objO3 = new ucr(e000Var2, (byte) 23);
                        wceVar.R0(objO3);
                    }
                    isg.f(unit, (Function1) objO3, wceVar);
                    o7lVar2 = o7lVar4;
                } else {
                    pk5Var5 = pk5Var4;
                }
                e000Var2 = e000Var;
                pk5Var6 = pk5Var5;
                sfs sfsVar2 = new sfs(1, e000Var2, e000.class, "onTriggerAnalyticsEvent", "onTriggerAnalyticsEvent(Lcom/alltrails/reviews/domain/analytics/ReviewSearchAnalyticsEvent;)V", 0, (byte) 20);
                wceVar2.R0(sfsVar2);
                objO0 = sfsVar2;
                o7l o7lVarD2 = phw.d(o7lVar4, 1.0f);
                float fD2 = gogVarJ.d() + f;
                float fA2 = gogVarJ.a();
                zfx.b.getClass();
                float f3 = y29.G;
                v(m1iVarA, xotVar, zBooleanValue, z, tfgVarH, (Function1) dfhVar, (Function0) dfhVar2, (Function0) dfhVar3, (Function1) ((dfh) objO0), ut3.I0(o7lVarD2, f3, fD2, f3, fA2), e1iVarA, ((Boolean) uhlVarD1.getValue()).booleanValue(), ketVar, wceVar2, 8, i2 & 896);
                wceVar = wceVar2;
                Boolean bool2 = (Boolean) w5xVar.getValue();
                bool2.getClass();
                if (i12 != i5) {
                    i7 = i4;
                } else {
                    i7 = 1;
                }
                objO1 = wceVar.o0();
                pk5 pk5Var12 = pk5Var6;
                if (i7 == 0) {
                    continuation = null;
                    objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                    wceVar.R0(objO1);
                } else {
                    continuation = null;
                    objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, bool2, (Function2) objO1);
                Unit unit2 = Unit.a;
                if (i12 != i5) {
                    i8 = i4;
                } else {
                    i8 = 1;
                }
                objO2 = wceVar.o0();
                if (i8 == 0) {
                    objO2 = new sno(e000Var2, continuation, (byte) 17);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new sno(e000Var2, continuation, (byte) 17);
                    wceVar.R0(objO2);
                }
                isg.k(wceVar, unit2, (Function2) objO2);
                if (i12 != i5) {
                }
                objO3 = wceVar.o0();
                if (i9 == 0) {
                    objO3 = new ucr(e000Var2, (byte) 23);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new ucr(e000Var2, (byte) 23);
                    wceVar.R0(objO3);
                }
                isg.f(unit2, (Function1) objO3, wceVar);
                o7lVar2 = o7lVar4;
            } else {
                pk5Var3 = pk5Var2;
            }
            pk5Var4 = pk5Var3;
            pbs pbsVar3 = new pbs(0, e000Var, e000.class, "onClearFiltersClick", "onClearFiltersClick()V", 0, (byte) 17);
            wceVar2.R0(pbsVar3);
            objO8 = pbsVar3;
            dfh dfhVar4 = (dfh) objO8;
            if (i12 != i5) {
                i6 = i4;
            } else {
                i6 = 1;
            }
            objO0 = wceVar2.o0();
            if (i6 == 0) {
                pk5Var7 = pk5Var4;
                if (objO0 == pk5Var7) {
                    pk5Var5 = pk5Var7;
                } else {
                    e000Var2 = e000Var;
                    pk5Var6 = pk5Var7;
                }
                o7l o7lVarD3 = phw.d(o7lVar4, 1.0f);
                float fD3 = gogVarJ.d() + f;
                float fA3 = gogVarJ.a();
                zfx.b.getClass();
                float f4 = y29.G;
                v(m1iVarA, xotVar, zBooleanValue, z, tfgVarH, (Function1) dfhVar, (Function0) dfhVar2, (Function0) dfhVar4, (Function1) ((dfh) objO0), ut3.I0(o7lVarD3, f4, fD3, f4, fA3), e1iVarA, ((Boolean) uhlVarD1.getValue()).booleanValue(), ketVar, wceVar2, 8, i2 & 896);
                wceVar = wceVar2;
                Boolean bool3 = (Boolean) w5xVar.getValue();
                bool3.getClass();
                if (i12 != i5) {
                    i7 = i4;
                } else {
                    i7 = 1;
                }
                objO1 = wceVar.o0();
                pk5 pk5Var13 = pk5Var6;
                if (i7 == 0) {
                    continuation = null;
                    objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                    wceVar.R0(objO1);
                } else {
                    continuation = null;
                    objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                    wceVar.R0(objO1);
                }
                isg.k(wceVar, bool3, (Function2) objO1);
                Unit unit3 = Unit.a;
                if (i12 != i5) {
                    i8 = i4;
                } else {
                    i8 = 1;
                }
                objO2 = wceVar.o0();
                if (i8 == 0) {
                    objO2 = new sno(e000Var2, continuation, (byte) 17);
                    wceVar.R0(objO2);
                } else {
                    objO2 = new sno(e000Var2, continuation, (byte) 17);
                    wceVar.R0(objO2);
                }
                isg.k(wceVar, unit3, (Function2) objO2);
                if (i12 != i5) {
                }
                objO3 = wceVar.o0();
                if (i9 == 0) {
                    objO3 = new ucr(e000Var2, (byte) 23);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new ucr(e000Var2, (byte) 23);
                    wceVar.R0(objO3);
                }
                isg.f(unit3, (Function1) objO3, wceVar);
                o7lVar2 = o7lVar4;
            } else {
                pk5Var5 = pk5Var4;
            }
            e000Var2 = e000Var;
            pk5Var6 = pk5Var5;
            sfs sfsVar3 = new sfs(1, e000Var2, e000.class, "onTriggerAnalyticsEvent", "onTriggerAnalyticsEvent(Lcom/alltrails/reviews/domain/analytics/ReviewSearchAnalyticsEvent;)V", 0, (byte) 20);
            wceVar2.R0(sfsVar3);
            objO0 = sfsVar3;
            o7l o7lVarD4 = phw.d(o7lVar4, 1.0f);
            float fD4 = gogVarJ.d() + f;
            float fA4 = gogVarJ.a();
            zfx.b.getClass();
            float f5 = y29.G;
            v(m1iVarA, xotVar, zBooleanValue, z, tfgVarH, (Function1) dfhVar, (Function0) dfhVar2, (Function0) dfhVar4, (Function1) ((dfh) objO0), ut3.I0(o7lVarD4, f5, fD4, f5, fA4), e1iVarA, ((Boolean) uhlVarD1.getValue()).booleanValue(), ketVar, wceVar2, 8, i2 & 896);
            wceVar = wceVar2;
            Boolean bool4 = (Boolean) w5xVar.getValue();
            bool4.getClass();
            if (i12 != i5) {
                i7 = i4;
            } else {
                i7 = 1;
            }
            objO1 = wceVar.o0();
            pk5 pk5Var14 = pk5Var6;
            if (i7 == 0) {
                continuation = null;
                objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                wceVar.R0(objO1);
            } else {
                continuation = null;
                objO1 = new jit(e000Var2, w5xVar, continuation, (byte) 5);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, bool4, (Function2) objO1);
            Unit unit4 = Unit.a;
            if (i12 != i5) {
                i8 = i4;
            } else {
                i8 = 1;
            }
            objO2 = wceVar.o0();
            if (i8 == 0) {
                objO2 = new sno(e000Var2, continuation, (byte) 17);
                wceVar.R0(objO2);
            } else {
                objO2 = new sno(e000Var2, continuation, (byte) 17);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, unit4, (Function2) objO2);
            if (i12 != i5) {
            }
            objO3 = wceVar.o0();
            if (i9 == 0) {
                objO3 = new ucr(e000Var2, (byte) 23);
                wceVar.R0(objO3);
            } else {
                objO3 = new ucr(e000Var2, (byte) 23);
                wceVar.R0(objO3);
            }
            isg.f(unit4, (Function1) objO3, wceVar);
            o7lVar2 = o7lVar4;
        } else {
            wceVar = wceVar2;
            e000Var2 = e000Var;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oxq(sttVar, wltVar, f, e000Var2, c6xVar, c6xVar2, c6xVar3, o7lVar2, ketVar, i);
        }
    }

    public static final void x(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1978184182);
        byte b = 0;
        if (wceVar.t0(i & 1, i != 0)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new ux00((byte) 21);
                wceVar.R0(objO0);
            }
            dl5.j((Function0) objO0, new vd9(false, false, false), pjf.k, wceVar, 438, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ih10(i, b);
        }
    }

    public static void y(ufy ufyVar, axu axuVar, kfj kfjVar, String str, Long l, int i) {
        yvv yvvVar;
        boolean z = (i & 8) == 0;
        if ((i & 16) != 0) {
            l = null;
        }
        ufyVar.getClass();
        axuVar.getClass();
        kfjVar.getClass();
        str.getClass();
        long jLongValue = l != null ? l.longValue() : ufyVar.a.d();
        int i2 = tfy.a[kfjVar.ordinal()];
        if (i2 == 1) {
            yvvVar = yvv.INFO;
        } else if (i2 == 2) {
            yvvVar = yvv.WARN;
        } else {
            if (i2 != 3) {
                k530.a();
                return;
            }
            yvvVar = yvv.ERROR;
        }
        yvv yvvVar2 = yvvVar;
        long nanos = TimeUnit.MILLISECONDS.toNanos(jLongValue);
        ((vgj) ufyVar.c.invoke()).a(str, Long.valueOf(nanos), Long.valueOf(nanos), yvvVar2, tfy.b[yvvVar2.ordinal()] == 1 ? "WARNING" : yvvVar2.name(), new le2(z, axuVar, HttpConstants.CR));
        fru fruVar = ufyVar.e;
        if (fruVar != null) {
            fruVar.invoke();
        }
    }

    public static String z(long j, float f, int i, String str, String str2) {
        String strQ = c.q(c.q("section_trail_tour_destination/?TrailTour.trailRemoteIdArg={TrailTour.trailRemoteIdArg}&TrailTour.trailLengthArg={TrailTour.trailLengthArg}&TrailTour.trailNameArg={TrailTour.trailNameArg}&TrailTour.trailSlugArg={TrailTour.trailSlugArg}&TrailTour.galleryStartIndex={TrailTour.galleryStartIndex}&TrailTour.tourType={TrailTour.tourType}", "{TrailTour.trailRemoteIdArg}", String.valueOf(j), false), "{TrailTour.trailLengthArg}", String.valueOf(f), false);
        String strQ2 = str != null ? c.q(strQ, "{TrailTour.trailNameArg}", str, false) : c.q(strQ, "{TrailTour.trailNameArg}", "null", false);
        return c.q(c.q(str2 != null ? c.q(strQ2, "{TrailTour.trailSlugArg}", str2, false) : c.q(strQ2, "{TrailTour.trailSlugArg}", "null", false), "{TrailTour.galleryStartIndex}", String.valueOf(i), false), "{TrailTour.tourType}", "Trail", false);
    }
}
