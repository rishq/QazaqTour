package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.media.ImageWriter;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d24 extends CameraCaptureSession.StateCallback {
    public final /* synthetic */ byte a;
    public final Object b;

    public d24(List list) {
        this.a = (byte) 0;
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CameraCaptureSession.StateCallback stateCallback = (CameraCaptureSession.StateCallback) it.next();
            if (!(stateCallback instanceof e24)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onActive(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onActive(cameraCaptureSession);
                }
                break;
            case 1:
                u2y u2yVar = (u2y) obj;
                u2yVar.j(cameraCaptureSession);
                u2yVar.a(u2yVar);
                break;
            default:
                super.onActive(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onCaptureQueueEmpty(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onCaptureQueueEmpty(cameraCaptureSession);
                }
                break;
            case 1:
                u2y u2yVar = (u2y) obj;
                u2yVar.j(cameraCaptureSession);
                u2yVar.b(u2yVar);
                break;
            default:
                super.onCaptureQueueEmpty(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onClosed(cameraCaptureSession);
                }
                break;
            case 1:
                u2y u2yVar = (u2y) obj;
                u2yVar.j(cameraCaptureSession);
                u2yVar.c(u2yVar);
                break;
            default:
                super.onClosed(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        tw3 tw3Var;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigureFailed(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((u2y) this.b).j(cameraCaptureSession);
                    u2y u2yVar = (u2y) this.b;
                    u2yVar.d(u2yVar);
                    synchronized (((u2y) this.b).a) {
                        oo3.C(((u2y) this.b).h, "OpenCaptureSession completer should not null");
                        u2y u2yVar2 = (u2y) this.b;
                        tw3Var = u2yVar2.h;
                        u2yVar2.h = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((u2y) this.b).a) {
                        oo3.C(((u2y) this.b).h, "OpenCaptureSession completer should not null");
                        u2y u2yVar3 = (u2y) this.b;
                        tw3Var = u2yVar3.h;
                        u2yVar3.h = null;
                        tw3Var.b(new IllegalStateException("onConfigureFailed"));
                    }
                }
            default:
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        tw3 tw3Var;
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onConfigured(cameraCaptureSession);
                }
                return;
            case 1:
                try {
                    ((u2y) this.b).j(cameraCaptureSession);
                    u2y u2yVar = (u2y) this.b;
                    u2yVar.e(u2yVar);
                    synchronized (((u2y) this.b).a) {
                        oo3.C(((u2y) this.b).h, "OpenCaptureSession completer should not null");
                        u2y u2yVar2 = (u2y) this.b;
                        tw3Var = u2yVar2.h;
                        u2yVar2.h = null;
                        break;
                    }
                    return;
                } finally {
                    synchronized (((u2y) this.b).a) {
                        oo3.C(((u2y) this.b).h, "OpenCaptureSession completer should not null");
                        u2y u2yVar3 = (u2y) this.b;
                        tw3Var = u2yVar3.h;
                        u2yVar3.h = null;
                        tw3Var.a(null);
                    }
                }
            default:
                Surface inputSurface = cameraCaptureSession.getInputSurface();
                if (inputSurface != null) {
                    hys hysVar = (hys) this.b;
                    ImageWriter imageWriterNewInstance = ImageWriter.newInstance(inputSurface, 1);
                    if (((AtomicBoolean) hysVar.d).get()) {
                        if (((ImageWriter) hysVar.c) != null) {
                            chj.c0("ZslControlImpl", "ImageWriter already existed in the ImageWriter holder. Closing the previous one.");
                            ((ImageWriter) hysVar.c).close();
                        }
                        hysVar.c = imageWriterNewInstance;
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onReady(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onReady(cameraCaptureSession);
                }
                break;
            case 1:
                u2y u2yVar = (u2y) obj;
                u2yVar.j(cameraCaptureSession);
                u2yVar.f(u2yVar);
                break;
            default:
                super.onReady(cameraCaptureSession);
                break;
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onSurfacePrepared(CameraCaptureSession cameraCaptureSession, Surface surface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((CameraCaptureSession.StateCallback) it.next()).onSurfacePrepared(cameraCaptureSession, surface);
                }
                break;
            case 1:
                u2y u2yVar = (u2y) obj;
                u2yVar.j(cameraCaptureSession);
                u2yVar.h(u2yVar, surface);
                break;
            default:
                super.onSurfacePrepared(cameraCaptureSession, surface);
                break;
        }
    }

    private final void a(CameraCaptureSession cameraCaptureSession) {
    }

    public /* synthetic */ d24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
