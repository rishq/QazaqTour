package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rj4 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ycd d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rj4(ycd ycdVar, Object obj, long j, byte b) {
        this.b = b;
        this.d = ycdVar;
        this.e = obj;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:73:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0185  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        oj4 oj4Var;
        jse jseVar;
        emi emiVar;
        s6j s6jVar;
        tbp tbpVar;
        pvt pvtVar;
        y7z y7zVar;
        byte b = this.b;
        Object obj = this.e;
        ycd ycdVar = this.d;
        switch (b) {
            case 0:
                if (continuation instanceof oj4) {
                    oj4Var = (oj4) continuation;
                    int i = oj4Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        oj4Var.i = i - Level.ALL_INT;
                    } else {
                        oj4Var = new oj4(this, continuation);
                    }
                } else {
                    oj4Var = new oj4(this, continuation);
                }
                Object obj2 = oj4Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = oj4Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    qj4 qj4Var = new qj4(addVar, (ov9) obj, this.c, (byte) 0);
                    oj4Var.i = 1;
                    if (((hh4) ycdVar).collect(qj4Var, oj4Var) == vo6Var) {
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
                if (continuation instanceof jse) {
                    jseVar = (jse) continuation;
                    int i3 = jseVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        jseVar.i = i3 - Level.ALL_INT;
                    } else {
                        jseVar = new jse(this, continuation);
                    }
                } else {
                    jseVar = new jse(this, continuation);
                }
                Object obj3 = jseVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = jseVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    qj4 qj4Var2 = new qj4(addVar, (lse) obj, this.c, (byte) 1);
                    jseVar.i = 1;
                    if (((cgu) ycdVar).collect(qj4Var2, jseVar) == vo6Var2) {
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
            case 2:
                if (continuation instanceof emi) {
                    emiVar = (emi) continuation;
                    int i5 = emiVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        emiVar.i = i5 - Level.ALL_INT;
                    } else {
                        emiVar = new emi(this, continuation);
                    }
                } else {
                    emiVar = new emi(this, continuation);
                }
                Object obj4 = emiVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = emiVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    qj4 qj4Var3 = new qj4(addVar, (imi) obj, this.c, (byte) 2);
                    emiVar.i = 1;
                    if (((oh4) ycdVar).collect(qj4Var3, emiVar) == vo6Var3) {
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
            case 3:
                if (continuation instanceof s6j) {
                    s6jVar = (s6j) continuation;
                    int i7 = s6jVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        s6jVar.i = i7 - Level.ALL_INT;
                    } else {
                        s6jVar = new s6j(this, continuation);
                    }
                } else {
                    s6jVar = new s6j(this, continuation);
                }
                Object obj5 = s6jVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = s6jVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    qj4 qj4Var4 = new qj4(addVar, (b7j) obj, this.c, (byte) 3);
                    s6jVar.i = 1;
                    if (((nfd) ycdVar).collect(qj4Var4, s6jVar) == vo6Var4) {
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
            case 4:
                if (continuation instanceof tbp) {
                    tbpVar = (tbp) continuation;
                    int i9 = tbpVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        tbpVar.i = i9 - Level.ALL_INT;
                    } else {
                        tbpVar = new tbp(this, continuation);
                    }
                } else {
                    tbpVar = new tbp(this, continuation);
                }
                Object obj6 = tbpVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = tbpVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    qj4 qj4Var5 = new qj4(addVar, (ybp) obj, this.c, (byte) 4);
                    tbpVar.i = 1;
                    if (((dgd) ycdVar).collect(qj4Var5, tbpVar) == vo6Var5) {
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
            case 5:
                if (continuation instanceof pvt) {
                    pvtVar = (pvt) continuation;
                    int i11 = pvtVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        pvtVar.i = i11 - Level.ALL_INT;
                    } else {
                        pvtVar = new pvt(this, continuation);
                    }
                } else {
                    pvtVar = new pvt(this, continuation);
                }
                Object obj7 = pvtVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = pvtVar.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    qj4 qj4Var6 = new qj4(addVar, (tvt) obj, this.c, (byte) 5);
                    pvtVar.i = 1;
                    if (((aw4) ycdVar).collect(qj4Var6, pvtVar) == vo6Var6) {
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
            default:
                if (continuation instanceof y7z) {
                    y7zVar = (y7z) continuation;
                    int i13 = y7zVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        y7zVar.i = i13 - Level.ALL_INT;
                    } else {
                        y7zVar = new y7z(this, continuation);
                    }
                } else {
                    y7zVar = new y7z(this, continuation);
                }
                Object obj8 = y7zVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = y7zVar.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    qj4 qj4Var7 = new qj4(addVar, (a8z) obj, this.c, (byte) 6);
                    y7zVar.i = 1;
                    if (ycdVar.collect(qj4Var7, y7zVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
        }
    }
}
