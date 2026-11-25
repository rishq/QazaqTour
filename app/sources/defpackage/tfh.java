package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tfh extends cfh {
    public static final /* synthetic */ int e = 0;
    public final Class c;
    public final xvh d;

    public tfh(Class cls) {
        cls.getClass();
        this.c = cls;
        this.d = myh.a(f2i.PUBLICATION, new qfh(this, (byte) 0));
    }

    @Override // defpackage.cfh
    public final Collection O() {
        return y9a.b;
    }

    @Override // defpackage.cfh
    public final Collection P() {
        return y9a.b;
    }

    @Override // defpackage.cfh
    public final Collection Q(ckl cklVar) {
        return ((sfh) this.d.getValue()).d().b(cklVar, y3n.FROM_REFLECTION);
    }

    @Override // defpackage.cfh
    public final ekr R(int i) {
        kuk kukVarD = ((sfh) this.d.getValue()).d();
        y79 y79Var = kukVarD instanceof y79 ? (y79) kukVarD : null;
        if (y79Var != null) {
            iu iuVar = y79Var.b;
            bmr bmrVar = y79Var.h;
            uhe uheVar = ndh.l;
            uheVar.getClass();
            emr emrVar = (emr) z7j.L(bmrVar, uheVar, i);
            if (emrVar != null) {
                f4j f4jVar = new f4j(this);
                dkl dklVar = (dkl) iuVar.b;
                vmr vmrVar = bmrVar.h;
                vmrVar.getClass();
                return (ekr) xa20.g(this.c, f4jVar, emrVar, dklVar, new p410(vmrVar), (mb3) iuVar.f, d1.g);
            }
        }
        return null;
    }

    @Override // defpackage.cfh
    public final lkh S(int i) {
        kkh kkhVar = (kkh) CollectionsKt.z0(((sfh) this.d.getValue()).a());
        if (kkhVar != null) {
            return (lkh) CollectionsKt.W(i, iym.C(kkhVar));
        }
        return null;
    }

    @Override // defpackage.cfh
    public final Class T() {
        Class clsC = ((sfh) this.d.getValue()).c();
        return clsC == null ? this.c : clsC;
    }

    @Override // defpackage.cfh
    public final Collection U(ckl cklVar) {
        return ((sfh) this.d.getValue()).d().d(cklVar, y3n.FROM_REFLECTION);
    }

    public final ArrayList Y() {
        List listA = ((sfh) this.d.getValue()).a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            oz4.w(arrayList, ((kkh) it.next()).c());
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tfh) {
            return Intrinsics.f(this.c, ((tfh) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.ym4
    public final Class s() {
        return this.c;
    }

    public final String toString() {
        return "file class " + zms.a(this.c).a();
    }
}
