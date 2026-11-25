package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c6t {
    public final wnv a;
    public final o8w b;
    public final yza c;
    public final icp d;
    public final io6 e;
    public final ofy f;

    public c6t(wnv wnvVar, o8w o8wVar, yza yzaVar, icp icpVar, io6 io6Var, ofy ofyVar) {
        wnvVar.getClass();
        yzaVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.a = wnvVar;
        this.b = o8wVar;
        this.c = yzaVar;
        this.d = icpVar;
        this.e = io6Var;
        this.f = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, fcp fcpVar, yk6 yk6Var) {
        a6t a6tVar;
        c6t c6tVar;
        Object objB;
        long j2;
        if (yk6Var instanceof a6t) {
            a6tVar = (a6t) yk6Var;
            int i = a6tVar.k;
            if ((i & Level.ALL_INT) != 0) {
                a6tVar.k = i - Level.ALL_INT;
            } else {
                a6tVar = new a6t(this, yk6Var);
            }
        } else {
            a6tVar = new a6t(this, yk6Var);
        }
        Object obj = a6tVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a6tVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            c6tVar = this;
            b6t b6tVar = new b6t(c6tVar, j, fcpVar, null);
            a6tVar.h = j;
            a6tVar.k = 1;
            objB = c6tVar.c.b(b6tVar, a6tVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
            j2 = j;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j2 = a6tVar.h;
            hzg.W(obj);
            objB = ((gct) obj).b;
            c6tVar = this;
        }
        Throwable thB = gct.b(objB);
        ofy ofyVar = c6tVar.f;
        if (thB == null) {
            tfj.i(ofyVar.a(), "ReportParkDownloadSizeUseCase", d6e.i(j2, "Successfully reported download size for Park "), null, 12);
        } else {
            tfj.k(ofyVar.a(), "ReportParkDownloadSizeUseCase", d6e.i(j2, "Failed to report download size for Park "), thB, null, null, 24);
        }
        return Unit.a;
    }
}
