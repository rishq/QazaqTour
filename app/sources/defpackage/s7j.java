package defpackage;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.gson.JsonObject;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Geometry;
import com.mapbox.geojson.LineString;
import com.mapbox.geojson.MultiLineString;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CoordinateBounds;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s7j {
    /* JADX WARN: Code duplicated, block: B:21:0x00d7  */
    public static ImageView A(ViewGroup viewGroup, View view, View view2) {
        int iIndexOfChild;
        ViewGroup viewGroup2;
        Matrix matrix = new Matrix();
        matrix.setTranslate(-view2.getScrollX(), -view2.getScrollY());
        vn20 vn20Var = tn20.a;
        vn20Var.c0(view, matrix);
        vn20Var.d0(viewGroup, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, view.getWidth(), view.getHeight());
        matrix.mapRect(rectF);
        int iRound = Math.round(rectF.left);
        int iRound2 = Math.round(rectF.top);
        int iRound3 = Math.round(rectF.right);
        int iRound4 = Math.round(rectF.bottom);
        ImageView imageView = new ImageView(view.getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        boolean z = viewGroup != null && viewGroup.isAttachedToWindow();
        Bitmap bitmapCreateBitmap = null;
        if (!zIsAttachedToWindow) {
            if (z) {
                viewGroup2 = (ViewGroup) view.getParent();
                iIndexOfChild = viewGroup2.indexOfChild(view);
                tj20.a(view, viewGroup);
            }
            if (bitmapCreateBitmap != null) {
                imageView.setImageBitmap(bitmapCreateBitmap);
            }
            imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, Pow2.MAX_POW2));
            imageView.layout(iRound, iRound2, iRound3, iRound4);
            return imageView;
        }
        iIndexOfChild = 0;
        viewGroup2 = null;
        int iRound5 = Math.round(rectF.width());
        int iRound6 = Math.round(rectF.height());
        if (iRound5 > 0 && iRound6 > 0) {
            float fMin = Math.min(1.0f, 1048576.0f / (iRound5 * iRound6));
            int iRound7 = Math.round(iRound5 * fMin);
            int iRound8 = Math.round(iRound6 * fMin);
            matrix.postTranslate(-rectF.left, -rectF.top);
            matrix.postScale(fMin, fMin);
            Picture picture = new Picture();
            Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
            canvasBeginRecording.concat(matrix);
            view.draw(canvasBeginRecording);
            picture.endRecording();
            bitmapCreateBitmap = Bitmap.createBitmap(picture);
        }
        if (!zIsAttachedToWindow) {
            viewGroup.getOverlay().remove(view);
            viewGroup2.addView(view, iIndexOfChild);
        }
        if (bitmapCreateBitmap != null) {
            imageView.setImageBitmap(bitmapCreateBitmap);
        }
        imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound3 - iRound, Pow2.MAX_POW2), View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, Pow2.MAX_POW2));
        imageView.layout(iRound, iRound2, iRound3, iRound4);
        return imageView;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:79:0x0150 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    public static final kz2 B(p3 p3Var, z5 z5Var, int i, x210 x210Var, boolean z) {
        ceh cehVarA;
        Boolean bool;
        kz2 kz2Var;
        z5 z5Var2 = z5Var;
        byte b = 2;
        boolean z2 = true;
        char c = 1;
        char c2 = 1;
        Object obj = null;
        if (!x2j.f0(x210Var) && p3Var.getArguments().isEmpty()) {
            return new kz2(obj, c2 == true ? 1 : 0, b);
        }
        peh pehVarS = p3Var.s();
        if (pehVarS == null && (pehVarS = p3Var.o()) == null) {
            return new kz2(obj, c == true ? 1 : 0, b);
        }
        c7h c7hVar = (c7h) z5Var2.invoke(Integer.valueOf(i));
        if (x2j.f0(x210Var) && (pehVarS instanceof ceh)) {
            agl aglVar = c7hVar.b;
            if (aglVar == agl.READ_ONLY && x210Var == x210.FLEXIBLE_LOWER && (pehVarS instanceof cgl)) {
                cehVarA = ((cgl) pehVarS).u();
            } else if (aglVar == agl.MUTABLE && x210Var == x210.FLEXIBLE_UPPER && !(pehVarS instanceof cgl)) {
                cehVarA = fp3.a((ceh) pehVarS);
            } else {
                cehVarA = null;
            }
        } else {
            cehVarA = null;
        }
        if (x2j.f0(x210Var)) {
            uen uenVar = c7hVar.a;
            int i2 = uenVar == null ? -1 : oos.a[uenVar.ordinal()];
            if (i2 == 1) {
                bool = Boolean.TRUE;
            } else if (i2 != 2) {
                bool = null;
            } else {
                bool = Boolean.FALSE;
            }
        } else {
            bool = null;
        }
        peh pehVar = cehVarA == null ? pehVarS : cehVarA;
        int i3 = i + 1;
        List<KTypeProjection> arguments = p3Var.getArguments();
        ArrayList arrayList = new ArrayList(jz4.q(10, arguments));
        for (KTypeProjection kTypeProjection : arguments) {
            mgh mghVar = KTypeProjection.c;
            mghVar.getClass();
            KTypeProjection kTypeProjection2 = KTypeProjection.d;
            if (!Intrinsics.f(kTypeProjection, kTypeProjection2)) {
                fgh fghVar = kTypeProjection.b;
                fghVar.getClass();
                kz2Var = C((p3) fghVar, z5Var2, i3);
            } else if (((c7h) z5Var2.invoke(Integer.valueOf(i3))).a == uen.FORCE_FLEXIBILITY) {
                fgh fghVar2 = kTypeProjection.b;
                fghVar2.getClass();
                p3 p3Var2 = (p3) fghVar2;
                p3 p3VarJ = p3Var2.J();
                p3 p3VarL = (p3VarJ == null ? p3Var : p3VarJ).L(false);
                p3 p3VarM = p3Var2.M();
                if (p3VarM == null) {
                    p3VarM = p3Var;
                }
                p3 p3VarL2 = p3VarM.L(z2);
                p3VarL.getClass();
                p3VarL2.getClass();
                if (!p3VarL.equals(p3VarL2)) {
                    p3VarL = new yad(p3VarL, p3VarL2, false, null);
                    z2 = true;
                }
                kz2Var = new kz2((Object) p3VarL, z2 ? 1 : 0, (byte) 2);
            } else {
                kz2Var = new kz2(obj, z2 ? 1 : 0, (byte) 2);
            }
            int i4 = kz2Var.c;
            p3 p3Var3 = (p3) kz2Var.d;
            i3 += i4;
            if (p3Var3 != null) {
                kTypeProjection2 = new KTypeProjection(p3Var3, kTypeProjection.a);
            } else if (cehVarA != null) {
                mghVar.getClass();
                if (!Intrinsics.f(kTypeProjection, kTypeProjection2)) {
                    kTypeProjection2 = new KTypeProjection(kTypeProjection.b, kTypeProjection.a);
                } else if (cehVarA != null) {
                    mghVar.getClass();
                } else {
                    kTypeProjection2 = null;
                }
            } else if (cehVarA != null) {
                mghVar.getClass();
            } else {
                kTypeProjection2 = null;
            }
            arrayList.add(kTypeProjection2);
            z5Var2 = z5Var;
            obj = null;
        }
        int i5 = i3 - i;
        if (cehVarA == null && bool == null) {
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (((KTypeProjection) it.next()) == null);
            }
            return new kz2((Object) null, i5, (byte) 2);
        }
        List arguments2 = p3Var.getArguments();
        Iterator it2 = arrayList.iterator();
        Iterator it3 = arguments2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(jz4.q(10, arrayList), jz4.q(10, arguments2)));
        while (it2.hasNext() && it3.hasNext()) {
            Object next = it2.next();
            KTypeProjection kTypeProjection3 = (KTypeProjection) it3.next();
            KTypeProjection kTypeProjection4 = (KTypeProjection) next;
            if (kTypeProjection4 != null) {
                kTypeProjection3 = kTypeProjection4;
            }
            arrayList2.add(kTypeProjection3);
        }
        return new kz2((Object) new kcw(pehVar, arrayList2, bool != null ? bool.booleanValue() : p3Var.f(), p3Var.n(), p3Var.d(), (p3Var.C() || c7hVar.c) ? z2 ? 1 : 0 : false, p3Var.E(), p3Var.I(), cehVarA instanceof cgl ? (cgl) cehVarA : null, null), i5, (byte) 2);
    }

    public static final kz2 C(p3 p3Var, z5 z5Var, int i) {
        p3 p3VarJ = p3Var.J();
        p3 p3VarM = p3Var.M();
        if (p3VarJ == null || p3VarM == null) {
            return B(p3Var, z5Var, i, x210.INFLEXIBLE, false);
        }
        kz2 kz2VarB = B(p3VarJ, z5Var, i, x210.FLEXIBLE_LOWER, p3Var.H());
        p3 p3Var2 = (p3) B(p3VarM, z5Var, i, x210.FLEXIBLE_UPPER, p3Var.H()).d;
        p3 p3Var3 = (p3) kz2VarB.d;
        p3 yadVar = null;
        if (p3Var3 != null || p3Var2 != null) {
            if (p3Var3 != null) {
                p3VarJ = p3Var3;
            }
            if (p3Var2 != null) {
                p3VarM = p3Var2;
            }
            yadVar = p3VarJ.equals(p3VarM) ? p3VarJ : new yad(p3VarJ, p3VarM, p3Var.H(), null);
        }
        return new kz2((Object) yadVar, kz2VarB.c, (byte) 2);
    }

    public static String D(yr3 yr3Var) {
        StringBuilder sb = new StringBuilder(yr3Var.size());
        for (int i = 0; i < yr3Var.size(); i++) {
            byte bD = yr3Var.d(i);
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

    public static final ol20 E(rk5 rk5Var) {
        return gr00.b((View) ((wce) rk5Var).n(AndroidCompositionLocals_androidKt.f));
    }

    public static final f7w F(iim iimVar) {
        if ((iimVar instanceof yhm) || (iimVar instanceof aim) || (iimVar instanceof cim) || (iimVar instanceof dim) || (iimVar instanceof fim) || (iimVar instanceof gim) || (iimVar instanceof him) || (iimVar instanceof vhm) || (iimVar instanceof eim)) {
            return f7w.MidExpanded;
        }
        if ((iimVar instanceof xhm) || (iimVar instanceof zhm) || (iimVar instanceof uhm) || (iimVar instanceof whm)) {
            return null;
        }
        k530.a();
        return null;
    }

    public static final nnx G(nnx nnxVar) {
        nnxVar.getClass();
        lnx lnxVar = lnx.INSTANCE;
        if (Intrinsics.f(nnxVar, lnxVar)) {
            return mnx.INSTANCE;
        }
        if (Intrinsics.f(nnxVar, mnx.INSTANCE)) {
            return lnxVar;
        }
        k530.a();
        return null;
    }

    public static final String H(long j, Context context) {
        context.getClass();
        ri1.a.getClass();
        return new oeg(ri1.a(context), d6e.j(j, "areas/", "/profile_photo"), new xdg(200, 250), tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p;
    }

    public static final String I(long j, Context context) {
        context.getClass();
        ri1.a.getClass();
        return new oeg(ri1.a(context), d6e.j(j, "areas/", "/static_map"), new ydg(200, 250), null, null, false, null, false, false, null, null, null, null, null, null, 65528).p;
    }

    public static final boolean J(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }

    public static ObjectAnimator K(Object obj, Property property, Path path) {
        return ObjectAnimator.ofObject(obj, (Property<Object, V>) property, (TypeConverter) null, path);
    }

    public static final void L(long j, Context context) {
        context.getClass();
        byte b = 8;
        pgj.L(context, H(j, context), new exq(b));
        pgj.L(context, I(j, context), new exq(b));
    }

    public static void M(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
    }

    public static final void N(Activity activity, gh5 gh5Var) {
        ViewGroup viewGroup;
        activity.getClass();
        if (activity instanceof ComponentActivity) {
            ComponentActivity componentActivity = (ComponentActivity) activity;
            if (componentActivity.isFinishing() || componentActivity.isDestroyed() || (viewGroup = (ViewGroup) activity.findViewById(R.id.content)) == null) {
                return;
            }
            ComposeView composeView = new ComposeView(activity, null, 6);
            composeView.setViewCompositionStrategy(w2l.v);
            composeView.setContent(new gh5(true, 809678566, new uvt(gh5Var, viewGroup, composeView, (byte) 0)));
            viewGroup.addView(composeView);
        }
    }

    public static final CoordinateBounds O(ej3 ej3Var) {
        ej3Var.getClass();
        ej3Var.getClass();
        Point pointFromLngLat = Point.fromLngLat(ej3Var.getTopLeftLongitude(), ej3Var.getBottomRightLatitude());
        pointFromLngLat.getClass();
        Point pointFromLngLat2 = Point.fromLngLat(ej3Var.getBottomRightLongitude(), ej3Var.getTopLeftLatitude());
        pointFromLngLat2.getClass();
        return new CoordinateBounds(pointFromLngLat, pointFromLngLat2);
    }

    public static final Feature P(Geometry geometry) {
        geometry.getClass();
        Feature featureFromGeometry = Feature.fromGeometry(geometry, (JsonObject) null, UUID.randomUUID().toString());
        featureFromGeometry.getClass();
        return featureFromGeometry;
    }

    public static final LineString Q(List list) {
        list.getClass();
        if (list.size() < 2) {
            return null;
        }
        return LineString.fromLngLats((List<Point>) list);
    }

    public static final cm0 R(b9m b9mVar) {
        b9mVar.getClass();
        switch (ucz.a[b9mVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return cm0.Unknown;
            case 4:
                return cm0.NavigatorScreen;
            case 5:
                return cm0.WatchApp;
            case 6:
                return cm0.WatchComplication;
            case 7:
                return cm0.WatchTile;
            case 8:
                return cm0.AutoPause;
            default:
                k530.a();
                return null;
        }
    }

    public static final MultiLineString S(b40 b40Var) {
        List<xwt> routes = b40Var.getRoutes();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = routes.iterator();
        while (it.hasNext()) {
            List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
            lineSegments.getClass();
            List<bci> list = lineSegments;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                vtq polyline = ((bci) it2.next()).getPolyline();
                arrayList2.add(polyline != null ? iuq.decodeToLineString(polyline) : null);
            }
            oz4.w(arrayList, arrayList2);
        }
        return MultiLineString.fromLineStrings(CollectionsKt.S(arrayList));
    }

    public static final MultiLineString T(b40 b40Var) {
        List<abz> tracks = b40Var.getTracks();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tracks.iterator();
        while (it.hasNext()) {
            List<lci> lineTimedSegments = ((abz) it.next()).getLineTimedSegments();
            lineTimedSegments.getClass();
            List<lci> list = lineTimedSegments;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                vtq polyline = ((lci) it2.next()).getPolyline();
                arrayList2.add(polyline != null ? iuq.decodeToLineString(polyline) : null);
            }
            oz4.w(arrayList, arrayList2);
        }
        return MultiLineString.fromLineStrings(CollectionsKt.S(arrayList));
    }

    public static final void U(ek20 ek20Var, l8i l8iVar) {
        ek20Var.getClass();
        l8iVar.getClass();
        ek20Var.s(l8iVar);
    }

    public static String V(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        String str = null;
        boolean z = false;
        while (it.hasNext()) {
            String str2 = ((vw30) it.next()).a.g.m;
            if (x540.j(str2)) {
                return "video/mp4";
            }
            if (x540.h(str2)) {
                z = true;
            } else if (x540.i(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    public static final void a(Function2 function2, uhl uhlVar, String str, rk5 rk5Var, int i) {
        function2.getClass();
        uhlVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-176030388);
        if ((((wceVar.h(function2) ? 4 : 2) | i | (wceVar.h(uhlVar) ? 32 : 16)) & 731) == 146 && wceVar.W()) {
            wceVar.w0();
        } else {
            mwf mwfVar = (mwf) uhlVar.getValue();
            if (mwfVar.a()) {
                function2.invoke(str, mwfVar.getValue());
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new puh(function2, uhlVar, str, i, (byte) 1);
    }

    public static final void b(nth nthVar, uhl uhlVar, String str, rk5 rk5Var, int i) {
        int i2;
        nthVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-297427953);
        if ((i & 14) == 0) {
            i2 = (wceVar.h(nthVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & SyslogConstants.LOG_ALERT) == 0) {
            i2 |= wceVar.h(uhlVar) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= wceVar.h(str) ? 256 : 128;
        }
        if ((i2 & 731) == 146 && wceVar.W()) {
            wceVar.w0();
        } else {
            peg pegVar = (peg) ((nqw) uhlVar).getValue();
            pegVar.getClass();
            if (pegVar != peg.c) {
                uex uexVar = pegVar.b;
                if (uexVar != null) {
                    nthVar.h(new d81(uexVar, nthVar, (byte) 8));
                }
                nthVar.m(str, pegVar.a);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE == null) {
            return;
        }
        f6sVarE.d = new lj9(nthVar, uhlVar, str, i, (byte) 4);
    }

    public static final void c(x0 x0Var, rk5 rk5Var, int i) {
        cpy cpyVarH;
        x0Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1002852138);
        byte b = 4;
        int i2 = (wceVar.j(x0Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (x0Var instanceof fx) {
                wceVar.F0(-1668225670);
                wceVar.w(false);
                cpyVarH = ((fx) x0Var).d;
            } else if (x0Var instanceof gx) {
                wceVar.F0(-1668224095);
                gx gxVar = (gx) x0Var;
                int i3 = gxVar.e;
                int i4 = (int) gxVar.d;
                cpyVarH = dpy.h(uq50.V(i3, i4, new Object[]{Integer.valueOf(i4)}, wceVar));
                wceVar.w(false);
            } else {
                if (!(x0Var instanceof hx)) {
                    throw yjx.p(wceVar, -1668227303, false);
                }
                wceVar.F0(-1668215994);
                hx hxVar = (hx) x0Var;
                int i5 = hxVar.f;
                int i6 = (int) hxVar.e;
                cpyVarH = dpy.h(uq50.V(i5, i6, new Object[]{Integer.valueOf(i6), Integer.valueOf((int) hxVar.d)}, wceVar));
                wceVar.w(false);
            }
            j9v.a.b(cpyVarH, null, (x8g) x0Var.c, wceVar, 0);
            e78.d(wceVar, phw.g(l7l.b, y29.G));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(x0Var, i, b);
        }
    }

    public static final void d(oa3 oa3Var, rk5 rk5Var, int i) {
        vlf vlfVar = vlf.u;
        oa3Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1498408844);
        int i2 = i | (wceVar.h(oa3Var) ? 4 : 2);
        if (!wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            wceVar.w0();
        } else if (oa3Var.c) {
            wceVar.F0(-1379461988);
            cpy cpyVar = oa3Var.a;
            viy viyVar = viy.Size100;
            mx8 mx8Var = zfx.a;
            vlfVar.J(cpyVar, null, null, d29.d, viyVar, 0, 0, null, Boolean.TRUE, null, wceVar, 100687872, 742);
            wceVar.w(false);
        } else {
            wceVar.F0(-1379172479);
            cpy cpyVar2 = oa3Var.a;
            uiy uiyVar = uiy.Size100;
            mx8 mx8Var2 = zfx.a;
            vlfVar.I(cpyVar2, null, null, r29.d, uiyVar, 0, 0, null, Boolean.TRUE, null, wceVar, 100687872, 0, 742);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(oa3Var, i, (byte) 3);
        }
    }

    public static final void e(xdq xdqVar, boolean z, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        l7l l7lVar;
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-2036014368);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar2.h(xdqVar) : wceVar2.j(xdqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function1) ? 256 : 128;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            float f = y29.G;
            l7l l7lVar2 = l7l.b;
            e78.d(wceVar2, phw.g(l7lVar2, f));
            jy9 jy9Var = jy9.r;
            o7l o7lVarE = phw.e(l7lVar2, 1.0f);
            xp3 xp3Var = xp3.MEDIUM;
            bpy bpyVar = xdqVar.a;
            bpy bpyVar2 = xdqVar.b;
            int i3 = i2 & 896;
            boolean z2 = i3 == 256;
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (z2 || objO0 == pk5Var) {
                objO0 = new hxn(function1, (byte) 22);
                wceVar2.R0(objO0);
            }
            int i4 = ((i2 << 15) & 3670016) | 27648;
            jy9Var.E(bpyVar, bpyVar2, (Function0) objO0, o7lVarE, xp3Var, false, z, null, null, 0, 0, wceVar2, i4, 4000);
            wceVar = wceVar2;
            bpy bpyVar3 = xdqVar.c;
            if (bpyVar3 == null) {
                wceVar.F0(-1375330989);
                wceVar.w(false);
                l7lVar = l7lVar2;
            } else {
                wceVar.F0(-1375330988);
                o7l o7lVarE2 = jwo.e(l7lVar2, y29.C, wceVar, l7lVar2, 1.0f);
                bpy bpyVar4 = xdqVar.d;
                boolean z3 = i3 == 256;
                Object objO1 = wceVar.o0();
                if (z3 || objO1 == pk5Var) {
                    objO1 = new hxn(function1, (byte) 23);
                    wceVar.R0(objO1);
                }
                Function0 function0 = (Function0) objO1;
                l7lVar = l7lVar2;
                jy9Var.y(bpyVar3, bpyVar4, function0, o7lVarE2, xp3Var, false, z, null, null, 0, 0, wceVar, i4, 4000);
                wceVar = wceVar;
                wceVar.w(false);
            }
            bpy bpyVar5 = xdqVar.e;
            if (bpyVar5 == null) {
                wceVar.F0(-1374855046);
                wceVar.w(false);
            } else {
                jwo.q(wceVar, -1374855045, l7lVar, f, wceVar);
                wce wceVar3 = wceVar;
                vlf.u.J(bpyVar5, phw.e(l7lVar, 1.0f), new uhy(3), null, viy.Size100, 0, 0, null, null, null, wceVar3, 24624, 1000);
                wceVar = wceVar3;
                wceVar.w(false);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) xdqVar, z, (Object) function1, i, (byte) 6);
        }
    }

    public static final void f(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-705881476);
        if (wceVar.t0(i & 1, i != 0)) {
            o7l o7lVarG = phw.g(phw.e(l7l.b, 1.0f), 1.0f);
            mx8 mx8Var = zfx.a;
            e78.d(wceVar, yg8.n(o7lVarG, hz8.d.d(wceVar), bb20.k));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wwp(i, (byte) 10);
        }
    }

    public static final void g(vgc vgcVar, rk5 rk5Var, int i) {
        vgc vgcVar2 = vgcVar;
        vgcVar2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(490706926);
        char c = 2;
        int i2 = (wceVar.j(vgcVar2) ? 4 : 2) | i;
        boolean z = false;
        boolean z2 = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            wceVar.F0(2112685856);
            Iterator it = vgcVar2.a.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                idu iduVarA = hdu.a(al6.b, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                ofj ofjVar = ofj.p;
                o7l o7lVarJ0 = ut3.J0(l7lVar, 0.0f, 0.0f, y29.A, 0.0f, 11);
                l7l l7lVar2 = l7lVar;
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new v3q((byte) 8);
                    wceVar.R0(objO0);
                }
                o7l o7lVarC = yhv.c(o7lVarJ0, z, (Function1) objO0);
                m8g m8gVar = m8g.Small;
                mx8 mx8Var = mx8.a;
                ofjVar.o(ax8.B, null, o7lVarC, m8gVar, vgcVar2.b, wceVar, 3120, 0);
                boolean z3 = z2;
                vlf.u.I(new bpy(iIntValue), null, null, null, uiy.Size150, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar.w(z3);
                c = 2;
                z = false;
                z2 = z3;
                l7lVar = l7lVar2;
                vgcVar2 = vgcVar;
            }
            wceVar.w(z);
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(vgcVar, i, (byte) 2);
        }
    }

    public static final void h(final dol dolVar, final ky1 ky1Var, final cph cphVar, final hph hphVar, final aqu aquVar, final emn emnVar, final htn htnVar, final wpn wpnVar, final jrn jrnVar, final h44 h44Var, final Function0 function0, final Function1 function1, final ywn ywnVar, final int i, rk5 rk5Var, int i2) {
        wce wceVar;
        wce wceVar2;
        dolVar.getClass();
        ky1Var.getClass();
        aquVar.getClass();
        emnVar.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-2054015653);
        int i3 = (wceVar3.j(dolVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= wceVar3.j(ky1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar3.h(cphVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? wceVar3.h(hphVar) : wceVar3.j(hphVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar3.j(aquVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar3.j(emnVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            i3 |= wceVar3.j(htnVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= wceVar3.j(wpnVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= wceVar3.j(jrnVar) ? 67108864 : 33554432;
        }
        int i4 = i3 | (wceVar3.j(h44Var) ? 536870912 : 268435456);
        int i5 = (wceVar3.j(function0) ? (char) 4 : (char) 2) | (wceVar3.j(function1) ? ' ' : (char) 16) | (wceVar3.j(ywnVar) ? (char) 256 : (char) 128) | (wceVar3.f(i) ? (char) 2048 : (char) 1024);
        boolean z = true;
        if (wceVar3.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            odo odoVar = odo.INSTANCE;
            boolean zJ = ((458752 & i4) == 131072 || wceVar3.j(emnVar)) | ((i5 & SyslogConstants.LOG_ALERT) == 32) | ((i5 & 14) == 4) | wceVar3.j(ywnVar) | ((3670016 & i4) == 1048576 || wceVar3.j(htnVar)) | ((29360128 & i4) == 8388608 || wceVar3.j(wpnVar)) | ((234881024 & i4) == 67108864 || wceVar3.j(jrnVar)) | ((1879048192 & i4) == 536870912 || wceVar3.j(h44Var)) | ((i5 & 7168) == 2048) | ((i4 & SyslogConstants.LOG_ALERT) == 32 || wceVar3.j(ky1Var)) | ((i4 & 896) == 256) | wceVar3.j(dolVar) | wceVar3.j(aquVar);
            if ((i4 & 7168) != 2048 && ((i4 & 4096) == 0 || !wceVar3.j(hphVar))) {
                z = false;
            }
            boolean z2 = zJ | z;
            Object objO0 = wceVar3.o0();
            if (z2 || objO0 == qk5.a) {
                wceVar2 = wceVar3;
                Function1 function2 = new Function1() { // from class: ydo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        vnl vnlVar = (vnl) obj;
                        vnlVar.getClass();
                        final Function1 function3 = function1;
                        final Function0 function4 = function0;
                        final ywn ywnVar2 = ywnVar;
                        final emn emnVar2 = emnVar;
                        final htn htnVar2 = htnVar;
                        final wpn wpnVar2 = wpnVar;
                        final jrn jrnVar2 = jrnVar;
                        final h44 h44Var2 = h44Var;
                        final int i6 = i;
                        gh5 gh5Var = new gh5(true, 586428474, new a4e() { // from class: aeo
                            @Override // defpackage.a4e
                            public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                                enl enlVar;
                                rk5 rk5Var2 = (rk5) obj4;
                                ((Integer) obj5).getClass();
                                ((ic1) obj2).getClass();
                                ((nml) obj3).getClass();
                                dol dolVarP = ghj.P(new vwl[0], rk5Var2);
                                uhl uhlVarC = chj.C(dolVarP, rk5Var2);
                                nml nmlVar = (nml) uhlVarC.getValue();
                                Continuation continuation = null;
                                String str = (nmlVar == null || (enlVar = nmlVar.c) == null) ? null : (String) enlVar.c.e;
                                wce wceVar4 = (wce) rk5Var2;
                                boolean zH = wceVar4.h(uhlVarC);
                                Function1 function5 = function3;
                                boolean zH2 = zH | wceVar4.h(function5);
                                Object objO1 = wceVar4.o0();
                                byte b = 1;
                                pk5 pk5Var = qk5.a;
                                if (zH2 || objO1 == pk5Var) {
                                    objO1 = new tf8(b, uhlVarC, continuation, function5);
                                    wceVar4.R0(objO1);
                                }
                                isg.k(wceVar4, str, (Function2) objO1);
                                Function0 function6 = function4;
                                boolean zH3 = wceVar4.h(function6);
                                Object objO2 = wceVar4.o0();
                                if (zH3 || objO2 == pk5Var) {
                                    objO2 = new k6k(function6, (byte) 26);
                                    wceVar4.R0(objO2);
                                }
                                yg8.b(0, 1, wceVar4, (Function0) objO2, false);
                                boolean zJ2 = wceVar4.j(dolVarP) | wceVar4.h(function6);
                                Object objO3 = wceVar4.o0();
                                if (zJ2 || objO3 == pk5Var) {
                                    objO3 = new zdo(dolVarP, function6, (byte) 0);
                                    wceVar4.R0(objO3);
                                }
                                Function0 function7 = (Function0) objO3;
                                Object objO4 = wceVar4.o0();
                                if (objO4 == pk5Var) {
                                    objO4 = new ixn((byte) 14);
                                    wceVar4.R0(objO4);
                                }
                                Function1 function8 = (Function1) objO4;
                                Object objO5 = wceVar4.o0();
                                if (objO5 == pk5Var) {
                                    objO5 = new ixn((byte) 15);
                                    wceVar4.R0(objO5);
                                }
                                Function1 function9 = (Function1) objO5;
                                Object objO6 = wceVar4.o0();
                                if (objO6 == pk5Var) {
                                    objO6 = new ixn((byte) 16);
                                    wceVar4.R0(objO6);
                                }
                                Function1 function10 = (Function1) objO6;
                                Object objO7 = wceVar4.o0();
                                if (objO7 == pk5Var) {
                                    objO7 = new ixn((byte) 17);
                                    wceVar4.R0(objO7);
                                }
                                Function1 function11 = (Function1) objO7;
                                int i7 = wpn.y;
                                oxn.a(dolVarP, ywnVar2, emnVar2, htnVar2, wpnVar2, jrnVar2, false, h44Var2, function7, function8, function9, function10, function11, function6, i6, wceVar4, 823955968, 438, 0);
                                return Unit.a;
                            }
                        });
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        y9a y9aVar = y9a.b;
                        uos uosVar = tos.a;
                        uq50.s(vnlVar, uosVar.b(odo.class), aaaVar, y9aVar, null, null, null, null, gh5Var);
                        ky1 ky1Var2 = ky1Var;
                        cph cphVar2 = cphVar;
                        dol dolVar2 = dolVar;
                        uq50.s(vnlVar, uosVar.b(ndo.class), aaaVar, y9aVar, null, null, null, null, new gh5(true, 789633315, new xl(function3, function4, h44Var2, ky1Var2, cphVar2, dolVar2, i6)));
                        byte b = 9;
                        tj2 tj2Var = new tj2(dolVar2, b);
                        sxn sxnVar = new sxn(1, hphVar, hph.class, "handlePoiUiEffects", "handlePoiUiEffects(Lcom/alltrails/shared/poi/ui/page/PoiPageViewModel$PoiPageUiEffect;)V", 0, (byte) 8);
                        aqu aquVar2 = aquVar;
                        aquVar2.getClass();
                        function3.getClass();
                        lml lmlVar = new lml();
                        lmlVar.d = yol.f;
                        Unit unit = Unit.a;
                        uq50.t(vnlVar, "ar-finder-poi-details-screen?key_poi_id={key_poi_id}", a.c(new jkl("key_poi_id", lmlVar.a())), new wd1((byte) 18), new wd1((byte) 19), null, null, new gh5(true, -1380806451, new fv1((Object) function3, (Object) sxnVar, (Object) aquVar2, (Object) tj2Var, (byte) 0)), 228);
                        tj2 tj2Var2 = new tj2(dolVar2, (byte) 10);
                        lml lmlVar2 = new lml();
                        lmlVar2.d = yol.o;
                        uq50.t(vnlVar, "landmark-lens-share-screen/{uri-key}", a.c(new jkl("uri-key", lmlVar2.a())), null, null, null, null, new gh5(true, -494707338, new nb(function3, (Object) aquVar2, (b4e) tj2Var2, b)), 252);
                        return Unit.a;
                    }
                };
                wceVar2.R0(function2);
                objO0 = function2;
            } else {
                wceVar2 = wceVar3;
            }
            wceVar = wceVar2;
            p45.h(dolVar, odoVar, null, null, null, null, null, null, null, (Function1) objO0, wceVar, (i4 & 14) | 48, 2044);
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new utb(dolVar, ky1Var, cphVar, hphVar, aquVar, emnVar, htnVar, wpnVar, jrnVar, h44Var, function0, function1, ywnVar, i, i2, (byte) 1);
        }
    }

    public static final void i(String str, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1146005461);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(com.alltrails.alltrails.R.string.permit_information_book);
            bpy bpyVar2 = new bpy(com.alltrails.alltrails.R.string.permit_information_book_content_description);
            xp3 xp3Var = xp3.SMALL;
            boolean z = ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new o49((byte) 3, str, function1);
                wceVar.R0(objO0);
            }
            l7l l7lVar = l7l.b;
            jy9Var.y(bpyVar, bpyVar2, (Function0) objO0, l7lVar, xp3Var, false, false, null, null, 0, 0, wceVar, 27648, 4064);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ny9(str, function1, o7lVar2, i, (byte) 1);
        }
    }

    public static final void j(ayp aypVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-158358282);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(aypVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            z7j.g(szr.K(1050141437, wceVar, new clo(aypVar, function1, (byte) 9)), wceVar, ((i3 >> 6) & 14) | 48);
            o7lVar = l7l.b;
        } else {
            wceVar.w0();
        }
        o7l o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((Object) aypVar, (Object) function1, (Object) o7lVar2, i, (byte) 12);
        }
    }

    public static final void k(ayp aypVar, Function1 function1, p0q p0qVar, Function0 function0, Function1 function2, Function2 function3, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        p0q p0qVar2;
        Function0 function4;
        Function1 function5;
        Function2 function6;
        function1.getClass();
        p0qVar.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1351483980);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(aypVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            p0qVar2 = p0qVar;
            i2 |= wceVar.h(p0qVar2) ? 256 : 128;
        } else {
            p0qVar2 = p0qVar;
        }
        if ((i & 3072) == 0) {
            function4 = function0;
            i2 |= wceVar.j(function4) ? 2048 : 1024;
        } else {
            function4 = function0;
        }
        if ((i & 24576) == 0) {
            function5 = function2;
            i2 |= wceVar.j(function5) ? 16384 : 8192;
        } else {
            function5 = function2;
        }
        if ((196608 & i) == 0) {
            function6 = function3;
            i2 |= wceVar.j(function6) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            function6 = function3;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            int i3 = i2;
            vlf.u.y(new bpy(com.alltrails.alltrails.R.string.permit_information_booking), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            wceVar = wceVar;
            if (aypVar == null) {
                wceVar.F0(-798380174);
            } else {
                wceVar.F0(-798380173);
                j(aypVar, function1, null, wceVar, i3 & SyslogConstants.LOG_ALERT);
            }
            wceVar.w(false);
            zfj.k(p0qVar2, function4, function5, function6, null, wceVar, (i3 >> 6) & 8190);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) aypVar, (Object) function1, (Object) p0qVar, (Object) function0, (Object) function2, (Object) function3, (Object) o7lVar, i, (byte) 9);
        }
    }

    public static final void l(ayp aypVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(332014579);
        int i2 = (wceVar.h(aypVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            zfx.b.getClass();
            idu iduVarA = hdu.a(new j42(y29.B, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7l l7lVar = l7l.b;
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
            rj3.a(yg8.n(phw.n(l7lVar, y29.C), wz8.d.d(wceVar), pwt.a), wceVar, 0);
            vlf vlfVar = vlf.u;
            uvh uvhVar = new uvh(1.0f, true);
            String str = aypVar.a.format(c8j.c0(wceVar).a);
            vlfVar.J(yjx.g(str, str), uvhVar, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1004);
            wceVar.w(true);
            vlfVar.I(new bpy(com.alltrails.alltrails.R.string.permit_information_available_now), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new clo(aypVar, o7lVar, i, (byte) 10);
        }
    }

    public static final void m(wdq wdqVar, Function1 function1, boolean z, rk5 rk5Var, int i) {
        int i2;
        bpy bpyVar;
        zdq zdqVar;
        int i3;
        boolean z2;
        wdqVar.getClass();
        boolean z3 = wdqVar.f;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1671591003);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(wdqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = uq50.d0(wceVar, z3 ? com.alltrails.alltrails.R.string.manage_subscription_current_plan_a11y_content_description : com.alltrails.alltrails.R.string.manage_subscription_upcoming_plan_a11y_content_description);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = uq50.n(o7lVarE, 1.0f, new wrw(gz8.d.d(wceVar)), pwt.b(8.0f));
            float f = y29.E;
            o7l o7lVarI0 = ut3.I0(o7lVarN, f, f, f, y29.G);
            boolean zH = wceVar.h(strD0);
            Object objO0 = wceVar.o0();
            byte b = 8;
            if (zH || objO0 == qk5.a) {
                objO0 = new nln(strD0, b);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(o7lVarI0, false, (Function1) objO0);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            jeq jeqVar = wdqVar.b;
            feq feqVar = feq.a;
            if (!Intrinsics.f(jeqVar, feqVar) || z3) {
                if (Intrinsics.f(jeqVar, feqVar)) {
                    bpyVar = new bpy(com.alltrails.alltrails.R.string.manage_subscription_plan_ended);
                } else {
                    bpyVar = z3 ? new bpy(com.alltrails.alltrails.R.string.manage_subscription_current_plan) : new bpy(com.alltrails.alltrails.R.string.manage_subscription_upcoming_plan);
                }
                zdqVar = new zdq(bpyVar, wdqVar.d, wdqVar.i);
            } else {
                zdqVar = null;
            }
            if (zdqVar == null) {
                wceVar.F0(-590725088);
                wceVar.w(false);
            } else {
                wceVar.F0(-590725087);
                o(zdqVar, wceVar, 0);
                float f2 = y29.D;
                e78.d(wceVar, phw.g(l7lVar, f2));
                f(wceVar, 0);
                jwo.t(l7lVar, f2, wceVar, false);
            }
            h1r h1rVar = i1r.Companion;
            i1r i1rVar = wdqVar.c;
            h1rVar.getClass();
            h1r.a(i1rVar).e(k1r.Large, wceVar, 6);
            int i4 = i2;
            cpy cpyVar = wdqVar.e;
            if (cpyVar == null) {
                wceVar.F0(-590404486);
                wceVar.w(false);
                z2 = false;
                i3 = 8;
            } else {
                wceVar.F0(-590404485);
                e78.d(wceVar, phw.g(l7lVar, y29.D));
                i3 = 8;
                z2 = false;
                vlf.u.I(cpyVar, null, null, null, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar = wceVar;
                wceVar.w(false);
            }
            ydq ydqVar = wdqVar.g;
            if (ydqVar == null) {
                wceVar.F0(-590139591);
                wceVar.w(z2);
            } else {
                wceVar.F0(-590139590);
                n(ydqVar, function1, z, wceVar, (i4 & 896) | i3 | (i4 & SyslogConstants.LOG_ALERT));
                wceVar.w(z2);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) wdqVar, (Object) function1, z, i, (byte) 7);
        }
    }

    public static final void n(ydq ydqVar, Function1 function1, boolean z, rk5 rk5Var, int i) {
        int i2;
        ydqVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1998106267);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(ydqVar) : wceVar.j(ydqVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            e78.d(wceVar, phw.g(l7l.b, y29.D));
            g(ydqVar.b, wceVar, 8);
            e(ydqVar.a, z, function1, wceVar, ((i2 << 3) & 896) | ((i2 >> 3) & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wf((Object) ydqVar, (Object) function1, z, i, (byte) 8);
        }
    }

    public static final void o(zdq zdqVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-701086433);
        int i2 = i | (wceVar.h(zdqVar) ? 4 : 2);
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.n, wceVar, 54);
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
            h7z.f(wceVar, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar, o7lVarF, wa1Var4);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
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
            vlf vlfVar = vlf.u;
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new v3q((byte) 7);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = yhv.c(l7lVar, false, (Function1) objO0);
            bpy bpyVar = zdqVar.a;
            viy viyVar = viy.Size100;
            Boolean bool = Boolean.TRUE;
            vlfVar.J(bpyVar, o7lVarC, null, null, viyVar, 0, 0, null, bool, null, wceVar, 100687872, 748);
            d(zdqVar.b, wceVar, 0);
            wceVar.w(true);
            cpy cpyVar = zdqVar.c;
            if (cpyVar == null) {
                wceVar.F0(821987157);
                wceVar.w(false);
            } else {
                wceVar.F0(821987158);
                e78.d(wceVar, phw.r(l7lVar, y29.E));
                uiy uiyVar = uiy.Size100;
                mx8 mx8Var = zfx.a;
                vlfVar.I(cpyVar, null, null, r29.d, uiyVar, 0, 0, null, bool, null, wceVar, 100687872, 0, 742);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f8q(zdqVar, i, (byte) 5);
        }
    }

    public static final void p(beq beqVar, Function1 function1, boolean z, rk5 rk5Var, int i) {
        beqVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1501965783);
        int i2 = i | (wceVar.h(beqVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | (wceVar.i(z) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x0 x0Var = beqVar.f;
            if (x0Var == null) {
                wceVar.F0(93538246);
                wceVar.w(false);
            } else {
                wceVar.F0(93538247);
                c(x0Var, wceVar, 8);
                wceVar.w(false);
            }
            wdq wdqVar = beqVar.a;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 1008;
            m(wdqVar, function1, z, wceVar, i4);
            wdq wdqVar2 = beqVar.b;
            l7l l7lVar = l7l.b;
            if (wdqVar2 == null) {
                wceVar.F0(93760268);
                wceVar.w(false);
            } else {
                wceVar.F0(93760269);
                e78.d(wceVar, phw.g(l7lVar, y29.G));
                m(wdqVar2, function1, z, wceVar, i4);
                wceVar.w(false);
            }
            if (beqVar.c) {
                wceVar.F0(93992242);
                e78.d(wceVar, phw.g(l7lVar, y29.G));
                jy9 jy9Var = jy9.r;
                bpy bpyVar = new bpy(com.alltrails.alltrails.R.string.manage_subscription_cancel_subscription);
                bpy bpyVar2 = new bpy(com.alltrails.alltrails.R.string.manage_subscription_cancel_subscription_a11y_click_label);
                boolean z2 = i3 == 32;
                Object objO0 = wceVar.o0();
                if (z2 || objO0 == qk5.a) {
                    objO0 = new hxn(function1, (byte) 21);
                    wceVar.R0(objO0);
                }
                jy9Var.z(bpyVar, bpyVar2, (Function0) objO0, null, null, !z, false, null, 0, 0, wceVar, 0, 4056);
                wceVar.w(false);
            } else {
                wceVar.F0(94446795);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new dy((Object) beqVar, (Object) function1, z, i, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0159  */
    /* JADX WARN: Code duplicated, block: B:106:0x0171 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x0173  */
    /* JADX WARN: Code duplicated, block: B:110:0x019e  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:116:0x0250  */
    /* JADX WARN: Code duplicated, block: B:119:0x026c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0280  */
    /* JADX WARN: Code duplicated, block: B:122:0x028e  */
    /* JADX WARN: Code duplicated, block: B:125:0x029b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x014d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:58:0x009e  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x010b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0131  */
    /* JADX WARN: Code duplicated, block: B:98:0x0139 A[LOOP:1: B:94:0x012b->B:98:0x0139, LOOP_END] */
    public static final void q(tfg tfgVar, ouq ouqVar, String str, boolean z, fuq fuqVar, duh duhVar, rk5 rk5Var, int i, int i2) {
        String id;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        duh duhVar2;
        int i7;
        boolean z3;
        fuq fuqVar2;
        boolean z4;
        duh duhVar3;
        f6s f6sVarE;
        boolean z5;
        fuq fuqVar3;
        duh duhVar4;
        fuq fuqVar4;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int i8;
        Object objO0;
        pk5 pk5Var;
        String str2;
        boolean zH;
        Object objO1;
        xje xjeVar;
        Object objO2;
        Object objD;
        ybi ybiVar;
        gf30 gf30Var;
        int i9;
        LineString lineStringR;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(209749121);
        int i10 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i10 |= wceVar.f(ouqVar == null ? -1 : ouqVar.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                id = str;
                int i11 = wceVar.h(id) ? 256 : 128;
                i10 |= i11;
            } else {
                id = str;
            }
            i10 |= i11;
        } else {
            id = str;
        }
        int i12 = i2 & 8;
        if (i12 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i10 |= wceVar.i(z2) ? 2048 : 1024;
            }
            i3 = i2 & 16;
            if (i3 != 0) {
                i5 = i10 | 24576;
            } else {
                if (wceVar.f(fuqVar != null ? fuqVar.ordinal() : -1)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i5 = i10 | i4;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((196608 & i) == 0) {
                    duhVar2 = duhVar;
                    if (wceVar.h(duhVar2)) {
                        i7 = 131072;
                    } else {
                        i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                    }
                    i5 |= i7;
                }
                if ((74899 & i5) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (wceVar.t0(i5 & 1, z3)) {
                    wceVar.y0();
                    if ((i & 1) != 0 || wceVar.R()) {
                        if ((i2 & 4) != 0) {
                            id = osh.Default.getId();
                            i5 &= -897;
                        }
                        z5 = i12 == 0 ? z2 : true;
                        if (i3 != 0) {
                            fuqVar3 = fuq.Default;
                        } else {
                            fuqVar3 = fuqVar;
                        }
                        if (i6 != 0) {
                            duhVar4 = new duh(null, 3);
                            fuqVar4 = fuqVar3;
                            z2 = z5;
                        } else {
                            duhVar4 = duhVar2;
                            z2 = z5;
                            fuqVar4 = fuqVar3;
                        }
                    } else {
                        wceVar.w0();
                        if ((i2 & 4) != 0) {
                            i5 &= -897;
                        }
                        duhVar4 = duhVar2;
                        fuqVar4 = fuqVar;
                    }
                    wceVar.x();
                    arrayList = new ArrayList();
                    it = tfgVar.b.iterator();
                    while (it.hasNext()) {
                        lineStringR = u2j.R((cuq) it.next());
                        if (lineStringR != null) {
                            arrayList.add(lineStringR);
                        }
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    i8 = 0;
                    for (Object obj : arrayList) {
                        i9 = i8 + 1;
                        if (i8 >= 0) {
                            iz4.p();
                            throw null;
                        }
                        Feature featureP = P((LineString) obj);
                        featureP.addNumberProperty("index", Integer.valueOf(i8));
                        arrayList2.add(featureP);
                        i8 = i9;
                    }
                    objO0 = wceVar.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                    }
                    str2 = (String) objO0;
                    zH = wceVar.h(null);
                    objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new xje(str2);
                        Unit unit = Unit.a;
                        wceVar.R0(objO1);
                    }
                    xjeVar = (xje) objO1;
                    xjeVar.j(new lje(new hfj(arrayList2)));
                    Resources resources = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
                    objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        wceVar.R0(id);
                        objO2 = id;
                    }
                    String str3 = (String) objO2;
                    objD = d6e.d(986585308, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new ybi();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    ybiVar = (ybi) objD;
                    resources.getClass();
                    Value valueValueOf = Value.valueOf(z7j.v(ouqVar, resources, ouqVar.getTopColor()));
                    valueValueOf.getClass();
                    ((nqw) ybiVar.r).setValue(new s05(valueValueOf));
                    ((nqw) ybiVar.B).setValue(new rl9(1.0d));
                    ((nqw) ybiVar.L).setValue(new rl9(ouqVar.getTopOpacity()));
                    ((nqw) ybiVar.X).setValue(new rl9(ouqVar.getBaseWidth()));
                    ((nqw) ybiVar.p).setValue(new rl9((ouqVar.getBaseWidth() - ouqVar.getTopWidth()) / 2.0d));
                    Value valueValueOf2 = Value.valueOf(z7j.v(ouqVar, resources, ouqVar.getBaseColor()));
                    valueValueOf2.getClass();
                    ((nqw) ybiVar.m).setValue(new s05(valueValueOf2));
                    ybiVar.c(wbi.c);
                    ybiVar.b(t9i.c);
                    duhVar4.getClass();
                    gf30Var = duhVar4.a;
                    if (gf30Var != null) {
                        ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
                    }
                    Unit unit2 = Unit.a;
                    yqk.l(xjeVar, str3, ybiVar, wceVar, 56);
                    wceVar.w(false);
                    if (z2) {
                        wceVar.F0(-539077714);
                        f9j.o(xjeVar, fuqVar4, null, wceVar, (i5 >> 9) & SyslogConstants.LOG_ALERT, 4);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-538905695);
                        wceVar.w(false);
                    }
                    boolean z6 = z2;
                    duhVar3 = duhVar4;
                    z4 = z6;
                    fuqVar2 = fuqVar4;
                } else {
                    wceVar.w0();
                    fuqVar2 = fuqVar;
                    z4 = z2;
                    duhVar3 = duhVar2;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new j71(tfgVar, ouqVar, id, z4, fuqVar2, duhVar3, i, i2);
                }
            }
            i5 |= 196608;
            duhVar2 = duhVar;
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i5 & 1, z3)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 4) != 0) {
                        id = osh.Default.getId();
                        i5 &= -897;
                    }
                    if (i12 == 0) {
                    }
                    if (i3 != 0) {
                        fuqVar3 = fuq.Default;
                    } else {
                        fuqVar3 = fuqVar;
                    }
                    if (i6 != 0) {
                        duhVar4 = new duh(null, 3);
                        fuqVar4 = fuqVar3;
                        z2 = z5;
                    } else {
                        duhVar4 = duhVar2;
                        z2 = z5;
                        fuqVar4 = fuqVar3;
                    }
                } else {
                    if ((i2 & 4) != 0) {
                        id = osh.Default.getId();
                        i5 &= -897;
                    }
                    if (i12 == 0) {
                    }
                    if (i3 != 0) {
                        fuqVar3 = fuq.Default;
                    } else {
                        fuqVar3 = fuqVar;
                    }
                    if (i6 != 0) {
                        duhVar4 = new duh(null, 3);
                        fuqVar4 = fuqVar3;
                        z2 = z5;
                    } else {
                        duhVar4 = duhVar2;
                        z2 = z5;
                        fuqVar4 = fuqVar3;
                    }
                }
                wceVar.x();
                arrayList = new ArrayList();
                it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    lineStringR = u2j.R((cuq) it.next());
                    if (lineStringR != null) {
                        arrayList.add(lineStringR);
                    }
                }
                arrayList2 = new ArrayList(jz4.q(10, arrayList));
                i8 = 0;
                while (r5.hasNext()) {
                    i9 = i8 + 1;
                    if (i8 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    Feature featureP2 = P((LineString) obj);
                    featureP2.addNumberProperty("index", Integer.valueOf(i8));
                    arrayList2.add(featureP2);
                    i8 = i9;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str2 = (String) objO0;
                zH = wceVar.h(null);
                objO1 = wceVar.o0();
                if (zH) {
                    objO1 = new xje(str2);
                    Unit unit3 = Unit.a;
                    wceVar.R0(objO1);
                } else {
                    objO1 = new xje(str2);
                    Unit unit4 = Unit.a;
                    wceVar.R0(objO1);
                }
                xjeVar = (xje) objO1;
                xjeVar.j(new lje(new hfj(arrayList2)));
                Resources resources2 = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    wceVar.R0(id);
                    objO2 = id;
                }
                String str4 = (String) objO2;
                objD = d6e.d(986585308, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new ybi();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                ybiVar = (ybi) objD;
                resources2.getClass();
                Value valueValueOf3 = Value.valueOf(z7j.v(ouqVar, resources2, ouqVar.getTopColor()));
                valueValueOf3.getClass();
                ((nqw) ybiVar.r).setValue(new s05(valueValueOf3));
                ((nqw) ybiVar.B).setValue(new rl9(1.0d));
                ((nqw) ybiVar.L).setValue(new rl9(ouqVar.getTopOpacity()));
                ((nqw) ybiVar.X).setValue(new rl9(ouqVar.getBaseWidth()));
                ((nqw) ybiVar.p).setValue(new rl9((ouqVar.getBaseWidth() - ouqVar.getTopWidth()) / 2.0d));
                Value valueValueOf4 = Value.valueOf(z7j.v(ouqVar, resources2, ouqVar.getBaseColor()));
                valueValueOf4.getClass();
                ((nqw) ybiVar.m).setValue(new s05(valueValueOf4));
                ybiVar.c(wbi.c);
                ybiVar.b(t9i.c);
                duhVar4.getClass();
                gf30Var = duhVar4.a;
                if (gf30Var != null) {
                    ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
                }
                Unit unit5 = Unit.a;
                yqk.l(xjeVar, str4, ybiVar, wceVar, 56);
                wceVar.w(false);
                if (z2) {
                    wceVar.F0(-539077714);
                    f9j.o(xjeVar, fuqVar4, null, wceVar, (i5 >> 9) & SyslogConstants.LOG_ALERT, 4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-538905695);
                    wceVar.w(false);
                }
                boolean z7 = z2;
                duhVar3 = duhVar4;
                z4 = z7;
                fuqVar2 = fuqVar4;
            } else {
                wceVar.w0();
                fuqVar2 = fuqVar;
                z4 = z2;
                duhVar3 = duhVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(tfgVar, ouqVar, id, z4, fuqVar2, duhVar3, i, i2);
            }
        }
        i10 |= 3072;
        z2 = z;
        i3 = i2 & 16;
        if (i3 != 0) {
            i5 = i10 | 24576;
        } else {
            if (wceVar.f(fuqVar != null ? fuqVar.ordinal() : -1)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i5 = i10 | i4;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((196608 & i) == 0) {
                duhVar2 = duhVar;
                if (wceVar.h(duhVar2)) {
                    i7 = 131072;
                } else {
                    i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i5 |= i7;
            }
            if ((74899 & i5) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i5 & 1, z3)) {
                wceVar.y0();
                if ((i & 1) != 0) {
                    if ((i2 & 4) != 0) {
                        id = osh.Default.getId();
                        i5 &= -897;
                    }
                    if (i12 == 0) {
                    }
                    if (i3 != 0) {
                        fuqVar3 = fuq.Default;
                    } else {
                        fuqVar3 = fuqVar;
                    }
                    if (i6 != 0) {
                        duhVar4 = new duh(null, 3);
                        fuqVar4 = fuqVar3;
                        z2 = z5;
                    } else {
                        duhVar4 = duhVar2;
                        z2 = z5;
                        fuqVar4 = fuqVar3;
                    }
                } else {
                    if ((i2 & 4) != 0) {
                        id = osh.Default.getId();
                        i5 &= -897;
                    }
                    if (i12 == 0) {
                    }
                    if (i3 != 0) {
                        fuqVar3 = fuq.Default;
                    } else {
                        fuqVar3 = fuqVar;
                    }
                    if (i6 != 0) {
                        duhVar4 = new duh(null, 3);
                        fuqVar4 = fuqVar3;
                        z2 = z5;
                    } else {
                        duhVar4 = duhVar2;
                        z2 = z5;
                        fuqVar4 = fuqVar3;
                    }
                }
                wceVar.x();
                arrayList = new ArrayList();
                it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    lineStringR = u2j.R((cuq) it.next());
                    if (lineStringR != null) {
                        arrayList.add(lineStringR);
                    }
                }
                arrayList2 = new ArrayList(jz4.q(10, arrayList));
                i8 = 0;
                while (r5.hasNext()) {
                    i9 = i8 + 1;
                    if (i8 >= 0) {
                        iz4.p();
                        throw null;
                    }
                    Feature featureP3 = P((LineString) obj);
                    featureP3.addNumberProperty("index", Integer.valueOf(i8));
                    arrayList2.add(featureP3);
                    i8 = i9;
                }
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
                }
                str2 = (String) objO0;
                zH = wceVar.h(null);
                objO1 = wceVar.o0();
                if (zH) {
                    objO1 = new xje(str2);
                    Unit unit6 = Unit.a;
                    wceVar.R0(objO1);
                } else {
                    objO1 = new xje(str2);
                    Unit unit7 = Unit.a;
                    wceVar.R0(objO1);
                }
                xjeVar = (xje) objO1;
                xjeVar.j(new lje(new hfj(arrayList2)));
                Resources resources3 = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
                objO2 = wceVar.o0();
                if (objO2 == pk5Var) {
                    wceVar.R0(id);
                    objO2 = id;
                }
                String str5 = (String) objO2;
                objD = d6e.d(986585308, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new ybi();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                ybiVar = (ybi) objD;
                resources3.getClass();
                Value valueValueOf5 = Value.valueOf(z7j.v(ouqVar, resources3, ouqVar.getTopColor()));
                valueValueOf5.getClass();
                ((nqw) ybiVar.r).setValue(new s05(valueValueOf5));
                ((nqw) ybiVar.B).setValue(new rl9(1.0d));
                ((nqw) ybiVar.L).setValue(new rl9(ouqVar.getTopOpacity()));
                ((nqw) ybiVar.X).setValue(new rl9(ouqVar.getBaseWidth()));
                ((nqw) ybiVar.p).setValue(new rl9((ouqVar.getBaseWidth() - ouqVar.getTopWidth()) / 2.0d));
                Value valueValueOf6 = Value.valueOf(z7j.v(ouqVar, resources3, ouqVar.getBaseColor()));
                valueValueOf6.getClass();
                ((nqw) ybiVar.m).setValue(new s05(valueValueOf6));
                ybiVar.c(wbi.c);
                ybiVar.b(t9i.c);
                duhVar4.getClass();
                gf30Var = duhVar4.a;
                if (gf30Var != null) {
                    ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
                }
                Unit unit8 = Unit.a;
                yqk.l(xjeVar, str5, ybiVar, wceVar, 56);
                wceVar.w(false);
                if (z2) {
                    wceVar.F0(-539077714);
                    f9j.o(xjeVar, fuqVar4, null, wceVar, (i5 >> 9) & SyslogConstants.LOG_ALERT, 4);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-538905695);
                    wceVar.w(false);
                }
                boolean z8 = z2;
                duhVar3 = duhVar4;
                z4 = z8;
                fuqVar2 = fuqVar4;
            } else {
                wceVar.w0();
                fuqVar2 = fuqVar;
                z4 = z2;
                duhVar3 = duhVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new j71(tfgVar, ouqVar, id, z4, fuqVar2, duhVar3, i, i2);
            }
        }
        i5 |= 196608;
        duhVar2 = duhVar;
        if ((74899 & i5) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i5 & 1, z3)) {
            wceVar.y0();
            if ((i & 1) != 0) {
                if ((i2 & 4) != 0) {
                    id = osh.Default.getId();
                    i5 &= -897;
                }
                if (i12 == 0) {
                }
                if (i3 != 0) {
                    fuqVar3 = fuq.Default;
                } else {
                    fuqVar3 = fuqVar;
                }
                if (i6 != 0) {
                    duhVar4 = new duh(null, 3);
                    fuqVar4 = fuqVar3;
                    z2 = z5;
                } else {
                    duhVar4 = duhVar2;
                    z2 = z5;
                    fuqVar4 = fuqVar3;
                }
            } else {
                if ((i2 & 4) != 0) {
                    id = osh.Default.getId();
                    i5 &= -897;
                }
                if (i12 == 0) {
                }
                if (i3 != 0) {
                    fuqVar3 = fuq.Default;
                } else {
                    fuqVar3 = fuqVar;
                }
                if (i6 != 0) {
                    duhVar4 = new duh(null, 3);
                    fuqVar4 = fuqVar3;
                    z2 = z5;
                } else {
                    duhVar4 = duhVar2;
                    z2 = z5;
                    fuqVar4 = fuqVar3;
                }
            }
            wceVar.x();
            arrayList = new ArrayList();
            it = tfgVar.b.iterator();
            while (it.hasNext()) {
                lineStringR = u2j.R((cuq) it.next());
                if (lineStringR != null) {
                    arrayList.add(lineStringR);
                }
            }
            arrayList2 = new ArrayList(jz4.q(10, arrayList));
            i8 = 0;
            while (r5.hasNext()) {
                i9 = i8 + 1;
                if (i8 >= 0) {
                    iz4.p();
                    throw null;
                }
                Feature featureP4 = P((LineString) obj);
                featureP4.addNumberProperty("index", Integer.valueOf(i8));
                arrayList2.add(featureP4);
                i8 = i9;
            }
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            str2 = (String) objO0;
            zH = wceVar.h(null);
            objO1 = wceVar.o0();
            if (zH) {
                objO1 = new xje(str2);
                Unit unit9 = Unit.a;
                wceVar.R0(objO1);
            } else {
                objO1 = new xje(str2);
                Unit unit10 = Unit.a;
                wceVar.R0(objO1);
            }
            xjeVar = (xje) objO1;
            xjeVar.j(new lje(new hfj(arrayList2)));
            Resources resources4 = ((Context) wceVar.n(AndroidCompositionLocals_androidKt.b)).getResources();
            objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                wceVar.R0(id);
                objO2 = id;
            }
            String str6 = (String) objO2;
            objD = d6e.d(986585308, -492369756, wceVar);
            if (objD == pk5Var) {
                objD = new ybi();
                wceVar.R0(objD);
            }
            wceVar.w(false);
            ybiVar = (ybi) objD;
            resources4.getClass();
            Value valueValueOf7 = Value.valueOf(z7j.v(ouqVar, resources4, ouqVar.getTopColor()));
            valueValueOf7.getClass();
            ((nqw) ybiVar.r).setValue(new s05(valueValueOf7));
            ((nqw) ybiVar.B).setValue(new rl9(1.0d));
            ((nqw) ybiVar.L).setValue(new rl9(ouqVar.getTopOpacity()));
            ((nqw) ybiVar.X).setValue(new rl9(ouqVar.getBaseWidth()));
            ((nqw) ybiVar.p).setValue(new rl9((ouqVar.getBaseWidth() - ouqVar.getTopWidth()) / 2.0d));
            Value valueValueOf8 = Value.valueOf(z7j.v(ouqVar, resources4, ouqVar.getBaseColor()));
            valueValueOf8.getClass();
            ((nqw) ybiVar.m).setValue(new s05(valueValueOf8));
            ybiVar.c(wbi.c);
            ybiVar.b(t9i.c);
            duhVar4.getClass();
            gf30Var = duhVar4.a;
            if (gf30Var != null) {
                ((nqw) ybiVar.a0).setValue(new ujj((long) gf30Var.a));
            }
            Unit unit11 = Unit.a;
            yqk.l(xjeVar, str6, ybiVar, wceVar, 56);
            wceVar.w(false);
            if (z2) {
                wceVar.F0(-539077714);
                f9j.o(xjeVar, fuqVar4, null, wceVar, (i5 >> 9) & SyslogConstants.LOG_ALERT, 4);
                wceVar.w(false);
            } else {
                wceVar.F0(-538905695);
                wceVar.w(false);
            }
            boolean z9 = z2;
            duhVar3 = duhVar4;
            z4 = z9;
            fuqVar2 = fuqVar4;
        } else {
            wceVar.w0();
            fuqVar2 = fuqVar;
            z4 = z2;
            duhVar3 = duhVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j71(tfgVar, ouqVar, id, z4, fuqVar2, duhVar3, i, i2);
        }
    }

    public static final void r(Function0 function0, rk5 rk5Var, int i) {
        int i2;
        Function0 function1;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(321538306);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            mx8 mx8Var = zfx.a;
            function1 = function0;
            l3j.q(function1, ut3.H0(phw.d(yg8.n(l7l.b, ry8.d.d(wceVar), bb20.k), 1.0f), 76.0f, 0.0f, 2), 0, 0, 0, wceVar, i2 & 14, 28);
        } else {
            function1 = function0;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ug4(function1, i, HttpConstants.CR);
        }
    }

    public static final void s(nnu nnuVar, mmu mmuVar, e1i e1iVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        mmu mmuVar2 = mmuVar;
        nnuVar.getClass();
        mmuVar2.getClass();
        e1iVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1133790164);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(nnuVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(mmuVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(e1iVar) ? 256 : 128;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (i3 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = pqw.b(new sd1(e1iVar, (byte) 17));
                wceVar2.R0(objO0);
            }
            w5x w5xVarB = ub1.b(((Number) ((w5x) objO0).getValue()).intValue() > 0 ? 1.0f : 0.0f, uq50.o0(125, 0, null, 6), "search-bar-drop-shadow-elevation", wceVar2, 3120, 20);
            Object objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = b.b(0);
                wceVar2.R0(objO1);
            }
            hqw hqwVar = (hqw) objO1;
            l7l l7lVar = l7l.b;
            o7l o7lVarM = ga20.m(l7lVar, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarM);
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
            Object objO2 = wceVar2.o0();
            if (objO2 == pk5Var) {
                objO2 = new kht(hqwVar, (byte) 2);
                wceVar2.R0(objO2);
            }
            o7l o7lVarE = phw.e(eo1.F(l7lVar, (Function1) objO2), 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarV = phw.v(yg8.n(ut3.I0(o7lVarE, f, f, f, y29.E), py8.d.d(wceVar2), bb20.k), 3);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarV);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            uvh uvhVarC = sh5.c(wceVar2, o7lVarF2, wa1Var4, 1.0f, true);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF3 = e78.F(wceVar2, uvhVarC);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA, wa1Var);
            h7z.f(wceVar2, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF3, wa1Var4);
            e0t e0tVar = e0t.r;
            umu umuVar = nnuVar.b;
            p2v p2vVar = new p2v(umuVar.b, umuVar.a, new bpy(com.alltrails.alltrails.R.string.saved_parks_search_parks_content_description), new bpy(com.alltrails.alltrails.R.string.saved_parks_search_parks_content_description), null, SyslogConstants.LOG_ALERT);
            int i4 = i3 & SyslogConstants.LOG_ALERT;
            e0tVar.z(p2vVar, mmuVar, null, wceVar2, i4, 4);
            mmuVar2 = mmuVar;
            wceVar2.w(true);
            o7l o7lVarJ0 = ut3.J0(l7lVar, y29.D, 0.0f, 0.0f, 0.0f, 14);
            x05 x05VarA2 = v05.a(al6.f, ia3Var, wceVar2, 6);
            int iHashCode4 = Long.hashCode(wceVar2.T);
            q2q q2qVarP4 = wceVar2.p();
            o7l o7lVarF4 = e78.F(wceVar2, o7lVarJ0);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, wa1Var);
            h7z.f(wceVar2, q2qVarP4, wa1Var2);
            u.A(iHashCode4, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF4, wa1Var4);
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = u.d(wceVar2);
            }
            lgl lglVar = (lgl) objO3;
            ofj ofjVar = ofj.p;
            mx8 mx8Var = mx8.a;
            gx8 gx8Var = gx8.G;
            lut lutVarA = kut.a(6, 0L, false);
            boolean z = i4 == 32;
            Object objO4 = wceVar2.o0();
            if (z || objO4 == pk5Var) {
                objO4 = new lju(mmuVar2, (byte) 4);
                wceVar2.R0(objO4);
            }
            ofjVar.o(gx8Var, "Sort parks", androidx.compose.foundation.b.b(l7lVar, lglVar, lutVarA, false, null, null, (Function0) objO4, 28), null, null, wceVar2, 48, 24);
            wceVar = wceVar2;
            wceVar.w(true);
            wceVar.w(true);
            if (hqwVar.g() > 0) {
                wceVar.F0(1632767826);
                rj3.a(yg8.m(ln1.p0(phw.g(phw.e(l7lVar, 1.0f), 4.0f), 0.0f, cn1.b0(wceVar, hqwVar.g())), ofj.M(iz4.j(new vz4(y19.d.d(wceVar)), new vz4(vz4.i)), 0.0f, 0.0f, 14), null, ((Number) w5xVarB.getValue()).floatValue(), 2), wceVar, 0);
                wceVar.w(false);
            } else {
                wceVar.F0(1633354036);
                wceVar.w(false);
            }
            wceVar.w(true);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new let((Object) nnuVar, (Object) mmuVar2, (Object) e1iVar, i, (byte) 9);
        }
    }

    public static final void t(c9e c9eVar, o7l o7lVar, rk5 rk5Var, int i) {
        c9eVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1247109795);
        int i2 = (wceVar.h(c9eVar) ? 4 : 2) | i | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            thj.s(c9eVar.b, null, o7lVar, khg.e, null, khg.f, null, null, null, ofj.g, wceVar, ((i2 << 3) & 896) | 1597488, 48, 128936);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new y3s(c9eVar, o7lVar, i, (byte) 20);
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
    public static final void u(tjf tjfVar, o7l o7lVar, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        boolean z;
        float f;
        boolean z2;
        vlf vlfVar = vlf.u;
        vlf vlfVar2 = vlf.j;
        tjfVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1234126917);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tjfVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            o7l o7lVarE = phw.e(o7lVar, 1.0f);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            o7l o7lVarE2 = phw.e(l7l.b, 1.0f);
            int i3 = i2;
            idu iduVarA = hdu.a(new j42(y29.E, true, new b31((byte) 25)), jy9.l, wceVar, 0);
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
            qjf qjfVar = tjfVar.c;
            if (qjfVar == null) {
                wceVar.F0(-66575992);
                z = false;
                wceVar.w(false);
                f = 1.0f;
                z2 = true;
            } else {
                z = false;
                wceVar.F0(-66575991);
                bx8 bx8Var = bx8.D;
                a8g a8gVar = a8g.SMALL;
                String strC = qjfVar.a.c(wceVar, 0);
                f = 1.0f;
                z2 = true;
                vlfVar2.r(bx8Var, qjfVar.b.c(wceVar, 0), strC, null, false, a8gVar, null, null, function0, wceVar, ((i3 << 18) & 234881024) | 196608, 216);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            e78.d(wceVar, new uvh(f, z2));
            wceVar.F0(-66060462);
            wceVar.w(z);
            wceVar.w(z2);
            cpy cpyVar = tjfVar.a;
            if (cpyVar == null) {
                wceVar.F0(1709904170);
                wceVar.w(z);
            } else {
                wceVar.F0(1709904171);
                vlfVar.I(cpyVar, null, null, null, uiy.Size300, 2, 1, null, null, null, wceVar, 1794048, 0, 910);
                Unit unit2 = Unit.a;
                wceVar.w(z);
            }
            cpy cpyVar2 = tjfVar.b;
            if (cpyVar2 == null) {
                wceVar.F0(1710171948);
                wceVar.w(z);
            } else {
                wceVar.F0(1710171949);
                uiy uiyVar = uiy.Size150;
                mx8 mx8Var = zfx.a;
                vlfVar.I(cpyVar2, null, null, o29.d, uiyVar, 2, 1, null, null, null, wceVar, 1794048, 0, 902);
                Unit unit3 = Unit.a;
                wceVar.w(z);
            }
            wceVar.w(z2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new r4s(tjfVar, o7lVar, function0, function1, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [bbt, ufx] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r5v8, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r7v10, types: [wce] */
    /* JADX WARN: Type inference failed for: r7v11, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r7v14, types: [wce] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [boolean, int] */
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
    public static final void v(ce30 ce30Var, cpy cpyVar, float f, Function0 function0, o7l o7lVar, gh5 gh5Var, rk5 rk5Var, int i) {
        gh5 gh5Var2;
        float f2;
        o7l o7lVar2;
        ?? r5;
        uhl uhlVar;
        uhl uhlVar2;
        uhl uhlVar3;
        Object obj;
        ?? r7;
        vz4 vz4VarA;
        l7l l7lVar;
        uhl uhlVar4;
        ?? r8;
        vlf vlfVar = vlf.t;
        ce30Var.getClass();
        function0.getClass();
        ?? r6 = (wce) rk5Var;
        r6.H0(862816112);
        int i2 = i | (r6.h(ce30Var) ? 4 : 2) | (r6.h(cpyVar) ? 32 : 16) | (r6.e(f) ? 256 : 128) | (r6.j(function0) ? 2048 : 1024) | 24576;
        if (r6.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = r6.o0();
            Object obj2 = qk5.a;
            if (objO0 == obj2) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                r6.R0(objO0);
            }
            uhl uhlVar5 = (uhl) objO0;
            Object objO1 = r6.o0();
            if (objO1 == obj2) {
                objO1 = b.d(Boolean.FALSE, vlfVar);
                r6.R0(objO1);
            }
            uhl uhlVar6 = (uhl) objO1;
            Object objO2 = r6.o0();
            if (objO2 == obj2) {
                objO2 = b.d(Boolean.FALSE, vlfVar);
                r6.R0(objO2);
            }
            uhl uhlVar7 = (uhl) objO2;
            Unit unit = Unit.a;
            boolean z = (i2 & 7168) == 2048;
            Object objO3 = r6.o0();
            if (z || objO3 == obj2) {
                uhlVar = uhlVar6;
                uhlVar2 = uhlVar7;
                uhlVar3 = uhlVar5;
                obj = obj2;
                r7 = 0;
                djq djqVar = new djq((Object) uhlVar3, (Object) uhlVar, (Object) uhlVar2, (Object) function0, (Continuation) null, (byte) 23);
                r6.R0(djqVar);
                objO3 = djqVar;
            } else {
                uhlVar3 = uhlVar5;
                obj = obj2;
                r7 = 0;
                uhlVar = uhlVar6;
                uhlVar2 = uhlVar7;
            }
            isg.k(r6, unit, (Function2) objO3);
            l7l l7lVar2 = l7l.b;
            o7l o7lVarD = phw.d(l7lVar2, 1.0f);
            zfx.b.getClass();
            o7l o7lVarI = hzg.i(o7lVarD, pwt.b(y29.n));
            ?? r13 = ce30Var.a;
            tc30 tc30Var = ce30Var.b;
            if (r13 == 0) {
                r6.F0(-1223693759);
                r6.w(r7);
                vz4VarA = null;
            } else {
                r6.F0(237620672);
                vz4VarA = r13.a(r6, r7);
                r6.w(r7);
            }
            Object objO4 = r6.o0();
            if (objO4 == obj) {
                objO4 = d1.i;
                r6.R0(objO4);
            }
            o7l o7lVarR = yg8.R(o7lVarI, vz4VarA, (Function2) objO4);
            mok mokVarC = rj3.c(jy9.c, r7);
            int iHashCode = Long.hashCode(r6.T);
            q2q q2qVarP = r6.p();
            o7l o7lVarF = e78.F(r6, o7lVarR);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            r6.J0();
            if (r6.S) {
                r6.o(vuhVar);
            } else {
                r6.U0();
            }
            h7z.f(r6, mokVarC, ik5.g);
            h7z.f(r6, q2qVarP, ik5.f);
            h7z.b(r6, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(r6, ik5.k);
            h7z.f(r6, o7lVarF, ik5.d);
            fk3 fk3Var = fk3.a;
            if (tc30Var != null) {
                r6.F0(-751534239);
                String str = tc30Var.a;
                String str2 = tc30Var.b;
                yh6 yh6Var = ofj.g;
                o7l o7lVarB = fk3Var.b(l7lVar2);
                Object objO5 = r6.o0();
                if (objO5 == obj) {
                    objO5 = new kbx(uhlVar3, (byte) 1);
                    r6.R0(objO5);
                }
                Function1 function1 = (Function1) objO5;
                Object objO6 = r6.o0();
                if (objO6 == obj) {
                    objO6 = new kbx(uhlVar3, (byte) 2);
                    r6.R0(objO6);
                }
                l7lVar = l7lVar2;
                uhlVar4 = uhlVar2;
                p45.b(str, str2, o7lVarB, null, null, function1, (Function1) objO6, yh6Var, r6, 113246208, 6, 64120);
                ?? r9 = r6;
                r9.w(false);
                r8 = r9;
            } else {
                ?? r10 = r6;
                l7lVar = l7lVar2;
                uhlVar4 = uhlVar2;
                r10.F0(-751168098);
                r10.w(false);
                uhlVar3.setValue(Boolean.TRUE);
                r8 = r10;
            }
            o7l o7lVarB2 = fk3Var.b(l7lVar);
            float f3 = y29.J;
            float f4 = y29.I;
            f2 = f;
            o7l o7lVarI0 = ut3.I0(o7lVarB2, f4, f2, f4, f3);
            Object objO7 = r8.o0();
            if (objO7 == obj) {
                objO7 = new kmt(uhlVar, (byte) 18);
                r8.R0(objO7);
            }
            Function0 function2 = (Function0) objO7;
            gh5Var2 = gh5Var;
            o7lVar2 = l7lVar;
            ?? r11 = r8;
            fti.x(ce30Var, cpyVar, o7lVarI0, function2, szr.K(564026207, r8, new aok(gh5Var2, uhlVar4, (byte) 1)), r11, (i2 & SyslogConstants.LOG_ALERT) | (i2 & 14) | 27648, 0);
            r11.w(true);
            r5 = r11;
        } else {
            gh5Var2 = gh5Var;
            f2 = f;
            r6.w0();
            o7lVar2 = o7lVar;
            r5 = r6;
        }
        f6s f6sVarE = r5.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hq3(ce30Var, cpyVar, f2, function0, o7lVar2, gh5Var2, i);
        }
    }

    public static final void w(ci9 ci9Var, o7l o7lVar, Set set, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-9746411);
        int i2 = i | (wceVar.h(ci9Var) ? 4 : 2) | (wceVar.h(o7lVar) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            e250.c(o7lVar, null, false, szr.K(-1281726977, wceVar, new o5w(set, function1, ci9Var, gh5Var, (byte) 2)), wceVar, ((i2 >> 3) & 14) | 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wlx((Object) ci9Var, (Object) o7lVar, (Object) set, function1, (Object) gh5Var, i, (byte) 1);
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
    public static final void x(String str, qa5 qa5Var, Function0 function0, Function0 function1, z7j z7jVar, zi00 zi00Var, Function0 function2, Function0 function3, rk5 rk5Var, int i) {
        String str2;
        Function0 function4;
        qa5 qa5Var2;
        z7j z7jVar2;
        Function0 function5;
        zi00 zi00Var2;
        wce wceVar;
        ag9 ag9Var;
        ag9 ag9Var2;
        boolean z;
        e3o e3oVar = e3o.u;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-394428426);
        int i2 = i | (wceVar2.h(str) ? 4 : 2) | (wceVar2.j(qa5Var) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(z7jVar) ? 16384 : 8192) | (wceVar2.j(zi00Var) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar2.j(function3) ? 8388608 : 4194304);
        if (wceVar2.t0(i2 & 1, (4793491 & i2) != 4793490)) {
            zyu zyuVarL = szr.L(wceVar2);
            l7l l7lVar = l7l.b;
            o7l o7lVarV = szr.V(l7lVar, zyuVarL, 14);
            float f = y29.H;
            o7l o7lVarI = hzg.i(o7lVarV, pwt.d(f, f, 0.0f, 0.0f, 12));
            float f2 = y29.E;
            float f3 = y29.G;
            o7l o7lVarI0 = ut3.I0(o7lVarI, f3, f2, f3, f2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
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
            bpy bpyVar = new bpy(com.alltrails.alltrails.R.string.trail_difficulty_alltrails_difficulty);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            r29 r29Var = r29.d;
            vlfVar.I(bpyVar, null, null, r29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            e78.d(wceVar2, phw.g(l7lVar, f3));
            int i3 = i2 & 14;
            f600 f600VarL = c8j.L(str, wceVar2);
            idu iduVarA = hdu.a(al6.b, jy9.m, wceVar2, 48);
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
            ofj.p.o(f600VarL.e, cy3.h(com.alltrails.alltrails.R.string.trail_difficulty_icon_content_description, 0, wceVar2), null, m8g.Medium, f600VarL.d, wceVar2, 3072, 4);
            e78.d(wceVar2, phw.r(l7lVar, y29.C));
            vlfVar.y(dpy.f(f600VarL.b.c(wceVar2, 0)), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar2, 24576, 0, 1006);
            wceVar2.w(true);
            e78.d(wceVar2, phw.g(l7lVar, y29.D));
            boolean z2 = (i2 & 896) == 256;
            Object objO0 = wceVar2.o0();
            if (z2 || objO0 == qk5.a) {
                function5 = function0;
                objO0 = new eaw(function5, HttpConstants.CR);
                wceVar2.R0(objO0);
            } else {
                function5 = function0;
            }
            str2 = str;
            p510.k(str2, (Function0) objO0, wceVar2, i3);
            e78.d(wceVar2, phw.g(l7lVar, f));
            j62.i(null, o09.d.d(wceVar2), 1.0f, wceVar2, 384, 9);
            vlfVar.I(jwo.g(l7lVar, f, wceVar2, com.alltrails.alltrails.R.string.trail_difficulty_community_difficulty), null, null, r29Var, uiyVar, 0, 0, null, null, null, wceVar2, 24576, 0, 998);
            Integer num = null;
            if (qa5Var != null) {
                wceVar2.F0(1726183570);
                qa5Var2 = qa5Var;
                float f4 = (float) qa5Var2.b;
                e78.d(wceVar2, phw.g(l7lVar, f2));
                wceVar2.F0(-914140332);
                tf1 tf1Var = new tf1();
                int iH = tf1Var.h(new nvw(a19.d.d(wceVar2), y29.j, grd.k, (crd) null, (drd) null, (gqd) null, (String) null, 0L, (s73) null, (xly) null, (w7j) null, 0L, (ujy) null, (fwv) null, 65528));
                try {
                    tf1Var.e(qa5Var2.a);
                    Unit unit = Unit.a;
                    tf1Var.g(iH);
                    vf1 vf1VarI = tf1Var.i();
                    wceVar2.w(false);
                    vlfVar.J(dpy.f(vf1VarI.c), null, null, null, viy.Size300, 0, 0, null, null, null, wceVar2, 24576, 1006);
                    wceVar = wceVar2;
                    e78.d(wceVar, phw.g(l7lVar, f3));
                    hj30.h(f4, wceVar, 0);
                    e78.d(wceVar, phw.g(l7lVar, f));
                    af9 af9Var = qa5Var2.c;
                    uf30.f(iz4.j(new Pair(cy3.h(com.alltrails.alltrails.R.string.trail_difficulty_easy, 0, wceVar), af9Var.a), new Pair(cy3.h(com.alltrails.alltrails.R.string.trail_difficulty_medium, 0, wceVar), af9Var.b), new Pair(cy3.h(com.alltrails.alltrails.R.string.trail_difficulty_hard, 0, wceVar), af9Var.c), new Pair(cy3.h(com.alltrails.alltrails.R.string.trail_difficulty_strenuous, 0, wceVar), af9Var.d)), wceVar, 0);
                    wceVar.w(false);
                    zi00Var2 = zi00Var;
                } catch (Throwable th) {
                    tf1Var.g(iH);
                    throw th;
                }
            } else {
                qa5Var2 = qa5Var;
                wceVar2.F0(1727426112);
                zi00Var2 = zi00Var;
                bpy bpyVar2 = new bpy(((zi00Var == null || (ag9Var = zi00Var2.a) == null) ? null : ag9Var.a) == null ? com.alltrails.alltrails.R.string.trail_difficulty_no_community_ratings_title : com.alltrails.alltrails.R.string.trail_difficulty_rating_not_yet_posted_title);
                e78.d(wceVar2, phw.g(l7lVar, f3));
                vlfVar.y(bpyVar2, null, null, r29Var, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                wceVar = wceVar2;
                wceVar.w(false);
            }
            if (z7jVar != null) {
                wceVar.F0(1728229353);
                z7jVar2 = z7jVar;
                if (z7jVar2 instanceof r600) {
                    bpy bpyVarH = yjx.h(1728330785, com.alltrails.alltrails.R.string.trail_difficulty_button_add_your_rating_success_message, wceVar);
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    wce wceVar3 = wceVar;
                    e3oVar.g(bpyVarH, function2, null, c39.SHORT, bx8.t, null, null, null, null, null, null, false, wceVar3, ((i2 >> 15) & SyslogConstants.LOG_ALERT) | 3072, 0, 4068);
                    wceVar2 = wceVar3;
                    z = false;
                    wceVar2.w(false);
                } else {
                    if (z7jVar2 instanceof p600) {
                        bpy bpyVarH2 = yjx.h(1728778177, com.alltrails.alltrails.R.string.trail_difficulty_button_add_your_rating_failure_message, wceVar);
                        zfx.a.getClass();
                        mx8 mx8Var3 = mx8.a;
                        wce wceVar4 = wceVar;
                        e3oVar.g(bpyVarH2, function2, null, c39.SHORT, bx8.I, null, null, null, null, null, null, false, wceVar4, ((i2 >> 15) & SyslogConstants.LOG_ALERT) | 3072, 0, 4068);
                        wceVar2 = wceVar4;
                        z = false;
                        wceVar2.w(false);
                    } else {
                        if (!z7jVar2.equals(q600.f)) {
                            throw yjx.p(wceVar, -914081991, false);
                        }
                        wceVar.F0(1729238372);
                        wce wceVar5 = wceVar;
                        function4 = function3;
                        ss4.i.k(new bpy(com.alltrails.alltrails.R.string.network_connection_required_title), new tb60(new bpy(com.alltrails.alltrails.R.string.got_it), function4), null, new bpy(com.alltrails.alltrails.R.string.network_connection_required_text), zvz.e, null, null, null, wceVar5, 24576, 228);
                        wceVar2 = wceVar5;
                        z = false;
                        wceVar2.w(false);
                    }
                    wceVar2.w(z);
                }
                function4 = function3;
                wceVar2.w(z);
            } else {
                z7jVar2 = z7jVar;
                function4 = function3;
                wceVar.F0(1730049177);
                if (zi00Var2 != null && (ag9Var2 = zi00Var2.a) != null) {
                    num = ag9Var2.a;
                }
                bpy bpyVar3 = new bpy(num == null ? com.alltrails.alltrails.R.string.trail_difficulty_button_add_your_rating : com.alltrails.alltrails.R.string.trail_difficulty_button_change_your_rating);
                e78.d(wceVar, phw.g(l7lVar, f3));
                wce wceVar6 = wceVar;
                jy9.r.y(bpyVar3, bpyVar3, function1, o41.O(phw.e(l7lVar, 1.0f)), null, false, false, null, null, 0, 0, wceVar6, (i2 >> 3) & 896, 4080);
                wceVar2 = wceVar6;
                jwo.t(l7lVar, f3, wceVar2, false);
            }
            wceVar2.w(true);
        } else {
            str2 = str;
            function4 = function3;
            qa5Var2 = qa5Var;
            z7jVar2 = z7jVar;
            function5 = function0;
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ff(str2, qa5Var2, function5, function1, z7jVar2, zi00Var, function2, function4, i, (byte) 11);
        }
    }

    public static final void y(c020 c020Var, Function0 function0, Function0 function1, o7l o7lVar, rk5 rk5Var, int i) {
        Function0 function2;
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1575574287);
        int i2 = (wceVar.j(c020Var) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 32 : 16;
        } else {
            function2 = function0;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar.h(o7lVar2) ? 2048 : 1024;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 >> 3;
            dl5.m(function2, o7lVar2, null, null, null, null, 0L, null, wceVar, (i3 & 14) | ((i2 >> 6) & SyslogConstants.LOG_ALERT), 252);
            fz10.b(c020Var, function1, wceVar, (i2 & 14) | 8 | (i3 & SyslogConstants.LOG_ALERT));
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yz1((Object) c020Var, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 14);
        }
    }

    public static final v410 z(sc20 sc20Var) {
        sc20Var.getClass();
        int i = o410.a[sc20Var.ordinal()];
        if (i == 1) {
            return v410.INV;
        }
        if (i == 2) {
            return v410.IN;
        }
        if (i == 3) {
            return v410.OUT;
        }
        k530.a();
        return null;
    }
}
