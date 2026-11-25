package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class oih implements yu9 {
    public final nih a;

    public oih(nih nihVar) {
        this.a = nihVar;
    }

    @Override // defpackage.yu9, defpackage.te1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final de20 a(o210 o210Var) {
        int[] iArr;
        Object[] objArr;
        nih nihVar = this.a;
        jgl jglVar = nihVar.b;
        igl iglVar = new igl(jglVar.e + 2);
        jgl jglVar2 = new jgl(jglVar.e);
        int[] iArr2 = jglVar.b;
        Object[] objArr2 = jglVar.c;
        long[] jArr = jglVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8;
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    int i4 = 0;
                    while (i4 < i3) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            int i6 = iArr2[i5];
                            mih mihVar = (mih) objArr2[i5];
                            iglVar.b(i6);
                            jglVar2.i(i6, new ce20((af1) o210Var.a.invoke(mihVar.a), mihVar.b));
                        }
                        j >>= i2;
                        i4++;
                        i2 = i2;
                        iArr2 = iArr2;
                        objArr2 = objArr2;
                    }
                    iArr = iArr2;
                    objArr = objArr2;
                    if (i3 != i2) {
                        break;
                    }
                } else {
                    iArr = iArr2;
                    objArr = objArr2;
                }
                if (i == length) {
                    break;
                }
                i++;
                iArr2 = iArr;
                objArr2 = objArr;
            }
        }
        if (!jglVar.a(0)) {
            iglVar.a();
        }
        if (!jglVar.a(nihVar.a)) {
            iglVar.b(nihVar.a);
        }
        iglVar.j();
        return new de20(iglVar, jglVar2, nihVar.a, wx9.d);
    }
}
