package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sic extends lwx implements Function2 {
    public /* synthetic */ double h;
    public final /* synthetic */ wic i;
    public final /* synthetic */ af0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sic(wic wicVar, af0 af0Var, Continuation continuation) {
        super(2, continuation);
        this.i = wicVar;
        this.j = af0Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        sic sicVar = new sic(this.i, this.j, continuation);
        sicVar.h = ((ixa) obj).a;
        return sicVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        double d = ((ixa) obj).a;
        sic sicVar = new sic(this.i, this.j, (Continuation) obj2);
        sicVar.h = d;
        return sicVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        double d = this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        wic wicVar = this.i;
        vlc.a.C0099a c0099aA = wicVar.f.a();
        wicVar.a.b(new e65(this.j, c0099aA != null ? c0099aA.getName() : null, c0099aA != null ? c0099aA.getId() : null, c0099aA != null ? c0099aA.getType() : null, d));
        return Unit.a;
    }
}
