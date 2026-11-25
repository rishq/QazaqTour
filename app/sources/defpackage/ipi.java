package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ipi extends lwx implements Function2 {
    public final /* synthetic */ jpi h;
    public final /* synthetic */ ArrayList i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ipi(jpi jpiVar, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.h = jpiVar;
        this.i = arrayList;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ipi(this.h, this.i, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ipi) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        jpi jpiVar = this.h;
        ly10 ly10Var = jpiVar.s.m;
        ly10Var.getClass();
        py10 py10Var = ly10Var.a;
        py10Var.getClass();
        List<fy10> list = (List) khg.x0(py10Var.a, false, true, new zd00(py10Var, this.i, (byte) 25));
        for (fy10 fy10Var : list) {
            jpiVar.Y(new dpi(fy10Var.getLocalId(), fy10Var.getRemoteId(), null, 0L, 0L, fy10Var.getUserId()));
        }
        return list;
    }
}
