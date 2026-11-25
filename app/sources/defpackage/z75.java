package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z75 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ long i;
    public final /* synthetic */ int j;
    public final /* synthetic */ bl20 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z75(bl20 bl20Var, long j, int i, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = bl20Var;
        this.i = j;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        bl20 bl20Var = this.k;
        switch (b) {
            case 0:
                return new z75((l85) bl20Var, this.i, this.j, continuation, (byte) 0);
            default:
                return new z75((oew) bl20Var, this.i, this.j, continuation, (byte) 1);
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
        return ((z75) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        byte b2 = 29;
        int i = this.j;
        long j = this.i;
        bl20 bl20Var = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                l85 l85Var = (l85) bl20Var;
                c06.b(l85Var.k, j, new Integer(i), 4);
                dl20 dl20Var = l85Var.c;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                toc tocVar = toc.a;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(tocVar);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00(dl20Var, tocVar, continuation, b2), 3);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                oew oewVar = (oew) bl20Var;
                c06.b(oewVar.g, j, new Integer(i), 4);
                dl20 dl20Var2 = oewVar.c;
                dl20Var2.getClass();
                qxa qxaVar2 = dl20Var2.c;
                mew mewVar = mew.a;
                if (qxaVar2 != null) {
                    ((p8b) qxaVar2).b(mewVar);
                }
                ln1.f0(a930.G(dl20Var2), null, null, new qs00(dl20Var2, mewVar, continuation, b2), 3);
                break;
        }
        return Unit.a;
    }
}
