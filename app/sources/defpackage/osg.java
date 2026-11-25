package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class osg implements Comparable, Serializable {
    public static final osg d = new osg(-31557014167219200L, 0);
    public static final osg e = new osg(31556889864403199L, 999999999);
    public final long b;
    public final int c;

    public osg(long j, int i) {
        this.b = j;
        this.c = i;
        if (-31557014167219200L > j || j >= 31556889864403200L) {
            k530.l("Instant exceeds minimum or maximum instant");
            throw null;
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        er4 er4Var = rsg.a;
        wsg wsgVar = new wsg();
        wsgVar.b = this.b;
        wsgVar.c = this.c;
        return wsgVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        osg osgVar = (osg) obj;
        osgVar.getClass();
        int iH = Intrinsics.h(this.b, osgVar.b);
        return iH != 0 ? iH : Intrinsics.g(this.c, osgVar.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof osg)) {
            return false;
        }
        osg osgVar = (osg) obj;
        return this.b == osgVar.b && this.c == osgVar.c;
    }

    public final int hashCode() {
        return (this.c * 51) + Long.hashCode(this.b);
    }

    public final String toString() {
        long j;
        int[] iArr;
        StringBuilder sb = new StringBuilder();
        long j2 = this.b;
        long j3 = j2 / 86400;
        if ((j2 ^ 86400) < 0 && j3 * 86400 != j2) {
            j3--;
        }
        long j4 = j2 % 86400;
        int i = (int) (j4 + (86400 & (((j4 ^ 86400) & ((-j4) | j4)) >> 63)));
        long j5 = 719468 + j3;
        if (j5 < 0) {
            long j6 = ((j3 + 719469) / 146097) - 1;
            j = j6 * 400;
            j5 += (-j6) * 146097;
        } else {
            j = 0;
        }
        long j7 = ((400 * j5) + 591) / 146097;
        long j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        if (j8 < 0) {
            j7--;
            j8 = j5 - ((j7 / 400) + (((j7 / 4) + (365 * j7)) - (j7 / 100)));
        }
        int i2 = (int) j8;
        int i3 = ((i2 * 5) + 2) / 153;
        int i4 = ((i3 + 2) % 12) + 1;
        int i5 = (i2 - (((i3 * 306) + 5) / 10)) + 1;
        int i6 = (int) (j7 + j + ((long) (i3 / 10)));
        int i7 = i / 3600;
        int i8 = i - (i7 * 3600);
        int i9 = i8 / 60;
        int i10 = i8 - (i9 * 60);
        int i11 = 0;
        if (Math.abs(i6) < 1000) {
            StringBuilder sb2 = new StringBuilder();
            if (i6 >= 0) {
                sb2.append(i6 + 10000);
                sb2.deleteCharAt(0).getClass();
            } else {
                sb2.append(i6 - 10000);
                sb2.deleteCharAt(1).getClass();
            }
            sb.append((CharSequence) sb2);
        } else {
            if (i6 >= 10000) {
                sb.append('+');
            }
            sb.append(i6);
        }
        sb.append(CoreConstants.DASH_CHAR);
        fos.w(sb, sb, i4);
        sb.append(CoreConstants.DASH_CHAR);
        fos.w(sb, sb, i5);
        sb.append('T');
        fos.w(sb, sb, i7);
        sb.append(CoreConstants.COLON_CHAR);
        fos.w(sb, sb, i9);
        sb.append(CoreConstants.COLON_CHAR);
        fos.w(sb, sb, i10);
        int i12 = this.c;
        if (i12 != 0) {
            sb.append(CoreConstants.DOT);
            while (true) {
                iArr = fos.f;
                int i13 = i11 + 1;
                if (i12 % iArr[i13] != 0) {
                    break;
                }
                i11 = i13;
            }
            int i14 = i11 - (i11 % 3);
            String strValueOf = String.valueOf((i12 / iArr[i14]) + iArr[9 - i14]);
            strValueOf.getClass();
            sb.append(strValueOf.substring(1));
        }
        sb.append('Z');
        return sb.toString();
    }
}
