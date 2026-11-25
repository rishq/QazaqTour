package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import com.alltrails.alltrails.R;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ja1 extends unh implements Function1 {
    public static final ja1 A;
    public static final ja1 B;
    public static final ja1 C;
    public static final ja1 D;
    public static final ja1 E;
    public static final ja1 F;
    public static final ja1 G;
    public static final ja1 H;
    public static final ja1 I;
    public static final ja1 J;
    public static final ja1 K;
    public static final ja1 L;
    public static final ja1 i;
    public static final ja1 j;
    public static final ja1 k;
    public static final ja1 l;
    public static final ja1 m;
    public static final ja1 n;
    public static final ja1 o;
    public static final ja1 p;
    public static final ja1 q;
    public static final ja1 r;
    public static final ja1 s;
    public static final ja1 t;
    public static final ja1 u;
    public static final ja1 v;
    public static final ja1 w;
    public static final ja1 x;
    public static final ja1 y;
    public static final ja1 z;
    public final /* synthetic */ byte h;

    static {
        int i2 = 1;
        i = new ja1(i2, (byte) 0);
        j = new ja1(i2, (byte) 1);
        k = new ja1(i2, (byte) 2);
        l = new ja1(i2, (byte) 3);
        m = new ja1(i2, (byte) 4);
        n = new ja1(i2, (byte) 5);
        o = new ja1(i2, (byte) 6);
        p = new ja1(i2, (byte) 7);
        q = new ja1(i2, (byte) 8);
        r = new ja1(i2, (byte) 9);
        s = new ja1(i2, (byte) 10);
        t = new ja1(i2, (byte) 11);
        u = new ja1(i2, (byte) 12);
        v = new ja1(i2, HttpConstants.CR);
        w = new ja1(i2, (byte) 14);
        x = new ja1(i2, (byte) 15);
        y = new ja1(i2, (byte) 16);
        z = new ja1(i2, (byte) 17);
        A = new ja1(i2, (byte) 18);
        B = new ja1(i2, (byte) 19);
        C = new ja1(i2, (byte) 20);
        D = new ja1(i2, (byte) 21);
        E = new ja1(i2, (byte) 22);
        F = new ja1(i2, (byte) 23);
        G = new ja1(i2, (byte) 24);
        H = new ja1(i2, (byte) 25);
        I = new ja1(i2, (byte) 26);
        J = new ja1(i2, (byte) 27);
        K = new ja1(i2, (byte) 28);
        L = new ja1(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja1(int i2, byte b) {
        super(i2);
        this.h = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 2;
        switch (this.h) {
            case 0:
                ra1 ra1Var = (ra1) obj;
                ra1Var.getHandler().post(new k31(ra1Var.s, b));
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                Context context = (Context) obj;
                context.getClass();
                kc2 kc2Var = new kc2(context, null, 0);
                Resources resources = kc2Var.getResources();
                ThreadLocal threadLocal = gbt.a;
                Drawable drawable = resources.getDrawable(R.drawable.mapbox_attribution_selector, null);
                if (drawable != null) {
                    kc2Var.setImageDrawable(drawable);
                }
                kc2Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                kc2Var.setContentDescription(context.getString(R.string.mapbox_attributionsDialogTitle));
                return kc2Var;
            case 4:
                ValueAnimator valueAnimator = (ValueAnimator) obj;
                valueAnimator.getClass();
                valueAnimator.setDuration(300L);
                valueAnimator.setInterpolator(j14.d);
                return Unit.a;
            case 5:
                ValueAnimator valueAnimator2 = (ValueAnimator) obj;
                valueAnimator2.getClass();
                valueAnimator2.setDuration(300L);
                valueAnimator2.setInterpolator(j14.d);
                return Unit.a;
            case 6:
                ValueAnimator valueAnimator3 = (ValueAnimator) obj;
                valueAnimator3.getClass();
                valueAnimator3.setDuration(300L);
                valueAnimator3.setInterpolator(j14.d);
                return Unit.a;
            case 7:
                ValueAnimator valueAnimator4 = (ValueAnimator) obj;
                valueAnimator4.getClass();
                valueAnimator4.setDuration(300L);
                valueAnimator4.setInterpolator(j14.d);
                return Unit.a;
            case 8:
                ValueAnimator valueAnimator5 = (ValueAnimator) obj;
                valueAnimator5.getClass();
                valueAnimator5.setDuration(300L);
                valueAnimator5.setInterpolator(j14.d);
                return Unit.a;
            case 9:
                ValueAnimator valueAnimator6 = (ValueAnimator) obj;
                valueAnimator6.getClass();
                valueAnimator6.setDuration(300L);
                valueAnimator6.setInterpolator(j14.d);
                return Unit.a;
            case 10:
                long jB = vz4.b(((vz4) obj).a, j05.x);
                return new ze1(vz4.d(jB), vz4.h(jB), vz4.g(jB), vz4.e(jB));
            case 11:
                Context context2 = (Context) obj;
                context2.getClass();
                final jd5 jd5Var = new jd5(context2, null, 0);
                Resources resources2 = jd5Var.getResources();
                ThreadLocal threadLocal2 = gbt.a;
                Drawable drawable2 = resources2.getDrawable(2131232449, null);
                if (drawable2 != null) {
                    jd5Var.setCompassImage(drawable2);
                }
                int dimensionPixelSize = jd5Var.getResources().getDimensionPixelSize(R.dimen.compass_view_size);
                jd5Var.setLayoutParams(new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize));
                jd5Var.setOnClickListener(new View.OnClickListener() { // from class: id5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        kd5 kd5Var = jd5Var.e;
                        if (kd5Var != null) {
                            Double dValueOf = Double.valueOf(0.0d);
                            if (kd5Var.i.l) {
                                m04 m04Var = kd5Var.g;
                                if (m04Var != null) {
                                    CameraOptions cameraOptionsBuild = new CameraOptions.Builder().bearing(dValueOf).build();
                                    cameraOptionsBuild.getClass();
                                    Unit unit = Unit.a;
                                    ((z04) m04Var).e(cameraOptionsBuild, new soj("Maps-Compass", 300L, null, null), null);
                                } else {
                                    MapboxMap mapboxMap = kd5Var.e;
                                    if (mapboxMap == null) {
                                        Intrinsics.l("mapCameraManager");
                                        throw null;
                                    }
                                    CameraOptions cameraOptionsBuild2 = new CameraOptions.Builder().bearing(dValueOf).build();
                                    cameraOptionsBuild2.getClass();
                                    mapboxMap.setCamera(cameraOptionsBuild2);
                                    Unit unit2 = Unit.a;
                                }
                                Iterator it = kd5Var.j.iterator();
                                if (it.hasNext()) {
                                    fbu.u(it.next());
                                    throw null;
                                }
                            }
                        }
                    }
                });
                jd5Var.setContentDescription(context2.getString(R.string.mapbox_compassContentDescription));
                return jd5Var;
            case 12:
                float[] fArr = ((hmk) obj).a;
                return Unit.a;
            case 13:
                float[] fArr2 = ((hmk) obj).a;
                return Unit.a;
            case 14:
                return Boolean.valueOf(jq6.o(obj));
            case 15:
                long j2 = ((fo00) obj).a;
                return new xe1(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
            case 16:
                xe1 xe1Var = (xe1) obj;
                return new fo00(go00.a(xe1Var.a, xe1Var.b));
            case 17:
                String str = (String) obj;
                str.getClass();
                alk alkVarE = new Regex("(\\d+)\\.(\\d+)(\\.(\\d+)(-(([-\\w]+\\.?)*))?)?$").e(str);
                if (alkVarE == null) {
                    return null;
                }
                ykk ykkVar = (ykk) alkVarE.b();
                Integer intOrNull = StringsKt.toIntOrNull((String) ykkVar.get(1));
                if (intOrNull == null) {
                    return null;
                }
                int iIntValue = intOrNull.intValue();
                Integer intOrNull2 = StringsKt.toIntOrNull((String) ykkVar.get(2));
                if (intOrNull2 == null) {
                    return null;
                }
                int iIntValue2 = intOrNull2.intValue();
                Integer intOrNull3 = StringsKt.toIntOrNull((String) ykkVar.get(4));
                int iIntValue3 = intOrNull3 != null ? intOrNull3.intValue() : 0;
                Object obj2 = ykkVar.get(5);
                return new uhv(iIntValue, iIntValue2, iIntValue3, (String) (((String) obj2).length() > 0 ? obj2 : null));
            case 18:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.c = true;
                z8hVar.d = true;
                z8hVar.g = true;
                z8hVar.b = false;
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                Context context3 = (Context) obj;
                context3.getClass();
                return new fij(context3);
            case 21:
                zqo zqoVar = ((w4n) obj).M;
                if (zqoVar != null) {
                    ((p4f) zqoVar).f();
                }
                return Unit.a;
            case 22:
                w4n w4nVar = (w4n) obj;
                bvh bvhVar = w4nVar.p;
                try {
                    if (w4nVar.e0()) {
                        w4nVar.I1(true);
                        break;
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    bvhVar.a0(th);
                    throw null;
                }
            case 23:
                pzn pznVar = (pzn) obj;
                if (pznVar.e0()) {
                    pznVar.b.M();
                }
                return Unit.a;
            case 24:
                bvh bvhVar2 = (bvh) obj;
                if (bvhVar2.I()) {
                    bvhVar2.W(false);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                bvh bvhVar3 = (bvh) obj;
                if (bvhVar3.I()) {
                    bvhVar3.W(false);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                bvh bvhVar4 = (bvh) obj;
                if (bvhVar4.I()) {
                    bvhVar4.U(false);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                bvh bvhVar5 = (bvh) obj;
                if (bvhVar5.I()) {
                    bvhVar5.U(false);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bvh bvhVar6 = (bvh) obj;
                if (bvhVar6.I()) {
                    bvh.V(bvhVar6, false, 7);
                }
                return Unit.a;
            default:
                bvh bvhVar7 = (bvh) obj;
                if (bvhVar7.I()) {
                    bvh.X(bvhVar7, false, 7);
                }
                return Unit.a;
        }
    }
}
