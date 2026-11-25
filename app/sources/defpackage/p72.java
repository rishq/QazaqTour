package defpackage;

import coil.memory.MemoryCache$Key;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p72 {
    public final Object a;
    public final mr5 b;
    public final u1s c;

    public p72(Object obj, mr5 mr5Var, u1s u1sVar) {
        this.a = obj;
        this.b = mr5Var;
        this.c = u1sVar;
    }

    public final u1s a() {
        return this.c;
    }

    public final Object b() {
        return this.a;
    }

    public final mr5 c() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public final boolean equals(Object obj) {
        boolean zF;
        if (this != obj) {
            if (obj instanceof p72) {
                p72 p72Var = (p72) obj;
                Object obj2 = p72Var.a;
                this.b.getClass();
                Object obj3 = this.a;
                if (obj3 == obj2) {
                    zF = true;
                } else if ((obj3 instanceof rcg) && (obj2 instanceof rcg)) {
                    rcg rcgVar = (rcg) obj3;
                    rcg rcgVar2 = (rcg) obj2;
                    if (Intrinsics.f(rcgVar.a, rcgVar2.a) && rcgVar.b.equals(rcgVar2.b) && Intrinsics.f(rcgVar.e, rcgVar2.e) && Intrinsics.f(rcgVar.f, rcgVar2.f) && rcgVar.g == rcgVar2.g && Intrinsics.f(rcgVar.i, rcgVar2.i) && Intrinsics.f(rcgVar.k, rcgVar2.k) && rcgVar.m == rcgVar2.m && rcgVar.n == rcgVar2.n && rcgVar.o == rcgVar2.o && rcgVar.p == rcgVar2.p && rcgVar.q == rcgVar2.q && rcgVar.w.equals(rcgVar2.w) && rcgVar.x == rcgVar2.x && rcgVar.h == rcgVar2.h && rcgVar.y.equals(rcgVar2.y)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                } else {
                    zF = Intrinsics.f(obj3, obj2);
                }
                if (!zF || !Intrinsics.f(this.c, p72Var.c)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        this.b.getClass();
        Object obj = this.a;
        int iHashCode = 0;
        if (obj instanceof rcg) {
            rcg rcgVar = (rcg) obj;
            int iHashCode2 = (rcgVar.b.hashCode() + (rcgVar.a.hashCode() * 31)) * 961;
            MemoryCache$Key memoryCache$Key = rcgVar.e;
            int iHashCode3 = (iHashCode2 + (memoryCache$Key != null ? memoryCache$Key.hashCode() : 0)) * 31;
            String str = rcgVar.f;
            iHashCode = rcgVar.y.b.hashCode() + ((rcgVar.h.hashCode() + ((rcgVar.x.hashCode() + ((rcgVar.w.hashCode() + ((rcgVar.q.hashCode() + ((rcgVar.p.hashCode() + ((rcgVar.o.hashCode() + jg3.b(jg3.b(jg3.b(jg3.b((fbu.b((rcgVar.g.hashCode() + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31)) * 961, 31, rcgVar.i) + Arrays.hashCode(rcgVar.k.b)) * 31, 31, true), 31, rcgVar.m), 31, rcgVar.n), 31, true)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        } else if (obj != null) {
            iHashCode = obj.hashCode();
        }
        return this.c.hashCode() + (iHashCode * 31);
    }
}
