package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bq implements k34 {
    public final k34 b;
    public final aq c;
    public final zp d;

    public bq(k34 k34Var, aq aqVar) {
        this.b = k34Var;
        this.c = aqVar;
        h24 h24Var = aqVar.c;
        o24 o24VarD = k34Var.d();
        h24Var.z();
        this.d = new zp(o24VarD);
    }

    @Override // defpackage.k34, defpackage.i04
    public final i34 a() {
        return this.c;
    }

    @Override // defpackage.k34
    public final void b(h24 h24Var) {
        this.b.b(h24Var);
    }

    @Override // defpackage.gq10
    public final void c(iq10 iq10Var) {
        this.b.c(iq10Var);
    }

    @Override // defpackage.k34
    public final o24 d() {
        return this.d;
    }

    @Override // defpackage.k34
    public final h24 e() {
        return this.b.e();
    }

    @Override // defpackage.k34
    public final void f(boolean z) {
        this.b.f(z);
    }

    @Override // defpackage.k34
    public final i34 g() {
        return this.c;
    }

    @Override // defpackage.k34
    public final rgn getCameraState() {
        return this.b.getCameraState();
    }

    @Override // defpackage.k34
    public final boolean h() {
        return this.b.h();
    }

    @Override // defpackage.gq10
    public final void i(iq10 iq10Var) {
        this.b.i(iq10Var);
    }

    @Override // defpackage.gq10
    public final void j(iq10 iq10Var) {
        this.b.j(iq10Var);
    }

    @Override // defpackage.k34
    public final void k(ArrayList arrayList) {
        this.b.k(arrayList);
    }

    @Override // defpackage.k34
    public final void l(ArrayList arrayList) {
        this.b.l(arrayList);
    }

    @Override // defpackage.k34
    public final boolean n() {
        return this.b.n();
    }

    @Override // defpackage.k34
    public final void o(boolean z) {
        this.b.o(z);
    }

    @Override // defpackage.gq10
    public final void p(iq10 iq10Var) {
        this.b.p(iq10Var);
    }

    @Override // defpackage.k34
    public final lpi release() {
        return this.b.release();
    }
}
