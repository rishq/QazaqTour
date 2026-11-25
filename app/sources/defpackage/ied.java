package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ied implements add {
    public final /* synthetic */ cls b;
    public final /* synthetic */ int c;
    public final /* synthetic */ add d;

    public ied(cls clsVar, int i, add addVar) {
        this.b = clsVar;
        this.c = i;
        this.d = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        hed hedVar;
        if (continuation instanceof hed) {
            hedVar = (hed) continuation;
            int i = hedVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hedVar.j = i - Level.ALL_INT;
            } else {
                hedVar = new hed(this, continuation);
            }
        } else {
            hedVar = new hed(this, continuation);
        }
        Object obj2 = hedVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hedVar.j;
        if (i2 == 0) {
            hzg.W(obj2);
            cls clsVar = this.b;
            int i3 = clsVar.b;
            if (i3 < this.c) {
                clsVar.b = i3 + 1;
                return Unit.a;
            }
            hedVar.j = 1;
            if (this.d.emit(obj, hedVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }
}
