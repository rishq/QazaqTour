package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gvm extends wpw {
    public final Function1 e;
    public final wpw f;

    public gvm(long j, bqw bqwVar, Function1 function1, wpw wpwVar) {
        super(j, bqwVar);
        this.e = function1;
        this.f = wpwVar;
        wpwVar.k();
    }

    @Override // defpackage.wpw
    public final void c() {
        if (this.c) {
            return;
        }
        long j = this.b;
        wpw wpwVar = this.f;
        if (j != wpwVar.g()) {
            a();
        }
        wpwVar.l();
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
    public final wpw u(Function1 function1) {
        return new gvm(this.b, this.a, cqw.i(function1, this.e, true), this.f);
    }
}
