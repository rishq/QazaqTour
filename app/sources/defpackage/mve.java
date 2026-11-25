package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mve extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ ijc j;
    public final /* synthetic */ vie k;
    public final /* synthetic */ b1u l;
    public final /* synthetic */ pau m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mve(ijc ijcVar, vie vieVar, b1u b1uVar, pau pauVar, Continuation continuation) {
        super(2, continuation);
        this.j = ijcVar;
        this.k = vieVar;
        this.l = b1uVar;
        this.m = pauVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new mve(this.j, this.l, this.k, this.m, continuation);
            default:
                return new mve(this.j, this.k, this.l, this.m, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((mve) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        pau pauVar = this.m;
        b1u b1uVar = this.l;
        vie vieVar = this.k;
        ijc ijcVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zxm zxmVar = (zxm) ijcVar.b;
                vie vieVarC = b1uVar.c();
                this.i = true;
                Object objZ = zxmVar.z(vieVarC, vieVar, pauVar, this);
                return objZ == vo6Var ? vo6Var : objZ;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zxm zxmVar2 = (zxm) ijcVar.b;
                vie vieVarC2 = b1uVar.c();
                this.i = true;
                Object objZ2 = zxmVar2.z(vieVar, vieVarC2, pauVar, this);
                return objZ2 == vo6Var2 ? vo6Var2 : objZ2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mve(ijc ijcVar, b1u b1uVar, vie vieVar, pau pauVar, Continuation continuation) {
        super(2, continuation);
        this.j = ijcVar;
        this.l = b1uVar;
        this.k = vieVar;
        this.m = pauVar;
    }
}
