package defpackage;

import android.os.Build;
import android.os.Trace;
import ch.qos.logback.core.CoreConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class j8a implements x520 {
    public static final Pattern f;
    public static final zx10 g;
    public final aih a;
    public final cr4 b;
    public final AtomicReference c;
    public final p37 d;
    public final CopyOnWriteArraySet e;

    static {
        Pattern patternCompile = Pattern.compile("^[a-zA-Z0-9_]{1,32}$");
        patternCompile.getClass();
        f = patternCompile;
        g = new zx10("", "", "", jaa.b);
    }

    public j8a(aih aihVar, cr4 cr4Var, xxg xxgVar) {
        aihVar.getClass();
        this.a = aihVar;
        this.b = cr4Var;
        this.c = new AtomicReference(g);
        this.d = new p37(this, (byte) 22);
        this.e = new CopyOnWriteArraySet();
        if (g() == null) {
            ((t4w) aihVar).b(new i8a(Long.valueOf(cr4Var.d()), (byte) 0));
        }
    }

    public final void a(String str) {
        if (f.matcher(str).matches()) {
            Set set = n().d;
            if (set == null || (set.size() < 10 && !set.contains(str))) {
                Set set2 = n().d;
                Set setG = set2 != null ? nuv.g(str, set2) : muv.d(str);
                j(zx10.a(n(), null, null, null, setG, 7));
                ((t4w) this.a).b(new ow(setG, (byte) 1));
            }
        }
    }

    public final void b() {
        Set set = n().d;
        if (set == null || !set.isEmpty()) {
            HashSet hashSet = new HashSet();
            if (i()) {
                hashSet.add("payer");
            }
            Long lG = g();
            if (lG != null && this.b.d() - lG.longValue() <= CoreConstants.MILLIS_IN_ONE_DAY) {
                hashSet.add("first_day");
            }
            j(zx10.a(n(), null, null, null, hashSet, 7));
            ((t4w) this.a).b(new ow(hashSet, (byte) 1));
        }
    }

    public final void c() {
        k(null);
    }

    public final void d() {
        l(null);
    }

    public final void e(String str) {
        Set set = n().d;
        if (set == null || set.contains(str)) {
            Set set2 = n().d;
            LinkedHashSet linkedHashSetE = set2 != null ? nuv.e(str, set2) : new LinkedHashSet();
            j(zx10.a(n(), null, null, null, linkedHashSetE, 7));
            ((t4w) this.a).b(new ow(linkedHashSetE, (byte) 1));
        }
    }

    public final void f() {
        m(null);
    }

    public final Long g() {
        s4w s4wVar;
        Object objH;
        t4w t4wVar = (t4w) this.a;
        t4wVar.getClass();
        q4w q4wVar = new q4w(t4wVar, (byte) 2);
        r4w r4wVar = (r4w) t4wVar.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get("io.embrace.installtimestamp")) == null) {
            objH = t4wVar.h(q4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!(obj instanceof Long)) {
                obj = null;
            }
            objH = (Long) obj;
        }
        return (Long) objH;
    }

    public final zx10 h() {
        aih aihVar = this.a;
        a4a a4aVar = a4a.a;
        boolean z = true;
        boolean z2 = Build.VERSION.SDK_INT >= 29 && Trace.isEnabled();
        if (z2) {
            Trace.beginSection("emb-load-user-info-from-pref");
        }
        try {
            String strE = ((t4w) aihVar).e("io.embrace.userid");
            String strE2 = ((t4w) aihVar).e("io.embrace.username");
            String strE3 = ((t4w) aihVar).e("io.embrace.useremail");
            HashSet hashSet = new HashSet();
            Set setG = ((t4w) aihVar).g("io.embrace.userpersonas");
            if (setG != null) {
                hashSet.addAll(setG);
            }
            hashSet.remove("payer");
            if (i()) {
                hashSet.add("payer");
            }
            hashSet.remove("first_day");
            Long lG = g();
            if (lG == null || this.b.d() - lG.longValue() > CoreConstants.MILLIS_IN_ONE_DAY) {
                z = false;
            }
            if (z) {
                hashSet.add("first_day");
            }
            return new zx10(strE, strE3, strE2, hashSet);
        } finally {
            if (z2) {
                Trace.endSection();
            }
        }
    }

    public final boolean i() {
        s4w s4wVar;
        Object objH;
        t4w t4wVar = (t4w) this.a;
        t4wVar.getClass();
        q4w q4wVar = new q4w(t4wVar, (byte) 3);
        r4w r4wVar = (r4w) t4wVar.c.get();
        if (r4wVar == null || (s4wVar = (s4w) r4wVar.b.get("io.embrace.userispayer")) == null) {
            objH = t4wVar.h(q4wVar);
        } else {
            Object obj = s4wVar.a;
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            objH = (Boolean) obj;
        }
        Boolean bool = (Boolean) objH;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void j(zx10 zx10Var) {
        synchronized (this.c) {
            this.c.set(zx10Var);
            Unit unit = Unit.a;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    public final void k(String str) {
        String str2 = n().b;
        if (str2 == null || !str2.equals(str)) {
            j(zx10.a(n(), null, str, null, null, 13));
            ((t4w) this.a).b(new uk(str, (byte) 28));
        }
    }

    public final void l(String str) {
        String str2 = n().a;
        if (str2 == null || !str2.equals(str)) {
            j(zx10.a(n(), str, null, null, null, 14));
            ((t4w) this.a).b(new uk(str, (byte) 26));
        }
    }

    public final void m(String str) {
        String str2 = n().c;
        if (str2 == null || !str2.equals(str)) {
            j(zx10.a(n(), null, null, str, null, 11));
            ((t4w) this.a).b(new uk(str, (byte) 27));
        }
    }

    public final zx10 n() {
        Object obj = this.c.get();
        zx10 zx10Var = g;
        if (obj == zx10Var) {
            synchronized (this.c) {
                try {
                    if (this.c.get() == zx10Var) {
                        this.c.set(((j8a) this.d.c).h());
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Object obj2 = this.c.get();
        obj2.getClass();
        return (zx10) obj2;
    }
}
