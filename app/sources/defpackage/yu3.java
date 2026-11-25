package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yu3 implements add {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ add c;
    public final /* synthetic */ cls d;

    public yu3(add addVar, cls clsVar) {
        this.c = addVar;
        this.d = clsVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(IndexedValue indexedValue, Continuation continuation) {
        xu3 xu3Var;
        if (continuation instanceof xu3) {
            xu3Var = (xu3) continuation;
            int i = xu3Var.k;
            if ((i & Level.ALL_INT) != 0) {
                xu3Var.k = i - Level.ALL_INT;
            } else {
                xu3Var = new xu3(this, continuation);
            }
        } else {
            xu3Var = new xu3(this, continuation);
        }
        Object obj = xu3Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xu3Var.k;
        cls clsVar = this.d;
        if (i2 == 0) {
            hzg.W(obj);
            indexedValue.getClass();
            if (indexedValue.a > clsVar.b) {
                Object obj2 = indexedValue.b;
                xu3Var.h = indexedValue;
                xu3Var.k = 1;
                if (this.c.emit(obj2, xu3Var) == vo6Var) {
                    return vo6Var;
                }
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        indexedValue = xu3Var.h;
        hzg.W(obj);
        clsVar.b = indexedValue.a;
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        mfd mfdVar;
        switch (this.b) {
            case 0:
                return b((IndexedValue) obj, continuation);
            default:
                if (continuation instanceof mfd) {
                    mfdVar = (mfd) continuation;
                    int i = mfdVar.j;
                    if ((i & Level.ALL_INT) != 0) {
                        mfdVar.j = i - Level.ALL_INT;
                    } else {
                        mfdVar = new mfd(this, continuation);
                    }
                } else {
                    mfdVar = new mfd(this, continuation);
                }
                Object obj2 = mfdVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = mfdVar.j;
                if (i2 == 0) {
                    hzg.W(obj2);
                    cls clsVar = this.d;
                    int i3 = clsVar.b;
                    clsVar.b = i3 + 1;
                    if (i3 < 0) {
                        throw new ArithmeticException("Index overflow has happened");
                    }
                    IndexedValue indexedValue = new IndexedValue(i3, obj);
                    mfdVar.j = 1;
                    if (this.c.emit(indexedValue, mfdVar) == vo6Var) {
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

    public yu3(cls clsVar, add addVar) {
        this.d = clsVar;
        this.c = addVar;
    }
}
