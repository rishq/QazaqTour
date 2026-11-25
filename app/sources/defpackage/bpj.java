package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bpj extends unh implements Function1 {
    public final /* synthetic */ List h;
    public final /* synthetic */ npj i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bpj(List list, npj npjVar, int i, Function1 function1) {
        super(1);
        this.h = list;
        this.i = npjVar;
        this.j = i;
        this.k = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        m0i m0iVar = (m0i) obj;
        m0iVar.getClass();
        List list = this.h;
        m0iVar.f(list.size(), null, new mng(list, (byte) 6), new gh5(true, -632812321, new w21(list, this.i, this.j, this.k)));
        return Unit.a;
    }
}
