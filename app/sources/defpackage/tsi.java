package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.JsonReader;
import android.util.JsonToken;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.media3.ui.PlayerView;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.mapbox.geojson.Point;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;
import support.ada.embed.common.MetaFieldsJsonException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class tsi implements liw {
    public static final /* synthetic */ int a = 0;

    public static final void A(du20 du20Var, qt20 qt20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        pk5 pk5Var;
        qt20 qt20Var2 = qt20Var;
        du20Var.getClass();
        qt20Var2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1252519004);
        byte b = 4;
        int i2 = i | (wceVar.h(du20Var) ? 4 : 2) | (wceVar.h(qt20Var2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            boolean z = du20Var instanceof cu20;
            pk5 pk5Var2 = qk5.a;
            if (z) {
                wceVar.F0(226549536);
                tfg tfgVar = ((cu20) du20Var).b;
                ArrayList<xt20> arrayList = new ArrayList();
                for (Object obj : tfgVar.b) {
                    if (obj instanceof xt20) {
                        arrayList.add(obj);
                    }
                }
                for (xt20 xt20Var : arrayList) {
                    int i3 = i2 & SyslogConstants.LOG_ALERT;
                    int i4 = i2 & 14;
                    boolean z2 = (i3 == 32) | (i4 == b);
                    Object objO0 = wceVar.o0();
                    if (z2 || objO0 == pk5Var2) {
                        objO0 = new tt20((byte) 3, qt20Var2, du20Var);
                        wceVar.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    boolean z3 = (i3 == 32) | (i4 == b);
                    Object objO1 = wceVar.o0();
                    if (z3 || objO1 == pk5Var2) {
                        objO1 = new tt20(b, qt20Var2, du20Var);
                        wceVar.R0(objO1);
                    }
                    Function0 function1 = (Function0) objO1;
                    boolean z4 = (i3 == 32) | (i4 == b);
                    Object objO2 = wceVar.o0();
                    if (z4 || objO2 == pk5Var2) {
                        objO2 = new tt20((byte) 5, qt20Var2, du20Var);
                        wceVar.R0(objO2);
                    }
                    Function0 function2 = (Function0) objO2;
                    boolean z5 = i3 == 32;
                    Object objO3 = wceVar.o0();
                    if (z5 || objO3 == pk5Var2) {
                        pk5Var = pk5Var2;
                        js10 js10Var = new js10(0, qt20Var2, qt20.class, "onWaypointPageCloseClick", "onWaypointPageCloseClick()V", 0, (byte) 23);
                        wceVar.R0(js10Var);
                        objO3 = js10Var;
                    } else {
                        pk5Var = pk5Var2;
                    }
                    dl5.o(xt20Var, function0, function1, function2, (Function0) ((dfh) objO3), wceVar, 0);
                    qt20Var2 = qt20Var;
                    pk5Var2 = pk5Var;
                    b = 4;
                }
                wceVar.w(false);
            } else if (du20Var instanceof bu20) {
                wceVar.F0(561524060);
                p2j.E(false, false, wceVar, 48, 1);
                wceVar.w(false);
            } else {
                if (!(du20Var instanceof au20)) {
                    throw yjx.p(wceVar, 561495573, false);
                }
                wceVar.F0(561526687);
                boolean z6 = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO4 = wceVar.o0();
                if (z6 || objO4 == pk5Var2) {
                    js10 js10Var2 = new js10(0, qt20Var, qt20.class, "onWaypointPageRetryClick", "onWaypointPageRetryClick()V", 0, (byte) 24);
                    wceVar.R0(js10Var2);
                    objO4 = js10Var2;
                }
                v5g.A((Function0) ((dfh) objO4), wceVar, 0);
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
            f6sVarE.d = new ut20(du20Var, qt20Var, o7lVar2, i, (byte) 0);
        }
    }

    public static final void B(int i, int i2, rk5 rk5Var, o7l o7lVar) {
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(168653364);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        byte b = 1;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                o7lVar = l7l.b;
            }
            iaj.E((i3 & 14) | 48, 0, wceVar, o7lVar, true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new i07(b, i, i2, o7lVar);
        }
    }

    public static long C(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(d6e.r(fbu.p(j, "overflow: checkedAdd(", ", "), ")", j2));
    }

    public static final LinkedHashMap D(InputStream inputStream) throws IOException {
        Object objValueOf;
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            if (jsonReader.peek() != JsonToken.BEGIN_OBJECT) {
                throw new MetaFieldsJsonException();
            }
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                JsonToken jsonTokenPeek = jsonReader.peek();
                if (jsonTokenPeek != null) {
                    int i = jb20.a[jsonTokenPeek.ordinal()];
                    if (i == 1) {
                        objValueOf = Double.valueOf(jsonReader.nextDouble());
                    } else if (i == 2) {
                        objValueOf = Boolean.valueOf(jsonReader.nextBoolean());
                    } else if (i == 3) {
                        objValueOf = jsonReader.nextString();
                    }
                    objValueOf.getClass();
                    strNextName.getClass();
                    linkedHashMap.put(strNextName, objValueOf);
                }
                throw new MetaFieldsJsonException();
            }
            jsonReader.endObject();
            if (jsonReader.peek() != JsonToken.END_DOCUMENT) {
                throw new MetaFieldsJsonException();
            }
            Unit unit = Unit.a;
            jsonReader.close();
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                vbh.o(jsonReader, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static long E(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (zij.a[roundingMode.ordinal()]) {
            case 1:
                a3j.v(j4 == 0);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            case 4:
                return j3 + ((long) i);
            case 5:
                if (i <= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
                return j3 + ((long) i);
            default:
                throw new AssertionError();
        }
    }

    public static long F(long j, long j2) {
        a3j.u(j, "a");
        a3j.u(j2, "b");
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static String G(int i) {
        ArrayList arrayList = new ArrayList();
        if ((i & 4) != 0) {
            arrayList.add("IMAGE_CAPTURE");
        }
        if ((i & 1) != 0) {
            arrayList.add("PREVIEW");
        }
        if ((i & 2) != 0) {
            arrayList.add("VIDEO_CAPTURE");
        }
        return String.join("|", arrayList);
    }

    public static final int H(Context context) {
        context.getClass();
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static final /* synthetic */ JSONObject I(Map map) {
        map.getClass();
        if (map.isEmpty()) {
            return null;
        }
        return new JSONObject(map);
    }

    public static f010 J(f010 f010Var, String[] strArr, Map map) {
        int i = 0;
        if (f010Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (f010) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                f010 f010Var2 = new f010();
                int length = strArr.length;
                while (i < length) {
                    f010Var2.a((f010) map.get(strArr[i]));
                    i++;
                }
                return f010Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                f010Var.a((f010) map.get(strArr[0]));
                return f010Var;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    f010Var.a((f010) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return f010Var;
    }

    public static long K(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if (!((iNumberOfLeadingZeros < 64) | ((j2 == Long.MIN_VALUE) & (j < 0)))) {
            long j4 = j * j2;
            if (j == 0 || j4 / j == j2) {
                return j4;
            }
        }
        return j3;
    }

    public static final boolean L(kpl kplVar) {
        kplVar.getClass();
        return (kplVar.a == t1m.PreStart && kplVar.b) ? false : true;
    }

    public static final void M(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void N(String str) {
        throw new IllegalStateException(str);
    }

    public static final void O(String str) {
        throw new NoSuchElementException(str);
    }

    public static String P(y2r y2rVar) {
        String str;
        String strA = y2rVar.a();
        if (y2rVar instanceof x2r) {
            str = "standard";
        } else if (y2rVar instanceof u2r) {
            str = ((u2r) y2rVar).b;
        } else {
            if (!(y2rVar instanceof r2r)) {
                k530.a();
                return null;
            }
            str = ((r2r) y2rVar).b;
        }
        return d6e.o(strA, "&", str);
    }

    public static final vie Q(Point point) {
        point.getClass();
        return new vie(point.latitude(), point.longitude(), (n3l) null);
    }

    public static final Point R(vie vieVar) {
        vieVar.getClass();
        Point pointFromLngLat = Point.fromLngLat(vieVar.c, vieVar.b);
        pointFromLngLat.getClass();
        return pointFromLngLat;
    }

    public static String S(String str) {
        return d6e.B("Title(value=", str, ")");
    }

    public static final void c(i1r i1rVar, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1811988946);
        int i2 = (wceVar2.f(i1rVar.ordinal()) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            mx8 mx8Var = zfx.a;
            o7l o7lVarF0 = ut3.F0(yg8.n(o7lVar, py8.d.d(wceVar2), bb20.k), 24.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarF0);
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
            i1r.Companion.getClass();
            h1r.a(i1rVar).e(k1r.Medium, wceVar2, 6);
            l7l l7lVar = l7l.b;
            e78.d(wceVar2, phw.n(l7lVar, 20.0f));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(R.string.live_share_intro_header), phw.v(phw.e(l7lVar, 1.0f), 3), null, l29.d, riy.Size500, null, null, 0, 0, null, wceVar2, 24624, 0, 996);
            e78.d(wceVar2, phw.n(l7lVar, 8.0f));
            vlfVar.C(new bpy(R.string.live_share_intro_description), tiy.Size200, phw.v(phw.e(l7lVar, 1.0f), 3), null, null, null, 0, 0, null, wceVar2, 432, 0, 1016);
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.live_share_intro_cta);
            o7l o7lVarC = u2j.C(ut3.J0(phw.v(phw.e(l7lVar, 1.0f), 3), 0.0f, 16.0f, 0.0f, 8.0f, 5), "live_share_intro_start_button", wceVar2);
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z87(function0, function1, (byte) 10);
                wceVar2.R0(objO0);
            }
            jy9Var.E(bpyVar, null, (Function0) objO0, o7lVarC, null, false, false, null, null, 0, 0, wceVar2, 48, 4080);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) i1rVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 4);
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
    public static final void d(i1r i1rVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar;
        char c;
        g3j cv5Var;
        byte b;
        Object obj;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(732371064);
        int i2 = i | (wceVar2.f(i1rVar.ordinal()) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            o7l o7lVarB = phd.b(1.0f, phw.v(phw.e(l7lVar, 1.0f), 3), true);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarB);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVarC, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            Context context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar2);
                wceVar2.R0(objO0);
            }
            to6 to6Var = (to6) objO0;
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                m2b m2bVarA = new x1b(context).a();
                Uri uriBuildRawResourceUri = lzr.buildRawResourceUri(R.raw.live_share_video);
                s5d s5dVar = new s5d((byte) 1);
                ofg ofgVar = sfg.c;
                cqs cqsVar = cqs.f;
                List list = Collections.EMPTY_LIST;
                ofg ofgVar2 = sfg.c;
                cqs cqsVar2 = cqs.f;
                cqk cqkVar = new cqk();
                m2bVarA.J(new hqk("", new bqk(s5dVar), uriBuildRawResourceUri != null ? new eqk(uriBuildRawResourceUri, null, null, list, cqsVar2, -9223372036854775807L) : null, new dqk(cqkVar), pqk.C, fqk.a));
                m2bVarA.N(2);
                q3j q3jVar = new q3j(m2bVarA, to6Var);
                wceVar2.R0(q3jVar);
                objO1 = q3jVar;
            }
            q3j q3jVar2 = (q3j) objO1;
            int i3 = ssi.a[((lhq) ut3.d0(q3jVar2.d, wceVar2, 0).getValue()).ordinal()];
            if (i3 == 1) {
                c = 3;
                cv5Var = f3j.b;
            } else if (i3 != 2) {
                c = 3;
                if (i3 != 3) {
                    k530.a();
                    return;
                }
                cv5Var = new e3j(tb20.b);
            } else {
                c = 3;
                cv5Var = new cv5();
            }
            Unit unit = Unit.a;
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new q1d(q3jVar2, null, (byte) 14);
                wceVar2.R0(objO2);
            }
            isg.k(wceVar2, unit, (Function2) objO2);
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new nsi(q3jVar2, (byte) 0);
                wceVar2.R0(objO3);
            }
            isg.f(unit, (Function1) objO3, wceVar2);
            boolean zH = wceVar2.h(context);
            Object objO4 = wceVar2.o0();
            if (zH || objO4 == pk5Var) {
                PlayerView playerView = new PlayerView(context);
                playerView.setPlayer(q3jVar2.a);
                playerView.setResizeMode(4);
                playerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                b = 0;
                playerView.setUseController(false);
                wceVar2.R0(playerView);
                obj = playerView;
            } else {
                b = 0;
                obj = objO4;
            }
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            gh5 gh5VarK = szr.K(2135622125, wceVar2, new osi((PlayerView) obj, b));
            mx8 mx8Var = zfx.a;
            l3j.i(o7lVarD2, cv5Var, gh5VarK, py8.d.d(wceVar2), k2j.NEUTRAL_800, wceVar2, 24966);
            vlf vlfVar = vlf.j;
            o7l o7lVarC = u2j.C(ut3.J0(l7lVar, 24.0f, 24.0f, 0.0f, 0.0f, 12), "live_share_intro_close_button", wceVar2);
            zfx.a.getClass();
            mx8 mx8Var2 = mx8.a;
            vlfVar.x(bx8.D, "Close Live Share Intro", null, o7lVarC, false, a8g.SMALL, null, y7g.b, function1, wceVar2, ((i2 << 18) & 234881024) | 12779952, 80);
            wce wceVar3 = wceVar2;
            wceVar3.w(true);
            c(i1rVar, function0, function1, phw.v(phw.e(l7lVar, 1.0f), 3), wceVar3, (i2 & 14) | 3072 | (i2 & SyslogConstants.LOG_ALERT) | (i2 & 896));
            wceVar3.w(true);
            wceVar = wceVar3;
        } else {
            wce wceVar4 = wceVar2;
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new psi((Object) i1rVar, (Object) function0, (Object) function1, i, (byte) 0);
        }
    }

    public static final void e(bpy bpyVar, qf1 qf1Var, dlo dloVar, ia3 ia3Var, o7l o7lVar, rk5 rk5Var, int i) {
        bpy bpyVar2;
        int i2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(703153233);
        if ((i & 6) == 0) {
            bpyVar2 = bpyVar;
            i2 = (wceVar2.h(bpyVar2) ? 4 : 2) | i;
        } else {
            bpyVar2 = bpyVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(qf1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(dloVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.h(ia3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 >> 3;
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar2, ((((i2 >> 12) & 14) | (i3 & 896)) >> 3) & SyslogConstants.LOG_ALERT);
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
            int i4 = i2;
            vlf vlfVar = vlf.u;
            vlfVar.t(p9q.T(qf1Var, dloVar.b, wceVar2, i3 & 14), dloVar.c, null, false, null, null, null, null, null, null, 0, 0, null, 0, wceVar2, 0, 0, 32764);
            uiy uiyVar = dloVar.a;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar2, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar2, i4 & 14, 0, 998);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) bpyVar, (Object) qf1Var, (Object) dloVar, (Object) ia3Var, (Object) o7lVar, i, (byte) 25);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:81:0x0112  */
    /* JADX WARN: Code duplicated, block: B:84:0x0121  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void f(final tfg tfgVar, final dlo dloVar, final o7l o7lVar, float f, float f2, float f3, boolean z, rk5 rk5Var, final int i, final int i2) {
        int i3;
        final boolean z2;
        boolean z3;
        final float f4;
        final float f5;
        final float f6;
        f6s f6sVarE;
        final float f7;
        int i4;
        final boolean z4;
        boolean z5;
        final float f8;
        final float f9;
        boolean z6;
        boolean z7;
        boolean zE;
        Object obj;
        int i5;
        tfgVar.getClass();
        dloVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1930776616);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.h(dloVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = i2 & 64;
        if (i6 == 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                i3 |= wceVar.i(z2) ? 1048576 : 524288;
            }
            if ((599187 & i3) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i3 & 1, z3)) {
                wceVar.y0();
                if ((i & 1) != 0 || wceVar.R()) {
                    f7 = y29.D;
                    float f10 = y29.G;
                    i4 = i3 & (-523265);
                    if (i6 != 0) {
                        z5 = true;
                        z4 = false;
                    } else {
                        z4 = z2;
                        z5 = true;
                    }
                    f8 = f10;
                    f9 = f7;
                } else {
                    wceVar.w0();
                    i4 = i3 & (-523265);
                    z4 = z2;
                    z5 = true;
                    f7 = f;
                    f9 = f2;
                    f8 = f3;
                }
                wceVar.x();
                boolean zE2 = wceVar.e(f7);
                if ((i4 & 14) == 4) {
                    z6 = z5;
                } else {
                    z6 = false;
                }
                boolean z8 = z6 | zE2;
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z7 = z5;
                } else {
                    z7 = false;
                }
                boolean zE3 = z8 | z7 | wceVar.e(f8);
                if ((3670016 & i4) != 1048576) {
                    z5 = false;
                }
                zE = zE3 | z5 | wceVar.e(f9);
                Object objO0 = wceVar.o0();
                if (!zE || objO0 == qk5.a) {
                    i5 = 0;
                    obj = new Function2() { // from class: uyk
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            fhx fhxVar = (fhx) obj2;
                            b96 b96Var = (b96) obj3;
                            fhxVar.getClass();
                            final float f11 = f7;
                            int iX0 = (int) fhxVar.x0(f11);
                            final tfg tfgVar2 = tfgVar;
                            final dlo dloVar2 = dloVar;
                            List listJ = fhxVar.j(xyk.CardWidths, new gh5(true, 1003156009, new voh(tfgVar2, dloVar2, (byte) 24)));
                            ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                            Iterator it = listJ.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Integer.valueOf(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)).b));
                            }
                            final int iIntValue = ((Number) CollectionsKt.j0(arrayList)).intValue();
                            int size = (tfgVar2.b.size() - 1) * iX0;
                            if (size < 0) {
                                size = 0;
                            }
                            final boolean z9 = (tfgVar2.b.size() * iIntValue) + size <= b96.h(b96Var.a);
                            final ia3 ia3Var = z9 ? jy9.p : jy9.o;
                            final float f12 = f8;
                            final boolean z10 = z4;
                            final float f13 = f9;
                            jdq jdqVarS = ((znk) fhxVar.j(xyk.Final, new gh5(true, -1098979455, new Function2() { // from class: wyk
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj4, Object obj5) {
                                    boolean z11;
                                    rk5 rk5Var2 = (rk5) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    wce wceVar2 = (wce) rk5Var2;
                                    if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                        float fP0 = ((j39) wceVar2.n(lm5.h)).p0(iIntValue);
                                        j42 j42Var = new j42(f12, true, new b31((byte) 25));
                                        ia3 ia3Var2 = ia3Var;
                                        x05 x05VarA = v05.a(j42Var, ia3Var2, wceVar2, 0);
                                        int iHashCode = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP = wceVar2.p();
                                        l7l l7lVar = l7l.b;
                                        o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
                                        if (z10) {
                                            wceVar2.F0(-1318540103);
                                            tsi.B(0, 1, wceVar2, null);
                                            wceVar2.w(false);
                                        } else {
                                            wceVar2.F0(-1318492053);
                                            wceVar2.w(false);
                                        }
                                        boolean z12 = z9;
                                        tfg tfgVar3 = tfgVar2;
                                        dlo dloVar3 = dloVar2;
                                        if (z12) {
                                            wceVar2.F0(-1318446173);
                                            idu iduVarA = hdu.a(new j42(f11, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                                            int iHashCode2 = Long.hashCode(wceVar2.T);
                                            q2q q2qVarP2 = wceVar2.p();
                                            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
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
                                            tsi.g(tfgVar3, dloVar3, ia3Var2, new fp9(fP0), wceVar2, 0, 0);
                                            z11 = true;
                                            wceVar2.w(true);
                                            wceVar2.w(false);
                                        } else {
                                            wceVar2.F0(-1317989574);
                                            x05 x05VarA2 = v05.a(new j42(f13, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
                                            int iHashCode3 = Long.hashCode(wceVar2.T);
                                            q2q q2qVarP3 = wceVar2.p();
                                            o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                                            wceVar2.J0();
                                            if (wceVar2.S) {
                                                wceVar2.o(vuhVar);
                                            } else {
                                                wceVar2.U0();
                                            }
                                            h7z.f(wceVar2, x05VarA2, wa1Var);
                                            h7z.f(wceVar2, q2qVarP3, wa1Var2);
                                            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                                            h7z.f(wceVar2, o7lVarF3, wa1Var4);
                                            tsi.g(tfgVar3, dloVar3, ia3Var2, null, wceVar2, 0, 8);
                                            z11 = true;
                                            wceVar2.w(true);
                                            wceVar2.w(false);
                                        }
                                        wceVar2.w(z11);
                                    } else {
                                        wceVar2.w0();
                                    }
                                    return Unit.a;
                                }
                            })).get(0)).S(b96Var.a);
                            return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 18));
                        }
                    };
                    wceVar.R0(obj);
                } else {
                    obj = objO0;
                    i5 = 0;
                }
                jq6.k(o7lVar, (Function2) obj, wceVar, (i4 >> 6) & 14, i5);
                f4 = f7;
                f6 = f8;
                z2 = z4;
                f5 = f9;
            } else {
                wceVar.w0();
                f4 = f;
                f5 = f2;
                f6 = f3;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: vyk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        tsi.f(tfgVar, dloVar, o7lVar, f4, f5, f6, z2, (rk5) obj2, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        z2 = z;
        if ((599187 & i3) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i3 & 1, z3)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                f7 = y29.D;
                float f11 = y29.G;
                i4 = i3 & (-523265);
                if (i6 != 0) {
                    z5 = true;
                    z4 = false;
                } else {
                    z4 = z2;
                    z5 = true;
                }
                f8 = f11;
                f9 = f7;
            } else {
                f7 = y29.D;
                float f12 = y29.G;
                i4 = i3 & (-523265);
                if (i6 != 0) {
                    z5 = true;
                    z4 = false;
                } else {
                    z4 = z2;
                    z5 = true;
                }
                f8 = f12;
                f9 = f7;
            }
            wceVar.x();
            boolean zE4 = wceVar.e(f7);
            if ((i4 & 14) == 4) {
                z6 = z5;
            } else {
                z6 = false;
            }
            boolean z9 = z6 | zE4;
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z7 = z5;
            } else {
                z7 = false;
            }
            boolean zE5 = z9 | z7 | wceVar.e(f8);
            if ((3670016 & i4) != 1048576) {
                z5 = false;
            }
            zE = zE5 | z5 | wceVar.e(f9);
            Object objO1 = wceVar.o0();
            if (zE) {
                i5 = 0;
                obj = new Function2() { // from class: uyk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        fhx fhxVar = (fhx) obj2;
                        b96 b96Var = (b96) obj3;
                        fhxVar.getClass();
                        final float f13 = f7;
                        int iX0 = (int) fhxVar.x0(f13);
                        final tfg tfgVar2 = tfgVar;
                        final dlo dloVar2 = dloVar;
                        List listJ = fhxVar.j(xyk.CardWidths, new gh5(true, 1003156009, new voh(tfgVar2, dloVar2, (byte) 24)));
                        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                        Iterator it = listJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)).b));
                        }
                        final int iIntValue = ((Number) CollectionsKt.j0(arrayList)).intValue();
                        int size = (tfgVar2.b.size() - 1) * iX0;
                        if (size < 0) {
                            size = 0;
                        }
                        final boolean z10 = (tfgVar2.b.size() * iIntValue) + size <= b96.h(b96Var.a);
                        final ia3 ia3Var = z10 ? jy9.p : jy9.o;
                        final float f14 = f8;
                        final boolean z11 = z4;
                        final float f15 = f9;
                        jdq jdqVarS = ((znk) fhxVar.j(xyk.Final, new gh5(true, -1098979455, new Function2() { // from class: wyk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                boolean z12;
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    float fP0 = ((j39) wceVar2.n(lm5.h)).p0(iIntValue);
                                    j42 j42Var = new j42(f14, true, new b31((byte) 25));
                                    ia3 ia3Var2 = ia3Var;
                                    x05 x05VarA = v05.a(j42Var, ia3Var2, wceVar2, 0);
                                    int iHashCode = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP = wceVar2.p();
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
                                    if (z11) {
                                        wceVar2.F0(-1318540103);
                                        tsi.B(0, 1, wceVar2, null);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-1318492053);
                                        wceVar2.w(false);
                                    }
                                    boolean z13 = z10;
                                    tfg tfgVar3 = tfgVar2;
                                    dlo dloVar3 = dloVar2;
                                    if (z13) {
                                        wceVar2.F0(-1318446173);
                                        idu iduVarA = hdu.a(new j42(f13, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                                        int iHashCode2 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP2 = wceVar2.p();
                                        o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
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
                                        tsi.g(tfgVar3, dloVar3, ia3Var2, new fp9(fP0), wceVar2, 0, 0);
                                        z12 = true;
                                        wceVar2.w(true);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-1317989574);
                                        x05 x05VarA2 = v05.a(new j42(f15, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
                                        int iHashCode3 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP3 = wceVar2.p();
                                        o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                                        wceVar2.J0();
                                        if (wceVar2.S) {
                                            wceVar2.o(vuhVar);
                                        } else {
                                            wceVar2.U0();
                                        }
                                        h7z.f(wceVar2, x05VarA2, wa1Var);
                                        h7z.f(wceVar2, q2qVarP3, wa1Var2);
                                        u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                                        h7z.f(wceVar2, o7lVarF3, wa1Var4);
                                        tsi.g(tfgVar3, dloVar3, ia3Var2, null, wceVar2, 0, 8);
                                        z12 = true;
                                        wceVar2.w(true);
                                        wceVar2.w(false);
                                    }
                                    wceVar2.w(z12);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        })).get(0)).S(b96Var.a);
                        return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 18));
                    }
                };
                wceVar.R0(obj);
            } else {
                i5 = 0;
                obj = new Function2() { // from class: uyk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        fhx fhxVar = (fhx) obj2;
                        b96 b96Var = (b96) obj3;
                        fhxVar.getClass();
                        final float f13 = f7;
                        int iX0 = (int) fhxVar.x0(f13);
                        final tfg tfgVar2 = tfgVar;
                        final dlo dloVar2 = dloVar;
                        List listJ = fhxVar.j(xyk.CardWidths, new gh5(true, 1003156009, new voh(tfgVar2, dloVar2, (byte) 24)));
                        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                        Iterator it = listJ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Integer.valueOf(((znk) it.next()).S(e96.b(0, 0, 0, 0, 15)).b));
                        }
                        final int iIntValue = ((Number) CollectionsKt.j0(arrayList)).intValue();
                        int size = (tfgVar2.b.size() - 1) * iX0;
                        if (size < 0) {
                            size = 0;
                        }
                        final boolean z10 = (tfgVar2.b.size() * iIntValue) + size <= b96.h(b96Var.a);
                        final ia3 ia3Var = z10 ? jy9.p : jy9.o;
                        final float f14 = f8;
                        final boolean z11 = z4;
                        final float f15 = f9;
                        jdq jdqVarS = ((znk) fhxVar.j(xyk.Final, new gh5(true, -1098979455, new Function2() { // from class: wyk
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj4, Object obj5) {
                                boolean z12;
                                rk5 rk5Var2 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                wce wceVar2 = (wce) rk5Var2;
                                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    float fP0 = ((j39) wceVar2.n(lm5.h)).p0(iIntValue);
                                    j42 j42Var = new j42(f14, true, new b31((byte) 25));
                                    ia3 ia3Var2 = ia3Var;
                                    x05 x05VarA = v05.a(j42Var, ia3Var2, wceVar2, 0);
                                    int iHashCode = Long.hashCode(wceVar2.T);
                                    q2q q2qVarP = wceVar2.p();
                                    l7l l7lVar = l7l.b;
                                    o7l o7lVarF = e78.F(wceVar2, l7lVar);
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
                                    if (z11) {
                                        wceVar2.F0(-1318540103);
                                        tsi.B(0, 1, wceVar2, null);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-1318492053);
                                        wceVar2.w(false);
                                    }
                                    boolean z13 = z10;
                                    tfg tfgVar3 = tfgVar2;
                                    dlo dloVar3 = dloVar2;
                                    if (z13) {
                                        wceVar2.F0(-1318446173);
                                        idu iduVarA = hdu.a(new j42(f13, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
                                        int iHashCode2 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP2 = wceVar2.p();
                                        o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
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
                                        tsi.g(tfgVar3, dloVar3, ia3Var2, new fp9(fP0), wceVar2, 0, 0);
                                        z12 = true;
                                        wceVar2.w(true);
                                        wceVar2.w(false);
                                    } else {
                                        wceVar2.F0(-1317989574);
                                        x05 x05VarA2 = v05.a(new j42(f15, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
                                        int iHashCode3 = Long.hashCode(wceVar2.T);
                                        q2q q2qVarP3 = wceVar2.p();
                                        o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                                        wceVar2.J0();
                                        if (wceVar2.S) {
                                            wceVar2.o(vuhVar);
                                        } else {
                                            wceVar2.U0();
                                        }
                                        h7z.f(wceVar2, x05VarA2, wa1Var);
                                        h7z.f(wceVar2, q2qVarP3, wa1Var2);
                                        u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                                        h7z.f(wceVar2, o7lVarF3, wa1Var4);
                                        tsi.g(tfgVar3, dloVar3, ia3Var2, null, wceVar2, 0, 8);
                                        z12 = true;
                                        wceVar2.w(true);
                                        wceVar2.w(false);
                                    }
                                    wceVar2.w(z12);
                                } else {
                                    wceVar2.w0();
                                }
                                return Unit.a;
                            }
                        })).get(0)).S(b96Var.a);
                        return ook.w0(fhxVar, jdqVarS.b, jdqVarS.c, new c53(jdqVarS, (byte) 18));
                    }
                };
                wceVar.R0(obj);
            }
            jq6.k(o7lVar, (Function2) obj, wceVar, (i4 >> 6) & 14, i5);
            f4 = f7;
            f6 = f8;
            z2 = z4;
            f5 = f9;
        } else {
            wceVar.w0();
            f4 = f;
            f5 = f2;
            f6 = f3;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: vyk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    tsi.f(tfgVar, dloVar, o7lVar, f4, f5, f6, z2, (rk5) obj2, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(tfg tfgVar, dlo dloVar, ia3 ia3Var, fp9 fp9Var, rk5 rk5Var, int i, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-492044700);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i | (wceVar.h(dloVar) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= wceVar.h(ia3Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        int i5 = i4 != 0 ? i3 | 3072 : i3 | (wceVar.h(fp9Var) ? 2048 : 1024);
        if (wceVar.t0(i5 & 1, (i5 & 1171) != 1170)) {
            if (i4 != 0) {
                fp9Var = null;
            }
            for (ryk rykVar : tfgVar.b) {
                bpy bpyVar = rykVar.a;
                qf1 qf1Var = rykVar.b;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new gsj((byte) 14);
                    wceVar.R0(objO0);
                }
                e(bpyVar, qf1Var, dloVar, ia3Var, yg8.R(l7l.b, fp9Var, (Function2) objO0), wceVar, (i5 << 3) & 8064);
            }
        } else {
            wceVar.w0();
        }
        fp9 fp9Var2 = fp9Var;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gq5((byte) 5, i, i2, (Object) tfgVar, (Object) dloVar, (Object) ia3Var, (Object) fp9Var2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010b  */
    /* JADX WARN: Code duplicated, block: B:102:0x010e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0111  */
    /* JADX WARN: Code duplicated, block: B:106:0x0120  */
    /* JADX WARN: Code duplicated, block: B:107:0x0123  */
    /* JADX WARN: Code duplicated, block: B:110:0x012d  */
    /* JADX WARN: Code duplicated, block: B:113:0x013c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:118:0x014f  */
    /* JADX WARN: Code duplicated, block: B:119:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x015a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0165  */
    /* JADX WARN: Code duplicated, block: B:123:0x016e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0178  */
    /* JADX WARN: Code duplicated, block: B:128:0x0192  */
    /* JADX WARN: Code duplicated, block: B:131:0x019f  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0104  */
    /* JADX WARN: Code duplicated, block: B:98:0x0108  */
    public static final void h(final boolean z, final Function0 function0, o7l o7lVar, boolean z2, i1r i1rVar, Function0 function1, Function0 function2, final Function1 function3, rk5 rk5Var, final int i, final int i2) {
        int i3;
        o7l o7lVar2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        int iOrdinal;
        int i7;
        int i8;
        Function0 function4;
        int i9;
        int i10;
        Function0 function5;
        int i11;
        int i12;
        boolean z4;
        final i1r i1rVar2;
        final o7l o7lVar3;
        final boolean z5;
        final Function0 function6;
        final Function0 function7;
        f6s f6sVarE;
        i1r i1rVar3;
        boolean z6;
        boolean z7;
        boolean zI;
        Object objO0;
        bpy bpyVar;
        int i13;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(57801773);
        if ((i & 6) == 0) {
            i3 = (wceVar.i(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar.j(function0) ? 32 : 16;
        }
        int i14 = i2 & 4;
        if (i14 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i3 |= wceVar.h(o7lVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (wceVar.i(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    i3 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (i1rVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = i1rVar.ordinal();
                    }
                    if (wceVar.f(iOrdinal)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        function4 = function1;
                        if (wceVar.j(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        if ((1572864 & i) == 0) {
                            function5 = function2;
                            if (wceVar.j(function5)) {
                                i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                        if ((i & 12582912) == 0) {
                            if (wceVar.j(function3)) {
                                i13 = 8388608;
                            } else {
                                i13 = 4194304;
                            }
                            i3 |= i13;
                        }
                        i12 = i3;
                        if ((i3 & 4793491) != 4793490) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (wceVar.t0(i12 & 1, z4)) {
                            if (i14 != 0) {
                                o7lVar3 = l7l.b;
                            } else {
                                o7lVar3 = o7lVar2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if (i6 != 0) {
                                i1rVar3 = null;
                            } else {
                                i1rVar3 = i1rVar;
                            }
                            if (i8 != 0) {
                                function4 = null;
                            }
                            if (i10 != 0) {
                                function5 = null;
                            }
                            if (function4 != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            Boolean boolValueOf = Boolean.valueOf(z);
                            Boolean boolValueOf2 = Boolean.valueOf(z6);
                            if ((i12 & 14) == 4) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                            objO0 = wceVar.o0();
                            if (zI || objO0 == qk5.a) {
                                objO0 = new a10(z, function3, z6, (Continuation) null);
                                wceVar.R0(objO0);
                            }
                            isg.m(boolValueOf, boolValueOf2, (Function2) objO0, wceVar);
                            if (i1rVar3 != null) {
                                bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                            } else if (function4 != null) {
                                bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                            } else if (z3) {
                                bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                            } else {
                                bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                            }
                            ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                            i1rVar2 = i1rVar3;
                        } else {
                            wceVar.w0();
                            i1rVar2 = i1rVar;
                            o7lVar3 = o7lVar2;
                        }
                        z5 = z3;
                        function6 = function4;
                        function7 = function5;
                        f6sVarE = wceVar.E();
                        if (f6sVarE != null) {
                            f6sVarE.d = new Function2() { // from class: x3n
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 1572864;
                    function5 = function2;
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i12 = i3;
                    if ((i3 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i12 & 1, z4)) {
                        if (i14 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i6 != 0) {
                            i1rVar3 = null;
                        } else {
                            i1rVar3 = i1rVar;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 != 0) {
                            function5 = null;
                        }
                        if (function4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        Boolean boolValueOf3 = Boolean.valueOf(z);
                        Boolean boolValueOf4 = Boolean.valueOf(z6);
                        if ((i12 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                        objO0 = wceVar.o0();
                        if (zI) {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        }
                        isg.m(boolValueOf3, boolValueOf4, (Function2) objO0, wceVar);
                        if (i1rVar3 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                        } else if (function4 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                        } else if (z3) {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                        } else {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                        }
                        ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                        i1rVar2 = i1rVar3;
                    } else {
                        wceVar.w0();
                        i1rVar2 = i1rVar;
                        o7lVar3 = o7lVar2;
                    }
                    z5 = z3;
                    function6 = function4;
                    function7 = function5;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: x3n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                function4 = function1;
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((1572864 & i) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i12 = i3;
                    if ((i3 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i12 & 1, z4)) {
                        if (i14 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i6 != 0) {
                            i1rVar3 = null;
                        } else {
                            i1rVar3 = i1rVar;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 != 0) {
                            function5 = null;
                        }
                        if (function4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        Boolean boolValueOf5 = Boolean.valueOf(z);
                        Boolean boolValueOf6 = Boolean.valueOf(z6);
                        if ((i12 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                        objO0 = wceVar.o0();
                        if (zI) {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        }
                        isg.m(boolValueOf5, boolValueOf6, (Function2) objO0, wceVar);
                        if (i1rVar3 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                        } else if (function4 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                        } else if (z3) {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                        } else {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                        }
                        ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                        i1rVar2 = i1rVar3;
                    } else {
                        wceVar.w0();
                        i1rVar2 = i1rVar;
                        o7lVar3 = o7lVar2;
                    }
                    z5 = z3;
                    function6 = function4;
                    function7 = function5;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: x3n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                function5 = function2;
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf7 = Boolean.valueOf(z);
                    Boolean boolValueOf8 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf7, boolValueOf8, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z3 = z2;
            i6 = i2 & 16;
            if (i6 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (i1rVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = i1rVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function4 = function1;
                    if (wceVar.j(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((1572864 & i) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i12 = i3;
                    if ((i3 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i12 & 1, z4)) {
                        if (i14 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i6 != 0) {
                            i1rVar3 = null;
                        } else {
                            i1rVar3 = i1rVar;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 != 0) {
                            function5 = null;
                        }
                        if (function4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        Boolean boolValueOf9 = Boolean.valueOf(z);
                        Boolean boolValueOf10 = Boolean.valueOf(z6);
                        if ((i12 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                        objO0 = wceVar.o0();
                        if (zI) {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        }
                        isg.m(boolValueOf9, boolValueOf10, (Function2) objO0, wceVar);
                        if (i1rVar3 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                        } else if (function4 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                        } else if (z3) {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                        } else {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                        }
                        ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                        i1rVar2 = i1rVar3;
                    } else {
                        wceVar.w0();
                        i1rVar2 = i1rVar;
                        o7lVar3 = o7lVar2;
                    }
                    z5 = z3;
                    function6 = function4;
                    function7 = function5;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: x3n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                function5 = function2;
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf11 = Boolean.valueOf(z);
                    Boolean boolValueOf12 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf11, boolValueOf12, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function4 = function1;
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((1572864 & i) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf13 = Boolean.valueOf(z);
                    Boolean boolValueOf14 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf13, boolValueOf14, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            function5 = function2;
            if ((i & 12582912) == 0) {
                if (wceVar.j(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i12 = i3;
            if ((i3 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i12 & 1, z4)) {
                if (i14 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    i1rVar3 = null;
                } else {
                    i1rVar3 = i1rVar;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 != 0) {
                    function5 = null;
                }
                if (function4 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean boolValueOf15 = Boolean.valueOf(z);
                Boolean boolValueOf16 = Boolean.valueOf(z6);
                if ((i12 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                objO0 = wceVar.o0();
                if (zI) {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                }
                isg.m(boolValueOf15, boolValueOf16, (Function2) objO0, wceVar);
                if (i1rVar3 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                } else if (function4 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                } else if (z3) {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                } else {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                }
                ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                i1rVar2 = i1rVar3;
            } else {
                wceVar.w0();
                i1rVar2 = i1rVar;
                o7lVar3 = o7lVar2;
            }
            z5 = z3;
            function6 = function4;
            function7 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: x3n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        o7lVar2 = o7lVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (wceVar.i(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                i3 |= 24576;
            } else if ((i & 24576) == 0) {
                if (i1rVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = i1rVar.ordinal();
                }
                if (wceVar.f(iOrdinal)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    function4 = function1;
                    if (wceVar.j(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    if ((1572864 & i) == 0) {
                        function5 = function2;
                        if (wceVar.j(function5)) {
                            i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    if ((i & 12582912) == 0) {
                        if (wceVar.j(function3)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i12 = i3;
                    if ((i3 & 4793491) != 4793490) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (wceVar.t0(i12 & 1, z4)) {
                        if (i14 != 0) {
                            o7lVar3 = l7l.b;
                        } else {
                            o7lVar3 = o7lVar2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if (i6 != 0) {
                            i1rVar3 = null;
                        } else {
                            i1rVar3 = i1rVar;
                        }
                        if (i8 != 0) {
                            function4 = null;
                        }
                        if (i10 != 0) {
                            function5 = null;
                        }
                        if (function4 != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        Boolean boolValueOf17 = Boolean.valueOf(z);
                        Boolean boolValueOf18 = Boolean.valueOf(z6);
                        if ((i12 & 14) == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                        objO0 = wceVar.o0();
                        if (zI) {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        } else {
                            objO0 = new a10(z, function3, z6, (Continuation) null);
                            wceVar.R0(objO0);
                        }
                        isg.m(boolValueOf17, boolValueOf18, (Function2) objO0, wceVar);
                        if (i1rVar3 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                        } else if (function4 != null) {
                            bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                        } else if (z3) {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                        } else {
                            bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                        }
                        ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                        i1rVar2 = i1rVar3;
                    } else {
                        wceVar.w0();
                        i1rVar2 = i1rVar;
                        o7lVar3 = o7lVar2;
                    }
                    z5 = z3;
                    function6 = function4;
                    function7 = function5;
                    f6sVarE = wceVar.E();
                    if (f6sVarE != null) {
                        f6sVarE.d = new Function2() { // from class: x3n
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 1572864;
                function5 = function2;
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf19 = Boolean.valueOf(z);
                    Boolean boolValueOf110 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf19, boolValueOf110, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            function4 = function1;
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((1572864 & i) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf111 = Boolean.valueOf(z);
                    Boolean boolValueOf112 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf111, boolValueOf112, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            function5 = function2;
            if ((i & 12582912) == 0) {
                if (wceVar.j(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i12 = i3;
            if ((i3 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i12 & 1, z4)) {
                if (i14 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    i1rVar3 = null;
                } else {
                    i1rVar3 = i1rVar;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 != 0) {
                    function5 = null;
                }
                if (function4 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean boolValueOf113 = Boolean.valueOf(z);
                Boolean boolValueOf114 = Boolean.valueOf(z6);
                if ((i12 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                objO0 = wceVar.o0();
                if (zI) {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                }
                isg.m(boolValueOf113, boolValueOf114, (Function2) objO0, wceVar);
                if (i1rVar3 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                } else if (function4 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                } else if (z3) {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                } else {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                }
                ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                i1rVar2 = i1rVar3;
            } else {
                wceVar.w0();
                i1rVar2 = i1rVar;
                o7lVar3 = o7lVar2;
            }
            z5 = z3;
            function6 = function4;
            function7 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: x3n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z2;
        i6 = i2 & 16;
        if (i6 != 0) {
            i3 |= 24576;
        } else if ((i & 24576) == 0) {
            if (i1rVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = i1rVar.ordinal();
            }
            if (wceVar.f(iOrdinal)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                function4 = function1;
                if (wceVar.j(function4)) {
                    i9 = 131072;
                } else {
                    i9 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                if ((1572864 & i) == 0) {
                    function5 = function2;
                    if (wceVar.j(function5)) {
                        i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                if ((i & 12582912) == 0) {
                    if (wceVar.j(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i12 = i3;
                if ((i3 & 4793491) != 4793490) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (wceVar.t0(i12 & 1, z4)) {
                    if (i14 != 0) {
                        o7lVar3 = l7l.b;
                    } else {
                        o7lVar3 = o7lVar2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if (i6 != 0) {
                        i1rVar3 = null;
                    } else {
                        i1rVar3 = i1rVar;
                    }
                    if (i8 != 0) {
                        function4 = null;
                    }
                    if (i10 != 0) {
                        function5 = null;
                    }
                    if (function4 != null) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    Boolean boolValueOf115 = Boolean.valueOf(z);
                    Boolean boolValueOf116 = Boolean.valueOf(z6);
                    if ((i12 & 14) == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                    objO0 = wceVar.o0();
                    if (zI) {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    } else {
                        objO0 = new a10(z, function3, z6, (Continuation) null);
                        wceVar.R0(objO0);
                    }
                    isg.m(boolValueOf115, boolValueOf116, (Function2) objO0, wceVar);
                    if (i1rVar3 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                    } else if (function4 != null) {
                        bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                    } else if (z3) {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                    } else {
                        bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                    }
                    ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                    i1rVar2 = i1rVar3;
                } else {
                    wceVar.w0();
                    i1rVar2 = i1rVar;
                    o7lVar3 = o7lVar2;
                }
                z5 = z3;
                function6 = function4;
                function7 = function5;
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: x3n
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 1572864;
            function5 = function2;
            if ((i & 12582912) == 0) {
                if (wceVar.j(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i12 = i3;
            if ((i3 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i12 & 1, z4)) {
                if (i14 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    i1rVar3 = null;
                } else {
                    i1rVar3 = i1rVar;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 != 0) {
                    function5 = null;
                }
                if (function4 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean boolValueOf117 = Boolean.valueOf(z);
                Boolean boolValueOf118 = Boolean.valueOf(z6);
                if ((i12 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                objO0 = wceVar.o0();
                if (zI) {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                }
                isg.m(boolValueOf117, boolValueOf118, (Function2) objO0, wceVar);
                if (i1rVar3 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                } else if (function4 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                } else if (z3) {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                } else {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                }
                ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                i1rVar2 = i1rVar3;
            } else {
                wceVar.w0();
                i1rVar2 = i1rVar;
                o7lVar3 = o7lVar2;
            }
            z5 = z3;
            function6 = function4;
            function7 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: x3n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        function4 = function1;
        i10 = i2 & 64;
        if (i10 != 0) {
            if ((1572864 & i) == 0) {
                function5 = function2;
                if (wceVar.j(function5)) {
                    i11 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            if ((i & 12582912) == 0) {
                if (wceVar.j(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i12 = i3;
            if ((i3 & 4793491) != 4793490) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (wceVar.t0(i12 & 1, z4)) {
                if (i14 != 0) {
                    o7lVar3 = l7l.b;
                } else {
                    o7lVar3 = o7lVar2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if (i6 != 0) {
                    i1rVar3 = null;
                } else {
                    i1rVar3 = i1rVar;
                }
                if (i8 != 0) {
                    function4 = null;
                }
                if (i10 != 0) {
                    function5 = null;
                }
                if (function4 != null) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                Boolean boolValueOf119 = Boolean.valueOf(z);
                Boolean boolValueOf1110 = Boolean.valueOf(z6);
                if ((i12 & 14) == 4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
                objO0 = wceVar.o0();
                if (zI) {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new a10(z, function3, z6, (Continuation) null);
                    wceVar.R0(objO0);
                }
                isg.m(boolValueOf119, boolValueOf1110, (Function2) objO0, wceVar);
                if (i1rVar3 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
                } else if (function4 != null) {
                    bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
                } else if (z3) {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
                } else {
                    bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
                }
                ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
                i1rVar2 = i1rVar3;
            } else {
                wceVar.w0();
                i1rVar2 = i1rVar;
                o7lVar3 = o7lVar2;
            }
            z5 = z3;
            function6 = function4;
            function7 = function5;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: x3n
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 1572864;
        function5 = function2;
        if ((i & 12582912) == 0) {
            if (wceVar.j(function3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i3 |= i13;
        }
        i12 = i3;
        if ((i3 & 4793491) != 4793490) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (wceVar.t0(i12 & 1, z4)) {
            if (i14 != 0) {
                o7lVar3 = l7l.b;
            } else {
                o7lVar3 = o7lVar2;
            }
            if (i4 != 0) {
                z3 = false;
            }
            if (i6 != 0) {
                i1rVar3 = null;
            } else {
                i1rVar3 = i1rVar;
            }
            if (i8 != 0) {
                function4 = null;
            }
            if (i10 != 0) {
                function5 = null;
            }
            if (function4 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            Boolean boolValueOf1111 = Boolean.valueOf(z);
            Boolean boolValueOf1112 = Boolean.valueOf(z6);
            if ((i12 & 14) == 4) {
                z7 = true;
            } else {
                z7 = false;
            }
            zI = z7 | ((i12 & 29360128) == 8388608) | wceVar.i(z6);
            objO0 = wceVar.o0();
            if (zI) {
                objO0 = new a10(z, function3, z6, (Continuation) null);
                wceVar.R0(objO0);
            } else {
                objO0 = new a10(z, function3, z6, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.m(boolValueOf1111, boolValueOf1112, (Function2) objO0, wceVar);
            if (i1rVar3 != null) {
                bpyVar = new bpy(R.string.internet_connection_offline_mode_toast);
            } else if (function4 != null) {
                bpyVar = new bpy(R.string.internet_connection_offline_forced_toast_base);
            } else if (z3) {
                bpyVar = new bpy(R.string.internet_connection_offline_toast_base_upsell);
            } else {
                bpyVar = new bpy(R.string.internet_connection_offline_toast_base);
            }
            ghj.l(z, function0, new v1o(bpyVar, i1rVar3, function4, function4 == null ? function5 : null), o7lVar3, wceVar, (i12 & 126) | ((i12 << 3) & 7168));
            i1rVar2 = i1rVar3;
        } else {
            wceVar.w0();
            i1rVar2 = i1rVar;
            o7lVar3 = o7lVar2;
        }
        z5 = z3;
        function6 = function4;
        function7 = function5;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: x3n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    tsi.h(z, function0, o7lVar3, z5, i1rVar2, function6, function7, function3, (rk5) obj, p45.i0(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(q3c q3cVar, uad uadVar, rk5 rk5Var, int i) {
        int i2;
        q3cVar.getClass();
        uadVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-672470582);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(q3cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(uadVar) : wceVar.j(uadVar) ? 32 : 16;
        }
        boolean z = false;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            uhl uhlVarU = hvo.u(q3cVar.t2, wceVar, 0);
            j39 j39Var = (j39) wceVar.n(lm5.h);
            boolean zF = wceVar.f(((Number) uhlVarU.getValue()).intValue()) | wceVar.h(j39Var);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zF || objO0 == pk5Var) {
                objO0 = pqw.b(new nam(j39Var, uhlVarU, (byte) 29));
                wceVar.R0(objO0);
            }
            w5x w5xVar = (w5x) objO0;
            Unit unit = Unit.a;
            boolean zH = wceVar.h(w5xVar);
            if ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(uadVar))) {
                z = true;
            }
            boolean z2 = zH | z;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new tim((Object) w5xVar, (Object) uadVar, (Continuation) null, (byte) 25);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, unit, (Function2) objO1);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r0f(q3cVar, uadVar, i, (byte) 26);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0160  */
    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:105:0x016e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0184  */
    /* JADX WARN: Code duplicated, block: B:110:0x0195  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:121:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x020e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0221  */
    /* JADX WARN: Code duplicated, block: B:128:0x0242  */
    /* JADX WARN: Code duplicated, block: B:131:0x0253  */
    /* JADX WARN: Code duplicated, block: B:132:0x0266  */
    /* JADX WARN: Code duplicated, block: B:135:0x0277  */
    /* JADX WARN: Code duplicated, block: B:136:0x0290  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:144:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:147:0x02da  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:151:0x0301  */
    /* JADX WARN: Code duplicated, block: B:152:0x0317  */
    /* JADX WARN: Code duplicated, block: B:154:0x0327  */
    /* JADX WARN: Code duplicated, block: B:157:0x0339  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:34:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
    /* JADX WARN: Code duplicated, block: B:86:0x012a  */
    /* JADX WARN: Code duplicated, block: B:88:0x012e  */
    /* JADX WARN: Code duplicated, block: B:89:0x013c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0140  */
    /* JADX WARN: Code duplicated, block: B:92:0x0142  */
    /* JADX WARN: Code duplicated, block: B:94:0x0146  */
    /* JADX WARN: Code duplicated, block: B:96:0x014e  */
    /* JADX WARN: Code duplicated, block: B:98:0x015b  */
    public static final void j(final List list, final t7k t7kVar, final String str, final boolean z, final ofy ofyVar, tfg tfgVar, Function1 function1, Function2 function2, mac macVar, cmf cmfVar, rk5 rk5Var, final int i, final int i2, final int i3) {
        tfg tfgVarH;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Function2 function3;
        int i10;
        int i11;
        int i12;
        cmf cmfVar2;
        int i13;
        int i14;
        boolean z2;
        final cmf cmfVar3;
        final tfg tfgVar2;
        final Function1 function4;
        final Function2 function5;
        final mac macVar2;
        f6s f6sVarE;
        int i15;
        Function1 function6;
        Function2 function7;
        mac macVar3;
        int i16;
        tfg tfgVar3;
        Object objO0;
        cmf cmfVar4;
        uac uacVar;
        int i17;
        boolean zJ;
        list.getClass();
        t7kVar.getClass();
        str.getClass();
        ofyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1221967477);
        int i18 = i | (wceVar.h(list) ? 32 : 16) | (wceVar.j(t7kVar) ? 256 : 128) | (wceVar.h(str) ? 2048 : 1024) | (wceVar.i(z) ? 16384 : 8192) | (wceVar.h(ofyVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if ((i3 & 32) == 0) {
            tfgVarH = tfgVar;
            int i19 = wceVar.h(tfgVarH) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            i4 = i18 | i19;
            i5 = 12582912 | i4;
            i6 = i3 & 128;
            if (i6 != 0) {
                i8 = i4 | 113246208;
            } else {
                if (wceVar.j(function1)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i8 = i5 | i7;
            }
            i9 = i3 & 256;
            if (i9 != 0) {
                i11 = i8 | 805306368;
                function3 = function2;
            } else {
                function3 = function2;
                if (wceVar.j(function3)) {
                    i10 = 536870912;
                } else {
                    i10 = 268435456;
                }
                i11 = i8 | i10;
            }
            if ((i3 & 512) != 0) {
                i12 = 2;
            } else {
                if ((i2 & 8) == 0) {
                    zJ = wceVar.h(macVar);
                } else {
                    zJ = wceVar.j(macVar);
                }
                if (zJ) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
            }
            int i20 = i2 | i12;
            if ((i3 & 1024) == 0) {
                cmfVar2 = cmfVar;
                int i21 = wceVar.j(cmfVar2) ? 32 : 16;
                i13 = i20 | i21;
                i14 = i11;
                if ((i11 & 306783377) == 306783376 || (i13 & 19) != 18) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (wceVar.t0(i14 & 1, z2)) {
                    wceVar.y0();
                    if ((i & 1) != 0 || wceVar.R()) {
                        if ((i3 & 32) != 0) {
                            tfgVarH = isg.H(new wor[0]);
                            i15 = i14 & (-3670017);
                        } else {
                            i15 = i14;
                        }
                        if (i6 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i9 != 0) {
                            objO0 = wceVar.o0();
                            if (objO0 == qk5.a) {
                                objO0 = new gsj((byte) 8);
                                wceVar.R0(objO0);
                            }
                            function7 = (Function2) objO0;
                        } else {
                            function7 = function3;
                        }
                        if ((i3 & 512) != 0) {
                            macVar3 = new mac();
                            i13 &= -15;
                        } else {
                            macVar3 = macVar;
                        }
                        if ((i3 & 1024) != 0) {
                            i13 &= -113;
                            cmfVar2 = new cmf();
                        }
                        function5 = function7;
                        i16 = i15;
                        tfgVar3 = tfgVarH;
                    } else {
                        wceVar.w0();
                        int i22 = (i3 & 32) != 0 ? i14 & (-3670017) : i14;
                        if ((i3 & 512) != 0) {
                            i13 &= -15;
                        }
                        if ((i3 & 1024) != 0) {
                            i13 &= -113;
                        }
                        function6 = function1;
                        i16 = i22;
                        tfgVar3 = tfgVarH;
                        function5 = function3;
                        macVar3 = macVar;
                    }
                    wceVar.x();
                    if (list.contains(qlo.PrecipitationOverlay)) {
                        wceVar.F0(510402964);
                        mbj.u(t7kVar, str, wceVar, (i16 >> 6) & 126);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(510528855);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.TemperatureOverlay)) {
                        wceVar.F0(510593366);
                        swi.m(t7kVar, str, wceVar, (i16 >> 6) & 126);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(510717335);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.SnowDepthOverlay)) {
                        wceVar.F0(510779800);
                        d3j.q(t7kVar, str, wceVar, (i16 >> 6) & 126);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(510901847);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.HeatmapOverlay)) {
                        wceVar.F0(510964529);
                        cmf cmfVar5 = cmfVar2;
                        khg.i(str, z, ofyVar, cmfVar5, wceVar, ((i16 >> 9) & 1022) | ((i13 << 6) & 7168));
                        cmfVar4 = cmfVar5;
                        wceVar.w(false);
                    } else {
                        cmfVar4 = cmfVar2;
                        wceVar.F0(511154807);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.LandBoundariesOverlay) || tfgVar3.b.isEmpty()) {
                        wceVar.F0(511458359);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(511268081);
                        yor.a(tfgVar3, str, null, wceVar, ((i16 >> 18) & 14) | ((i16 >> 6) & SyslogConstants.LOG_ALERT) | 384);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.PrivateLandsOverlay)) {
                        wceVar.F0(511521754);
                        y9r.a(str, null, wceVar, (i16 >> 9) & 14, 2);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(511580375);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.ActiveWildfireOverlay)) {
                        wceVar.F0(511649970);
                        int i23 = i16 >> 21;
                        ke.a(str, function6, function5, wceVar, ((i16 >> 9) & 14) | (i23 & SyslogConstants.LOG_ALERT) | (i23 & 896));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(511839287);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.FallFoliageOverlay)) {
                        wceVar.F0(511910990);
                        uacVar = macVar3.a;
                        if (uacVar != null) {
                            i17 = uacVar.a;
                        } else {
                            i17 = 1;
                        }
                        zvz.j(str, i17, macVar3.b, macVar3.c, macVar3.d, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 12) & 458752));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(512257911);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.SlopeAngleOverlay)) {
                        wceVar.F0(512321802);
                        swi.i(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(512457303);
                        wceVar.w(false);
                    }
                    if (list.contains(qlo.HillshadeOverlay)) {
                        wceVar.F0(512520171);
                        nat.n(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                        wceVar.w(false);
                    } else {
                        wceVar.F0(512654711);
                        wceVar.w(false);
                    }
                    tfgVar2 = tfgVar3;
                    function4 = function6;
                    macVar2 = macVar3;
                    cmfVar3 = cmfVar4;
                } else {
                    wceVar.w0();
                    tfg tfgVar4 = tfgVarH;
                    cmfVar3 = cmfVar2;
                    tfgVar2 = tfgVar4;
                    function4 = function1;
                    function5 = function3;
                    macVar2 = macVar;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new Function2() { // from class: tik
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iI0 = p45.i0(i | 1);
                            int iI1 = p45.i0(i2);
                            tsi.j(list, t7kVar, str, z, ofyVar, tfgVar2, function4, function5, macVar2, cmfVar3, (rk5) obj, iI0, iI1, i3);
                            return Unit.a;
                        }
                    };
                }
            }
            cmfVar2 = cmfVar;
            i13 = i20 | i21;
            i14 = i11;
            if ((i11 & 306783377) == 306783376) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i14 & 1, z2)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        tfgVarH = isg.H(new wor[0]);
                        i15 = i14 & (-3670017);
                    } else {
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new gsj((byte) 8);
                            wceVar.R0(objO0);
                        }
                        function7 = (Function2) objO0;
                    } else {
                        function7 = function3;
                    }
                    if ((i3 & 512) != 0) {
                        macVar3 = new mac();
                        i13 &= -15;
                    } else {
                        macVar3 = macVar;
                    }
                    if ((i3 & 1024) != 0) {
                        i13 &= -113;
                        cmfVar2 = new cmf();
                    }
                    function5 = function7;
                    i16 = i15;
                    tfgVar3 = tfgVarH;
                } else {
                    if ((i3 & 32) != 0) {
                        tfgVarH = isg.H(new wor[0]);
                        i15 = i14 & (-3670017);
                    } else {
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new gsj((byte) 8);
                            wceVar.R0(objO0);
                        }
                        function7 = (Function2) objO0;
                    } else {
                        function7 = function3;
                    }
                    if ((i3 & 512) != 0) {
                        macVar3 = new mac();
                        i13 &= -15;
                    } else {
                        macVar3 = macVar;
                    }
                    if ((i3 & 1024) != 0) {
                        i13 &= -113;
                        cmfVar2 = new cmf();
                    }
                    function5 = function7;
                    i16 = i15;
                    tfgVar3 = tfgVarH;
                }
                wceVar.x();
                if (list.contains(qlo.PrecipitationOverlay)) {
                    wceVar.F0(510402964);
                    mbj.u(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510528855);
                    wceVar.w(false);
                }
                if (list.contains(qlo.TemperatureOverlay)) {
                    wceVar.F0(510593366);
                    swi.m(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510717335);
                    wceVar.w(false);
                }
                if (list.contains(qlo.SnowDepthOverlay)) {
                    wceVar.F0(510779800);
                    d3j.q(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510901847);
                    wceVar.w(false);
                }
                if (list.contains(qlo.HeatmapOverlay)) {
                    wceVar.F0(510964529);
                    cmf cmfVar6 = cmfVar2;
                    khg.i(str, z, ofyVar, cmfVar6, wceVar, ((i16 >> 9) & 1022) | ((i13 << 6) & 7168));
                    cmfVar4 = cmfVar6;
                    wceVar.w(false);
                } else {
                    cmfVar4 = cmfVar2;
                    wceVar.F0(511154807);
                    wceVar.w(false);
                }
                if (list.contains(qlo.LandBoundariesOverlay)) {
                    wceVar.F0(511458359);
                    wceVar.w(false);
                } else {
                    wceVar.F0(511458359);
                    wceVar.w(false);
                }
                if (list.contains(qlo.PrivateLandsOverlay)) {
                    wceVar.F0(511521754);
                    y9r.a(str, null, wceVar, (i16 >> 9) & 14, 2);
                    wceVar.w(false);
                } else {
                    wceVar.F0(511580375);
                    wceVar.w(false);
                }
                if (list.contains(qlo.ActiveWildfireOverlay)) {
                    wceVar.F0(511649970);
                    int i24 = i16 >> 21;
                    ke.a(str, function6, function5, wceVar, ((i16 >> 9) & 14) | (i24 & SyslogConstants.LOG_ALERT) | (i24 & 896));
                    wceVar.w(false);
                } else {
                    wceVar.F0(511839287);
                    wceVar.w(false);
                }
                if (list.contains(qlo.FallFoliageOverlay)) {
                    wceVar.F0(511910990);
                    uacVar = macVar3.a;
                    if (uacVar != null) {
                        i17 = uacVar.a;
                    } else {
                        i17 = 1;
                    }
                    zvz.j(str, i17, macVar3.b, macVar3.c, macVar3.d, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 12) & 458752));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512257911);
                    wceVar.w(false);
                }
                if (list.contains(qlo.SlopeAngleOverlay)) {
                    wceVar.F0(512321802);
                    swi.i(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512457303);
                    wceVar.w(false);
                }
                if (list.contains(qlo.HillshadeOverlay)) {
                    wceVar.F0(512520171);
                    nat.n(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512654711);
                    wceVar.w(false);
                }
                tfgVar2 = tfgVar3;
                function4 = function6;
                macVar2 = macVar3;
                cmfVar3 = cmfVar4;
            } else {
                wceVar.w0();
                tfg tfgVar5 = tfgVarH;
                cmfVar3 = cmfVar2;
                tfgVar2 = tfgVar5;
                function4 = function1;
                function5 = function3;
                macVar2 = macVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: tik
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        tsi.j(list, t7kVar, str, z, ofyVar, tfgVar2, function4, function5, macVar2, cmfVar3, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        tfgVarH = tfgVar;
        i4 = i18 | i19;
        i5 = 12582912 | i4;
        i6 = i3 & 128;
        if (i6 != 0) {
            i8 = i4 | 113246208;
        } else {
            if (wceVar.j(function1)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i8 = i5 | i7;
        }
        i9 = i3 & 256;
        if (i9 != 0) {
            i11 = i8 | 805306368;
            function3 = function2;
        } else {
            function3 = function2;
            if (wceVar.j(function3)) {
                i10 = 536870912;
            } else {
                i10 = 268435456;
            }
            i11 = i8 | i10;
        }
        if ((i3 & 512) != 0) {
            i12 = 2;
        } else {
            if ((i2 & 8) == 0) {
                zJ = wceVar.h(macVar);
            } else {
                zJ = wceVar.j(macVar);
            }
            if (zJ) {
                i12 = 4;
            } else {
                i12 = 2;
            }
        }
        int i25 = i2 | i12;
        if ((i3 & 1024) == 0) {
            cmfVar2 = cmfVar;
            if (wceVar.j(cmfVar2)) {
            }
            i13 = i25 | i21;
            i14 = i11;
            if ((i11 & 306783377) == 306783376) {
                z2 = true;
            } else {
                z2 = true;
            }
            if (wceVar.t0(i14 & 1, z2)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i3 & 32) != 0) {
                        tfgVarH = isg.H(new wor[0]);
                        i15 = i14 & (-3670017);
                    } else {
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new gsj((byte) 8);
                            wceVar.R0(objO0);
                        }
                        function7 = (Function2) objO0;
                    } else {
                        function7 = function3;
                    }
                    if ((i3 & 512) != 0) {
                        macVar3 = new mac();
                        i13 &= -15;
                    } else {
                        macVar3 = macVar;
                    }
                    if ((i3 & 1024) != 0) {
                        i13 &= -113;
                        cmfVar2 = new cmf();
                    }
                    function5 = function7;
                    i16 = i15;
                    tfgVar3 = tfgVarH;
                } else {
                    if ((i3 & 32) != 0) {
                        tfgVarH = isg.H(new wor[0]);
                        i15 = i14 & (-3670017);
                    } else {
                        i15 = i14;
                    }
                    if (i6 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i9 != 0) {
                        objO0 = wceVar.o0();
                        if (objO0 == qk5.a) {
                            objO0 = new gsj((byte) 8);
                            wceVar.R0(objO0);
                        }
                        function7 = (Function2) objO0;
                    } else {
                        function7 = function3;
                    }
                    if ((i3 & 512) != 0) {
                        macVar3 = new mac();
                        i13 &= -15;
                    } else {
                        macVar3 = macVar;
                    }
                    if ((i3 & 1024) != 0) {
                        i13 &= -113;
                        cmfVar2 = new cmf();
                    }
                    function5 = function7;
                    i16 = i15;
                    tfgVar3 = tfgVarH;
                }
                wceVar.x();
                if (list.contains(qlo.PrecipitationOverlay)) {
                    wceVar.F0(510402964);
                    mbj.u(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510528855);
                    wceVar.w(false);
                }
                if (list.contains(qlo.TemperatureOverlay)) {
                    wceVar.F0(510593366);
                    swi.m(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510717335);
                    wceVar.w(false);
                }
                if (list.contains(qlo.SnowDepthOverlay)) {
                    wceVar.F0(510779800);
                    d3j.q(t7kVar, str, wceVar, (i16 >> 6) & 126);
                    wceVar.w(false);
                } else {
                    wceVar.F0(510901847);
                    wceVar.w(false);
                }
                if (list.contains(qlo.HeatmapOverlay)) {
                    wceVar.F0(510964529);
                    cmf cmfVar7 = cmfVar2;
                    khg.i(str, z, ofyVar, cmfVar7, wceVar, ((i16 >> 9) & 1022) | ((i13 << 6) & 7168));
                    cmfVar4 = cmfVar7;
                    wceVar.w(false);
                } else {
                    cmfVar4 = cmfVar2;
                    wceVar.F0(511154807);
                    wceVar.w(false);
                }
                if (list.contains(qlo.LandBoundariesOverlay)) {
                    wceVar.F0(511458359);
                    wceVar.w(false);
                } else {
                    wceVar.F0(511458359);
                    wceVar.w(false);
                }
                if (list.contains(qlo.PrivateLandsOverlay)) {
                    wceVar.F0(511521754);
                    y9r.a(str, null, wceVar, (i16 >> 9) & 14, 2);
                    wceVar.w(false);
                } else {
                    wceVar.F0(511580375);
                    wceVar.w(false);
                }
                if (list.contains(qlo.ActiveWildfireOverlay)) {
                    wceVar.F0(511649970);
                    int i26 = i16 >> 21;
                    ke.a(str, function6, function5, wceVar, ((i16 >> 9) & 14) | (i26 & SyslogConstants.LOG_ALERT) | (i26 & 896));
                    wceVar.w(false);
                } else {
                    wceVar.F0(511839287);
                    wceVar.w(false);
                }
                if (list.contains(qlo.FallFoliageOverlay)) {
                    wceVar.F0(511910990);
                    uacVar = macVar3.a;
                    if (uacVar != null) {
                        i17 = uacVar.a;
                    } else {
                        i17 = 1;
                    }
                    zvz.j(str, i17, macVar3.b, macVar3.c, macVar3.d, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 12) & 458752));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512257911);
                    wceVar.w(false);
                }
                if (list.contains(qlo.SlopeAngleOverlay)) {
                    wceVar.F0(512321802);
                    swi.i(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512457303);
                    wceVar.w(false);
                }
                if (list.contains(qlo.HillshadeOverlay)) {
                    wceVar.F0(512520171);
                    nat.n(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                    wceVar.w(false);
                } else {
                    wceVar.F0(512654711);
                    wceVar.w(false);
                }
                tfgVar2 = tfgVar3;
                function4 = function6;
                macVar2 = macVar3;
                cmfVar3 = cmfVar4;
            } else {
                wceVar.w0();
                tfg tfgVar6 = tfgVarH;
                cmfVar3 = cmfVar2;
                tfgVar2 = tfgVar6;
                function4 = function1;
                function5 = function3;
                macVar2 = macVar;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: tik
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        tsi.j(list, t7kVar, str, z, ofyVar, tfgVar2, function4, function5, macVar2, cmfVar3, (rk5) obj, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        cmfVar2 = cmfVar;
        i13 = i25 | i21;
        i14 = i11;
        if ((i11 & 306783377) == 306783376) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (wceVar.t0(i14 & 1, z2)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if ((i3 & 32) != 0) {
                    tfgVarH = isg.H(new wor[0]);
                    i15 = i14 & (-3670017);
                } else {
                    i15 = i14;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new gsj((byte) 8);
                        wceVar.R0(objO0);
                    }
                    function7 = (Function2) objO0;
                } else {
                    function7 = function3;
                }
                if ((i3 & 512) != 0) {
                    macVar3 = new mac();
                    i13 &= -15;
                } else {
                    macVar3 = macVar;
                }
                if ((i3 & 1024) != 0) {
                    i13 &= -113;
                    cmfVar2 = new cmf();
                }
                function5 = function7;
                i16 = i15;
                tfgVar3 = tfgVarH;
            } else {
                if ((i3 & 32) != 0) {
                    tfgVarH = isg.H(new wor[0]);
                    i15 = i14 & (-3670017);
                } else {
                    i15 = i14;
                }
                if (i6 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i9 != 0) {
                    objO0 = wceVar.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new gsj((byte) 8);
                        wceVar.R0(objO0);
                    }
                    function7 = (Function2) objO0;
                } else {
                    function7 = function3;
                }
                if ((i3 & 512) != 0) {
                    macVar3 = new mac();
                    i13 &= -15;
                } else {
                    macVar3 = macVar;
                }
                if ((i3 & 1024) != 0) {
                    i13 &= -113;
                    cmfVar2 = new cmf();
                }
                function5 = function7;
                i16 = i15;
                tfgVar3 = tfgVarH;
            }
            wceVar.x();
            if (list.contains(qlo.PrecipitationOverlay)) {
                wceVar.F0(510402964);
                mbj.u(t7kVar, str, wceVar, (i16 >> 6) & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(510528855);
                wceVar.w(false);
            }
            if (list.contains(qlo.TemperatureOverlay)) {
                wceVar.F0(510593366);
                swi.m(t7kVar, str, wceVar, (i16 >> 6) & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(510717335);
                wceVar.w(false);
            }
            if (list.contains(qlo.SnowDepthOverlay)) {
                wceVar.F0(510779800);
                d3j.q(t7kVar, str, wceVar, (i16 >> 6) & 126);
                wceVar.w(false);
            } else {
                wceVar.F0(510901847);
                wceVar.w(false);
            }
            if (list.contains(qlo.HeatmapOverlay)) {
                wceVar.F0(510964529);
                cmf cmfVar8 = cmfVar2;
                khg.i(str, z, ofyVar, cmfVar8, wceVar, ((i16 >> 9) & 1022) | ((i13 << 6) & 7168));
                cmfVar4 = cmfVar8;
                wceVar.w(false);
            } else {
                cmfVar4 = cmfVar2;
                wceVar.F0(511154807);
                wceVar.w(false);
            }
            if (list.contains(qlo.LandBoundariesOverlay)) {
                wceVar.F0(511458359);
                wceVar.w(false);
            } else {
                wceVar.F0(511458359);
                wceVar.w(false);
            }
            if (list.contains(qlo.PrivateLandsOverlay)) {
                wceVar.F0(511521754);
                y9r.a(str, null, wceVar, (i16 >> 9) & 14, 2);
                wceVar.w(false);
            } else {
                wceVar.F0(511580375);
                wceVar.w(false);
            }
            if (list.contains(qlo.ActiveWildfireOverlay)) {
                wceVar.F0(511649970);
                int i27 = i16 >> 21;
                ke.a(str, function6, function5, wceVar, ((i16 >> 9) & 14) | (i27 & SyslogConstants.LOG_ALERT) | (i27 & 896));
                wceVar.w(false);
            } else {
                wceVar.F0(511839287);
                wceVar.w(false);
            }
            if (list.contains(qlo.FallFoliageOverlay)) {
                wceVar.F0(511910990);
                uacVar = macVar3.a;
                if (uacVar != null) {
                    i17 = uacVar.a;
                } else {
                    i17 = 1;
                }
                zvz.j(str, i17, macVar3.b, macVar3.c, macVar3.d, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 12) & 458752));
                wceVar.w(false);
            } else {
                wceVar.F0(512257911);
                wceVar.w(false);
            }
            if (list.contains(qlo.SlopeAngleOverlay)) {
                wceVar.F0(512321802);
                swi.i(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            } else {
                wceVar.F0(512457303);
                wceVar.w(false);
            }
            if (list.contains(qlo.HillshadeOverlay)) {
                wceVar.F0(512520171);
                nat.n(str, function5, wceVar, ((i16 >> 9) & 14) | ((i16 >> 24) & SyslogConstants.LOG_ALERT));
                wceVar.w(false);
            } else {
                wceVar.F0(512654711);
                wceVar.w(false);
            }
            tfgVar2 = tfgVar3;
            function4 = function6;
            macVar2 = macVar3;
            cmfVar3 = cmfVar4;
        } else {
            wceVar.w0();
            tfg tfgVar7 = tfgVarH;
            cmfVar3 = cmfVar2;
            tfgVar2 = tfgVar7;
            function4 = function1;
            function5 = function3;
            macVar2 = macVar;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: tik
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    tsi.j(list, t7kVar, str, z, ofyVar, tfgVar2, function4, function5, macVar2, cmfVar3, (rk5) obj, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(mkp mkpVar, o7l o7lVar, rk5 rk5Var, int i) {
        mkpVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1670785873);
        int i2 = (wceVar.h(mkpVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            o7l o7lVarJ0 = ut3.J0(o7lVar, 24.0f, 0.0f, 0.0f, 32.0f, 6);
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
            hj30.b(new apy(mkpVar.a), null, null, null, 0, wceVar, 0, 30);
            e78.d(wceVar, phw.g(l7l.b, 8.0f));
            vlf.u.I(new apy(mkpVar.b), null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(mkpVar, o7lVar, i, (byte) 8);
        }
    }

    public static final void l(o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(328627758);
        int i2 = i | 6;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar = l7l.b;
            o7l o7lVarI0 = ut3.I0(l7lVar, f, 0.0f, f, 40.0f);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            jy9Var.F(phw.o(ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.D, 7), 160.0f, 22.0f), 0.0f, false, wceVar, 0, 6);
            o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, f, 7);
            o7lVar2 = l7lVar;
            jy9Var.F(phw.o(o7lVarJ0, 240.0f, 22.0f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.o(o7lVar2, 120.0f, 8.0f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new s3n(o7lVar2, i, (byte) 15);
        }
    }

    public static final void m(String str, String str2, tfg tfgVar, rk5 rk5Var, int i) {
        str.getClass();
        str2.getClass();
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2090374216);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.h(tfgVar) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            o7l o7lVarF0 = ut3.F0(o7lVarE, 1.5f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarF0);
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
            float f = y29.G;
            o7l o7lVarO = phw.o(l7lVar, 214.0f - f, 118.0f + y29.E);
            ka3 ka3Var = jy9.c;
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarO);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            ka3 ka3Var2 = jy9.k;
            fk3 fk3Var = fk3.a;
            v(str2, 96.0f, fk3Var.a(l7lVar, ka3Var2), wceVar, ((i2 >> 3) & 14) | 48);
            v(str, 118.0f, fk3Var.a(l7lVar, ka3Var), wceVar, (i2 & 14) | 48);
            wceVar.w(true);
            e78.d(wceVar, phw.n(l7lVar, y29.I));
            mbj.m(tfgVar, null, wceVar, (i2 >> 6) & 14, 2);
            e78.d(wceVar, phw.n(l7lVar, f));
            B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) str, (Object) str2, (Object) tfgVar, i, (byte) 29);
        }
    }

    public static final void n(jlq jlqVar, o7l o7lVar, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        ioq ioqVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1513036819);
        int i2 = i | (wceVar2.h(jlqVar) ? 4 : 2) | 48 | (wceVar2.j(function0) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
            Context context = (Context) wceVar2.n(bx9Var);
            boolean z = jlqVar.e;
            double d = jlqVar.d;
            uoy uoyVarE = dpy.e(R.string.poi_description_distance_away_from, new apy(iyi.u(z ? new xih(n3l.i(d)) : new w3l(n3l.j(d)), context)));
            hoq hoqVar = ioq.Companion;
            lqq lqqVar = jlqVar.c;
            hoqVar.getClass();
            lqqVar.getClass();
            switch (goq.a[lqqVar.ordinal()]) {
                case 1:
                    ioqVar = ioq.BAY;
                    break;
                case 2:
                    ioqVar = ioq.BEACH;
                    break;
                case 3:
                    ioqVar = ioq.BIRD;
                    break;
                case 4:
                    ioqVar = ioq.CAMPSITE;
                    break;
                case 5:
                    ioqVar = ioq.CAVE;
                    break;
                case 6:
                    ioqVar = ioq.FORT;
                    break;
                case 7:
                    ioqVar = ioq.GARDEN;
                    break;
                case 8:
                    ioqVar = ioq.HOT_SPRINGS;
                    break;
                case 9:
                    ioqVar = ioq.LAKE;
                    break;
                case 10:
                    ioqVar = ioq.MONUMENT;
                    break;
                case 11:
                    ioqVar = ioq.PEAK;
                    break;
                case 12:
                    ioqVar = ioq.PHOTO_SPOT;
                    break;
                case 13:
                    ioqVar = ioq.RIVER;
                    break;
                case 14:
                    ioqVar = ioq.RUINS;
                    break;
                case 15:
                    ioqVar = ioq.VIEW;
                    break;
                case 16:
                    ioqVar = ioq.WATERFALL;
                    break;
                case 17:
                    ioqVar = ioq.WILDLIFE;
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
                case 50:
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case SyslogConstants.LOG_NEWS /* 56 */:
                    ioqVar = ioq.OTHER;
                    break;
                default:
                    k530.a();
                    return;
            }
            int iconResId = ioqVar.getIconResId();
            float f = hw9.a;
            a0t a0tVar = a0t.g;
            apy apyVarF = dpy.f(jlqVar.b);
            int iO = u84.O(72.0f, wceVar2);
            ri1 ri1Var = ri1.a;
            Context context2 = (Context) wceVar2.n(bx9Var);
            ri1Var.getClass();
            String str = new oeg(ri1.a(context2), d6e.j(jlqVar.a, "points_of_interest/", "/profile_photo"), new xdg(iO, iO), tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
            str.getClass();
            l7l l7lVar = l7l.b;
            wceVar = wceVar2;
            a0tVar.z(apyVarF, null, function0, l7lVar, new fw9(str), null, uoyVarE, Integer.valueOf(iconResId), 0, false, false, false, 0.0f, 0.0f, wceVar, (i2 & 896) | 3120, 0, 16160);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n8q((Object) jlqVar, (Object) o7lVar2, (b4e) function0, i, (byte) 4);
        }
    }

    public static final void o(f000 f000Var, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(854119231);
        int i2 = (wceVar.h(f000Var) ? 4 : 2) | i | 48;
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarD, py8.d.d(wceVar), bb20.k), wceVar, 0);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new sno(f000Var, null, (byte) 9);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new ucr(f000Var, (byte) 7);
                wceVar.R0(objO1);
            }
            isg.f(unit, (Function1) objO1, wceVar);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(f000Var, o7lVar, i, b);
        }
    }

    public static final void p(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        int i2;
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-721424326);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarG0 = ut3.G0(phw.e(l7lVar, 1.0f), y29.G, y29.D);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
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
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.l, uq50.d0(wceVar, R.string.button_back_content_description), uq50.d0(wceVar, R.string.button_back_on_click_label), null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 24) & 234881024) | 196608, 216);
            oz2 oz2Var = oz2.Beta;
            oz2Var.getClass();
            new owm((Object) oz2Var, (byte) 7).W(0, 1, wceVar, null);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new st(function0, o7lVar2, i, (byte) 21);
        }
    }

    public static final void q(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1327587812);
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bpy bpyVar = new bpy(R.string.explore_error_null_state_title);
            bpy bpyVar2 = new bpy(R.string.reviews_search_filter_general_error_null_state_description);
            bpy bpyVar3 = new bpy(R.string.explore_error_null_state_cta);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            yot yotVar = new yot(bpyVar, bpyVar2, bpyVar3, hx8.g, null, null);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new lws((byte) 17);
                wceVar.R0(objO0);
            }
            o7lVar2 = o7lVar;
            function1 = function0;
            fti.v(yotVar, function1, (Function0) objO0, o7lVar2, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 384 | ((i2 << 6) & 7168));
        } else {
            o7lVar2 = o7lVar;
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function1, o7lVar2, i, (byte) 28);
        }
    }

    public static final void r(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1611806121);
        byte b = 16;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            bpy bpyVar = new bpy(R.string.explore_offline_null_state_title);
            bpy bpyVar2 = new bpy(R.string.reviews_search_filter_offline_error_null_state_description);
            bpy bpyVar3 = new bpy(R.string.explore_error_null_state_cta);
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            yot yotVar = new yot(bpyVar, bpyVar2, bpyVar3, hx8.g, null, null);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new lws(b);
                wceVar.R0(objO0);
            }
            o7lVar2 = o7lVar;
            function1 = function0;
            fti.v(yotVar, function1, (Function0) objO0, o7lVar2, wceVar, ((i2 << 3) & SyslogConstants.LOG_ALERT) | 384 | ((i2 << 6) & 7168));
        } else {
            o7lVar2 = o7lVar;
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function1, o7lVar2, i, (byte) 27);
        }
    }

    public static final void s(String str, Function1 function1, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        str.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1983580934);
        int i4 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar.h(o7lVar2) ? 256 : 128);
        }
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            o7lVar3 = i5 != 0 ? l7l.b : o7lVar2;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z = (i3 & 14) == 4;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                p2v p2vVar = new p2v(new apy("Search..."), str, new apy("Search Bar"), new apy("Search"), o7lVar3, 96);
                wceVar.R0(p2vVar);
                objO1 = p2vVar;
            }
            p2v p2vVar2 = (p2v) objO1;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new d2v(function1, uhlVar);
                wceVar.R0(objO2);
            }
            e0t.r.h(p2vVar2, (d2v) objO2, null, wceVar, 48);
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xq((byte) 6, i, i2, o7lVar3, (Object) str, (Object) function1);
        }
    }

    public static final void t(kkv kkvVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        wce wceVar;
        Function0 function2 = function0;
        function2.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1806867461);
        int i2 = i | (wceVar2.h(kkvVar) ? 4 : 2) | (wceVar2.j(function2) ? 32 : 16) | (wceVar2.j(function1) ? 256 : 128);
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar2, 48);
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
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            float f2 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarE2, 0.0f, f2, 0.0f, 0.0f, 13);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarJ0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            e78.d(wceVar2, sh5.c(wceVar2, o7lVarF2, wa1Var4, 1.0f, true));
            vlf vlfVar = vlf.j;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, uq50.d0(wceVar2, R.string.send_to_device_accessibility_close_content_description), uq50.d0(wceVar2, R.string.send_to_device_accessibility_close_on_click_label), null, false, a8g.SMALL, null, null, function1, wceVar2, ((i2 << 18) & 234881024) | 196608, 216);
            wceVar2.w(true);
            e78.d(wceVar2, phw.g(l7lVar, f2));
            ra9.a(kkvVar.d(), null, kkvVar instanceof hkv, wceVar2, 0);
            e78.d(wceVar2, phw.g(l7lVar, f));
            vlf vlfVar2 = vlf.u;
            vlfVar2.y(new bpy(kkvVar.a()), phw.e(l7lVar, 1.0f), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar2, 24624, 0, 1000);
            e78.d(wceVar2, phw.g(l7lVar, f2));
            vlfVar2.I(new bpy(kkvVar.c()), phw.e(l7lVar, 1.0f), new uhy(3), o29.d, uiy.Size200, 0, 0, null, null, null, wceVar2, 24624, 0, 992);
            wceVar = wceVar2;
            e78.d(wceVar, phw.g(l7lVar, f));
            akv akvVarB = kkvVar.b();
            if (akvVarB instanceof yjv) {
                wceVar.F0(-1906992517);
                wceVar.w(false);
                Unit unit = Unit.a;
                function2 = function0;
            } else {
                if (!(akvVarB instanceof zjv)) {
                    throw yjx.p(wceVar, -1446992499, false);
                }
                wceVar.F0(-1906870377);
                jy9 jy9Var = jy9.r;
                int i3 = ((zjv) akvVarB).a;
                bpy bpyVar = new bpy(i3);
                bpy bpyVar2 = new bpy(i3);
                o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
                Object objO0 = wceVar.o0();
                if (z || objO0 == qk5.a) {
                    function2 = function0;
                    objO0 = new zyp(function2, (byte) 29);
                    wceVar.R0(objO0);
                } else {
                    function2 = function0;
                }
                jy9Var.E(bpyVar, bpyVar2, (Function0) objO0, o7lVarE3, null, false, false, null, null, 0, 0, wceVar, 3072, 4080);
                wceVar = wceVar;
                wceVar.w(false);
                Unit unit2 = Unit.a;
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((Object) kkvVar, (Object) function2, (Object) function1, i, (byte) 7);
        }
    }

    public static final void u(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1870845294);
        int i2 = i | 6;
        byte b = 2;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ka3 ka3Var = jy9.g;
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 160.0f);
            mok mokVarC = rj3.c(ka3Var, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG);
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
            hct hctVar = hct.k;
            mx8 mx8Var = zfx.a;
            hctVar.g(0, 2, wceVar, null, l29.d);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cxt(o7lVar, i, b);
        }
    }

    public static final void v(String str, float f, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(984238197);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new v3q(b);
                wceVar.R0(objO0);
            }
            rcg rcgVarE = zwk.e(str, (Function1) objO0, wceVar);
            yh6 yh6Var = ofj.g;
            o7l o7lVarN = phw.n(o7lVar, f);
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            zfx.b.getClass();
            y29 y29Var = y29.a;
            p45.c(rcgVarE, null, uq50.m(o7lVarI, 1.5f, e19.d.d(wceVar), owtVar), null, yh6Var, wceVar, 1572912, 3512);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p4q(str, f, o7lVar, i, (byte) 0);
        }
    }

    public static final void w(i1x i1xVar, rk5 rk5Var, int i) {
        fk3 fk3Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1607522938);
        int i2 = (wceVar.j(i1xVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            List list = i1xVar.a;
            d1x d1xVar = (d1x) CollectionsKt.W(0, list);
            n6p n6pVar = d1xVar != null ? d1xVar.c : null;
            d1x d1xVar2 = (d1x) CollectionsKt.W(1, list);
            n6p n6pVar2 = d1xVar2 != null ? d1xVar2.c : null;
            d1x d1xVar3 = (d1x) CollectionsKt.W(2, list);
            n6p n6pVar3 = d1xVar3 != null ? d1xVar3.c : null;
            l7l l7lVar = l7l.b;
            o7l o7lVarQ0 = ln1.q0(phw.d(l7lVar, 1.0f), 0.0f, 16.0f, 1);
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
                wceVar.F0(1319060391);
                wceVar.w(false);
                fk3Var = fk3Var2;
            } else {
                fk3Var = fk3Var2;
                p9q.n(n6pVar, fk3Var2.a(ln1.p0(a930.P(jwo.d(wceVar, -1204375654, 300, wceVar, l7lVar), -8.0f), 4.0f, -24.0f), jy9.d), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar2 == null) {
                wceVar.F0(1319216228);
                wceVar.w(false);
            } else {
                p9q.n(n6pVar2, fk3Var.a(ln1.p0(a930.P(jwo.d(wceVar, -1204370627, 300, wceVar, l7lVar), 15.0f), 12.0f, 12.0f), jy9.f), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            if (n6pVar3 == null) {
                wceVar.F0(1319374886);
                wceVar.w(false);
            } else {
                p9q.n(n6pVar3, fk3Var.a(ln1.p0(a930.P(jwo.d(wceVar, -1204365509, 300, wceVar, l7lVar), -15.0f), -24.0f, 24.0f), jy9.h), false, wceVar, 0, 6);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r1x(i1xVar, i, (byte) 2);
        }
    }

    public static final void x(v030 v030Var, Function0 function0, rk5 rk5Var, int i) {
        v030Var.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1376124412);
        int i2 = (wceVar.h(v030Var) ? 4 : 2) | i | (wceVar.j(function0) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = v030Var.a(e030.UpdatePayment);
                wceVar.R0(objO0);
            }
            d030 d030Var = (d030) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO1);
            }
            b39.a(sao.z((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(305173902, wceVar, new zgy(function0, (Object) d030Var, objO1, (byte) 25)), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kjy(v030Var, function0, i, (byte) 17);
        }
    }

    public static final void y(du20 du20Var, qt20 qt20Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        du20Var.getClass();
        qt20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1544852108);
        if ((i & 6) == 0) {
            i2 = i | (wceVar.h(du20Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(qt20Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, 8.0f, 1);
            boolean z = ((i3 & 14) == 4) | ((i3 & SyslogConstants.LOG_ALERT) == 32);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new z320(du20Var, qt20Var, (byte) 10);
                wceVar.R0(objO0);
            }
            p45.d(o7lVarH0, null, null, null, null, null, false, null, (Function1) objO0, wceVar, 0, 510);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vyz(du20Var, qt20Var, o7lVar2, i, HttpConstants.CR);
        }
    }

    public static final void z(du20 du20Var, qt20 qt20Var, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        boolean z;
        boolean z2;
        int i2;
        pk5 pk5Var;
        du20Var.getClass();
        qt20Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-489786567);
        qt20 qt20Var2 = qt20Var;
        int i3 = 32;
        int i4 = i | (wceVar.h(du20Var) ? 4 : 2) | (wceVar.h(qt20Var2) ? 32 : 16) | 384;
        boolean z3 = false;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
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
            if (du20Var instanceof cu20) {
                wceVar.F0(2011925714);
                wceVar.F0(-1459118755);
                for (zt20 zt20Var : ((cu20) du20Var).b.b) {
                    if (zt20Var != null) {
                        if (zt20Var instanceof wt20) {
                            wceVar.F0(-2019299194);
                            wt20 wt20Var = (wt20) zt20Var;
                            int i5 = i4 & SyslogConstants.LOG_ALERT;
                            boolean z4 = i5 == i3 ? true : z3;
                            Object objO0 = wceVar.o0();
                            pk5 pk5Var2 = qk5.a;
                            if (z4 || objO0 == pk5Var2) {
                                pk5Var = pk5Var2;
                                js10 js10Var = new js10(0, qt20Var2, qt20.class, "onWaypointPageShowMoreDescription", "onWaypointPageShowMoreDescription()V", 0, (byte) 21);
                                wceVar.R0(js10Var);
                                objO0 = js10Var;
                            } else {
                                pk5Var = pk5Var2;
                            }
                            Function0 function0 = (Function0) ((dfh) objO0);
                            boolean z5 = i5 == i3 ? true : z3;
                            Object objO1 = wceVar.o0();
                            if (z5 || objO1 == pk5Var) {
                                objO1 = new js10(0, qt20Var, qt20.class, "onWaypointPageShowLessDescription", "onWaypointPageShowLessDescription()V", 0, (byte) 22);
                                wceVar.R0(objO1);
                            }
                            Function0 function1 = (Function0) ((dfh) objO1);
                            l7lVar = l7lVar;
                            i2 = i3;
                            z2 = z3 ? 1 : 0;
                            nie.m(wt20Var, null, function0, function1, wceVar, 0, 2);
                            wceVar.w(z2);
                        } else {
                            i2 = i3;
                            z2 = z3;
                            if (zt20Var instanceof yt20) {
                                wceVar.F0(-2019287711);
                                r9j.c((yt20) zt20Var, null, wceVar, z2 ? 1 : 0, 2);
                                wceVar.w(z2);
                            } else if (zt20Var instanceof vt20) {
                                wceVar.F0(-2019284318);
                                nie.f((vt20) zt20Var, null, wceVar, z2 ? 1 : 0, 2);
                                wceVar.w(z2);
                            } else if (zt20Var instanceof xt20) {
                                wceVar.F0(-2019281023);
                                wceVar.w(z2);
                            }
                        }
                        qt20Var2 = qt20Var;
                        i3 = i2;
                        z3 = z2;
                    } else {
                        z2 = z3;
                    }
                    throw yjx.p(wceVar, -2019301616, z2);
                }
                boolean z6 = z3;
                z = true;
                wceVar.w(z6);
                zfx.b.getClass();
                e78.d(wceVar, ut3.F0(l7lVar, y29.H));
                wceVar.w(z6);
            } else {
                z = true;
                if (du20Var instanceof bu20) {
                    wceVar.F0(-1459091373);
                    p2j.E(false, false, wceVar, 6, 2);
                    wceVar.w(false);
                } else {
                    if (!(du20Var instanceof au20)) {
                        throw yjx.p(wceVar, -1459121692, false);
                    }
                    wceVar.F0(-1459088749);
                    wceVar.w(false);
                }
            }
            wceVar.w(z);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut20(du20Var, qt20Var, o7lVar2, i, (byte) 1);
        }
    }

    @Override // defpackage.liw
    public float b(View view, ViewGroup viewGroup) {
        return view.getTranslationY();
    }
}
