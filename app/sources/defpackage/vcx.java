package defpackage;

import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class vcx implements nj6, AutoCloseable {
    public static final Logger d = Logger.getLogger(vcx.class.getName());
    public final nj6 b;
    public final ucx c = new ucx(new ConcurrentHashMap());

    public vcx(nj6 nj6Var) {
        this.b = nj6Var;
    }

    public static vcx a(kry kryVar) {
        return new vcx(kryVar);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ucx ucxVar;
        while (true) {
            ucxVar = this.c;
            Reference referencePoll = ucxVar.poll();
            if (referencePoll == null) {
                break;
            } else {
                ucxVar.b.remove(referencePoll);
            }
        }
        ConcurrentHashMap concurrentHashMap = ucxVar.c;
        List list = (List) concurrentHashMap.values().stream().filter(new tcx()).collect(Collectors.toList());
        concurrentHashMap.clear();
        if (list.isEmpty()) {
            return;
        }
        if (list.size() > 1) {
            d.log(Level.SEVERE, "Multiple scopes leaked - first will be thrown as an error.");
            Iterator it = list.iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
        }
        list.get(0).getClass();
        rbc.f();
    }

    @Override // defpackage.nj6
    public final ri6 current() {
        return this.b.current();
    }
}
