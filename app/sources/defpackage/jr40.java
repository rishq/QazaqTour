package defpackage;

import android.content.Context;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jr40 extends jx50 {
    public final SensorManager a;
    public final Display c;
    public float[] f;
    public ap30 g;
    public kr40 h;
    public final float[] d = new float[9];
    public final float[] e = new float[9];
    public final Object b = new Object();

    public jr40(Context context) {
        this.a = (SensorManager) context.getSystemService("sensor");
        this.c = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
    }

    @Override // defpackage.jx50
    public final void a(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        if (fArr[0] == 0.0f && fArr[1] == 0.0f && fArr[2] == 0.0f) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.f == null) {
                    this.f = new float[9];
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        SensorManager.getRotationMatrixFromVector(this.d, fArr);
        int rotation = this.c.getRotation();
        if (rotation != 1) {
            float[] fArr2 = this.d;
            if (rotation != 2) {
                float[] fArr3 = this.e;
                if (rotation != 3) {
                    System.arraycopy(fArr2, 0, fArr3, 0, 9);
                } else {
                    SensorManager.remapCoordinateSystem(fArr2, 130, 1, fArr3);
                }
            } else {
                SensorManager.remapCoordinateSystem(fArr2, 129, 130, this.e);
            }
        } else {
            SensorManager.remapCoordinateSystem(this.d, 2, 129, this.e);
        }
        float[] fArr4 = this.e;
        float f = fArr4[1];
        fArr4[1] = fArr4[3];
        fArr4[3] = f;
        float f2 = fArr4[2];
        fArr4[2] = fArr4[6];
        fArr4[6] = f2;
        float f3 = fArr4[5];
        fArr4[5] = fArr4[7];
        fArr4[7] = f3;
        synchronized (this.b) {
            System.arraycopy(this.e, 0, this.f, 0, 9);
        }
        kr40 kr40Var = this.h;
        if (kr40Var != null) {
            synchronized (kr40Var.v) {
                kr40Var.v.notifyAll();
            }
        }
    }

    public final void b() {
        if (this.g == null) {
            return;
        }
        this.a.unregisterListener(this);
        this.g.post(new hl30((byte) 10));
        this.g = null;
    }

    public final boolean c(float[] fArr) {
        synchronized (this.b) {
            try {
                float[] fArr2 = this.f;
                if (fArr2 == null) {
                    return false;
                }
                System.arraycopy(fArr2, 0, fArr, 0, 9);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
