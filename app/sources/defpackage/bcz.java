package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bcz extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ pcz i;
    public final /* synthetic */ boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bcz(pcz pczVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = pczVar;
        this.j = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new bcz(this.i, this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bcz) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object objO;
        String strValueOf;
        pcz pczVar = this.i;
        m4w m4wVar = pczVar.k0;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            this.h = true;
            objO = cn3.O(m4wVar, this);
            if (objO == vo6Var) {
                return vo6Var;
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objO = obj;
        }
        sbz sbzVar = (sbz) objO;
        if (sbzVar == null) {
            return null;
        }
        m4wVar.a(null);
        tcz tczVar = pczVar.x;
        long j = sbzVar.a;
        long j2 = sbzVar.b;
        b40.a aVar = sbzVar.c;
        v30 v30Var = sbzVar.d;
        long j3 = sbzVar.e;
        long j4 = sbzVar.f;
        long j5 = sbzVar.g;
        String str = sbzVar.h;
        rdz rdzVar = sbzVar.i;
        hz0 hz0Var = tczVar.a;
        String strValueOf2 = String.valueOf(wu9.f(j));
        String strValueOf3 = String.valueOf(j2);
        String strValueOf4 = String.valueOf(v30Var != null ? v30Var.a : 0L);
        String strValueOf5 = String.valueOf(aVar != null ? aVar.m28unboximpl() : 0L);
        cv9 cv9Var = cv9.SECONDS;
        String strValueOf6 = String.valueOf(wu9.q(j3, cv9Var));
        String strValueOf7 = String.valueOf(wu9.q(j4, cv9Var));
        hz0Var.b(new b5m(String.valueOf(str), rdzVar != null ? rdzVar.d : "", (rdzVar == null || (strValueOf = String.valueOf(rdzVar.a)) == null) ? "" : strValueOf, rdzVar != null ? rdzVar.c : "", rdzVar != null ? rdzVar.b : "", String.valueOf(wu9.f(j5)), strValueOf5, strValueOf3, strValueOf2, strValueOf7, strValueOf6, strValueOf4, Boolean.valueOf(this.j)));
        return Unit.a;
    }
}
