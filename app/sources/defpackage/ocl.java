package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ocl implements vav {
    public final long a;
    public final pcl[] b;
    public final int c;

    public ocl(long j, pcl[] pclVarArr, int i) {
        this.a = j;
        this.b = pclVarArr;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0097  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x009c A[SYNTHETIC] */
    @Override // defpackage.vav
    public final uav b(long j) {
        long j2;
        long j3;
        long jMin;
        long j4;
        int i;
        long jMin2;
        uez uezVar;
        long[] jArr;
        int iA;
        int iA2;
        int iB;
        pcl[] pclVarArr = this.b;
        int length = pclVarArr.length;
        xav xavVar = xav.c;
        if (length == 0) {
            return new uav(xavVar, xavVar);
        }
        int i2 = this.c;
        if (i2 != -1) {
            uez uezVar2 = pclVarArr[i2].b;
            int iA3 = uezVar2.a(j);
            if (iA3 == -1) {
                iA3 = uezVar2.b(j);
            }
            long[] jArr2 = uezVar2.c;
            long[] jArr3 = uezVar2.f;
            if (iA3 == -1) {
                return new uav(xavVar, xavVar);
            }
            j3 = jArr3[iA3];
            j2 = jArr2[iA3];
            if (j3 < j && iA3 < uezVar2.b - 1 && (iB = uezVar2.b(j)) != -1 && iB != iA3) {
                j4 = jArr3[iB];
                jMin = jArr2[iB];
            }
            jMin2 = j2;
            for (i = 0; i < pclVarArr.length; i++) {
                if (i != i2) {
                    uezVar = pclVarArr[i].b;
                    jArr = uezVar.c;
                    iA = uezVar.a(j3);
                    if (iA == -1) {
                        iA = uezVar.b(j3);
                    }
                    if (iA != -1) {
                        jMin2 = Math.min(jArr[iA], jMin2);
                    }
                    if (j4 == -9223372036854775807L) {
                        iA2 = uezVar.a(j4);
                        if (iA2 == -1) {
                            iA2 = uezVar.b(j4);
                        }
                        if (iA2 == -1) {
                            jMin = Math.min(jArr[iA2], jMin);
                        }
                    }
                }
            }
            xav xavVar2 = new xav(j3, jMin2);
            return j4 == -9223372036854775807L ? new uav(xavVar2, xavVar2) : new uav(xavVar2, new xav(j4, jMin));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jMin = -1;
        j4 = -9223372036854775807L;
        jMin2 = j2;
        while (i < pclVarArr.length) {
            if (i != i2) {
                uezVar = pclVarArr[i].b;
                jArr = uezVar.c;
                iA = uezVar.a(j3);
                if (iA == -1) {
                    iA = uezVar.b(j3);
                }
                if (iA != -1) {
                    jMin2 = Math.min(jArr[iA], jMin2);
                }
                if (j4 == -9223372036854775807L) {
                    iA2 = uezVar.a(j4);
                    if (iA2 == -1) {
                        iA2 = uezVar.b(j4);
                    }
                    if (iA2 == -1) {
                        jMin = Math.min(jArr[iA2], jMin);
                    }
                }
            }
        }
        xav xavVar3 = new xav(j3, jMin2);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // defpackage.vav
    public final boolean d() {
        return true;
    }

    @Override // defpackage.vav
    public final long g() {
        return this.a;
    }
}
