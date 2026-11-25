package defpackage;

import java.io.File;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class atw extends ndg {
    public final al6 b;
    public boolean c;
    public ym3 d;
    public Function0 e;
    public oqp f;

    public atw(ym3 ym3Var, Function0 function0, al6 al6Var) {
        this.b = al6Var;
        this.d = ym3Var;
        this.e = function0;
    }

    @Override // defpackage.ndg
    public final synchronized oqp a() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        oqp oqpVar = this.f;
        if (oqpVar != null) {
            return oqpVar;
        }
        Function0 function0 = this.e;
        function0.getClass();
        File file = (File) function0.invoke();
        if (!file.isDirectory()) {
            throw new IllegalStateException("cacheDirectory must be a directory.");
        }
        String str = oqp.c;
        oqp oqpVarF = pk5.F(File.createTempFile("tmp", null, file));
        i1s i1sVar = new i1s(mxc.b.r(oqpVarF));
        try {
            ym3 ym3Var = this.d;
            ym3Var.getClass();
            i1sVar.f1(ym3Var);
            try {
                i1sVar.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                i1sVar.close();
            } catch (Throwable th3) {
                lza.a(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
        this.d = null;
        this.f = oqpVarF;
        this.e = null;
        return oqpVarF;
    }

    @Override // defpackage.ndg
    public final al6 c() {
        return this.b;
    }

    @Override // defpackage.ndg, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            this.c = true;
            ym3 ym3Var = this.d;
            if (ym3Var != null) {
                i.a(ym3Var);
            }
            oqp oqpVar = this.f;
            if (oqpVar != null) {
                qdh qdhVar = mxc.b;
                qdhVar.getClass();
                qdhVar.f(oqpVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.ndg
    public final synchronized ym3 e() {
        if (this.c) {
            throw new IllegalStateException("closed");
        }
        ym3 ym3Var = this.d;
        if (ym3Var != null) {
            return ym3Var;
        }
        qdh qdhVar = mxc.b;
        oqp oqpVar = this.f;
        oqpVar.getClass();
        qdhVar.getClass();
        j1s j1sVar = new j1s(t3o.a(oqpVar.toFile()));
        this.d = j1sVar;
        return j1sVar;
    }
}
