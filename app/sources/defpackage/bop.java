package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bop extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ iop i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bop(iop iopVar, Continuation continuation) {
        super(2, continuation);
        this.i = iopVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        bop bopVar = new bop(this.i, continuation);
        bopVar.h = obj;
        return bopVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bop) create((z1e) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        z1e z1eVar = (z1e) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        ofa.a aVar = z1eVar.g;
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            List photos = aVar.getPhotos();
            fctVar = new qip(photos != null ? baq.a(photos) : y9a.b);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        return fb20.C(fb20.E(fctVar), this.i.c);
    }
}
