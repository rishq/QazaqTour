package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v2p extends ut3 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ ut3 d;

    public /* synthetic */ v2p(ut3 ut3Var, byte b) {
        this.c = b;
        this.d = ut3Var;
    }

    @Override // defpackage.ut3
    public final void S(v6t v6tVar, Object obj) {
        byte b = this.c;
        ut3 ut3Var = this.d;
        switch (b) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        ut3Var.S(v6tVar, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        ut3Var.S(v6tVar, Array.get(obj, i));
                    }
                    break;
                }
                break;
        }
    }
}
