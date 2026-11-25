package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface vr7 {
    public static final tr7 a = tr7.a;

    static sr7 c(vr7 vr7Var, List list) {
        b1u b1uVarB = vr7Var.b();
        ur7 type = vr7Var.getType();
        vr7Var.getClass();
        b1uVarB.getClass();
        list.getClass();
        type.getClass();
        a.getClass();
        return tr7.a(b1uVarB, list, type);
    }

    cuq a();

    b1u b();

    default ArrayList d() {
        return x2j.k0(a().a);
    }

    ur7 getType();
}
