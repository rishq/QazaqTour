package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ub2 implements vb2, la2 {
    public final int a;
    public final int b;
    public final Map c;
    public int d;

    public ub2(int i, LinkedHashMap linkedHashMap, int i2) {
        this((i2 & 1) != 0 ? 128 : i, Integer.MAX_VALUE, (i2 & 4) != 0 ? new ConcurrentHashMap() : linkedHashMap);
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        str.getClass();
        list.getClass();
        if (str.length() == 0) {
            return;
        }
        Map map = this.c;
        if (map.containsKey(str)) {
            map.put(str, list);
            Unit unit = Unit.a;
        } else if (map.size() >= this.a) {
            this.d++;
        } else {
            map.put(str, list);
            Unit unit2 = Unit.a;
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        str.getClass();
        list.getClass();
        d(str, new ga(this, str, list, (byte) 7));
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        str.getClass();
        list.getClass();
        if (str.length() == 0) {
            return;
        }
        Map map = this.c;
        if (map.containsKey(str)) {
            map.put(str, list);
            Unit unit = Unit.a;
        } else if (map.size() >= this.a) {
            this.d++;
        } else {
            map.put(str, list);
            Unit unit2 = Unit.a;
        }
    }

    public final void d(String str, Function0 function0) {
        if (str.length() == 0) {
            return;
        }
        Map map = this.c;
        if (map.containsKey(str)) {
            function0.invoke();
        } else if (map.size() >= this.a) {
            this.d++;
        } else {
            function0.invoke();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub2)) {
            return false;
        }
        Map map = ((ub2) obj).c;
        Map map2 = this.c;
        if (map2.size() != map.size()) {
            return false;
        }
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj2 = map.get(str);
            if (obj2 == null) {
                return false;
            }
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : Intrinsics.f(value, obj2))) {
                return false;
            }
        }
        return true;
    }

    public final kh1 f(kh1 kh1Var) {
        boolean z = kh1Var instanceof jh1;
        int i = this.b;
        if (z) {
            return new jh1(sdx.J(i, ((jh1) kh1Var).a));
        }
        if (kh1Var instanceof fh1) {
            byte[] bArrCopyOf = ((fh1) kh1Var).a;
            if (bArrCopyOf.length > i) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i);
            }
            return new fh1(bArrCopyOf);
        }
        boolean z2 = false;
        if (kh1Var instanceof gh1) {
            gh1 gh1Var = (gh1) kh1Var;
            ArrayList<kh1> arrayList = gh1Var.a;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
            for (kh1 kh1Var2 : arrayList) {
                kh1 kh1VarF = f(kh1Var2);
                if (kh1VarF != kh1Var2) {
                    z2 = true;
                }
                arrayList2.add(kh1VarF);
            }
            return z2 ? new gh1(arrayList2) : gh1Var;
        }
        if (!(kh1Var instanceof hh1)) {
            if (Intrinsics.f(kh1Var, ih1.a)) {
                return kh1Var;
            }
            k530.a();
            return null;
        }
        hh1 hh1Var = (hh1) kh1Var;
        LinkedHashMap linkedHashMap = hh1Var.a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            kh1 kh1VarF2 = f((kh1) entry.getValue());
            if (kh1VarF2 != entry.getValue()) {
                z2 = true;
            }
            linkedHashMap2.put(key, kh1VarF2);
        }
        return z2 ? new hh1(linkedHashMap2) : hh1Var;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        return sjk.m(this.c);
    }

    public final int hashCode() {
        int iHashCode = 0;
        for (Map.Entry entry : this.c.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            iHashCode += (value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode()) ^ str.hashCode();
        }
        return iHashCode;
    }

    @Override // defpackage.vb2
    public final void k(final double d, final String str) {
        str.getClass();
        d(str, new Function0() { // from class: sb2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.b.c.put(str, Double.valueOf(d));
                return Unit.a;
            }
        });
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        str.getClass();
        if (str.length() == 0) {
            return;
        }
        Map map = this.c;
        if (map.containsKey(str)) {
            map.put(str, arrayList);
            Unit unit = Unit.a;
        } else if (map.size() >= this.a) {
            this.d++;
        } else {
            map.put(str, arrayList);
            Unit unit2 = Unit.a;
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        str.getClass();
        d(str, new rb2((Object) this, (Object) str, z, (byte) 0));
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        str.getClass();
        str2.getClass();
        d(str, new ga(this, str, str2, (byte) 6));
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        str.getClass();
        d(str, new tb2(j, this, str));
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        str.getClass();
        d(str, new ga(this, str, bArr, (byte) 4));
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        str.getClass();
        d(str, new ga(this, str, kh1Var, (byte) 5));
    }

    public ub2(int i, int i2, Map map) {
        map.getClass();
        this.a = i;
        this.b = i2;
        this.c = map;
    }
}
