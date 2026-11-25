package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ipj extends unh implements Function2 {
    public final /* synthetic */ npj h;
    public final /* synthetic */ Function0 i;
    public final /* synthetic */ Function0 j;
    public final /* synthetic */ Function0 k;
    public final /* synthetic */ boolean l;
    public final /* synthetic */ int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipj(npj npjVar, Function0 function0, Function0 function1, Function0 function2, boolean z, int i) {
        super(2);
        this.h = npjVar;
        this.i = function0;
        this.j = function1;
        this.k = function2;
        this.l = z;
        this.m = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int i = this.m | 1;
        this.h.e(i, (rk5) obj, this.i, this.j, this.k, this.l);
        return Unit.a;
    }
}
