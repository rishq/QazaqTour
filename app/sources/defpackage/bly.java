package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bly extends lwx implements y3e {
    public boolean h;
    public /* synthetic */ s3r i;
    public /* synthetic */ long j;
    public final /* synthetic */ to6 k;
    public final /* synthetic */ uhl l;
    public final /* synthetic */ lgl m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bly(to6 to6Var, uhl uhlVar, lgl lglVar, Continuation continuation) {
        super(3, continuation);
        this.k = to6Var;
        this.l = uhlVar;
        this.m = lglVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((z1o) obj2).a;
        uhl uhlVar = this.l;
        lgl lglVar = this.m;
        bly blyVar = new bly(this.k, uhlVar, lglVar, (Continuation) obj3);
        blyVar.i = (s3r) obj;
        blyVar.j = j;
        return blyVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        to6 to6Var = this.k;
        if (!z) {
            hzg.W(obj);
            s3r s3rVar = this.i;
            ln1.f0(to6Var, null, null, new q1((Object) this.l, this.j, (Object) this.m, (Continuation) null, (byte) 16), 3);
            this.h = true;
            obj = s3rVar.u(this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        ln1.f0(to6Var, null, null, new ep5(this.l, ((Boolean) obj).booleanValue(), this.m, (Continuation) null), 3);
        return Unit.a;
    }
}
