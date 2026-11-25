package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sxz implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ced c;
    public final /* synthetic */ zxm d;

    public /* synthetic */ sxz(ced cedVar, zxm zxmVar, byte b) {
        this.b = b;
        this.c = cedVar;
        this.d = zxmVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x009e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        qxz qxzVar;
        uxz uxzVar;
        wxz wxzVar;
        byte b = this.b;
        zxm zxmVar = this.d;
        ced cedVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof qxz) {
                    qxzVar = (qxz) continuation;
                    int i = qxzVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        qxzVar.i = i - Level.ALL_INT;
                    } else {
                        qxzVar = new qxz(this, continuation);
                    }
                } else {
                    qxzVar = new qxz(this, continuation);
                }
                Object obj = qxzVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = qxzVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    a9z a9zVar = new a9z(addVar, zxmVar, (byte) 16);
                    qxzVar.i = 1;
                    if (cedVar.collect(a9zVar, qxzVar) == vo6Var) {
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
                if (continuation instanceof uxz) {
                    uxzVar = (uxz) continuation;
                    int i3 = uxzVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        uxzVar.i = i3 - Level.ALL_INT;
                    } else {
                        uxzVar = new uxz(this, continuation);
                    }
                } else {
                    uxzVar = new uxz(this, continuation);
                }
                Object obj2 = uxzVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = uxzVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    a9z a9zVar2 = new a9z(addVar, zxmVar, (byte) 17);
                    uxzVar.i = 1;
                    if (cedVar.collect(a9zVar2, uxzVar) == vo6Var2) {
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
            default:
                if (continuation instanceof wxz) {
                    wxzVar = (wxz) continuation;
                    int i5 = wxzVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        wxzVar.i = i5 - Level.ALL_INT;
                    } else {
                        wxzVar = new wxz(this, continuation);
                    }
                } else {
                    wxzVar = new wxz(this, continuation);
                }
                Object obj3 = wxzVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = wxzVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    a9z a9zVar3 = new a9z(addVar, zxmVar, (byte) 18);
                    wxzVar.i = 1;
                    if (cedVar.collect(a9zVar3, wxzVar) == vo6Var3) {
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
        }
    }
}
