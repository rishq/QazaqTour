package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbp extends lwx implements a4e {
    public boolean h;
    public /* synthetic */ nn9 i;
    public /* synthetic */ List j;
    public /* synthetic */ boolean k;
    public final /* synthetic */ ybp l;
    public final /* synthetic */ long m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pbp(ybp ybpVar, long j, Continuation continuation) {
        super(4, continuation);
        this.l = ybpVar;
        this.m = j;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        pbp pbpVar = new pbp(this.l, this.m, (Continuation) obj4);
        pbpVar.i = (nn9) obj;
        pbpVar.j = (List) obj2;
        pbpVar.k = zBooleanValue;
        return pbpVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object next;
        nn9 nn9Var = this.i;
        List list = this.j;
        boolean z = this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.h;
        if (z2) {
            if (z2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((uqa) next).b != this.m);
        boolean z3 = next != null;
        mq50 mq50Var = this.l.k;
        this.i = null;
        this.j = null;
        this.k = z;
        this.h = true;
        Object objU = mq50Var.u(this.m, nn9Var, z3, z, this);
        return objU == vo6Var ? vo6Var : objU;
    }
}
