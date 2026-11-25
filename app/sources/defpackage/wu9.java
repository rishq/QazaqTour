package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.util.date.GMTDateParser;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wu9 implements Comparable {
    public static final vu9 c = new vu9(null);
    public static final long d = bb20.D(4611686018427387903L);
    public static final long e = bb20.D(-4611686018427387903L);
    public static final long f = 9223372036854759646L;
    public final long b;

    public /* synthetic */ wu9(long j) {
        this.b = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jF = bb20.f(j, j3);
        if (-4611686018426L > jF || jF >= 4611686018427L) {
            return bb20.D(jF);
        }
        return bb20.F((jF * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        sb.append(i);
        if (i2 != 0) {
            sb.append(CoreConstants.DOT);
            String strX = StringsKt.X(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = strX.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (strX.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) strX, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strX, 0, i6);
            }
        }
        sb.append(str);
    }

    public static int c(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.h(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i : i;
    }

    public static final boolean d(long j, long j2) {
        return j == j2;
    }

    public static final int e(long j) {
        if (k(j)) {
            return 0;
        }
        return (int) (q(j, cv9.HOURS) % 24);
    }

    public static final long f(long j) {
        return ((((int) j) & 1) != 1 || k(j)) ? q(j, cv9.MILLISECONDS) : j >> 1;
    }

    public static final int g(long j) {
        if (k(j)) {
            return 0;
        }
        return (int) (q(j, cv9.MINUTES) % 60);
    }

    public static final int h(long j) {
        if (k(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % 1000000000);
    }

    public static final int i(long j) {
        if (k(j)) {
            return 0;
        }
        return (int) (q(j, cv9.SECONDS) % 60);
    }

    public static final cv9 j(long j) {
        return (((int) j) & 1) == 0 ? cv9.NANOSECONDS : cv9.MILLISECONDS;
    }

    public static final boolean k(long j) {
        return j == d || j == e;
    }

    public static final boolean l(long j) {
        return j > 0;
    }

    public static final long m(long j, long j2) {
        return n(j, s(j2));
    }

    public static final long n(long j, long j2) {
        int i = ((int) j) & 1;
        if (i != (((int) j2) & 1)) {
            return i == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? bb20.D(j3 / 1000000) : bb20.F(j3);
        }
        long jF = bb20.f(j >> 1, j2 >> 1);
        if (jF != 9223372036854759646L) {
            return (jF == 4611686018427387903L || jF == -4611686018427387903L) ? bb20.D(jF) : bb20.E(jF);
        }
        k530.l("Summing infinite durations of different signs yields an undefined result.");
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a1, code lost:
    
        if ((java.lang.Integer.signum(r20) * java.lang.Long.signum(r6)) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
    
        if ((java.lang.Integer.signum(r20) * java.lang.Long.signum(r6)) > 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        return defpackage.wu9.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c8, code lost:
    
        return defpackage.wu9.e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long o(int r20, long r21) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wu9.o(int, long):long");
    }

    public static final double p(long j, cv9 cv9Var) {
        cv9Var.getClass();
        if (j == d) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == e) {
            return Double.NEGATIVE_INFINITY;
        }
        return dv9.a(j >> 1, j(j), cv9Var);
    }

    public static final long q(long j, cv9 cv9Var) {
        cv9Var.getClass();
        if (j == d) {
            return Long.MAX_VALUE;
        }
        if (j == e) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        cv9 cv9VarJ = j(j);
        cv9VarJ.getClass();
        return cv9Var.getTimeUnit$kotlin_stdlib().convert(j2, cv9VarJ.getTimeUnit$kotlin_stdlib());
    }

    public static String r(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == d) {
            return "Infinity";
        }
        if (j == e) {
            return "-Infinity";
        }
        int i = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append(CoreConstants.DASH_CHAR);
        }
        if (j < 0) {
            j = s(j);
        }
        long jQ = q(j, cv9.DAYS);
        int iE = e(j);
        int iG = g(j);
        int i2 = i(j);
        int iH = h(j);
        boolean z2 = jQ != 0;
        boolean z3 = iE != 0;
        boolean z4 = iG != 0;
        boolean z5 = (i2 == 0 && iH == 0) ? false : true;
        if (z2) {
            sb.append(jQ);
            sb.append(GMTDateParser.DAY_OF_MONTH);
            i = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iE);
            sb.append(GMTDateParser.HOURS);
            i = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(iG);
            sb.append(GMTDateParser.MINUTES);
            i = i4;
        }
        if (z5) {
            int i5 = i + 1;
            if (i > 0) {
                sb.append(' ');
            }
            if (i2 != 0 || z2 || z3 || z4) {
                b(sb, i2, iH, 9, "s", false);
            } else if (iH >= 1000000) {
                b(sb, iH / 1000000, iH % 1000000, 6, "ms", false);
            } else if (iH >= 1000) {
                b(sb, iH / 1000, iH % 1000, 3, "us", false);
            } else {
                sb.append(iH);
                sb.append("ns");
            }
            i = i5;
        }
        if (z && i > 1) {
            sb.insert(1, CoreConstants.LEFT_PARENTHESIS_CHAR).append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        return sb.toString();
    }

    public static final long s(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        c.getClass();
        int i = zu9.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.b, ((wu9) obj).b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wu9) {
            return this.b == ((wu9) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return r(this.b);
    }
}
