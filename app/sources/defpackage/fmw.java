package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fmw implements ahz {
    public final ahz a;
    public final int b;
    public final Function1 c;
    public final Function1 d;

    public fmw(ahz ahzVar, int i, Function1 function1, Function1 function2) {
        ahzVar.getClass();
        function1.getClass();
        function2.getClass();
        this.a = ahzVar;
        this.b = i;
        this.c = function1;
        this.d = function2;
    }

    @Override // defpackage.ahz
    public final void a(long j, b40.c cVar, b40.a aVar) {
        this.a.a(j, cVar, aVar);
    }

    @Override // defpackage.ahz
    public final void b(long j) {
        this.a.b(j);
    }

    @Override // defpackage.ahz
    public final void c(long j) {
        this.d.invoke(new v30(j));
    }

    @Override // defpackage.ahz
    public final void d(int i, long j) {
        this.a.d(i, j);
    }

    @Override // defpackage.ahz
    public final void e() {
        this.a.e();
    }

    @Override // defpackage.ahz
    public final void f(long j) {
        this.a.f(j);
    }

    @Override // defpackage.ahz
    public final void i(long j) {
        this.c.invoke(new ilw(this.b, j));
        this.a.i(j);
    }
}
