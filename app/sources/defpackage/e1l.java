package defpackage;

import androidx.media3.common.a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e1l implements x2b {
    public final x2b a;
    public final gbz b;

    public e1l(x2b x2bVar, gbz gbzVar) {
        this.a = x2bVar;
        this.b = gbzVar;
    }

    @Override // defpackage.x2b
    public final boolean a(int i, long j) {
        return this.a.a(i, j);
    }

    @Override // defpackage.x2b
    public final int b() {
        return this.a.b();
    }

    @Override // defpackage.x2b
    public final void c() {
        this.a.c();
    }

    @Override // defpackage.x2b
    public final boolean d(long j, nl4 nl4Var, List list) {
        return this.a.d(j, nl4Var, list);
    }

    @Override // defpackage.x2b
    public final a e(int i) {
        return this.b.d[this.a.f(i)];
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof e1l)) {
            return this.b.equals(((e1l) obj).b);
        }
        return false;
    }

    @Override // defpackage.x2b
    public final int f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.x2b
    public final void g() {
        this.a.g();
    }

    @Override // defpackage.x2b
    public final boolean h(int i, long j) {
        return this.a.h(i, j);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.x2b
    public final void i(float f) {
        this.a.i(f);
    }

    @Override // defpackage.x2b
    public final Object j() {
        return this.a.j();
    }

    @Override // defpackage.x2b
    public final void k() {
        this.a.k();
    }

    @Override // defpackage.x2b
    public final int l(int i) {
        return this.a.l(i);
    }

    @Override // defpackage.x2b
    public final int length() {
        return this.a.length();
    }

    @Override // defpackage.x2b
    public final void m(long j, long j2, long j3, List list, dpk[] dpkVarArr) {
        this.a.m(j, j2, j3, list, dpkVarArr);
    }

    @Override // defpackage.x2b
    public final gbz n() {
        return this.b;
    }

    @Override // defpackage.x2b
    public final void o(boolean z) {
        this.a.o(z);
    }

    @Override // defpackage.x2b
    public final void p() {
        this.a.p();
    }

    @Override // defpackage.x2b
    public final int q() {
        return this.a.q();
    }

    @Override // defpackage.x2b
    public final a r() {
        return this.b.d[this.a.q()];
    }

    @Override // defpackage.x2b
    public final int s() {
        return this.a.s();
    }

    @Override // defpackage.x2b
    public final void t() {
        this.a.t();
    }

    @Override // defpackage.x2b
    public final int u(List list, long j) {
        return this.a.u(list, j);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e1l) {
            return this.a.equals(((e1l) obj).a);
        }
        return false;
    }
}
