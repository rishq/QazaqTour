package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x0i {
    public final e1i a;
    public final Function2 b;
    public final k49 c;

    public x0i(e1i e1iVar, Function2 function2) {
        function2.getClass();
        this.a = e1iVar;
        this.b = function2;
        this.c = pqw.b(new ca6(this, (byte) 26));
    }

    public final boolean a() {
        e1i e1iVar = this.a;
        t0i t0iVar = (t0i) CollectionsKt.f0(e1iVar.h().k);
        if (t0iVar == null) {
            return false;
        }
        if (t0iVar.a >= e1iVar.h().n - 1) {
            int i = t0iVar.o + t0iVar.p;
            s0i s0iVarH = e1iVar.h();
            if (i <= s0iVarH.m - s0iVarH.p) {
                return false;
            }
        }
        return true;
    }

    public final boolean b() {
        t0i t0iVar = (t0i) CollectionsKt.firstOrNull(this.a.h().k);
        if (t0iVar != null) {
            return t0iVar.a > 0 || t0iVar.o < 0;
        }
        return false;
    }

    public final int c(int i) {
        Object objInvoke;
        int iB;
        int iIntValue;
        xo00 xo00VarO = zlv.o(CollectionsKt.J(this.a.h().k), w0i.b);
        Iterator it = xo00VarO.a.iterator();
        do {
            if (!it.hasNext()) {
                objInvoke = null;
                break;
            }
            objInvoke = xo00VarO.b.invoke(it.next());
        } while (((y0i) objInvoke).a.a != i);
        y0i y0iVar = (y0i) objInvoke;
        Function2 function2 = this.b;
        if (y0iVar != null) {
            iB = y0iVar.a.o;
            iIntValue = ((Number) function2.invoke(this, y0iVar)).intValue();
        } else {
            y0i y0iVarE = e();
            if (y0iVarE == null) {
                return 0;
            }
            t0i t0iVar = y0iVarE.a;
            iB = gmk.b(d() * (i - t0iVar.a)) + t0iVar.o;
            iIntValue = ((Number) function2.invoke(this, y0iVarE)).intValue();
        }
        return iB - iIntValue;
    }

    public final float d() {
        Object next;
        e1i e1iVar = this.a;
        s0i s0iVarH = e1iVar.h();
        if (s0iVarH.k.isEmpty()) {
            return -1.0f;
        }
        List list = s0iVarH.k;
        List list2 = list;
        Iterator it = list2.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i = ((t0i) next).o;
                do {
                    Object next3 = it.next();
                    int i2 = ((t0i) next3).o;
                    if (i > i2) {
                        next = next3;
                        i = i2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        t0i t0iVar = (t0i) next;
        if (t0iVar == null) {
            return -1.0f;
        }
        Iterator it2 = list2.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                t0i t0iVar2 = (t0i) next2;
                int i3 = t0iVar2.o + t0iVar2.p;
                do {
                    Object next4 = it2.next();
                    t0i t0iVar3 = (t0i) next4;
                    int i4 = t0iVar3.o + t0iVar3.p;
                    if (i3 < i4) {
                        next2 = next4;
                        i3 = i4;
                    }
                } while (it2.hasNext());
            }
        }
        t0i t0iVar4 = (t0i) next2;
        if (t0iVar4 == null) {
            return -1.0f;
        }
        int iMax = Math.max(t0iVar.o + t0iVar.p, t0iVar4.o + t0iVar4.p) - Math.min(t0iVar.o, t0iVar4.o);
        if (iMax == 0) {
            return -1.0f;
        }
        s0i s0iVarH2 = e1iVar.h();
        int i5 = 0;
        if (s0iVarH2.k.size() >= 2) {
            List list3 = s0iVarH2.k;
            t0i t0iVar5 = (t0i) list3.get(0);
            i5 = ((t0i) list3.get(1)).o - (t0iVar5.p + t0iVar5.o);
        }
        return (iMax + i5) / list.size();
    }

    public final y0i e() {
        return (y0i) this.c.getValue();
    }
}
