package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w520 {
    public final io6 a;
    public final tab b;
    public final p56 c;
    public final yza d;
    public final ofy e;

    public w520(io6 io6Var, tab tabVar, p56 p56Var, yza yzaVar, ofy ofyVar) {
        io6Var.getClass();
        p56Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        this.a = io6Var;
        this.b = tabVar;
        this.c = p56Var;
        this.d = yzaVar;
        this.e = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(r56.a aVar, String str, yk6 yk6Var) {
        q520 q520Var;
        Object objA;
        if (yk6Var instanceof q520) {
            q520Var = (q520) yk6Var;
            int i = q520Var.j;
            if ((i & Level.ALL_INT) != 0) {
                q520Var.j = i - Level.ALL_INT;
            } else {
                q520Var = new q520(this, yk6Var);
            }
        } else {
            q520Var = new q520(this, yk6Var);
        }
        Object obj = q520Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = q520Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            r520 r520Var = new r520(this, str, aVar, null);
            s520 s520Var = new s520(2, null);
            q520Var.j = 1;
            objA = this.d.a(r520Var, s520Var, q520Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new o520((List) objA);
        }
        tfj.h(this.e.a(), "GetUserSearchResults", "Error when retrieving user search results", thB, null, null, 24);
        return n520.a;
    }
}
