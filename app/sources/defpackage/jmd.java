package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Log;
import android.util.Rational;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.CameraControl$OperationCanceledException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jmd {
    public static final MeteringRectangle[] u = new MeteringRectangle[0];
    public final ky3 a;
    public final dmv b;
    public final dif c;
    public final hpk f;
    public ScheduledFuture i;
    public ScheduledFuture j;
    public MeteringRectangle[] o;
    public MeteringRectangle[] p;
    public MeteringRectangle[] q;
    public tw3 r;
    public boolean s;
    public imd t;
    public volatile boolean d = false;
    public volatile Rational e = null;
    public boolean g = false;
    public Integer h = 0;
    public long k = 0;
    public boolean l = false;
    public int m = 1;
    public fmd n = null;

    public jmd(ky3 ky3Var, dif difVar, dmv dmvVar, jkh jkhVar) {
        MeteringRectangle[] meteringRectangleArr = u;
        this.o = meteringRectangleArr;
        this.p = meteringRectangleArr;
        this.q = meteringRectangleArr;
        this.r = null;
        this.s = false;
        this.t = null;
        this.a = ky3Var;
        this.b = dmvVar;
        this.c = difVar;
        this.f = new hpk(jkhVar, (byte) 1);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d) {
            vz3 vz3Var = new vz3();
            vz3Var.c = true;
            vz3Var.a = this.m;
            zgl zglVarJ = zgl.j();
            if (z) {
                zglVarJ.n(d04.n0(CaptureRequest.CONTROL_AF_TRIGGER), 2);
            }
            if (z2) {
                zglVarJ.n(d04.n0(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 2);
            }
            vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
            this.a.v(Collections.singletonList(vz3Var.e()));
        }
    }

    public final void b() {
        ky3 ky3Var = this.a;
        ((HashSet) ky3Var.b.b).remove(null);
        ((HashSet) ky3Var.b.b).remove(this.n);
        tw3 tw3Var = this.r;
        if (tw3Var != null) {
            tw3Var.b(new CameraControl$OperationCanceledException("Cancelled by cancelFocusAndMetering()"));
            this.r = null;
        }
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.i = null;
        }
        ScheduledFuture scheduledFuture2 = this.j;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
            this.j = null;
        }
        if (this.o.length > 0) {
            a(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = u;
        this.o = meteringRectangleArr;
        this.p = meteringRectangleArr;
        this.q = meteringRectangleArr;
        this.g = false;
        ky3Var.w();
    }

    public final lpi c(boolean z) {
        if (ky3.o(this.a.e, 5) != 5) {
            Log.d("FocusMeteringControl", "CONTROL_AE_MODE_ON_EXTERNAL_FLASH is not supported in this device");
            return dfg.d;
        }
        Log.d("FocusMeteringControl", "enableExternalFlashAeMode: CONTROL_AE_MODE_ON_EXTERNAL_FLASH supported");
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.b.execute(new hmd(this, z, tw3Var, (byte) 0));
            tw3Var.a = "enableExternalFlashAeMode";
            return ww3Var;
        } catch (Exception e) {
            ww3Var.a(e);
            return ww3Var;
        }
    }

    public final List d(List list, int i, Rational rational, Rect rect, int i2) {
        if (list.isEmpty() || i == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h3l h3lVar = (h3l) it.next();
            if (arrayList.size() == i) {
                break;
            }
            float f = h3lVar.a;
            if (f >= 0.0f && f <= 1.0f) {
                float f2 = h3lVar.b;
                if (f2 >= 0.0f && f2 <= 1.0f) {
                    Rational rational3 = h3lVar.c;
                    if (rational3 == null) {
                        rational3 = rational;
                    }
                    PointF pointF = (i2 == 1 && ((jkh) this.f.c).c(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - f, f2) : new PointF(f, f2);
                    if (!rational3.equals(rational2)) {
                        if (rational3.compareTo(rational2) > 0) {
                            float fDoubleValue = (float) (rational3.doubleValue() / rational2.doubleValue());
                            pointF.y = (1.0f / fDoubleValue) * (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointF.y);
                        } else {
                            float fDoubleValue2 = (float) (rational2.doubleValue() / rational3.doubleValue());
                            pointF.x = (1.0f / fDoubleValue2) * (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointF.x);
                        }
                    }
                    int iWidth = (int) ((pointF.x * rect.width()) + rect.left);
                    int iHeight = (int) ((pointF.y * rect.height()) + rect.top);
                    int iWidth2 = ((int) (rect.width() * 0.15f)) / 2;
                    int iHeight2 = ((int) (0.15f * rect.height())) / 2;
                    Rect rect2 = new Rect(iWidth - iWidth2, iHeight - iHeight2, iWidth + iWidth2, iHeight + iHeight2);
                    rect2.left = Math.min(Math.max(rect2.left, rect.left), rect.right);
                    rect2.right = Math.min(Math.max(rect2.right, rect.left), rect.right);
                    rect2.top = Math.min(Math.max(rect2.top, rect.top), rect.bottom);
                    rect2.bottom = Math.min(Math.max(rect2.bottom, rect.top), rect.bottom);
                    MeteringRectangle meteringRectangle = new MeteringRectangle(rect2, 1000);
                    if (meteringRectangle.getWidth() != 0 && meteringRectangle.getHeight() != 0) {
                        arrayList.add(meteringRectangle);
                    }
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final ww3 e() {
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.b.execute(new om8(this, tw3Var, (byte) 19));
            tw3Var.a = "triggerAePrecapture";
            return ww3Var;
        } catch (Exception e) {
            ww3Var.a(e);
            return ww3Var;
        }
    }

    public final void f(tw3 tw3Var) {
        chj.D("FocusMeteringControl", "triggerAePrecapture");
        if (!this.d) {
            tw3Var.b(new CameraControl$OperationCanceledException("Camera is not active."));
            return;
        }
        vz3 vz3Var = new vz3();
        vz3Var.a = this.m;
        vz3Var.c = true;
        zgl zglVarJ = zgl.j();
        zglVarJ.n(d04.n0(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER), 1);
        vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
        vz3Var.b(new mz3(tw3Var, (byte) 1));
        this.a.v(Collections.singletonList(vz3Var.e()));
    }

    public final void g(boolean z) {
        if (this.d) {
            vz3 vz3Var = new vz3();
            vz3Var.a = this.m;
            vz3Var.c = true;
            zgl zglVarJ = zgl.j();
            zglVarJ.n(d04.n0(CaptureRequest.CONTROL_AF_TRIGGER), 1);
            if (z) {
                CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
                Integer numValueOf = Integer.valueOf(ky3.o(this.a.e, 1));
                zglVarJ.l(d04.n0(key), jq5.HIGH_PRIORITY_REQUIRED, numValueOf);
            }
            vz3Var.c(new d04(ebo.i(zglVarJ), (byte) 11));
            vz3Var.b(new h84((byte) 1));
            this.a.v(Collections.singletonList(vz3Var.e()));
        }
    }
}
