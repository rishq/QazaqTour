package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f1s extends wpw {
    public final Function1 e;
    public int f;

    public f1s(long j, bqw bqwVar, Function1 function1) {
        super(j, bqwVar);
        this.e = function1;
        this.f = 1;
    }

    @Override // defpackage.wpw
    public final void c() {
        if (this.c) {
            return;
        }
        l();
        super.c();
    }

    @Override // defpackage.wpw
    public final Function1 e() {
        return this.e;
    }

    @Override // defpackage.wpw
    public final boolean f() {
        return true;
    }

    @Override // defpackage.wpw
    public final Function1 i() {
        return null;
    }

    @Override // defpackage.wpw
    public final void k() {
        this.f++;
    }

    @Override // defpackage.wpw
    public final void l() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            a();
        }
    }

    @Override // defpackage.wpw
    public final void n(k6x k6xVar) {
        ftu ftuVar = cqw.a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // defpackage.wpw
    public final wpw u(Function1 function1) {
        cqw.v(this);
        return new gvm(this.b, this.a, cqw.i(function1, this.e, true), this);
    }

    @Override // defpackage.wpw
    public final void m() {
    }
}
