package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ivq implements ufu {
    public final ufu b;
    public final long c;
    public final /* synthetic */ pvq d;

    public ivq(pvq pvqVar, ufu ufuVar) {
        ufuVar.getClass();
        this.d = pvqVar;
        this.b = ufuVar;
        this.c = ory.a();
    }

    @Override // defpackage.ufu
    public final void I(int i, String str) {
        str.getClass();
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.I(i, str);
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final String Q0(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.Q0(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.close();
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void d0(byte[] bArr) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.d0(bArr);
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final boolean g1() {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.g1();
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final byte[] getBlob(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.getBlob(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final int getColumnCount() {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.getColumnCount();
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final String getColumnName(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.getColumnName(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final double getDouble(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.getDouble(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final long getLong(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.getLong(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final boolean isNull(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            return this.b.isNull(i);
        }
        szi.a0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // defpackage.ufu
    public final void p(int i, long j) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.p(i, j);
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void reset() {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.reset();
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void s(double d, int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.s(d, i);
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void t(int i) {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.t(i);
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // defpackage.ufu
    public final void v() {
        if (this.d.e) {
            szi.a0(21, "Statement is recycled");
            throw null;
        }
        if (this.c == ory.a()) {
            this.b.v();
        } else {
            szi.a0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
