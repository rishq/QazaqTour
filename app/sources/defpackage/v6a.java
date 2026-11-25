package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v6a {
    public static final Set a = luv.b("exception.stacktrace");

    public static final String a(String str, List list) {
        list.getClass();
        Iterator it = list.iterator();
        boolean z = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (Intrinsics.f(((ka2) next).a, str)) {
                if (!z) {
                    z = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        ka2 ka2Var = (ka2) obj;
        if (ka2Var != null) {
            return ka2Var.b;
        }
        return null;
    }

    public static final boolean b(String str, List list) {
        list.getClass();
        List list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (Intrinsics.f(((ka2) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }
}
