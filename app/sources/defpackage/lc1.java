package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lc1 extends unh implements Function1 {
    public final /* synthetic */ nc1 h;
    public final /* synthetic */ jdq i;
    public final /* synthetic */ long j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc1(nc1 nc1Var, jdq jdqVar, long j) {
        super(1);
        this.h = nc1Var;
        this.i = jdqVar;
        this.j = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zy zyVar = this.h.s.b;
        jdq jdqVar = this.i;
        idq.n((idq) obj, jdqVar, zyVar.a((((long) jdqVar.c) & 4294967295L) | (((long) jdqVar.b) << 32), this.j, huh.Ltr));
        return Unit.a;
    }
}
