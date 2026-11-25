package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class axw extends GLSurfaceView {
    public static final /* synthetic */ int m = 0;
    public final CopyOnWriteArrayList b;
    public final SensorManager c;
    public final Sensor d;
    public final pbo e;
    public final Handler f;
    public final avu g;
    public SurfaceTexture h;
    public Surface i;
    public boolean j;
    public boolean k;
    public boolean l;

    public axw(Context context) {
        super(context, null);
        this.b = new CopyOnWriteArrayList();
        this.f = new Handler(Looper.getMainLooper());
        Object systemService = context.getSystemService("sensor");
        systemService.getClass();
        SensorManager sensorManager = (SensorManager) systemService;
        this.c = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.d = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        avu avuVar = new avu();
        this.g = avuVar;
        zww zwwVar = new zww(this, avuVar);
        View.OnTouchListener o7zVar = new o7z(context, zwwVar);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getClass();
        this.e = new pbo(windowManager.getDefaultDisplay(), o7zVar, zwwVar);
        this.j = true;
        setEGLContextClientVersion(2);
        setRenderer(zwwVar);
        setOnTouchListener(o7zVar);
    }

    public final void a() {
        boolean z = this.j && this.k;
        Sensor sensor = this.d;
        if (sensor == null || z == this.l) {
            return;
        }
        pbo pboVar = this.e;
        SensorManager sensorManager = this.c;
        if (z) {
            sensorManager.registerListener(pboVar, sensor, 0);
        } else {
            sensorManager.unregisterListener(pboVar);
        }
        this.l = z;
    }

    public u34 getCameraMotionListener() {
        return this.g;
    }

    public mh20 getVideoFrameMetadataListener() {
        return this.g;
    }

    public Surface getVideoSurface() {
        return this.i;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.post(new vke(this, (byte) 28));
    }

    @Override // android.opengl.GLSurfaceView
    public final void onPause() {
        this.k = false;
        a();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public final void onResume() {
        super.onResume();
        this.k = true;
        a();
    }

    public void setDefaultStereoMode(int i) {
        this.g.l = i;
    }

    public void setUseSensorRotation(boolean z) {
        this.j = z;
        a();
    }
}
