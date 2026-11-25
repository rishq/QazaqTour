package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jkk {
    public final ydn a;
    public final yza b;

    public jkk(ydn ydnVar, yza yzaVar) {
        this.a = ydnVar;
        this.b = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, List list, yk6 yk6Var) {
        ikk ikkVar;
        Object objC;
        if (yk6Var instanceof ikk) {
            ikkVar = (ikk) yk6Var;
            int i = ikkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ikkVar.j = i - Level.ALL_INT;
            } else {
                ikkVar = new ikk(this, yk6Var);
            }
        } else {
            ikkVar = new ikk(this, yk6Var);
        }
        Object obj = ikkVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ikkVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            yye yyeVar = new yye(this, j, list, null, (byte) 3);
            ikkVar.j = 1;
            objC = this.b.c(yyeVar, ikkVar);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objC = ((gct) obj).b;
        }
        Throwable thB = gct.b(objC);
        if (thB == null) {
            return evg.n;
        }
        y.b("MarkNotificationAsReadThroughApi", "Could not mark notifications as read", thB);
        return chg.n;
    }
}
