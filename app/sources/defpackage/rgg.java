package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rgg implements xji {
    public final zfk b;
    public final s9 c;
    public final tfj d;
    public final lng e;
    public final jiu f;
    public final o220 g;
    public final voe h;
    public final xim i;
    public final io6 j;
    public final e6x k;

    public rgg(zfk zfkVar, s9 s9Var, tfj tfjVar, lng lngVar, jiu jiuVar, o220 o220Var, voe voeVar, xim ximVar, io6 io6Var) {
        s9Var.getClass();
        tfjVar.getClass();
        jiuVar.getClass();
        o220Var.getClass();
        io6Var.getClass();
        this.b = zfkVar;
        this.c = s9Var;
        this.d = tfjVar;
        this.e = lngVar;
        this.f = jiuVar;
        this.g = o220Var;
        this.h = voeVar;
        this.i = ximVar;
        this.j = io6Var;
        y9a y9aVar = y9a.b;
        tfg tfgVarH = isg.H(new b40[0]);
        tfg tfgVarH2 = isg.H(new r30[0]);
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.k = al6.O(new zi(y9aVar, tfgVarH, null, tfgVarH2, aaaVar, zel.d));
    }

    @Override // defpackage.xji
    public final b40 O(long j) {
        Object next;
        Iterator it = ((zi) this.k.getValue()).b.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((b40) next).getRemoteId() == j) {
                return (b40) next;
            }
        }
        next = null;
        return (b40) next;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Continuation continuation) {
        hgg hggVar;
        Object objA;
        e6x e6xVar;
        Object value;
        if (continuation instanceof hgg) {
            hggVar = (hgg) continuation;
            int i = hggVar.j;
            if ((i & Level.ALL_INT) != 0) {
                hggVar.j = i - Level.ALL_INT;
            } else {
                hggVar = new hgg(this, (yk6) continuation);
            }
        } else {
            hggVar = new hgg(this, (yk6) continuation);
        }
        Object obj = hggVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = hggVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            s9 s9Var = this.c;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            long jN = ws10Var.n();
            hggVar.j = 1;
            objA = this.b.a(jN, hggVar, "track");
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objA instanceof fct) {
            objA = null;
        }
        Collection<b40> collectionH = (List) objA;
        if (collectionH == null) {
            collectionH = isg.H(new b40[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (b40 b40Var : collectionH) {
            ef00 ef00VarY = b40Var.getLocation() != null ? nh60.y(b40Var) : null;
            if (ef00VarY != null) {
                arrayList.add(ef00VarY);
            }
        }
        do {
            e6xVar = this.k;
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, zi.a((zi) value, arrayList, isg.c0(collectionH), null, null, null, null, 60)));
        return Unit.a;
    }

    @Override // defpackage.xji
    public final void d5(long j, to6 to6Var) {
        to6Var.getClass();
        this.f.a(new SaveToListItem(j, x120.Recording, 0L, 12), to6Var);
    }
}
