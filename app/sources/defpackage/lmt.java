package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lmt implements qnt {
    public final /* synthetic */ Function1 b;

    public lmt(Function1 function1) {
        this.b = function1;
    }

    @Override // defpackage.qnt
    public final void B1(long j, long j2, long j3, pjt pjtVar) {
        pjtVar.getClass();
        this.b.invoke(new clt(j, j2, j3, pjtVar));
    }

    @Override // defpackage.qnt
    public final void w3(cot cotVar) {
        cotVar.getClass();
        this.b.invoke(new blt(cotVar));
    }
}
