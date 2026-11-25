package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class whx implements i4w {
    public final i4w b;
    public final Function2 c;

    public whx(i4w i4wVar, Function2 function2) {
        this.b = i4wVar;
        this.c = function2;
    }

    @Override // defpackage.i4w
    public final List b() {
        return this.b.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        vhx vhxVar;
        if (continuation instanceof vhx) {
            vhxVar = (vhx) continuation;
            int i = vhxVar.j;
            if ((i & Level.ALL_INT) != 0) {
                vhxVar.j = i - Level.ALL_INT;
            } else {
                vhxVar = new vhx(this, continuation);
            }
        } else {
            vhxVar = new vhx(this, continuation);
        }
        Object obj = vhxVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = vhxVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            uhx uhxVar = new uhx(addVar, this.c);
            vhxVar.j = 1;
            if (this.b.collect(uhxVar, vhxVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }
}
