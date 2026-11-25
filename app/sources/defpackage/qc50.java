package defpackage;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qc50 extends jx50 {
    public final Context a;
    public SensorManager b;
    public Sensor c;
    public long d;
    public int e;
    public ec50 f;
    public boolean g;

    public qc50(Context context) {
        this.a = context;
    }

    @Override // defpackage.jx50
    public final void a(SensorEvent sensorEvent) {
        qa40 qa40Var = xa40.G8;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0] / 9.80665f;
            float f2 = fArr[1] / 9.80665f;
            float f3 = fArr[2] / 9.80665f;
            if (((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))) >= ((Float) wa40Var2.a(xa40.H8)).floatValue()) {
                g470.A.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.d + ((long) ((Integer) wa40Var2.a(xa40.I8)).intValue()) <= jCurrentTimeMillis) {
                    if (this.d + ((long) ((Integer) wa40Var2.a(xa40.J8)).intValue()) < jCurrentTimeMillis) {
                        this.e = 0;
                    }
                    zvz.N("Shake detected.");
                    this.d = jCurrentTimeMillis;
                    int i = this.e + 1;
                    this.e = i;
                    ec50 ec50Var = this.f;
                    if (ec50Var == null || i != ((Integer) wa40Var2.a(xa40.K8)).intValue()) {
                        return;
                    }
                    ec50Var.d(new cc50((byte) 0), dc50.zzc);
                }
            }
        }
    }

    public final void b() {
        SensorManager sensorManager;
        Sensor sensor;
        synchronized (this) {
            try {
                qa40 qa40Var = xa40.G8;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    if (this.b == null) {
                        SensorManager sensorManager2 = (SensorManager) this.a.getSystemService("sensor");
                        this.b = sensorManager2;
                        if (sensorManager2 == null) {
                            zvz.W("Shake detection failed to initialize. Failed to obtain accelerometer.");
                            return;
                        }
                        this.c = sensorManager2.getDefaultSensor(1);
                    }
                    if (!this.g && (sensorManager = this.b) != null && (sensor = this.c) != null) {
                        sensorManager.registerListener(this, sensor, 2);
                        g470.A.getClass();
                        this.d = System.currentTimeMillis() - ((long) ((Integer) qb40Var.c.a(xa40.I8)).intValue());
                        this.g = true;
                        zvz.N("Listening for shake gestures.");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
