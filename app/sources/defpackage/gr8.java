package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import io.netty.handler.codec.http.HttpConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gr8 implements utx, SurfaceTexture.OnFrameAvailableListener {
    public final gbl b;
    public final HandlerThread c;
    public final dif d;
    public final Handler e;
    public final AtomicBoolean f;
    public final float[] g;
    public final float[] h;
    public final LinkedHashMap i;
    public int j;
    public boolean k;
    public final ArrayList l;

    public gr8(cx9 cx9Var) {
        Map map = Collections.EMPTY_MAP;
        this.f = new AtomicBoolean(false);
        this.g = new float[16];
        this.h = new float[16];
        this.i = new LinkedHashMap();
        this.j = 0;
        this.k = false;
        this.l = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.c = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.e = handler;
        this.d = new dif(handler);
        this.b = new gbl();
        try {
            g(cx9Var);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    @Override // defpackage.utx
    public final void a(ttx ttxVar) {
        if (this.f.get()) {
            ttxVar.close();
        } else {
            d(new om8(this, ttxVar, (byte) 6), new ig5(ttxVar, (byte) 12));
        }
    }

    @Override // defpackage.utx
    public final void b(cux cuxVar) {
        if (this.f.get()) {
            cuxVar.c();
        } else {
            d(new om8(this, cuxVar, (byte) 8), new dr8(cuxVar, (byte) 0));
        }
    }

    public final void c() {
        if (this.k && this.j == 0) {
            LinkedHashMap linkedHashMap = this.i;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ttx) it.next()).close();
            }
            Iterator it2 = this.l.iterator();
            while (it2.hasNext()) {
                ((ts2) it2.next()).c.b(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            gbl gblVar = this.b;
            if (((AtomicBoolean) gblVar.c).getAndSet(false)) {
                j6e.c((Thread) gblVar.e);
                gblVar.m();
            }
            this.c.quit();
        }
    }

    public final void d(Runnable runnable, Runnable runnable2) {
        try {
            this.d.execute(new h1(this, runnable2, runnable, (byte) 14));
        } catch (RejectedExecutionException e) {
            chj.d0("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void e(Exception exc) {
        ArrayList arrayList = this.l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ts2) it.next()).c.b(exc);
        }
        arrayList.clear();
    }

    public final Bitmap f(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        d3j.Q(i, fArr2);
        d3j.R(fArr2);
        Size sizeG = io00.g(size, i);
        gbl gblVar = this.b;
        gblVar.getClass();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(sizeG.getHeight() * sizeG.getWidth() * 4);
        oo3.w("ByteBuffer capacity is not equal to width * height * 4.", byteBufferAllocateDirect.capacity() == (sizeG.getHeight() * sizeG.getWidth()) * 4);
        oo3.w("ByteBuffer is not direct.", byteBufferAllocateDirect.isDirect());
        int[] iArr = j6e.a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        j6e.b("glGenTextures");
        int i2 = iArr2[0];
        GLES20.glActiveTexture(33985);
        j6e.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        j6e.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, sizeG.getWidth(), sizeG.getHeight(), 0, 6407, 5121, null);
        j6e.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        j6e.b("glGenFramebuffers");
        int i3 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i3);
        j6e.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        j6e.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        j6e.b("glActiveTexture");
        GLES20.glBindTexture(36197, gblVar.b);
        j6e.b("glBindTexture");
        gblVar.j = null;
        GLES20.glViewport(0, 0, sizeG.getWidth(), sizeG.getHeight());
        GLES20.glScissor(0, 0, sizeG.getWidth(), sizeG.getHeight());
        h6e h6eVar = (h6e) gblVar.l;
        h6eVar.getClass();
        if (h6eVar instanceof i6e) {
            GLES20.glUniformMatrix4fv(((i6e) h6eVar).f, 1, false, fArr2, 0);
            j6e.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        j6e.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, sizeG.getWidth(), sizeG.getHeight(), 6408, 5121, byteBufferAllocateDirect);
        j6e.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        j6e.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        j6e.b("glDeleteFramebuffers");
        int i4 = gblVar.b;
        GLES20.glActiveTexture(33984);
        j6e.b("glActiveTexture");
        GLES20.glBindTexture(36197, i4);
        j6e.b("glBindTexture");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(sizeG.getWidth(), sizeG.getHeight(), Bitmap.Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.d(bitmapCreateBitmap, byteBufferAllocateDirect, sizeG.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void g(cx9 cx9Var) {
        Map map = Collections.EMPTY_MAP;
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            d(new fr8(this, cx9Var, tw3Var), new n((byte) 6));
            tw3Var.a = "Init GlRenderer";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        try {
            ww3Var.get();
        } catch (InterruptedException | ExecutionException e2) {
            e = e2;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            i1f.n("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    public final void h(tz00 tz00Var) {
        ArrayList arrayList = this.l;
        if (arrayList.isEmpty()) {
            return;
        }
        if (tz00Var == null) {
            e(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i = -1;
                int i2 = -1;
                Bitmap bitmapF = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    ts2 ts2Var = (ts2) it.next();
                    int i3 = ts2Var.b;
                    int i4 = ts2Var.a;
                    if (i != i3 || bitmapF == null) {
                        if (bitmapF != null) {
                            bitmapF.recycle();
                        }
                        bitmapF = f((Size) tz00Var.c, (float[]) tz00Var.d, i3);
                        i2 = -1;
                        i = i3;
                    }
                    if (i2 != i4) {
                        byteArrayOutputStream.reset();
                        bitmapF.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                        i2 = i4;
                    }
                    Surface surface = (Surface) tz00Var.b;
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.e(byteArray, surface);
                    ts2Var.c.a(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        float[] fArr = this.g;
        surfaceTexture.getTransformMatrix(fArr);
        tz00 tz00Var = null;
        for (Map.Entry entry : this.i.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            ttx ttxVar = (ttx) entry.getKey();
            float[] fArr2 = ttxVar.f;
            float[] fArr3 = this.h;
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            int i = ttxVar.d;
            if (i == 34) {
                try {
                    this.b.o(surfaceTexture.getTimestamp(), fArr3, surface);
                } catch (RuntimeException e) {
                    chj.G("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            } else {
                oo3.D("Unsupported format: " + i, i == 256);
                oo3.D("Only one JPEG output is supported.", tz00Var == null);
                tz00Var = new tz00(surface, ttxVar.e, (float[]) fArr3.clone());
            }
        }
        try {
            h(tz00Var);
        } catch (RuntimeException e2) {
            e(e2);
        }
    }

    @Override // defpackage.utx
    public final void release() {
        if (this.f.getAndSet(true)) {
            return;
        }
        d(new ig5(this, HttpConstants.CR), new n((byte) 6));
    }
}
