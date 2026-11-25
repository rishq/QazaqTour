package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u8i extends bl20 {
    public final jgl c;

    public u8i() {
        jgl jglVar = lug.a;
        this.c = new jgl();
    }

    @Override // defpackage.bl20
    public final void A6() {
        jgl jglVar = this.c;
        int[] iArr = jglVar.b;
        Object[] objArr = jglVar.c;
        long[] jArr = jglVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        int i5 = iArr[i4];
                        ygl yglVar = (ygl) objArr[i4];
                        Object[] objArr2 = yglVar.a;
                        int i6 = yglVar.b;
                        for (int i7 = 0; i7 < i6; i7++) {
                            t8i t8iVar = (t8i) objArr2[i7];
                            f74 f74Var = t8iVar.d;
                            if (f74Var != null) {
                                f74Var.cancel();
                            }
                            t8iVar.d = null;
                            goj gojVar = (goj) t8iVar.a.c;
                            gojVar.c = true;
                            gojVar.b = false;
                            gojVar.a();
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final t8i B6(int i) {
        Object obj;
        jgl jglVar = this.c;
        Object objB = jglVar.b(i);
        if (objB == null) {
            objB = new ygl(1);
            jglVar.i(i, objB);
        }
        ygl yglVar = (ygl) objB;
        Object[] objArr = yglVar.a;
        int i2 = yglVar.b;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                obj = null;
                break;
            }
            obj = objArr[i3];
            if (!((t8i) obj).c) {
                break;
            }
            i3++;
        }
        t8i t8iVar = (t8i) obj;
        if (t8iVar == null) {
            t8iVar = new t8i();
            yglVar.a(t8iVar);
        }
        t8iVar.c = true;
        return t8iVar;
    }
}
