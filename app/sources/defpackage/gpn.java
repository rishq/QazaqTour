package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gpn implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dbe c;

    public /* synthetic */ gpn(dbe dbeVar, byte b) {
        this.b = b;
        this.c = dbeVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        epn epnVar;
        zpx zpxVar;
        byte b = this.b;
        dbe dbeVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof epn) {
                    epnVar = (epn) continuation;
                    int i = epnVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        epnVar.i = i - Level.ALL_INT;
                    } else {
                        epnVar = new epn(this, continuation);
                    }
                } else {
                    epnVar = new epn(this, continuation);
                }
                Object obj = epnVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = epnVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    znm znmVar = new znm(addVar, HttpConstants.CR);
                    epnVar.i = 1;
                    if (dbeVar.collect(znmVar, epnVar) == vo6Var) {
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
                if (continuation instanceof zpx) {
                    zpxVar = (zpx) continuation;
                    int i3 = zpxVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        zpxVar.i = i3 - Level.ALL_INT;
                    } else {
                        zpxVar = new zpx(this, continuation);
                    }
                } else {
                    zpxVar = new zpx(this, continuation);
                }
                Object obj2 = zpxVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = zpxVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    inu inuVar = new inu(addVar, (byte) 22);
                    zpxVar.i = 1;
                    if (dbeVar.collect(inuVar, zpxVar) == vo6Var2) {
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
