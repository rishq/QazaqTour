package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ahx extends unh implements Function2 {
    public final /* synthetic */ o7l h;
    public final /* synthetic */ Function2 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ahx(o7l o7lVar, Function2 function2, int i, int i2) {
        super(2);
        this.h = o7lVar;
        this.i = function2;
        this.j = i;
        this.k = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iI0 = p45.i0(this.j | 1);
        boolean z = this.k;
        jq6.k(this.h, this.i, (rk5) obj, iI0, z ? 1 : 0);
        return Unit.a;
    }
}
