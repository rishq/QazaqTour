package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class too implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ nfd c;
    public final /* synthetic */ ipo d;

    public /* synthetic */ too(nfd nfdVar, ipo ipoVar, byte b) {
        this.b = b;
        this.c = nfdVar;
        this.d = ipoVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        roo rooVar;
        woo wooVar;
        byte b = this.b;
        ipo ipoVar = this.d;
        nfd nfdVar = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (continuation instanceof roo) {
                    rooVar = (roo) continuation;
                    int i = rooVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        rooVar.i = i - Level.ALL_INT;
                    } else {
                        rooVar = new roo(this, continuation);
                    }
                } else {
                    rooVar = new roo(this, continuation);
                }
                Object obj = rooVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = rooVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    yno ynoVar = new yno(addVar, ipoVar, b2);
                    rooVar.i = 1;
                    if (nfdVar.collect(ynoVar, rooVar) == vo6Var) {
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
            default:
                if (continuation instanceof woo) {
                    wooVar = (woo) continuation;
                    int i3 = wooVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        wooVar.i = i3 - Level.ALL_INT;
                    } else {
                        wooVar = new woo(this, continuation);
                    }
                } else {
                    wooVar = new woo(this, continuation);
                }
                Object obj2 = wooVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = wooVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    yno ynoVar2 = new yno(addVar, ipoVar, (byte) 2);
                    wooVar.i = 1;
                    if (nfdVar.collect(ynoVar2, wooVar) == vo6Var2) {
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
        }
    }
}
