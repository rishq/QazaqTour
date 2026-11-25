package defpackage;

import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xf5 {
    public String a = null;
    public final HashSet b;
    public final HashSet c;
    public byte d;
    public boolean e;
    public sg5 f;
    public final HashSet g;

    public xf5(Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ftr.a(cls));
        for (Class cls2 : clsArr) {
            eo1.n(cls2, "Null interface");
            this.b.add(ftr.a(cls2));
        }
    }

    public final void a(p39 p39Var) {
        if (this.b.contains(p39Var.a)) {
            k530.l("Components are not allowed to depend on interfaces they themselves provide.");
        } else {
            this.c.add(p39Var);
        }
    }

    public final yf5 b() {
        if (!(this.f != null)) {
            k530.f("Missing required property: factory.");
            return null;
        }
        return new yf5(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e ? 1 : 0, this.f, this.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(int i) {
        if (this.d == 0) {
            this.d = i;
        } else {
            k530.f("Instantiation type has already been set.");
        }
    }

    public xf5(ftr ftrVar, ftr... ftrVarArr) {
        HashSet hashSet = new HashSet();
        this.b = hashSet;
        this.c = new HashSet();
        this.d = (byte) 0;
        this.e = false;
        this.g = new HashSet();
        hashSet.add(ftrVar);
        for (ftr ftrVar2 : ftrVarArr) {
            eo1.n(ftrVar2, "Null interface");
        }
        Collections.addAll(this.b, ftrVarArr);
    }
}
