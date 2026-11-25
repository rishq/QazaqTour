package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Supplier;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class c1v implements jhj, Closeable {
    public static final Logger f = Logger.getLogger(c1v.class.getName());
    public final nhj b;
    public final ov9 c;
    public final boolean d;
    public final exu e;

    public c1v(ou2 ou2Var, Supplier supplier, ArrayList arrayList, dr4 dr4Var, exu exuVar, d1v d1vVar) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((zej) it.next());
        }
        zej zejVarA = arrayList2.isEmpty() ? t5n.b : arrayList2.size() == 1 ? (zej) arrayList2.get(0) : qel.a(arrayList2);
        this.b = new nhj(ou2Var, supplier, zejVarA, dr4Var, new i1i(d1vVar));
        this.c = new ov9(new gn5(this, (byte) 2));
        this.e = exuVar;
        this.d = zejVarA instanceof t5n;
    }

    @Override // defpackage.jhj
    public final ehj a(String str) {
        if (this.d) {
            return ((jhj) yqk.x(fp8.b, "io.opentelemetry.api.incubator.logs.ExtendedDefaultLoggerProvider")).a(str);
        }
        if (str == null || str.isEmpty()) {
            f.fine("Logger requested without instrumentation scope name.");
            str = "unknown";
        }
        return new c9j(this.c, str, (byte) 12);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        se5 se5Var;
        if (this.b.g != null) {
            f.log(Level.INFO, "Calling shutdown() multiple times.");
            se5Var = se5.e;
        } else {
            nhj nhjVar = this.b;
            synchronized (nhjVar.a) {
                try {
                    if (nhjVar.g != null) {
                        se5Var = nhjVar.g;
                    } else {
                        nhjVar.g = nhjVar.d.shutdown();
                        se5Var = nhjVar.g;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        se5Var.b();
    }

    @Override // defpackage.jhj
    public final ugj get() {
        return (ugj) this.c.C("noop", null, null, o42.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SdkLoggerProvider{clock=");
        nhj nhjVar = this.b;
        sb.append(nhjVar.e);
        sb.append(", resource=");
        sb.append(nhjVar.b);
        sb.append(", logLimits=");
        sb.append((yt2) nhjVar.c.get());
        sb.append(", logRecordProcessor=");
        sb.append(nhjVar.d);
        sb.append(", loggerConfigurator=");
        sb.append(this.e);
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
