package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ftt extends lwx implements Function2 {
    public Object h;
    public byte i;
    public final /* synthetic */ gtt j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ftt(gtt gttVar, Function1 function1, long j, Continuation continuation) {
        super(2, continuation);
        this.j = gttVar;
        this.k = function1;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ftt(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ftt) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        jft jftVar;
        rrt rrtVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        gtt gttVar = this.j;
        try {
            if (b == 0) {
                hzg.W(obj);
                jftVar = gttVar.h;
                Function1 function1 = this.k;
                this.h = jftVar;
                this.i = (byte) 1;
                obj = function1.invoke(this);
                if (obj == vo6Var) {
                }
                return vo6Var;
            }
            if (b == 1) {
                jftVar = (jft) this.h;
                hzg.W(obj);
            } else {
                if (b != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rrtVar = (rrt) this.h;
                hzg.W(obj);
            }
            return new oyi(rrtVar);
            bmt.e eVar = (bmt.e) obj;
            jftVar.getClass();
            eVar.getClass();
            rrt rrtVarC = kft.c(eVar);
            m7j m7jVar = gttVar.d;
            long j = this.l;
            this.h = rrtVarC;
            this.i = (byte) 2;
            m7jVar.c.getClass();
            ght ghtVarA = srt.a(rrtVarC);
            Object objH = m7jVar.j.h(j, ghtVarA.a, ghtVarA.b, this);
            if (objH != vo6Var) {
                objH = Unit.a;
            }
            if (objH != vo6Var) {
                rrtVar = rrtVarC;
                return new oyi(rrtVar);
            }
            return vo6Var;
        } catch (Exception e) {
            return new lyi(e);
        }
    }
}
