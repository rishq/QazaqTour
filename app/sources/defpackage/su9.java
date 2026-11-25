package defpackage;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class su9 implements utx, SurfaceTexture.OnFrameAvailableListener {
    public final qu9 b;
    public final HandlerThread c;
    public final dif d;
    public final Handler e;
    public int f;
    public boolean g;
    public final AtomicBoolean h;
    public final LinkedHashMap i;
    public SurfaceTexture j;
    public SurfaceTexture k;

    public su9(cx9 cx9Var, tb60 tb60Var, tb60 tb60Var2) {
        Map map = Collections.EMPTY_MAP;
        this.f = 0;
        this.g = false;
        this.h = new AtomicBoolean(false);
        this.i = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.c = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.e = handler;
        this.d = new dif(handler);
        this.b = new qu9(tb60Var, tb60Var2);
        try {
            e(cx9Var);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    @Override // defpackage.utx
    public final void a(ttx ttxVar) {
        if (this.h.get()) {
            ttxVar.close();
        } else {
            d(new om8(this, ttxVar, HttpConstants.CR), new ig5(ttxVar, (byte) 12));
        }
    }

    @Override // defpackage.utx
    public final void b(cux cuxVar) {
        if (this.h.get()) {
            cuxVar.c();
        } else {
            d(new om8(this, cuxVar, (byte) 12), new dr8(cuxVar, (byte) 0));
        }
    }

    public final void c() {
        if (this.g && this.f == 0) {
            LinkedHashMap linkedHashMap = this.i;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((ttx) it.next()).close();
            }
            linkedHashMap.clear();
            qu9 qu9Var = this.b;
            if (((AtomicBoolean) qu9Var.c).getAndSet(false)) {
                j6e.c((Thread) qu9Var.e);
                qu9Var.m();
            }
            qu9Var.n = -1;
            qu9Var.o = -1;
            this.c.quit();
        }
    }

    public final void d(Runnable runnable, Runnable runnable2) {
        try {
            this.d.execute(new h1(this, runnable2, runnable, (byte) 15));
        } catch (RejectedExecutionException e) {
            chj.d0("DualSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void e(cx9 cx9Var) {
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

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.h.get() || (surfaceTexture2 = this.j) == null || this.k == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.k.updateTexImage();
        for (Map.Entry entry : this.i.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            ttx ttxVar = (ttx) entry.getKey();
            if (ttxVar.d == 34) {
                try {
                    this.b.s(surfaceTexture.getTimestamp(), surface, ttxVar, this.j, this.k);
                } catch (RuntimeException e) {
                    chj.G("DualSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            }
        }
    }

    @Override // defpackage.utx
    public final void release() {
        if (this.h.getAndSet(true)) {
            return;
        }
        d(new ig5(this, (byte) 20), new n((byte) 6));
    }
}
