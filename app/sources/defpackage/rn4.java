package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rn4 {
    public final String a;
    public List b = y9a.b;
    public final ArrayList c = new ArrayList();
    public final HashSet d = new HashSet();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public rn4(String str) {
        this.a = str;
    }

    public static void a(rn4 rn4Var, String str, emv emvVar) {
        y9a y9aVar = y9a.b;
        rn4Var.getClass();
        str.getClass();
        emvVar.getClass();
        y9aVar.getClass();
        if (!rn4Var.d.add(str)) {
            StringBuilder sbU = u.u("Element with name '", str, "' is already registered in ");
            sbU.append(rn4Var.a);
            throw new IllegalArgumentException(sbU.toString().toString());
        }
        rn4Var.c.add(str);
        rn4Var.e.add(emvVar);
        rn4Var.f.add(y9aVar);
        rn4Var.g.add(false);
    }
}
