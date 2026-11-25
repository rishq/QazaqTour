package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class a620 {
    public static final /* synthetic */ dgh[] d = {new lkr(a620.class, "userSessionPropertiesService", "getUserSessionPropertiesService()Lio/embrace/android/embracesdk/internal/capture/session/UserSessionPropertiesService;", 0), new lkr(a620.class, "sessionOrchestrator", "getSessionOrchestrator()Lio/embrace/android/embracesdk/internal/session/orchestrator/SessionOrchestrator;", 0)};
    public final c9j a;
    public final i550 b;
    public final i550 c;

    public a620(cal calVar, c9j c9jVar) {
        this.a = c9jVar;
        byte b = 27;
        this.b = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 15));
        this.c = new i550(new e6(c9jVar, b), new yk3(calVar, (byte) 16));
    }

    public final void a() {
        throw null;
    }

    public final boolean b(String str, String str2, qkr qkrVar) {
        pkr pkrVar;
        String strConcat;
        if (this.a.j("add_session_property", true)) {
            int i = z520.a[qkrVar.ordinal()];
            if (i == 1) {
                pkrVar = pkr.USER_SESSION;
            } else if (i == 2) {
                pkrVar = pkr.PROCESS;
            } else {
                if (i != 3) {
                    k530.a();
                    return false;
                }
                pkrVar = pkr.PERMANENT;
            }
            h620 h620Var = (h620) this.b.getValue(this, d[0]);
            if (h620Var != null) {
                pkrVar.getClass();
                if (!(str.length() == 0)) {
                    String strConcat2 = str.length() <= 128 ? str : sdx.J(125, str).concat("...");
                    if (!strConcat2.equals(str)) {
                        h620Var.c.c("session_property_key", vq1.TRUNCATE_STRING);
                    }
                    if (((zs5) h620Var.b).l.a(strConcat2)) {
                        strConcat = "<redacted>";
                    } else {
                        strConcat = str2.length() <= 1024 ? str2 : sdx.J(1021, str2).concat("...");
                        if (!strConcat.equals(str2)) {
                            h620Var.c.c("session_property_value", vq1.TRUNCATE_STRING);
                        }
                    }
                    l8a l8aVar = (l8a) h620Var.d.getValue();
                    l8aVar.getClass();
                    synchronized (l8aVar.e) {
                        try {
                            int size = l8aVar.a().size();
                            int i2 = l8aVar.d;
                            if (size <= i2 && (size != i2 || l8aVar.a().containsKey(strConcat2))) {
                                k8a k8aVar = (k8a) l8aVar.a().get(strConcat2);
                                pkr pkrVar2 = k8aVar != null ? k8aVar.b : null;
                                l8aVar.a().put(strConcat2, new k8a(strConcat, pkrVar));
                                pkr pkrVar3 = pkr.PERMANENT;
                                if (pkrVar == pkrVar3 || pkrVar2 == pkrVar3) {
                                    ((t4w) l8aVar.a).b(new oq9((Object) l8aVar, (byte) 9));
                                }
                                l8aVar.b.a(baj.f0(strConcat2), strConcat);
                                return true;
                            }
                            l8aVar.c.c("session_property", vq1.DROP);
                            return false;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void c() {
        if (this.a.j("end_session", true)) {
            isv isvVar = (isv) this.c.getValue(this, d[1]);
            if (isvVar != null) {
                qsv qsvVar = (qsv) isvVar;
                long jD = qsvVar.c.d();
                byte b = 4;
                qsv.n(qsvVar, dq00.END_MANUAL, jD, new msv(qsvVar, jD, (byte) 2), new ksv(qsvVar, jD, b), new lsv(qsvVar, b), null, 32);
            }
        }
    }

    public final void d() {
        throw null;
    }

    public final boolean e(String str) {
        h620 h620Var;
        if (this.a.j("remove_session_property", true) && (h620Var = (h620) this.b.getValue(this, d[0])) != null) {
            if (!(str.length() == 0)) {
                if (str.length() > 128) {
                    str = sdx.J(125, str).concat("...");
                }
                l8a l8aVar = (l8a) h620Var.d.getValue();
                l8aVar.getClass();
                synchronized (l8aVar.e) {
                    k8a k8aVar = (k8a) l8aVar.a().remove(str);
                    if (k8aVar == null) {
                        return false;
                    }
                    if (k8aVar.b == pkr.PERMANENT) {
                        ((t4w) l8aVar.a).b(new oq9((Object) l8aVar, (byte) 9));
                    }
                    ufy ufyVar = l8aVar.b;
                    String strF0 = baj.f0(str);
                    o27 o27Var = ((p27) ufyVar.d).l;
                    z7a z7aVar = o27Var != null ? o27Var.a : null;
                    if (z7aVar != null) {
                        z7aVar.o.remove(strF0);
                        ((euw) z7aVar.a.d).t();
                        fru fruVar = ufyVar.e;
                        if (fruVar != null) {
                            fruVar.invoke();
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
