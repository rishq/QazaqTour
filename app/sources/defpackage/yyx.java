package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yyx implements azx {
    public final List a;
    public final dzx b;
    public final boolean c;
    public final czx d;
    public final boolean e;

    public yyx(List list) {
        Object next;
        Object next2;
        list.getClass();
        this.a = list;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            czx czxVar = ((dzx) next).b;
            if (czxVar != czx.SUCCESS && czxVar != czx.IN_PROGRESS && czxVar != czx.RUNNING) {
                break;
            }
        }
        this.b = (dzx) next;
        List list2 = this.a;
        boolean z = false;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                czx czxVar2 = ((dzx) it2.next()).b;
                if (czxVar2 == czx.IN_PROGRESS || czxVar2 == czx.RUNNING) {
                    z = true;
                    break;
                }
            }
        }
        this.c = z;
        Iterator it3 = this.a.iterator();
        do {
            if (!it3.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it3.next();
        } while (((dzx) next2).a != i1y.LIST);
        dzx dzxVar = (dzx) next2;
        this.d = dzxVar != null ? dzxVar.b : null;
        List list3 = this.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            linkedHashSet.add(((dzx) it4.next()).a);
        }
        i1y.Companion.getClass();
        this.e = linkedHashSet.containsAll(i1y.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yyx) && Intrinsics.f(this.a, ((yyx) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return yjx.j("Ran(tasks=", ")", this.a);
    }
}
