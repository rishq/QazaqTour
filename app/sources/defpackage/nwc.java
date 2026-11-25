package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nwc extends ndg {
    public final oqp b;
    public final mxc c;
    public final String d;
    public final Closeable e;
    public boolean f;
    public j1s g;

    public nwc(oqp oqpVar, mxc mxcVar, String str, Closeable closeable) {
        this.b = oqpVar;
        this.c = mxcVar;
        this.d = str;
        this.e = closeable;
    }

    @Override // defpackage.ndg
    public final synchronized oqp a() {
        if (this.f) {
            throw new IllegalStateException("closed");
        }
        return this.b;
    }

    @Override // defpackage.ndg, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.f = true;
            j1s j1sVar = this.g;
            if (j1sVar != null) {
                i.a(j1sVar);
            }
            Closeable closeable = this.e;
            if (closeable != null) {
                i.a(closeable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ndg
    public final synchronized ym3 e() {
        if (this.f) {
            throw new IllegalStateException("closed");
        }
        j1s j1sVar = this.g;
        if (j1sVar != null) {
            return j1sVar;
        }
        j1s j1sVarJ = vbh.j(this.c.w(this.b));
        this.g = j1sVarJ;
        return j1sVarJ;
    }
}
