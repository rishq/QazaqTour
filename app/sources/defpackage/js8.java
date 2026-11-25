package defpackage;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class js8 {
    public final String a;
    public final s0f b;

    public js8(Set set, s0f s0fVar) {
        this.a = b(set);
        this.b = s0fVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            vt2 vt2Var = (vt2) it.next();
            sb.append(vt2Var.a);
            sb.append('/');
            sb.append(vt2Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        s0f s0fVar = this.b;
        synchronized (((HashSet) s0fVar.c)) {
            setUnmodifiableSet = Collections.unmodifiableSet((HashSet) s0fVar.c);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sbT = d6e.t(str, ' ');
        synchronized (((HashSet) s0fVar.c)) {
            setUnmodifiableSet2 = Collections.unmodifiableSet((HashSet) s0fVar.c);
        }
        sbT.append(b(setUnmodifiableSet2));
        return sbT.toString();
    }
}
