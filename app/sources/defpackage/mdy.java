package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mdy extends act implements Function2 {
    public y1x h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ to6 k;
    public final /* synthetic */ bly l;
    public final /* synthetic */ kbx m;
    public final /* synthetic */ a4r n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mdy(to6 to6Var, bly blyVar, kbx kbxVar, a4r a4rVar, Continuation continuation) {
        super(2, continuation);
        this.k = to6Var;
        this.l = blyVar;
        this.m = kbxVar;
        this.n = a4rVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        mdy mdyVar = new mdy(this.k, this.l, this.m, this.n, continuation);
        mdyVar.j = obj;
        return mdyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((mdy) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0078  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        y1x y1xVarF0;
        swx swxVar;
        m7h m7hVar;
        ssq ssqVar;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        to6 to6Var = this.k;
        a4r a4rVar = this.n;
        if (b == 0) {
            hzg.W(obj);
            swx swxVar2 = (swx) this.j;
            y1xVarF0 = ln1.f0(to6Var, null, yo6.UNDISPATCHED, new ldy(a4rVar, null, (byte) 0), 1);
            this.j = swxVar2;
            this.h = y1xVarF0;
            this.i = (byte) 1;
            Object objB = sdy.b(swxVar2, this, 3);
            if (objB != vo6Var) {
                swxVar = swxVar2;
                obj = objB;
            }
            return vo6Var;
        }
        if (b == 1) {
            y1xVarF0 = this.h;
            swxVar = (swx) this.j;
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m7hVar = (m7h) this.j;
            hzg.W(obj);
        }
        ssqVar = (ssq) obj;
        if (ssqVar == null) {
            sdy.g(to6Var, m7hVar, new rv6(a4rVar, null, (byte) 7));
        } else {
            ssqVar.a();
            sdy.g(to6Var, m7hVar, new kdy(a4rVar, null, (byte) 0));
            this.m.invoke(new z1o(ssqVar.c));
        }
        return Unit.a;
        ssq ssqVar2 = (ssq) obj;
        ssqVar2.a();
        qxs qxsVar = sdy.a;
        bly blyVar = this.l;
        if (blyVar != qxsVar) {
            sdy.g(to6Var, y1xVarF0, new ed1(blyVar, a4rVar, ssqVar2, null, HttpConstants.CR));
        }
        this.j = y1xVarF0;
        this.h = null;
        this.i = (byte) 2;
        obj = sdy.j(swxVar, nsq.Main, this);
        if (obj != vo6Var) {
            m7hVar = y1xVarF0;
            ssqVar = (ssq) obj;
            if (ssqVar == null) {
                sdy.g(to6Var, m7hVar, new rv6(a4rVar, null, (byte) 7));
            } else {
                ssqVar.a();
                sdy.g(to6Var, m7hVar, new kdy(a4rVar, null, (byte) 0));
                this.m.invoke(new z1o(ssqVar.c));
            }
            return Unit.a;
        }
        return vo6Var;
    }
}
