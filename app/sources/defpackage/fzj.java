package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fzj extends unh implements Function2 {
    public final /* synthetic */ Object h;
    public final /* synthetic */ y3e i;
    public final /* synthetic */ byte j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public fzj(int i, y3e y3eVar, Object obj) {
        super(2);
        this.h = obj;
        this.i = y3eVar;
        this.j = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i = this.j | 1;
        f6j.b(this.h, this.i, (rk5) obj, i);
        return Unit.a;
    }
}
