package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kpe {
    public final yif a;
    public final bte b;

    public kpe(yif yifVar, bte bteVar) {
        yifVar.getClass();
        bteVar.getClass();
        this.a = yifVar;
        this.b = bteVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum a(bge bgeVar, Continuation continuation) {
        jpe jpeVar;
        if (continuation instanceof jpe) {
            jpeVar = (jpe) continuation;
            int i = jpeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jpeVar.j = i - Level.ALL_INT;
            } else {
                jpeVar = new jpe(this, continuation);
            }
        } else {
            jpeVar = new jpe(this, continuation);
        }
        Object objA = jpeVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jpeVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            jpeVar.j = 1;
            objA = this.b.a(bgeVar, jpeVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        return chj.Z((nnx) objA);
    }
}
