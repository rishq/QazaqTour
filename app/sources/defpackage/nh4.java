package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.internal.ChildCancelledException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nh4 implements add {
    public final /* synthetic */ els b;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ oh4 d;
    public final /* synthetic */ add e;

    public nh4(els elsVar, to6 to6Var, oh4 oh4Var, add addVar) {
        this.b = elsVar;
        this.c = to6Var;
        this.d = oh4Var;
        this.e = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        mh4 mh4Var;
        if (continuation instanceof mh4) {
            mh4Var = (mh4) continuation;
            int i = mh4Var.k;
            if ((i & Level.ALL_INT) != 0) {
                mh4Var.k = i - Level.ALL_INT;
            } else {
                mh4Var = new mh4(this, continuation);
            }
        } else {
            mh4Var = new mh4(this, continuation);
        }
        Object obj2 = mh4Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = mh4Var.k;
        els elsVar = this.b;
        if (i2 == 0) {
            hzg.W(obj2);
            m7h m7hVar = (m7h) elsVar.b;
            if (m7hVar != null) {
                m7hVar.a(new ChildCancelledException());
                mh4Var.h = obj;
                mh4Var.k = 1;
                if (m7hVar.w(mh4Var) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = mh4Var.h;
            hzg.W(obj2);
        }
        elsVar.b = ln1.f0(this.c, null, yo6.UNDISPATCHED, new lh4(this.d, this.e, obj, null), 1);
        return Unit.a;
    }
}
