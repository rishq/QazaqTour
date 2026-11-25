package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m110 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ r110 c;

    public /* synthetic */ m110(r110 r110Var, byte b) {
        this.b = b;
        this.c = r110Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(boolean z, Continuation continuation) {
        l110 l110Var;
        Object value;
        Object value2;
        if (continuation instanceof l110) {
            l110Var = (l110) continuation;
            int i = l110Var.j;
            if ((i & Level.ALL_INT) != 0) {
                l110Var.j = i - Level.ALL_INT;
            } else {
                l110Var = new l110(this, continuation);
            }
        } else {
            l110Var = new l110(this, continuation);
        }
        Object objA = l110Var.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = l110Var.j;
        r110 r110Var = this.c;
        if (i2 == 0) {
            hzg.W(objA);
            if (!((Boolean) r110Var.o.b.getValue()).booleanValue()) {
                kpe kpeVar = r110Var.i;
                lfe lfeVar = lfe.b;
                l110Var.j = 1;
                objA = kpeVar.a(lfeVar, l110Var);
                if (objA == obj) {
                    return obj;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objA);
        i1r i1rVar = (i1r) objA;
        e6x e6xVar = r110Var.n;
        do {
            value = e6xVar.getValue();
            ((Boolean) value).getClass();
        } while (!e6xVar.k(value, Boolean.TRUE));
        e6x e6xVar2 = r110Var.j;
        do {
            value2 = e6xVar2.getValue();
        } while (!e6xVar2.k(value2, g210.a((g210) value2, null, null, false, false, new a210(i1rVar), 15)));
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        byte b = this.b;
        r110 r110Var = this.c;
        switch (b) {
            case 0:
                return b(((Boolean) obj).booleanValue(), continuation);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e6x e6xVar = r110Var.j;
                do {
                    value = e6xVar.getValue();
                } while (!e6xVar.k(value, g210.a((g210) value, null, null, !zBooleanValue, false, null, 27)));
                return Unit.a;
            default:
                Object objI = r110Var.h.a.i(p010.h, continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objI != vo6Var) {
                    objI = Unit.a;
                }
                return objI == vo6Var ? objI : Unit.a;
        }
    }
}
