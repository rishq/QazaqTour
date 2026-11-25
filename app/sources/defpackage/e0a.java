package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e0a implements jw3 {
    public static final long[] f = new long[0];
    public long b;
    public final Object c;
    public final Object d;
    public Object e;

    public e0a(emv emvVar, m9h m9hVar) {
        emvVar.getClass();
        this.c = emvVar;
        this.d = m9hVar;
        int iE = emvVar.e();
        if (iE <= 64) {
            this.b = iE != 64 ? (-1) << iE : 0L;
            this.e = f;
            return;
        }
        this.b = 0L;
        int i = (iE - 1) >>> 6;
        long[] jArr = new long[i];
        if ((iE & 63) != 0) {
            jArr[i - 1] = (-1) << iE;
        }
        this.e = jArr;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x002c A[SYNTHETIC] */
    public boolean a(uu uuVar, n1s n1sVar, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.e).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            q1s q1sVar = (q1s) it.next();
            q1sVar.getClass();
            synchronized (q1sVar) {
                if (z) {
                    try {
                        if (q1sVar.g != null) {
                            if (q1sVar.h(uuVar, arrayList)) {
                                n1sVar.a(q1sVar);
                                return true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (q1sVar.h(uuVar, arrayList)) {
                    n1sVar.a(q1sVar);
                    return true;
                }
                Unit unit = Unit.a;
            }
        }
    }

    public int b(q1s q1sVar, long j) {
        byte[] bArr = ua20.a;
        ArrayList arrayList = q1sVar.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + q1sVar.b.a.i + " was leaked. Did you forget to close a response body?";
                yeq yeqVar = yeq.a;
                yeq.a.k(((l1s) reference).a, str);
                arrayList.remove(i);
                q1sVar.j = true;
                if (arrayList.isEmpty()) {
                    q1sVar.q = j - this.b;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        pym pymVar = (pym) this.d;
        n6t n6tVar = ((n1s) xv3Var).c;
        if (n6tVar != null) {
            n5g n5gVar = n6tVar.a;
            if (n5gVar != null) {
                pymVar.l(n5gVar.j().toString());
            }
            String str = n6tVar.b;
            if (str != null) {
                pymVar.c(str);
            }
        }
        pymVar.h(this.b);
        rr4.A((Timer) this.e, pymVar, pymVar);
        ((jw3) this.c).onFailure(xv3Var, iOException);
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        FirebasePerfOkHttpClient.a(kbtVar, (pym) this.d, this.b, ((Timer) this.e).a());
        ((jw3) this.c).onResponse(xv3Var, kbtVar);
    }

    public e0a(ScheduledExecutorService scheduledExecutorService, wm8 wm8Var, long j) {
        scheduledExecutorService.getClass();
        this.c = scheduledExecutorService;
        this.d = wm8Var;
        this.b = j;
    }

    public e0a(mey meyVar) {
        meyVar.getClass();
        TimeUnit.MINUTES.getClass();
        this.b = 300000000000L;
        this.c = meyVar.d();
        this.d = new vh9((byte) 1, this, u.p(new StringBuilder(), ua20.h, " ConnectionPool"));
        this.e = new ConcurrentLinkedQueue();
    }

    public e0a(jw3 jw3Var, ar00 ar00Var, Timer timer, long j) {
        this.c = jw3Var;
        this.d = new pym(ar00Var);
        this.b = j;
        this.e = timer;
    }
}
