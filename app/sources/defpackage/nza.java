package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nza extends avd {
    public final long b;
    public long c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ oza g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nza(oza ozaVar, tsw tswVar, long j) {
        super(tswVar);
        tswVar.getClass();
        this.g = ozaVar;
        this.b = j;
        this.d = true;
        if (j == 0) {
            a(null);
        }
    }

    public final IOException a(IOException iOException) {
        if (this.e) {
            return iOException;
        }
        this.e = true;
        oza ozaVar = this.g;
        if (iOException == null && this.d) {
            this.d = false;
            ozaVar.b.responseBodyStart(ozaVar.a);
        }
        return ozaVar.a(this.c, true, false, iOException);
    }

    @Override // defpackage.avd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f) {
            return;
        }
        this.f = true;
        try {
            super.close();
            a(null);
        } catch (IOException e) {
            throw a(e);
        }
    }

    @Override // defpackage.avd, defpackage.tsw
    public final long read(fm3 fm3Var, long j) throws IOException {
        fm3Var.getClass();
        if (this.f) {
            k530.f("closed");
            return 0L;
        }
        try {
            long j2 = delegate().read(fm3Var, j);
            if (this.d) {
                this.d = false;
                oza ozaVar = this.g;
                ozaVar.b.responseBodyStart(ozaVar.a);
            }
            if (j2 == -1) {
                a(null);
                return -1L;
            }
            long j3 = this.c + j2;
            long j4 = this.b;
            if (j4 == -1 || j3 <= j4) {
                this.c = j3;
                if (j3 == j4) {
                    a(null);
                }
                return j2;
            }
            throw new ProtocolException("expected " + j4 + " bytes but received " + j3);
        } catch (IOException e) {
            throw a(e);
        }
    }
}
