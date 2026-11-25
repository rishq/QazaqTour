package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import com.qazaqtour.qazaqtour.R;
import com.mapbox.common.Cancelable;
import com.mapbox.geojson.Point;
import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.DragInteraction;
import com.mapbox.maps.LongClickInteraction;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.MapboxStyleManager;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.Style;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import com.mapbox.maps.plugin.InvalidPluginConfigurationException;
import com.mapbox.maps.plugin.gestures.generated.GesturesSettings;
import com.mapbox.maps.util.CoreGesturesHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fle implements tke, bck {
    public static final soj W = new soj("Maps-Gestures", 0L, null, null);
    public float A;
    public float B;
    public double C;
    public boolean D;
    public float E;
    public double F;
    public double G;
    public ScreenCoordinate H;
    public float I;
    public float J;
    public float K;
    public double L;
    public float M;
    public ScreenCoordinate N;
    public ValueAnimator[] O;
    public ValueAnimator[] P;
    public final ArrayList Q;
    public final kbc R;
    public CoreGesturesHandler S;
    public final Handler T;
    public boolean U;
    public GesturesSettings V;
    public final Context b;
    public float c;
    public dr5 d;
    public wke e;
    public z930 f;
    public MapboxStyleManager g;
    public MapboxMap i;
    public MapboxMap j;
    public MapboxMap k;
    public m04 l;
    public ScreenCoordinate u;
    public ScreenCoordinate v;
    public ScreenCoordinate w;
    public boolean x;
    public boolean y;
    public float z;
    public final LinkedHashSet h = new LinkedHashSet();
    public final CopyOnWriteArraySet m = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet n = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet o = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet p = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet q = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet r = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet s = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet t = new CopyOnWriteArraySet();

    public fle(Context context, float f) {
        this.c = 1.0f;
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.u = screenCoordinate;
        this.v = screenCoordinate;
        this.w = screenCoordinate;
        this.x = true;
        this.Q = new ArrayList();
        this.R = new kbc((byte) 2);
        this.b = context;
        this.c = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, xvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            GesturesSettings gesturesSettingsF = oo3.f(new y31(typedArrayObtainStyledAttributes, (byte) 6));
            typedArrayObtainStyledAttributes.recycle();
            this.V = gesturesSettingsF;
            this.T = new Handler(Looper.getMainLooper());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.bck
    public final void a(Style style) {
        style.getClass();
        this.g = style;
    }

    @Override // defpackage.d9k
    public final void c() {
        this.g = null;
        LinkedHashSet linkedHashSet = this.h;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Cancelable) it.next()).cancel();
        }
        linkedHashSet.clear();
        this.m.clear();
        this.T.removeCallbacksAndMessages(null);
    }

    @Override // defpackage.ui6
    public final void d(Context context, AttributeSet attributeSet, float f) {
        context.getClass();
        dr5 dr5Var = new dr5(context, (byte) 1);
        this.d = dr5Var;
        this.f = new z930(dr5Var);
        this.c = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            GesturesSettings gesturesSettingsF = oo3.f(new y31(typedArrayObtainStyledAttributes, (byte) 6));
            typedArrayObtainStyledAttributes.recycle();
            this.V = gesturesSettingsF;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void e() {
        GesturesSettings gesturesSettings = this.V;
        if (gesturesSettings.d) {
            dr5 dr5Var = this.d;
            if (dr5Var == null) {
                Intrinsics.l("gesturesManager");
                throw null;
            }
            if (((hcl) dr5Var.h).q) {
                return;
            }
        }
        if (gesturesSettings.c || gesturesSettings.i || gesturesSettings.h) {
            dr5 dr5Var2 = this.d;
            if (dr5Var2 == null) {
                Intrinsics.l("gesturesManager");
                throw null;
            }
            if (((m2x) dr5Var2.d).q) {
                return;
            }
        }
        if (gesturesSettings.b) {
            dr5 dr5Var3 = this.d;
            if (dr5Var3 == null) {
                Intrinsics.l("gesturesManager");
                throw null;
            }
            if (((gwt) dr5Var3.e).q) {
                return;
            }
        }
        if (gesturesSettings.f) {
            dr5 dr5Var4 = this.d;
            if (dr5Var4 == null) {
                Intrinsics.l("gesturesManager");
                throw null;
            }
            if (((p9w) dr5Var4.f).q) {
                return;
            }
        }
        m04 m04Var = this.l;
        if (m04Var == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        ((z04) m04Var).a(CollectionsKt.M0(this.m));
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) throws InvalidPluginConfigurationException {
        ((MapboxMap) xs2Var.b).getStyle(new stj(new y31(this, (byte) 7), (byte) 1));
        this.i = (MapboxMap) xs2Var.e;
        this.j = (MapboxMap) xs2Var.c;
        MapboxMap mapboxMap = (MapboxMap) xs2Var.j;
        mapboxMap.getClass();
        this.k = mapboxMap;
        m04 m04Var = (m04) ((MapController) xs2Var.g).getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        if (m04Var == null) {
            throw new InvalidPluginConfigurationException();
        }
        this.l = m04Var;
        ((z04) m04Var).g.add(new uke(this));
        MapboxMap mapboxMap2 = this.i;
        if (mapboxMap2 == null) {
            Intrinsics.l("mapTransformDelegate");
            throw null;
        }
        MapboxMap mapboxMap3 = this.j;
        if (mapboxMap3 != null) {
            this.S = new CoreGesturesHandler(mapboxMap2, mapboxMap3);
        } else {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
    }

    public final ValueAnimator[] h(double d, double d2, ScreenCoordinate screenCoordinate, long j) {
        if (this.l == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        byte b = 1;
        Object[] objArrCopyOf = Arrays.copyOf(new Double[]{Double.valueOf(d2 + d)}, 1);
        f14 f14Var = new f14(Arrays.copyOf(objArrCopyOf, objArrCopyOf.length), Double.valueOf(d), "Maps-Gestures");
        kbc kbcVar = this.R;
        r54 r54Var = new r54(f14Var, new dle(kbcVar, j, (byte) 3));
        r54Var.addListener(new cle(this, (byte) 2));
        CoreGesturesHandler coreGesturesHandler = this.S;
        if (coreGesturesHandler == null) {
            Intrinsics.l("coreGesturesHandler");
            throw null;
        }
        r54Var.addListener(coreGesturesHandler.getCoreGestureAnimatorHandler());
        if (this.l == null) {
            Intrinsics.l("cameraAnimationsPlugin");
            throw null;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(new ScreenCoordinate[]{screenCoordinate}, 1);
        j04 j04Var = new j04(new f14(Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length), screenCoordinate, "Maps-Gestures"), new dle(kbcVar, j, (byte) 2));
        j04Var.addListener(new cle(this, b));
        return new ValueAnimator[]{r54Var, j04Var};
    }

    @Override // defpackage.d9k
    public final void initialize() {
        dr5 dr5Var = this.d;
        if (dr5Var == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        byte b = 1;
        byte b2 = 3;
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        hashSet.add(1);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(3);
        byte b3 = 2;
        hashSet2.add(2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add(1);
        hashSet3.add(6);
        byte b4 = 0;
        List listAsList = Arrays.asList(hashSet, hashSet2, hashSet3);
        ArrayList arrayList = (ArrayList) dr5Var.a;
        arrayList.clear();
        arrayList.addAll(listAsList);
        ((gwt) dr5Var.e).v = 3.0f;
        ((p9w) dr5Var.f).v = 45.0f;
        this.d = dr5Var;
        Context context = this.b;
        ale aleVar = new ale(this, context.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold));
        this.e = new wke(this);
        this.z = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_speed);
        this.A = context.getResources().getDimension(R.dimen.mapbox_minimum_angled_scale_speed);
        this.B = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_velocity);
        this.C = ((double) context.getResources().getDimension(R.dimen.mapbox_density_constant)) * 0.004d;
        yke ykeVar = new yke(this);
        this.I = context.getResources().getDimension(R.dimen.mapbox_minimum_scale_span_when_rotating);
        this.J = context.getResources().getDimension(R.dimen.mapbox_angular_velocity_multiplier);
        this.K = context.getResources().getDimension(R.dimen.mapbox_minimum_angular_velocity);
        this.L = ((double) context.getResources().getDimension(R.dimen.mapbox_density_constant)) * 2.2000000000000003E-4d;
        this.M = context.getResources().getDimension(R.dimen.mapbox_defaultScaleSpanSinceStartThreshold);
        xke xkeVar = new xke(this);
        zke zkeVar = new zke(this);
        ble bleVar = new ble(this);
        dr5 dr5Var2 = this.d;
        if (dr5Var2 == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        ((f2x) dr5Var2.c).h = aleVar;
        wke wkeVar = this.e;
        if (wkeVar == null) {
            Intrinsics.l("moveGestureListener");
            throw null;
        }
        ((hcl) dr5Var2.h).h = wkeVar;
        if (dr5Var2 == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        ((m2x) dr5Var2.d).h = ykeVar;
        ((gwt) dr5Var2.e).h = xkeVar;
        ((p9w) dr5Var2.f).h = zkeVar;
        ((kel) dr5Var2.g).h = bleVar;
        Cancelable cancelableAddInteraction = k().addInteraction(ClickInteraction.INSTANCE.map(new ele(this, b4)));
        LinkedHashSet linkedHashSet = this.h;
        linkedHashSet.add(cancelableAddInteraction);
        linkedHashSet.add(k().addInteraction(LongClickInteraction.INSTANCE.map(new ele(this, b))));
        linkedHashSet.add(k().addInteraction(DragInteraction.INSTANCE.invoke(new ele(this, b3), new ele(this, b2), new ele(this, (byte) 4))));
    }

    public final void j() {
        if (this.U) {
            z930 z930Var = this.f;
            if (z930Var == null) {
                Intrinsics.l("gestureState");
                throw null;
            }
            z930Var.x(oke.DoubleTap);
            this.U = false;
        }
    }

    public final l0k k() {
        MapboxMap mapboxMap = this.k;
        if (mapboxMap != null) {
            return mapboxMap;
        }
        Intrinsics.l("mapInteractionDelegate");
        throw null;
    }

    public final void l(boolean z, ScreenCoordinate screenCoordinate) {
        screenCoordinate.getClass();
        o(this.O);
        dr5 dr5Var = this.d;
        if (dr5Var == null) {
            Intrinsics.l("gesturesManager");
            throw null;
        }
        m2x m2xVar = (m2x) dr5Var.d;
        m2xVar.getClass();
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            ((n6o) it.next()).b(m2xVar);
        }
        MapboxMap mapboxMap = this.j;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        ValueAnimator[] valueAnimatorArrH = h(mapboxMap.getCameraState().getZoom(), z ? 1 : -1, screenCoordinate, 300L);
        this.O = valueAnimatorArrH;
        n(valueAnimatorArrH);
    }

    public final boolean m(ScreenCoordinate screenCoordinate) {
        String upperCase;
        MapboxStyleManager mapboxStyleManager = this.g;
        StylePropertyValue styleProjectionProperty = mapboxStyleManager != null ? mapboxStyleManager.getStyleProjectionProperty("name") : null;
        if (styleProjectionProperty == null) {
            return false;
        }
        if (styleProjectionProperty.getKind() == StylePropertyValueKind.UNDEFINED) {
            upperCase = "MERCATOR";
        } else {
            Object contents = styleProjectionProperty.getValue().getContents();
            contents.getClass();
            upperCase = ((String) contents).toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        if (!upperCase.equals("MERCATOR")) {
            return false;
        }
        MapboxMap mapboxMap = this.i;
        if (mapboxMap == null) {
            Intrinsics.l("mapTransformDelegate");
            throw null;
        }
        double height = 0.04d * ((double) mapboxMap.getSize().getHeight());
        double dMin = Math.min(10.0d, height / 2.0d);
        double x = screenCoordinate.getX();
        double d = 0.0d;
        if (Double.isNaN(x)) {
            MapboxLogger.logE("Gestures", "isPointAboveHorizon: screen coordinate x is NaN.");
            x = 0.0d;
        }
        double y = screenCoordinate.getY();
        if (Double.isNaN(y)) {
            MapboxLogger.logE("Gestures", "isPointAboveHorizon: screen coordinate y is NaN.");
        } else {
            d = y;
        }
        ScreenCoordinate screenCoordinate2 = new ScreenCoordinate(x, d - height);
        MapboxMap mapboxMap2 = this.j;
        if (mapboxMap2 == null) {
            Intrinsics.l("mapCameraManagerDelegate");
            throw null;
        }
        Point pointCoordinateForPixel = mapboxMap2.coordinateForPixel(screenCoordinate2);
        MapboxMap mapboxMap3 = this.j;
        if (mapboxMap3 != null) {
            return mapboxMap3.pixelForCoordinate(pointCoordinateForPixel).getY() >= screenCoordinate2.getY() + dMin;
        }
        Intrinsics.l("mapCameraManagerDelegate");
        throw null;
    }

    public final void n(ValueAnimator[] valueAnimatorArr) {
        byte b = 0;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            this.Q.add(valueAnimator);
        }
        Handler handler = this.T;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(new vke(this, b), 150L);
    }

    public final void o(ValueAnimator[] valueAnimatorArr) {
        if (valueAnimatorArr != null) {
            m04 m04Var = this.l;
            if (m04Var == null) {
                Intrinsics.l("cameraAnimationsPlugin");
                throw null;
            }
            bb20.M0(m04Var, (ValueAnimator[]) Arrays.copyOf(valueAnimatorArr, valueAnimatorArr.length));
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.dbk
    public final void onSizeChanged(int i, int i2) {
        this.v = new ScreenCoordinate(i / 2, i2 / 2);
        this.x = true;
    }

    public final void p(Function1 function1) {
        GesturesSettings gesturesSettings = this.V;
        gesturesSettings.getClass();
        gle gleVar = new gle();
        gleVar.a = gesturesSettings.b;
        gleVar.b = gesturesSettings.c;
        gleVar.c = gesturesSettings.d;
        gleVar.d = gesturesSettings.e;
        gleVar.e = gesturesSettings.f;
        lyu lyuVar = gesturesSettings.g;
        lyuVar.getClass();
        gleVar.f = lyuVar;
        gleVar.g = gesturesSettings.h;
        gleVar.h = gesturesSettings.i;
        gleVar.i = gesturesSettings.j;
        gleVar.j = gesturesSettings.k;
        gleVar.k = gesturesSettings.l;
        gleVar.l = gesturesSettings.m;
        gleVar.m = gesturesSettings.n;
        gleVar.n = gesturesSettings.o;
        gleVar.o = gesturesSettings.p;
        gleVar.p = gesturesSettings.q;
        gleVar.q = gesturesSettings.r;
        function1.invoke(gleVar);
        this.V = gleVar.a();
    }

    public fle(Context context, AttributeSet attributeSet, float f) {
        this.c = 1.0f;
        ScreenCoordinate screenCoordinate = new ScreenCoordinate(0.0d, 0.0d);
        this.u = screenCoordinate;
        this.v = screenCoordinate;
        this.w = screenCoordinate;
        this.x = true;
        this.Q = new ArrayList();
        this.R = new kbc((byte) 2);
        this.b = context;
        this.c = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, xvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            GesturesSettings gesturesSettingsF = oo3.f(new y31(typedArrayObtainStyledAttributes, (byte) 6));
            typedArrayObtainStyledAttributes.recycle();
            this.V = gesturesSettingsF;
            this.T = new Handler(Looper.getMainLooper());
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
