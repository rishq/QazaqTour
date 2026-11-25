package defpackage;

import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pym extends lp1 implements ypv {
    public static final b71 i = b71.d();
    public final List b;
    public final GaugeManager c;
    public final ar00 d;
    public final kym e;
    public final WeakReference f;
    public String g;
    public boolean h;

    /* JADX WARN: Illegal instructions before constructor call */
    public pym(ar00 ar00Var) {
        kp1 kp1VarA = kp1.a();
        GaugeManager gaugeManager = GaugeManager.getInstance();
        super(kp1VarA);
        this.e = oym.R();
        this.f = new WeakReference(this);
        this.d = ar00Var;
        this.c = gaugeManager;
        this.b = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    @Override // defpackage.ypv
    public final void a(PerfSession perfSession) {
        if (perfSession == null) {
            i.f("Unable to add new SessionId to the Network Trace. Continuing without it.");
            return;
        }
        kym kymVar = this.e;
        if (!((oym) kymVar.c).J() || ((oym) kymVar.c).P()) {
            return;
        }
        this.b.add(perfSession);
    }

    public final void b() {
        List listUnmodifiableList;
        SessionManager.getInstance().unregisterForSessionUpdates(this.f);
        unregisterForAppState();
        synchronized (this.b) {
            try {
                ArrayList arrayList = new ArrayList();
                for (PerfSession perfSession : this.b) {
                    if (perfSession != null) {
                        arrayList.add(perfSession);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        xup[] xupVarArrB = PerfSession.b(listUnmodifiableList);
        if (xupVarArrB != null) {
            kym kymVar = this.e;
            List listAsList = Arrays.asList(xupVarArrB);
            kymVar.k();
            ((oym) kymVar.c).w(listAsList);
        }
        oym oymVar = (oym) this.e.i();
        String str = this.g;
        if (str == null) {
            Pattern pattern = qym.a;
        } else if (qym.a.matcher(str).matches()) {
            i.a("Dropping network request from a 'User-Agent' that is not allowed");
            return;
        }
        if (this.h) {
            return;
        }
        ar00 ar00Var = this.d;
        ar00Var.j.execute(new er5(ar00Var, oymVar, getAppState(), (byte) 9));
        this.h = true;
    }

    public final void c(String str) {
        mym mymVar;
        if (str != null) {
            String upperCase = str.toUpperCase();
            upperCase.getClass();
            switch (upperCase) {
                case "OPTIONS":
                    mymVar = mym.OPTIONS;
                    break;
                case "GET":
                    mymVar = mym.GET;
                    break;
                case "PUT":
                    mymVar = mym.PUT;
                    break;
                case "HEAD":
                    mymVar = mym.HEAD;
                    break;
                case "POST":
                    mymVar = mym.POST;
                    break;
                case "PATCH":
                    mymVar = mym.PATCH;
                    break;
                case "TRACE":
                    mymVar = mym.TRACE;
                    break;
                case "CONNECT":
                    mymVar = mym.CONNECT;
                    break;
                case "DELETE":
                    mymVar = mym.DELETE;
                    break;
                default:
                    mymVar = mym.HTTP_METHOD_UNKNOWN;
                    break;
            }
            kym kymVar = this.e;
            kymVar.k();
            ((oym) kymVar.c).T(mymVar);
        }
    }

    public final void e(int i2) {
        kym kymVar = this.e;
        kymVar.k();
        ((oym) kymVar.c).U(i2);
    }

    public final void g(long j) {
        kym kymVar = this.e;
        kymVar.k();
        ((oym) kymVar.c).W(j);
    }

    public final void h(long j) {
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f);
        kym kymVar = this.e;
        kymVar.k();
        ((oym) kymVar.c).S(j);
        a(perfSession);
        if (perfSession.d) {
            this.c.collectGaugeMetricOnce(perfSession.c);
        }
    }

    public final void i(String str) {
        kym kymVar = this.e;
        if (str == null) {
            kymVar.k();
            ((oym) kymVar.c).x();
            return;
        }
        if (str.length() <= 128) {
            for (int i2 = 0; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt > 31 && cCharAt <= 127) {
                }
            }
            kymVar.k();
            ((oym) kymVar.c).X(str);
            return;
        }
        i.f("The content type of the response is not a valid content-type:".concat(str));
    }

    public final void j(long j) {
        kym kymVar = this.e;
        kymVar.k();
        ((oym) kymVar.c).Y(j);
    }

    public final void k(long j) {
        kym kymVar = this.e;
        kymVar.k();
        ((oym) kymVar.c).a0(j);
        if (SessionManager.getInstance().perfSession().d) {
            this.c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().c);
        }
    }

    public final void l(String str) {
        n5g n5gVarC;
        int iLastIndexOf;
        if (str != null) {
            n5g n5gVarC2 = null;
            try {
                m5g m5gVar = new m5g();
                m5gVar.f(null, str);
                n5gVarC = m5gVar.c();
            } catch (IllegalArgumentException unused) {
                n5gVarC = null;
            }
            if (n5gVarC != null) {
                m5g m5gVarF = n5gVarC.f();
                m5gVarF.e = pk5.A(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
                m5gVarF.f = pk5.A(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#", false);
                m5gVarF.i = null;
                m5gVarF.h = null;
                str = m5gVarF.toString();
            }
            if (str.length() > 2000) {
                if (str.charAt(2000) == '/') {
                    str = str.substring(0, 2000);
                } else {
                    try {
                        m5g m5gVar2 = new m5g();
                        m5gVar2.f(null, str);
                        n5gVarC2 = m5gVar2.c();
                    } catch (IllegalArgumentException unused2) {
                    }
                    str = (n5gVarC2 != null && n5gVarC2.b().lastIndexOf(47) >= 0 && (iLastIndexOf = str.lastIndexOf(47, 1999)) >= 0) ? str.substring(0, iLastIndexOf) : str.substring(0, 2000);
                }
            }
            kym kymVar = this.e;
            kymVar.k();
            ((oym) kymVar.c).c0(str);
        }
    }
}
