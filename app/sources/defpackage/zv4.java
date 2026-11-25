package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zv4 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ long d;

    public /* synthetic */ zv4(add addVar, long j, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = j;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:79:0x0133  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        yv4 yv4Var;
        uod uodVar;
        vfk vfkVar;
        w0q w0qVar;
        ovt ovtVar;
        zs20 zs20Var;
        byte b = this.b;
        long j = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof yv4) {
                    yv4Var = (yv4) continuation;
                    int i = yv4Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        yv4Var.i = i - Level.ALL_INT;
                    } else {
                        yv4Var = new yv4(this, continuation);
                    }
                } else {
                    yv4Var = new yv4(this, continuation);
                }
                Object obj2 = yv4Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = yv4Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    if (l220.b(((j020) obj).b(), j)) {
                        yv4Var.i = 1;
                        if (addVar.emit(obj, yv4Var) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof uod) {
                    uodVar = (uod) continuation;
                    int i3 = uodVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        uodVar.i = i3 - Level.ALL_INT;
                    } else {
                        uodVar = new uod(this, continuation);
                    }
                } else {
                    uodVar = new uod(this, continuation);
                }
                Object obj3 = uodVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = uodVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    if (((Number) obj).longValue() == j) {
                        uodVar.i = 1;
                        if (addVar.emit(obj, uodVar) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof vfk) {
                    vfkVar = (vfk) continuation;
                    int i5 = vfkVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        vfkVar.i = i5 - Level.ALL_INT;
                    } else {
                        vfkVar = new vfk(this, continuation);
                    }
                } else {
                    vfkVar = new vfk(this, continuation);
                }
                Object obj4 = vfkVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = vfkVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    if (((kfk) obj).a == j) {
                        vfkVar.i = 1;
                        if (addVar.emit(obj, vfkVar) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof w0q) {
                    w0qVar = (w0q) continuation;
                    int i7 = w0qVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        w0qVar.i = i7 - Level.ALL_INT;
                    } else {
                        w0qVar = new w0q(this, continuation);
                    }
                } else {
                    w0qVar = new w0q(this, continuation);
                }
                Object obj5 = w0qVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = w0qVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    if (v30.b(((u0q) obj).a(), j)) {
                        w0qVar.i = 1;
                        if (addVar.emit(obj, w0qVar) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof ovt) {
                    ovtVar = (ovt) continuation;
                    int i9 = ovtVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        ovtVar.i = i9 - Level.ALL_INT;
                    } else {
                        ovtVar = new ovt(this, continuation);
                    }
                } else {
                    ovtVar = new ovt(this, continuation);
                }
                Object obj6 = ovtVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = ovtVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    if (v30.b(((v30) obj).a, j)) {
                        ovtVar.i = 1;
                        if (addVar.emit(obj, ovtVar) == vo6Var5) {
                            return vo6Var5;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            default:
                if (continuation instanceof zs20) {
                    zs20Var = (zs20) continuation;
                    int i11 = zs20Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        zs20Var.i = i11 - Level.ALL_INT;
                    } else {
                        zs20Var = new zs20(this, continuation);
                    }
                } else {
                    zs20Var = new zs20(this, continuation);
                }
                Object obj7 = zs20Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = zs20Var.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    Object obj8 = ((ht20) obj).b.get(new Long(j));
                    obj8.getClass();
                    zs20Var.i = 1;
                    if (addVar.emit((vs20) obj8, zs20Var) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
        }
    }
}
