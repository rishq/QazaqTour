package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class zlv extends wlv {
    public static int f(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                iz4.o();
                throw null;
            }
        }
        return i;
    }

    public static Sequence g(Sequence sequence, int i) {
        sequence.getClass();
        if (i < 0) {
            wg3.l(d6e.h(i, "Requested element count ", " is less than zero."));
            return null;
        }
        if (i == 0) {
            return sequence;
        }
        return sequence instanceof du9 ? ((du9) sequence).a(i) : new xt9(sequence, i, (byte) 0);
    }

    public static p1d h(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new p1d(sequence, true, function1);
    }

    public static p1d i(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new p1d(sequence, false, function1);
    }

    public static Object j(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    public static s6d k(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new s6d(sequence, function1, ylv.b);
    }

    public static s6d l(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new s6d(sequence, function1, xlv.b);
    }

    public static String m(Sequence sequence, String str) {
        sequence.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i = 0;
        for (Object obj : sequence) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) str);
            }
            mdx.a(sb, obj, null);
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public static Object n(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            wg3.r("Sequence is empty.");
            return null;
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    public static xo00 o(Sequence sequence, Function1 function1) {
        sequence.getClass();
        function1.getClass();
        return new xo00(sequence, function1);
    }

    public static p1d p(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new p1d(new xo00(sequence, function1), false, new ftu((byte) 14));
    }

    public static qay q(Sequence sequence, Function1 function1) {
        sequence.getClass();
        return new qay(sequence, function1);
    }

    public static List r(Sequence sequence) {
        sequence.getClass();
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return y9a.b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return a.c(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static Set s(Sequence sequence) {
        Iterator it = sequence.iterator();
        if (!it.hasNext()) {
            return jaa.b;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return luv.b(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }
}
