package defpackage;

import android.text.TextUtils;
import androidx.media3.common.a;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gbz {
    public final int a;
    public final String b;
    public final int c;
    public final a[] d;
    public int e;

    static {
        va20.L(0);
        va20.L(1);
    }

    public gbz(String str, a... aVarArr) {
        ln1.w(aVarArr.length > 0);
        this.b = str;
        this.d = aVarArr;
        this.a = aVarArr.length;
        String str2 = aVarArr[0].p;
        this.c = TextUtils.isEmpty(str2) ? b4l.h(aVarArr[0].o) : b4l.h(str2);
        String str3 = aVarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = aVarArr[0].f | 16384;
        for (int i2 = 1; i2 < aVarArr.length; i2++) {
            String str4 = aVarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", i2, aVarArr[0].d, aVarArr[i2].d);
                return;
            } else {
                if (i != (aVarArr[i2].f | 16384)) {
                    b("role flags", i2, Integer.toBinaryString(aVarArr[0].f), Integer.toBinaryString(aVarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder sbW = rr4.w("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        sbW.append(str3);
        sbW.append("' (track ");
        sbW.append(i);
        sbW.append(")");
        sm30.u("TrackGroup", "", new IllegalStateException(sbW.toString()));
    }

    public final int a(a aVar) {
        int i = 0;
        while (true) {
            a[] aVarArr = this.d;
            if (i >= aVarArr.length) {
                return -1;
            }
            if (aVar == aVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gbz.class == obj.getClass()) {
            gbz gbzVar = (gbz) obj;
            if (this.b.equals(gbzVar.b) && Arrays.equals(this.d, gbzVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.d) + fbu.a(527, 31, this.b);
        this.e = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
