package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hfl implements fgv {
    public final ogl a;
    public final ArrayList b;
    public final int c;
    public final int d;
    public final boolean e;
    public final lfv f;

    public hfl(ogl oglVar, ArrayList arrayList, int i, int i2, boolean z, lfv lfvVar) {
        this.a = oglVar;
        this.b = arrayList;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = lfvVar;
        if (arrayList.size() > 1) {
            return;
        }
        jmg.c("MultiSelectionLayout requires an infoList size greater than 1, was " + arrayList.size() + CoreConstants.DOT);
    }

    public static void m(qgl qglVar, lfv lfvVar, bev bevVar, int i, int i2) {
        lfv lfvVar2;
        if (lfvVar.c) {
            lfvVar2 = new lfv(bevVar.a(i2), bevVar.a(i), i2 > i);
        } else {
            lfvVar2 = new lfv(bevVar.a(i), bevVar.a(i2), i > i2);
        }
        if (i > i2) {
            jmg.c("minOffset should be less than or equal to maxOffset: " + lfvVar2);
        }
        long j = bevVar.a;
        int iC = qglVar.c(j);
        Object[] objArr = qglVar.c;
        Object obj = objArr[iC];
        qglVar.b[iC] = j;
        objArr[iC] = lfvVar2;
    }

    @Override // defpackage.fgv
    public final boolean a() {
        return this.e;
    }

    @Override // defpackage.fgv
    public final bev b() {
        return this.e ? i() : h();
    }

    @Override // defpackage.fgv
    public final bev c() {
        return e() == fz6.CROSSED ? h() : i();
    }

    @Override // defpackage.fgv
    public final int d() {
        return this.d;
    }

    @Override // defpackage.fgv
    public final fz6 e() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return fz6.NOT_CROSSED;
        }
        if (i > i2) {
            return fz6.CROSSED;
        }
        return ((bev) this.b.get(i / 2)).b();
    }

    @Override // defpackage.fgv
    public final void f(Function1 function1) {
        int iN = n(c().a);
        int iN2 = n((e() == fz6.CROSSED ? i() : h()).a);
        int i = iN + 1;
        if (i >= iN2) {
            return;
        }
        while (i < iN2) {
            function1.invoke(this.b.get(i));
            i++;
        }
    }

    @Override // defpackage.fgv
    public final lfv g() {
        return this.f;
    }

    @Override // defpackage.fgv
    public final int getSize() {
        return this.b.size();
    }

    @Override // defpackage.fgv
    public final bev h() {
        return (bev) this.b.get(o(this.d, false));
    }

    @Override // defpackage.fgv
    public final bev i() {
        return (bev) this.b.get(o(this.c, true));
    }

    @Override // defpackage.fgv
    public final int j() {
        return this.c;
    }

    @Override // defpackage.fgv
    public final boolean k(fgv fgvVar) {
        if (this.f != null && fgvVar != null && (fgvVar instanceof hfl)) {
            hfl hflVar = (hfl) fgvVar;
            ArrayList arrayList = hflVar.b;
            if (this.e == hflVar.e && this.c == hflVar.c && this.d == hflVar.d) {
                ArrayList arrayList2 = this.b;
                if (arrayList2.size() == arrayList.size()) {
                    int size = arrayList2.size();
                    for (int i = 0; i < size; i++) {
                        bev bevVar = (bev) arrayList2.get(i);
                        bev bevVar2 = (bev) arrayList.get(i);
                        if (bevVar.a != bevVar2.a || bevVar.c != bevVar2.c || bevVar.d != bevVar2.d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.fgv
    public final qgl l(lfv lfvVar) {
        kfv kfvVar = lfvVar.a;
        boolean z = lfvVar.c;
        long j = kfvVar.c;
        int i = kfvVar.b;
        kfv kfvVar2 = lfvVar.b;
        long j2 = kfvVar2.c;
        int i2 = kfvVar2.b;
        if (j != j2) {
            qgl qglVar = ajj.a;
            qgl qglVar2 = new qgl();
            m(qglVar2, lfvVar, c(), (z ? kfvVar2 : kfvVar).b, c().f.a.a.c.length());
            f(new v5k(this, qglVar2, lfvVar));
            if (!z) {
                kfvVar = kfvVar2;
            }
            m(qglVar2, lfvVar, e() == fz6.CROSSED ? i() : h(), 0, kfvVar.b);
            return qglVar2;
        }
        if ((!z || i < i2) && (z || i > i2)) {
            jmg.c("unexpectedly miss-crossed selection: " + lfvVar);
        }
        long j3 = kfvVar.c;
        qgl qglVar3 = ajj.a;
        qgl qglVar4 = new qgl();
        qglVar4.h(j3, lfvVar);
        return qglVar4;
    }

    public final int n(long j) {
        try {
            return this.a.c(j);
        } catch (NoSuchElementException e) {
            i1f.n(d6e.i(j, "Invalid selectableId: "), e);
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    public final int o(int i, boolean z) {
        int i2 = gfl.a[e().ordinal()];
        boolean z2 = z;
        if (i2 == 1) {
            z2 = 1;
        } else if (i2 != 2) {
            if (i2 != 3) {
                k530.a();
                return 0;
            }
            if (z) {
                z2 = 0;
            } else {
                z2 = 1;
            }
        }
        return (i - (!z2)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.e);
        sb.append(", startPosition=");
        boolean z = true;
        sb.append((this.c + 1) / 2.0f);
        sb.append(", endPosition=");
        sb.append((this.d + 1) / 2.0f);
        sb.append(", crossed=");
        sb.append(e());
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            bev bevVar = (bev) arrayList.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(bevVar);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        sb.append(sb2.toString());
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }
}
