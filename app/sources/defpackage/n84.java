package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n84 extends r2y {
    public final /* synthetic */ byte a;
    public final Object b;

    public n84(List list, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                ArrayList arrayList = new ArrayList();
                this.b = arrayList;
                arrayList.addAll(list);
                break;
            default:
                this.b = list.isEmpty() ? new e24() : list.size() == 1 ? (CameraCaptureSession.StateCallback) list.get(0) : new d24(list);
                break;
        }
    }

    @Override // defpackage.r2y
    public void a(u2y u2yVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onActive((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).a(u2yVar);
                }
                break;
        }
    }

    @Override // defpackage.r2y
    public void b(u2y u2yVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onCaptureQueueEmpty((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).b(u2yVar);
                }
                break;
        }
    }

    @Override // defpackage.r2y
    public void c(u2y u2yVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onClosed((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).c(u2yVar);
                }
                break;
        }
    }

    @Override // defpackage.r2y
    public final void d(u2y u2yVar) {
        switch (this.a) {
            case 0:
                synchronized (((o84) this.b).b) {
                    try {
                        switch (((m84) ((o84) this.b).l).ordinal()) {
                            case 0:
                            case 2:
                            case 3:
                            case 7:
                                throw new IllegalStateException("onConfigureFailed() should not be possible in state: " + ((m84) ((o84) this.b).l));
                            case 1:
                                chj.D("CaptureSession", "ConfigureFailed callback after change to RELEASED state");
                                break;
                            case 4:
                            case 5:
                            case 6:
                                ((o84) this.b).h();
                                break;
                        }
                        chj.F("CaptureSession", "CameraCaptureSession.onConfigureFailed() " + ((m84) ((o84) this.b).l));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigureFailed((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).d(u2yVar);
                }
                return;
        }
    }

    @Override // defpackage.r2y
    public final void e(u2y u2yVar) {
        switch (this.a) {
            case 0:
                synchronized (((o84) this.b).b) {
                    try {
                        switch (((m84) ((o84) this.b).l).ordinal()) {
                            case 0:
                            case 1:
                            case 2:
                            case 3:
                            case 7:
                                throw new IllegalStateException("onConfigured() should not be possible in state: " + ((m84) ((o84) this.b).l));
                            case 4:
                                u2yVar.i();
                                break;
                            case 5:
                                ((o84) this.b).f = u2yVar;
                                break;
                            case 6:
                                ((o84) this.b).z(m84.OPENED);
                                ((o84) this.b).f = u2yVar;
                                chj.D("CaptureSession", "Attempting to send capture request onConfigured");
                                o84 o84Var = (o84) this.b;
                                o84Var.o((gqv) o84Var.g);
                                o84 o84Var2 = (o84) this.b;
                                ((ayh) o84Var2.q).d().k(new a7(o84Var2, (byte) 24), pg9.b());
                                break;
                        }
                        chj.D("CaptureSession", "CameraCaptureSession.onConfigured() mState=" + ((m84) ((o84) this.b).l));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onConfigured((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).e(u2yVar);
                }
                return;
        }
    }

    @Override // defpackage.r2y
    public final void f(u2y u2yVar) {
        switch (this.a) {
            case 0:
                synchronized (((o84) this.b).b) {
                    try {
                        if (((m84) ((o84) this.b).l).ordinal() == 0) {
                            throw new IllegalStateException("onReady() should not be possible in state: " + ((m84) ((o84) this.b).l));
                        }
                        chj.D("CaptureSession", "CameraCaptureSession.onReady() " + ((m84) ((o84) this.b).l));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                ((CameraCaptureSession.StateCallback) this.b).onReady((CameraCaptureSession) ((mpd) u2yVar.r().c).c);
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).f(u2yVar);
                }
                return;
        }
    }

    @Override // defpackage.r2y
    public final void g(u2y u2yVar) {
        switch (this.a) {
            case 0:
                synchronized (((o84) this.b).b) {
                    try {
                        if (((m84) ((o84) this.b).l) == m84.UNINITIALIZED) {
                            throw new IllegalStateException("onSessionFinished() should not be possible in state: " + ((m84) ((o84) this.b).l));
                        }
                        chj.D("CaptureSession", "onSessionFinished()");
                        ((o84) this.b).h();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 1:
                return;
            default:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).g(u2yVar);
                }
                return;
        }
    }

    @Override // defpackage.r2y
    public void h(u2y u2yVar, Surface surface) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((CameraCaptureSession.StateCallback) obj).onSurfacePrepared((CameraCaptureSession) ((mpd) u2yVar.r().c).c, surface);
                break;
            case 2:
                Iterator it = ((ArrayList) obj).iterator();
                while (it.hasNext()) {
                    ((r2y) it.next()).h(u2yVar, surface);
                }
                break;
        }
    }

    private final void i(u2y u2yVar) {
    }

    public n84(o84 o84Var) {
        this.a = (byte) 0;
        this.b = o84Var;
    }
}
