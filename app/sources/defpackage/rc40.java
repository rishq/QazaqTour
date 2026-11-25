package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class rc40 extends re40 {
    public final byte[] d;

    public rc40(byte[] bArr) {
        this.b = 0;
        bArr.getClass();
        this.d = bArr;
    }

    @Override // defpackage.re40
    public byte d(int i) {
        return this.d[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof re40) && k() == ((re40) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof rc40)) {
                return obj.equals(this);
            }
            rc40 rc40Var = (rc40) obj;
            int i = this.b;
            int i2 = rc40Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                int iK = k();
                if (iK > rc40Var.k()) {
                    vf30.d(iK, k());
                    return false;
                }
                if (iK > rc40Var.k()) {
                    k530.l(d6e.l("Ran off end of other: 0, ", iK, rc40Var.k(), ", "));
                    return false;
                }
                byte[] bArr = rc40Var.d;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iK) {
                    if (this.d[i3] == bArr[i4]) {
                        i3++;
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.re40
    public byte f(int i) {
        return this.d[i];
    }

    @Override // defpackage.re40
    public int k() {
        return this.d.length;
    }
}
