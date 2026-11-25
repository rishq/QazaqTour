package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t210 implements Iterable, efh {
    public static final z930 c = new z930((byte) 22);
    public static final t210 d = new t210(y9a.b);
    public final i52 b;

    public t210(List list) {
        this.b = q9a.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ch1 ch1Var = (ch1) it.next();
            ch1Var.getClass();
            String strT = ch1.b().t();
            strT.getClass();
            int iK = c.k(strT);
            int iD = this.b.d();
            if (iD != 0) {
                if (iD == 1) {
                    i52 i52Var = this.b;
                    try {
                        i52Var.getClass();
                        j8o j8oVar = (j8o) i52Var;
                        if (j8oVar.k() == iK) {
                            this.b = new j8o(ch1Var, iK);
                        } else {
                            l52 l52Var = new l52();
                            l52Var.f(j8oVar.k(), j8oVar.l());
                            this.b = l52Var;
                        }
                    } catch (ClassCastException e) {
                        i1f.n(d(i52Var, 1, "OneElementArrayMap"), e);
                        throw null;
                    }
                }
                this.b.f(iK, ch1Var);
            } else {
                i52 i52Var2 = this.b;
                if (!(i52Var2 instanceof q9a)) {
                    k530.f(d(i52Var2, 0, "EmptyArrayMap"));
                    throw null;
                }
                this.b = new j8o(ch1Var, iK);
            }
        }
    }

    public static String d(i52 i52Var, int i, String str) {
        StringBuilder sb = new StringBuilder("Race condition happened, the size of ArrayMap is " + i + " but it isn't an `" + str + '`');
        sb.append('\n');
        StringBuilder sb2 = new StringBuilder("Type: ");
        sb2.append(i52Var.getClass());
        sb.append(sb2.toString());
        sb.append('\n');
        StringBuilder sb3 = new StringBuilder();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c.c;
        sb3.append("[\n");
        ArrayList arrayList = new ArrayList(jz4.q(10, i52Var));
        int i2 = 0;
        for (Object obj : i52Var) {
            int i3 = i2 + 1;
            Object obj2 = null;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            for (Object obj3 : concurrentHashMap.entrySet()) {
                if (((Number) ((Map.Entry) obj3).getValue()).intValue() == i2) {
                    obj2 = obj3;
                    break;
                }
            }
            sb3.append("  " + ((Map.Entry) obj2) + '[' + i2 + "]: " + obj);
            sb3.append('\n');
            arrayList.add(sb3);
            i2 = i3;
        }
        sb3.append("]");
        sb3.append('\n');
        sb.append("Content: ".concat(sb3.toString()));
        sb.append('\n');
        return sb.toString();
    }

    public final boolean isEmpty() {
        return this.b.d() == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.b.iterator();
    }
}
