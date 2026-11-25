package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mo20 implements k34 {
    public final k34 b;
    public final zp c;
    public final oo20 d;
    public final no20 e;

    public mo20(k34 k34Var, no20 no20Var, s3x s3xVar) {
        this.b = k34Var;
        this.e = no20Var;
        this.c = new zp(k34Var.d(), s3xVar);
        this.d = new oo20(k34Var.g());
    }

    @Override // defpackage.gq10
    public final void c(iq10 iq10Var) {
        egj.R();
        this.e.c(iq10Var);
    }

    @Override // defpackage.k34
    public final o24 d() {
        return this.c;
    }

    @Override // defpackage.k34
    public final i34 g() {
        return this.d;
    }

    @Override // defpackage.k34
    public final rgn getCameraState() {
        return this.b.getCameraState();
    }

    @Override // defpackage.gq10
    public final void i(iq10 iq10Var) {
        egj.R();
        this.e.i(iq10Var);
    }

    @Override // defpackage.gq10
    public final void j(iq10 iq10Var) {
        egj.R();
        this.e.j(iq10Var);
    }

    @Override // defpackage.k34
    public final void k(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.k34
    public final void l(ArrayList arrayList) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.k34
    public final boolean n() {
        return false;
    }

    @Override // defpackage.gq10
    public final void p(iq10 iq10Var) {
        egj.R();
        this.e.p(iq10Var);
    }

    @Override // defpackage.k34
    public final lpi release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }
}
