package defpackage;

import java.lang.annotation.Annotation;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class uww {
    public static final LinkedHashSet a;
    public static final jn4 b;

    static {
        List<evd> listJ = iz4.j(bbh.a, bbh.h, bbh.i, bbh.c, bbh.d, bbh.f);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (evd evdVar : listJ) {
            evdVar.getClass();
            linkedHashSet.add(new jn4(evdVar.b(), evdVar.a.g()));
        }
        a = linkedHashSet;
        evd evdVar2 = bbh.g;
        evdVar2.getClass();
        b = new jn4(evdVar2.b(), evdVar2.a.g());
    }

    public static LinkedHashSet a() {
        return a;
    }

    public static boolean b(jos josVar) {
        zks zksVar = new zks();
        Class cls = josVar.a;
        cls.getClass();
        Annotation[] declaredAnnotations = cls.getDeclaredAnnotations();
        declaredAnnotations.getClass();
        for (Annotation annotation : declaredAnnotations) {
            annotation.getClass();
            if (zms.a(vbh.E(vbh.A(annotation))).equals(abh.b)) {
                zksVar.b = true;
            }
        }
        return zksVar.b;
    }
}
