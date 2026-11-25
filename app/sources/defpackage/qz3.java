package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                chj.D("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
                ((tw3) obj).a(null);
                return;
            default:
                lxu lxuVar = (lxu) obj;
                synchronized (lxuVar.b) {
                    try {
                        if (lxuVar.d == null) {
                            chj.c0("ScreenFlashWrapper", "apply: pendingListener is null!");
                        }
                        lxuVar.c();
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
