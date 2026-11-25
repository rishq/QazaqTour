package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cl30 {
    public static final vk30 j = new vk30();
    public final String a;
    public final Function0 b;
    public final Function1 c;
    public final Function0 d;
    public final dl30 e;
    public final int f;
    public final int g;
    public final List h;
    public volatile boolean i;

    public cl30(String str, Function0 function0, Function1 function1) {
        lg30 lg30Var = new lg30(0, j, vk30.class, "configuredThresholdMs", "configuredThresholdMs()D", 0, (byte) 2);
        dl30 dl30Var = new dl30();
        this.a = str;
        this.b = function0;
        this.c = function1;
        this.d = lg30Var;
        this.e = dl30Var;
        this.f = 10;
        this.g = 6;
        this.h = Collections.synchronizedList(new ArrayList());
    }

    public final String a() {
        List<wk30> listM0;
        List list = this.h;
        list.getClass();
        synchronized (list) {
            List list2 = this.h;
            list2.getClass();
            listM0 = CollectionsKt.M0(list2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append((String) this.b.invoke());
        sb.append(" format=");
        sb.append(this.a);
        sb.append(" thresholdMs=");
        sb.append(((Number) this.d.invoke()).doubleValue());
        sb.append(" tripped=");
        sb.append(this.i);
        sb.append("\n[##ms (captured element count)]:\n");
        for (wk30 wk30Var : listM0) {
            wk30Var.getClass();
            String str = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(wk30Var.a)}, 1));
            int i = wk30Var.b;
            sb.append(rr4.r(u.s(i, "[", str, "ms (", ") "), wk30Var.c, ",", wk30Var.d, "]"));
        }
        return sb.toString();
    }

    public final void b() {
        if (this.h.isEmpty()) {
            return;
        }
        String strA = a();
        String strB = dl30.b();
        dl30 dl30Var = this.e;
        String str = "Main thread duration logging";
        String str2 = "logDurations()";
        dl30.h(dl30Var, "Main thread duration logging", strA, "logDurations()", strB, 10);
        if (dl30.e()) {
            return;
        }
        pi9 pi9Var = pi9.a;
        ln1.f0(al6.J(yn8.b), null, null, new vit(dl30Var, null, strA, str2, strB, str, "info", null, (byte) 1), 3);
    }

    public final void c(long j2, String str, String str2, int i) {
        str2.getClass();
        this.h.add(new wk30(j2 / 1000000.0d, i, str, str2));
        if (this.i) {
            return;
        }
        List list = this.h;
        list.getClass();
        synchronized (list) {
            if (this.h.size() < this.f) {
                return;
            }
            List list2 = this.h;
            list2.getClass();
            List listG0 = CollectionsKt.G0(this.f, list2);
            double dDoubleValue = ((Number) this.d.invoke()).doubleValue();
            int i2 = 0;
            if (!(listG0 instanceof Collection) || !listG0.isEmpty()) {
                Iterator it = listG0.iterator();
                while (it.hasNext()) {
                    if (((wk30) it.next()).a > dDoubleValue && (i2 = i2 + 1) < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
            if (i2 >= this.g) {
                this.i = true;
                this.c.invoke(a());
            }
        }
    }
}
