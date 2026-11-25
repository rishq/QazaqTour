package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class roz implements ooz {
    public final soz a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Function1 c;

    public roz(soz sozVar, Function0 function0, Function1 function1) {
        this.b = function0;
        this.c = function1;
        this.a = sozVar;
    }

    @Override // defpackage.ooz
    public final void a() {
        this.b.invoke();
    }

    @Override // defpackage.ooz
    public final void b() {
        this.c.invoke(kqz.a);
    }

    @Override // defpackage.ooz
    public final void c() {
        this.c.invoke(tpz.a);
    }

    @Override // defpackage.ooz
    public final void d(boolean z) {
        this.c.invoke(new opz(z));
    }

    @Override // defpackage.ooz
    public final void e() {
        this.c.invoke(fqz.a);
    }

    @Override // defpackage.ooz
    public final i2v f() {
        return this.a;
    }

    @Override // defpackage.ooz
    public final void g() {
        this.c.invoke(vpz.a);
    }

    @Override // defpackage.ooz
    public final void h() {
        this.c.invoke(eqz.a);
    }

    @Override // defpackage.ooz
    public final void j() {
        this.c.invoke(spz.a);
    }

    @Override // defpackage.ooz
    public final void k() {
        this.c.invoke(gqz.a);
    }
}
