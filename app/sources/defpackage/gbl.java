package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class gbl {
    public Serializable a;
    public int b;
    public Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;
    public Object l;
    public Object m;

    /* JADX WARN: Type inference failed for: r6v13, types: [int[], java.io.Serializable] */
    public gbl(MotionLayout motionLayout) {
        this.m = motionLayout;
        this.l = new Rect();
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.i = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.j = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.e = new float[8];
        Paint paint5 = new Paint();
        this.k = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f));
        this.d = new float[100];
        this.a = new int[50];
    }

    public void a(cx9 cx9Var, dt2 dt2Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            k530.f("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.f, iArr, 0, iArr, 1)) {
            this.f = EGL14.EGL_NO_DISPLAY;
            k530.f("Unable to initialize EGL14");
            return;
        }
        if (dt2Var != null) {
            dt2Var.b = iArr[0] + "." + iArr[1];
        }
        int i = cx9Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.f, new int[]{12324, i, 12323, i, 12322, i, 12321, cx9Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, cx9Var.a() ? 64 : 4, 12610, cx9Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            k530.f("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, cx9Var.a() ? 3 : 2, 12344}, 0);
        j6e.a("eglCreateContext");
        this.h = eGLConfig;
        this.g = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext((EGLDisplay) this.f, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public gu2 b(Surface surface) {
        try {
            try {
                EGLDisplay eGLDisplay = (EGLDisplay) this.f;
                EGLConfig eGLConfig = (EGLConfig) this.h;
                Objects.requireNonNull(eGLConfig);
                EGLSurface eGLSurfaceI = j6e.i(eGLDisplay, eGLConfig, surface, (int[]) this.a);
                EGLDisplay eGLDisplay2 = (EGLDisplay) this.f;
                int[] iArr = new int[1];
                EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
                int i = iArr[0];
                int[] iArr2 = new int[1];
                EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
                Size size = new Size(i, iArr2[0]);
                return new gu2(eGLSurfaceI, size.getWidth(), size.getHeight());
            } catch (IllegalArgumentException e) {
                e = e;
                chj.d0("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
                return null;
            }
        } catch (IllegalArgumentException | IllegalStateException e2) {
            e = e2;
            chj.d0("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public void c() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f;
        EGLConfig eGLConfig = (EGLConfig) this.h;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = j6e.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        j6e.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.i = eGLSurfaceEglCreatePbufferSurface;
        } else {
            k530.f("surface was null");
        }
    }

    public void d(Canvas canvas, int i, int i2, yal yalVar) {
        Canvas canvas2;
        int width;
        int height;
        float f;
        float f2;
        int i3;
        char c;
        Paint paint = (Paint) this.i;
        int[] iArr = (int[]) this.a;
        boolean z = false;
        if (i == 4) {
            int i4 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i4 < this.b) {
                int i5 = iArr[i4];
                boolean z4 = z2;
                if (i5 == 1) {
                    z4 = true;
                }
                if (i5 == 0) {
                    z3 = true;
                }
                i4++;
                z2 = z4;
                z3 = z3;
            }
            if (z2) {
                float[] fArr = (float[]) this.c;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], paint);
            }
            if (z3) {
                e(canvas);
            }
        }
        if (i == 2) {
            float[] fArr2 = (float[]) this.c;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            float f5 = fArr2[fArr2.length - 2];
            float f6 = fArr2[fArr2.length - 1];
            canvas2 = canvas;
            canvas2.drawLine(f3, f4, f5, f6, paint);
        } else {
            canvas2 = canvas;
        }
        char c2 = 3;
        if (i == 3) {
            e(canvas);
        }
        canvas2.drawLines((float[]) this.c, (Paint) this.g);
        Paint paint2 = (Paint) this.h;
        Paint paint3 = (Paint) this.k;
        View view = yalVar.b;
        if (view != null) {
            width = view.getWidth();
            height = yalVar.b.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i6 = 1;
        while (i6 < i2 - 1) {
            if (i == 4 && iArr[i6 - 1] == 0) {
                c = c2;
                i6 = i6;
            } else {
                float[] fArr3 = (float[]) this.d;
                int i7 = i6 * 2;
                float f7 = fArr3[i7];
                float f8 = fArr3[i7 + 1];
                ((Path) this.f).reset();
                ((Path) this.f).moveTo(f7, f8 + 10.0f);
                ((Path) this.f).lineTo(f7 + 10.0f, f8);
                ((Path) this.f).lineTo(f7, f8 - 10.0f);
                ((Path) this.f).lineTo(f7 - 10.0f, f8);
                ((Path) this.f).close();
                int i8 = i6 - 1;
                if (i == 4) {
                    int i9 = iArr[i8];
                    if (i9 == 1) {
                        f2 = 0.0f;
                        g(canvas2, f7 - 0.0f, f8 - 0.0f);
                    } else {
                        f2 = 0.0f;
                        if (i9 == 0) {
                            f(canvas2, f7 - 0.0f, f8 - 0.0f);
                        } else {
                            i3 = 2;
                            if (i9 == 2) {
                                f = f8;
                                h(canvas2, f7 - 0.0f, f8 - 0.0f, width, height);
                            } else {
                                f = f8;
                            }
                        }
                        canvas2.drawPath((Path) this.f, paint3);
                    }
                    f = f8;
                    i3 = 2;
                    canvas2.drawPath((Path) this.f, paint3);
                } else {
                    i6 = i6;
                    f = f8;
                    f2 = 0.0f;
                    i3 = 2;
                }
                if (i == i3) {
                    g(canvas2, f7 - f2, f - f2);
                }
                c = 3;
                if (i == 3) {
                    f(canvas2, f7 - f2, f - f2);
                }
                if (i == 6) {
                    h(canvas2, f7 - f2, f - f2, width, height);
                }
                canvas2.drawPath((Path) this.f, paint3);
            }
            i6++;
            c2 = c;
            z = z;
        }
        boolean z5 = z;
        float[] fArr4 = (float[]) this.c;
        if (fArr4.length > 1) {
            canvas2.drawCircle(fArr4[z5 ? 1 : 0], fArr4[1], 8.0f, paint2);
            float[] fArr5 = (float[]) this.c;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint2);
        }
    }

    public void e(Canvas canvas) {
        float[] fArr = (float[]) this.c;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[fArr.length - 2];
        float f4 = fArr[fArr.length - 1];
        float fMin = Math.min(f, f3);
        float fMax = Math.max(f2, f4);
        float fMax2 = Math.max(f, f3);
        float fMax3 = Math.max(f2, f4);
        Paint paint = (Paint) this.i;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f, f3), Math.min(f2, f4), Math.min(f, f3), Math.max(f2, f4), paint);
    }

    public void f(Canvas canvas, float f, float f2) {
        float[] fArr = (float[]) this.c;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[fArr.length - 2];
        float f6 = fArr[fArr.length - 1];
        float fMin = Math.min(f3, f5);
        float fMax = Math.max(f4, f6);
        float fMin2 = f - Math.min(f3, f5);
        float fMax2 = Math.max(f4, f6) - f2;
        String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f5 - f3))) + 0.5d)) / 100.0f);
        Paint paint = (Paint) this.j;
        int length = str.length();
        Rect rect = (Rect) this.l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f2 - 20.0f, paint);
        float fMin3 = Math.min(f3, f5);
        Paint paint2 = (Paint) this.i;
        canvas.drawLine(f, f2, fMin3, f2, paint2);
        String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(str2, f + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f2, f, Math.max(f4, f6), paint2);
    }

    public void g(Canvas canvas, float f, float f2) {
        float[] fArr = (float[]) this.c;
        float f3 = fArr[0];
        float f4 = fArr[1];
        float f5 = fArr[fArr.length - 2];
        float f6 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f3 - f5, f4 - f6);
        float f7 = f5 - f3;
        float f8 = f6 - f4;
        float f9 = (((f2 - f4) * f8) + ((f - f3) * f7)) / (fHypot * fHypot);
        float f10 = (f7 * f9) + f3;
        float f11 = (f9 * f8) + f4;
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f10, f11);
        float fHypot2 = (float) Math.hypot(f10 - f, f11 - f2);
        String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        Paint paint = (Paint) this.j;
        int length = str.length();
        Rect rect = (Rect) this.l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (rect.width() / 2), -20.0f, paint);
        canvas.drawLine(f, f2, f10, f11, (Paint) this.i);
    }

    public void h(Canvas canvas, float f, float f2, int i, int i2) {
        StringBuilder sb = new StringBuilder("");
        MotionLayout motionLayout = (MotionLayout) this.m;
        sb.append(((int) (((double) (((f - (i / 2)) * 100.0f) / (motionLayout.getWidth() - i))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        Paint paint = (Paint) this.j;
        int length = string.length();
        Rect rect = (Rect) this.l;
        paint.getTextBounds(string, 0, length, rect);
        canvas.drawText(string, ((f / 2.0f) - (rect.width() / 2)) + 0.0f, f2 - 20.0f, paint);
        float fMin = Math.min(0.0f, 1.0f);
        Paint paint2 = (Paint) this.i;
        canvas.drawLine(f, f2, fMin, f2, paint2);
        String str = "" + (((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (motionLayout.getHeight() - i2))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, f + 5.0f, 0.0f - ((f2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f, f2, f, Math.max(0.0f, 1.0f), paint2);
    }

    public e2p i(cx9 cx9Var) {
        j6e.d((AtomicBoolean) this.c, false);
        try {
            a(cx9Var, null);
            c();
            k((EGLSurface) this.i);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString((EGLDisplay) this.f, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new e2p(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            chj.d0("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new e2p("", "");
        } finally {
            m();
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [int[], java.io.Serializable] */
    public et2 j(cx9 cx9Var) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        j6e.d(atomicBoolean, false);
        dt2 dt2Var = new dt2();
        dt2Var.a = "0.0";
        dt2Var.b = "0.0";
        dt2Var.c = "";
        dt2Var.d = "";
        try {
            if (cx9Var.a()) {
                e2p e2pVarI = i(cx9Var);
                String str = (String) e2pVarI.a;
                str.getClass();
                String str2 = (String) e2pVarI.b;
                str2.getClass();
                if (!str.contains("GL_EXT_YUV_target")) {
                    chj.c0("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    cx9Var = cx9.d;
                }
                this.a = j6e.f(str2, cx9Var);
                dt2Var.c = str;
                dt2Var.d = str2;
            }
            a(cx9Var, dt2Var);
            c();
            k((EGLSurface) this.i);
            dt2Var.a = j6e.j();
            this.k = j6e.g(cx9Var);
            int iH = j6e.h();
            this.b = iH;
            p(iH);
            this.e = Thread.currentThread();
            atomicBoolean.set(true);
            if ("".isEmpty()) {
                return new et2(dt2Var.a, dt2Var.b, dt2Var.c, dt2Var.d);
            }
            k530.f("Missing required properties:".concat(""));
            return null;
        } catch (IllegalArgumentException e) {
            e = e;
            m();
            throw e;
        } catch (IllegalStateException e2) {
            e = e2;
            m();
            throw e;
        }
    }

    public void k(EGLSurface eGLSurface) {
        ((EGLDisplay) this.f).getClass();
        ((EGLContext) this.g).getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.f, eGLSurface, eGLSurface, (EGLContext) this.g)) {
            return;
        }
        k530.f("eglMakeCurrent failed");
    }

    public void l(Surface surface) {
        j6e.d((AtomicBoolean) this.c, true);
        j6e.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, j6e.j);
    }

    public void m() {
        HashMap map = (HashMap) this.d;
        Iterator it = ((Map) this.k).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((h6e) it.next()).a);
        }
        this.k = Collections.EMPTY_MAP;
        this.l = null;
        if (!Objects.equals((EGLDisplay) this.f, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (gu2 gu2Var : map.values()) {
                if (!Objects.equals(gu2Var.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.f, gu2Var.a)) {
                    try {
                        j6e.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        chj.G("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals((EGLSurface) this.i, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.f, (EGLSurface) this.i);
                this.i = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.g, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.f, (EGLContext) this.g);
                this.g = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f);
            this.f = EGL14.EGL_NO_DISPLAY;
        }
        this.h = null;
        this.b = -1;
        this.m = g6e.UNKNOWN;
        this.j = null;
        this.e = null;
    }

    public void n(Surface surface, boolean z) {
        if (((Surface) this.j) == surface) {
            this.j = null;
            k((EGLSurface) this.i);
        }
        HashMap map = (HashMap) this.d;
        gu2 gu2Var = z ? (gu2) map.remove(surface) : (gu2) map.put(surface, j6e.j);
        if (gu2Var == null || gu2Var == j6e.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.f, gu2Var.a);
        } catch (RuntimeException e) {
            chj.d0("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    public void o(long j, float[] fArr, Surface surface) {
        j6e.d((AtomicBoolean) this.c, true);
        j6e.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        oo3.D("The surface is not registered.", map.containsKey(surface));
        gu2 gu2VarB = (gu2) map.get(surface);
        Objects.requireNonNull(gu2VarB);
        if (gu2VarB == j6e.j) {
            gu2VarB = b(surface);
            if (gu2VarB == null) {
                return;
            } else {
                map.put(surface, gu2VarB);
            }
        }
        int i = gu2VarB.c;
        int i2 = gu2VarB.b;
        EGLSurface eGLSurface = gu2VarB.a;
        if (surface != ((Surface) this.j)) {
            k(eGLSurface);
            this.j = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        h6e h6eVar = (h6e) this.l;
        h6eVar.getClass();
        if (h6eVar instanceof i6e) {
            GLES20.glUniformMatrix4fv(((i6e) h6eVar).f, 1, false, fArr, 0);
            j6e.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        j6e.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        chj.c0("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        n(surface, false);
    }

    public void p(int i) {
        h6e h6eVar = (h6e) ((Map) this.k).get((g6e) this.m);
        if (h6eVar == null) {
            bwm.w((g6e) this.m, "Unable to configure program for input format: ");
            return;
        }
        if (((h6e) this.l) != h6eVar) {
            this.l = h6eVar;
            h6eVar.b();
            Log.d("OpenGlRenderer", "Using program for input format " + ((g6e) this.m) + ": " + ((h6e) this.l));
        }
        GLES20.glActiveTexture(33984);
        j6e.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        j6e.b("glBindTexture");
    }

    public qr50 q(Bundle bundle) {
        ((x250) this.m).i();
        return new sb60((wr50) this.c, ur50.SIGNALS, (String) null, wr50.d, Collections.EMPTY_LIST, ((ngu) this.j).f(new k050(new Bundle(), new Bundle()), bundle, this.b == 2)).C();
    }

    public qr50 r() {
        Bundle bundle = new Bundle();
        if (((Boolean) qb40.d.c.a(xa40.b2)).booleanValue()) {
            Bundle bundle2 = ((dq50) this.l).s;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putBoolean("ls", false);
        }
        qr50 qr50VarQ = q(bundle);
        wr50 wr50Var = (wr50) this.c;
        ur50 ur50Var = ur50.REQUEST_PARCEL;
        lpi[] lpiVarArr = {qr50VarQ, (lpi) ((pl60) this.h).g()};
        wr50Var.getClass();
        List listAsList = Arrays.asList(lpiVarArr);
        yq30 yq30Var = new yq30(this, qr50VarQ, bundle, (byte) 4);
        m160 m160Var = o160.c;
        listAsList.getClass();
        o160 o160VarT = o160.t(listAsList);
        pa40 pa40Var = new pa40((byte) 8);
        pp40 pp40Var = qp40.g;
        x560 x560Var = new x560(o160VarT, true, false);
        x560Var.q = new w560(x560Var, pa40Var, pp40Var);
        x560Var.w();
        pp40 pp40Var2 = wr50Var.a;
        x560 x560Var2 = new x560(o160VarT, true, false);
        x560Var2.q = new w560(x560Var2, yq30Var, pp40Var2);
        x560Var2.w();
        return new sb60(wr50Var, ur50Var, (String) null, x560Var, listAsList, x560Var2).C();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int[], java.io.Serializable] */
    public gbl() {
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        this.f = EGL14.EGL_NO_DISPLAY;
        this.g = EGL14.EGL_NO_CONTEXT;
        this.a = j6e.a;
        this.i = EGL14.EGL_NO_SURFACE;
        this.k = Collections.EMPTY_MAP;
        this.l = null;
        this.m = g6e.UNKNOWN;
        this.b = -1;
    }

    public gbl(wr50 wr50Var, VersionInfoParcel versionInfoParcel, ApplicationInfo applicationInfo, String str, ArrayList arrayList, PackageInfo packageInfo, pl60 pl60Var, mp60 mp60Var, String str2, ngu nguVar, dq50 dq50Var, x250 x250Var, int i) {
        this.c = wr50Var;
        this.d = versionInfoParcel;
        this.e = applicationInfo;
        this.a = str;
        this.f = arrayList;
        this.g = packageInfo;
        this.h = pl60Var;
        this.i = str2;
        this.j = nguVar;
        this.k = mp60Var;
        this.l = dq50Var;
        this.m = x250Var;
        this.b = i;
    }
}
