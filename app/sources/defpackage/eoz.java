package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eoz implements ypq {
    public final /* synthetic */ Function1 a;

    public eoz(Function1 function1) {
        this.a = function1;
    }

    @Override // defpackage.ypq
    public final void a() {
        this.a.invoke(orz.a);
    }

    @Override // defpackage.ypq
    public final void b(long j) {
        this.a.invoke(new qrz(j));
    }

    @Override // defpackage.ypq
    public final void c(long j, lqq lqqVar) {
        lqqVar.getClass();
        this.a.invoke(new prz(j, lqqVar));
    }
}
