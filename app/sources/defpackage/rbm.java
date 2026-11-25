package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rbm extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ tbm l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rbm(Continuation continuation, tbm tbmVar, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = tbmVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        tbm tbmVar = this.l;
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj3;
        switch (b) {
            case 0:
                rbm rbmVar = new rbm(continuation, tbmVar, (byte) 0);
                rbmVar.j = addVar;
                rbmVar.k = obj2;
                return rbmVar.invokeSuspend(Unit.a);
            default:
                rbm rbmVar2 = new rbm(continuation, tbmVar, (byte) 1);
                rbmVar2.j = addVar;
                rbmVar2.k = obj2;
                return rbmVar2.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        add addVar;
        ycd ycdVarC;
        byte b = this.h;
        tbm tbmVar = this.l;
        Continuation continuation = null;
        switch (b) {
            case 0:
                add addVar2 = this.j;
                Object obj2 = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (((Boolean) obj2).booleanValue()) {
                        addVar = null;
                        z = true;
                        ycdVarC = ued.c(new nfd(tbmVar.f, tbmVar.g, new sbm(3, null)), new rbm(0 == true ? 1 : 0, tbmVar, 1 == true ? 1 : 0));
                    } else {
                        z = true;
                        addVar = null;
                        ycdVarC = w9a.b;
                    }
                    this.j = addVar;
                    this.k = addVar;
                    this.i = z;
                    if (uq50.B(addVar2, ycdVarC, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar3 = this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    Pair pair = (Pair) obj3;
                    v30 v30Var = (v30) pair.b;
                    b40.a aVar = (b40.a) pair.c;
                    long j = v30Var != null ? v30Var.a : 0L;
                    skd skdVar = tbmVar.c;
                    s4j s4jVar = new s4j(new vz2((ycd[]) CollectionsKt.M0(iz4.j(eo1.m(p45.G(new dm(new ucb(ued.c(j740.w(new efb(cn1.i(((jtj) ((itj) skdVar.b)).a()), (byte) 3), new bxe((byte) 0), j740.g), new v8(continuation, (Object) skdVar, (byte) 27)), skdVar, (byte) 18), (byte) 17), (io6) skdVar.e), "GetTileDownloadResourcesFlow", null), tbmVar.b.a(j, aVar != null ? aVar.m28unboximpl() : 0L), tbmVar.a.h(j), tbmVar.h, tbmVar.d.b(0L), ((zif) tbmVar.e).a(afe.b))).toArray(new ycd[0]), (byte) 6), tbmVar, (byte) 17);
                    this.j = null;
                    this.k = null;
                    this.i = 1;
                    if (uq50.B(addVar3, s4jVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
