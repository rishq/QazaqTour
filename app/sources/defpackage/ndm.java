package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ndm extends lwx implements Function2 {
    public a h;
    public com.alltrails.invalid.localmunity.service.privacy.a i;
    public h40 j;
    public byte k;
    public final /* synthetic */ a l;
    public final /* synthetic */ com.alltrails.invalid.localmunity.service.privacy.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndm(a aVar, com.alltrails.invalid.localmunity.service.privacy.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.l = aVar;
        this.m = aVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ndm(this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ndm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        com.alltrails.invalid.localmunity.service.privacy.a aVar;
        h40 h40Var;
        a aVar2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.k;
        a aVar3 = this.l;
        if (b == 0) {
            hzg.W(obj);
            aVar3.B6(new yzl(true));
            this.k = (byte) 1;
            obj = aVar3.K6(this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h40Var = this.j;
            aVar = this.i;
            aVar2 = this.h;
            hzg.W(obj);
        }
        if (!Intrinsics.f(aVar, com.alltrails.invalid.localmunity.service.privacy.a.Companion.getONLY_ME())) {
            mtm mtmVar = new mtm(h40Var);
            dgh[] dghVarArr = a.q2;
            aVar2.L6(mtmVar);
        }
        aVar3.B6(new yzl(false));
        return Unit.a;
        h40 h40Var2 = (h40) obj;
        if (h40Var2 != null) {
            this.h = aVar3;
            aVar = this.m;
            this.i = aVar;
            this.j = h40Var2;
            this.k = (byte) 2;
            if (aVar3.j.d(h40Var2, aVar, this) != vo6Var) {
                h40Var = h40Var2;
                aVar2 = aVar3;
                if (!Intrinsics.f(aVar, com.alltrails.invalid.localmunity.service.privacy.a.Companion.getONLY_ME())) {
                    mtm mtmVar2 = new mtm(h40Var);
                    dgh[] dghVarArr2 = a.q2;
                    aVar2.L6(mtmVar2);
                }
            }
            return vo6Var;
        }
        aVar3.B6(new yzl(false));
        return Unit.a;
    }
}
