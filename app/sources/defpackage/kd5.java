package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mapbox.geojson.Point;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ImageHolder;
import com.mapbox.maps.MapController;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.plugin.InvalidPluginConfigurationException;
import com.mapbox.maps.plugin.compass.generated.CompassSettings;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kd5 implements mm20, grj, n8i {
    public final Function1 b;
    public final ValueAnimator c;
    public jd5 d;
    public MapboxMap e;
    public double f;
    public m04 g;
    public boolean h;
    public CompassSettings i;
    public final CopyOnWriteArraySet j;

    public kd5() {
        ja1 ja1Var = ja1.t;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.getClass();
        this.b = ja1Var;
        this.c = valueAnimatorOfFloat;
        Unit unit = Unit.a;
        this.i = new CompassSettings(true, 8388661, 4.0f, 4.0f, 4.0f, 4.0f, 1.0f, 0.0f, true, true, true, null);
        this.j = new CopyOnWriteArraySet();
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setStartDelay(500L);
        valueAnimatorOfFloat.addListener(new t04(this, (byte) 1));
        valueAnimatorOfFloat.addUpdateListener(new n04(this, (byte) 1));
    }

    public final boolean a() {
        if (!this.i.k) {
            return false;
        }
        jd5 jd5Var = this.d;
        if (jd5Var == null) {
            Intrinsics.l("compassView");
            throw null;
        }
        if (Math.abs(jd5Var.getCompassRotation()) >= 359.0d) {
            return true;
        }
        jd5 jd5Var2 = this.d;
        if (jd5Var2 != null) {
            return ((double) Math.abs(jd5Var2.getCompassRotation())) <= 1.0d;
        }
        Intrinsics.l("compassView");
        throw null;
    }

    @Override // defpackage.mm20
    public final void b(View view) {
        view.getClass();
        jd5 jd5Var = view instanceof jd5 ? (jd5) view : null;
        if (jd5Var == null) {
            k530.l("The provided view needs to implement CompassContract.CompassView");
        } else {
            this.d = jd5Var;
            e(false);
        }
    }

    @Override // defpackage.d9k
    public final void c() {
        this.j.clear();
        this.c.cancel();
        jd5 jd5Var = this.d;
        if (jd5Var != null) {
            jd5Var.setCompassEnabled(false);
        } else {
            Intrinsics.l("compassView");
            throw null;
        }
    }

    public final void d(double d) {
        this.f = d;
        jd5 jd5Var = this.d;
        if (jd5Var == null) {
            Intrinsics.l("compassView");
            throw null;
        }
        jd5Var.setCompassRotation(-((float) d));
        e(true);
    }

    public final void e(boolean z) {
        jd5 jd5Var = this.d;
        if (jd5Var == null) {
            Intrinsics.l("compassView");
            throw null;
        }
        if (jd5Var.isEnabled()) {
            boolean zA = a();
            ValueAnimator valueAnimator = this.c;
            if (!zA) {
                this.h = false;
                valueAnimator.cancel();
                jd5 jd5Var2 = this.d;
                if (jd5Var2 == null) {
                    Intrinsics.l("compassView");
                    throw null;
                }
                jd5Var2.setCompassVisible(true);
                jd5 jd5Var3 = this.d;
                if (jd5Var3 != null) {
                    jd5Var3.setCompassAlpha(this.i.h);
                    return;
                } else {
                    Intrinsics.l("compassView");
                    throw null;
                }
            }
            if (this.h) {
                return;
            }
            this.h = true;
            if (z) {
                valueAnimator.start();
                return;
            }
            jd5 jd5Var4 = this.d;
            if (jd5Var4 == null) {
                Intrinsics.l("compassView");
                throw null;
            }
            jd5Var4.setCompassVisible(false);
            jd5 jd5Var5 = this.d;
            if (jd5Var5 != null) {
                jd5Var5.setCompassAlpha(0.0f);
            } else {
                Intrinsics.l("compassView");
                throw null;
            }
        }
    }

    @Override // defpackage.grj
    public final void f(Point point, EdgeInsets edgeInsets, double d, double d2, double d3) {
        point.getClass();
        edgeInsets.getClass();
        d(d3);
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) throws InvalidPluginConfigurationException {
        MapboxMap mapboxMap = (MapboxMap) xs2Var.c;
        this.e = mapboxMap;
        if (mapboxMap == null) {
            Intrinsics.l("mapCameraManager");
            throw null;
        }
        this.f = mapboxMap.getCameraState().getBearing();
        m04 m04Var = (m04) ((MapController) xs2Var.g).getPlugin("MAPBOX_CAMERA_PLUGIN_ID");
        if (m04Var == null) {
            throw new InvalidPluginConfigurationException();
        }
        this.g = m04Var;
    }

    @Override // defpackage.mm20
    public final View i(MapView mapView, AttributeSet attributeSet, float f) {
        Context context = mapView.getContext();
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, wvr.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        try {
            CompassSettings compassSettingsC = eo1.c(new xb2(typedArrayObtainStyledAttributes, f, (byte) 1));
            typedArrayObtainStyledAttributes.recycle();
            this.i = compassSettingsC;
            Context context2 = mapView.getContext();
            context2.getClass();
            Object objInvoke = this.b.invoke(context2);
            jd5 jd5Var = (jd5) objInvoke;
            jd5Var.getClass();
            jd5Var.e = this;
            return (View) objInvoke;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // defpackage.d9k
    public final void initialize() {
        int iIntValue;
        CompassSettings compassSettings = this.i;
        boolean z = compassSettings.b;
        this.i = new CompassSettings(z, compassSettings.c, compassSettings.d, compassSettings.e, compassSettings.f, compassSettings.g, compassSettings.h, compassSettings.i, compassSettings.j, compassSettings.k, compassSettings.l, compassSettings.m);
        jd5 jd5Var = this.d;
        if (jd5Var == null) {
            Intrinsics.l("compassView");
            throw null;
        }
        jd5Var.setCompassEnabled(z);
        d(this.f);
        if (!z || a()) {
            jd5 jd5Var2 = this.d;
            if (jd5Var2 == null) {
                Intrinsics.l("compassView");
                throw null;
            }
            jd5Var2.setCompassAlpha(0.0f);
            jd5 jd5Var3 = this.d;
            if (jd5Var3 == null) {
                Intrinsics.l("compassView");
                throw null;
            }
            jd5Var3.setCompassVisible(false);
        } else {
            jd5 jd5Var4 = this.d;
            if (jd5Var4 == null) {
                Intrinsics.l("compassView");
                throw null;
            }
            jd5Var4.setCompassAlpha(this.i.h);
            jd5 jd5Var5 = this.d;
            if (jd5Var5 == null) {
                Intrinsics.l("compassView");
                throw null;
            }
            jd5Var5.setCompassVisible(true);
        }
        jd5 jd5Var6 = this.d;
        if (jd5Var6 == null) {
            Intrinsics.l("compassView");
            throw null;
        }
        jd5Var6.setCompassGravity(this.i.c);
        ImageHolder imageHolder = this.i.m;
        if (imageHolder != null) {
            Context context = jd5Var6.getContext();
            Bitmap bitmap = imageHolder.getBitmap();
            if (bitmap != null) {
                jd5Var6.setCompassImage(new BitmapDrawable(context.getResources(), bitmap));
            }
            Integer drawableId = imageHolder.getDrawableId();
            if (drawableId != null && (iIntValue = drawableId.intValue()) != -1) {
                Drawable drawableQ = cn1.Q(context, iIntValue);
                drawableQ.getClass();
                jd5Var6.setCompassImage(drawableQ);
            }
        }
        jd5Var6.setCompassRotation(this.i.i);
        jd5Var6.setCompassEnabled(this.i.b);
        jd5Var6.setCompassAlpha(this.i.h);
        CompassSettings compassSettings2 = this.i;
        int i = (int) compassSettings2.d;
        int i2 = (int) compassSettings2.e;
        int i3 = (int) compassSettings2.f;
        int i4 = (int) compassSettings2.g;
        ViewGroup.LayoutParams layoutParams = jd5Var6.getLayoutParams();
        layoutParams.getClass();
        ((FrameLayout.LayoutParams) layoutParams).setMargins(i, i2, i3, i4);
        d(this.f);
        jd5Var6.requestLayout();
    }

    @Override // defpackage.n8i
    public final void onStart() {
        d(this.f);
    }

    @Override // defpackage.n8i
    public final void onStop() {
        this.c.cancel();
    }
}
