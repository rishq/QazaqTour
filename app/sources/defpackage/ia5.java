package defpackage;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ia5 extends lwx implements Function2 {
    public la5 h;
    public q15 i;
    public boolean j;
    public final /* synthetic */ q15 k;
    public final /* synthetic */ la5 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia5(q15 q15Var, la5 la5Var, Continuation continuation) {
        super(2, continuation);
        this.k = q15Var;
        this.l = la5Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ia5(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ia5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String strM630getUrlSuffixtX02TgY;
        q15 q15Var;
        la5 la5Var;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.j;
        if (!z) {
            hzg.W(obj);
            q15 q15Var2 = this.k;
            q15.a deleteLink = q15Var2.getDeleteLink();
            if (deleteLink != null && (strM630getUrlSuffixtX02TgY = deleteLink.m630getUrlSuffixtX02TgY()) != null) {
                la5 la5Var2 = this.l;
                e6x e6xVar = la5Var2.o;
                LinkedHashSet linkedHashSetH = nuv.h((Set) e6xVar.getValue(), luv.b(jys.m551boximpl(q15Var2.m626getIdDKY8Xjw())));
                e6xVar.getClass();
                e6xVar.m(null, linkedHashSetH);
                anc ancVar = la5Var2.f;
                this.h = la5Var2;
                this.i = q15Var2;
                this.j = true;
                Object objF = ancVar.f(strM630getUrlSuffixtX02TgY, this);
                if (objF == vo6Var) {
                    return vo6Var;
                }
                q15Var = q15Var2;
                obj = objF;
                la5Var = la5Var2;
            }
            return Unit.a;
        }
        if (!z) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        q15Var = this.i;
        la5Var = this.h;
        hzg.W(obj);
        ga gaVar = new ga((xmc) obj, q15Var, la5Var, (byte) 15);
        la5Var.getClass();
        la5Var.d.K2(gaVar);
        return Unit.a;
    }
}
