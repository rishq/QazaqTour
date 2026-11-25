package defpackage;

import com.qazaqtour.qazaqtour.worker.exception.UnloggedException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y0f implements r96 {
    @Override // defpackage.r96
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        try {
            boolean zR0 = cn3.r0(th);
            if (th instanceof UnloggedException) {
                zR0 = false;
            }
            if (zR0) {
                y.b("GlobalRxErrorHandler", "RxJava Error", th);
            }
        } catch (Exception unused) {
        }
    }
}
