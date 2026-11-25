package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yf5 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final sg5 f;
    public final Set g;

    /* JADX WARN: Multi-variable type inference failed */
    public yf5(String str, Set set, Set set2, int i, int i2, sg5 sg5Var, Set set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = sg5Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    public static xf5 a(ftr ftrVar) {
        return new xf5(ftrVar, new ftr[0]);
    }

    public static xf5 b(Class cls) {
        return new xf5(cls, new Class[0]);
    }

    public static yf5 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(ftr.a(cls));
        for (Class cls2 : clsArr) {
            eo1.n(cls2, "Null interface");
            hashSet.add(ftr.a(cls2));
        }
        return new yf5(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new wf5(obj, (byte) 1), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
