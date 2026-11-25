package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class l53 implements SensorEventListener {
    public final /* synthetic */ acr a;
    public final /* synthetic */ m53 b;

    public l53(acr acrVar, m53 m53Var) {
        this.a = acrVar;
        this.b = m53Var;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        Object objMo44trySendJP2dKIU = this.a.mo44trySendJP2dKIU(sensorEvent);
        if (objMo44trySendJP2dKIU instanceof rh4) {
            Throwable thA = sh4.a(objMo44trySendJP2dKIU);
            tfj.c(this.b.b.a(), "BearingEmitter", rr4.l("Failure to update bearing ", thA != null ? rr4.l(": ", thA.getMessage()) : null), null, 12);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
