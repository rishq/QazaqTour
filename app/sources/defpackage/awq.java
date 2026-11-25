package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class awq extends unh implements Function0 {
    public final /* synthetic */ dls h;
    public final /* synthetic */ bwq i;
    public final /* synthetic */ qug j;
    public final /* synthetic */ long k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awq(dls dlsVar, bwq bwqVar, qug qugVar, long j, long j2) {
        super(0);
        this.h = dlsVar;
        this.i = bwqVar;
        this.j = qugVar;
        this.k = j;
        this.l = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        bwq bwqVar = this.i;
        this.h.b = bwqVar.getPositionProvider().b(this.j, this.k, bwqVar.getParentLayoutDirection(), this.l);
        return Unit.a;
    }
}
