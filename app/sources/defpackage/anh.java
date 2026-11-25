package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class anh extends yg8 {
    public static final anh d = new anh();

    public static vcw k0(vcw vcwVar) {
        vmh vmhVarB;
        y210 y210VarC0 = vcwVar.c0();
        iyg iygVar = null;
        od10VarG0 = null;
        od10 od10VarG0 = null;
        if (y210VarC0 instanceof z84) {
            z84 z84Var = (z84) y210VarC0;
            c410 c410VarN = z84Var.n();
            if (c410VarN.a() != sc20.IN_VARIANCE) {
                c410VarN = null;
            }
            if (c410VarN != null && (vmhVarB = c410VarN.b()) != null) {
                od10VarG0 = vmhVarB.g0();
            }
            od10 od10Var = od10VarG0;
            if (z84Var.a() == null) {
                c410 c410VarN2 = z84Var.n();
                Collection collectionC = z84Var.c();
                ArrayList arrayList = new ArrayList(jz4.q(10, collectionC));
                Iterator it = collectionC.iterator();
                while (it.hasNext()) {
                    arrayList.add(((vmh) it.next()).g0());
                }
                z84Var.b(new s0n(c410VarN2, arrayList));
            }
            q84 q84Var = q84.FOR_SUBTYPING;
            s0n s0nVarA = z84Var.a();
            s0nVarA.getClass();
            return new r0n(q84Var, s0nVarA, od10Var, vcwVar.a0(), vcwVar.d0(), 32);
        }
        if (!(y210VarC0 instanceof iyg) || !vcwVar.d0()) {
            return vcwVar;
        }
        iyg iygVar2 = (iyg) y210VarC0;
        LinkedHashSet linkedHashSet = iygVar2.c;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, linkedHashSet));
        Iterator it2 = linkedHashSet.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            arrayList2.add(z7j.Q((vmh) it2.next()));
            z = true;
        }
        if (z) {
            vmh vmhVar = iygVar2.b;
            od10 od10VarQ = vmhVar != null ? z7j.Q(vmhVar) : null;
            arrayList2.isEmpty();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
            linkedHashSet2.hashCode();
            iyg iygVar3 = new iyg(linkedHashSet2);
            iygVar3.b = od10VarQ;
            iygVar = iygVar3;
        }
        if (iygVar != null) {
            iygVar2 = iygVar;
        }
        return iygVar2.a();
    }

    @Override // defpackage.yg8
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final od10 T(zmh zmhVar) {
        od10 od10VarA;
        zmhVar.getClass();
        if (!(zmhVar instanceof vmh)) {
            k530.l("Failed requirement.");
            return null;
        }
        od10 od10VarG0 = ((vmh) zmhVar).g0();
        if (od10VarG0 instanceof vcw) {
            od10VarA = k0((vcw) od10VarG0);
        } else {
            if (!(od10VarG0 instanceof zad)) {
                k530.a();
                return null;
            }
            zad zadVar = (zad) od10VarG0;
            vcw vcwVar = zadVar.d;
            vcw vcwVar2 = zadVar.c;
            vcw vcwVarK0 = k0(vcwVar2);
            vcw vcwVarK1 = k0(vcwVar);
            od10VarA = (vcwVarK0 == vcwVar2 && vcwVarK1 == vcwVar) ? od10VarG0 : isg.A(vcwVarK0, vcwVarK1);
        }
        return c8j.U(od10VarA, od10VarG0, new xef(this));
    }
}
