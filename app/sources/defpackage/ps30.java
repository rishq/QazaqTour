package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ps30 implements rs30 {
    public final oij a;
    public final oij b;
    public final long c;

    public ps30(long j, long[] jArr, long[] jArr2) {
        oij oijVar;
        oij oijVar2;
        int length = jArr.length;
        int length2 = jArr2.length;
        i150.d(length == length2);
        if (length2 <= 0 || jArr2[0] <= 0) {
            oijVar = new oij(length2, (byte) 1);
            this.a = oijVar;
            oijVar2 = new oij(length2, (byte) 1);
            this.b = oijVar2;
        } else {
            int i = length2 + 1;
            oijVar = new oij(i, (byte) 1);
            this.a = oijVar;
            oijVar2 = new oij(i, (byte) 1);
            this.b = oijVar2;
            oijVar.e(0L);
            oijVar2.e(0L);
        }
        oijVar.f(jArr);
        oijVar2.f(jArr2);
        this.c = j;
    }

    @Override // defpackage.rs30
    public final long b() {
        return this.c;
    }

    @Override // defpackage.rs30
    public final boolean h() {
        return this.b.a > 0;
    }

    @Override // defpackage.rs30
    public final qs30 j(long j) {
        oij oijVar = this.b;
        int i = oijVar.a;
        if (i == 0) {
            ss30 ss30Var = ss30.c;
            return new qs30(ss30Var, ss30Var);
        }
        int i2 = vi50.a;
        int i3 = i - 1;
        int i4 = 0;
        int i5 = 0;
        while (i5 <= i3) {
            int i6 = (i5 + i3) >>> 1;
            if (oijVar.d(i6) < j) {
                i5 = i6 + 1;
            } else {
                i3 = i6 - 1;
            }
        }
        int i7 = i3 + 1;
        if (i7 < oijVar.a && oijVar.d(i7) == j) {
            i4 = i7;
        } else if (i3 != -1) {
            i4 = i3;
        }
        long jD = oijVar.d(i4);
        oij oijVar2 = this.a;
        ss30 ss30Var2 = new ss30(jD, oijVar2.d(i4));
        if (jD == j || i4 == oijVar.a - 1) {
            return new qs30(ss30Var2, ss30Var2);
        }
        int i8 = i4 + 1;
        return new qs30(ss30Var2, new ss30(oijVar.d(i8), oijVar2.d(i8)));
    }
}
