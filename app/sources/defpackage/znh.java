package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class znh implements aoh {
    public final dpr b;
    public zor c;
    public final e6x d;
    public final e6x e;
    public final e6x f;
    public final g1s g;

    public znh(dpr dprVar) {
        dprVar.getClass();
        this.b = dprVar;
        e6x e6xVarO = al6.O(new ioh(isg.H(new joh[0]), isg.I(new String[0]), false));
        this.d = e6xVarO;
        this.e = e6xVarO;
        e6x e6xVarO2 = al6.O(coh.a);
        this.f = e6xVarO2;
        this.g = oo3.s(e6xVarO2);
    }

    @Override // defpackage.aoh
    public final void L1() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ioh.a((ioh) value, null, null, false, 3)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        ynh ynhVar;
        e6x e6xVar;
        Object value;
        ioh iohVar;
        tfg tfgVarC0;
        ArrayList arrayList;
        if (continuation instanceof ynh) {
            ynhVar = (ynh) continuation;
            int i = ynhVar.j;
            if ((i & Level.ALL_INT) != 0) {
                ynhVar.j = i - Level.ALL_INT;
            } else {
                ynhVar = new ynh(this, (yk6) continuation);
            }
        } else {
            ynhVar = new ynh(this, (yk6) continuation);
        }
        Object objB = ynhVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ynhVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            if (this.c != null) {
                return Unit.a;
            }
            ynhVar.j = 1;
            objB = this.b.b(ynhVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        pyi pyiVar = (pyi) objB;
        if (pyiVar instanceof oyi) {
            zor zorVar = (zor) ((oyi) pyiVar).a;
            this.c = zorVar;
            List<vor> list = zorVar.d;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
            for (vor vorVar : list) {
                vorVar.getClass();
                arrayList2.add(new joh(vorVar.a, vorVar.b, vorVar.c));
            }
            do {
                e6xVar = this.d;
                value = e6xVar.getValue();
                iohVar = (ioh) value;
                tfgVarC0 = isg.c0(arrayList2);
                arrayList = new ArrayList(jz4.q(10, arrayList2));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((joh) it.next()).a);
                }
            } while (!e6xVar.k(value, ioh.a(iohVar, tfgVarC0, isg.d0(arrayList), false, 4)));
        }
        return Unit.a;
    }

    public final void b() {
        e6x e6xVar;
        Object value;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, ioh.a((ioh) value, null, null, true, 3)));
    }

    @Override // defpackage.aoh
    public final void c0(String str) {
        e6x e6xVar;
        Object value;
        ioh iohVar;
        LinkedHashSet linkedHashSetP0;
        str.getClass();
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
            iohVar = (ioh) value;
            linkedHashSetP0 = CollectionsKt.P0(iohVar.b);
            if (linkedHashSetP0.contains(str)) {
                linkedHashSetP0.remove(str);
            } else {
                linkedHashSetP0.add(str);
            }
        } while (!e6xVar.k(value, ioh.a(iohVar, null, isg.d0(linkedHashSetP0), false, 5)));
    }

    @Override // defpackage.aoh
    public final void x1() {
        e6x e6xVar;
        Object value;
        ioh iohVar;
        bgg bggVarD0;
        do {
            e6xVar = this.d;
            value = e6xVar.getValue();
            iohVar = (ioh) value;
            bgg bggVar = iohVar.b;
            tfg tfgVar = iohVar.a;
            List list = tfgVar.b;
            if (bggVar.b.size() == list.size()) {
                bggVarD0 = isg.I(new String[0]);
            } else {
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((joh) it.next()).a);
                }
                bggVarD0 = isg.d0(arrayList);
            }
        } while (!e6xVar.k(value, ioh.a(iohVar, null, bggVarD0, false, 5)));
    }
}
