package defpackage;

import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fkz implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ qkz d;
    public final /* synthetic */ int e;

    public /* synthetic */ fkz(add addVar, qkz qkzVar, int i, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = qkzVar;
        this.e = i;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ekz ekzVar;
        ikz ikzVar;
        byte b = this.b;
        int i = this.e;
        qkz qkzVar = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof ekz) {
                    ekzVar = (ekz) continuation;
                    int i2 = ekzVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        ekzVar.i = i2 - Level.ALL_INT;
                    } else {
                        ekzVar = new ekz(this, continuation);
                    }
                } else {
                    ekzVar = new ekz(this, continuation);
                }
                Object obj2 = ekzVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = ekzVar.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    ZonedDateTime zonedDateTimeB6 = qkzVar.B6(i, (Long) obj);
                    ekzVar.i = 1;
                    if (addVar.emit(zonedDateTimeB6, ekzVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof ikz) {
                    ikzVar = (ikz) continuation;
                    int i4 = ikzVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        ikzVar.i = i4 - Level.ALL_INT;
                    } else {
                        ikzVar = new ikz(this, continuation);
                    }
                } else {
                    ikzVar = new ikz(this, continuation);
                }
                Object obj3 = ikzVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = ikzVar.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    ZonedDateTime zonedDateTimeB7 = qkzVar.B6(i, new Long(((Number) obj).longValue()));
                    ikzVar.i = 1;
                    if (addVar.emit(zonedDateTimeB7, ikzVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
