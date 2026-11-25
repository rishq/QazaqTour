package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iig implements vav {
    public final oij a;
    public final oij b;
    public long c;

    public iig(long j, long[] jArr, long[] jArr2) {
        oij oijVar;
        oij oijVar2;
        ln1.w(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            oijVar = new oij(length, (byte) 0);
            this.a = oijVar;
            oijVar2 = new oij(length, (byte) 0);
            this.b = oijVar2;
        } else {
            int i = length + 1;
            oijVar = new oij(i, (byte) 0);
            this.a = oijVar;
            oijVar2 = new oij(i, (byte) 0);
            this.b = oijVar2;
            oijVar.a(0L);
            oijVar2.a(0L);
        }
        oijVar.b(jArr);
        oijVar2.b(jArr2);
        this.c = j;
    }

    @Override // defpackage.vav
    public final uav b(long j) {
        oij oijVar = this.b;
        if (oijVar.a == 0) {
            xav xavVar = xav.c;
            return new uav(xavVar, xavVar);
        }
        int iC = va20.c(oijVar, j);
        long jC = oijVar.c(iC);
        oij oijVar2 = this.a;
        xav xavVar2 = new xav(jC, oijVar2.c(iC));
        if (jC == j || iC == oijVar.a - 1) {
            return new uav(xavVar2, xavVar2);
        }
        int i = iC + 1;
        return new uav(xavVar2, new xav(oijVar.c(i), oijVar2.c(i)));
    }

    @Override // defpackage.vav
    public final boolean d() {
        return this.b.a > 0;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.c;
    }
}
