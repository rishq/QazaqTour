package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s1v implements uaz, Closeable {
    public static final Logger e = Logger.getLogger(s1v.class.getName());
    public final xaz b;
    public final ov9 c = new ov9(new gn5(this, (byte) 5));
    public final exu d;

    public s1v(dr4 dr4Var, v9g v9gVar, ou2 ou2Var, Supplier supplier, sgu sguVar, ArrayList arrayList, exu exuVar, fv5 fv5Var, d1v d1vVar) {
        this.b = new xaz(dr4Var, v9gVar, ou2Var, supplier, sguVar, arrayList, fv5Var, new r1v(d1vVar));
        this.d = exuVar;
    }

    public final q3y a(String str) {
        if (str == null || str.isEmpty()) {
            e.fine("Tracer requested without instrumentation scope name.");
            str = "";
        }
        q3y q3yVar = new q3y();
        q3yVar.b = this.c;
        q3yVar.c = str;
        return q3yVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        se5 se5Var;
        if (this.b.j != null) {
            e.log(Level.INFO, "Calling shutdown() multiple times.");
            se5Var = se5.e;
        } else {
            xaz xazVar = this.b;
            synchronized (xazVar.a) {
                try {
                    if (xazVar.j != null) {
                        se5Var = xazVar.j;
                    } else {
                        xazVar.j = xazVar.h.shutdown();
                        se5Var = xazVar.j;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        se5Var.b();
    }

    @Override // defpackage.uaz
    public final qaz get() {
        return a("noop").x();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SdkTracerProvider{clock=");
        xaz xazVar = this.b;
        sb.append(xazVar.b);
        sb.append(", idGenerator=");
        sb.append(xazVar.c);
        sb.append(", resource=");
        sb.append(xazVar.e);
        sb.append(", spanLimitsSupplier=");
        sb.append((wu2) xazVar.f.get());
        sb.append(", sampler=");
        sb.append(xazVar.g);
        sb.append(", spanProcessor=");
        sb.append(xazVar.h);
        sb.append(", tracerConfigurator=");
        sb.append(this.d);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
