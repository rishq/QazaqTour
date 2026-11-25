package defpackage;

import android.content.res.Configuration;
import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hal {
    public final s9 a;
    public final kvf b;
    public final jag c;
    public final wvh d;
    public final va0 e;
    public final Configuration f;
    public final ur1 g;
    public final gb0 h;
    public final v9 i;
    public final to6 j;
    public final io6 k;
    public final ofy l;

    public hal(s9 s9Var, kvf kvfVar, jag jagVar, wvh wvhVar, va0 va0Var, Configuration configuration, ur1 ur1Var, gb0 gb0Var, v9 v9Var, to6 to6Var, io6 io6Var, ofy ofyVar) {
        s9Var.getClass();
        jagVar.getClass();
        wvhVar.getClass();
        va0Var.getClass();
        gb0Var.getClass();
        to6Var.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.a = s9Var;
        this.b = kvfVar;
        this.c = jagVar;
        this.d = wvhVar;
        this.e = va0Var;
        this.f = configuration;
        this.g = ur1Var;
        this.h = gb0Var;
        this.i = v9Var;
        this.j = to6Var;
        this.k = io6Var;
        this.l = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) throws Throwable {
        gal galVar;
        if (yk6Var instanceof gal) {
            galVar = (gal) yk6Var;
            int i = galVar.j;
            if ((i & Level.ALL_INT) != 0) {
                galVar.j = i - Level.ALL_INT;
            } else {
                galVar = new gal(this, yk6Var);
            }
        } else {
            galVar = new gal(this, yk6Var);
        }
        Object objI = galVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = galVar.j;
        s9 s9Var = this.a;
        if (i2 == 0) {
            hzg.W(objI);
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            boolean zT = ws10Var.t();
            va0 va0Var = this.e;
            if (zT) {
                va0Var.p(String.valueOf(ws10Var.p()));
            } else {
                va0Var.p(null);
            }
            galVar.j = 1;
            objI = ((mgq) this.b.b).i(galVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objI);
        }
        try {
            new v5k((Object) this, objI, (byte) 18).invoke(s9Var.a.k);
        } catch (Throwable th) {
            tfj.k(this.l.a(), "UserDataUpdater", "Error setting user properties", th, null, null, 24);
        }
        return Unit.a;
    }
}
