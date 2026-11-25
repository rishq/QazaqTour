package defpackage;

import androidx.compose.material.AnchoredDragFinishedSignal;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k11 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ els c;
    public final /* synthetic */ to6 d;
    public final /* synthetic */ Function2 e;

    public /* synthetic */ k11(els elsVar, to6 to6Var, Function2 function2, byte b) {
        this.b = b;
        this.c = elsVar;
        this.d = to6Var;
        this.e = function2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        i11 i11Var;
        j11 j11Var;
        byte b = this.b;
        els elsVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof i11) {
                    i11Var = (i11) continuation;
                    int i = i11Var.k;
                    if ((i & Level.ALL_INT) != 0) {
                        i11Var.k = i - Level.ALL_INT;
                    } else {
                        i11Var = new i11(this, continuation);
                    }
                } else {
                    i11Var = new i11(this, continuation);
                }
                Object obj2 = i11Var.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = i11Var.k;
                if (i2 == 0) {
                    hzg.W(obj2);
                    m7h m7hVar = (m7h) elsVar.b;
                    if (m7hVar != null) {
                        m7hVar.a(new AnchoredDragFinishedSignal());
                        i11Var.h = obj;
                        i11Var.k = 1;
                        if (m7hVar.w(i11Var) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = i11Var.h;
                    hzg.W(obj2);
                }
                Object obj3 = obj;
                yo6 yo6Var = yo6.UNDISPATCHED;
                to6 to6Var = this.d;
                elsVar.b = ln1.f0(to6Var, null, yo6Var, new h11(this.e, obj3, to6Var, null, (byte) 0), 1);
                return Unit.a;
            default:
                if (continuation instanceof j11) {
                    j11Var = (j11) continuation;
                    int i3 = j11Var.k;
                    if ((i3 & Level.ALL_INT) != 0) {
                        j11Var.k = i3 - Level.ALL_INT;
                    } else {
                        j11Var = new j11(this, continuation);
                    }
                } else {
                    j11Var = new j11(this, continuation);
                }
                Object obj4 = j11Var.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = j11Var.k;
                if (i4 == 0) {
                    hzg.W(obj4);
                    m7h m7hVar2 = (m7h) elsVar.b;
                    if (m7hVar2 != null) {
                        m7hVar2.a(new androidx.compose.foundation.gestures.AnchoredDragFinishedSignal());
                        j11Var.h = obj;
                        j11Var.k = 1;
                        if (m7hVar2.w(j11Var) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = j11Var.h;
                    hzg.W(obj4);
                }
                Object obj5 = obj;
                yo6 yo6Var2 = yo6.UNDISPATCHED;
                to6 to6Var2 = this.d;
                elsVar.b = ln1.f0(to6Var2, null, yo6Var2, new h11(this.e, obj5, to6Var2, null, (byte) 1), 1);
                return Unit.a;
        }
    }
}
