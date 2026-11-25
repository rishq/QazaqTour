package defpackage;

import com.typesafe.config.ConfigException;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class qr5 {
    public static final ecw a;
    public static final oq5 b;
    public static final oq5 c;
    public static final ks5 d;
    public static final acw e;
    public static final ccw f;

    static {
        ecw ecwVarF = ecw.f("hardcoded value");
        a = ecwVarF;
        b = new oq5(ecwVarF, true);
        c = new oq5(ecwVarF, false);
        d = new ks5(ecwVarF);
        e = new acw(ecwVarF, Collections.EMPTY_LIST);
        f = ccw.Z(ecwVarF);
    }

    public static kq5 a(ClassLoader classLoader, String str, Callable callable) {
        kq5 kq5Var;
        try {
            nr5 nr5Var = or5.a;
            synchronized (nr5Var) {
                if (classLoader != nr5Var.b.get()) {
                    nr5Var.c.clear();
                    nr5Var.b = new WeakReference(classLoader);
                }
                try {
                    wbw wbwVar = pr5.a.c;
                    if (wbwVar != nr5Var.a) {
                        nr5Var.c.clear();
                        nr5Var.a = wbwVar;
                    }
                    kq5Var = (kq5) nr5Var.c.get(str);
                    if (kq5Var == null) {
                        try {
                            kq5Var = (kq5) callable.call();
                            if (kq5Var == null) {
                                throw new ConfigException.BugOrBroken("null config from cache updater", null);
                            }
                            nr5Var.c.put(str, kq5Var);
                        } catch (RuntimeException e2) {
                            throw e2;
                        } catch (Exception e3) {
                            throw new ConfigException.Generic(e3.getMessage(), e3);
                        }
                    }
                } catch (ExceptionInInitializerError e4) {
                    throw rr5.b(e4);
                }
            }
            return kq5Var;
        } catch (ExceptionInInitializerError e5) {
            throw rr5.b(e5);
        }
    }

    public static i2 b(Object obj, ns5 ns5Var, r1e r1eVar) {
        if (ns5Var == null) {
            yll.n("origin not supposed to be null", null);
            return null;
        }
        ecw ecwVar = a;
        if (obj == null) {
            return ns5Var != ecwVar ? new ks5(ns5Var) : d;
        }
        if (obj instanceof i2) {
            return (i2) obj;
        }
        if (obj instanceof Boolean) {
            if (ns5Var != ecwVar) {
                return new oq5(ns5Var, ((Boolean) obj).booleanValue());
            }
            return ((Boolean) obj).booleanValue() ? b : c;
        }
        if (obj instanceof String) {
            return new bt5(ns5Var, (String) obj);
        }
        if (obj instanceof Number) {
            if (obj instanceof Double) {
                return new yq5(ns5Var, ((Double) obj).doubleValue(), null);
            }
            if (obj instanceof Integer) {
                return new tr5(ns5Var, ((Integer) obj).intValue(), null);
            }
            if (obj instanceof Long) {
                return new vr5(ns5Var, ((Long) obj).longValue(), null);
            }
            double dDoubleValue = ((Number) obj).doubleValue();
            long j = (long) dDoubleValue;
            if (j == dDoubleValue) {
                return (j > 2147483647L || j < -2147483648L) ? new vr5(ns5Var, j, null) : new tr5(ns5Var, (int) j, null);
            }
            return new yq5(ns5Var, dDoubleValue, null);
        }
        if (obj instanceof Duration) {
            return new vr5(ns5Var, ((Duration) obj).toMillis(), null);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof Iterable)) {
                yll.n(rr4.j(obj, "bug in method caller: not valid to create ConfigValue from: "), null);
                return null;
            }
            Iterator it = ((Iterable) obj).iterator();
            if (!it.hasNext()) {
                return ns5Var == ecwVar ? e : new acw(ns5Var, Collections.EMPTY_LIST);
            }
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                arrayList.add(b(it.next(), ns5Var, r1eVar));
            }
            return new acw(ns5Var, arrayList, s9t.b(arrayList));
        }
        Map map = (Map) obj;
        if (map.isEmpty()) {
            return ns5Var == ecwVar ? f : ccw.Z(ns5Var);
        }
        if (r1eVar == r1e.KEYS_ARE_KEYS) {
            HashMap map2 = new HashMap();
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    yll.n(rr4.j(key, "bug in method caller: not valid to create ConfigObject from map with non-String key: "), null);
                    return null;
                }
                map2.put((String) key, b(entry.getValue(), ns5Var, r1eVar));
            }
            return new ccw(ns5Var, map2);
        }
        HashMap map3 = new HashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            Object key2 = entry2.getKey();
            if (!(key2 instanceof String)) {
                yll.n("Map has a non-string as a key, expecting a path expression as a String", null);
                return null;
            }
            map3.put(urp.c((String) key2), entry2.getValue());
        }
        return zjr.b(ns5Var, map3, false);
    }

    public static ConfigException.NotResolved c(nqp nqpVar, ConfigException.NotResolved notResolved) {
        String strConcat = nqpVar.d().concat(" has not been resolved, you need to call Config#resolve(), see API docs for Config#resolve()");
        return strConcat.equals(notResolved.getMessage()) ? notResolved : new ConfigException.NotResolved(strConcat, notResolved);
    }

    public static void d(int i, String str) {
        while (i > 0) {
            System.err.print("  ");
            i--;
        }
        System.err.println(str);
    }

    public static void e(String str) {
        System.err.println(str);
    }

    public static boolean f() {
        try {
            return jr5.a;
        } catch (ExceptionInInitializerError e2) {
            throw rr5.b(e2);
        }
    }

    public static boolean g() {
        try {
            return jr5.b;
        } catch (ExceptionInInitializerError e2) {
            throw rr5.b(e2);
        }
    }
}
