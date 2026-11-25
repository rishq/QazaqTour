package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fyh extends q3 {
    public final opv m;
    public final zns n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fyh(opv opvVar, zns znsVar, int i, eh8 eh8Var) {
        super(i, new hxh(opvVar, znsVar, false), eh8Var, (fcj) ((b00) opvVar.b).a, ckl.e(znsVar.a.getName()), sc20.INVARIANT, false);
        opvVar.getClass();
        this.m = opvVar;
        this.n = znsVar;
    }

    @Override // defpackage.k6
    public final List r0(List list) {
        fyh fyhVar;
        list.getClass();
        opv opvVar = this.m;
        Object obj = opvVar.b;
        List<vmh> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (vmh vmhVar : list2) {
            hbw hbwVar = hbw.d;
            vmhVar.getClass();
            if (t410.c(vmhVar, hbwVar, null)) {
                fyhVar = this;
            } else {
                fyhVar = this;
                kbw kbwVar = new kbw(fyhVar, false, opvVar, rg1.TYPE_PARAMETER_BOUNDS, false);
                vmh vmhVarG = ug5.j(vmhVar.g0(), kbwVar.A(vmhVar, y9a.b, null, false), 0, kbwVar.b0()).g();
                if (vmhVarG != null) {
                    vmhVar = vmhVarG;
                }
            }
            arrayList.add(vmhVar);
            this = fyhVar;
        }
        return arrayList;
    }

    @Override // defpackage.k6
    public final List s0() {
        Type[] bounds = this.n.a.getBounds();
        bounds.getClass();
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new nns(type));
        }
        nns nnsVar = (nns) CollectionsKt.z0(arrayList);
        Collection collection = arrayList;
        if (Intrinsics.f(nnsVar != null ? nnsVar.a : null, Object.class)) {
            collection = y9a.b;
        }
        Collection collection2 = collection;
        boolean zIsEmpty = collection2.isEmpty();
        opv opvVar = this.m;
        if (zIsEmpty) {
            return a.c(isg.A(((aal) ((b00) opvVar.b).h).f.e(), ((aal) ((b00) opvVar.b).h).f.p()));
        }
        Collection collection3 = collection2;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, collection3));
        Iterator it = collection3.iterator();
        while (it.hasNext()) {
            arrayList2.add(((rt60) opvVar.e).N((nns) it.next(), oie.I(q410.COMMON, false, this, 3)));
        }
        return arrayList2;
    }
}
