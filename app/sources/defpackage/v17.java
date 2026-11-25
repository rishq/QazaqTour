package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class v17 implements wnx {
    public static final rq3 d = new rq3(new oa6((byte) 22), jml.b);
    public final sfg b;
    public final long[] c;

    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    public v17(cqs cqsVar) {
        int i = cqsVar.e;
        long j = -9223372036854775807L;
        int i2 = 0;
        if (i == 1) {
            ofg ofgVarListIterator = cqsVar.listIterator(0);
            Object next = ofgVarListIterator.next();
            if (ofgVarListIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i2 < 4 && ofgVarListIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(ofgVarListIterator.next());
                    i2++;
                }
                if (ofgVarListIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            u17 u17Var = (u17) next;
            long j2 = u17Var.b;
            long j3 = u17Var.c;
            long j4 = j2 == -9223372036854775807L ? 0L : j2;
            sfg sfgVar = u17Var.a;
            if (j3 == -9223372036854775807L) {
                this.b = sfg.z(sfgVar);
                this.c = new long[]{j4};
                return;
            } else {
                ofg ofgVar = sfg.c;
                this.b = sfg.A(sfgVar, cqs.f);
                this.c = new long[]{j4, j3 + j4};
                return;
            }
        }
        long[] jArr = new long[i * 2];
        this.c = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        cqs cqsVarB = sfg.B(d, cqsVar);
        int i3 = 0;
        while (i2 < cqsVarB.e) {
            u17 u17Var2 = (u17) cqsVarB.get(i2);
            long j5 = u17Var2.b;
            long j6 = u17Var2.c;
            sfg sfgVar2 = u17Var2.a;
            j5 = j5 == j ? 0L : j5;
            long j7 = j5 + j6;
            if (i3 != 0) {
                int i4 = i3 - 1;
                long j8 = this.c[i4];
                if (j8 < j5) {
                    this.c[i3] = j5;
                    arrayList.add(sfgVar2);
                    i3++;
                } else if (j8 == j5 && ((sfg) arrayList.get(i4)).isEmpty()) {
                    arrayList.set(i4, sfgVar2);
                } else {
                    sm30.I("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                    this.c[i4] = j5;
                    arrayList.set(i4, sfgVar2);
                }
            } else {
                this.c[i3] = j5;
                arrayList.add(sfgVar2);
                i3++;
            }
            if (j6 != j) {
                this.c[i3] = j7;
                arrayList.add(cqs.f);
                i3++;
            }
            i2++;
            j = j;
        }
        this.b = sfg.u(arrayList);
    }

    @Override // defpackage.wnx
    public final int a(long j) {
        int iB = va20.b(this.c, j, false);
        if (iB < this.b.size()) {
            return iB;
        }
        return -1;
    }

    @Override // defpackage.wnx
    public final List d(long j) {
        int iF = va20.f(this.c, j, false);
        if (iF != -1) {
            return (sfg) this.b.get(iF);
        }
        ofg ofgVar = sfg.c;
        return cqs.f;
    }

    @Override // defpackage.wnx
    public final long j(int i) {
        ln1.w(i < this.b.size());
        return this.c[i];
    }

    @Override // defpackage.wnx
    public final int k() {
        return this.b.size();
    }
}
