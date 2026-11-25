package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m53 {
    public final SensorManager a;
    public final ofy b;
    public final Sensor c;
    public final Sensor d;
    public final Sensor e;
    public boolean f;

    public m53(SensorManager sensorManager, ofy ofyVar) {
        sensorManager.getClass();
        ofyVar.getClass();
        this.a = sensorManager;
        this.b = ofyVar;
        Sensor defaultSensor = sensorManager.getDefaultSensor(11);
        this.c = defaultSensor;
        if (defaultSensor == null) {
            tfj.h(ofyVar.a(), "BearingEmitter", "Compass sensor not supported on device, falling back to accelerometer and magnetic field.", null, null, null, 28);
            this.d = sensorManager.getDefaultSensor(1);
            this.e = sensorManager.getDefaultSensor(2);
        }
    }

    public final k53 a(long j, g53 g53Var) {
        float[] fArr = new float[9];
        els elsVar = new els();
        els elsVar2 = new els();
        elsVar2.b = new float[3];
        els elsVar3 = new els();
        elsVar3.b = new float[3];
        float[] fArr2 = new float[3];
        nw3 nw3VarP = a930.p(new x72(this, (int) TimeUnit.MILLISECONDS.toMicros(j), null));
        if (j > 0) {
            return new k53(new gv6(new sdd(j, nw3VarP, null), (byte) 1), this, elsVar, elsVar2, elsVar3, fArr, g53Var, fArr2);
        }
        k530.l("Sample period should be positive");
        return null;
    }
}
