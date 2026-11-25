package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xil {
    public final uil a;
    public final io6 b;
    public final e6x c;
    public final ConcurrentHashMap d;
    public final g1s e;

    public xil(uil uilVar, io6 io6Var) {
        uilVar.getClass();
        io6Var.getClass();
        this.a = uilVar;
        this.b = io6Var;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        e6x e6xVarO = al6.O(aaaVar);
        this.c = e6xVarO;
        this.d = new ConcurrentHashMap();
        this.e = oo3.s(e6xVarO);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        wil wilVar;
        if (yk6Var instanceof wil) {
            wilVar = (wil) yk6Var;
            int i = wilVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wilVar.j = i - Level.ALL_INT;
            } else {
                wilVar = new wil(this, yk6Var);
            }
        } else {
            wilVar = new wil(this, yk6Var);
        }
        Object obj = wilVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wilVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            ewj ewjVar = new ewj(this, str, continuation, (byte) 22);
            wilVar.j = 1;
            if (ln1.K0(this.b, ewjVar, wilVar) == vo6Var) {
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
    }
}
