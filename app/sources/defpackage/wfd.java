package defpackage;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wfd implements nzn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wfd(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.nzn
    public final void a(Object obj) {
        HashMap map;
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((acr) obj2).mo44trySendJP2dKIU(obj);
                return;
            case 1:
                ((Function1) obj2).invoke(obj);
                return;
            case 2:
                i5n i5nVar = (i5n) obj2;
                if (obj != null) {
                    i5nVar.k(obj);
                    return;
                }
                return;
            case 3:
                xme xmeVar = (xme) obj2;
                dri driVar = (dri) obj;
                synchronized (((HashMap) xmeVar.c)) {
                    map = new HashMap((HashMap) xmeVar.c);
                    break;
                }
                for (Map.Entry entry : map.entrySet()) {
                    ((Executor) entry.getValue()).execute(new c9i(entry, driVar, (byte) 2));
                }
                return;
            default:
                ((qyj) obj2).invoke(obj);
                return;
        }
    }
}
