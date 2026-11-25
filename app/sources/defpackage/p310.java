package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class p310 {
    public static Collection a(Object obj) {
        if ((obj instanceof efh) && !(obj instanceof ffh)) {
            h(obj, "kotlin.collections.MutableCollection");
            throw null;
        }
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            Intrinsics.i(e, p310.class.getName());
            throw e;
        }
    }

    public static List b(List list) {
        if ((list instanceof efh) && !(list instanceof gfh)) {
            h(list, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return list;
        } catch (ClassCastException e) {
            Intrinsics.i(e, p310.class.getName());
            throw e;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof efh) && !(obj instanceof ifh)) {
            h(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            Intrinsics.i(e, p310.class.getName());
            throw e;
        }
    }

    public static Set d(Object obj) {
        if ((obj instanceof efh) && !(obj instanceof pfh)) {
            h(obj, "kotlin.collections.MutableSet");
            throw null;
        }
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            Intrinsics.i(e, p310.class.getName());
            throw e;
        }
    }

    public static Object e(int i, Object obj) {
        if (obj == null || f(i, obj)) {
            return obj;
        }
        h(obj, "kotlin.jvm.functions.Function" + i);
        throw null;
    }

    public static boolean f(int i, Object obj) {
        int arity;
        if (obj instanceof b4e) {
            if (obj instanceof j4e) {
                arity = ((j4e) obj).getArity();
            } else if (obj instanceof Function0) {
                arity = 0;
            } else if (obj instanceof Function1) {
                arity = 1;
            } else if (obj instanceof Function2) {
                arity = 2;
            } else if (obj instanceof y3e) {
                arity = 3;
            } else if (obj instanceof a4e) {
                arity = 4;
            } else if (obj instanceof c4e) {
                arity = 5;
            } else if (obj instanceof d4e) {
                arity = 6;
            } else if (obj instanceof e4e) {
                arity = 7;
            } else if (obj instanceof f4e) {
                arity = 8;
            } else if (obj instanceof g4e) {
                arity = 9;
            } else if (obj instanceof j3e) {
                arity = 10;
            } else if (obj instanceof k3e) {
                arity = 11;
            } else if (obj instanceof l3e) {
                arity = 12;
            } else if (obj instanceof m3e) {
                arity = 13;
            } else if (obj instanceof n3e) {
                arity = 14;
            } else if (obj instanceof o3e) {
                arity = 15;
            } else if (obj instanceof p3e) {
                arity = 16;
            } else if (obj instanceof q3e) {
                arity = 17;
            } else if (obj instanceof r3e) {
                arity = 18;
            } else if (obj instanceof s3e) {
                arity = 19;
            } else if (obj instanceof u3e) {
                arity = 20;
            } else if (obj instanceof v3e) {
                arity = 21;
            } else {
                arity = obj instanceof w3e ? 22 : -1;
            }
            if (arity == i) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Object obj) {
        if (obj instanceof Set) {
            return !(obj instanceof efh) || (obj instanceof pfh);
        }
        return false;
    }

    public static void h(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(d6e.B(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        Intrinsics.i(classCastException, p310.class.getName());
        throw classCastException;
    }
}
