package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class she extends yhe {
    public final ovc b;

    public she() {
        this.b = new ovc();
    }

    public final boolean i() {
        lkw lkwVar = this.b.a;
        for (int i = 0; i < lkwVar.c.size(); i++) {
            if (!ovc.e((Map.Entry) lkwVar.c.get(i))) {
                return false;
            }
        }
        Iterator it = lkwVar.c().iterator();
        while (it.hasNext()) {
            if (!ovc.e((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int j() {
        lkw lkwVar = this.b.a;
        int iD = 0;
        for (int i = 0; i < lkwVar.c.size(); i++) {
            Map.Entry entry = (Map.Entry) lkwVar.c.get(i);
            iD += ovc.d((the) entry.getKey(), entry.getValue());
        }
        for (Map.Entry entry2 : lkwVar.c()) {
            iD += ovc.d((the) entry2.getKey(), entry2.getValue());
        }
        return iD;
    }

    public final Object k(uhe uheVar) {
        o(uheVar);
        the theVar = uheVar.d;
        Object obj = this.b.a.get(theVar);
        if (obj == null) {
            return uheVar.b;
        }
        if (!theVar.d) {
            return uheVar.a(obj);
        }
        if (theVar.c.getJavaType() != g730.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(uheVar.a(it.next()));
        }
        return arrayList;
    }

    public final boolean l(uhe uheVar) {
        o(uheVar);
        the theVar = uheVar.d;
        ovc ovcVar = this.b;
        ovcVar.getClass();
        if (!theVar.d) {
            return ovcVar.a.get(theVar) != null;
        }
        k530.l("hasField() can only be called on non-repeated fields.");
        return false;
    }

    public final void m() {
        this.b.f();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x001a  */
    public final boolean n(hs4 hs4Var, ps4 ps4Var, z5c z5cVar, int i) throws InvalidProtocolBufferException {
        boolean z;
        boolean z2;
        Object objC;
        s4 s4Var;
        int i2 = i & 7;
        uhe uheVar = (uhe) z5cVar.a.get(new w5c(i >>> 3, b()));
        if (uheVar == null) {
            z2 = true;
            z = false;
        } else {
            the theVar = uheVar.d;
            c730 c730Var = theVar.c;
            ovc ovcVar = ovc.c;
            if (i2 == c730Var.getWireType()) {
                z2 = false;
                z = false;
            } else if (theVar.d && theVar.c.isPackable() && i2 == 2) {
                z = true;
                z2 = false;
            } else {
                z2 = true;
                z = false;
            }
        }
        if (z2) {
            return hs4Var.q(i, ps4Var);
        }
        mhe mheVarD = null;
        ovc ovcVar2 = this.b;
        if (z) {
            int iE = hs4Var.e(hs4Var.k());
            the theVar2 = uheVar.d;
            if (theVar2.c != c730.ENUM) {
                while (hs4Var.c() > 0) {
                    ovcVar2.a(theVar2, ovc.h(hs4Var, theVar2.c));
                }
            } else if (hs4Var.c() > 0) {
                hs4Var.k();
                throw null;
            }
            hs4Var.d(iE);
            return true;
        }
        int[] iArr = jhe.a;
        the theVar3 = uheVar.d;
        c730 c730Var2 = theVar3.c;
        boolean z3 = theVar3.d;
        c730 c730Var3 = theVar3.c;
        int i3 = iArr[c730Var2.getJavaType().ordinal()];
        if (i3 == 1) {
            if (!z3 && (s4Var = (s4) ovcVar2.a.get(theVar3)) != null) {
                mheVarD = s4Var.e();
            }
            if (mheVarD == null) {
                mheVarD = uheVar.c.d();
            }
            if (c730Var3 == c730.GROUP) {
                short s = theVar3.b;
                hs4Var.b();
                hs4Var.i++;
                mheVarD.d(hs4Var, z5cVar);
                hs4Var.a((s << 3) | 4);
                hs4Var.i--;
            } else {
                int iK = hs4Var.k();
                hs4Var.b();
                int iE2 = hs4Var.e(iK);
                hs4Var.i++;
                mheVarD.d(hs4Var, z5cVar);
                hs4Var.a(0);
                hs4Var.i--;
                hs4Var.d(iE2);
            }
            objC = mheVarD.c();
        } else {
            if (i3 == 2) {
                hs4Var.k();
                throw null;
            }
            objC = ovc.h(hs4Var, c730Var3);
        }
        if (z3) {
            ovcVar2.a(theVar3, uheVar.b(objC));
            return true;
        }
        ovcVar2.i(theVar3, uheVar.b(objC));
        return true;
    }

    public final void o(uhe uheVar) {
        if (uheVar.a == b()) {
            return;
        }
        k530.l("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
    }

    public she(rhe rheVar) {
        this.b = rhe.f(rheVar);
    }
}
