package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class el20 implements il20 {
    public final hqs a;

    public el20(hqs hqsVar) {
        this.a = hqsVar;
    }

    @Override // defpackage.il20
    public final bl20 c(Class cls) {
        Object next;
        hqs hqsVar = this.a;
        eor eorVar = (eor) hqsVar.get(cls);
        if (eorVar == null) {
            Iterator<E> it = hqsVar.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!cls.isAssignableFrom((Class) ((Map.Entry) next).getKey()));
            Map.Entry entry = (Map.Entry) next;
            eorVar = entry != null ? (eor) entry.getValue() : null;
            if (eorVar == null) {
                k530.l(fbu.i(cls, "unknown model class "));
                return null;
            }
        }
        Object obj = eorVar.get();
        obj.getClass();
        return (bl20) obj;
    }
}
