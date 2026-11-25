package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v140 {
    protected int zza;

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(Iterable iterable, ay40 ay40Var) {
        Charset charset = ly40.a;
        iterable.getClass();
        if (iterable instanceof k150) {
            List listH = ((k150) iterable).h();
            k150 k150Var = (k150) ay40Var;
            int size = ay40Var.size();
            for (Object obj : listH) {
                if (obj == null) {
                    String strH = d6e.h(k150Var.size() - size, "Element at index ", " is null.");
                    int size2 = k150Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            k530.j(strH);
                            return;
                        }
                        k150Var.remove(size2);
                    }
                } else if (obj instanceof re40) {
                    k150Var.f0((re40) obj);
                } else {
                    k150Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof lc50) {
            ay40Var.addAll(iterable);
            return;
        }
        if (ay40Var instanceof ArrayList) {
            ((ArrayList) ay40Var).ensureCapacity(iterable.size() + ay40Var.size());
        }
        int size3 = ay40Var.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String strH2 = d6e.h(ay40Var.size() - size3, "Element at index ", " is null.");
                int size4 = ay40Var.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        k530.j(strH2);
                        return;
                    }
                    ay40Var.remove(size4);
                }
            } else {
                ay40Var.add(obj2);
            }
        }
    }

    public abstract int a(le50 le50Var);
}
