package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zsw implements p78, o78 {
    public final nh8 b;
    public final rh8 c;
    public volatile int d;
    public volatile a78 e;
    public volatile Object f;
    public volatile s6l g;
    public volatile b78 h;

    public zsw(nh8 nh8Var, rh8 rh8Var) {
        this.b = nh8Var;
        this.c = rh8Var;
    }

    @Override // defpackage.o78
    public final void a(wgh wghVar, Exception exc, n78 n78Var, c98 c98Var) {
        this.c.a(wghVar, exc, n78Var, this.g.c.b());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // defpackage.p78
    public final boolean b() {
        boolean z;
        if (this.f == null) {
            if (this.e != null) {
            }
            this.e = null;
            this.g = null;
            z = false;
            while (!z) {
                ArrayList arrayListB = this.b.b();
                int i = this.d;
                this.d = i + 1;
                this.g = (s6l) arrayListB.get(i);
                if (this.g == null) {
                }
            }
            return z;
        }
        Object obj = this.f;
        this.f = null;
        try {
            if (d(obj)) {
                if (this.e != null || !this.e.b()) {
                    this.e = null;
                    this.g = null;
                    z = false;
                    while (!z && this.d < this.b.b().size()) {
                        ArrayList arrayListB2 = this.b.b();
                        int i2 = this.d;
                        this.d = i2 + 1;
                        this.g = (s6l) arrayListB2.get(i2);
                        if (this.g == null && (this.b.p.a(this.g.c.b()) || this.b.c(this.g.c.a()) != null)) {
                            this.g.c.d(this.b.o, new phm(this, this.g, false, (byte) 22));
                            z = true;
                        }
                    }
                    return z;
                }
            }
        } catch (IOException e) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
            }
        }
        return true;
    }

    @Override // defpackage.o78
    public final void c(wgh wghVar, Object obj, n78 n78Var, c98 c98Var, wgh wghVar2) {
        this.c.c(wghVar, obj, n78Var, this.g.c.b(), wghVar);
    }

    @Override // defpackage.p78
    public final void cancel() {
        s6l s6lVar = this.g;
        if (s6lVar != null) {
            s6lVar.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i = mfj.b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z = false;
        try {
            x88 x88VarG = this.b.c.a().g(obj);
            Object objA = x88VarG.a();
            uaa uaaVarD = this.b.d(objA);
            mq50 mq50Var = new mq50(uaaVarD, objA, this.b.i, (byte) 22);
            wgh wghVar = this.g.a;
            nh8 nh8Var = this.b;
            b78 b78Var = new b78(wghVar, nh8Var.n);
            jh9 jh9VarA = nh8Var.h.a();
            jh9VarA.a(b78Var, mq50Var);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + b78Var + ", data: " + obj + ", encoder: " + uaaVarD + ", duration: " + mfj.a(jElapsedRealtimeNanos));
            }
            if (jh9VarA.b(b78Var) != null) {
                this.h = b78Var;
                this.e = new a78(Collections.singletonList(this.g.a), this.b, this);
                this.g.c.c();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.h + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.c.c(this.g.a, x88VarG.a(), this.g.c, this.g.c.b(), this.g.a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z = true;
                if (z) {
                    throw th;
                }
                this.g.c.c();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
