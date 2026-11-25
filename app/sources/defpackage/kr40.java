package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.HandlerThread;
import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kr40 extends Thread implements SurfaceTexture.OnFrameAvailableListener {
    public static final float[] C = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};
    public volatile boolean A;
    public volatile boolean B;
    public final jr40 b;
    public final float[] c;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public final float[] g;
    public final float[] h;
    public final float[] i;
    public float j;
    public float k;
    public float l;
    public int m;
    public int n;
    public SurfaceTexture o;
    public SurfaceTexture p;
    public int q;
    public int r;
    public int s;
    public final FloatBuffer t;
    public final CountDownLatch u;
    public final Object v;
    public EGL10 w;
    public EGLDisplay x;
    public EGLContext y;
    public EGLSurface z;

    public kr40(Context context) {
        super("SphericalVideoProcessor");
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.t = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(C).position(0);
        this.c = new float[9];
        this.d = new float[9];
        this.e = new float[9];
        this.f = new float[9];
        this.g = new float[9];
        this.h = new float[9];
        this.i = new float[9];
        this.j = Float.NaN;
        jr40 jr40Var = new jr40(context);
        this.b = jr40Var;
        jr40Var.h = this;
        this.u = new CountDownLatch(1);
        this.v = new Object();
    }

    public static final void e(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            Log.e("SphericalVideoRenderer", str + ": glError " + iGlGetError);
        }
    }

    public static final void f(float[] fArr, float[] fArr2, float[] fArr3) {
        float f = fArr2[0] * fArr3[0];
        float f2 = fArr2[1];
        float f3 = fArr3[3];
        float f4 = fArr2[2];
        float f5 = fArr3[6];
        fArr[0] = f + (f2 * f3) + (f4 * f5);
        float f6 = fArr2[0];
        float f7 = fArr3[1] * f6;
        float f8 = fArr3[4];
        float f9 = fArr3[7];
        fArr[1] = f7 + (f2 * f8) + (f4 * f9);
        float f10 = f6 * fArr3[2];
        float f11 = fArr2[1];
        float f12 = fArr3[5];
        float f13 = fArr3[8];
        fArr[2] = f10 + (f11 * f12) + (f4 * f13);
        float f14 = fArr2[3];
        float f15 = fArr3[0];
        float f16 = fArr2[4];
        float f17 = fArr2[5];
        fArr[3] = (f14 * f15) + (f3 * f16) + (f17 * f5);
        float f18 = fArr2[3];
        float f19 = fArr3[1];
        fArr[4] = (f18 * f19) + (f16 * f8) + (f17 * f9);
        float f20 = fArr3[2];
        fArr[5] = (f18 * f20) + (fArr2[4] * f12) + (f17 * f13);
        float f21 = fArr2[6] * f15;
        float f22 = fArr2[7];
        float f23 = fArr3[3] * f22;
        float f24 = fArr2[8];
        fArr[6] = f21 + f23 + (f5 * f24);
        float f25 = fArr2[6];
        float f26 = f9 * f24;
        fArr[7] = f26 + (f22 * fArr3[4]) + (f19 * f25);
        fArr[8] = (f25 * f20) + (fArr2[7] * fArr3[5]) + (f24 * f13);
    }

    public static final void g(float f, float[] fArr) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d = f;
        fArr[4] = (float) Math.cos(d);
        fArr[5] = (float) (-Math.sin(d));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d);
        fArr[8] = (float) Math.cos(d);
    }

    public static final void h(float f, float[] fArr) {
        double d = f;
        fArr[0] = (float) Math.cos(d);
        fArr[1] = (float) (-Math.sin(d));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d);
        fArr[4] = (float) Math.cos(d);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    public static final int i(int i, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i);
        e("createShader");
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            e("shaderSource");
            GLES20.glCompileShader(iGlCreateShader);
            e("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            e("getShaderiv");
            if (iArr[0] == 0) {
                Log.e("SphericalVideoRenderer", "Could not compile shader " + i + ServerSentEventKt.COLON);
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                e("deleteShader");
                return 0;
            }
        }
        return iGlCreateShader;
    }

    public final void a(int i, int i2) {
        synchronized (this.v) {
            this.n = i;
            this.m = i2;
            this.A = true;
            this.v.notifyAll();
        }
    }

    public final void b() {
        synchronized (this.v) {
            this.B = true;
            this.p = null;
            this.v.notifyAll();
        }
    }

    public final void c(float f, float f2) {
        int i = this.n;
        int i2 = this.m;
        if (i <= i2) {
            i = i2;
        }
        float f3 = i;
        this.k -= (f * 1.7453293f) / f3;
        float f4 = this.l - ((f2 * 1.7453293f) / f3);
        this.l = f4;
        if (f4 < -1.5707964f) {
            this.l = -1.5707964f;
            f4 = -1.5707964f;
        }
        if (f4 > 1.5707964f) {
            this.l = 1.5707964f;
        }
    }

    public final void d() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.z;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            this.w.eglMakeCurrent(this.x, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.w.eglDestroySurface(this.x, this.z);
            this.z = null;
        }
        EGLContext eGLContext = this.y;
        if (eGLContext != null) {
            this.w.eglDestroyContext(this.x, eGLContext);
            this.y = null;
        }
        EGLDisplay eGLDisplay = this.x;
        if (eGLDisplay != null) {
            this.w.eglTerminate(eGLDisplay);
            this.x = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.s++;
        synchronized (this.v) {
            this.v.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z;
        int iGlCreateProgram;
        if (this.p == null) {
            zvz.T("SphericalVideoProcessor started with no output texture.");
            this.u.countDown();
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.w = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.x = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && this.w.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGLConfig eGLConfig = (this.w.eglChooseConfig(this.x, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) ? eGLConfigArr[0] : null;
            if (eGLConfig == null) {
                z = false;
            } else {
                EGL10 egl11 = this.w;
                EGLDisplay eGLDisplay = this.x;
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                this.y = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == eGLContext) {
                    z = false;
                } else {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = this.w.eglCreateWindowSurface(this.x, eGLConfig, this.p, null);
                    this.z = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE || !this.w.eglMakeCurrent(this.x, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.y)) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
        } else {
            z = false;
        }
        qa40 qa40Var = xa40.j1;
        qb40 qb40Var = qb40.d;
        int i = i(35633, !((String) qb40Var.c.a(qa40Var)).equals(qa40Var.f()) ? (String) qb40Var.c.a(qa40Var) : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}");
        if (i == 0) {
            iGlCreateProgram = 0;
        } else {
            qa40 qa40Var2 = xa40.k1;
            int i2 = i(35632, !((String) qb40Var.c.a(qa40Var2)).equals(qa40Var2.f()) ? (String) qb40Var.c.a(qa40Var2) : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}");
            if (i2 == 0) {
                iGlCreateProgram = 0;
            } else {
                iGlCreateProgram = GLES20.glCreateProgram();
                e("createProgram");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, i);
                    e("attachShader");
                    GLES20.glAttachShader(iGlCreateProgram, i2);
                    e("attachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    e("linkProgram");
                    int[] iArr2 = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                    e("getProgramiv");
                    if (iArr2[0] != 1) {
                        Log.e("SphericalVideoRenderer", "Could not link program: ");
                        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        e("deleteProgram");
                        iGlCreateProgram = 0;
                    } else {
                        GLES20.glValidateProgram(iGlCreateProgram);
                        e("validateProgram");
                    }
                }
            }
        }
        this.q = iGlCreateProgram;
        GLES20.glUseProgram(iGlCreateProgram);
        e("useProgram");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.q, "aPosition");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.t);
        e("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        e("enableVertexAttribArray");
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        e("genTextures");
        int i3 = iArr3[0];
        GLES20.glBindTexture(36197, i3);
        e("bindTextures");
        GLES20.glTexParameteri(36197, 10240, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        e("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        e("texParameteri");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.q, "uVMat");
        this.r = iGlGetUniformLocation;
        GLES20.glUniformMatrix3fv(iGlGetUniformLocation, 1, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f}, 0);
        int i4 = this.q;
        if (!z || i4 == 0) {
            String strConcat = "EGL initialization failed: ".concat(String.valueOf(GLUtils.getEGLErrorString(this.w.eglGetError())));
            zvz.T(strConcat);
            g470.A.g.h("SphericalVideoProcessor.run.1", new Throwable(strConcat));
            d();
            this.u.countDown();
            return;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i3);
        this.o = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.u.countDown();
        jr40 jr40Var = this.b;
        SensorManager sensorManager = jr40Var.a;
        if (jr40Var.g == null) {
            Sensor defaultSensor = sensorManager.getDefaultSensor(11);
            if (defaultSensor == null) {
                zvz.T("No Sensor of TYPE_ROTATION_VECTOR");
            } else {
                HandlerThread handlerThread = new HandlerThread("OrientationMonitor");
                handlerThread.start();
                ap30 ap30Var = new ap30(handlerThread.getLooper(), (byte) 1);
                jr40Var.g = ap30Var;
                if (!sensorManager.registerListener(jr40Var, defaultSensor, 0, ap30Var)) {
                    zvz.T("SensorManager.registerListener failed.");
                    jr40Var.b();
                }
            }
        }
        try {
            try {
                try {
                    this.A = true;
                    while (!this.B) {
                        while (this.s > 0) {
                            this.o.updateTexImage();
                            this.s--;
                        }
                        if (this.b.c(this.c)) {
                            if (Float.isNaN(this.j)) {
                                float[] fArr = this.c;
                                float[] fArr2 = {0.0f, 1.0f, 0.0f};
                                float f = fArr[0];
                                float f2 = fArr2[0];
                                float f3 = fArr[1];
                                float f4 = fArr2[1];
                                float[] fArr3 = {(fArr[2] * 0.0f) + (f3 * f4) + (f * f2), (fArr[5] * 0.0f) + (fArr[4] * f4) + (fArr[3] * f2), (fArr[8] * 0.0f) + (fArr[7] * f4) + (fArr[6] * f2)};
                                this.j = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                            }
                            h(this.j + this.k, this.h);
                        } else {
                            g(-1.5707964f, this.c);
                            h(this.k, this.h);
                        }
                        g(1.5707964f, this.d);
                        f(this.e, this.h, this.d);
                        f(this.f, this.c, this.e);
                        g(this.l, this.g);
                        f(this.i, this.g, this.f);
                        GLES20.glUniformMatrix3fv(this.r, 1, false, this.i, 0);
                        GLES20.glDrawArrays(5, 0, 4);
                        e("drawArrays");
                        GLES20.glFinish();
                        this.w.eglSwapBuffers(this.x, this.z);
                        if (this.A) {
                            GLES20.glViewport(0, 0, this.n, this.m);
                            e("viewport");
                            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.q, "uFOVx");
                            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.q, "uFOVy");
                            int i5 = this.n;
                            int i6 = this.m;
                            if (i5 > i6) {
                                GLES20.glUniform1f(iGlGetUniformLocation2, 0.87266463f);
                                GLES20.glUniform1f(iGlGetUniformLocation3, (this.m * 0.87266463f) / this.n);
                            } else {
                                GLES20.glUniform1f(iGlGetUniformLocation2, (i5 * 0.87266463f) / i6);
                                GLES20.glUniform1f(iGlGetUniformLocation3, 0.87266463f);
                            }
                            this.A = false;
                        }
                        try {
                            synchronized (this.v) {
                                try {
                                    if (!this.B && !this.A && this.s == 0) {
                                        this.v.wait();
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (Throwable th2) {
                    zvz.U("SphericalVideoProcessor died.", th2);
                    g470.A.g.h("SphericalVideoProcessor.run.2", th2);
                }
            } catch (IllegalStateException unused2) {
                zvz.W("SphericalVideoProcessor halted unexpectedly.");
            }
            this.b.b();
            this.o.setOnFrameAvailableListener(null);
            this.o = null;
            d();
        } catch (Throwable th3) {
            this.b.b();
            this.o.setOnFrameAvailableListener(null);
            this.o = null;
            d();
            throw th3;
        }
    }
}
