package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vhd extends egd {
    public final /* synthetic */ byte c;
    public final Object d;

    public /* synthetic */ vhd(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    public static void r(xhx xhxVar, Iterator it) {
        try {
            if (!it.hasNext()) {
                laa.complete(xhxVar);
            } else if (xhxVar instanceof xo5) {
                xhxVar.e(new whd((xo5) xhxVar, it, (byte) 0));
            } else {
                xhxVar.e(new whd(xhxVar, it, (byte) 1));
            }
        } catch (Throwable th) {
            hvo.K(th);
            laa.error(th, xhxVar);
        }
    }

    @Override // defpackage.egd
    public final void p(xhx xhxVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Object[] objArr = (Object[]) obj;
                if (!(xhxVar instanceof xo5)) {
                    xhxVar.e(new uhd(xhxVar, objArr, (byte) 1));
                } else {
                    xhxVar.e(new uhd((xo5) xhxVar, objArr, (byte) 0));
                }
                break;
            default:
                try {
                    r(xhxVar, ((ArrayList) obj).iterator());
                } catch (Throwable th) {
                    hvo.K(th);
                    laa.error(th, xhxVar);
                    return;
                }
                break;
        }
    }
}
