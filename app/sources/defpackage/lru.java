package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lru extends lwx implements a4e {
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public /* synthetic */ boolean l;
    public /* synthetic */ boolean m;
    public /* synthetic */ boolean n;
    public final /* synthetic */ zdk o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lru(zdk zdkVar, Continuation continuation) {
        super(4, continuation);
        this.o = zdkVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        lru lruVar = new lru(this.o, (Continuation) obj4);
        lruVar.l = zBooleanValue;
        lruVar.m = zBooleanValue2;
        lruVar.n = zBooleanValue3;
        return lruVar.invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z = this.l;
        boolean z2 = this.m;
        boolean z3 = this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z4 = this.k;
        if (!z4) {
            hzg.W(obj);
            kpe kpeVar = (kpe) this.o.c;
            afe afeVar = afe.b;
            this.l = z;
            this.m = z2;
            this.n = z3;
            this.h = z;
            this.i = z2;
            this.j = z3;
            this.k = true;
            obj = kpeVar.a(afeVar, this);
            if (obj == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z4) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = this.j;
            z2 = this.i;
            z = this.h;
            hzg.W(obj);
        }
        return new kru(z, z2, z3, (i1r) obj);
    }
}
