package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.net.Uri;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Xml;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.constraintlayout.core.parser.CLParsingException;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.Point;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z0v {
    public static final gh5 a = new gh5(false, -174378054, new xx4((byte) 24));
    public static final gh5 b = new gh5(false, -828486098, new xx4((byte) 25));
    public static final gh5 c = new gh5(false, 219940824, new xx4((byte) 26));
    public static final gh5 d = new gh5(false, 35589082, new xx4((byte) 27));
    public static final gh5 e = new gh5(false, -2109492507, new xx4((byte) 28));
    public static final gh5 f = new gh5(false, -881477349, new xh5(18));
    public static final gh5 g = new gh5(false, 532233474, new xh5(27));
    public static final gh5 h = new gh5(false, -1921337731, new xh5(28));
    public static final gh5 i = new gh5(false, -532534556, new xh5(29));
    public static final gh5 j = new gh5(false, -918457452, new yh5(0));
    public static final gh5 k = new gh5(false, 699882125, new yh5(1));
    public static final gh5 l = new gh5(false, 1007593074, new xh5(19));
    public static final gh5 m = new gh5(false, 558869739, new xh5(20));
    public static final gh5 n;
    public static final gh5 o;
    public static final gh5 p;
    public static final int[] q;
    public static final i650 r;

    static {
        new gh5(false, 272794530, new xh5((byte) 21));
        new gh5(false, -894192549, new xh5((byte) 22));
        new gh5(false, -977047808, new xh5((byte) 23));
        new gh5(false, 932437817, new xh5((byte) 24));
        new gh5(false, -1582850535, new xh5((byte) 25));
        new gh5(false, 153447900, new xh5((byte) 26));
        n = new gh5(false, 1005608866, new gi5((byte) 12));
        o = new gh5(false, -487389871, new ji5((byte) 16));
        p = new gh5(false, -442802681, new ji5((byte) 17));
        q = new int[]{R.attr.stateListAnimator};
        r = new i650((byte) 18);
    }

    public static final juf A(ol20 ol20Var, rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(1770922558);
        juf jufVar = null;
        if (ol20Var instanceof ijf) {
            Context baseContext = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            il20 defaultViewModelProviderFactory = ((ijf) ol20Var).getDefaultViewModelProviderFactory();
            baseContext.getClass();
            defaultViewModelProviderFactory.getClass();
            while (baseContext instanceof ContextWrapper) {
                if (baseContext instanceof ComponentActivity) {
                    lx7 lx7Var = (lx7) ((huf) ml6.D(huf.class, (ComponentActivity) baseContext));
                    jufVar = new juf(lx7Var.c(), defaultViewModelProviderFactory, new i550((Object) lx7Var.c, (Object) lx7Var.d, (byte) 21));
                } else {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
            }
            qfu.h(baseContext, "Expected an activity context for creating a HiltViewModelFactory but instead found: ");
            return null;
        }
        wceVar.w(false);
        return jufVar;
    }

    public static final tfg B(b40 b40Var) {
        List<abz> tracks = b40Var.getTracks();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tracks.iterator();
        while (it.hasNext()) {
            List<lci> lineTimedSegments = ((abz) it.next()).getLineTimedSegments();
            lineTimedSegments.getClass();
            oz4.w(arrayList, lineTimedSegments);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            vtq polyline = ((lci) it2.next()).getPolyline();
            cuq polylineData = polyline != null ? polyline.toPolylineData() : null;
            if (polylineData != null) {
                arrayList2.add(polylineData);
            }
        }
        return isg.c0(arrayList2);
    }

    public static o7l C(o7l o7lVar, boolean z) {
        j210 j210VarO0 = uq50.o0(0, 0, null, 7);
        o7lVar.getClass();
        return o7lVar.d(new zzg(z, j210VarO0));
    }

    public static final BoringLayout.Metrics D(CharSequence charSequence, TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic) {
        if (textDirectionHeuristic.isRtl(charSequence, 0, charSequence.length())) {
            return null;
        }
        return BoringLayout.isBoring(charSequence, textPaint, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    public static vqd E(XmlResourceParser xmlResourceParser, Resources resources) throws Exception {
        int next;
        int i2;
        ArrayList arrayList;
        int i3;
        List list;
        ?? r5;
        long j2;
        Throwable th;
        ?? r6;
        boolean zIsTerminated;
        boolean zIsTerminated2;
        TimeUnit timeUnit = TimeUnit.DAYS;
        do {
            next = xmlResourceParser.next();
            i2 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlResourceParser.require(2, null, "font-family");
        if (!xmlResourceParser.getName().equals("font-family")) {
            P(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), fwr.b);
        int i4 = 0;
        String string = typedArrayObtainAttributes.getString(0);
        String string2 = typedArrayObtainAttributes.getString(5);
        String string3 = typedArrayObtainAttributes.getString(6);
        String string4 = typedArrayObtainAttributes.getString(2);
        int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
        int i5 = 3;
        int integer = typedArrayObtainAttributes.getInteger(3, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
        String string5 = typedArrayObtainAttributes.getString(7);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList2 = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals(ContentType.Font.TYPE)) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), fwr.c);
                        int i6 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(8) ? 8 : 1, 400);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i7 = typedArrayObtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(7) ? 7 : 4);
                        int i8 = typedArrayObtainAttributes2.getInt(i7, 0);
                        int i9 = typedArrayObtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i9, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i9);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            P(xmlResourceParser);
                        }
                        arrayList2.add(new xqd(i6, i8, resourceId2, string7, string6, z));
                    } else {
                        P(xmlResourceParser);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            return new wqd((xqd[]) arrayList2.toArray(new xqd[0]));
        }
        List listL = L(resources, resourceId);
        ArrayList arrayList3 = new ArrayList();
        while (xmlResourceParser.next() != i5) {
            if (xmlResourceParser.getEventType() == i2) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), fwr.d);
                    int i10 = integer;
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(i4);
                        String string9 = typedArrayObtainAttributes3.getString(1);
                        try {
                            String string10 = typedArrayObtainAttributes3.getString(i2);
                            if (string8 == null) {
                                r5 = typedArrayObtainAttributes3;
                                j2 = 1;
                                throw new XmlPullParserException("query attribute must be set in fallback element");
                            }
                            while (xmlResourceParser.next() != 3) {
                                try {
                                    P(xmlResourceParser);
                                } catch (Throwable th2) {
                                    th = th2;
                                    r6 = typedArrayObtainAttributes3;
                                    j2 = 1;
                                }
                            }
                            list = listL;
                            r5 = typedArrayObtainAttributes3;
                            arrayList = arrayList3;
                            i3 = i10;
                            j2 = 1;
                            try {
                                pqd pqdVar = new pqd(string, string2, string8, string9, string10, list);
                                if (r5 instanceof AutoCloseable) {
                                    ((AutoCloseable) r5).close();
                                } else if (r5 instanceof ExecutorService) {
                                    ExecutorService executorService = (ExecutorService) r5;
                                    if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated2 = executorService.isTerminated())) {
                                        executorService.shutdown();
                                        boolean z2 = false;
                                        while (!zIsTerminated2) {
                                            try {
                                                zIsTerminated2 = executorService.awaitTermination(1L, timeUnit);
                                            } catch (InterruptedException unused) {
                                                if (!z2) {
                                                    executorService.shutdownNow();
                                                    z2 = true;
                                                }
                                            }
                                        }
                                        if (z2) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    r5.recycle();
                                }
                                arrayList.add(pqdVar);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            th = th3;
                        } catch (Throwable th4) {
                            th = th4;
                            r5 = typedArrayObtainAttributes3;
                            j2 = 1;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r5 = typedArrayObtainAttributes3;
                        j2 = 1;
                    }
                    th = th;
                    r6 = r5;
                    if (r6 == 0) {
                        throw th;
                    }
                    try {
                        if (r6 instanceof AutoCloseable) {
                            ((AutoCloseable) r6).close();
                            throw th;
                        }
                        if (!(r6 instanceof ExecutorService)) {
                            r6.recycle();
                            throw th;
                        }
                        ExecutorService executorService2 = (ExecutorService) r6;
                        if (executorService2 == ForkJoinPool.commonPool() || (zIsTerminated = executorService2.isTerminated())) {
                            throw th;
                        }
                        executorService2.shutdown();
                        boolean z3 = false;
                        while (!zIsTerminated) {
                            try {
                                zIsTerminated = executorService2.awaitTermination(j2, timeUnit);
                            } catch (InterruptedException unused2) {
                                if (!z3) {
                                    executorService2.shutdownNow();
                                    z3 = true;
                                }
                            }
                        }
                        if (!z3) {
                            throw th;
                        }
                        Thread.currentThread().interrupt();
                        throw th;
                    } catch (Throwable th6) {
                        th.addSuppressed(th6);
                        throw th;
                    }
                }
                arrayList = arrayList3;
                i3 = integer;
                list = listL;
                P(xmlResourceParser);
                arrayList3 = arrayList;
                listL = list;
                integer2 = integer2;
                string5 = string5;
                i2 = 2;
                i5 = 3;
                integer = i3;
                i4 = 0;
            }
        }
        int i11 = integer2;
        String str = string5;
        ArrayList arrayList4 = arrayList3;
        int i12 = integer;
        List list2 = listL;
        if (!arrayList4.isEmpty()) {
            return new yqd(arrayList4, i12, i11, str);
        }
        if (string3 == null) {
            k530.l("The provider font XML requires query attribute or fallback children.");
            return null;
        }
        arrayList4.add(new pqd(string, string2, string3, null, null, list2));
        if (string4 != null) {
            arrayList4.add(new pqd(string, string2, string4, null, null, list2));
        }
        return new yqd(arrayList4, i12, i11, str);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    public static void F(int i2, r5x r5xVar, mq50 mq50Var, ks3 ks3Var) throws CLParsingException {
        String strF;
        bd4 bd4Var = i2 == 0 ? (k0g) r5xVar.e(p5x.HORIZONTAL_CHAIN) : (yf20) r5xVar.e(p5x.VERTICAL_CHAIN);
        ms3 ms3VarR = ks3Var.r(1);
        if (ms3VarR instanceof ks3) {
            ks3 ks3Var2 = (ks3) ms3VarR;
            if (ks3Var2.f.size() < 1) {
                return;
            }
            for (int i3 = 0; i3 < ks3Var2.f.size(); i3++) {
                bd4Var.q(ks3Var2.z(i3));
            }
            if (ks3Var.f.size() > 2) {
                ms3 ms3VarR2 = ks3Var.r(2);
                if (ms3VarR2 instanceof qs3) {
                    qs3 qs3Var = (qs3) ms3VarR2;
                    for (String str : qs3Var.D()) {
                        str.getClass();
                        if (str.equals("style")) {
                            ms3 ms3VarS = qs3Var.s(str);
                            if (ms3VarS instanceof ks3) {
                                ks3 ks3Var3 = (ks3) ms3VarS;
                                if (ks3Var3.f.size() > 1) {
                                    strF = ks3Var3.z(0);
                                    bd4Var.n0 = ks3Var3.t(1);
                                } else {
                                    strF = ms3VarS.f();
                                }
                            } else {
                                strF = ms3VarS.f();
                            }
                            if (strF.equals("packed")) {
                                bd4Var.t0 = m5x.PACKED;
                            } else if (strF.equals("spread_inside")) {
                                bd4Var.t0 = m5x.SPREAD_INSIDE;
                            } else {
                                bd4Var.t0 = m5x.SPREAD;
                            }
                        } else {
                            G(qs3Var, bd4Var, r5xVar, str, mq50Var);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:61:0x00ec. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r22v0, types: [e86] */
    /* JADX WARN: Type inference failed for: r23v0, types: [r5x] */
    public static void G(qs3 qs3Var, e86 e86Var, r5x r5xVar, String str, mq50 mq50Var) throws CLParsingException {
        boolean z;
        char c2;
        boolean z2;
        boolean z3;
        boolean z4 = r5xVar.b;
        ms3 ms3VarY = qs3Var.y(str);
        ks3 ks3Var = ms3VarY instanceof ks3 ? (ks3) ms3VarY : null;
        ?? r16 = -1;
        r16 = -1;
        r16 = -1;
        r16 = -1;
        if (ks3Var == null || ks3Var.f.size() <= 1) {
            String strB = qs3Var.B(str);
            if (strB != null) {
                e86 e86VarB = strB.equals("parent") ? r5xVar.b(0) : r5xVar.b(strB);
                str.getClass();
                switch (str) {
                    case "baseline":
                        r5xVar.a(e86Var.a);
                        r5xVar.a(e86VarB.a);
                        e86Var.d0 = n5x.BASELINE_TO_BASELINE;
                        e86Var.X = e86VarB;
                        break;
                    case "bottom":
                        e86Var.e(e86VarB);
                        break;
                    case "end":
                        if (z4) {
                            e86Var.d0 = n5x.RIGHT_TO_RIGHT;
                            e86Var.M = e86VarB;
                            break;
                        } else {
                            e86Var.d0 = n5x.LEFT_TO_LEFT;
                            e86Var.J = e86VarB;
                            break;
                        }
                        break;
                    case "top":
                        e86Var.p(e86VarB);
                        break;
                    case "start":
                        if (z4) {
                            e86Var.d0 = n5x.LEFT_TO_LEFT;
                            e86Var.J = e86VarB;
                            break;
                        } else {
                            e86Var.d0 = n5x.RIGHT_TO_RIGHT;
                            e86Var.M = e86VarB;
                            break;
                        }
                        break;
                }
            }
            return;
        }
        String strZ = ks3Var.z(0);
        ms3 ms3VarX = ks3Var.x(1);
        String strF = ms3VarX instanceof ss3 ? ms3VarX.f() : null;
        float fA = ks3Var.f.size() > 2 ? r5xVar.a.a(mq50Var.i(ks3Var.x(2))) : 0.0f;
        float fA2 = ks3Var.f.size() > 3 ? r5xVar.a.a(mq50Var.i(ks3Var.x(3))) : 0.0f;
        e86 e86VarB2 = strZ.equals("parent") ? r5xVar.b(0) : r5xVar.b(strZ);
        str.getClass();
        switch (str) {
            case "baseline":
                z = true;
                c2 = 2;
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        r5xVar.a(e86Var.a);
                        r5xVar.a(e86VarB2.a);
                        e86Var.d0 = n5x.BASELINE_TO_BASELINE;
                        e86Var.X = e86VarB2;
                        break;
                    case "bottom":
                        r5xVar.a(e86Var.a);
                        e86Var.d0 = n5x.BASELINE_TO_BOTTOM;
                        e86Var.Z = e86VarB2;
                        break;
                    case "top":
                        r5xVar.a(e86Var.a);
                        e86Var.d0 = n5x.BASELINE_TO_TOP;
                        e86Var.Y = e86VarB2;
                        break;
                }
                z2 = z;
                z3 = false;
                break;
            case "circular":
                z = true;
                float fI = mq50Var.i(ks3Var.r(1));
                float fA3 = ks3Var.f.size() > 2 ? r5xVar.a.a(mq50Var.i(ks3Var.x(2))) : 0.0f;
                e86Var.a0 = e86Var.j(e86VarB2);
                e86Var.b0 = fI;
                e86Var.c0 = fA3;
                e86Var.d0 = n5x.CIRCULAR_CONSTRAINT;
                c2 = 2;
                z2 = z;
                z3 = false;
                break;
            case "bottom":
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        r5xVar.a(e86VarB2.a);
                        e86Var.d0 = n5x.BOTTOM_TO_BASELINE;
                        e86Var.W = e86VarB2;
                        break;
                    case "bottom":
                        e86Var.e(e86VarB2);
                        break;
                    case "top":
                        e86Var.d0 = n5x.BOTTOM_TO_TOP;
                        e86Var.U = e86VarB2;
                        break;
                }
                z = true;
                c2 = 2;
                z2 = z;
                z3 = false;
                break;
            case "end":
                z2 = !z4;
                z = true;
                c2 = 2;
                z3 = true;
                break;
            case "top":
                strF.getClass();
                switch (strF) {
                    case "baseline":
                        r5xVar.a(e86VarB2.a);
                        e86Var.d0 = n5x.TOP_TO_BASELINE;
                        e86Var.T = e86VarB2;
                        break;
                    case "bottom":
                        e86Var.d0 = n5x.TOP_TO_BOTTOM;
                        e86Var.S = e86VarB2;
                        break;
                    case "top":
                        e86Var.p(e86VarB2);
                        break;
                }
                z = true;
                c2 = 2;
                z2 = z;
                z3 = false;
                break;
            case "left":
                z2 = true;
                z = true;
                c2 = 2;
                z3 = true;
                break;
            case "right":
                z2 = false;
                z = true;
                c2 = 2;
                z3 = true;
                break;
            case "start":
                z2 = z4;
                z = true;
                c2 = 2;
                z3 = true;
                break;
            default:
                z = true;
                c2 = 2;
                z2 = z;
                z3 = false;
                break;
        }
        if (z3) {
            strF.getClass();
            switch (strF.hashCode()) {
                case 100571:
                    if (strF.equals("end")) {
                        r16 = 0;
                    }
                    break;
                case 108511772:
                    if (strF.equals("right")) {
                        r16 = z;
                    }
                    break;
                case 109757538:
                    if (strF.equals("start")) {
                        r16 = c2;
                    }
                    break;
            }
            switch (r16) {
                case 0:
                    z = !z4;
                    break;
                case 1:
                    z = false;
                    break;
                case 2:
                    z = z4;
                    break;
            }
            if (z2) {
                if (z) {
                    e86Var.d0 = n5x.LEFT_TO_LEFT;
                    e86Var.J = e86VarB2;
                } else {
                    e86Var.d0 = n5x.LEFT_TO_RIGHT;
                    e86Var.K = e86VarB2;
                }
            } else if (z) {
                e86Var.d0 = n5x.RIGHT_TO_LEFT;
                e86Var.L = e86VarB2;
            } else {
                e86Var.d0 = n5x.RIGHT_TO_RIGHT;
                e86Var.M = e86VarB2;
            }
        }
        e86Var.l(Float.valueOf(fA)).n(Float.valueOf(fA2));
    }

    public static eg9 H(qs3 qs3Var, String str, r5x r5xVar, s3x s3xVar) throws CLParsingException {
        ms3 ms3VarS = qs3Var.s(str);
        eg9 eg9VarD = eg9.d(0);
        if (ms3VarS instanceof ss3) {
            return I(ms3VarS.f());
        }
        if (ms3VarS instanceof os3) {
            return eg9.d(r5xVar.c(Float.valueOf(s3xVar.a(qs3Var.u(str)))));
        }
        if (ms3VarS instanceof qs3) {
            qs3 qs3Var2 = (qs3) ms3VarS;
            String strB = qs3Var2.B("value");
            if (strB != null) {
                eg9VarD = I(strB);
            }
            ms3 ms3VarY = qs3Var2.y("min");
            if (ms3VarY != null) {
                if (ms3VarY instanceof os3) {
                    int iC = r5xVar.c(Float.valueOf(s3xVar.a(((os3) ms3VarY).k())));
                    if (iC >= 0) {
                        eg9VarD.c = iC;
                    }
                } else if (ms3VarY instanceof ss3) {
                    eg9VarD.c = -2;
                }
            }
            ms3 ms3VarY2 = qs3Var2.y("max");
            if (ms3VarY2 != null) {
                if (ms3VarY2 instanceof os3) {
                    int iC2 = r5xVar.c(Float.valueOf(s3xVar.a(((os3) ms3VarY2).k())));
                    if (eg9VarD.d >= 0) {
                        eg9VarD.d = iC2;
                        return eg9VarD;
                    }
                } else if ((ms3VarY2 instanceof ss3) && eg9VarD.b) {
                    eg9VarD.h = eg9.j;
                    eg9VarD.d = Integer.MAX_VALUE;
                }
            }
        }
        return eg9VarD;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static eg9 I(String str) {
        eg9 eg9VarD = eg9.d(0);
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1460244870:
                if (str.equals("preferWrap")) {
                    b2 = 0;
                }
                break;
            case -995424086:
                if (str.equals("parent")) {
                    b2 = 1;
                }
                break;
            case -895684237:
                if (str.equals("spread")) {
                    b2 = 2;
                }
                break;
            case 3657802:
                if (str.equals("wrap")) {
                    b2 = 3;
                }
                break;
        }
        String str2 = eg9.j;
        String str3 = eg9.k;
        switch (b2) {
            case 0:
                return eg9.e(str2);
            case 1:
                return new eg9(eg9.l);
            case 2:
                return eg9.e(str3);
            case 3:
                return new eg9(str2);
            default:
                if (str.endsWith("%")) {
                    float f2 = Float.parseFloat(str.substring(0, str.indexOf(37))) / 100.0f;
                    eg9 eg9Var = new eg9(eg9.m);
                    eg9Var.f = f2;
                    eg9Var.b = true;
                    eg9Var.d = 0;
                    return eg9Var;
                }
                if (!str.contains(ServerSentEventKt.COLON)) {
                    return eg9VarD;
                }
                eg9 eg9Var2 = new eg9(eg9.n);
                eg9Var2.e = str;
                eg9Var2.h = str3;
                eg9Var2.b = true;
                return eg9Var2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e2  */
    public static void J(int i2, r5x r5xVar, String str, qs3 qs3Var) throws CLParsingException {
        ArrayList<String> arrayListD = qs3Var.D();
        e86 e86VarB = r5xVar.b(str);
        if (i2 == 0) {
            r5xVar.d(0, str);
        } else {
            r5xVar.d(1, str);
        }
        boolean z = r5xVar.b || i2 == 0;
        ndf ndfVar = (ndf) e86VarB.c;
        boolean z2 = false;
        boolean z3 = true;
        float fU = 0.0f;
        for (String str2 : arrayListD) {
            str2.getClass();
            switch (str2) {
                case "percent":
                    ms3 ms3VarY = qs3Var.y(str2);
                    ks3 ks3Var = ms3VarY instanceof ks3 ? (ks3) ms3VarY : null;
                    if (ks3Var == null) {
                        fU = qs3Var.u(str2);
                        z2 = true;
                        z3 = true;
                        break;
                    } else {
                        if (ks3Var.f.size() > 1) {
                            String strZ = ks3Var.z(0);
                            float fT = ks3Var.t(1);
                            switch (strZ) {
                                case "end":
                                    z3 = !z;
                                    break;
                                case "left":
                                    z3 = true;
                                    fU = fT;
                                    z2 = true;
                                    continue;
                                    break;
                                case "right":
                                    z3 = false;
                                    break;
                                case "start":
                                    z3 = z;
                                    break;
                            }
                            fU = fT;
                        }
                        z2 = true;
                        break;
                    }
                    break;
                case "end":
                    fU = r5xVar.a.a(qs3Var.u(str2));
                    z3 = !z;
                    break;
                case "left":
                    fU = r5xVar.a.a(qs3Var.u(str2));
                    z3 = true;
                    break;
                case "right":
                    fU = r5xVar.a.a(qs3Var.u(str2));
                    z3 = false;
                    break;
                case "start":
                    fU = r5xVar.a.a(qs3Var.u(str2));
                    z3 = z;
                    break;
            }
        }
        if (z2) {
            if (z3) {
                ndfVar.d = -1;
                ndfVar.e = -1;
                ndfVar.f = fU;
                return;
            } else {
                ndfVar.d = -1;
                ndfVar.e = -1;
                ndfVar.f = 1.0f - fU;
                return;
            }
        }
        if (z3) {
            ndfVar.d = ndfVar.a.c(Float.valueOf(fU));
            ndfVar.e = -1;
            ndfVar.f = 0.0f;
        } else {
            Float fValueOf = Float.valueOf(fU);
            ndfVar.d = -1;
            ndfVar.e = ndfVar.a.c(fValueOf);
            ndfVar.f = 0.0f;
        }
    }

    public static void K(r5x r5xVar, mq50 mq50Var, String str, qs3 qs3Var) throws CLParsingException {
        e86 e86VarB = r5xVar.b(str);
        eg9 eg9Var = e86VarB.e0;
        Iterator it = qs3Var.D().iterator();
        while (it.hasNext()) {
            u(qs3Var, e86VarB, r5xVar, (String) it.next(), mq50Var);
        }
    }

    public static List L(Resources resources, int i2) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static void M(AppBarLayout appBarLayout, float f2) {
        int integer = appBarLayout.getResources().getInteger(com.alltrails.alltrails.R.integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j2 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, com.alltrails.alltrails.R.attr.state_liftable, -com.alltrails.alltrails.R.attr.state_lifted}, ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(j2));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(appBarLayout, "elevation", f2).setDuration(j2));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(appBarLayout, "elevation", 0.0f).setDuration(0L));
        appBarLayout.setStateListAnimator(stateListAnimator);
    }

    public static final void N(vb2 vb2Var, String str, kh1 kh1Var) {
        str.getClass();
        if (kh1Var instanceof jh1) {
            vb2Var.s(str, ((jh1) kh1Var).a);
        } else {
            if (kh1Var.equals(ih1.a) || (kh1Var instanceof fh1) || (kh1Var instanceof gh1) || (kh1Var instanceof hh1)) {
                return;
            }
            k530.a();
        }
    }

    public static final fj O(fj fjVar, tfg tfgVar, Map map) {
        Object obj = null;
        if (fjVar == null) {
            return null;
        }
        long j2 = fjVar.a;
        for (Object obj2 : tfgVar.b) {
            if (((r30) obj2).a == j2) {
                obj = obj2;
                break;
            }
        }
        boolean z = obj != null;
        pm9 pm9Var = (pm9) map.get(Long.valueOf(j2));
        if (pm9Var == null) {
            pm9Var = pm9.c;
        }
        f4l f4lVar = new f4l(pm9Var, z);
        long j3 = fjVar.a;
        String str = fjVar.b;
        cpy cpyVar = fjVar.c;
        cpy cpyVar2 = fjVar.d;
        cpy cpyVar3 = fjVar.e;
        cpy cpyVar4 = fjVar.f;
        str.getClass();
        return new fj(j3, str, cpyVar, cpyVar2, cpyVar3, cpyVar4, f4lVar);
    }

    public static void P(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final zmh Q(zmh zmhVar, zmh zmhVar2) {
        zad zadVarY;
        w2l w2lVar = w2l.q;
        vcw vcwVarZ = d0f.z(zmhVar);
        if (vcwVarZ == null && ((zadVarY = d0f.y(zmhVar)) == null || (vcwVarZ = d0f.J0(zadVarY)) == null)) {
            vcwVarZ = d0f.z(zmhVar);
            vcwVarZ.getClass();
        }
        if (d0f.d0(d0f.a1(vcwVarZ)) != null) {
            return d0f.A0(zmhVar) ? w2lVar.a1(zmhVar2) : zmhVar2;
        }
        s210 s210Var = (s210) CollectionsKt.x0(d0f.V(zmhVar));
        if (s3b.a[d0f.g0(s210Var).ordinal()] == 1) {
            w2lVar.d();
            throw null;
        }
        od10 od10VarC0 = d0f.c0(w2lVar, s210Var);
        od10VarC0.getClass();
        zmh zmhVarQ = Q(od10VarC0, zmhVar2);
        zmhVarQ.getClass();
        if (zmhVarQ instanceof vmh) {
            w2lVar.d();
            throw null;
        }
        StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
        sb.append(w2lVar);
        sb.append(", ");
        throw new IllegalArgumentException(fbu.g(tos.a, w2lVar.getClass(), sb).toString());
    }

    public static int R(boolean z) {
        return z ? 0 : 8;
    }

    public static final long S(long j2, long j3) {
        int iD;
        int iF = tny.f(j2);
        int iE = tny.e(j2);
        if ((tny.f(j3) < tny.e(j2)) && (tny.f(j2) < tny.e(j3))) {
            if ((tny.f(j3) <= tny.f(j2)) && (tny.e(j2) <= tny.e(j3))) {
                iF = tny.f(j3);
                iE = iF;
            } else {
                if ((tny.f(j2) <= tny.f(j3)) && (tny.e(j3) <= tny.e(j2))) {
                    iD = tny.d(j3);
                } else {
                    int iF2 = tny.f(j3);
                    if (iF >= tny.e(j3) || iF2 > iF) {
                        iE = tny.f(j3);
                    } else {
                        iF = tny.f(j3);
                        iD = tny.d(j3);
                    }
                }
                iE -= iD;
            }
        } else if (iE > tny.f(j3)) {
            iF -= tny.d(j3);
            iD = tny.d(j3);
            iE -= iD;
        }
        return uny.a(iF, iE);
    }

    public static final void a(ne neVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i2) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1791057316);
        int i3 = i2 | (wceVar.h(neVar) ? 4 : 2) | (wceVar.j(function0) ? 32 : 16) | (wceVar.h(o7lVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            egc egcVar = egc.p;
            int i4 = neVar.a;
            apy apyVarF = dpy.f(uq50.V(com.alltrails.alltrails.R.plurals.activities_plural, i4, new Object[]{Integer.valueOf(i4)}, wceVar));
            siy siyVar = siy.Size100;
            mx8 mx8Var = zfx.a;
            egcVar.k(apyVarF, siyVar, o7lVar, null, o29.d, null, null, null, false, function0, 0, 0, wceVar, (i3 & 896) | 48 | ((i3 << 24) & 1879048192), 0, 3560);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new me((Object) neVar, (Object) function0, (Object) o7lVar, i2, (byte) 0);
        }
    }

    public static final void b(String str, String str2, String str3, String str4, Function1 function1, boolean z, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-608858265);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.h(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.h(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.h(str4) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.i(z) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        byte b2 = 1;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            Object[] objArr = new Object[0];
            boolean z2 = (i3 & 458752) == 131072;
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new j9(z, b2);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) al6.M0(objArr, (Function0) objO0, wceVar2, 0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            h7z.f(wceVar2, x05VarA, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            vlfVar.y(new apy(str), ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, yg8.w(wceVar2, com.alltrails.alltrails.R.dimen.space_50), 7), null, null, riy.Size200, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            ml6.n(szr.K(-246718738, wceVar2, new me((Object) str2, (Object) uhlVar, (Object) function1, (byte) 7)), wceVar2, 6);
            uoy uoyVarE = dpy.e(com.alltrails.alltrails.R.string.updated_at_date_and_time, new apy(str3), new apy(str4));
            mx8 mx8Var = zfx.a;
            vlfVar.t(uoyVarE, uiy.Size50, ut3.H0(l7lVar, 0.0f, yg8.w(wceVar2, com.alltrails.alltrails.R.dimen.space_8), 1), false, null, null, null, o29.d, null, null, 0, 0, null, 0, wceVar2, 48, 0, 32504);
            wceVar = wceVar2;
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new vq((Object) str, (Object) str2, (Object) str3, (Object) str4, function1, z, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0296  */
    /* JADX WARN: Code duplicated, block: B:101:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:106:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:107:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:114:0x0301  */
    /* JADX WARN: Code duplicated, block: B:118:0x030a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0348  */
    /* JADX WARN: Code duplicated, block: B:124:0x037c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0380  */
    /* JADX WARN: Code duplicated, block: B:127:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:98:0x027d  */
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
    public static final void c(Function0 function0, xsk xskVar, dk2 dk2Var, boolean z, Function1 function1, Function1 function2, Function0 function3, boolean z2, Function1 function4, int i2, rk5 rk5Var, int i3) {
        Function1 function5;
        int i4;
        int i5;
        int i6;
        pk5 pk5Var;
        int i7;
        pk5 pk5Var2;
        int i8;
        fk3 fk3Var;
        ka3 ka3Var;
        l7l l7lVar;
        boolean z3;
        x0 x0Var;
        bpy bpyVar;
        boolean z4;
        Object objO0;
        Object objO1;
        ka3 ka3Var2 = jy9.j;
        function0.getClass();
        xskVar.getClass();
        dk2Var.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1661195651);
        int i9 = (wceVar.j(function0) ? 4 : 2) | i3 | (wceVar.h(xskVar) ? 32 : 16) | (wceVar.h(dk2Var) ? 256 : 128) | (wceVar.i(z) ? 2048 : 1024);
        if ((i3 & 24576) == 0) {
            i9 |= wceVar.j(function1) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i9 |= wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i10 = i9 | (wceVar.j(function3) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.i(z2) ? 8388608 : 4194304);
        if ((100663296 & i3) == 0) {
            i10 |= wceVar.j(function4) ? 67108864 : 33554432;
        }
        int i11 = i10 | 268435456;
        if (wceVar.t0(i11 & 1, (i11 & 306783379) != 306783378)) {
            wceVar.y0();
            if ((i3 & 1) == 0 || wceVar.R()) {
                i5 = i11 & (-1879048193);
                i6 = R.integer.config_mediumAnimTime;
            } else {
                wceVar.w0();
                i5 = i11 & (-1879048193);
                i6 = i2;
            }
            int i12 = i5;
            wceVar.x();
            boolean z5 = (i12 & 896) == 256;
            Object objO2 = wceVar.o0();
            pk5 pk5Var3 = qk5.a;
            if (z5 || objO2 == pk5Var3) {
                objO2 = b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO2);
            }
            uhl uhlVar = (uhl) objO2;
            zyu zyuVarL = szr.L(wceVar);
            ka3 ka3Var3 = jy9.c;
            mok mokVarC = rj3.c(ka3Var3, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar, l7lVar2);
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
            o7l o7lVarD = phw.d(o41.I(o41.Z(l7lVar2)), 1.0f);
            mok mokVarC2 = rj3.c(ka3Var3, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD);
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
            o7l o7lVarR = ut3.R(szr.V(phw.d(l7lVar2, 1.0f), zyuVarL, 14), uq50.o0(yg8.I(wceVar, i6), 0, null, 6), 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarR);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF3, wa1Var4);
            zg2 zg2Var = dk2Var.a;
            boolean z6 = !dk2Var.b;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            zfx.b.getClass();
            ak2.a(zg2Var, z6, function3, ut3.H0(o7lVarE, y29.L, 0.0f, 2), wceVar, (i12 >> 12) & 896);
            boolean zH = wceVar.h(uhlVar);
            int i13 = i12 & 57344;
            boolean z7 = zH | (i13 == 16384);
            Object objO3 = wceVar.o0();
            if (z7) {
                pk5Var = pk5Var3;
            } else {
                pk5Var = pk5Var3;
                if (objO3 != pk5Var) {
                    function5 = function1;
                }
                i7 = i12 >> 3;
                pk5Var2 = pk5Var;
                i8 = i6;
                p9q.a(function0, xskVar, dk2Var, i8, function2, function3, (Function1) objO3, wceVar, (i7 & 57344) | (i12 & 1022) | (i7 & 458752));
                wceVar.w(true);
                fk3Var = fk3.a;
                if (z2) {
                    wceVar.F0(-2091312374);
                    boolean z8 = !xskVar.d;
                    ka3Var = ka3Var2;
                    l7lVar = l7lVar2;
                    o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
                    objO1 = wceVar.o0();
                    if (objO1 == pk5Var2) {
                        objO1 = new au1((byte) 7);
                        wceVar.R0(objO1);
                    }
                    tsi.h(z8, (Function0) objO1, o7lVarA, false, null, null, null, function4, wceVar, (29360128 & i7) | 24624, SyslogConstants.LOG_AUDIT);
                    z3 = false;
                    wceVar.w(false);
                } else {
                    ka3Var = ka3Var2;
                    l7lVar = l7lVar2;
                    z3 = false;
                    i8 = i8;
                    wceVar.F0(-2090953487);
                    wceVar.w(false);
                }
                x0Var = dk2Var.i;
                if (x0Var != null) {
                    bpyVar = (bpy) x0Var.c;
                } else {
                    bpyVar = null;
                }
                if (bpyVar == null) {
                    wceVar.F0(-2090897843);
                    wceVar.w(z3);
                } else {
                    wceVar.F0(-2090897842);
                    e3o e3oVar = e3o.u;
                    if (i13 == 16384) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO0 = wceVar.o0();
                    if (z4 || objO0 == pk5Var2) {
                        objO0 = new q0(function5, (byte) 22);
                        wceVar.R0(objO0);
                    }
                    e3oVar.f(bpyVar, (Function0) objO0, fk3Var.a(l7lVar, ka3Var), null, null, null, null, null, null, null, null, false, wceVar, 0, 0, 4088);
                    Unit unit = Unit.a;
                    wceVar.w(false);
                }
                wceVar.w(true);
                wceVar.w(true);
                if (z) {
                    wceVar.F0(-2063268278);
                    o7l o7lVarN = yg8.n(phw.d(l7lVar, 1.0f), x19.d.d(wceVar), bb20.k);
                    mok mokVarC3 = rj3.c(ka3Var3, false);
                    int iHashCode4 = Long.hashCode(wceVar.T);
                    q2q q2qVarP4 = wceVar.p();
                    o7l o7lVarF4 = e78.F(wceVar, o7lVarN);
                    wceVar.J0();
                    if (wceVar.S) {
                        wceVar.o(vuhVar);
                    } else {
                        wceVar.U0();
                    }
                    h7z.f(wceVar, mokVarC3, wa1Var);
                    h7z.f(wceVar, q2qVarP4, wa1Var2);
                    u.A(iHashCode4, wceVar, wa1Var3, wceVar, qa0Var);
                    h7z.f(wceVar, o7lVarF4, wa1Var4);
                    qri.c(fk3Var.a(l7lVar, jy9.g), wceVar, 0);
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-2062996315);
                    wceVar.w(false);
                }
                i4 = i8;
            }
            function5 = function1;
            objO3 = new ou(function5, uhlVar, (byte) 2);
            wceVar.R0(objO3);
            i7 = i12 >> 3;
            pk5Var2 = pk5Var;
            i8 = i6;
            p9q.a(function0, xskVar, dk2Var, i8, function2, function3, (Function1) objO3, wceVar, (i7 & 57344) | (i12 & 1022) | (i7 & 458752));
            wceVar.w(true);
            fk3Var = fk3.a;
            if (z2) {
                wceVar.F0(-2091312374);
                boolean z9 = !xskVar.d;
                ka3Var = ka3Var2;
                l7lVar = l7lVar2;
                o7l o7lVarA2 = fk3Var.a(l7lVar, ka3Var);
                objO1 = wceVar.o0();
                if (objO1 == pk5Var2) {
                    objO1 = new au1((byte) 7);
                    wceVar.R0(objO1);
                }
                tsi.h(z9, (Function0) objO1, o7lVarA2, false, null, null, null, function4, wceVar, (29360128 & i7) | 24624, SyslogConstants.LOG_AUDIT);
                z3 = false;
                wceVar.w(false);
            } else {
                ka3Var = ka3Var2;
                l7lVar = l7lVar2;
                z3 = false;
                i8 = i8;
                wceVar.F0(-2090953487);
                wceVar.w(false);
            }
            x0Var = dk2Var.i;
            if (x0Var != null) {
                bpyVar = (bpy) x0Var.c;
            } else {
                bpyVar = null;
            }
            if (bpyVar == null) {
                wceVar.F0(-2090897843);
                wceVar.w(z3);
            } else {
                wceVar.F0(-2090897842);
                e3o e3oVar2 = e3o.u;
                if (i13 == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO0 = wceVar.o0();
                if (z4) {
                    objO0 = new q0(function5, (byte) 22);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new q0(function5, (byte) 22);
                    wceVar.R0(objO0);
                }
                e3oVar2.f(bpyVar, (Function0) objO0, fk3Var.a(l7lVar, ka3Var), null, null, null, null, null, null, null, null, false, wceVar, 0, 0, 4088);
                Unit unit2 = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            wceVar.w(true);
            if (z) {
                wceVar.F0(-2063268278);
                o7l o7lVarN2 = yg8.n(phw.d(l7lVar, 1.0f), x19.d.d(wceVar), bb20.k);
                mok mokVarC4 = rj3.c(ka3Var3, false);
                int iHashCode5 = Long.hashCode(wceVar.T);
                q2q q2qVarP5 = wceVar.p();
                o7l o7lVarF5 = e78.F(wceVar, o7lVarN2);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVarC4, wa1Var);
                h7z.f(wceVar, q2qVarP5, wa1Var2);
                u.A(iHashCode5, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF5, wa1Var4);
                qri.c(fk3Var.a(l7lVar, jy9.g), wceVar, 0);
                wceVar.w(true);
                wceVar.w(false);
            } else {
                wceVar.F0(-2062996315);
                wceVar.w(false);
            }
            i4 = i8;
        } else {
            function5 = function1;
            wceVar.w0();
            i4 = i2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nl(function0, xskVar, dk2Var, z, function5, function2, function3, z2, function4, i4, i3);
        }
    }

    public static final void d(int i2, rk5 rk5Var, o7l o7lVar, List list) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1754988993);
        int i3 = (wceVar.h(list) ? 4 : 2) | i2 | 48;
        byte b2 = 0;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            fos.c(y29.m, null, szr.K(1971127645, wceVar, new d01(list, (byte) 3)), wceVar, 384, 2);
            rj3.a(a930.o(fk3.a.b(l7lVar)), wceVar, 0);
            wceVar.w(true);
            o7lVar = l7lVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fge(list, o7lVar, i2, b2);
        }
    }

    public static final void e(tfg tfgVar, tfg tfgVar2, ofy ofyVar, rk5 rk5Var, int i2) {
        int i3;
        uex uexVar;
        ofyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1924238178);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(tfgVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? wceVar.h(ofyVar) : wceVar.j(ofyVar) ? 256 : 128;
        }
        int i4 = i3;
        if (wceVar.t0(i4 & 1, (i4 & 147) != 146)) {
            float f2 = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics().density;
            boolean zE = wceVar.e(f2);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zE || objO0 == pk5Var) {
                objO0 = ghj.G(f2, true);
                wceVar.R0(objO0);
            }
            lf00 lf00Var = (lf00) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO1;
            boolean zH = wceVar.h(null);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new xje(str);
                Unit unit = Unit.a;
                wceVar.R0(objO2);
            }
            xje xjeVar = (xje) objO2;
            boolean z = (i4 & 14) == 4;
            Object objO3 = wceVar.o0();
            if (z || objO3 == pk5Var) {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(kf60.S((gf00) it.next()));
                }
                lje ljeVar = new lje(new hfj(arrayList));
                wceVar.R0(ljeVar);
                objO3 = ljeVar;
            }
            xjeVar.j((lje) objO3);
            kf00 kf00Var = lf00Var.a;
            uex uexVarR = wgj.R("trail_route_default_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_default, Float.valueOf(f2), null, null, null, wceVar, 0, SyslogConstants.LOG_CLOCK);
            uex uexVarR2 = wgj.R("trail_route_closed_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_closed, Float.valueOf(f2), null, null, null, wceVar, 0, SyslogConstants.LOG_CLOCK);
            uex uexVarR3 = wgj.R("trail_route_completed_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_completed, Float.valueOf(f2), null, null, null, wceVar, 0, SyslogConstants.LOG_CLOCK);
            uex uexVarR4 = wgj.R("trail_route_saved_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_saved, Float.valueOf(f2), null, null, null, wceVar, 0, SyslogConstants.LOG_CLOCK);
            uex uexVarR5 = wgj.R("trail_route_viewed_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_viewed, Float.valueOf(f2), null, null, null, wceVar, 0, SyslogConstants.LOG_CLOCK);
            Float fValueOf = Float.valueOf(f2);
            boolean zH2 = wceVar.h(uexVarR) | wceVar.h(uexVarR2) | wceVar.h(uexVarR3) | wceVar.h(uexVarR4) | wceVar.h(uexVarR5) | ((i4 & 896) == 256 || ((i4 & 512) != 0 && wceVar.j(ofyVar)));
            Object objO4 = wceVar.o0();
            if (zH2 || objO4 == pk5Var) {
                uexVar = uexVarR2;
                ry4 ry4Var = new ry4(uexVarR, uexVar, uexVarR3, uexVarR4, uexVarR5, ofyVar, null, (byte) 0);
                wceVar.R0(ry4Var);
                objO4 = ry4Var;
            } else {
                uexVar = uexVarR2;
            }
            f6j.c(lf00Var, fValueOf, (y3e) objO4, wceVar, 0);
            s2l s2lVar = s2l.t;
            String id = tsh.Collapsed.getId();
            x6d x6dVar = new x6d("trail_route_default_collapsed_image_id", com.alltrails.alltrails.R.drawable.map_pin_collapsed_default, s7g.CENTER, Boolean.TRUE, tfgVar2 == null ? mf00.e.a : tfgVar2, null, 448);
            boolean zH3 = wceVar.h(uexVar) | wceVar.h(uexVarR3) | wceVar.h(uexVarR4) | wceVar.h(uexVarR5) | wceVar.h(uexVarR);
            Object objO5 = wceVar.o0();
            if (zH3 || objO5 == pk5Var) {
                objO5 = new qy4(uexVar, uexVarR3, uexVarR4, uexVarR5, uexVarR, (byte) 0);
                wceVar.R0(objO5);
            }
            s2lVar.t(xjeVar, id, x6dVar, null, (Function1) objO5, wceVar, 0);
            wceVar = wceVar;
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) tfgVar, (Object) tfgVar2, (Object) ofyVar, i2, (byte) 15);
        }
    }

    public static final void f(s87 s87Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i2, int i3) {
        o7l o7lVar2;
        int i4;
        o7l o7lVar3;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-467192998);
        int i5 = (wceVar.h(s87Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i5 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= wceVar.j(function2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= wceVar.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= wceVar.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = i3 & 64;
        if (i6 != 0) {
            i4 = i5 | 1572864;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i4 = i5 | (wceVar.h(o7lVar2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        }
        if (wceVar.t0(i4 & 1, (599187 & i4) != 599186)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i6 != 0 ? l7lVar : o7lVar2;
            o7l o7lVarE = phw.e(o7lVar4, 1.0f);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new ys6((byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarE, false, (Function1) objO0);
            mok mokVarC = rj3.c(jy9.e, false);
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
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar, mokVarC, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            int i7 = i4;
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            wceVar.J0();
            o7l o7lVar5 = o7lVar4;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = new ys6((byte) 8);
                wceVar.R0(objO1);
            }
            hj30.b(s87Var.a, yhv.c(l7lVar, false, (Function1) objO1), riy.Size500, null, 2, wceVar, 24960, 8);
            apy apyVar = s87Var.b;
            wceVar.F0(333155777);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlf vlfVar = vlf.u;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new ys6((byte) 9);
                wceVar.R0(objO2);
            }
            vlfVar.I(apyVar, yhv.c(l7lVar, false, (Function1) objO2), null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1004);
            wceVar = wceVar;
            Unit unit = Unit.a;
            wceVar.w(false);
            wceVar.w(true);
            if (s87Var.d) {
                wceVar.F0(-20574601);
                t(s87Var.c, function0, function1, function2, function3, function4, null, wceVar, i7 & 524272);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(-20102750);
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar3 = o7lVar5;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new a97(s87Var, function0, function1, function2, function3, function4, o7lVar3, i2, i3, (byte) 0);
        }
    }

    public static final void g(o7l o7lVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1930464405);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            float f2 = y29.G;
            o7lVar2 = l7l.b;
            o7l o7lVarH0 = ut3.H0(o7lVar2, f2, 0.0f, 2);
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
            bx9 bx9Var = biw.a;
            jy9 jy9Var = jy9.G;
            zfx.b.getClass();
            jy9Var.F(phw.e(phw.g(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, y29.D, 7), 32.0f), 0.8f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.e(phw.g(ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, y29.E, 7), 32.0f), 0.6f), 0.0f, false, wceVar, 0, 6);
            jy9Var.F(phw.e(phw.g(o7lVar2, 8.0f), 0.5f), 0.0f, false, wceVar, 6, 6);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new mg(o7lVar2, i2, (byte) 18);
        }
    }

    public static final void h(se8 se8Var, rk5 rk5Var, int i2) {
        se8Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1707487922);
        int i3 = (wceVar.h(se8Var) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            boolean z = (i3 & 14) == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                vie vieVar = se8Var.c;
                Point pointR = tsi.R(vieVar);
                vie vieVar2 = se8Var.a;
                LineString lineStringFromLngLats = LineString.fromLngLats((List<Point>) iz4.j(pointR, tsi.R(vieVar2)));
                Point pointR2 = tsi.R(vieVar2);
                vie vieVar3 = se8Var.b;
                LineString lineStringFromLngLats2 = LineString.fromLngLats((List<Point>) iz4.j(pointR2, tsi.R(vieVar3)));
                Point pointR3 = tsi.R(vieVar3);
                vie vieVar4 = se8Var.d;
                List listJ = iz4.j(lineStringFromLngLats, lineStringFromLngLats2, LineString.fromLngLats((List<Point>) iz4.j(pointR3, tsi.R(vieVar4))), LineString.fromLngLats((List<Point>) iz4.j(tsi.R(vieVar4), tsi.R(vieVar))));
                ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(s7j.P((LineString) it.next()));
                }
                wceVar.R0(arrayList);
                objO0 = arrayList;
            }
            List list = (List) objO0;
            Object objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                objO1 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO1;
            boolean zH = wceVar.h(null);
            Object objO2 = wceVar.o0();
            if (zH || objO2 == pk5Var) {
                objO2 = new xje(str);
                Unit unit = Unit.a;
                wceVar.R0(objO2);
            }
            xje xjeVar = (xje) objO2;
            xjeVar.j(new lje(gfj.m0(list)));
            String id = fsh.BoundingBox.getId();
            wceVar.G0(986585308);
            wceVar.G0(-492369756);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var) {
                objO3 = new ybi();
                wceVar.R0(objO3);
            }
            wceVar.w(false);
            ybi ybiVar = (ybi) objO3;
            ybiVar.b(t9i.d);
            ybiVar.c(wbi.d);
            ((nqw) ybiVar.L).setValue(new rl9(1.0d));
            ((nqw) ybiVar.X).setValue(new rl9(8.0d));
            ((nqw) ybiVar.r).setValue(new s05(te8.a));
            Unit unit2 = Unit.a;
            yqk.l(xjeVar, id, ybiVar, wceVar, 8);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r07(se8Var, i2, (byte) 3);
        }
    }

    public static final void i(tfg tfgVar, rk5 rk5Var, int i2) {
        tfg tfgVar2;
        byte b2;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(330606824);
        int i3 = i2 | (wceVar.h(tfgVar) ? 4 : 2);
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            b2p b2pVarO0 = cn3.o0(2131231211, wceVar, 0);
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarG0 = ut3.G0(o7lVarD2, y29.H, f2);
            ka3 ka3Var = jy9.g;
            fk3 fk3Var = fk3.a;
            oo3.h(b2pVarO0, null, fk3Var.a(o7lVarG0, ka3Var), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            ia3 ia3Var = jy9.p;
            o7l o7lVarA = fk3Var.a(l7lVar, ka3Var);
            x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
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
            tfgVar2 = tfgVar;
            mbj.m(tfgVar2, null, wceVar, i3 & 14, 2);
            e78.d(wceVar, phw.n(l7lVar, f2));
            b2 = 6;
            tsi.B(6, 0, wceVar, phw.e(l7lVar, 1.0f));
            wceVar.w(true);
            wceVar.w(true);
        } else {
            tfgVar2 = tfgVar;
            b2 = 6;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar2, i2, b2);
        }
    }

    public static final void j(cpy cpyVar, List list, o7l o7lVar, e1i e1iVar, gh5 gh5Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        o7l o7lVar2;
        e1i e1iVarA;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-267317496);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(cpyVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? wceVar2.h(list) : wceVar2.j(list) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            o7lVar2 = o7lVar;
            i4 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                e1iVarA = e1iVar;
                int i5 = wceVar2.h(e1iVarA) ? 2048 : 1024;
                i4 |= i5;
            } else {
                e1iVarA = e1iVar;
            }
            i4 |= i5;
        } else {
            e1iVarA = e1iVar;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.j(gh5Var) ? 16384 : 8192;
        }
        boolean z = true;
        if (wceVar2.t0(i4 & 1, (i4 & 9363) != 9362)) {
            wceVar2.y0();
            if ((i2 & 1) != 0 && !wceVar2.R()) {
                wceVar2.w0();
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
            } else if ((i3 & 8) != 0) {
                e1iVarA = h1i.a(0, 0, wceVar2, 3);
                i4 &= -7169;
            }
            wceVar2.x();
            boolean z2 = ((i4 & 14) == 4) | ((57344 & i4) == 16384);
            if ((i4 & SyslogConstants.LOG_ALERT) != 32 && ((i4 & 64) == 0 || !wceVar2.j(list))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object objO0 = wceVar2.o0();
            if (z3 || objO0 == qk5.a) {
                objO0 = new gd8((Object) cpyVar, (Object) list, (Object) gh5Var, (byte) 17);
                wceVar2.R0(objO0);
            }
            wceVar = wceVar2;
            p45.d(o7lVar2, e1iVarA, null, null, null, null, false, null, (Function1) objO0, wceVar, (i4 >> 6) & 126, 508);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        e1i e1iVar2 = e1iVarA;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bi((byte) 10, i2, i3, (b4e) gh5Var, o7lVar, (Object) cpyVar, (Object) list, (Object) e1iVar2);
        }
    }

    public static final void k(int i2, rk5 rk5Var, tfg tfgVar, e1i e1iVar, o7l o7lVar) {
        e1i e1iVar2;
        gh5 gh5Var = cd2.h;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1896201885);
        int i3 = (wceVar.h(tfgVar) ? 4 : 2) | i2 | 48 | (wceVar.h(e1iVar) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7lVar = l7l.b;
            } else {
                wceVar.w0();
            }
            o7l o7lVar2 = o7lVar;
            wceVar.x();
            e1iVar2 = e1iVar;
            j(null, CollectionsKt.F0(3, tfgVar), o7lVar2, e1iVar2, gh5Var, wceVar, ((i3 << 3) & 7168) | 24966, 0);
            o7lVar = o7lVar2;
        } else {
            e1iVar2 = e1iVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dge(tfgVar, o7lVar, e1iVar2, i2);
        }
    }

    public static final void l(m1i m1iVar, cpy cpyVar, o7l o7lVar, e1i e1iVar, rk5 rk5Var, int i2) {
        o7l o7lVar2;
        gh5 gh5Var = cd2.i;
        m1iVar.getClass();
        cpyVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-704270954);
        int i3 = i2 | (wceVar.j(m1iVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | 384 | (wceVar.h(e1iVar) ? 2048 : 1024);
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar.y0();
            if ((i2 & 1) == 0 || wceVar.R()) {
                o7lVar = l7l.b;
            } else {
                wceVar.w0();
            }
            o7l o7lVar3 = o7lVar;
            wceVar.x();
            j(cpyVar, CollectionsKt.F0(3, m1iVar.d().e), o7lVar3, e1iVar, gh5Var, wceVar, ((i3 >> 3) & 14) | 384 | (i3 & 7168) | 24576, 0);
            o7lVar2 = o7lVar3;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) m1iVar, (Object) cpyVar, (Object) o7lVar2, (Object) e1iVar, i2, (byte) 23);
        }
    }

    public static final void m(o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-519440976);
        int i3 = i2 | 6;
        if (wceVar.t0(i3 & 1, (i3 & 3) != 2)) {
            o7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(o7lVar, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            rj3.a(yg8.n(o7lVarG, vz4.c(l09.d.d(wceVar), 0.4f), bb20.k), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i2, (byte) 7);
        }
    }

    public static final void n(int i2, rk5 rk5Var, o7l o7lVar, String str, Function0 function0, boolean z) {
        o7l o7lVar2;
        ufx ufxVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(26266991);
        int i3 = i2 | 6;
        if ((i2 & 48) == 0) {
            i3 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.j(function0) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(phw.g(androidx.compose.foundation.b.c(l7lVar, false, null, null, function0, 15), 96.0f), 1.0f);
            idu iduVarA = hdu.a(al6.f, jy9.m, wceVar, 54);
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
            vlf vlfVar = vlf.u;
            o7lVar2 = l7lVar;
            o7l o7lVarB = phd.b(0.7f, ut3.J0(l7lVar, 24.0f, 0.0f, 0.0f, 0.0f, 14), true);
            apy apyVar = new apy(str);
            uiy uiyVar = uiy.Size300;
            if (z) {
                mx8 mx8Var = zfx.a;
                ufxVar = l09.d;
            } else {
                mx8 mx8Var2 = zfx.a;
                ufxVar = e19.d;
            }
            vlfVar.I(apyVar, o7lVarB, null, ufxVar, uiyVar, 2, 2, null, null, null, wceVar, 1794048, 0, 900);
            w5x w5xVarB = ub1.b(z ? 45.0f : 0.0f, null, null, wceVar, 0, 30);
            wceVar = wceVar;
            o7l o7lVarN = phw.n(ut3.H0(o7lVar2, 24.0f, 0.0f, 2), 24.0f);
            boolean zH = wceVar.h(w5xVarB);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                objO0 = new u03(w5xVarB, (byte) 11);
                wceVar.R0(objO0);
            }
            oo3.h(cn3.o0(com.alltrails.alltrails.R.drawable.ic_denali_plus, wceVar, 0), null, ln1.Z(o7lVarN, (Function1) objO0), null, null, 0.0f, new ee3(l09.d.d(wceVar), 5), wceVar, 56, 56);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1(o7lVar2, z, str, function0, i2);
        }
    }

    public static final void o(i9f i9fVar, boolean z, long j2, Function0 function0, Function1 function1, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-238453898);
        int i3 = i2 | (wceVar2.h(i9fVar) ? 4 : 2) | (wceVar2.i(z) ? 32 : 16) | (wceVar2.g(j2) ? 256 : 128) | (wceVar2.j(function0) ? 2048 : 1024) | (wceVar2.j(function1) ? 16384 : 8192);
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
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
            m(null, wceVar2, 0);
            n(((i3 << 3) & 896) | (i3 & 7168), wceVar2, null, i9fVar.a, function0, z);
            wceVar = wceVar2;
            j740.b(y05.a, z, null, null, null, null, szr.K(-371773244, wceVar, new my9((Object) i9fVar, j2, (Object) function1, (byte) 2)), wceVar, 1572870 | (i3 & SyslogConstants.LOG_ALERT), 30);
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new w81(i9fVar, z, j2, function0, function1, i2);
        }
    }

    public static final void p(Integer num, String str, long j2, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        boolean z;
        boolean z2;
        Function1 function2 = function1;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1828184135);
        int i4 = i2 | (wceVar.h(num) ? 4 : 2) | (wceVar.h(str) ? 32 : 16) | (wceVar.g(j2) ? 256 : 128) | (wceVar.j(function2) ? 2048 : 1024) | (wceVar.h(o7lVar) ? 16384 : 8192);
        if (wceVar.t0(i4 & 1, (i4 & 9363) != 9362)) {
            o7l o7lVarE = phw.e(ut3.H0(o7lVar, 24.0f, 0.0f, 2), 1.0f);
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
            l7l l7lVar = l7l.b;
            if (num == null) {
                wceVar.F0(-273450805);
                wceVar.w(false);
                z = false;
                z2 = true;
                i3 = 2048;
            } else {
                wceVar.F0(-273450804);
                int iIntValue = num.intValue();
                mx8 mx8Var = zfx.a;
                long jD = e19.d.d(wceVar);
                o7l o7lVarN = yg8.n(phw.n(l7lVar, 100.0f), vz4.c(jD, 0.2f), pwt.a);
                mok mokVarC = rj3.c(jy9.c, false);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarN);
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
                i3 = 2048;
                z = false;
                z2 = true;
                oo3.h(cn3.o0(iIntValue, wceVar, 0), null, ut3.F0(l7lVar, 26.0f), null, ofj.g, 0.0f, new ee3(jD, 5), wceVar, 25016, 40);
                wceVar.w(true);
                e78.d(wceVar, phw.g(l7lVar, 32.0f));
                wceVar.w(false);
            }
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7);
            if ((i4 & 7168) == i3) {
                z = z2;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                function2 = function1;
                objO0 = new de(function2, (byte) 10);
                wceVar.R0(objO0);
            } else {
                function2 = function1;
            }
            Function2 function3 = (Function2) objO0;
            int i5 = i4 >> 3;
            eg4.k(str, j2, function3, o7lVarJ0, 0, 0, wceVar, (i5 & 14) | 3072 | (i5 & SyslogConstants.LOG_ALERT), 48);
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iic(num, str, j2, function2, o7lVar, i2);
        }
    }

    public static final void q(eqg eqgVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i2) {
        Object obj;
        l7l l7lVar;
        wce wceVar;
        String str;
        int i3;
        boolean z;
        char c2;
        l7l l7lVar2;
        Function1 function2 = function1;
        vlf vlfVar = vlf.u;
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-903451419);
        int i4 = i2 | (wceVar2.h(eqgVar) ? 4 : 2) | (wceVar2.j(function2) ? 32 : 16) | (wceVar2.h(o7lVar) ? 256 : 128);
        if (wceVar2.t0(i4 & 1, (i4 & 147) != 146)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarE, py8.d.d(wceVar2), bb20.k);
            zfx.b.getClass();
            o7l o7lVarH0 = ut3.H0(o7lVarN, y29.G, 0.0f, 2);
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
            String str2 = eqgVar.d;
            String str3 = eqgVar.a;
            String str4 = eqgVar.b;
            xa6 xa6Var = eqgVar.e;
            l7l l7lVar3 = l7l.b;
            if (str2 == null) {
                wceVar2.F0(-814679424);
                wceVar2.w(false);
                z = false;
                l7lVar = l7lVar3;
                wceVar = wceVar2;
                i3 = 6;
                c2 = 16;
                str = str3;
            } else {
                wceVar2.F0(-814679423);
                pcg pcgVar = new pcg((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b));
                pcgVar.c = str2;
                rcg rcgVarA = pcgVar.a();
                String strD0 = uq50.d0(wceVar2, com.alltrails.alltrails.R.string.photo_content_description);
                yh6 yh6Var = ofj.l;
                o7l o7lVarN2 = jq6.n(1.3333334f, phw.e(l7lVar3, 1.0f), false);
                if (str3 == null) {
                    obj = str4 == null ? xa6Var : str4;
                } else {
                    obj = str3;
                }
                o7l o7lVarI = hzg.i(yg8.Q(o7lVarN2, obj != null, new ti5((byte) 16), wceVar2, 6), pwt.b(y29.m));
                l7lVar = l7lVar3;
                wceVar = wceVar2;
                str = str3;
                i3 = 6;
                z = false;
                c2 = 16;
                p45.c(rcgVarA, strD0, o7lVarI, null, yh6Var, wceVar, 1572864, 4024);
                wceVar.w(false);
            }
            if (str == null) {
                wceVar.F0(-813912298);
                wceVar.w(z);
                wceVar2 = wceVar;
                l7lVar2 = l7lVar;
            } else {
                apy apyVarD = jg3.d(wceVar, -813912297, str);
                wce wceVar3 = wceVar;
                l7lVar2 = l7lVar;
                vlfVar.y(apyVarD, yg8.Q(l7lVar, (str4 == 0 ? xa6Var : str4) != null ? true : z, new ti5((byte) 17), wceVar, i3), null, null, riy.Size400, null, null, 0, 0, null, wceVar3, 24576, 0, 1004);
                wceVar2 = wceVar3;
                wceVar2.w(z);
            }
            if (str4 == 0) {
                wceVar2.F0(-813461496);
                wceVar2.w(z);
            } else {
                wceVar2.F0(-813461495);
                vlfVar.C(new apy(str4), tiy.Size200, yg8.Q(l7lVar2, xa6Var != 0 ? true : z, new ti5((byte) 18), wceVar2, 6), null, null, eqgVar.c == kiy.Primary ? l29.d : o29.d, 0, 0, null, wceVar2, 48, 0, 984);
                wceVar2.w(z);
            }
            if (xa6Var == 0) {
                wceVar2.F0(-812764523);
                wceVar2.w(z);
                function2 = function1;
            } else {
                String str5 = xa6Var.a;
                wceVar2.F0(-812764522);
                jy9 jy9Var = jy9.r;
                apy apyVar = new apy(str5);
                apy apyVar2 = new apy(str5);
                boolean zJ = wceVar2.j(xa6Var) | ((i4 & SyslogConstants.LOG_ALERT) == 32 ? true : z);
                Object objO0 = wceVar2.o0();
                if (zJ || objO0 == qk5.a) {
                    function2 = function1;
                    objO0 = new y2e((byte) 16, (Object) xa6Var, function2);
                    wceVar2.R0(objO0);
                } else {
                    function2 = function1;
                }
                wce wceVar4 = wceVar2;
                jy9Var.y(apyVar, apyVar2, (Function0) objO0, null, null, false, false, null, null, 0, 0, wceVar4, 0, 4088);
                wceVar2 = wceVar4;
                wceVar2.w(z);
            }
            wceVar2.w(true);
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zfc(eqgVar, function2, o7lVar, i2, (byte) 11);
        }
    }

    public static final void r(Uri uri, o7l o7lVar, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(131905073);
        byte b2 = 2;
        int i3 = (wceVar.j(uri) ? 4 : 2) | i2 | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f2, 0.0f, 2);
            ka3 ka3Var = jy9.g;
            mok mokVarC = rj3.c(ka3Var, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            pcg pcgVar = new pcg((Context) wceVar.n(AndroidCompositionLocals_androidKt.b));
            pcgVar.c = uri;
            pcgVar.b(true);
            p45.c(pcgVar.a(), null, hzg.i(fk3.a.a(l7l.b, ka3Var), pwt.b(f2)), null, ofj.j, wceVar, 1572912, 3512);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(uri, o7lVar, i2, b2);
        }
    }

    public static final void s(bpy bpyVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1259307629);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((i2 & 1572864) == 0) {
            i3 |= wceVar2.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        int i4 = i3 | 12582912;
        if (wceVar2.t0(i4 & 1, (4793491 & i4) != 4793490)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar2);
            ejs ejsVar = bb20.k;
            l7l l7lVar = l7l.b;
            int i5 = i4 >> 3;
            wceVar = wceVar2;
            k71.a(z, function0, yg8.n(l7lVar, jD, ejsVar), 0L, null, null, szr.K(-410725606, wceVar2, new dl4(function0, function1, function2, function3, function4, bpyVar)), wceVar, (i5 & 14) | 1572864 | (i5 & SyslogConstants.LOG_ALERT), 56);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new o14(bpyVar, z, function0, function1, function2, function3, function4, o7lVar2, i2);
        }
    }

    public static final void t(bpy bpyVar, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, o7l o7lVar, rk5 rk5Var, int i2) {
        int i3;
        Function0 function5;
        Function0 function6;
        Function0 function7;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(377941674);
        if ((i2 & 6) == 0) {
            i3 = (wceVar2.h(bpyVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function5 = function0;
            i3 |= wceVar2.j(function5) ? 32 : 16;
        } else {
            function5 = function0;
        }
        if ((i2 & 384) == 0) {
            function6 = function1;
            i3 |= wceVar2.j(function6) ? 256 : 128;
        } else {
            function6 = function1;
        }
        if ((i2 & 3072) == 0) {
            function7 = function2;
            i3 |= wceVar2.j(function7) ? 2048 : 1024;
        } else {
            function7 = function2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar2.j(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar2.j(function4) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i4 = i3 | 1572864;
        if (wceVar2.t0(i4 & 1, (599187 & i4) != 599186)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = b.d(Boolean.FALSE, vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar2, mokVarC, ik5.g);
            h7z.f(wceVar2, q2qVarP, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF, ik5.d);
            vlf vlfVar = vlf.j;
            a8g a8gVar = a8g.SMALL;
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            fx8 fx8Var = fx8.G;
            String strD0 = uq50.d0(wceVar2, com.alltrails.alltrails.R.string.overflow_menu_button_on_click_label);
            String strD1 = uq50.d0(wceVar2, com.alltrails.alltrails.R.string.overflow_menu_button_content_description);
            boolean z = (i4 & 458752) == 131072;
            Object objO1 = wceVar2.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new kw1(function4, uhlVar, (byte) 2);
                wceVar2.R0(objO1);
            }
            vlfVar.r(fx8Var, strD1, strD0, null, false, a8gVar, null, null, (Function0) objO1, wceVar2, 196608, 216);
            boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new k9(uhlVar, (byte) 26);
                wceVar2.R0(objO2);
            }
            int i5 = i4 << 6;
            s(bpyVar, zBooleanValue, (Function0) objO2, function5, function6, function7, function3, null, wceVar2, (i4 & 14) | 384 | (i5 & 7168) | (57344 & i5) | (i5 & 458752) | (i5 & 3670016));
            wceVar = wceVar2;
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) bpyVar, (Object) function0, (Object) function1, (Object) function2, (Object) function3, (Object) function4, (Object) o7lVar2, i2, (byte) 2);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void u(qs3 qs3Var, e86 e86Var, r5x r5xVar, String str, mq50 mq50Var) throws CLParsingException {
        byte b2;
        long j2;
        str.getClass();
        switch (str.hashCode()) {
            case -1448775240:
                b2 = str.equals("centerVertically") ? (byte) 0 : (byte) -1;
                break;
            case -1364013995:
                b2 = str.equals("center") ? (byte) 1 : (byte) -1;
                break;
            case -1349088399:
                b2 = str.equals("custom") ? (byte) 2 : (byte) -1;
                break;
            case -1249320806:
                b2 = str.equals("rotationX") ? (byte) 3 : (byte) -1;
                break;
            case -1249320805:
                b2 = str.equals("rotationY") ? (byte) 4 : (byte) -1;
                break;
            case -1249320804:
                b2 = str.equals("rotationZ") ? (byte) 5 : (byte) -1;
                break;
            case -1225497657:
                b2 = str.equals("translationX") ? (byte) 6 : (byte) -1;
                break;
            case -1225497656:
                b2 = str.equals("translationY") ? (byte) 7 : (byte) -1;
                break;
            case -1225497655:
                b2 = str.equals("translationZ") ? (byte) 8 : (byte) -1;
                break;
            case -1221029593:
                b2 = str.equals("height") ? (byte) 9 : (byte) -1;
                break;
            case -1068318794:
                b2 = str.equals("motion") ? (byte) 10 : (byte) -1;
                break;
            case -987906986:
                b2 = str.equals("pivotX") ? (byte) 11 : (byte) -1;
                break;
            case -987906985:
                b2 = str.equals("pivotY") ? (byte) 12 : (byte) -1;
                break;
            case -908189618:
                b2 = str.equals("scaleX") ? HttpConstants.CR : (byte) -1;
                break;
            case -908189617:
                b2 = str.equals("scaleY") ? (byte) 14 : (byte) -1;
                break;
            case -247669061:
                b2 = str.equals("hRtlBias") ? (byte) 15 : (byte) -1;
                break;
            case -61505906:
                b2 = str.equals("vWeight") ? (byte) 16 : (byte) -1;
                break;
            case 92909918:
                b2 = str.equals("alpha") ? (byte) 17 : (byte) -1;
                break;
            case 98116417:
                b2 = str.equals("hBias") ? (byte) 18 : (byte) -1;
                break;
            case 111045711:
                b2 = str.equals("vBias") ? (byte) 19 : (byte) -1;
                break;
            case 113126854:
                b2 = str.equals("width") ? (byte) 20 : (byte) -1;
                break;
            case 398344448:
                b2 = str.equals("hWeight") ? (byte) 21 : (byte) -1;
                break;
            case 1404070310:
                b2 = str.equals("centerHorizontally") ? (byte) 22 : (byte) -1;
                break;
            case 1941332754:
                b2 = str.equals("visibility") ? (byte) 23 : (byte) -1;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
                String strA = qs3Var.A(str);
                e86 e86VarB = strA.equals("parent") ? r5xVar.b(0) : r5xVar.b(strA);
                e86Var.p(e86VarB);
                e86Var.e(e86VarB);
                return;
            case 1:
                String strA2 = qs3Var.A(str);
                e86 e86VarB2 = strA2.equals("parent") ? r5xVar.b(0) : r5xVar.b(strA2);
                e86Var.o(e86VarB2);
                e86Var.i(e86VarB2);
                e86Var.p(e86VarB2);
                e86Var.e(e86VarB2);
                return;
            case 2:
                ms3 ms3VarY = qs3Var.y(str);
                qs3 qs3Var2 = ms3VarY instanceof qs3 ? (qs3) ms3VarY : null;
                if (qs3Var2 == null) {
                    return;
                }
                for (String str2 : qs3Var2.D()) {
                    ms3 ms3VarS = qs3Var2.s(str2);
                    if (ms3VarS instanceof os3) {
                        e86Var.j0.put(str2, Float.valueOf(ms3VarS.k()));
                    } else if (ms3VarS instanceof ss3) {
                        String strF = ms3VarS.f();
                        if (strF.startsWith("#")) {
                            String strSubstring = strF.substring(1);
                            if (strSubstring.length() == 6) {
                                strSubstring = "FF".concat(strSubstring);
                            }
                            j2 = Long.parseLong(strSubstring, 16);
                        } else {
                            j2 = -1;
                        }
                        if (j2 != -1) {
                            e86Var.i0.put(str2, Integer.valueOf((int) j2));
                        }
                    }
                }
                return;
            case 3:
                e86Var.z = mq50Var.i(qs3Var.s(str));
                return;
            case 4:
                e86Var.A = mq50Var.i(qs3Var.s(str));
                return;
            case 5:
                e86Var.B = mq50Var.i(qs3Var.s(str));
                return;
            case 6:
                e86Var.C = r5xVar.a.a(mq50Var.i(qs3Var.s(str)));
                return;
            case 7:
                e86Var.D = r5xVar.a.a(mq50Var.i(qs3Var.s(str)));
                return;
            case 8:
                e86Var.E = r5xVar.a.a(mq50Var.i(qs3Var.s(str)));
                return;
            case 9:
                e86Var.f0 = H(qs3Var, str, r5xVar, r5xVar.a);
                return;
            case 10:
                ms3 ms3VarS2 = qs3Var.s(str);
                if (ms3VarS2 instanceof qs3) {
                    qs3 qs3Var3 = (qs3) ms3VarS2;
                    y410 y410Var = new y410();
                    y410Var.a = new int[10];
                    y410Var.b = new int[10];
                    y410Var.c = 0;
                    y410Var.d = new int[10];
                    y410Var.e = new float[10];
                    y410Var.f = 0;
                    y410Var.g = new int[5];
                    y410Var.h = new String[5];
                    y410Var.i = 0;
                    for (String str3 : qs3Var3.D()) {
                        str3.getClass();
                        switch (str3) {
                            case "stagger":
                                y410Var.a(600, qs3Var3.u(str3));
                                continue;
                                break;
                            case "easing":
                                y410Var.c(603, qs3Var3.A(str3));
                                continue;
                                break;
                            case "quantize":
                                ms3 ms3VarS3 = qs3Var3.s(str3);
                                if (ms3VarS3 instanceof ks3) {
                                    ks3 ks3Var = (ks3) ms3VarS3;
                                    int size = ks3Var.f.size();
                                    if (size <= 0) {
                                        break;
                                    } else {
                                        y410Var.b(610, ks3Var.v(0));
                                        if (size <= 1) {
                                            break;
                                        } else {
                                            y410Var.c(611, ks3Var.z(1));
                                            if (size > 2) {
                                                y410Var.a(602, ks3Var.t(2));
                                            }
                                        }
                                    }
                                } else {
                                    ms3 ms3VarS4 = qs3Var3.s(str3);
                                    if (ms3VarS4 == null) {
                                        StringBuilder sbU = u.u("no int found for key <", str3, ">, found [");
                                        sbU.append(ms3VarS4.n());
                                        sbU.append("] : ");
                                        sbU.append(ms3VarS4);
                                        throw new CLParsingException(sbU.toString(), qs3Var3);
                                    }
                                    y410Var.b(610, ms3VarS4.l());
                                }
                                break;
                            case "pathArc":
                                String strA3 = qs3Var3.A(str3);
                                String[] strArr = {"none", "startVertical", "startHorizontal", "flip", "below", "above"};
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= 6) {
                                        i2 = -1;
                                    } else if (!strArr[i2].equals(strA3)) {
                                        i2++;
                                    }
                                }
                                if (i2 != -1) {
                                    y410Var.b(607, i2);
                                    break;
                                } else {
                                    System.err.println("0 pathArc = '" + strA3 + "'");
                                    break;
                                }
                                break;
                            case "relativeTo":
                                y410Var.c(605, qs3Var3.A(str3));
                                break;
                        }
                    }
                    e86Var.getClass();
                    return;
                }
                return;
            case 11:
                e86Var.x = mq50Var.i(qs3Var.s(str));
                return;
            case 12:
                e86Var.y = mq50Var.i(qs3Var.s(str));
                return;
            case 13:
                e86Var.G = mq50Var.i(qs3Var.s(str));
                return;
            case 14:
                e86Var.H = mq50Var.i(qs3Var.s(str));
                return;
            case 15:
                float fI = mq50Var.i(qs3Var.s(str));
                if (!r5xVar.b) {
                    fI = 1.0f - fI;
                }
                e86Var.h = fI;
                return;
            case 16:
                e86Var.g = mq50Var.i(qs3Var.s(str));
                return;
            case 17:
                e86Var.F = mq50Var.i(qs3Var.s(str));
                return;
            case 18:
                e86Var.h = mq50Var.i(qs3Var.s(str));
                return;
            case 19:
                e86Var.i = mq50Var.i(qs3Var.s(str));
                return;
            case 20:
                e86Var.e0 = H(qs3Var, str, r5xVar, r5xVar.a);
                return;
            case 21:
                e86Var.f = mq50Var.i(qs3Var.s(str));
                return;
            case 22:
                String strA4 = qs3Var.A(str);
                e86 e86VarB3 = strA4.equals("parent") ? r5xVar.b(0) : r5xVar.b(strA4);
                e86Var.o(e86VarB3);
                e86Var.i(e86VarB3);
                return;
            case 23:
                switch (qs3Var.A(str)) {
                    case "invisible":
                        e86Var.I = (byte) 4;
                        e86Var.F = 0.0f;
                        return;
                    case "gone":
                        e86Var.I = (byte) 8;
                        return;
                    case "visible":
                        e86Var.I = (byte) 0;
                        return;
                    default:
                        return;
                }
            default:
                G(qs3Var, e86Var, r5xVar, str, mq50Var);
                return;
        }
    }

    public static final void v(View view, ea4 ea4Var) {
        view.getClass();
        ea4Var.getClass();
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(ea4Var.a);
        view.setPadding(view.getResources().getDimensionPixelSize(ea4Var.c), view.getResources().getDimensionPixelSize(ea4Var.b), view.getResources().getDimensionPixelSize(ea4Var.d), dimensionPixelSize);
    }

    public static final v310 w(zmh zmhVar) {
        boolean z;
        od10 od10VarG0;
        zad zadVarY;
        vcw vcwVarZ = d0f.z(zmhVar);
        if (vcwVarZ == null && ((zadVarY = d0f.y(zmhVar)) == null || (vcwVarZ = d0f.J0(zadVarY)) == null)) {
            vcwVarZ = d0f.z(zmhVar);
            vcwVarZ.getClass();
        }
        t310 t310VarD0 = d0f.d0(d0f.a1(vcwVarZ));
        if (t310VarD0 != null) {
            return t310VarD0;
        }
        if (zmhVar instanceof vmh) {
            z = zkh.z((vmh) zmhVar);
        } else {
            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb.append(zmhVar);
            sb.append(", ");
            wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb));
            z = false;
        }
        if (z) {
            s210 s210Var = (s210) CollectionsKt.x0(d0f.V(zmhVar));
            s210Var.getClass();
            if (d0f.F0(s210Var)) {
                od10VarG0 = null;
            } else {
                if (!(s210Var instanceof c410)) {
                    StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb2.append(s210Var);
                    sb2.append(", ");
                    wg3.l(fbu.g(tos.a, s210Var.getClass(), sb2));
                    return null;
                }
                od10VarG0 = ((c410) s210Var).b().g0();
            }
            if (od10VarG0 != null) {
                return w(od10VarG0);
            }
        }
        return null;
    }

    public static p510 x(int i2, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return reh.j;
        }
        int i3 = i2 % 2;
        List listB0 = CollectionsKt.B0(list, new qeh(i3, (byte) 0));
        int size = listB0.size() / 2;
        int i4 = i2 + 1;
        return new teh(x(i4, listB0.subList(0, size)), (veh) listB0.get(size), i3, x(i4, listB0.subList(size + 1, listB0.size())));
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:82:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:84:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    public static final zmh y(zmh zmhVar, HashSet hashSet) {
        List parameters;
        vcw vcwVar;
        v310 v310VarW;
        zmh zmhVarQ;
        zmh zmhVarY;
        y210 y210VarF;
        w2l w2lVar = w2l.q;
        z210 z210VarU0 = w2lVar.u0(zmhVar);
        if (hashSet.add(z210VarU0)) {
            t310 t310VarD0 = d0f.d0(z210VarU0);
            byte b2 = 1;
            int i2 = 0;
            if (t310VarD0 == null) {
                if (d0f.t0(z210VarU0)) {
                    z210 z210VarU1 = w2lVar.u0(zmhVar);
                    z210VarU1.getClass();
                    if (z210VarU1 instanceof y210) {
                        parameters = ((y210) z210VarU1).getParameters();
                        parameters.getClass();
                    } else {
                        wg3.l(fbu.g(tos.a, z210VarU1.getClass(), jg3.h("ClassicTypeSystemContext couldn't handle: ", z210VarU1, ", ")));
                        parameters = null;
                    }
                    List listV = d0f.V(zmhVar);
                    ArrayList arrayList = new ArrayList(jz4.q(10, listV));
                    for (Object obj : listV) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            iz4.p();
                            throw null;
                        }
                        vmh vmhVarC0 = d0f.c0(w2lVar, (s210) obj);
                        if (vmhVarC0 == null) {
                            vmhVarC0 = d0f.a0((v310) parameters.get(i2));
                        }
                        arrayList.add(vmhVarC0);
                        i2 = i3;
                    }
                    List<v310> list = parameters;
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                    for (v310 v310Var : list) {
                        v310Var.getClass();
                        if (v310Var instanceof t310) {
                            y210VarF = ((t310) v310Var).f();
                            y210VarF.getClass();
                        } else {
                            StringBuilder sb = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb.append(v310Var);
                            sb.append(", ");
                            wg3.l(fbu.g(tos.a, v310Var.getClass(), sb));
                            y210VarF = null;
                        }
                        arrayList2.add(y210VarF);
                    }
                    Map mapL = sjk.l(CollectionsKt.U0(arrayList2, arrayList));
                    mapL.getClass();
                    ArrayList arrayList3 = new ArrayList(mapL.size());
                    for (Map.Entry entry : mapL.entrySet()) {
                        z210 z210Var = (z210) entry.getKey();
                        zmh zmhVar2 = (zmh) entry.getValue();
                        z210Var.getClass();
                        zmhVar2.getClass();
                        arrayList3.add(new Pair((y210) z210Var, new d410((vmh) zmhVar2)));
                    }
                    Map mapL2 = sjk.l(arrayList3);
                    if (mapL2 == null) {
                        m410.a(5);
                        throw null;
                    }
                    m410 m410Var = new m410(new s2x(mapL2, b2));
                    zmhVar.getClass();
                    if (zmhVar instanceof vmh) {
                        int i4 = lmg.a;
                        do4 do4VarC = ((vmh) zmhVar).c0().C();
                        x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
                        if (x9lVar != null) {
                            int i5 = y69.a;
                            zb20 zb20VarK0 = x9lVar.k0();
                            kmg kmgVar = zb20VarK0 instanceof kmg ? (kmg) zb20VarK0 : null;
                            vcwVar = kmgVar != null ? (vcw) kmgVar.b : null;
                        }
                        if (vcwVar == null) {
                            zmhVarQ = null;
                        } else {
                            v310VarW = w(vcwVar);
                            if (v310VarW == null) {
                                zmhVarQ = d0f.U0(m410Var, vcwVar);
                            } else {
                                zmhVarQ = Q(vcwVar, d0f.U0(m410Var, d0f.a0(v310VarW)));
                            }
                        }
                        if (zmhVarQ != null && (zmhVarY = y(zmhVarQ, hashSet)) != null) {
                            if (!d0f.A0(zmhVar)) {
                                return zmhVarY;
                            }
                            if (!d0f.A0(zmhVarY) && (!(zmhVarY instanceof xcw) || !d0f.B0((xcw) zmhVarY))) {
                                return w2lVar.a1(zmhVarY);
                            }
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb2.append(zmhVar);
                        sb2.append(", ");
                        wg3.l(fbu.g(tos.a, zmhVar.getClass(), sb2));
                    }
                    if (vcwVar == null) {
                        zmhVarQ = null;
                    } else {
                        v310VarW = w(vcwVar);
                        if (v310VarW == null) {
                            zmhVarQ = d0f.U0(m410Var, vcwVar);
                        } else {
                            zmhVarQ = Q(vcwVar, d0f.U0(m410Var, d0f.a0(v310VarW)));
                        }
                    }
                    if (zmhVarQ != null) {
                        if (!d0f.A0(zmhVar)) {
                            return zmhVarY;
                        }
                        if (!d0f.A0(zmhVarY)) {
                            return w2lVar.a1(zmhVarY);
                        }
                    }
                }
                return zmhVar;
            }
            zmh zmhVarA0 = d0f.a0(t310VarD0);
            zmh zmhVarY2 = y(zmhVarA0, hashSet);
            if (zmhVarY2 != null) {
                if (!d0f.t0(w2lVar.u0(zmhVarA0)) && (!(zmhVarA0 instanceof xcw) || !d0f.B0((xcw) zmhVarA0))) {
                    b2 = 0;
                }
                if ((zmhVarY2 instanceof xcw) && d0f.B0((xcw) zmhVarY2) && d0f.A0(zmhVar) && b2 != 0) {
                    return w2lVar.a1(zmhVarA0);
                }
                return (d0f.A0(zmhVarY2) || !d0f.x0(zmhVar)) ? zmhVarY2 : w2lVar.a1(zmhVarY2);
            }
        }
        return null;
    }

    public static final BoringLayout z(CharSequence charSequence, TextPaint textPaint, int i2, Layout.Alignment alignment, BoringLayout.Metrics metrics, boolean z, TextUtils.TruncateAt truncateAt, int i3) {
        return new BoringLayout(charSequence, textPaint, i2, alignment, 1.0f, 0.0f, metrics, z, truncateAt, i3);
    }
}
