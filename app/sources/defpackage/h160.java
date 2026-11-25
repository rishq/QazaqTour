package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h160 {
    public static final f160 a = new f160();
    public static final g160 b = new g160(-1);
    public static final g160 c = new g160(1);

    public int a() {
        return 0;
    }

    public h160 b(int i, int i2) {
        return f160.f(Integer.compare(i, i2));
    }

    public h160 c(Object obj, Object obj2, Comparator comparator) {
        return f160.f(comparator.compare(obj, obj2));
    }

    public h160 d(boolean z, boolean z2) {
        return f160.f(Boolean.compare(z, z2));
    }

    public h160 e(boolean z, boolean z2) {
        return f160.f(Boolean.compare(z2, z));
    }
}
