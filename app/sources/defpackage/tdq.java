package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Surface;
import androidx.media3.common.util.GlUtil$GlException;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.google.android.gms.internal.ads.zzdd;
import com.google.android.gms.internal.ads.zzzt;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tdq extends HandlerThread implements Handler.Callback {
    public final /* synthetic */ byte b;
    public Handler c;
    public Error d;
    public RuntimeException e;
    public Object f;
    public Surface g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tdq(String str, byte b) {
        super(str);
        this.b = b;
    }

    public void a(int i) throws GlUtil$GlException {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        ((qx9) this.f).getClass();
        qx9 qx9Var = (qx9) this.f;
        int[] iArr = qx9Var.d;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        j62.D("eglGetDisplay failed", eGLDisplayEglGetDisplay != null);
        int[] iArr2 = new int[2];
        j62.D("eglInitialize failed", EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr2, 0, iArr2, 1));
        qx9Var.e = eGLDisplayEglGetDisplay;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr3 = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, qx9.i, 0, eGLConfigArr, 0, 1, iArr3, 0);
        boolean z = zEglChooseConfig && iArr3[0] > 0 && eGLConfigArr[0] != null;
        Object[] objArr = {Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr3[0]), eGLConfigArr[0]};
        String str = va20.a;
        j62.D(String.format(Locale.US, "eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", objArr), z);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(qx9Var.e, eGLConfig, EGL14.EGL_NO_CONTEXT, i == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        j62.D("eglCreateContext failed", eGLContextEglCreateContext != null);
        qx9Var.f = eGLContextEglCreateContext;
        EGLDisplay eGLDisplay = qx9Var.e;
        if (i == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            j62.D("eglCreatePbufferSurface failed", eGLSurfaceEglCreatePbufferSurface != null);
        }
        j62.D("eglMakeCurrent failed", EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext));
        qx9Var.g = eGLSurfaceEglCreatePbufferSurface;
        GLES20.glGenTextures(1, iArr, 0);
        j62.C();
        SurfaceTexture surfaceTexture = new SurfaceTexture(iArr[0]);
        qx9Var.h = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(qx9Var);
        SurfaceTexture surfaceTexture2 = ((qx9) this.f).h;
        surfaceTexture2.getClass();
        this.g = new PlaceholderSurface(this, surfaceTexture2, i != 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void b() {
        ((qx9) this.f).getClass();
        qx9 qx9Var = (qx9) this.f;
        qx9Var.c.removeCallbacks(qx9Var);
        try {
            SurfaceTexture surfaceTexture = qx9Var.h;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, qx9Var.d, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = qx9Var.e;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = qx9Var.e;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = qx9Var.g;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(qx9Var.e, qx9Var.g);
            }
            EGLContext eGLContext = qx9Var.f;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(qx9Var.e, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = qx9Var.e;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(qx9Var.e);
            }
            qx9Var.e = null;
            qx9Var.f = null;
            qx9Var.g = null;
            qx9Var.h = null;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.b) {
            case 0:
                int i = message.what;
                try {
                    if (i != 1) {
                        if (i == 2) {
                            try {
                                b();
                            } catch (Throwable th) {
                                try {
                                    sm30.u("PlaceholderSurface", "Failed to release placeholder surface", th);
                                } finally {
                                    quit();
                                }
                            }
                        }
                        break;
                    } else {
                        try {
                            try {
                                a(message.arg1);
                                synchronized (this) {
                                    notify();
                                }
                            } catch (GlUtil$GlException e) {
                                sm30.u("PlaceholderSurface", "Failed to initialize placeholder surface", e);
                                this.e = new IllegalStateException(e);
                                synchronized (this) {
                                    notify();
                                }
                            }
                        } catch (Error e2) {
                            sm30.u("PlaceholderSurface", "Failed to initialize placeholder surface", e2);
                            this.d = e2;
                            synchronized (this) {
                                notify();
                            }
                        } catch (RuntimeException e3) {
                            sm30.u("PlaceholderSurface", "Failed to initialize placeholder surface", e3);
                            this.e = e3;
                            synchronized (this) {
                                notify();
                            }
                        }
                        break;
                    }
                    return true;
                } catch (Throwable th2) {
                    synchronized (this) {
                        notify();
                        throw th2;
                    }
                }
            default:
                int i2 = message.what;
                try {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            try {
                                qx9 qx9Var = (qx9) this.f;
                                if (qx9Var == null) {
                                    throw null;
                                }
                                qx9Var.b();
                            } catch (Throwable th3) {
                                try {
                                    uwm.R("PlaceholderSurface", "Failed to release placeholder surface", th3);
                                } finally {
                                    quit();
                                }
                            }
                        }
                        break;
                    } else {
                        try {
                            try {
                                int i3 = message.arg1;
                                qx9 qx9Var2 = (qx9) this.f;
                                if (qx9Var2 == null) {
                                    throw null;
                                }
                                qx9Var2.a(i3);
                                SurfaceTexture surfaceTexture = ((qx9) this.f).h;
                                surfaceTexture.getClass();
                                this.g = new zzzt(this, surfaceTexture, i3 != 0);
                                synchronized (this) {
                                    notify();
                                }
                            } catch (Error e4) {
                                uwm.R("PlaceholderSurface", "Failed to initialize placeholder surface", e4);
                                this.d = e4;
                                synchronized (this) {
                                    notify();
                                }
                            }
                        } catch (zzdd e5) {
                            uwm.R("PlaceholderSurface", "Failed to initialize placeholder surface", e5);
                            this.e = new IllegalStateException(e5);
                            synchronized (this) {
                                notify();
                            }
                        } catch (RuntimeException e6) {
                            uwm.R("PlaceholderSurface", "Failed to initialize placeholder surface", e6);
                            this.e = e6;
                            synchronized (this) {
                                notify();
                            }
                        }
                        break;
                    }
                    return true;
                } catch (Throwable th4) {
                    synchronized (this) {
                        notify();
                        throw th4;
                    }
                }
        }
    }
}
