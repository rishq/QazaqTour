package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k85 implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nfd c;

    public /* synthetic */ k85(nfd nfdVar, byte b) {
        this.b = b;
        this.c = nfdVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:73:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0158  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        h85 h85Var;
        fof fofVar;
        wxi wxiVar;
        j1m j1mVar;
        goo gooVar;
        fst fstVar;
        byte b = this.b;
        nfd nfdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof h85) {
                    h85Var = (h85) continuation;
                    int i = h85Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        h85Var.i = i - Level.ALL_INT;
                    } else {
                        h85Var = new h85(this, continuation);
                    }
                } else {
                    h85Var = new h85(this, continuation);
                }
                Object obj = h85Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = h85Var.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    j85 j85Var = new j85(addVar, (byte) 0);
                    h85Var.i = 1;
                    if (nfdVar.collect(j85Var, h85Var) == vo6Var) {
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
                if (continuation instanceof fof) {
                    fofVar = (fof) continuation;
                    int i3 = fofVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        fofVar.i = i3 - Level.ALL_INT;
                    } else {
                        fofVar = new fof(this, continuation);
                    }
                } else {
                    fofVar = new fof(this, continuation);
                }
                Object obj2 = fofVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = fofVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    bpd bpdVar = new bpd(addVar, (byte) 20);
                    fofVar.i = 1;
                    if (nfdVar.collect(bpdVar, fofVar) == vo6Var2) {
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
                if (continuation instanceof wxi) {
                    wxiVar = (wxi) continuation;
                    int i5 = wxiVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        wxiVar.i = i5 - Level.ALL_INT;
                    } else {
                        wxiVar = new wxi(this, continuation);
                    }
                } else {
                    wxiVar = new wxi(this, continuation);
                }
                Object obj3 = wxiVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = wxiVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    kgg kggVar = new kgg(addVar, (byte) 28);
                    wxiVar.i = 1;
                    if (nfdVar.collect(kggVar, wxiVar) == vo6Var3) {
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
                if (continuation instanceof j1m) {
                    j1mVar = (j1m) continuation;
                    int i7 = j1mVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        j1mVar.i = i7 - Level.ALL_INT;
                    } else {
                        j1mVar = new j1m(this, continuation);
                    }
                } else {
                    j1mVar = new j1m(this, continuation);
                }
                Object obj4 = j1mVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = j1mVar.i;
                if (i8 == 0) {
                    hzg.W(obj4);
                    mnl mnlVar = new mnl(addVar, (byte) 4);
                    j1mVar.i = 1;
                    if (nfdVar.collect(mnlVar, j1mVar) == vo6Var4) {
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
                if (continuation instanceof goo) {
                    gooVar = (goo) continuation;
                    int i9 = gooVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        gooVar.i = i9 - Level.ALL_INT;
                    } else {
                        gooVar = new goo(this, continuation);
                    }
                } else {
                    gooVar = new goo(this, continuation);
                }
                Object obj5 = gooVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = gooVar.i;
                if (i10 == 0) {
                    hzg.W(obj5);
                    znm znmVar = new znm(addVar, (byte) 26);
                    gooVar.i = 1;
                    if (nfdVar.collect(znmVar, gooVar) == vo6Var5) {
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
                if (continuation instanceof fst) {
                    fstVar = (fst) continuation;
                    int i11 = fstVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        fstVar.i = i11 - Level.ALL_INT;
                    } else {
                        fstVar = new fst(this, continuation);
                    }
                } else {
                    fstVar = new fst(this, continuation);
                }
                Object obj6 = fstVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = fstVar.i;
                if (i12 == 0) {
                    hzg.W(obj6);
                    xgs xgsVar = new xgs(addVar, (byte) 25);
                    fstVar.i = 1;
                    if (nfdVar.collect(xgsVar, fstVar) == vo6Var6) {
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
