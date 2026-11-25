package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class so {
    public static final so c = new so(new qo[0]);
    public static final qo d;
    public final int a;
    public final qo[] b;

    static {
        qo qoVar = new qo(-1, new int[0], new hqk[0], new long[0], new String[0], new ro[0]);
        int[] iArr = qoVar.d;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = qoVar.e;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        hqk[] hqkVarArr = (hqk[]) Arrays.copyOf(qoVar.c, 0);
        String[] strArr = (String[]) Arrays.copyOf(qoVar.f, 0);
        ro[] roVarArr = qoVar.g;
        d = new qo(0, iArrCopyOf, hqkVarArr, jArrCopyOf, strArr, (ro[]) Arrays.copyOf(roVarArr, Math.max(0, roVarArr.length)));
        va20.L(1);
        va20.L(2);
        va20.L(3);
        va20.L(4);
    }

    public so(qo[] qoVarArr) {
        this.a = qoVarArr.length;
        this.b = qoVarArr;
    }

    public final qo a(int i) {
        return i < 0 ? d : this.b[i];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || so.class != obj.getClass()) {
            return false;
        }
        so soVar = (so) obj;
        return this.a == soVar.a && Arrays.equals(this.b, soVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (((this.a * 29791) + 1) * 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[");
        int i = 0;
        while (true) {
            qo[] qoVarArr = this.b;
            if (i >= qoVarArr.length) {
                sb.append("])");
                return sb.toString();
            }
            sb.append("adGroup(timeUs=0, contentResumeOffsetUs=0, ads=[");
            qoVarArr[i].getClass();
            qoVarArr[i].getClass();
            for (int i2 = 0; i2 < qoVarArr[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = qoVarArr[i].d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(qoVarArr[i].e[i2]);
                sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                if (i2 < qoVarArr[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < qoVarArr.length - 1) {
                sb.append(", ");
            }
            i++;
        }
    }
}
