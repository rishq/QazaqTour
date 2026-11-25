package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraAnimationHint;
import com.mapbox.maps.CameraAnimationHintStage;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MercatorCoordinate;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Size;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.CameraOptionsUtils;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z04 implements m04, grj {
    public static final /* synthetic */ dgh[] z;
    public vpf d;
    public xs2 t;
    public MapboxMap u;
    public MapboxMap v;
    public j14 x;
    public final HashSet b = new HashSet();
    public final LinkedHashSet c = new LinkedHashSet();
    public final CopyOnWriteArraySet e = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet f = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet g = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet h = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet i = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet j = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();
    public final List l = iz4.j(Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(0.75f), Float.valueOf(1.0f));
    public final u04 m = new u04(this, (byte) 0);
    public final u04 n = new u04(this, (byte) 1);
    public final u04 o = new u04(this, (byte) 2);
    public final u04 p = new u04(this, (byte) 3);
    public final u04 q = new u04(this, (byte) 4);
    public final u04 r = new u04(this, (byte) 5);
    public final CameraOptions.Builder s = new CameraOptions.Builder();
    public final hw w = new hw(this, 12);
    public final bc y = new bc(this, (byte) 1);

    static {
        khl khlVar = new khl(z04.class, "center", "getCenter()Lcom/mapbox/geojson/Point;", 0);
        uos uosVar = tos.a;
        z = new dgh[]{uosVar.f(khlVar), rr4.c(z04.class, "zoom", "getZoom()Ljava/lang/Double;", 0, uosVar), rr4.c(z04.class, "padding", "getPadding()Lcom/mapbox/maps/EdgeInsets;", 0, uosVar), rr4.c(z04.class, LinkHeader.Parameters.Anchor, "getAnchor()Lcom/mapbox/maps/ScreenCoordinate;", 0, uosVar), rr4.c(z04.class, "bearing", "getBearing()Ljava/lang/Double;", 0, uosVar), rr4.c(z04.class, "pitch", "getPitch()Ljava/lang/Double;", 0, uosVar)};
    }

    public final void a(List list) {
        vpf vpfVar;
        list.getClass();
        for (e14 e14Var : new HashSet(this.b)) {
            if (!CollectionsKt.O(e14Var.c, list)) {
                AnimationThreadController.INSTANCE.postOnAnimatorThread(new q04(e14Var, (byte) 0));
            }
        }
        List list2 = list;
        vpf vpfVar2 = this.d;
        if (CollectionsKt.O(vpfVar2 != null ? vpfVar2.a : null, list2) || (vpfVar = this.d) == null) {
            return;
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new v91(vpfVar, (byte) 2));
    }

    @Override // defpackage.d9k
    public final void c() {
        HashSet hashSet = this.b;
        Object[] array = hashSet.toArray(new e14[0]);
        array.getClass();
        e14[] e14VarArr = (e14[]) array;
        bb20.M0(this, (ValueAnimator[]) Arrays.copyOf(e14VarArr, e14VarArr.length));
        vpf vpfVar = this.d;
        if (vpfVar != null) {
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new v91(vpfVar, (byte) 2));
        }
        this.e.clear();
        this.f.clear();
        this.i.clear();
        this.j.clear();
        this.h.clear();
        this.g.clear();
        this.k.clear();
        hashSet.clear();
    }

    public final Cancelable d(CameraOptions cameraOptions, soj sojVar, AnimatorListenerAdapter animatorListenerAdapter) {
        cameraOptions.getClass();
        byte b = 0;
        if (CameraOptionsUtils.isEmpty(cameraOptions)) {
            MapboxLogger.logW("Mbgl-CameraManager", "No-op easeTo camera high-level animation as CameraOptions.isEmpty == true.");
            return new o04(b);
        }
        j14 j14Var = this.x;
        if (j14Var == null) {
            Intrinsics.l("cameraAnimationsFactory");
            throw null;
        }
        HashMap map = j14.e;
        ArrayList<ValueAnimator> arrayList = new ArrayList();
        CameraState cameraState = j14Var.c.getCameraState();
        Point center = cameraOptions.getCenter();
        if (center != null) {
            Object[] objArrCopyOf = Arrays.copyOf(new Point[]{center}, 1);
            Point center2 = cameraState.getCenter();
            center2.getClass();
            Unit unit = Unit.a;
            arrayList.add(new f24(new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), center2, null), (Function1) map.get(g14.CENTER)));
        }
        ScreenCoordinate anchor = cameraOptions.getAnchor();
        if (anchor != null) {
            Object[] objArrCopyOf2 = Arrays.copyOf(new ScreenCoordinate[]{anchor}, 1);
            arrayList.add(new j04(new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), anchor, null), (Function1) map.get(g14.ANCHOR)));
        }
        Double bearing = cameraOptions.getBearing();
        if (bearing != null) {
            Object[] objArrCopyOf3 = Arrays.copyOf(new Double[]{bearing}, 1);
            arrayList.add(new k14(new f14(Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length), Double.valueOf(cameraState.getBearing()), null), (Function1) map.get(g14.BEARING)));
        }
        EdgeInsets padding = cameraOptions.getPadding();
        if (padding != null) {
            Object[] objArrCopyOf4 = Arrays.copyOf(new EdgeInsets[]{padding}, 1);
            EdgeInsets padding2 = cameraState.getPadding();
            padding2.getClass();
            arrayList.add(new g44(new f14(Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length), padding2, null), (Function1) map.get(g14.PADDING)));
        }
        Double pitch = cameraOptions.getPitch();
        if (pitch != null) {
            Object[] objArrCopyOf5 = Arrays.copyOf(new Double[]{pitch}, 1);
            arrayList.add(new i44(new f14(Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length), Double.valueOf(cameraState.getPitch()), null), (Function1) map.get(g14.PITCH)));
        }
        Double zoom = cameraOptions.getZoom();
        if (zoom != null) {
            Object[] objArrCopyOf6 = Arrays.copyOf(new Double[]{zoom}, 1);
            arrayList.add(new r54(new f14(Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length), Double.valueOf(cameraState.getZoom()), null), (Function1) map.get(g14.ZOOM)));
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        for (ValueAnimator valueAnimator : arrayList) {
            valueAnimator.getClass();
            arrayList2.add((e14) valueAnimator);
        }
        Object[] array = arrayList2.toArray(new e14[0]);
        array.getClass();
        return m((e14[]) array, sojVar, animatorListenerAdapter);
    }

    public final Cancelable e(CameraOptions cameraOptions, soj sojVar, Animator.AnimatorListener animatorListener) {
        double dMax;
        cameraOptions.getClass();
        if (CameraOptionsUtils.isEmpty(cameraOptions)) {
            MapboxLogger.logW("Mbgl-CameraManager", "No-op flyTo camera high-level animation as CameraOptions.isEmpty == true.");
            return new k54();
        }
        final j14 j14Var = this.x;
        if (j14Var == null) {
            Intrinsics.l("cameraAnimationsFactory");
            throw null;
        }
        kbc kbcVar = j14.d;
        MapboxMap mapboxMap = j14Var.a;
        MapboxMap mapboxMap2 = j14Var.b;
        MapboxMap mapboxMap3 = j14Var.c;
        CameraState cameraState = mapboxMap3.getCameraState();
        EdgeInsets padding = cameraState.getPadding();
        padding.getClass();
        EdgeInsets padding2 = cameraOptions.getPadding();
        if (padding2 == null) {
            padding2 = padding;
        }
        Point center = cameraOptions.getCenter();
        if (center == null) {
            center = cameraState.getCenter();
        }
        center.getClass();
        Point pointG0 = j740.g0(center);
        Double zoom = cameraOptions.getZoom();
        if (zoom == null) {
            zoom = Double.valueOf(cameraState.getZoom());
        }
        double dDoubleValue = zoom.doubleValue();
        Double bearing = cameraOptions.getBearing();
        if (bearing == null) {
            bearing = Double.valueOf(cameraState.getBearing());
        }
        double dDoubleValue2 = bearing.doubleValue();
        double pitch = cameraState.getPitch();
        Double pitch2 = cameraOptions.getPitch();
        if (pitch2 == null) {
            pitch2 = Double.valueOf(pitch);
        }
        double dDoubleValue3 = pitch2.doubleValue();
        double bearing2 = cameraState.getBearing();
        final double dPow = Math.pow(2.0d, cameraState.getZoom());
        double dLog = Math.log(dPow) / c76.b;
        double dB = ixr.b(dDoubleValue, mapboxMap3.getBounds().getMinZoom(), mapboxMap3.getBounds().getMaxZoom());
        Point center2 = cameraState.getCenter();
        center2.getClass();
        Point pointE0 = j740.e0(j740.g0(center2), pointG0);
        final MercatorCoordinate mercatorCoordinateProject = mapboxMap2.project(pointE0, dPow);
        final MercatorCoordinate mercatorCoordinateProject2 = mapboxMap2.project(pointG0, dPow);
        Size size = mapboxMap.getSize();
        float pixelRatio = mapboxMap.getMapOptions().getPixelRatio();
        if (size.getWidth() == padding2.getRight() + padding2.getLeft() || size.getHeight() == padding2.getTop() + padding2.getBottom()) {
            double d = pixelRatio;
            dMax = Math.max(((double) size.getWidth()) / d, ((double) size.getHeight()) / d);
        } else {
            double d2 = pixelRatio;
            dMax = Math.max(((((double) size.getWidth()) - padding2.getLeft()) - padding2.getRight()) / d2, ((((double) size.getHeight()) - padding2.getTop()) - padding2.getBottom()) / d2);
        }
        final double d3 = dMax;
        double dPow2 = d3 / Math.pow(2.0d, dB - dLog);
        mercatorCoordinateProject2.getClass();
        mercatorCoordinateProject.getClass();
        final double dHypot = Math.hypot(new ScreenCoordinate(mercatorCoordinateProject2.getX() - mercatorCoordinateProject.getX(), mercatorCoordinateProject2.getY() - mercatorCoordinateProject.getY()).getX(), new ScreenCoordinate(mercatorCoordinateProject2.getX() - mercatorCoordinateProject.getX(), mercatorCoordinateProject2.getY() - mercatorCoordinateProject.getY()).getY());
        final double dA = dHypot == 0.0d ? Double.POSITIVE_INFINITY : j14.a(dPow2, d3, dHypot, 0);
        double dA2 = dHypot != 0.0d ? j14.a(dPow2, d3, dHypot, 1) : Double.POSITIVE_INFINITY;
        final boolean z2 = Math.abs(dHypot) < 1.0E-6d || Double.isInfinite(dA) || Double.isInfinite(dA2);
        final double dAbs = (z2 ? Math.abs(Math.log(dPow2 / d3)) : dA2 - dA) / 1.42d;
        EdgeInsets edgeInsets = padding2;
        TypeEvaluator typeEvaluator = new TypeEvaluator() { // from class: h14
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj, Object obj2) {
                double dTanh;
                if (Float.isNaN(f)) {
                    f = 0.0f;
                }
                double d4 = ((double) f) * dAbs;
                if (f == 1.0f) {
                    dTanh = 1.0d;
                } else if (z2) {
                    dTanh = 0.0d;
                } else {
                    double d5 = dA;
                    dTanh = ((((Math.tanh((1.42d * d4) + d5) * Math.cosh(d5)) - Math.sinh(d5)) * d3) / 2.0164d) / dHypot;
                }
                MercatorCoordinate mercatorCoordinate = mercatorCoordinateProject;
                double x = mercatorCoordinate.getX();
                MercatorCoordinate mercatorCoordinate2 = mercatorCoordinateProject2;
                return j14Var.b.unproject(new MercatorCoordinate(((mercatorCoordinate2.getX() - mercatorCoordinate.getX()) * dTanh) + x, ((mercatorCoordinate2.getY() - mercatorCoordinate.getY()) * dTanh) + mercatorCoordinate.getY()), dPow);
            }
        };
        Object[] objArrCopyOf = Arrays.copyOf(new Point[]{pointG0}, 1);
        Unit unit = Unit.a;
        f14 f14Var = new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), pointE0, null);
        HashMap map = j14.e;
        f24 f24Var = new f24(typeEvaluator, f14Var, (Function1) map.get(g14.CENTER));
        i14 i14Var = new i14(dAbs, j14Var, dLog, z2, dPow2, d3, dA);
        Object[] objArrCopyOf2 = Arrays.copyOf(new Double[]{Double.valueOf(dB)}, 1);
        ArrayList arrayListL = iz4.l(f24Var, new r54(i14Var, new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), Double.valueOf(dLog), null), (Function1) map.get(g14.ZOOM)));
        if (dDoubleValue2 != bearing2) {
            Object[] objArrCopyOf3 = Arrays.copyOf(new Double[]{Double.valueOf(dDoubleValue2)}, 1);
            arrayListL.add(new k14(new f14(Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length), Double.valueOf(bearing2), null), (Function1) map.get(g14.BEARING)));
        }
        if (dDoubleValue3 != pitch) {
            Object[] objArrCopyOf4 = Arrays.copyOf(new Double[]{Double.valueOf(dDoubleValue3)}, 1);
            arrayListL.add(new i44(new f14(Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length), Double.valueOf(pitch), null), (Function1) map.get(g14.PITCH)));
        }
        if (!edgeInsets.equals(padding)) {
            Object[] objArrCopyOf5 = Arrays.copyOf(new EdgeInsets[]{edgeInsets}, 1);
            arrayListL.add(new g44(new f14(Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length), padding, null), (Function1) map.get(g14.PADDING)));
        }
        Object[] array = arrayListL.toArray(new e14[0]);
        array.getClass();
        return m((e14[]) array, sojVar, animatorListener);
    }

    @Override // defpackage.grj
    public final void f(Point point, EdgeInsets edgeInsets, double d, double d2, double d3) {
        point.getClass();
        edgeInsets.getClass();
        Double dValueOf = Double.valueOf(d3);
        dgh[] dghVarArr = z;
        this.q.setValue(this, dghVarArr[4], dValueOf);
        this.m.setValue(this, dghVarArr[0], point);
        this.o.setValue(this, dghVarArr[2], edgeInsets);
        Double dValueOf2 = Double.valueOf(d2);
        this.r.setValue(this, dghVarArr[5], dValueOf2);
        Double dValueOf3 = Double.valueOf(d);
        this.n.setValue(this, dghVarArr[1], dValueOf3);
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        this.t = xs2Var;
        this.u = (MapboxMap) xs2Var.c;
        this.v = (MapboxMap) xs2Var.e;
        xs2 xs2Var2 = this.t;
        if (xs2Var2 != null) {
            this.x = new j14(xs2Var2);
        } else {
            Intrinsics.l("mapDelegateProvider");
            throw null;
        }
    }

    public final ScreenCoordinate h() {
        return (ScreenCoordinate) this.p.getValue(this, z[3]);
    }

    public final void j(ValueAnimator... valueAnimatorArr) {
        if (valueAnimatorArr.length == 0) {
            MapboxLogger.logW("Mbgl-CameraManager", "No-op playAnimatorsTogether() as no animators are passed");
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            if (valueAnimator instanceof e14) {
                e14 e14Var = (e14) valueAnimator;
                e14Var.l = true;
                if (e14Var.c == null) {
                    e14Var.c = "Maps-CameraInternal";
                }
                arrayList.add(valueAnimator);
            } else {
                MapboxLogger.logW("Mbgl-CameraManager", "All animators must be CameraAnimator's to be played together!");
            }
        }
        Object[] array = arrayList.toArray(new e14[0]);
        array.getClass();
        e14[] e14VarArr = (e14[]) array;
        k((ValueAnimator[]) Arrays.copyOf(e14VarArr, e14VarArr.length));
        AnimatorSet animatorSet = new AnimatorSet();
        Object[] array2 = arrayList.toArray(new e14[0]);
        array2.getClass();
        e14[] e14VarArr2 = (e14[]) array2;
        animatorSet.playTogether((Animator[]) Arrays.copyOf(e14VarArr2, e14VarArr2.length));
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new hw(animatorSet, HttpConstants.CR));
    }

    public final void k(ValueAnimator... valueAnimatorArr) {
        AnimationThreadController.INSTANCE.postOnMainThread(new nc0(valueAnimatorArr, this, (byte) 3));
    }

    public final void l(ScreenCoordinate screenCoordinate) {
        this.p.setValue(this, z[3], screenCoordinate);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0287  */
    /* JADX WARN: Code duplicated, block: B:118:0x028b  */
    /* JADX WARN: Code duplicated, block: B:119:0x028f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0299  */
    /* JADX WARN: Code duplicated, block: B:124:0x029c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.mapbox.maps.CameraOptions$Builder] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v17, types: [com.mapbox.maps.CameraOptions$Builder] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.mapbox.geojson.Point, com.mapbox.maps.EdgeInsets, com.mapbox.maps.ScreenCoordinate, java.lang.Double] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final Cancelable m(e14[] e14VarArr, soj sojVar, Animator.AnimatorListener animatorListener) {
        boolean z2;
        ?? r8;
        long totalDuration;
        ?? r18;
        CameraAnimationHint cameraAnimationHintBuild;
        boolean z3;
        ?? Evaluate;
        ?? r9;
        MapboxMap mapboxMap;
        TimeInterpolator timeInterpolator;
        Long l;
        Long l2;
        if (e14VarArr.length == 0) {
            MapboxLogger.logW("Mbgl-CameraManager", "No-op camera high-level animation as CameraOptions are empty.");
            return new k54();
        }
        int length = e14VarArr.length;
        byte b = 0;
        int i = 0;
        while (true) {
            z2 = true;
            r8 = 0;
            String str = null;
            if (i >= length) {
                break;
            }
            e14 e14Var = e14VarArr[i];
            e14Var.l = true;
            if (sojVar != null) {
                str = sojVar.a;
            }
            e14Var.c = str;
            i++;
        }
        vpf vpfVar = this.d;
        if (vpfVar != null) {
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new v91(vpfVar, (byte) 2));
        }
        k((ValueAnimator[]) Arrays.copyOf(e14VarArr, e14VarArr.length));
        AnimatorSet animatorSet = new AnimatorSet();
        if (sojVar != null && (l2 = sojVar.b) != null) {
            animatorSet.setDuration(l2.longValue());
        }
        if (sojVar != null && (l = sojVar.c) != null) {
            animatorSet.setStartDelay(l.longValue());
        }
        if (sojVar != null && (timeInterpolator = sojVar.d) != null) {
            animatorSet.setInterpolator(timeInterpolator);
        }
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new w04(animatorSet, this, animatorListener, b));
        animatorSet.playTogether((Animator[]) Arrays.copyOf(e14VarArr, e14VarArr.length));
        List list = this.l;
        list.getClass();
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        childAnimations.getClass();
        ArrayList<e14> arrayList = new ArrayList();
        for (Object obj : childAnimations) {
            if (obj instanceof e14) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() != animatorSet.getChildAnimations().size()) {
            MapboxLogger.logW("Mbgl-CameraManager", "Incompatible animators: all should be instances of CameraAnimator");
        } else if (animatorSet.getStartDelay() != 0) {
            MapboxLogger.logW("Mbgl-CameraManager", "AnimatorSets with non-zero startDelay are not supported.");
        } else {
            if (!animatorSet.getChildAnimations().isEmpty()) {
                if (animatorSet.getDuration() >= 0) {
                    totalDuration = animatorSet.getDuration();
                } else {
                    Iterator it = arrayList.iterator();
                    if (!it.hasNext()) {
                        ea20.f();
                        return null;
                    }
                    totalDuration = ((e14) it.next()).getTotalDuration();
                    while (it.hasNext()) {
                        long totalDuration2 = ((e14) it.next()).getTotalDuration();
                        if (totalDuration < totalDuration2) {
                            totalDuration = totalDuration2;
                        }
                    }
                }
                if (!arrayList.isEmpty() && totalDuration != 0) {
                    if (totalDuration == -1) {
                        r18 = 0;
                        MapboxLogger.logW("Mbgl-CameraManager", "Animators with infinite duration are not supported. Please use finite duration for all animators.");
                        cameraAnimationHintBuild = null;
                    } else {
                        if (!arrayList.isEmpty()) {
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (((e14) it2.next()).getDuration() == -1) {
                                        r18 = 0;
                                        MapboxLogger.logW("Mbgl-CameraManager", "Animators with infinite duration are not supported. Please use finite duration for all animators.");
                                        cameraAnimationHintBuild = null;
                                    }
                                }
                            }
                        }
                        CameraOptions.Builder builder = new CameraOptions.Builder();
                        List list2 = list;
                        int i2 = 10;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                        Iterator it3 = list2.iterator();
                        ?? r6 = builder;
                        while (it3.hasNext()) {
                            float fFloatValue = ((Number) it3.next()).floatValue();
                            r6.center(r8);
                            r6.padding(r8);
                            r6.anchor(r8);
                            r6.zoom(r8);
                            r6.bearing(r8);
                            r6.pitch(r8);
                            ?? r19 = r8;
                            ArrayList arrayList3 = new ArrayList(jz4.q(i2, arrayList));
                            ?? r7 = r6;
                            for (e14 e14Var2 : arrayList) {
                                ?? r24 = r7;
                                try {
                                    long duration = e14Var2.getDuration();
                                    float fC = duration <= 0 ? 1.0f : ixr.c(((totalDuration * fFloatValue) - e14Var2.getStartDelay()) / duration, 0.0f, 1.0f);
                                    try {
                                        Object[] objArr = e14Var2.e;
                                        z3 = true;
                                        try {
                                            if (objArr.length == 1) {
                                                try {
                                                    Object obj2 = e14Var2.d;
                                                    ?? r5 = obj2;
                                                    if (obj2 != null) {
                                                        if (obj2 == null) {
                                                            r5 = r19;
                                                        }
                                                        if (r5 != 0) {
                                                            Evaluate = e14Var2.b.evaluate(e14Var2.getInterpolator().getInterpolation(fC), r5, w52.J(objArr));
                                                        } else {
                                                            k530.o("Could not resolve start value for animator");
                                                        }
                                                        isg.g0(e14Var2, Evaluate, r24);
                                                        ArrayList arrayList4 = arrayList3;
                                                        arrayList4.add(Unit.a);
                                                        arrayList3 = arrayList4;
                                                        z2 = z3;
                                                        r7 = r24;
                                                    } else {
                                                        k530.o("getAnimatedValueAt() is only supported for animators with a startValue or a non-null current camera state must be provided.");
                                                    }
                                                } catch (UnsupportedOperationException e) {
                                                    e = e;
                                                    r24 = r24;
                                                    MapboxLogger.logW("Mbgl-CameraManager", "Unable to calculate animated value ahead of time for " + e14Var2.k().name() + ": " + e.getMessage());
                                                    ArrayList arrayList5 = arrayList3;
                                                    arrayList5.add(Unit.a);
                                                    arrayList3 = arrayList5;
                                                    z2 = z3;
                                                    r7 = r24;
                                                }
                                            } else {
                                                k530.o("getAnimatedValueAt() is only supported for single target animations.");
                                            }
                                            isg.g0(e14Var2, Evaluate, r24);
                                        } catch (UnsupportedOperationException e2) {
                                            e = e2;
                                            MapboxLogger.logW("Mbgl-CameraManager", "Unable to calculate animated value ahead of time for " + e14Var2.k().name() + ": " + e.getMessage());
                                        }
                                        Evaluate = r19;
                                    } catch (UnsupportedOperationException e3) {
                                        e = e3;
                                        r24 = r24;
                                        z3 = true;
                                    }
                                } catch (UnsupportedOperationException e4) {
                                    e = e4;
                                    r24 = r24;
                                    z3 = z2;
                                    arrayList3 = arrayList3;
                                }
                                ArrayList arrayList6 = arrayList3;
                                arrayList6.add(Unit.a);
                                arrayList3 = arrayList6;
                                z2 = z3;
                                r7 = r24;
                            }
                            ?? r10 = r7;
                            arrayList2.add(new CameraAnimationHintStage.Builder().camera(r10.build()).progress((long) (totalDuration * fFloatValue)).build());
                            z2 = z2;
                            r8 = r19;
                            i2 = 10;
                            r6 = r10;
                        }
                        r18 = r8;
                        cameraAnimationHintBuild = new CameraAnimationHint.Builder().stages(arrayList2).build();
                    }
                }
                if (cameraAnimationHintBuild != null) {
                    mapboxMap = this.v;
                    if (mapboxMap != null) {
                        Intrinsics.l("mapTransformDelegate");
                        throw r18;
                    }
                    mapboxMap.setCameraAnimationHint(cameraAnimationHintBuild);
                }
                if (sojVar != null) {
                    r9 = sojVar.a;
                } else {
                    r9 = r18;
                }
                vpf vpfVar2 = new vpf(r9, animatorSet);
                this.d = vpfVar2;
                AnimationThreadController.INSTANCE.postOnAnimatorThread(new v04(vpfVar2, (byte) 0));
                return vpfVar2;
            }
            MapboxLogger.logW("Mbgl-CameraManager", "AnimatorSet has no child animations.");
        }
        cameraAnimationHintBuild = null;
        r18 = 0;
        if (cameraAnimationHintBuild != null) {
            mapboxMap = this.v;
            if (mapboxMap != null) {
                Intrinsics.l("mapTransformDelegate");
                throw r18;
            }
            mapboxMap.setCameraAnimationHint(cameraAnimationHintBuild);
        }
        if (sojVar != null) {
            r9 = sojVar.a;
        } else {
            r9 = r18;
        }
        vpf vpfVar3 = new vpf(r9, animatorSet);
        this.d = vpfVar3;
        AnimationThreadController.INSTANCE.postOnAnimatorThread(new v04(vpfVar3, (byte) 0));
        return vpfVar3;
    }

    @Override // defpackage.d9k
    public final void initialize() {
    }
}
