package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v8w implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ z8w d;

    public /* synthetic */ v8w(add addVar, z8w z8wVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = z8wVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        u8w u8wVar;
        y8w y8wVar;
        byte b = this.b;
        z8w z8wVar = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof u8w) {
                    u8wVar = (u8w) continuation;
                    int i = u8wVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        u8wVar.i = i - Level.ALL_INT;
                    } else {
                        u8wVar = new u8w(this, continuation);
                    }
                } else {
                    u8wVar = new u8w(this, continuation);
                }
                Object obj2 = u8wVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = u8wVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    ws10 ws10Var = z8wVar.b.a.k;
                    ws10Var.getClass();
                    Boolean boolValueOf = Boolean.valueOf(ws10Var.s());
                    u8wVar.i = 1;
                    if (addVar.emit(boolValueOf, u8wVar) == vo6Var) {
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
            default:
                if (continuation instanceof y8w) {
                    y8wVar = (y8w) continuation;
                    int i3 = y8wVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        y8wVar.i = i3 - Level.ALL_INT;
                    } else {
                        y8wVar = new y8w(this, continuation);
                    }
                } else {
                    y8wVar = new y8w(this, continuation);
                }
                Object obj3 = y8wVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = y8wVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    ws10 ws10Var2 = z8wVar.b.a.k;
                    ws10Var2.getClass();
                    onx onxVar = ws10Var2.i().a;
                    y8wVar.i = 1;
                    if (addVar.emit(onxVar, y8wVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
