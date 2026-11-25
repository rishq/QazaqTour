package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rcx {
    public static final Set a;

    static {
        f610.c.getClass();
        l610.c.getClass();
        v510.c.getClass();
        u610.c.getClass();
        a = w52.a0(new emv[]{j610.b, p610.b, z510.b, y610.b});
    }

    public static final boolean a(emv emvVar) {
        emvVar.getClass();
        return emvVar.isInline() && emvVar.equals(l9h.a);
    }

    public static final boolean b(emv emvVar) {
        emvVar.getClass();
        return emvVar.isInline() && a.contains(emvVar);
    }
}
