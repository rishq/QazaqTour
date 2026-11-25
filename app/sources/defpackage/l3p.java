package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l3p implements Iterable, efh {
    public static final l3p c;
    public final Map b;

    static {
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        c = new l3p(aaaVar);
    }

    public l3p(Map map) {
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l3p) {
            return Intrinsics.f(this.b, ((l3p) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Map map = this.b;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new Pair((String) entry.getKey(), (k3p) entry.getValue()));
        }
        return arrayList.iterator();
    }

    public final String toString() {
        return fbu.m(new StringBuilder("Parameters(entries="), this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
