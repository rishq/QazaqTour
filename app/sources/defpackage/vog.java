package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vog implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ x220 c;

    public /* synthetic */ vog(x220 x220Var, byte b) {
        this.b = b;
        this.c = x220Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        tog togVar;
        idl idlVar;
        yju yjuVar;
        tey teyVar;
        byte b = this.b;
        byte b2 = 26;
        x220 x220Var = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof tog) {
                    togVar = (tog) continuation;
                    int i = togVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        togVar.i = i - Level.ALL_INT;
                    } else {
                        togVar = new tog(this, continuation);
                    }
                } else {
                    togVar = new tog(this, continuation);
                }
                Object obj = togVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = togVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    kgg kggVar = new kgg(addVar, (byte) 4);
                    togVar.i = 1;
                    if (x220Var.collect(kggVar, togVar) == vo6Var) {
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
                if (continuation instanceof idl) {
                    idlVar = (idl) continuation;
                    int i3 = idlVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        idlVar.i = i3 - Level.ALL_INT;
                    } else {
                        idlVar = new idl(this, continuation);
                    }
                } else {
                    idlVar = new idl(this, continuation);
                }
                Object obj2 = idlVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = idlVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m1j m1jVar = new m1j(addVar, b2);
                    idlVar.i = 1;
                    if (x220Var.collect(m1jVar, idlVar) == vo6Var2) {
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
                if (continuation instanceof yju) {
                    yjuVar = (yju) continuation;
                    int i5 = yjuVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        yjuVar.i = i5 - Level.ALL_INT;
                    } else {
                        yjuVar = new yju(this, continuation);
                    }
                } else {
                    yjuVar = new yju(this, continuation);
                }
                Object obj3 = yjuVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = yjuVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    xgs xgsVar = new xgs(addVar, (byte) 29);
                    yjuVar.i = 1;
                    if (x220Var.collect(xgsVar, yjuVar) == vo6Var3) {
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
            default:
                if (continuation instanceof tey) {
                    teyVar = (tey) continuation;
                    int i7 = teyVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        teyVar.i = i7 - Level.ALL_INT;
                    } else {
                        teyVar = new tey(this, continuation);
                    }
                } else {
                    teyVar = new tey(this, continuation);
                }
                Object obj4 = teyVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = teyVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    inu inuVar = new inu(addVar, b2);
                    teyVar.i = 1;
                    if (x220Var.collect(inuVar, teyVar) == vo6Var4) {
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
        }
    }
}
