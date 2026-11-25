package defpackage;

import android.util.Log;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mkq extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ add j;
    public /* synthetic */ Throwable k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mkq() {
        super(3, null);
        this.h = (byte) 5;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        add addVar = (add) obj;
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                mkq mkqVar = new mkq(3, continuation, (byte) 0);
                mkqVar.j = addVar;
                mkqVar.k = th;
                return mkqVar.invokeSuspend(Unit.a);
            case 1:
                mkq mkqVar2 = new mkq(3, continuation, (byte) 1);
                mkqVar2.j = addVar;
                mkqVar2.k = th;
                return mkqVar2.invokeSuspend(Unit.a);
            case 2:
                mkq mkqVar3 = new mkq(3, continuation, (byte) 2);
                mkqVar3.j = addVar;
                mkqVar3.k = th;
                return mkqVar3.invokeSuspend(Unit.a);
            case 3:
                mkq mkqVar4 = new mkq(3, continuation, (byte) 3);
                mkqVar4.j = addVar;
                mkqVar4.k = th;
                return mkqVar4.invokeSuspend(Unit.a);
            case 4:
                mkq mkqVar5 = new mkq(3, continuation, (byte) 4);
                mkqVar5.j = addVar;
                mkqVar5.k = th;
                return mkqVar5.invokeSuspend(Unit.a);
            default:
                mkq mkqVar6 = new mkq(3, continuation, (byte) 5);
                mkqVar6.j = addVar;
                mkqVar6.k = th;
                return mkqVar6.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z = true;
        switch (this.h) {
            case 0:
                add addVar = this.j;
                Throwable th = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (!(th instanceof IOException)) {
                        throw th;
                    }
                    y.b("PlusEducationTopicRepository", "Error reading topic completions from dataStore", th);
                    y9a y9aVar = y9a.b;
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar.emit(y9aVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    add addVar2 = this.j;
                    Log.e("FirebaseSessionsRepo", "Error reading stored session data.", this.k);
                    ghl ghlVar = new ghl(z);
                    this.j = null;
                    this.i = true;
                    if (addVar2.emit(ghlVar, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                add addVar3 = this.j;
                Throwable th2 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    lyi lyiVar = new lyi(th2);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar3.emit(lyiVar, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                add addVar4 = this.j;
                Throwable th3 = this.k;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    lyi lyiVar2 = new lyi(th3);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar4.emit(lyiVar2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                add addVar5 = this.j;
                Throwable th4 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z6 = this.i;
                if (!z6) {
                    hzg.W(obj);
                    myi myiVar = new myi(th4);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar5.emit(myiVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z6) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar6 = this.j;
                Throwable th5 = this.k;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.i;
                if (!z7) {
                    hzg.W(obj);
                    ect ectVar = gct.c;
                    gct gctVar = new gct(hzg.p(th5));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar6.emit(gctVar, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mkq(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
