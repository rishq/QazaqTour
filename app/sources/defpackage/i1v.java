package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i1v implements g3l, Closeable {
    public static final Logger i = Logger.getLogger(i1v.class.getName());
    public final ArrayList b;
    public final List c;
    public final ArrayList d;
    public final du2 e;
    public final ov9 f;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final exu h;

    public i1v(ArrayList arrayList, IdentityHashMap identityHashMap, ArrayList arrayList2, dr4 dr4Var, ou2 ou2Var, exu exuVar) {
        this.b = arrayList;
        List list = (List) identityHashMap.entrySet().stream().map(new gn5(arrayList, (byte) 3)).collect(Collectors.toList());
        this.c = list;
        this.d = arrayList2;
        this.e = new du2(dr4Var, ou2Var);
        this.f = new ov9(new gn5(this, (byte) 4));
        this.h = exuVar;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            yps ypsVar = (yps) it.next();
            new ArrayList(arrayList2).add(new u4u((byte) 1));
            ypsVar.getClass();
            throw null;
        }
    }

    @Override // defpackage.g3l
    public final e3l a(String str) {
        if (this.c.isEmpty()) {
            return rp8.b().a(str);
        }
        if (str.isEmpty()) {
            i.fine("Meter requested without instrumentation scope name.");
            str = "unknown";
        }
        return new dgn(this.f, str, (byte) 14);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        se5 se5VarC;
        if (this.g.compareAndSet(false, true)) {
            List list = this.c;
            if (list.isEmpty()) {
                se5VarC = se5.e;
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    ((yps) it.next()).getClass();
                    throw null;
                }
                se5VarC = se5.c(arrayList);
            }
        } else {
            i.info("Multiple close calls");
            se5VarC = se5.e;
        }
        se5VarC.b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SdkMeterProvider{clock=");
        du2 du2Var = this.e;
        sb.append(du2Var.a);
        sb.append(", resource=");
        sb.append(du2Var.b);
        sb.append(", metricReaders=");
        sb.append(this.c.stream().map(new wc2((byte) 10)).collect(Collectors.toList()));
        sb.append(", metricProducers=");
        sb.append(this.d);
        sb.append(", views=");
        sb.append(this.b);
        sb.append(", meterConfigurator=");
        sb.append(this.h);
        sb.append("}");
        return sb.toString();
    }
}
