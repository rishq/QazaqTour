package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g70 implements Comparable {
    public static final List b = iz4.j(ggz.DOGS, ggz.DOGS_LEASH, ggz.KIDS, ggz.ADA, ggz.PAVED, ggz.PARTIALLY_PAVED, ggz.STROLLERS);

    public String a() {
        return "";
    }

    public String b() {
        return "";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        g70 g70Var = (g70) obj;
        g70Var.getClass();
        return a().compareTo(g70Var.a());
    }
}
