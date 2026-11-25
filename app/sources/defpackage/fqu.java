package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fqu {
    public final hqu a;
    public kk1 b;

    public fqu(hqu hquVar) {
        this.a = hquVar;
    }

    public final void a() {
        if (!this.a.c()) {
            k530.f("Can not perform this action after onSaveInstanceState");
            return;
        }
        kk1 kk1Var = this.b;
        if (kk1Var == null) {
            kk1Var = new kk1(this);
        }
        this.b = kk1Var;
        try {
            v5i.class.getDeclaredConstructor(null);
            kk1 kk1Var2 = this.b;
            if (kk1Var2 != null) {
                ((LinkedHashSet) kk1Var2.c).add(v5i.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + v5i.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}
