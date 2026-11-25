package defpackage;

import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s2y implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ u2y c;
    public final /* synthetic */ u2y d;

    public /* synthetic */ s2y(u2y u2yVar, u2y u2yVar2, byte b) {
        this.b = b;
        this.c = u2yVar;
        this.d = u2yVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                u2y u2yVar = this.c;
                u2y u2yVar2 = this.d;
                ftg ftgVar = u2yVar.b;
                synchronized (ftgVar.d) {
                    ((LinkedHashSet) ftgVar.e).remove(u2yVar);
                    ((LinkedHashSet) ftgVar.f).remove(u2yVar);
                    break;
                }
                u2yVar.g(u2yVar2);
                if (u2yVar.f != null) {
                    Objects.requireNonNull(u2yVar.e);
                    u2yVar.e.c(u2yVar2);
                    return;
                } else {
                    chj.c0("SyncCaptureSessionBase", "[" + u2yVar + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
                    return;
                }
            default:
                u2y u2yVar3 = this.c;
                u2y u2yVar4 = this.d;
                Objects.requireNonNull(u2yVar3.e);
                u2yVar3.e.g(u2yVar4);
                return;
        }
    }
}
