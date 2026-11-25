package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Display;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rp20 extends e98 {
    public final qtg i;
    public final m0e j;
    public final q4r k;
    public volatile old l;
    public final qp20 m;

    /* JADX WARN: Illegal instructions before constructor call */
    public rp20(qtg qtgVar) {
        Double d;
        xs5 xs5Var = qtgVar.a;
        super(qtgVar, new t040(new js10(0, ((zs5) xs5Var).o, pp20.class, "getSpanLimit", "getSpanLimit()I", 0, (byte) 16)), "vitals_data_source");
        this.i = qtgVar;
        long jG = g();
        wp20 wp20Var = ((zs5) xs5Var).o.b;
        double dDoubleValue = (wp20Var == null || (d = wp20Var.c) == null) ? 2.0d : d.doubleValue();
        this.j = Build.VERSION.SDK_INT >= 31 ? new zh1(dDoubleValue, false) : new uh1(jG, dDoubleValue);
        this.k = new q4r(this, (byte) 1);
        this.m = new qp20(this);
    }

    @Override // defpackage.e98
    public final void f() {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Double d;
        Long l6;
        Long l7;
        DisplayManager displayManager;
        xp30 xp30Var = new xp30();
        HandlerThread handlerThread = new HandlerThread("emb-vitals");
        handlerThread.start();
        xp30Var.b = new Handler(handlerThread.getLooper());
        Handler handlerY = xp30Var.y();
        if (Build.VERSION.SDK_INT < 31 && (displayManager = (DisplayManager) this.i.a("display")) != null) {
            displayManager.registerDisplayListener(this.k, handlerY);
        }
        pp20 pp20Var = ((zs5) this.i.a).o;
        f820 f820Var = new f820(1, this, rp20.class, "emitSmoothnessResult", "emitSmoothnessResult(Lio/embrace/android/embracesdk/internal/vitals/smoothness/SmoothnessResult;)V", 0, (byte) 2);
        wp20 wp20Var = pp20Var.b;
        long jLongValue = 100;
        long jLongValue2 = (wp20Var == null || (l7 = wp20Var.a) == null) ? 100L : l7.longValue();
        wp20 wp20Var2 = pp20Var.b;
        long jLongValue3 = 500;
        long jLongValue4 = (wp20Var2 == null || (l6 = wp20Var2.b) == null) ? 500L : l6.longValue();
        wp20 wp20Var3 = pp20Var.b;
        bow bowVar = new bow(f820Var, jLongValue2, jLongValue4, (wp20Var3 == null || (d = wp20Var3.c) == null) ? 2.0d : d.doubleValue());
        cr4 cr4Var = this.d;
        f820 f820Var2 = new f820(1, this, rp20.class, "emitScreenLoadResult", "emitScreenLoadResult(Lio/embrace/android/embracesdk/internal/vitals/screenload/ScreenLoadResult;)V", 0, (byte) 3);
        wp20 wp20Var4 = pp20Var.b;
        long jLongValue5 = (wp20Var4 == null || (l5 = wp20Var4.d) == null) ? 1000L : l5.longValue();
        wp20 wp20Var5 = pp20Var.b;
        long jLongValue6 = (wp20Var5 == null || (l4 = wp20Var5.e) == null) ? 30000L : l4.longValue();
        wp20 wp20Var6 = pp20Var.b;
        rxu rxuVar = new rxu(xp30Var, cr4Var, f820Var2, jLongValue5, jLongValue6, (wp20Var6 == null || (l3 = wp20Var6.f) == null) ? 500L : l3.longValue());
        wp20 wp20Var7 = pp20Var.b;
        if (wp20Var7 != null && (l2 = wp20Var7.a) != null) {
            jLongValue = l2.longValue();
        }
        long j = jLongValue;
        wp20 wp20Var8 = pp20Var.b;
        if (wp20Var8 != null && (l = wp20Var8.b) != null) {
            jLongValue3 = l.longValue();
        }
        long j2 = jLongValue3;
        xp30 xp30Var2 = pp20Var.a;
        wp20 wp20Var9 = pp20Var.b;
        Boolean boolB = xp30Var2.B(wp20Var9 != null ? wp20Var9.g : null);
        old oldVar = new old(xp30Var, bowVar, cr4Var, rxuVar, j, j2, boolB != null ? boolB.booleanValue() : false ? new n13() : null);
        this.l = oldVar;
        gj gjVar = new gj();
        gjVar.c = oldVar;
        gjVar.b = true;
        this.i.f.registerActivityLifecycleCallbacks(new op20(oldVar, gjVar, handlerY, this.j));
        this.i.k.a(this.m);
    }

    public final long g() {
        Object fctVar;
        Display display;
        try {
            ect ectVar = gct.c;
            DisplayManager displayManager = (DisplayManager) this.i.a("display");
            fctVar = Float.valueOf((displayManager == null || (display = displayManager.getDisplay(0)) == null) ? 60.0f : display.getRefreshRate());
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Object objValueOf = Float.valueOf(60.0f);
        if (fctVar instanceof fct) {
            fctVar = objValueOf;
        }
        float fFloatValue = ((Number) fctVar).floatValue();
        return (long) (1.0E9d / ((double) (fFloatValue > 0.0f ? fFloatValue : 60.0f)));
    }
}
