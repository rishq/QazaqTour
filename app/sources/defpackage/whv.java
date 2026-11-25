package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class whv implements miv, Iterable, efh {
    public final nhl b;
    public fgk c;
    public boolean d;
    public boolean e;

    public whv() {
        long[] jArr = juu.a;
        this.b = new nhl();
    }

    @Override // defpackage.miv
    public final void d(liv livVar, Object obj) {
        boolean z = obj instanceof j7;
        nhl nhlVar = this.b;
        if (z && nhlVar.c(livVar)) {
            Object objG = nhlVar.g(livVar);
            objG.getClass();
            j7 j7Var = (j7) objG;
            j7 j7Var2 = (j7) obj;
            String str = j7Var2.a;
            if (str == null) {
                str = j7Var.a;
            }
            b4e b4eVar = j7Var2.b;
            if (b4eVar == null) {
                b4eVar = j7Var.b;
            }
            nhlVar.l(livVar, new j7(str, b4eVar));
        } else {
            nhlVar.l(livVar, obj);
        }
        livVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof whv)) {
            return false;
        }
        whv whvVar = (whv) obj;
        return this.b.equals(whvVar.b) && this.d == whvVar.d && this.e == whvVar.e;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0055 A[LOOP:0: B:5:0x001c->B:15:0x0055, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0058 A[EDGE_INSN: B:18:0x0058->B:16:0x0058 BREAK  A[LOOP:0: B:5:0x001c->B:15:0x0055], SYNTHETIC] */
    public final whv f() {
        whv whvVar = new whv();
        whvVar.d = this.d;
        whvVar.e = this.e;
        nhl nhlVar = this.b;
        Object[] objArr = nhlVar.b;
        Object[] objArr2 = nhlVar.c;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            whvVar.b.l(objArr[i4], objArr2[i4]);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return whvVar;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + jg3.b(this.b.hashCode() * 31, 31, this.d);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        fgk fgkVar = this.c;
        if (fgkVar == null) {
            fgkVar = new fgk(this.b);
            this.c = fgkVar;
        }
        return ((qra) fgkVar.entrySet()).iterator();
    }

    public final Object k(liv livVar) {
        Object objG = this.b.g(livVar);
        if (objG != null) {
            return objG;
        }
        lr6.l("Key not present: ", livVar, " - consider getOrElse or getOrNull");
        return null;
    }

    public final void l(whv whvVar) {
        nhl nhlVar = whvVar.b;
        Object[] objArr = nhlVar.b;
        Object[] objArr2 = nhlVar.c;
        long[] jArr = nhlVar.a;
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
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        liv livVar = (liv) obj;
                        nhl nhlVar2 = this.b;
                        Object objG = nhlVar2.g(livVar);
                        livVar.getClass();
                        Object objInvoke = livVar.b.invoke(objG, obj2);
                        if (objInvoke != null) {
                            nhlVar2.l(livVar, objInvoke);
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

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.d) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.e) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        nhl nhlVar = this.b;
        Object[] objArr = nhlVar.b;
        Object[] objArr2 = nhlVar.c;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((liv) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return doj.N(this) + "{ " + ((Object) sb) + " }";
    }
}
