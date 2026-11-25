package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kg30 extends unh implements Function1 {
    public final /* synthetic */ long h;
    public final /* synthetic */ long i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kg30(long j, long j2) {
        super(1);
        this.h = j;
        this.i = j2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        vh30 vh30Var = (vh30) obj;
        vh30Var.getClass();
        return Boolean.valueOf(vh30Var.a < this.h - this.i);
    }
}
