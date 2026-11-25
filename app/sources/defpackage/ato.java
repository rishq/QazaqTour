package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ClosedSendChannelException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ato implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qcw c;

    public /* synthetic */ ato(qcw qcwVar, byte b) {
        this.b = b;
        this.c = qcwVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(sso ssoVar, Continuation continuation) {
        oto otoVar;
        if (continuation instanceof oto) {
            otoVar = (oto) continuation;
            int i = otoVar.j;
            if ((i & Level.ALL_INT) != 0) {
                otoVar.j = i - Level.ALL_INT;
            } else {
                otoVar = new oto(this, continuation);
            }
        } else {
            otoVar = new oto(this, continuation);
        }
        Object obj = otoVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = otoVar.j;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                qcw qcwVar = this.c;
                otoVar.j = 1;
                if (qcwVar.c.send(ssoVar, otoVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
        } catch (ClosedSendChannelException unused) {
        }
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.b) {
            case 0:
                Object objSend = this.c.c.send((sso) obj, continuation);
                return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
            default:
                return b((sso) obj, continuation);
        }
    }
}
