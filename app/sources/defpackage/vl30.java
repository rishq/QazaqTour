package defpackage;

import android.graphics.Bitmap;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vl30 {
    public MediaCodec a;
    public MediaMuxer b;
    public boolean d;
    public long e;
    public final int h;
    public final int i;
    public final float j;
    public EGLDisplay k;
    public EGLContext l;
    public EGLSurface m;
    public Surface n;
    public ujw o;
    public final float[] p;
    public int c = -1;
    public final long f = 500000;
    public final MediaCodec.BufferInfo g = new MediaCodec.BufferInfo();

    public vl30(File file, int i, int i2) {
        int iMax = Math.max(i, i2);
        float f = iMax > 1080 ? 1080.0f / iMax : 1.0f;
        this.j = f;
        this.h = (((int) (i * f)) / 2) * 2;
        this.i = (((int) (i2 * f)) / 2) * 2;
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        this.p = fArr;
    }

    public static void b(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        k530.d(d6e.B(str, " failed: ", GLUtils.getEGLErrorString(iEglGetError)));
    }

    public final void a(Bitmap bitmap) {
        EGLSurface eGLSurface;
        ujw ujwVar;
        EGLDisplay eGLDisplay = this.k;
        if (eGLDisplay == null || (eGLSurface = this.m) == null || (ujwVar = this.o) == null) {
            return;
        }
        ujwVar.d(new Size(this.h, this.i), bitmap, this.p);
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, this.e * 1000);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        this.e += this.f;
        c(false);
    }

    public final void c(boolean z) {
        MediaMuxer mediaMuxer;
        boolean z2;
        MediaCodec mediaCodec = this.a;
        if (mediaCodec == null || (mediaMuxer = this.b) == null) {
            return;
        }
        if (z) {
            mediaCodec.signalEndOfInputStream();
        }
        do {
            MediaCodec.BufferInfo bufferInfo = this.g;
            int iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 10000L);
            z2 = true;
            if (iDequeueOutputBuffer == -1) {
                z2 = true ^ z;
            } else {
                if (iDequeueOutputBuffer == -2) {
                    if (this.d) {
                        k530.f("Format changed twice");
                        return;
                    }
                    MediaFormat outputFormat = mediaCodec.getOutputFormat();
                    outputFormat.getClass();
                    this.c = mediaMuxer.addTrack(outputFormat);
                    mediaMuxer.start();
                    this.d = true;
                    si30 si30Var = si30.a;
                    si30.c("[WireframeVideoEncoder] Muxer started: " + outputFormat, null, 0, 6);
                } else if (iDequeueOutputBuffer >= 0) {
                    ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer == null) {
                        k530.m("Null output buffer");
                        return;
                    }
                    if ((bufferInfo.flags & 2) != 0) {
                        bufferInfo.size = 0;
                    }
                    if (bufferInfo.size > 0 && this.d) {
                        outputBuffer.position(bufferInfo.offset);
                        outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                        mediaMuxer.writeSampleData(this.c, outputBuffer, bufferInfo);
                    }
                    mediaCodec.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    if ((bufferInfo.flags & 4) != 0) {
                    }
                }
                z2 = false;
            }
        } while (!z2);
    }

    public final void d() throws IOException {
        int i = this.h;
        int i2 = this.i;
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", i, i2);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        mediaFormatCreateVideoFormat.setInteger("bitrate", 1000000);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 2);
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 2);
        mediaFormatCreateVideoFormat.setInteger("profile", 1);
        mediaFormatCreateVideoFormat.setInteger("level", 512);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType("video/avc");
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateVideoFormat, (Surface) null, (MediaCrypto) null, 1);
        Surface surfaceCreateInputSurface = mediaCodecCreateEncoderByType.createInputSurface();
        surfaceCreateInputSurface.getClass();
        this.n = surfaceCreateInputSurface;
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (Intrinsics.f(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            String eGLErrorString = GLUtils.getEGLErrorString(EGL14.eglGetError());
            eGLErrorString.getClass();
            k530.d("No EGL display: ".concat(eGLErrorString));
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            String eGLErrorString2 = GLUtils.getEGLErrorString(EGL14.eglGetError());
            eGLErrorString2.getClass();
            k530.d("eglInitialize failed: ".concat(eGLErrorString2));
            return;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        EGL14.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0);
        b("eglChooseConfig");
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfigArr[0], EGL14.EGL_NO_CONTEXT, new int[]{12440, 2, 12344}, 0);
        b("eglCreateContext");
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfigArr[0], surfaceCreateInputSurface, new int[]{12344}, 0);
        b("eglCreateWindowSurface");
        if (!EGL14.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext)) {
            String eGLErrorString3 = GLUtils.getEGLErrorString(EGL14.eglGetError());
            eGLErrorString3.getClass();
            k530.d("eglMakeCurrent failed: ".concat(eGLErrorString3));
            return;
        }
        this.k = eGLDisplayEglGetDisplay;
        this.l = eGLContextEglCreateContext;
        this.m = eGLSurfaceEglCreateWindowSurface;
        mediaCodecCreateEncoderByType.start();
        this.a = mediaCodecCreateEncoderByType;
        this.o = new ujw((byte) 3);
        si30 si30Var = si30.a;
        si30.c(fbu.e(i, i2, "[WireframeVideoEncoder] Encoder initialized: ", "x", " @ 2fps, 1000kbps"), null, 0, 6);
    }

    public final void e() {
        MediaMuxer mediaMuxer;
        try {
            MediaCodec mediaCodec = this.a;
            if (mediaCodec != null) {
                mediaCodec.stop();
            }
            MediaCodec mediaCodec2 = this.a;
            if (mediaCodec2 != null) {
                mediaCodec2.release();
            }
            this.a = null;
        } catch (Exception e) {
            si30 si30Var = si30.a;
            si30.c(rr4.l("[WireframeVideoEncoder] Error releasing encoder: ", e.getMessage()), ezw.ERROR, 0, 4);
        }
        try {
            f();
        } catch (Exception e2) {
            si30 si30Var2 = si30.a;
            si30.c(rr4.l("[WireframeVideoEncoder] Error releasing EGL: ", e2.getMessage()), ezw.ERROR, 0, 4);
        }
        try {
            if (this.d && (mediaMuxer = this.b) != null) {
                mediaMuxer.stop();
            }
            MediaMuxer mediaMuxer2 = this.b;
            if (mediaMuxer2 != null) {
                mediaMuxer2.release();
            }
            this.b = null;
        } catch (Exception e3) {
            si30 si30Var3 = si30.a;
            si30.c(rr4.l("[WireframeVideoEncoder] Error releasing muxer: ", e3.getMessage()), ezw.ERROR, 0, 4);
        }
        this.d = false;
        this.c = -1;
    }

    public final void f() {
        EGLDisplay eGLDisplay = this.k;
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            eGLDisplay = null;
        }
        if (eGLDisplay != null) {
            EGLSurface eGLSurface = this.m;
            if (eGLSurface != null) {
                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            }
            EGLContext eGLContext = this.l;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(eGLDisplay);
        }
        Surface surface = this.n;
        if (surface != null) {
            surface.release();
        }
        this.n = null;
        this.o = null;
        this.k = EGL14.EGL_NO_DISPLAY;
        this.l = EGL14.EGL_NO_CONTEXT;
        this.m = EGL14.EGL_NO_SURFACE;
    }
}
