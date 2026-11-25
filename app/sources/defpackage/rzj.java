package defpackage;

import com.qazaqtour.model.filter.Filter;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rzj extends lwx implements c4e {
    public int h;
    public Filter i;
    public boolean j;
    public /* synthetic */ int k;
    public /* synthetic */ Filter l;
    public /* synthetic */ r3c m;
    public /* synthetic */ boolean n;
    public final /* synthetic */ k1d o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzj(k1d k1dVar, Continuation continuation) {
        super(5, continuation);
        this.o = k1dVar;
    }

    @Override // defpackage.c4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj4).booleanValue();
        rzj rzjVar = new rzj(this.o, (Continuation) obj5);
        rzjVar.k = iIntValue;
        rzjVar.l = (Filter) obj2;
        rzjVar.m = (r3c) obj3;
        rzjVar.n = zBooleanValue;
        return rzjVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        int i = this.k;
        Filter filter = this.l;
        r3c r3cVar = this.m;
        boolean z = this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z2 = this.j;
        if (!z2) {
            hzg.W(obj);
            this.l = null;
            this.m = r3cVar;
            this.i = filter;
            this.k = i;
            this.n = z;
            this.h = i;
            this.j = true;
            obj = this.o.b(filter, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = this.h;
            filter = this.i;
            hzg.W(obj);
        }
        return new afo(i, filter, (List) obj, r3cVar.k, r3cVar.i, r3cVar.j, z);
    }
}
