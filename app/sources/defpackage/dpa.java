package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dpa extends unh implements Function1 {
    public final /* synthetic */ jdq h;
    public final /* synthetic */ long i;
    public final /* synthetic */ long j;
    public final /* synthetic */ cc1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpa(jdq jdqVar, long j, long j2, cc1 cc1Var) {
        super(1);
        this.h = jdqVar;
        this.i = j;
        this.j = j2;
        this.k = cc1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.i;
        long j2 = this.j;
        ((idq) obj).x(this.h, ((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)), 0.0f, this.k);
        return Unit.a;
    }
}
