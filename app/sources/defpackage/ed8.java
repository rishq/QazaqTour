package defpackage;

import android.util.Log;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ed8 implements ofy {
    public final id8 b;
    public final m45 c;
    public final to6 d;
    public final Function0 e;
    public final s9 f;
    public final xp30 g;
    public final sm3 h;
    public final AtomicLong i;
    public final AtomicLong j;
    public cqa k;
    public String l;
    public final LinkedHashMap m;
    public boolean n;
    public Map o;
    public final z340 p;

    public ed8(id8 id8Var, m45 m45Var, to6 to6Var, io6 io6Var, s9 s9Var, v9 v9Var) {
        b97 b97Var = new b97((byte) 23);
        this.b = id8Var;
        this.c = m45Var;
        this.d = to6Var;
        this.e = b97Var;
        this.f = s9Var;
        this.g = new xp30(m45Var);
        Continuation continuation = null;
        this.h = ut3.I(Integer.MAX_VALUE, null, null, 6);
        this.i = new AtomicLong(((Number) b97Var.invoke()).longValue());
        this.j = new AtomicLong(0L);
        this.l = "foreground";
        this.m = new LinkedHashMap();
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.o = aaaVar;
        ln1.f0(to6Var, io6Var, null, new t36(this, continuation, (byte) 14), 2);
        uq50.O(new ced(j740.v(v9Var.a()), new or(this, continuation, (byte) 22), (byte) 2), to6Var);
        this.p = new z340((Object) this, (byte) 16);
    }

    public static String s(eaz eazVar, ruw ruwVar) {
        return eazVar.getInstance() + ServerSentEventKt.COLON + ruwVar.a();
    }

    public final void b(uc8 uc8Var) {
        Object objMo44trySendJP2dKIU = this.h.mo44trySendJP2dKIU(uc8Var);
        if (objMo44trySendJP2dKIU instanceof rh4) {
            Log.e("DatabaseLoggingTelemetry", "failed to enqueue telemetry command: " + uc8Var, sh4.a(objMo44trySendJP2dKIU));
        }
    }

    @Override // defpackage.ofy
    public final void c(eaz eazVar) {
        eazVar.getClass();
    }

    @Override // defpackage.ofy
    public final void d(lfy lfyVar) {
        long jLongValue = ((Number) this.e.invoke()).longValue();
        if (lfyVar.equals(bd8.a)) {
            b(new sc8("foreground", "foreground_transition", jLongValue));
            return;
        }
        if (lfyVar.equals(ad8.a)) {
            b(new sc8("background", "background_transition", jLongValue));
            b(new mc8(jLongValue - 1209600000));
        } else if (lfyVar instanceof cd8) {
            cd8 cd8Var = (cd8) lfyVar;
            b(new tc8(cd8Var.a, cd8Var.b, jLongValue));
        } else if (lfyVar instanceof lbj) {
            lbj lbjVar = (lbj) lfyVar;
            b(new nc8(lbjVar.a, lbjVar.b, lbjVar.c, jLongValue));
        }
    }

    @Override // defpackage.ofy
    public final laz f(eaz eazVar) {
        eazVar.getClass();
        return new laz(this, eazVar);
    }

    public final cqa g(long j) {
        boolean z = this.n;
        id8 id8Var = this.b;
        if (!z) {
            long jLongValue = ((Number) this.e.invoke()).longValue();
            m45 m45Var = this.c;
            String str = (String) m45Var.c;
            List<Pair> listJ = iz4.j(new Pair("app.flavor", "production"), new Pair("app.releaseMode", "release"), new Pair("app.version", "26.11.30"), new Pair("app.buildNumber", "60564"), new Pair("app.process.identifier", str), new Pair("app.processName", (String) m45Var.d), new Pair("os.version", (String) m45Var.e), new Pair("device.bootTime", (String) m45Var.h));
            ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
            for (Pair pair : listJ) {
                arrayList.add(xp30.b(this.g, (String) pair.b, (String) pair.c, dd8.PROCESS.getDbValue(), jLongValue, null, str));
            }
            id8Var.f(arrayList);
            List listJ2 = iz4.j(new Pair("device_model", (String) m45Var.g), new Pair("device_manufacturer", (String) m45Var.f), new Pair("device_memory", (String) m45Var.i));
            ArrayList<Pair> arrayList2 = new ArrayList();
            for (Object obj : listJ2) {
                String str2 = (String) ((Pair) obj).b;
                String dbValue = dd8.PERMANENT.getDbValue();
                dbValue.getClass();
                str2.getClass();
                if (!((Boolean) khg.x0(id8Var.a, true, false, new uf(dbValue, str2, (byte) 3))).booleanValue()) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            for (Pair pair2 : arrayList2) {
                arrayList3.add(xp30.b(this.g, (String) pair2.b, (String) pair2.c, dd8.PERMANENT.getDbValue(), jLongValue, null, null));
            }
            if (!arrayList3.isEmpty()) {
                id8Var.f(arrayList3);
            }
            this.n = true;
        }
        cqa cqaVar = this.k;
        if (cqaVar != null) {
            return cqaVar;
        }
        cqa cqaVarP = p(j, this.l, "initial");
        this.k = cqaVarP;
        id8Var.g(cqaVarP);
        t(cqaVarP, j);
        return cqaVarP;
    }

    @Override // defpackage.ofy
    public final nfy h() {
        return gjk.s;
    }

    @Override // defpackage.ofy
    public final void i(eaz eazVar) {
        eazVar.getClass();
    }

    @Override // defpackage.ofy
    public final void j(eaz eazVar) {
        eazVar.getClass();
    }

    @Override // defpackage.ofy
    public final void m(dvp dvpVar, eaz eazVar) {
        dvpVar.getClass();
        eazVar.getClass();
    }

    @Override // defpackage.ofy
    public final vfy o() {
        return this.p;
    }

    public final cqa p(long j, String str, String str2) {
        long jIncrementAndGet = this.i.incrementAndGet();
        xp30 xp30Var = this.g;
        xp30Var.getClass();
        str.getClass();
        String str3 = (String) ((m45) xp30Var.b).c;
        String name = Thread.currentThread().getName();
        name.getClass();
        return new cqa(jIncrementAndGet, str3, name, j, j, rlc.V1, str, str2);
    }

    public final void q(xd xdVar, long j, long j2, boolean z) {
        xdVar.getClass();
        String str = xdVar.a;
        String str2 = xdVar.b;
        String str3 = xdVar.c;
        long j3 = xdVar.d;
        int dbValue = zc8.INFO.getDbValue();
        ko40 ko40Var = xc8.a;
        this.g.getClass();
        str.getClass();
        str3.getClass();
        ko40Var.getClass();
        dqa[] dqaVarArr = {new dqa(j, str, str3, str2, j3, j2, null, dbValue, (String) ko40Var.d, CollectionsKt.b0((ArrayList) ko40Var.e, ".", null, null, null, 62), (pe8) ko40Var.c, null, z)};
        id8 id8Var = this.b;
    }

    public final void r(String str, String str2, dd8 dd8Var, long j) {
        str.getClass();
        dd8Var.getClass();
        cqa cqaVarG = g(j);
        bqa[] bqaVarArr = {xp30.b(this.g, str, str2, dd8Var.getDbValue(), j, dd8Var == dd8.SESSION ? Long.valueOf(cqaVarG.a) : null, dd8Var != dd8.PERMANENT ? (String) this.c.c : null)};
        id8 id8Var = this.b;
    }

    public final void t(cqa cqaVar, long j) {
        bqa bqaVarB;
        Map map = (Map) new xb8(this).invoke(this.f.a.k);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                long j2 = cqaVar.a;
                String dbValue = dd8.SESSION.getDbValue();
                String str3 = (String) this.c.c;
                bqaVarB = xp30.b(this.g, str, str2, dbValue, j, Long.valueOf(j2), str3);
            } else {
                bqaVarB = null;
            }
            if (bqaVarB != null) {
                arrayList.add(bqaVarB);
            }
        }
        if (!arrayList.isEmpty()) {
            this.b.f(arrayList);
        }
        this.o = map;
    }
}
