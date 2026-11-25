package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aw4 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ycd d;

    public /* synthetic */ aw4(ycd ycdVar, long j, byte b) {
        this.b = b;
        this.d = ycdVar;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x0124  */
    /* JADX WARN: Code duplicated, block: B:89:0x0163  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        xv4 xv4Var;
        tod todVar;
        ufk ufkVar;
        v0q v0qVar;
        nvt nvtVar;
        ys20 ys20Var;
        byte b = this.b;
        long j = this.c;
        ycd ycdVar = this.d;
        switch (b) {
            case 0:
                if (continuation instanceof xv4) {
                    xv4Var = (xv4) continuation;
                    int i = xv4Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        xv4Var.i = i - Level.ALL_INT;
                    } else {
                        xv4Var = new xv4(this, continuation);
                    }
                } else {
                    xv4Var = new xv4(this, continuation);
                }
                Object obj = xv4Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = xv4Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    zv4 zv4Var = new zv4(addVar, j, (byte) 0);
                    xv4Var.i = 1;
                    if (ycdVar.collect(zv4Var, xv4Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof tod) {
                    todVar = (tod) continuation;
                    int i3 = todVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        todVar.i = i3 - Level.ALL_INT;
                    } else {
                        todVar = new tod(this, continuation);
                    }
                } else {
                    todVar = new tod(this, continuation);
                }
                Object obj2 = todVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = todVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    zv4 zv4Var2 = new zv4(addVar, j, (byte) 1);
                    todVar.i = 1;
                    if (m4w.m((m4w) ycdVar, zv4Var2, todVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof ufk) {
                    ufkVar = (ufk) continuation;
                    int i5 = ufkVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        ufkVar.i = i5 - Level.ALL_INT;
                    } else {
                        ufkVar = new ufk(this, continuation);
                    }
                } else {
                    ufkVar = new ufk(this, continuation);
                }
                Object obj3 = ufkVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = ufkVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    zv4 zv4Var3 = new zv4(addVar, j, (byte) 2);
                    ufkVar.i = 1;
                    if (((hh4) ycdVar).collect(zv4Var3, ufkVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof v0q) {
                    v0qVar = (v0q) continuation;
                    int i7 = v0qVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        v0qVar.i = i7 - Level.ALL_INT;
                    } else {
                        v0qVar = new v0q(this, continuation);
                    }
                } else {
                    v0qVar = new v0q(this, continuation);
                }
                Object obj4 = v0qVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = v0qVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    zv4 zv4Var4 = new zv4(addVar, j, (byte) 3);
                    v0qVar.i = 1;
                    if (((e1s) ycdVar).b.collect(zv4Var4, v0qVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof nvt) {
                    nvtVar = (nvt) continuation;
                    int i9 = nvtVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        nvtVar.i = i9 - Level.ALL_INT;
                    } else {
                        nvtVar = new nvt(this, continuation);
                    }
                } else {
                    nvtVar = new nvt(this, continuation);
                }
                Object obj5 = nvtVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = nvtVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    zv4 zv4Var5 = new zv4(addVar, j, (byte) 4);
                    nvtVar.i = 1;
                    if (((whx) ycdVar).collect(zv4Var5, nvtVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            default:
                if (continuation instanceof ys20) {
                    ys20Var = (ys20) continuation;
                    int i11 = ys20Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        ys20Var.i = i11 - Level.ALL_INT;
                    } else {
                        ys20Var = new ys20(this, continuation);
                    }
                } else {
                    ys20Var = new ys20(this, continuation);
                }
                Object obj6 = ys20Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = ys20Var.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    zv4 zv4Var6 = new zv4(addVar, j, (byte) 5);
                    ys20Var.i = 1;
                    if (((g1s) ycdVar).b.collect(zv4Var6, ys20Var) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
        }
    }
}
