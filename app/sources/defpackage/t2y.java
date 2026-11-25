package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t2y implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u2y c;

    public /* synthetic */ t2y(u2y u2yVar, byte b) {
        this.b = b;
        this.c = u2yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        u2y u2yVar = this.c;
        switch (b) {
            case 0:
                u2yVar.g(u2yVar);
                return;
            default:
                u2yVar.k("Session call super.close()");
                oo3.C(u2yVar.f, "Need to call openCaptureSession before using this API.");
                ftg ftgVar = u2yVar.b;
                synchronized (ftgVar.d) {
                    ((LinkedHashSet) ftgVar.f).add(u2yVar);
                    break;
                }
                ((CameraCaptureSession) ((mpd) u2yVar.f.c).c).close();
                u2yVar.c.execute(new t2y(u2yVar, (byte) 0));
                return;
        }
    }
}
