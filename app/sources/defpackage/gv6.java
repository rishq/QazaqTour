package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gv6 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gv6(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x019e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:78:0x0136  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) throws Throwable {
        ev6 ev6Var;
        oti otiVar;
        sti stiVar;
        nwj nwjVar;
        chk chkVar;
        rr10 rr10Var;
        byte b = this.b;
        byte b2 = 7;
        Continuation continuation2 = null;
        byte b3 = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof ev6) {
                    ev6Var = (ev6) continuation;
                    int i = ev6Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        ev6Var.i = i - Level.ALL_INT;
                    } else {
                        ev6Var = new ev6(this, continuation);
                    }
                } else {
                    ev6Var = new ev6(this, continuation);
                }
                Object obj2 = ev6Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = ev6Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    g96 g96Var = new g96(addVar, b3);
                    ev6Var.i = 1;
                    if (((h96) obj).collect(g96Var, ev6Var) == vo6Var) {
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
            case 1:
                ed1 ed1Var = new ed1((y3e) obj, addVar, continuation2, b2);
                bdd bddVar = new bdd(continuation, continuation.getContext());
                Object objE = wsy.e(bddVar, true, bddVar, ed1Var);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
            case 2:
                Object objEmit = addVar.emit(obj, continuation);
                return objEmit == vo6.COROUTINE_SUSPENDED ? objEmit : Unit.a;
            case 3:
                if (continuation instanceof oti) {
                    otiVar = (oti) continuation;
                    int i3 = otiVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        otiVar.i = i3 - Level.ALL_INT;
                    } else {
                        otiVar = new oti(this, continuation);
                    }
                } else {
                    otiVar = new oti(this, continuation);
                }
                Object obj3 = otiVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = otiVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    g96 g96Var2 = new g96(addVar, (byte) 5);
                    otiVar.i = 1;
                    if (((nfd) obj).collect(g96Var2, otiVar) == vo6Var2) {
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
            case 4:
                if (continuation instanceof sti) {
                    stiVar = (sti) continuation;
                    int i5 = stiVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        stiVar.i = i5 - Level.ALL_INT;
                    } else {
                        stiVar = new sti(this, continuation);
                    }
                } else {
                    stiVar = new sti(this, continuation);
                }
                Object obj4 = stiVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = stiVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    g96 g96Var3 = new g96(addVar, b2);
                    stiVar.i = 1;
                    if (((gv6) obj).collect(g96Var3, stiVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof nwj) {
                    nwjVar = (nwj) continuation;
                    int i7 = nwjVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        nwjVar.i = i7 - Level.ALL_INT;
                    } else {
                        nwjVar = new nwj(this, continuation);
                    }
                } else {
                    nwjVar = new nwj(this, continuation);
                }
                Object obj5 = nwjVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = nwjVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    g96 g96Var4 = new g96(addVar, (byte) 12);
                    nwjVar.i = 1;
                    if (m4w.m((m4w) obj, g96Var4, nwjVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof chk) {
                    chkVar = (chk) continuation;
                    int i9 = chkVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        chkVar.i = i9 - Level.ALL_INT;
                    } else {
                        chkVar = new chk(this, continuation);
                    }
                } else {
                    chkVar = new chk(this, continuation);
                }
                Object obj6 = chkVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = chkVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    g96 g96Var5 = new g96(addVar, (byte) 15);
                    chkVar.i = 1;
                    if (((k53) obj).collect(g96Var5, chkVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 7:
                Object objCollect = ((cgu) obj).collect(new g96(addVar, (byte) 17), continuation);
                return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
            default:
                if (continuation instanceof rr10) {
                    rr10Var = (rr10) continuation;
                    int i11 = rr10Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        rr10Var.i = i11 - Level.ALL_INT;
                    } else {
                        rr10Var = new rr10(this, continuation);
                    }
                } else {
                    rr10Var = new rr10(this, continuation);
                }
                Object obj7 = rr10Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = rr10Var.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    g96 g96Var6 = new g96(addVar, (byte) 18);
                    rr10Var.i = 1;
                    if (m4w.m((ojx) obj, g96Var6, rr10Var) == vo6Var6) {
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
