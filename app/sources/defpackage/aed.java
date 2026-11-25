package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class aed implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ zks c;
    public final /* synthetic */ add d;

    public /* synthetic */ aed(zks zksVar, add addVar, byte b) {
        this.b = b;
        this.c = zksVar;
        this.d = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(int i, Continuation continuation) {
        r4x r4xVar;
        if (continuation instanceof r4x) {
            r4xVar = (r4x) continuation;
            int i2 = r4xVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                r4xVar.j = i2 - Level.ALL_INT;
            } else {
                r4xVar = new r4x(this, continuation);
            }
        } else {
            r4xVar = new r4x(this, continuation);
        }
        Object obj = r4xVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = r4xVar.j;
        if (i3 == 0) {
            hzg.W(obj);
            if (i > 0) {
                zks zksVar = this.c;
                if (!zksVar.b) {
                    zksVar.b = true;
                    h5w h5wVar = h5w.START;
                    r4xVar.j = 1;
                    if (this.d.emit(h5wVar, r4xVar) == vo6Var) {
                        return vo6Var;
                    }
                }
            }
            return Unit.a;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        zdd zddVar;
        switch (this.b) {
            case 0:
                if (continuation instanceof zdd) {
                    zddVar = (zdd) continuation;
                    int i = zddVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        zddVar.j = i - Level.ALL_INT;
                    } else {
                        zddVar = new zdd(this, continuation);
                    }
                } else {
                    zddVar = new zdd(this, continuation);
                }
                Object obj2 = zddVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = zddVar.j;
                if (i2 == 0) {
                    hzg.W(obj2);
                    this.c.b = false;
                    zddVar.j = 1;
                    if (this.d.emit(obj, zddVar) == vo6Var) {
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
                return b(((Number) obj).intValue(), continuation);
        }
    }
}
