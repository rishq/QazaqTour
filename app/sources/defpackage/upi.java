package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class upi implements Handler.Callback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ upi(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                q7c q7cVar = (q7c) obj;
                wpi wpiVar = (wpi) q7cVar.e;
                wpiVar.getClass();
                for (xpi xpiVar : (CopyOnWriteArraySet) q7cVar.f) {
                    if (!xpiVar.d && xpiVar.c) {
                        i6d i6dVarB = xpiVar.b.b();
                        xpiVar.b = new h6d((byte) 0);
                        xpiVar.c = false;
                        wpiVar.e(xpiVar.a, i6dVarB);
                    }
                    n3y n3yVar = (n3y) q7cVar.d;
                    n3yVar.getClass();
                    if (n3yVar.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            default:
                vhi vhiVar = (vhi) obj;
                int i = message.what;
                if (i == 1) {
                    ((dex) vhiVar.i).a();
                    return true;
                }
                if (i == 2) {
                    ((eex) vhiVar.j).a();
                    return true;
                }
                if (i == 3) {
                    ((fex) vhiVar.k).a();
                    return true;
                }
                if (i != 4) {
                    return false;
                }
                ((fvf) vhiVar.l).a();
                return true;
        }
    }
}
