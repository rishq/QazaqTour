package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kpg extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ opg j;
    public final /* synthetic */ laz k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kpg(opg opgVar, laz lazVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = opgVar;
        this.k = lazVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        laz lazVar = this.k;
        opg opgVar = this.j;
        switch (b) {
            case 0:
                kpg kpgVar = new kpg(opgVar, lazVar, continuation, (byte) 0);
                kpgVar.i = obj;
                return kpgVar;
            case 1:
                kpg kpgVar2 = new kpg(opgVar, lazVar, continuation, (byte) 1);
                kpgVar2.i = obj;
                return kpgVar2;
            default:
                kpg kpgVar3 = new kpg(opgVar, lazVar, continuation, (byte) 2);
                kpgVar3.i = obj;
                return kpgVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((kpg) create((opp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((kpg) create((ch6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((kpg) create((cf4) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        ze4 ze4Var;
        ze4 ze4Var2;
        byte b = this.h;
        laz lazVar = this.k;
        opg opgVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return opgVar.c.c0(lazVar, ((opp) obj2).a);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return opgVar.c.c0(lazVar, (ch6) obj2);
            default:
                cf4 cf4Var = (cf4) obj2;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                owm owmVar = opgVar.c;
                cf4Var.getClass();
                v12 v12Var = (v12) owmVar.c;
                List list = cf4Var.b;
                ff4 ff4Var = cf4Var.a;
                ArrayList arrayListA = v12Var.a(lazVar, list);
                jxo jxoVarB0 = owm.b0(arrayListA);
                return new oog(jxoVarB0 != null ? jxoVarB0.a : null, jxoVarB0 != null ? jxoVarB0.b : null, jxoVarB0 != null ? jxoVarB0.c : null, owmVar.l0(lazVar, arrayListA), y9a.b, (ff4Var == null || (ze4Var2 = ff4Var.c) == null) ? null : hj30.V(ze4Var2), (ff4Var == null || (ze4Var = ff4Var.c) == null) ? null : ze4Var.k, null, ff4Var != null ? ff4Var.a : null, ff4Var != null ? ff4Var.b : null);
        }
    }
}
