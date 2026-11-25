package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b27 {
    public final u8t a;
    public final e6x b;
    public final ku5 c;

    public b27(u8t u8tVar) {
        this.a = u8tVar;
        e6x e6xVarO = al6.O(null);
        this.b = e6xVarO;
        this.c = new ku5(e6xVarO, (byte) 1);
    }

    public final ku5 a() {
        return this.c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(x17 x17Var, yk6 yk6Var) {
        y17 y17Var;
        if (yk6Var instanceof y17) {
            y17Var = (y17) yk6Var;
            int i = y17Var.j;
            if ((i & Level.ALL_INT) != 0) {
                y17Var.j = i - Level.ALL_INT;
            } else {
                y17Var = new y17(this, yk6Var);
            }
        } else {
            y17Var = new y17(this, yk6Var);
        }
        Object objC = y17Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = y17Var.j;
        if (i2 == 0) {
            hzg.W(objC);
            y17Var.j = 1;
            objC = this.a.c(x17Var, y17Var);
            if (objC == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objC);
        }
        MapIdentifier mapIdentifier = (MapIdentifier) objC;
        if (mapIdentifier != null) {
            this.b.m(null, new tc5(mapIdentifier));
        }
        return Unit.a;
    }
}
