package defpackage;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class aq00 extends lp00 {
    public int I;
    public lp00[] L;
    public ArrayList G = new ArrayList();
    public boolean H = true;
    public boolean J = false;
    public int K = 0;

    @Override // defpackage.lp00
    public final void A(View view) {
        super.A(view);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((lp00) this.G.get(i)).A(view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.lp00
    public final void B() {
        this.z = 0L;
        zp00 zp00Var = new zp00(this, 0 == true ? 1 : 0);
        for (int i = 0; i < this.G.size(); i++) {
            lp00 lp00Var = (lp00) this.G.get(i);
            lp00Var.a(zp00Var);
            lp00Var.B();
            long j = lp00Var.z;
            boolean z = this.H;
            long j2 = this.z;
            if (z) {
                this.z = Math.max(j2, j);
            } else {
                lp00Var.B = j2;
                this.z = j2 + j;
            }
        }
    }

    @Override // defpackage.lp00
    public final lp00 C(jp00 jp00Var) {
        super.C(jp00Var);
        return this;
    }

    @Override // defpackage.lp00
    public final void D(View view) {
        for (int i = 0; i < this.G.size(); i++) {
            ((lp00) this.G.get(i)).D(view);
        }
        this.g.remove(view);
    }

    @Override // defpackage.lp00
    public final void E(View view) {
        super.E(view);
        lp00[] lp00VarArr = this.L;
        this.L = null;
        if (lp00VarArr == null) {
            lp00VarArr = new lp00[this.G.size()];
        }
        lp00[] lp00VarArr2 = (lp00[]) this.G.toArray(lp00VarArr);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            lp00VarArr2[i].E(view);
        }
        Arrays.fill(lp00VarArr2, (Object) null);
        this.L = lp00VarArr2;
    }

    @Override // defpackage.lp00
    public final void F() {
        ArrayList arrayList;
        if (this.G.isEmpty()) {
            N();
            m();
            return;
        }
        int i = 1;
        zp00 zp00Var = new zp00(this, 1 == true ? 1 : 0);
        Iterator it = this.G.iterator();
        while (it.hasNext()) {
            ((lp00) it.next()).a(zp00Var);
        }
        this.I = this.G.size();
        if (this.H) {
            Iterator it2 = this.G.iterator();
            while (it2.hasNext()) {
                ((lp00) it2.next()).F();
            }
            return;
        }
        while (true) {
            int size = this.G.size();
            arrayList = this.G;
            if (i >= size) {
                break;
            }
            ((lp00) arrayList.get(i - 1)).a(new zp00((lp00) this.G.get(i), (byte) 2));
            i++;
        }
        lp00 lp00Var = (lp00) arrayList.get(0);
        if (lp00Var != null) {
            lp00Var.F();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.lp00
    public final void G(long j, long j2) {
        long j3;
        long j4 = this.z;
        long j5 = 0;
        if (this.j != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > j4 && j2 > j4) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= j4 && j2 > j4)) {
            this.s = false;
            z(this, vaz.c, z);
        }
        if (!this.H) {
            int size = 1;
            while (true) {
                int size2 = this.G.size();
                ArrayList arrayList = this.G;
                if (size >= size2) {
                    size = arrayList.size();
                    break;
                } else if (((lp00) arrayList.get(size)).B > j2) {
                    break;
                } else {
                    size++;
                }
            }
            int i = size - 1;
            if (j >= j2) {
                while (true) {
                    if (i < this.G.size()) {
                        lp00 lp00Var = (lp00) this.G.get(i);
                        long j6 = lp00Var.B;
                        j3 = j5;
                        long j7 = j - j6;
                        if (j7 < j3) {
                            break;
                        }
                        lp00Var.G(j7, j2 - j6);
                        i++;
                        j5 = j3;
                    }
                }
            } else {
                j3 = 0;
                while (i >= 0) {
                    lp00 lp00Var2 = (lp00) this.G.get(i);
                    long j8 = lp00Var2.B;
                    long j9 = j - j8;
                    lp00Var2.G(j9, j2 - j8);
                    if (j9 >= 0) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            if (this.j != null) {
                if ((j > j4 || j2 > j4) && (j >= 0 || j2 < j3)) {
                    return;
                }
                if (j > j4) {
                    this.s = true;
                }
                z(this, vaz.d, z);
            }
        }
        for (int i2 = 0; i2 < this.G.size(); i2++) {
            ((lp00) this.G.get(i2)).G(j, j2);
        }
        j3 = j5;
        if (this.j != null) {
            if (j > j4) {
                return;
            } else {
                return;
            }
            if (j > j4) {
                this.s = true;
            }
            z(this, vaz.d, z);
        }
    }

    @Override // defpackage.lp00
    public final void I(vzd vzdVar) {
        this.x = vzdVar;
        this.K |= 8;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((lp00) this.G.get(i)).I(vzdVar);
        }
    }

    @Override // defpackage.lp00
    public final void K(dwx dwxVar) {
        super.K(dwxVar);
        this.K |= 4;
        if (this.G != null) {
            for (int i = 0; i < this.G.size(); i++) {
                ((lp00) this.G.get(i)).K(dwxVar);
            }
        }
    }

    @Override // defpackage.lp00
    public final void L(evg evgVar) {
        this.w = evgVar;
        this.K |= 2;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((lp00) this.G.get(i)).L(evgVar);
        }
    }

    @Override // defpackage.lp00
    public final void M(long j) {
        this.c = j;
    }

    @Override // defpackage.lp00
    public final String O(String str) {
        String strO = super.O(str);
        for (int i = 0; i < this.G.size(); i++) {
            StringBuilder sbV = d6e.v(strO, "\n");
            sbV.append(((lp00) this.G.get(i)).O(str.concat("  ")));
            strO = sbV.toString();
        }
        return strO;
    }

    public final void P(lp00 lp00Var) {
        this.G.add(lp00Var);
        lp00Var.j = this;
        long j = this.d;
        if (j >= 0) {
            lp00Var.H(j);
        }
        if ((this.K & 1) != 0) {
            lp00Var.J(this.e);
        }
        if ((this.K & 2) != 0) {
            lp00Var.L(this.w);
        }
        if ((this.K & 4) != 0) {
            lp00Var.K(this.y);
        }
        if ((this.K & 8) != 0) {
            lp00Var.I(this.x);
        }
    }

    public final lp00 Q(int i) {
        if (i < 0 || i >= this.G.size()) {
            return null;
        }
        return (lp00) this.G.get(i);
    }

    @Override // defpackage.lp00
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public final void H(long j) {
        ArrayList arrayList;
        this.d = j;
        if (j < 0 || (arrayList = this.G) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((lp00) this.G.get(i)).H(j);
        }
    }

    @Override // defpackage.lp00
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void J(TimeInterpolator timeInterpolator) {
        this.K |= 1;
        ArrayList arrayList = this.G;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                ((lp00) this.G.get(i)).J(timeInterpolator);
            }
        }
        this.e = timeInterpolator;
    }

    public final void T(int i) {
        if (i == 0) {
            this.H = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException(fbu.f(i, "Invalid parameter for TransitionSet ordering: "));
            }
            this.H = false;
        }
    }

    @Override // defpackage.lp00
    public final void b(View view) {
        for (int i = 0; i < this.G.size(); i++) {
            ((lp00) this.G.get(i)).b(view);
        }
        this.g.add(view);
    }

    @Override // defpackage.lp00
    public final void cancel() {
        super.cancel();
        lp00[] lp00VarArr = this.L;
        this.L = null;
        if (lp00VarArr == null) {
            lp00VarArr = new lp00[this.G.size()];
        }
        lp00[] lp00VarArr2 = (lp00[]) this.G.toArray(lp00VarArr);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            lp00VarArr2[i].cancel();
        }
        Arrays.fill(lp00VarArr2, (Object) null);
        this.L = lp00VarArr2;
    }

    @Override // defpackage.lp00
    public final void d(fq00 fq00Var) {
        View view = fq00Var.b;
        if (x(view)) {
            for (lp00 lp00Var : this.G) {
                if (lp00Var.x(view)) {
                    lp00Var.d(fq00Var);
                    fq00Var.c.add(lp00Var);
                }
            }
        }
    }

    @Override // defpackage.lp00
    public final void f(fq00 fq00Var) {
        super.f(fq00Var);
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            ((lp00) this.G.get(i)).f(fq00Var);
        }
    }

    @Override // defpackage.lp00
    public final void g(fq00 fq00Var) {
        View view = fq00Var.b;
        if (x(view)) {
            for (lp00 lp00Var : this.G) {
                if (lp00Var.x(view)) {
                    lp00Var.g(fq00Var);
                    fq00Var.c.add(lp00Var);
                }
            }
        }
    }

    @Override // defpackage.lp00
    /* JADX INFO: renamed from: j */
    public final lp00 clone() {
        aq00 aq00Var = (aq00) super.clone();
        aq00Var.G = new ArrayList();
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            lp00 lp00VarClone = ((lp00) this.G.get(i)).clone();
            aq00Var.G.add(lp00VarClone);
            lp00VarClone.j = aq00Var;
        }
        return aq00Var;
    }

    @Override // defpackage.lp00
    public final void l(ViewGroup viewGroup, opv opvVar, opv opvVar2, ArrayList arrayList, ArrayList arrayList2) {
        long j = this.c;
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            lp00 lp00Var = (lp00) this.G.get(i);
            if (j > 0 && (this.H || i == 0)) {
                long jR = lp00Var.r();
                if (jR > 0) {
                    lp00Var.M(jR + j);
                } else {
                    lp00Var.M(j);
                }
            }
            lp00Var.l(viewGroup, opvVar, opvVar2, arrayList, arrayList2);
        }
    }

    @Override // defpackage.lp00
    public final boolean u() {
        for (int i = 0; i < this.G.size(); i++) {
            if (((lp00) this.G.get(i)).u()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lp00
    public final boolean v() {
        int size = this.G.size();
        for (int i = 0; i < size; i++) {
            if (!((lp00) this.G.get(i)).v()) {
                return false;
            }
        }
        return true;
    }
}
