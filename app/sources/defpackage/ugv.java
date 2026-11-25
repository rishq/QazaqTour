package defpackage;

import androidx.compose.runtime.b;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ugv implements tgv {
    public static final fzq l = new fzq(new lus((byte) 27), new gru(24), 19);
    public boolean a;
    public final ArrayList b = new ArrayList();
    public final qgl c;
    public final AtomicLong d;
    public qfv e;
    public zf f;
    public pgv g;
    public ofv h;
    public qfv i;
    public qfv j;
    public final uhl k;

    public ugv(long j) {
        qgl qglVar = ajj.a;
        this.c = new qgl();
        this.d = new AtomicLong(j);
        qgl qglVar2 = ajj.a;
        qglVar2.getClass();
        this.k = b.d(qglVar2, vlf.t);
    }

    public final qgl a() {
        return (qgl) ((nqw) this.k).getValue();
    }

    public final void b(long j) {
        qfv qfvVar = this.i;
        if (qfvVar != null) {
            qfvVar.invoke(Long.valueOf(j));
        }
    }

    public final boolean c(guh guhVar, long j, long j2, mfv mfvVar, boolean z) {
        pgv pgvVar = this.g;
        if (pgvVar == null) {
            return true;
        }
        rgv rgvVar = pgvVar.b;
        long jA = rgvVar.a(guhVar, j);
        long jA2 = rgvVar.a(guhVar, j2);
        rgvVar.m(z);
        return rgvVar.p(jA, jA2, false, mfvVar);
    }

    public final ArrayList d(guh guhVar) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            nz4.u(new tz4(new sau(guhVar, HttpConstants.CR), (byte) 2), arrayList);
            this.a = true;
        }
        return arrayList;
    }

    public final sfl e(sfl sflVar) {
        long j = sflVar.a;
        if (j == 0) {
            jmg.a("The selectable contains an invalid id: " + j);
        }
        qgl qglVar = this.c;
        if (qglVar.b(j)) {
            jmg.a("Another selectable with the id: " + sflVar + ".selectableId has already subscribed.");
        }
        qglVar.h(j, sflVar);
        this.b.add(sflVar);
        this.a = false;
        return sflVar;
    }

    public final void f(sfl sflVar) {
        long j = sflVar.a;
        qgl qglVar = this.c;
        if (qglVar.b(j)) {
            this.b.remove(sflVar);
            qglVar.g(j);
            qfv qfvVar = this.j;
            if (qfvVar != null) {
                qfvVar.invoke(Long.valueOf(j));
            }
        }
    }
}
