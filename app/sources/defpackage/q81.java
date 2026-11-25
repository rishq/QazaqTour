package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q81 implements cf30 {
    public final g24 b;
    public final Range c;
    public final boolean d;

    public q81(g24 g24Var) {
        this.d = false;
        this.b = g24Var;
        this.c = (Range) g24Var.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
        this.d = g24Var.f();
    }

    @Override // defpackage.cf30
    public final float d() {
        return ((Float) this.c.getLower()).floatValue();
    }

    @Override // defpackage.cf30
    public final void f(c04 c04Var) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_ZOOM_RATIO;
        Float fValueOf = Float.valueOf(1.0f);
        jq5 jq5Var = jq5.REQUIRED;
        c04Var.a(key, fValueOf, jq5Var);
        if (this.d) {
            n7.w(c04Var, jq5Var);
        }
    }

    @Override // defpackage.cf30
    public final float l() {
        return ((Float) this.c.getUpper()).floatValue();
    }

    @Override // defpackage.cf30
    public final Rect p() {
        Rect rect = (Rect) this.b.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        rect.getClass();
        return rect;
    }

    @Override // defpackage.cf30
    public final void k() {
    }

    @Override // defpackage.cf30
    public final void a(TotalCaptureResult totalCaptureResult) {
    }
}
