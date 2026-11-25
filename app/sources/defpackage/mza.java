package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mza extends zud {
    public final long c;
    public boolean d;
    public long e;
    public boolean f;
    public final /* synthetic */ oza g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mza(oza ozaVar, ygw ygwVar, long j) {
        super(ygwVar);
        ygwVar.getClass();
        this.g = ozaVar;
        this.c = j;
    }

    @Override // defpackage.zud, defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws IOException {
        fm3Var.getClass();
        if (this.f) {
            k530.f("closed");
            return;
        }
        long j2 = this.c;
        if (j2 != -1 && this.e + j > j2) {
            StringBuilder sbP = fbu.p(j2, "expected ", " bytes but received ");
            sbP.append(this.e + j);
            throw new ProtocolException(sbP.toString());
        }
        try {
            this.b.S(fm3Var, j);
            this.e += j;
        } catch (IOException e) {
            throw a(e);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.d) {
            return iOException;
        }
        this.d = true;
        return this.g.a(this.e, false, true, iOException);
    }

    @Override // defpackage.zud, defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        long j = this.c;
        if (j != -1 && this.e != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // defpackage.zud, defpackage.ygw, java.io.Flushable
    public final void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            throw a(e);
        }
    }
}
