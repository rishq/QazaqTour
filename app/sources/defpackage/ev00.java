package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ev00 implements ahz {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ uv00 b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ Function1 d;

    public ev00(Function1 function1, uv00 uv00Var, Function1 function2, Function1 function3) {
        this.a = function1;
        this.b = uv00Var;
        this.c = function2;
        this.d = function3;
    }

    @Override // defpackage.ahz
    public final void b(long j) {
        this.a.invoke(this.b);
    }

    @Override // defpackage.ahz
    public final void c(long j) {
        this.c.invoke(new v30(j));
    }

    @Override // defpackage.ahz
    public final void f(long j) {
        this.d.invoke(new v30(j));
    }

    @Override // defpackage.ahz
    public final void i(long j) {
        this.a.invoke(this.b);
    }

    @Override // defpackage.ahz
    public final void e() {
    }

    @Override // defpackage.ahz
    public final void d(int i, long j) {
    }

    @Override // defpackage.ahz
    public final void a(long j, b40.c cVar, b40.a aVar) {
    }
}
