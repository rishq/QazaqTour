package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fkg extends lwx implements Function2 {
    public /* synthetic */ float h;

    public fkg() {
        super(2, null);
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        fkg fkgVar = new fkg(2, continuation);
        fkgVar.h = ((Number) obj).floatValue();
        return fkgVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fkg) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        return Boolean.valueOf(this.h > 0.0f);
    }
}
