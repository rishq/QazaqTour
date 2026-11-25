package defpackage;

import androidx.constraintlayout.core.parser.CLParsingException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zlm extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlm(xxu xxuVar, Function1 function1, int i, String str, Continuation continuation) {
        super(2, continuation);
        this.j = xxuVar;
        this.k = function1;
        this.i = i;
        this.l = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                zlm zlmVar = new zlm((esm) obj4, (thm) obj3, (ugm) obj2, continuation);
                zlmVar.i = ((Number) obj).intValue();
                return zlmVar;
            default:
                return new zlm((xxu) obj4, (Function1) obj3, this.i, (String) obj2, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((zlm) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((zlm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws CLParsingException {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        Object obj4 = this.j;
        switch (b) {
            case 0:
                int i = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = ((dsm) ((esm) obj4)).h.c2;
                Integer numValueOf = Integer.valueOf(i);
                e6xVar.getClass();
                e6xVar.m(null, numValueOf);
                iim iimVarC = ((thm) obj3).c();
                ipa ipaVar = omm.a;
                if (!Intrinsics.f(iimVarC, him.a) && !Intrinsics.f(iimVarC, gim.a)) {
                    ((ugm) obj2).I(i);
                }
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                w04 w04Var = ((xxu) obj4).c;
                if (w04Var != null) {
                    w04Var.invoke();
                }
                ((Function1) obj3).invoke(new upz(this.i, (String) obj2));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlm(esm esmVar, thm thmVar, ugm ugmVar, Continuation continuation) {
        super(2, continuation);
        this.j = esmVar;
        this.k = thmVar;
        this.l = ugmVar;
    }
}
