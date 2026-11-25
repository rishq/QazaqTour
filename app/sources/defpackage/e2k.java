package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.MapIdentifier;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e2k implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ycd c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e2k(ycd ycdVar, Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = ycdVar;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        c2k c2kVar;
        c4k c4kVar;
        l4x l4xVar;
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        ycd ycdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof c2k) {
                    c2kVar = (c2k) continuation;
                    int i = c2kVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        c2kVar.i = i - Level.ALL_INT;
                    } else {
                        c2kVar = new c2k(this, continuation);
                    }
                } else {
                    c2kVar = new c2k(this, continuation);
                }
                Object obj4 = c2kVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = c2kVar.i;
                if (i2 == 0) {
                    hzg.W(obj4);
                    pm pmVar = new pm(addVar, (g2k) obj3, (qlo) obj2, (Boolean) obj);
                    c2kVar.i = 1;
                    if (ycdVar.collect(pmVar, c2kVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof c4k) {
                    c4kVar = (c4k) continuation;
                    int i3 = c4kVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        c4kVar.i = i3 - Level.ALL_INT;
                    } else {
                        c4kVar = new c4k(this, continuation);
                    }
                } else {
                    c4kVar = new c4k(this, continuation);
                }
                c4k c4kVar2 = c4kVar;
                Object obj5 = c4kVar2.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = c4kVar2.i;
                if (i4 == 0) {
                    hzg.W(obj5);
                    jn6 jn6Var = new jn6(addVar, (String) obj3, (g4k) obj2, (MapIdentifier) obj, (byte) 3);
                    c4kVar2.i = 1;
                    if (((nfd) ycdVar).collect(jn6Var, c4kVar2) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            default:
                if (continuation instanceof l4x) {
                    l4xVar = (l4x) continuation;
                    int i5 = l4xVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        l4xVar.i = i5 - Level.ALL_INT;
                    } else {
                        l4xVar = new l4x(this, continuation);
                    }
                } else {
                    l4xVar = new l4x(this, continuation);
                }
                Object obj6 = l4xVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = l4xVar.i;
                if (i6 == 0) {
                    hzg.W(obj6);
                    jn6 jn6Var2 = new jn6(addVar, (n4x) obj3, (php) obj2, (hvp) obj, (byte) 5);
                    l4xVar.i = 1;
                    if (ycdVar.collect(jn6Var2, l4xVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
        }
    }
}
