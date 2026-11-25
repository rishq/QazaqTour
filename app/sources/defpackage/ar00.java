package defpackage;

import android.content.Context;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ar00 implements jp1 {
    public static final b71 s = b71.d();
    public static final ar00 t = new ar00();
    public final ConcurrentHashMap b;
    public a3d e;
    public z3d f;
    public n3d g;
    public Cfor h;
    public mbd i;
    public Context k;
    public ws5 l;
    public ayr m;
    public kp1 n;
    public up1 o;
    public String p;
    public String q;
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final AtomicBoolean d = new AtomicBoolean(false);
    public boolean r = false;
    public final ThreadPoolExecutor j = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public ar00() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.b = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static String a(tup tupVar) {
        if (tupVar.d()) {
            jaz jazVarE = tupVar.e();
            long jF = jazVarE.F();
            Locale locale = Locale.ENGLISH;
            return u.k("trace metric: ", jazVarE.G(), " (duration: ", new DecimalFormat("#.####").format(jF / 1000.0d), "ms)");
        }
        if (tupVar.b()) {
            oym oymVarC = tupVar.c();
            long jG = oymVarC.P() ? oymVarC.G() : 0L;
            String strValueOf = oymVarC.L() ? String.valueOf(oymVarC.B()) : "UNKNOWN";
            Locale locale2 = Locale.ENGLISH;
            return u.p(rr4.w("network request trace: ", oymVarC.I(), " (responseCode: ", strValueOf, ", responseTime: "), new DecimalFormat("#.####").format(jG / 1000.0d), "ms)");
        }
        if (!tupVar.a()) {
            return "log";
        }
        tge tgeVarF = tupVar.f();
        Locale locale3 = Locale.ENGLISH;
        boolean zD = tgeVarF.D();
        int iA = tgeVarF.A();
        int iZ = tgeVarF.z();
        StringBuilder sb = new StringBuilder("gauges (hasMetadata: ");
        sb.append(zD);
        sb.append(", cpuGaugeCount: ");
        sb.append(iA);
        sb.append(", memoryGaugeCount: ");
        return d6e.q(sb, ")", iZ);
    }

    public final void b(sup supVar) {
        if (supVar.d()) {
            this.n.b(a76.TRACE_EVENT_RATE_LIMITED.toString());
        } else if (supVar.b()) {
            this.n.b(a76.NETWORK_TRACE_EVENT_RATE_LIMITED.toString());
        }
    }

    public final void c(jaz jazVar, aq1 aq1Var) {
        this.j.execute(new er5(this, jazVar, aq1Var, (byte) 8));
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:137:0x032f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0369  */
    /* JADX WARN: Code duplicated, block: B:144:0x0373  */
    /* JADX WARN: Code duplicated, block: B:147:0x038e  */
    /* JADX WARN: Code duplicated, block: B:156:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x03af  */
    /* JADX WARN: Code duplicated, block: B:162:0x03bb A[Catch: all -> 0x03c3, TRY_LEAVE, TryCatch #1 {, blocks: (B:160:0x03b7, B:162:0x03bb), top: B:231:0x03b7 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:172:0x0401  */
    /* JADX WARN: Code duplicated, block: B:174:0x040b  */
    /* JADX WARN: Code duplicated, block: B:177:0x0426  */
    /* JADX WARN: Code duplicated, block: B:179:0x042e  */
    /* JADX WARN: Code duplicated, block: B:183:0x0436  */
    /* JADX WARN: Code duplicated, block: B:190:0x0465  */
    /* JADX WARN: Code duplicated, block: B:197:0x0498  */
    /* JADX WARN: Code duplicated, block: B:202:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:204:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:208:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:213:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:214:0x0500  */
    /* JADX WARN: Code duplicated, block: B:216:0x0512  */
    /* JADX WARN: Code duplicated, block: B:219:0x0527  */
    /* JADX WARN: Code duplicated, block: B:221:0x0531  */
    /* JADX WARN: Code duplicated, block: B:222:0x054a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0553  */
    /* JADX WARN: Code duplicated, block: B:226:0x0565  */
    /* JADX WARN: Code duplicated, block: B:231:0x03b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0442, code lost:
    
        if (defpackage.ayr.a(r14.c().C()) == false) goto L185;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(defpackage.rup r14, defpackage.aq1 r15) {
        /*
            Method dump skipped, instruction units count: 1394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar00.d(rup, aq1):void");
    }

    @Override // defpackage.jp1
    public final void onUpdateAppState(aq1 aq1Var) {
        byte b = 0;
        this.r = aq1Var == aq1.FOREGROUND;
        if (this.d.get()) {
            this.j.execute(new zq00(this, b));
        }
    }
}
