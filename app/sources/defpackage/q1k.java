package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q1k implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dgd c;
    public final /* synthetic */ v1k d;

    public /* synthetic */ q1k(dgd dgdVar, v1k v1kVar, byte b) {
        this.b = b;
        this.c = dgdVar;
        this.d = v1kVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        o1k o1kVar;
        r1k r1kVar;
        byte b = this.b;
        v1k v1kVar = this.d;
        dgd dgdVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof o1k) {
                    o1kVar = (o1k) continuation;
                    int i = o1kVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        o1kVar.i = i - Level.ALL_INT;
                    } else {
                        o1kVar = new o1k(this, continuation);
                    }
                } else {
                    o1kVar = new o1k(this, continuation);
                }
                Object obj = o1kVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = o1kVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    m1j m1jVar = new m1j(addVar, v1kVar, HttpConstants.CR);
                    o1kVar.i = 1;
                    if (dgdVar.collect(m1jVar, o1kVar) == vo6Var) {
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
                if (continuation instanceof r1k) {
                    r1kVar = (r1k) continuation;
                    int i3 = r1kVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        r1kVar.i = i3 - Level.ALL_INT;
                    } else {
                        r1kVar = new r1k(this, continuation);
                    }
                } else {
                    r1kVar = new r1k(this, continuation);
                }
                Object obj2 = r1kVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = r1kVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    m1j m1jVar2 = new m1j(addVar, v1kVar, (byte) 14);
                    r1kVar.i = 1;
                    if (dgdVar.collect(m1jVar2, r1kVar) == vo6Var2) {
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
