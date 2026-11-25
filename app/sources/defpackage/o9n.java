package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class o9n {
    public static final o9n COMPLETE;
    public static final /* synthetic */ o9n[] b;

    static {
        o9n o9nVar = new o9n("COMPLETE", 0);
        COMPLETE = o9nVar;
        b = new o9n[]{o9nVar};
    }

    public static <T> boolean accept(Object obj, xhx xhxVar) {
        if (obj == COMPLETE) {
            xhxVar.a();
            return true;
        }
        if (obj instanceof m9n) {
            xhxVar.onError(((m9n) obj).b);
            return true;
        }
        xhxVar.g(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, xhx xhxVar) {
        if (obj == COMPLETE) {
            xhxVar.a();
            return true;
        }
        if (obj instanceof m9n) {
            xhxVar.onError(((m9n) obj).b);
            return true;
        }
        if (obj instanceof n9n) {
            xhxVar.e(((n9n) obj).b);
            return false;
        }
        xhxVar.g(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(cj9 cj9Var) {
        return new l9n(cj9Var);
    }

    public static Object error(Throwable th) {
        return new m9n(th);
    }

    public static cj9 getDisposable(Object obj) {
        return ((l9n) obj).b;
    }

    public static Throwable getError(Object obj) {
        return ((m9n) obj).b;
    }

    public static bix getSubscription(Object obj) {
        return ((n9n) obj).b;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof l9n;
    }

    public static boolean isError(Object obj) {
        return obj instanceof m9n;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof n9n;
    }

    public static Object subscription(bix bixVar) {
        return new n9n(bixVar);
    }

    public static o9n valueOf(String str) {
        return (o9n) Enum.valueOf(o9n.class, str);
    }

    public static o9n[] values() {
        return (o9n[]) b.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, mzn mznVar) {
        if (obj == COMPLETE) {
            mznVar.a();
            return true;
        }
        if (obj instanceof m9n) {
            mznVar.onError(((m9n) obj).b);
            return true;
        }
        mznVar.g(obj);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static <T> boolean acceptFull(Object obj, mzn mznVar) {
        if (obj == COMPLETE) {
            mznVar.a();
            return true;
        }
        if (obj instanceof m9n) {
            mznVar.onError(((m9n) obj).b);
            return true;
        }
        if (obj instanceof l9n) {
            mznVar.c(((l9n) obj).b);
            return false;
        }
        mznVar.g(obj);
        return false;
    }
}
