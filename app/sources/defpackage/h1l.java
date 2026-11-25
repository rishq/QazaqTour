package defpackage;

import androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h1l extends jl5 {
    public static final hqk s;
    public final d53[] k;
    public final ArrayList l;
    public final avy[] m;
    public final ArrayList n;
    public final vs5 o;
    public int p;
    public long[][] q;
    public MergingMediaSource$IllegalMergeException r;

    static {
        s5d s5dVar = new s5d((byte) 1);
        new pv5();
        List list = Collections.EMPTY_LIST;
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        cqk cqkVar = new cqk();
        s = new hqk("MergingMediaSource", new bqk(s5dVar), null, new dqk(cqkVar), pqk.C, fqk.a);
    }

    public h1l(d53... d53VarArr) {
        vs5 vs5Var = new vs5();
        this.k = d53VarArr;
        this.o = vs5Var;
        this.n = new ArrayList(Arrays.asList(d53VarArr));
        this.p = -1;
        this.l = new ArrayList(d53VarArr.length);
        for (int i = 0; i < d53VarArr.length; i++) {
            this.l.add(new ArrayList());
        }
        this.m = new avy[d53VarArr.length];
        this.q = new long[0][];
        new HashMap();
        szr.m(8, "expectedKeys");
        szr.m(2, "expectedValuesPerKey");
        kc5 kc5VarA = kc5.a(8);
        vfl vflVar = new vfl();
        szr.m(2, "expectedValuesPerKey");
        new wfl(kc5VarA).g = vflVar;
    }

    @Override // defpackage.d53
    public final uqk a(ark arkVar, mq50 mq50Var, long j) {
        d53[] d53VarArr = this.k;
        int length = d53VarArr.length;
        uqk[] uqkVarArr = new uqk[length];
        avy[] avyVarArr = this.m;
        int iB = avyVarArr[0].b(arkVar.a);
        for (int i = 0; i < length; i++) {
            ark arkVarA = arkVar.a(avyVarArr[i].l(iB));
            uqkVarArr[i] = d53VarArr[i].a(arkVarA, mq50Var, j - this.q[iB][i]);
            ((List) this.l.get(i)).add(new g1l(arkVarA, uqkVarArr[i]));
        }
        return new f1l(this.o, this.q[iB], uqkVarArr);
    }

    @Override // defpackage.d53
    public final hqk g() {
        d53[] d53VarArr = this.k;
        return d53VarArr.length > 0 ? d53VarArr[0].g() : s;
    }

    @Override // defpackage.jl5, defpackage.d53
    public final void i() throws MergingMediaSource$IllegalMergeException {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.r;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.i();
    }

    @Override // defpackage.d53
    public final void k(nl8 nl8Var) {
        this.j = va20.q(null);
        int i = 0;
        while (true) {
            d53[] d53VarArr = this.k;
            if (i >= d53VarArr.length) {
                return;
            }
            w(Integer.valueOf(i), d53VarArr[i]);
            i++;
        }
    }

    @Override // defpackage.d53
    public final void m(uqk uqkVar) {
        f1l f1lVar = (f1l) uqkVar;
        int i = 0;
        while (true) {
            d53[] d53VarArr = this.k;
            if (i >= d53VarArr.length) {
                return;
            }
            List list = (List) this.l.get(i);
            boolean[] zArr = f1lVar.c;
            uqk[] uqkVarArr = f1lVar.b;
            uqk uqkVar2 = zArr[i] ? ((iuy) uqkVarArr[i]).b : uqkVarArr[i];
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (((g1l) list.get(i2)).b.equals(uqkVar2)) {
                    list.remove(i2);
                    break;
                }
            }
            d53VarArr[i].m(f1lVar.c[i] ? ((iuy) uqkVarArr[i]).b : uqkVarArr[i]);
            i++;
        }
    }

    @Override // defpackage.jl5, defpackage.d53
    public final void o() {
        super.o();
        Arrays.fill(this.m, (Object) null);
        this.p = -1;
        this.r = null;
        ArrayList arrayList = this.n;
        arrayList.clear();
        Collections.addAll(arrayList, this.k);
    }

    @Override // defpackage.d53
    public final void r(hqk hqkVar) {
        this.k[0].r(hqkVar);
    }

    @Override // defpackage.jl5
    public final ark s(Object obj, ark arkVar) {
        int iIntValue = ((Integer) obj).intValue();
        ArrayList arrayList = this.l;
        List list = (List) arrayList.get(iIntValue);
        for (int i = 0; i < list.size(); i++) {
            if (((g1l) list.get(i)).a.equals(arkVar)) {
                return ((g1l) ((List) arrayList.get(0)).get(i)).a;
            }
        }
        return null;
    }

    @Override // defpackage.jl5
    public final void v(Object obj, d53 d53Var, avy avyVar) {
        int iH;
        Integer num = (Integer) obj;
        if (this.r != null) {
            return;
        }
        if (this.p == -1) {
            iH = avyVar.h();
            this.p = iH;
        } else {
            int iH2 = avyVar.h();
            int i = this.p;
            if (iH2 != i) {
                this.r = new MergingMediaSource$IllegalMergeException();
                return;
            }
            iH = i;
        }
        int length = this.q.length;
        avy[] avyVarArr = this.m;
        if (length == 0) {
            this.q = (long[][]) Array.newInstance((Class<?>) Long.TYPE, iH, avyVarArr.length);
        }
        ArrayList arrayList = this.n;
        arrayList.remove(d53Var);
        avyVarArr[num.intValue()] = avyVar;
        if (arrayList.isEmpty()) {
            l(avyVarArr[0]);
        }
    }
}
