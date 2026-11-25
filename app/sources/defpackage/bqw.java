package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class bqw implements Iterable, efh {
    public static final bqw f = new bqw(0, 0, null, 0);
    public final long b;
    public final long c;
    public final long d;
    public final long[] e;

    public bqw(long j, long j2, long[] jArr, long j3) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = jArr;
    }

    public final bqw d(bqw bqwVar) {
        long[] jArr;
        bqw bqwVarF = this;
        bqw bqwVar2 = f;
        if (bqwVar == bqwVar2) {
            return bqwVarF;
        }
        if (bqwVarF == bqwVar2) {
            return bqwVar2;
        }
        long j = bqwVar.d;
        long j2 = bqwVar.d;
        long[] jArr2 = bqwVar.e;
        long j3 = bqwVar.c;
        long j4 = bqwVar.b;
        long j5 = bqwVarF.d;
        if (j == j5 && jArr2 == (jArr = bqwVarF.e)) {
            return new bqw(bqwVarF.b & (~j4), bqwVarF.c & (~j3), jArr, j5);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                bqwVarF = bqwVarF.f(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    bqwVarF = bqwVarF.f(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    bqwVarF = bqwVarF.f(((long) i2) + j2 + 64);
                }
            }
        }
        return bqwVarF;
    }

    public final bqw f(long j) {
        long[] jArr;
        int iO;
        long j2 = j - this.d;
        if (Intrinsics.h(j2, 0L) >= 0 && Intrinsics.h(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.c;
            if ((j4 & j3) != 0) {
                return new bqw(this.b, j4 & (~j3), this.e, this.d);
            }
        } else if (Intrinsics.h(j2, 64L) >= 0 && Intrinsics.h(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.b;
            if ((j6 & j5) != 0) {
                return new bqw(j6 & (~j5), this.c, this.e, this.d);
            }
        } else if (Intrinsics.h(j2, 0L) < 0 && (jArr = this.e) != null && (iO = b3j.o(jArr, j)) >= 0) {
            return new bqw(this.b, this.c, b3j.T(iO, jArr), this.d);
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return slv.a(new aqw(this, null));
    }

    public final boolean k(long j) {
        long[] jArr;
        long j2 = j - this.d;
        if (Intrinsics.h(j2, 0L) >= 0 && Intrinsics.h(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.c) != 0;
        }
        if (Intrinsics.h(j2, 64L) < 0 || Intrinsics.h(j2, 128L) >= 0) {
            return Intrinsics.h(j2, 0L) <= 0 && (jArr = this.e) != null && b3j.o(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.b) != 0;
    }

    public final bqw l(bqw bqwVar) {
        bqw bqwVarN;
        long[] jArr;
        bqw bqwVarN2 = this;
        bqw bqwVar2 = f;
        if (bqwVar == bqwVar2) {
            return bqwVarN2;
        }
        if (bqwVarN2 == bqwVar2) {
            return bqwVar;
        }
        long j = bqwVar.d;
        long j2 = bqwVar.d;
        long[] jArr2 = bqwVar.e;
        long j3 = bqwVar.c;
        long j4 = bqwVar.b;
        long j5 = bqwVarN2.d;
        long j6 = bqwVarN2.c;
        long j7 = bqwVarN2.b;
        if (j == j5 && jArr2 == (jArr = bqwVarN2.e)) {
            return new bqw(j7 | j4, j6 | j3, jArr, j5);
        }
        int i = 0;
        long[] jArr3 = bqwVarN2.e;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    bqwVarN2 = bqwVarN2.n(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        bqwVarN2 = bqwVarN2.n(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        bqwVarN2 = bqwVarN2.n(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return bqwVarN2;
        }
        if (jArr3 != null) {
            bqwVarN = bqwVar;
            for (long j9 : jArr3) {
                bqwVarN = bqwVarN.n(j9);
            }
        } else {
            bqwVarN = bqwVar;
        }
        long j10 = bqwVarN2.d;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    bqwVarN = bqwVarN.n(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    bqwVarN = bqwVarN.n(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return bqwVarN;
    }

    public final bqw n(long j) {
        long j2;
        long j3;
        long[] jArrV;
        int i;
        long j4 = this.d;
        long j5 = j - j4;
        long j6 = 0;
        int iH = Intrinsics.h(j5, 0L);
        long j7 = this.c;
        if (iH < 0 || Intrinsics.h(j5, 64L) >= 0) {
            int iH2 = Intrinsics.h(j5, 64L);
            long j8 = this.b;
            int i2 = 64;
            if (iH2 < 0 || Intrinsics.h(j5, 128L) >= 0) {
                int iH3 = Intrinsics.h(j5, 128L);
                long[] jArr = this.e;
                if (iH3 >= 0) {
                    if (!k(j)) {
                        long j9 = ((j + 1) / 64) * 64;
                        if (Intrinsics.h(j9, 0L) < 0) {
                            j9 = 9223372036854775680L;
                        }
                        ecf ecfVar = null;
                        long j10 = j8;
                        while (true) {
                            if (Intrinsics.h(j4, j9) >= 0) {
                                j2 = j4;
                                j3 = j7;
                                break;
                            }
                            if (j7 != j6) {
                                if (ecfVar == null) {
                                    ecfVar = new ecf(jArr);
                                }
                                i = i2;
                                int i3 = 0;
                                while (i3 < i) {
                                    long j11 = j6;
                                    if ((j7 & (1 << i3)) != j6) {
                                        ecfVar.a(((long) i3) + j4);
                                    }
                                    i3++;
                                    j6 = j11;
                                }
                            } else {
                                i = i2;
                            }
                            long j12 = j6;
                            if (j10 == j12) {
                                j2 = j9;
                                j3 = j12;
                                break;
                            }
                            j4 += 64;
                            j6 = j12;
                            j7 = j10;
                            i2 = i;
                            j10 = j6;
                        }
                        return new bqw(j10, j3, (ecfVar == null || (jArrV = ecfVar.v()) == null) ? jArr : jArrV, j2).n(j);
                    }
                } else {
                    if (jArr == null) {
                        return new bqw(this.b, this.c, new long[]{j}, this.d);
                    }
                    int iO = b3j.o(jArr, j);
                    if (iO < 0) {
                        return new bqw(this.b, this.c, b3j.S(jArr, -(iO + 1), j), this.d);
                    }
                }
            } else {
                long j13 = 1 << (((int) j5) - 64);
                if ((j8 & j13) == 0) {
                    return new bqw(j8 | j13, this.c, this.e, this.d);
                }
            }
        } else {
            long j14 = 1 << ((int) j5);
            if ((j7 & j14) == 0) {
                return new bqw(this.b, j7 | j14, this.e, this.d);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(jz4.q(10, this));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
