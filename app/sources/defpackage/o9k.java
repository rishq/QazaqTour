package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o9k extends unh implements Function2 {
    public final /* synthetic */ o7l h;
    public final /* synthetic */ long i;
    public final /* synthetic */ byte j;
    public final /* synthetic */ long k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o9k(o7l o7lVar, long j, int i, long j2, int i2) {
        super(2);
        this.h = o7lVar;
        this.i = j;
        this.j = i;
        this.k = j2;
        this.l = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        baj.j(this.h, this.i, this.j, this.k, (rk5) obj, this.l | 1);
        return Unit.a;
    }
}
