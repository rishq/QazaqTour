package defpackage;

import com.typesafe.config.b;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o8t {
    public final ykg a;
    public final b b;
    public final nqp c;
    public final ArrayList d;
    public final Set e;

    public o8t(ykg ykgVar, b bVar, nqp nqpVar, ArrayList arrayList, Set set) {
        this.a = ykgVar;
        this.b = bVar;
        this.c = nqpVar;
        this.d = arrayList;
        this.e = set;
    }

    public final int a() {
        ArrayList arrayList = this.d;
        if (arrayList.size() <= 30) {
            return arrayList.size();
        }
        yll.n("resolve getting too deep", null);
        return 0;
    }

    public final o8t b(swk swkVar, i2 i2Var) {
        uc50[] uc50VarArr;
        int i;
        kz2 kz2Var = (kz2) this.a.c;
        int i2 = kz2Var.c + 1;
        uc50[] uc50VarArr2 = (uc50[]) kz2Var.d;
        byte b = 0;
        if (i2 > uc50VarArr2.length) {
            int i3 = (i2 * 2) - 1;
            int i4 = 0;
            while (true) {
                int[] iArr = kz2.f;
                if (i4 >= 174) {
                    i = iArr[173];
                    break;
                }
                i = iArr[i4];
                if (i > i3) {
                    break;
                }
                i4++;
            }
            uc50VarArr = new uc50[i];
        } else {
            uc50VarArr = new uc50[uc50VarArr2.length];
        }
        if (uc50VarArr.length == uc50VarArr2.length) {
            System.arraycopy(uc50VarArr2, 0, uc50VarArr, 0, uc50VarArr2.length);
        } else {
            for (uc50 uc50Var : uc50VarArr2) {
                while (uc50Var != null) {
                    uc50 uc50Var2 = (uc50) uc50Var.e;
                    int i5 = uc50Var.c;
                    int length = i5 % uc50VarArr.length;
                    uc50 uc50Var3 = uc50VarArr[length];
                    if (uc50Var3 == null && uc50Var2 == null) {
                        uc50VarArr[length] = uc50Var;
                    } else {
                        uc50VarArr[length] = new uc50(i5, uc50Var.f, uc50Var.d, uc50Var3);
                    }
                    uc50Var = uc50Var2;
                }
            }
        }
        int iAbs = Math.abs(swkVar.hashCode());
        int length2 = iAbs % uc50VarArr.length;
        uc50VarArr[length2] = new uc50(iAbs, swkVar, i2Var, uc50VarArr[length2]);
        return new o8t(new ykg((Object) new kz2(i2, uc50VarArr, b), (byte) 20), this.b, this.c, this.d, this.e);
    }

    public final l9t c(i2 i2Var, r9t r9tVar) {
        swk swkVar;
        o8t o8tVarB;
        l9t l9tVar;
        if (qr5.g()) {
            qr5.d(a(), "resolving " + i2Var + " restrictToChild=" + this.c + " in " + r9tVar);
        }
        if (qr5.g()) {
            qr5.d(a(), "pushing trace " + i2Var);
        }
        ArrayList arrayList = new ArrayList(this.d);
        arrayList.add(i2Var);
        ykg ykgVar = this.a;
        b bVar = this.b;
        nqp nqpVar = this.c;
        Set set = this.e;
        o8t o8tVar = new o8t(ykgVar, bVar, nqpVar, arrayList, set);
        swk swkVar2 = new swk(i2Var, null);
        i2 i2VarC = ykgVar.c(swkVar2);
        if (i2VarC != null || nqpVar == null) {
            swkVar = null;
        } else {
            swk swkVar3 = new swk(i2Var, nqpVar);
            i2 i2VarC2 = ykgVar.c(swkVar3);
            swkVar = swkVar3;
            i2VarC = i2VarC2;
        }
        if (i2VarC != null) {
            if (qr5.g()) {
                qr5.d(o8tVar.a(), "using cached resolution " + i2VarC + " for " + i2Var + " restrictToChild " + nqpVar);
            }
            l9tVar = new l9t(o8tVar, i2VarC);
        } else {
            if (qr5.g()) {
                qr5.d(o8tVar.a(), "not found in cache, resolving " + i2Var + "@" + System.identityHashCode(i2Var));
            }
            if (set.contains(i2Var)) {
                if (qr5.g()) {
                    qr5.d(o8tVar.a(), "Cycle detected, can't resolve; " + i2Var + "@" + System.identityHashCode(i2Var));
                }
                throw new h2(o8tVar);
            }
            l9t l9tVarK = i2Var.K(o8tVar, r9tVar);
            i2 i2Var2 = l9tVarK.b;
            if (qr5.g()) {
                qr5.d(o8tVar.a(), "resolved to " + i2Var2 + "@" + System.identityHashCode(i2Var2) + " from " + i2Var + "@" + System.identityHashCode(i2Var2));
            }
            o8t o8tVar2 = l9tVarK.a;
            if (i2Var2 == null || i2Var2.J() == s9t.RESOLVED) {
                if (qr5.g()) {
                    qr5.d(o8tVar.a(), "caching " + swkVar2 + " result " + i2Var2);
                }
                o8tVarB = o8tVar2.b(swkVar2, i2Var2);
            } else {
                if (nqpVar == null) {
                    bVar.getClass();
                    yll.n("resolveSubstitutions() did not give us a resolved object", null);
                    return null;
                }
                if (swkVar == null) {
                    yll.n("restrictedKey should not be null here", null);
                    return null;
                }
                if (qr5.g()) {
                    qr5.d(o8tVar.a(), "caching " + swkVar + " result " + i2Var2);
                }
                o8tVarB = o8tVar2.b(swkVar, i2Var2);
            }
            l9tVar = new l9t(o8tVarB, i2Var2);
        }
        o8t o8tVar3 = l9tVar.a;
        o8tVar3.getClass();
        ArrayList arrayList2 = o8tVar3.d;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        i2 i2Var3 = (i2) arrayList3.remove(arrayList2.size() - 1);
        if (qr5.g()) {
            qr5.d(o8tVar3.a() - 1, "popped trace " + i2Var3);
        }
        return new l9t(new o8t(o8tVar3.a, o8tVar3.b, o8tVar3.c, arrayList3, o8tVar3.e), l9tVar.b);
    }

    public final o8t d(nqp nqpVar) {
        if (nqpVar == this.c) {
            return this;
        }
        return new o8t(this.a, this.b, nqpVar, this.d, this.e);
    }
}
