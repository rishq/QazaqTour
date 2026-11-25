package defpackage;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class r24 extends CameraDevice.StateCallback {
    public final /* synthetic */ byte a;
    public final Object b;

    public r24(ArrayList arrayList) {
        this.a = (byte) 0;
        this.b = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CameraDevice.StateCallback stateCallback = (CameraDevice.StateCallback) it.next();
            if (!(stateCallback instanceof s24)) {
                ((ArrayList) this.b).add(stateCallback);
            }
        }
    }

    public void a() {
        ArrayList<u2y> arrayListM;
        synchronized (((ftg) this.b).d) {
            arrayListM = ((ftg) this.b).m();
            ((LinkedHashSet) ((ftg) this.b).g).clear();
            ((LinkedHashSet) ((ftg) this.b).e).clear();
            ((LinkedHashSet) ((ftg) this.b).f).clear();
        }
        for (u2y u2yVar : arrayListM) {
            synchronized (u2yVar.a) {
                try {
                    List list = u2yVar.j;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((bt8) it.next()).b();
                        }
                        u2yVar.j = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            u2yVar.t.e();
        }
    }

    public void b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (((ftg) this.b).d) {
            linkedHashSet.addAll((LinkedHashSet) ((ftg) this.b).g);
            linkedHashSet.addAll((LinkedHashSet) ((ftg) this.b).e);
        }
        ((dmv) ((ftg) this.b).c).execute(new a7(linkedHashSet, (byte) 25));
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onClosed(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onDisconnected(cameraDevice);
                }
                break;
            default:
                b();
                a();
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onError(cameraDevice, i);
                }
                return;
            default:
                b();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                synchronized (((ftg) this.b).d) {
                    linkedHashSet.addAll((LinkedHashSet) ((ftg) this.b).g);
                    linkedHashSet.addAll((LinkedHashSet) ((ftg) this.b).e);
                    break;
                }
                ((dmv) ((ftg) this.b).c).execute(new ci1(linkedHashSet, i, (byte) 3));
                a();
                return;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                Iterator it = ((ArrayList) this.b).iterator();
                while (it.hasNext()) {
                    ((CameraDevice.StateCallback) it.next()).onOpened(cameraDevice);
                }
                break;
        }
    }

    private final void c(CameraDevice cameraDevice) {
    }

    public r24(ftg ftgVar) {
        this.a = (byte) 1;
        this.b = ftgVar;
    }
}
