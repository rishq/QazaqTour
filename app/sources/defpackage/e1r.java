package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e1r {
    public final Context a;
    public final wxc b;
    public final io6 c;

    public e1r(Context context, wxc wxcVar, io6 io6Var) {
        this.a = context;
        this.b = wxcVar;
        this.c = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        d1r d1rVar;
        if (yk6Var instanceof d1r) {
            d1rVar = (d1r) yk6Var;
            int i = d1rVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d1rVar.j = i - Level.ALL_INT;
            } else {
                d1rVar = new d1r(this, yk6Var);
            }
        } else {
            d1rVar = new d1r(this, yk6Var);
        }
        Object objK0 = d1rVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d1rVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            rv6 rv6Var = new rv6(this, continuation, (byte) 6);
            d1rVar.j = 1;
            objK0 = ln1.K0(this.c, rv6Var, d1rVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        objK0.getClass();
        return objK0;
    }
}
