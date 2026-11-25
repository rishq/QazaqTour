package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class cd5 {
    public static final ad5 a = new ad5();
    public static final bd5 b = new bd5(-1);
    public static final bd5 c = new bd5(1);

    public cd5 a(int i, int i2) {
        return ad5.f(Integer.compare(i, i2));
    }

    public cd5 b(Object obj, Object obj2, Comparator comparator) {
        return ad5.f(comparator.compare(obj, obj2));
    }

    public cd5 c(boolean z, boolean z2) {
        return ad5.f(Boolean.compare(z, z2));
    }

    public cd5 d(boolean z, boolean z2) {
        return ad5.f(Boolean.compare(z2, z));
    }

    public int e() {
        return 0;
    }
}
