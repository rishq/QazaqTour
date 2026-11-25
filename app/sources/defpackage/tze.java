package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tze implements Handler.Callback {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tze(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.b) {
            case 0:
                uze uzeVar = (uze) this.c;
                int i = message.what;
                if (i == 1) {
                    uzeVar.b((sze) message.obj);
                    return true;
                }
                if (i != 2) {
                    return false;
                }
                uzeVar.d.j((sze) message.obj);
                return false;
            case 1:
                if (message.what != 0) {
                    return false;
                }
                zdk zdkVar = (zdk) this.c;
                vow vowVar = (vow) message.obj;
                synchronized (zdkVar.b) {
                    if (((vow) zdkVar.d) == vowVar || ((vow) zdkVar.e) == vowVar) {
                        zdkVar.e(vowVar, 2);
                    }
                    break;
                }
                return true;
            default:
                q7c q7cVar = (q7c) this.c;
                for (h850 h850Var : (CopyOnWriteArraySet) q7cVar.f) {
                    s750 s750Var = (s750) q7cVar.e;
                    if (!h850Var.d && h850Var.c) {
                        d470 d470VarD = h850Var.b.d();
                        h850Var.b = new h6d((byte) 1);
                        h850Var.c = false;
                        s750Var.h(h850Var.a, d470VarD);
                    }
                    if (((ch50) q7cVar.d).a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
        }
    }
}
