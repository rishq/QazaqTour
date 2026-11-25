package defpackage;

import com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class e2 extends i2 implements ms5, ia6 {
    public final wbw c;

    public e2(ns5 ns5Var) {
        super(ns5Var);
        this.c = new wbw(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ns5 S(List list) {
        ecw ecwVar = null;
        if (list.isEmpty()) {
            yll.n("can't merge origins on empty list", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i2 i2Var = (i2) it.next();
            if (ecwVar == null) {
                ecwVar = i2Var.b;
            }
            if (!(i2Var instanceof e2) || ((e2) i2Var).J() != s9t.RESOLVED || !((ms5) i2Var).isEmpty()) {
                arrayList.add(i2Var.b);
                i++;
            }
        }
        if (i == 0) {
            arrayList.add(ecwVar);
        }
        return ecw.c(arrayList);
    }

    public static i2 U(e2 e2Var, nqp nqpVar) {
        try {
            nqp nqpVar2 = nqpVar.b;
            i2 i2VarQ = e2Var.Q(nqpVar.a);
            if (nqpVar2 == null) {
                return i2VarQ;
            }
            if (i2VarQ instanceof e2) {
                return U((e2) i2VarQ, nqpVar2);
            }
            return null;
        } catch (ConfigException.NotResolved e) {
            throw qr5.c(nqpVar, e);
        }
    }

    public static UnsupportedOperationException W(String str) {
        return new UnsupportedOperationException("ConfigObject is immutable, you can't call Map.".concat(str));
    }

    @Override // defpackage.i2
    public final i2 D(ecw ecwVar) {
        return T(J(), ecwVar);
    }

    @Override // defpackage.i2
    public final i2 P(ecw ecwVar) {
        return (e2) super.P(ecwVar);
    }

    public abstract i2 Q(String str);

    @Override // java.util.Map
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public i2 get(Object obj) {
        throw wq5.Z();
    }

    public abstract e2 T(s9t s9tVar, ecw ecwVar);

    public abstract e2 V(nqp nqpVar);

    @Override // defpackage.ms5
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e2 f(wr5 wr5Var) {
        return (e2) super.f(wr5Var);
    }

    @Override // java.util.Map
    public final void clear() {
        throw W("clear");
    }

    @Override // defpackage.gt5
    public final ht5 l() {
        return ht5.OBJECT;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        throw W("put");
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        throw W("putAll");
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        throw W("remove");
    }

    @Override // defpackage.i2
    public final i2 u(ns5 ns5Var, ArrayList arrayList) {
        return new wq5(ns5Var, arrayList);
    }

    @Override // defpackage.i2
    /* JADX INFO: renamed from: L */
    public final i2 q() {
        return this;
    }

    @Override // defpackage.i2, defpackage.w0l
    public final gt5 q() {
        return this;
    }
}
