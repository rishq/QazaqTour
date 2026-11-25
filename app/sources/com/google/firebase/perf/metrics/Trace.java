package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.perf.session.PerfSession;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.perf.util.Timer;
import defpackage.ar00;
import defpackage.b71;
import defpackage.b76;
import defpackage.c6j;
import defpackage.d6e;
import defpackage.jy9;
import defpackage.k530;
import defpackage.kp1;
import defpackage.lp1;
import defpackage.u;
import defpackage.uup;
import defpackage.ws5;
import defpackage.ypv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class Trace extends lp1 implements Parcelable, ypv {
    public static final Parcelable.Creator<Trace> CREATOR;
    public static final b71 n = b71.d();
    public final WeakReference b;
    public final Trace c;
    public final GaugeManager d;
    public final String e;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap g;
    public final List h;
    public final ArrayList i;
    public final ar00 j;
    public final jy9 k;
    public Timer l;
    public Timer m;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class a implements Parcelable.Creator<Trace> {
        @Override // android.os.Parcelable.Creator
        public final Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false);
        }

        @Override // android.os.Parcelable.Creator
        public final Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public class b implements Parcelable.Creator<Trace> {
        @Override // android.os.Parcelable.Creator
        public final Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true);
        }

        @Override // android.os.Parcelable.Creator
        public final Trace[] newArray(int i) {
            return new Trace[i];
        }
    }

    static {
        new ConcurrentHashMap();
        CREATOR = new a();
        new b();
    }

    public Trace(Parcel parcel, boolean z) {
        super(z ? null : kp1.a());
        this.b = new WeakReference(this);
        this.c = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.e = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f = concurrentHashMap;
        this.g = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, Counter.class.getClassLoader());
        this.l = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        this.m = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.h = listSynchronizedList;
        parcel.readList(listSynchronizedList, PerfSession.class.getClassLoader());
        if (z) {
            this.j = null;
            this.k = null;
            this.d = null;
        } else {
            this.j = ar00.t;
            this.k = new jy9((byte) 29);
            this.d = GaugeManager.getInstance();
        }
    }

    @Override // defpackage.ypv
    public final void a(PerfSession perfSession) {
        if (perfSession == null) {
            n.f("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (this.l == null || b()) {
                return;
            }
            this.h.add(perfSession);
        }
    }

    public final boolean b() {
        return this.m != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void finalize() throws Throwable {
        try {
            if ((this.l != null) && !b()) {
                n.g("Trace '%s' is started but not stopped when it is destructed!", this.e);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    public String getAttribute(String str) {
        return (String) this.g.get(str);
    }

    public Map<String, String> getAttributes() {
        return new HashMap(this.g);
    }

    public long getLongMetric(String str) {
        Counter counter = str != null ? (Counter) this.f.get(str.trim()) : null;
        if (counter == null) {
            return 0L;
        }
        return counter.c.get();
    }

    public void incrementMetric(String str, long j) {
        String strC = uup.c(str);
        b71 b71Var = n;
        if (strC != null) {
            b71Var.c("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        Timer timer = this.l;
        String str2 = this.e;
        if (timer == null) {
            b71Var.g("Cannot increment metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (b()) {
            b71Var.g("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f;
        Counter counter = (Counter) concurrentHashMap.get(strTrim);
        if (counter == null) {
            counter = new Counter(strTrim);
            concurrentHashMap.put(strTrim, counter);
        }
        AtomicLong atomicLong = counter.c;
        atomicLong.addAndGet(j);
        b71Var.b("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(atomicLong.get()), str2);
    }

    public void putAttribute(String str, String str2) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.g;
        b71 b71Var = n;
        try {
            str = str.trim();
            str2 = str2.trim();
            boolean zB = b();
            String str3 = this.e;
            if (zB) {
                Locale locale = Locale.ENGLISH;
                k530.l(d6e.B("Trace '", str3, "' has been stopped"));
            } else if (concurrentHashMap.containsKey(str) || concurrentHashMap.size() < 5) {
                uup.b(str, str2);
            } else {
                Locale locale2 = Locale.ENGLISH;
                k530.l("Exceeds max limit of number of attributes - 5");
            }
            b71Var.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, str3);
            z = true;
        } catch (Exception e) {
            b71Var.c("Can not set attribute '%s' with value '%s' (%s)", str, str2, e.getMessage());
            z = false;
        }
        if (z) {
            concurrentHashMap.put(str, str2);
        }
    }

    public void putMetric(String str, long j) {
        String strC = uup.c(str);
        b71 b71Var = n;
        if (strC != null) {
            b71Var.c("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        Timer timer = this.l;
        String str2 = this.e;
        if (timer == null) {
            b71Var.g("Cannot set value for metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (b()) {
            b71Var.g("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.f;
        Counter counter = (Counter) concurrentHashMap.get(strTrim);
        if (counter == null) {
            counter = new Counter(strTrim);
            concurrentHashMap.put(strTrim, counter);
        }
        counter.c.set(j);
        b71Var.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), str2);
    }

    public void removeAttribute(String str) {
        if (!b()) {
            this.g.remove(str);
        } else if (n.a) {
            Log.e("FirebasePerformance", "Can't remove a attribute from a Trace that's stopped.");
        }
    }

    public void start() {
        String str;
        boolean zO = ws5.e().o();
        b71 b71Var = n;
        if (!zO) {
            b71Var.a("Trace feature is disabled.");
            return;
        }
        String str2 = this.e;
        if (str2 != null) {
            if (str2.length() <= 100) {
                if (!str2.startsWith("_")) {
                    str = null;
                    break;
                }
                b76[] b76VarArrValues = b76.values();
                int length = b76VarArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        if (!str2.startsWith("_st_")) {
                            str = "Trace name must not start with '_'";
                            break;
                        }
                        break;
                    } else if (!b76VarArrValues[i].toString().equals(str2)) {
                        i++;
                    }
                    str = null;
                    break;
                }
            } else {
                Locale locale = Locale.US;
                str = "Trace name must not exceed 100 characters";
            }
        } else {
            str = "Trace name must not be null";
        }
        if (str != null) {
            b71Var.c("Cannot start trace '%s'. Trace name is invalid.(%s)", str2, str);
            return;
        }
        if (this.l != null) {
            b71Var.c("Trace '%s' has already started, should not start again!", str2);
            return;
        }
        this.k.getClass();
        this.l = new Timer();
        registerForAppState();
        PerfSession perfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.b);
        a(perfSession);
        if (perfSession.d) {
            this.d.collectGaugeMetricOnce(perfSession.c);
        }
    }

    public void stop() {
        Timer timer = this.l;
        String str = this.e;
        b71 b71Var = n;
        if (timer == null) {
            b71Var.c("Trace '%s' has not been started so unable to stop!", str);
            return;
        }
        if (b()) {
            b71Var.c("Trace '%s' has already stopped, should not stop again!", str);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.b);
        unregisterForAppState();
        this.k.getClass();
        Timer timer2 = new Timer();
        this.m = timer2;
        if (this.c == null) {
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                Trace trace = (Trace) u.f(1, arrayList);
                if (trace.m == null) {
                    trace.m = timer2;
                }
            }
            if (str.isEmpty()) {
                if (b71Var.a) {
                    Log.e("FirebasePerformance", "Trace name is empty, no log is sent to server");
                    return;
                }
                return;
            }
            this.j.c(new c6j((Object) this, (byte) 26).b(), getAppState());
            if (SessionManager.getInstance().perfSession().d) {
                this.d.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().c);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.c, 0);
        parcel.writeString(this.e);
        parcel.writeList(this.i);
        parcel.writeMap(this.f);
        parcel.writeParcelable(this.l, 0);
        parcel.writeParcelable(this.m, 0);
        synchronized (this.h) {
            parcel.writeList(this.h);
        }
    }

    public Trace(String str, ar00 ar00Var, jy9 jy9Var, kp1 kp1Var, GaugeManager gaugeManager) {
        super(kp1Var);
        this.b = new WeakReference(this);
        this.c = null;
        this.e = str.trim();
        this.i = new ArrayList();
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.k = jy9Var;
        this.j = ar00Var;
        this.h = Collections.synchronizedList(new ArrayList());
        this.d = gaugeManager;
    }

    public Trace(String str, ar00 ar00Var, jy9 jy9Var, kp1 kp1Var) {
        this(str, ar00Var, jy9Var, kp1Var, GaugeManager.getInstance());
    }
}
