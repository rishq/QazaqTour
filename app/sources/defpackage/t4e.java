package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class t4e extends gcw {
    public t4e(eh8 eh8Var, t4e t4eVar, ew3 ew3Var, boolean z) {
        super(eh8Var, t4eVar, ofj.d, uao.g, ew3Var, ysw.P0);
        this.o = true;
        this.w = z;
        this.x = false;
    }

    @Override // defpackage.s4e, defpackage.xtk
    public final boolean isExternal() {
        return false;
    }

    @Override // defpackage.s4e, defpackage.q4e
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.gcw, defpackage.s4e
    public final s4e s0(zg1 zg1Var, ew3 ew3Var, eh8 eh8Var, q4e q4eVar, ckl cklVar, ysw yswVar) {
        eh8Var.getClass();
        ew3Var.getClass();
        zg1Var.getClass();
        return new t4e(eh8Var, (t4e) q4eVar, ew3Var, this.w);
    }

    @Override // defpackage.s4e
    public final s4e t0(r4e r4eVar) {
        ckl cklVar;
        t4e t4eVar = (t4e) super.t0(r4eVar);
        if (t4eVar == null) {
            return null;
        }
        List listX = t4eVar.x();
        listX.getClass();
        List list = listX;
        if ((list instanceof Collection) && list.isEmpty()) {
            return t4eVar;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            vmh type = ((lc20) it.next()).getType();
            type.getClass();
            if (d0f.Q(type) != null) {
                List listX2 = t4eVar.x();
                listX2.getClass();
                List list2 = listX2;
                ArrayList arrayList = new ArrayList(jz4.q(10, list2));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    vmh type2 = ((lc20) it2.next()).getType();
                    type2.getClass();
                    arrayList.add(d0f.Q(type2));
                }
                int size = t4eVar.x().size() - arrayList.size();
                boolean z = true;
                if (size == 0) {
                    List listX3 = t4eVar.x();
                    listX3.getClass();
                    ArrayList<Pair> arrayListU0 = CollectionsKt.U0(arrayList, listX3);
                    if (arrayListU0.isEmpty()) {
                        return t4eVar;
                    }
                    for (Pair pair : arrayListU0) {
                        if (!Intrinsics.f((ckl) pair.b, ((lc20) pair.c).getName())) {
                        }
                    }
                    return t4eVar;
                }
                List listX4 = t4eVar.x();
                listX4.getClass();
                List<lc20> list3 = listX4;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                for (lc20 lc20Var : list3) {
                    ckl name = lc20Var.getName();
                    name.getClass();
                    int i = lc20Var.h;
                    int i2 = i - size;
                    if (i2 >= 0 && (cklVar = (ckl) arrayList.get(i2)) != null) {
                        name = cklVar;
                    }
                    arrayList2.add(lc20Var.r0(t4eVar, name, i));
                }
                r4e r4eVarW0 = t4eVar.w0(m410.b);
                if (arrayList.isEmpty()) {
                    z = false;
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        if (((ckl) it3.next()) == null) {
                        }
                    }
                    z = false;
                }
                r4eVarW0.w = Boolean.valueOf(z);
                r4eVarW0.h = arrayList2;
                r4eVarW0.f = t4eVar.a();
                s4e s4eVarT0 = super.t0(r4eVarW0);
                s4eVarT0.getClass();
                return s4eVarT0;
            }
        }
        return t4eVar;
    }

    @Override // defpackage.s4e, defpackage.q4e
    public final boolean u() {
        return false;
    }
}
