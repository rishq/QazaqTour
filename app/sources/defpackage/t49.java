package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class t49 extends eos {
    public final mos d;
    public final mos e;
    public final mos f;
    public final mos g;
    public final mos h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t49(beh behVar) {
        super(behVar);
        behVar.getClass();
        this.d = oo3.N(null, new r49(this, (byte) 0));
        this.e = oo3.N(null, new r49(this, (byte) 1));
        this.f = oo3.N(null, new r49(this, (byte) 2));
        this.g = oo3.N(null, new r49(this, (byte) 3));
        this.h = oo3.N(null, new x5(this, behVar, (byte) 17));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    public final ArrayList E(boolean z) {
        Pair pair;
        Collection collection;
        fw3 fw3VarI = I();
        ArrayList arrayList = new ArrayList();
        if (z) {
            e3s e3sVarH = xa20.h(this);
            if (e3sVarH != null) {
                arrayList.add(new g59(this, arrayList.size(), ufh.INSTANCE, new s49(e3sVarH, (byte) 0)));
            }
            if (fw3VarI instanceof a89) {
                a89 a89Var = (a89) fw3VarI;
                pair = new Pair(a89Var.G, a89Var.F.p);
            } else if (fw3VarI instanceof z79) {
                z79 z79Var = (z79) fw3VarI;
                pair = new Pair(z79Var.D, z79Var.C.p);
            } else if (fw3VarI instanceof akr) {
                ekr ekrVarR0 = ((akr) fw3VarI).r0();
                z79 z79Var2 = ekrVarR0 instanceof z79 ? (z79) ekrVarR0 : null;
                if (z79Var2 != null) {
                    pair = new Pair(z79Var2.D, z79Var2.C.p);
                } else {
                    pair = null;
                }
            } else {
                pair = null;
            }
            if (pair == null) {
                collection = y9a.b;
            } else {
                dkl dklVar = (dkl) pair.b;
                List list = (List) pair.c;
                List listU = fw3VarI.U();
                listU.getClass();
                List list2 = listU;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                int i = 0;
                for (Object obj : list2) {
                    int i2 = i + 1;
                    if (i < 0) {
                        iz4.p();
                        throw null;
                    }
                    Object obj2 = (e3s) obj;
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(new lc20(fw3VarI, null, i, ((df1) obj2).getAnnotations(), ckl.d(dklVar.getString(((xmr) list.get(i)).f)), ((awh) obj2).getType(), false, false, false, null, ysw.P0));
                    arrayList2 = arrayList3;
                    i = i2;
                    dklVar = dklVar;
                    list = list;
                }
                collection = arrayList2;
            }
            int size = collection.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(new g59(this, arrayList.size(), ufh.CONTEXT, new e01(collection, i3, (byte) 2)));
            }
            e3s e3sVarE = fw3VarI.E();
            if (e3sVarE != null) {
                arrayList.add(new g59(this, arrayList.size(), ufh.EXTENSION_RECEIVER, new s49(e3sVarE, (byte) 1)));
            }
        }
        int size2 = fw3VarI.x().size();
        for (int i4 = 0; i4 < size2; i4++) {
            arrayList.add(new g59(this, arrayList.size(), ufh.VALUE, new e01(fw3VarI, i4, (byte) 3)));
        }
        if (fos.F(this) && (fw3VarI instanceof e5h) && arrayList.size() > 1) {
            nz4.u(new ms7((byte) 6), arrayList);
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public abstract b69 H();

    public abstract fw3 I();

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        Object objInvoke = this.e.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        Object objInvoke = this.d.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        Object objInvoke = this.f.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        Object objInvoke = this.g.invoke();
        objInvoke.getClass();
        return (fgh) objInvoke;
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        Object objInvoke = this.h.invoke();
        objInvoke.getClass();
        return (List) objInvoke;
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        zt8 visibility = I().getVisibility();
        visibility.getClass();
        evd evdVar = xa20.a;
        if (visibility.equals(a79.e)) {
            return sgh.PUBLIC;
        }
        if (visibility.equals(a79.c)) {
            return sgh.PROTECTED;
        }
        if (visibility.equals(a79.d)) {
            return sgh.INTERNAL;
        }
        if (visibility.equals(a79.a) || visibility.equals(a79.b)) {
            return sgh.PRIVATE;
        }
        return null;
    }

    @Override // defpackage.dos
    public final h6l k() {
        h6l h6lVar = this.b.b;
        if (h6lVar != null) {
            return h6lVar;
        }
        i6l i6lVarK = I().k();
        i6lVarK.getClass();
        int i = u49.a[i6lVarK.ordinal()];
        if (i == 1) {
            return h6l.FINAL;
        }
        if (i == 2) {
            return h6l.OPEN;
        }
        if (i == 3) {
            return h6l.ABSTRACT;
        }
        if (i == 4) {
            return h6l.SEALED;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.dos
    public final boolean p() {
        return Intrinsics.f(I().getVisibility(), m5h.a);
    }
}
