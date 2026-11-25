package defpackage;

import androidx.camera.core.ImageProcessingUtil;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gcg implements uud {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;

    @Override // defpackage.uud
    public final void a(vud vudVar) throws Exception {
        oay oayVar;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int i = ImageProcessingUtil.a;
                ((icg) obj).close();
                return;
            default:
                wfu wfuVar = (wfu) obj;
                synchronized (wfuVar.b) {
                    try {
                        int i2 = wfuVar.c - 1;
                        wfuVar.c = i2;
                        if (wfuVar.d && i2 == 0) {
                            wfuVar.close();
                        }
                        oayVar = wfuVar.g;
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (oayVar != null) {
                    oayVar.a(vudVar);
                    return;
                }
                return;
        }
    }
}
