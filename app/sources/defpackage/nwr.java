package defpackage;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nwr extends dwv {
    public final List c;
    public final List d;
    public final long e;
    public final float f;

    public nwr(List list, ArrayList arrayList, long j, float f) {
        this.c = list;
        this.d = arrayList;
        this.e = j;
        this.f = f;
    }

    @Override // defpackage.dwv
    public final Shader b(long j) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        long j2 = this.e;
        if ((9223372034707292159L & j2) == 9205357640488583168L) {
            long jY = o41.y(j);
            fIntBitsToFloat = Float.intBitsToFloat((int) (jY >> 32));
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (jY & 4294967295L));
        } else {
            int i = (int) (j2 >> 32);
            if (Float.intBitsToFloat(i) == Float.POSITIVE_INFINITY) {
                i = (int) (j >> 32);
            }
            fIntBitsToFloat = Float.intBitsToFloat(i);
            int i2 = (int) (j2 & 4294967295L);
            if (Float.intBitsToFloat(i2) == Float.POSITIVE_INFINITY) {
                i2 = (int) (j & 4294967295L);
            }
            fIntBitsToFloat2 = Float.intBitsToFloat(i2);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        float fD = this.f;
        if (fD == Float.POSITIVE_INFINITY) {
            fD = bhw.d(j) / 2.0f;
        }
        float f = fD;
        List list = this.c;
        List list2 = this.d;
        yg8.h0(list, list2);
        return new RadialGradient(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)), f, yg8.O(list), yg8.P(list2, list), hzg.X(0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nwr)) {
            return false;
        }
        nwr nwrVar = (nwr) obj;
        return Intrinsics.f(this.c, nwrVar.c) && Intrinsics.f(this.d, nwrVar.d) && z1o.d(this.e, nwrVar.e) && this.f == nwrVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        List list = this.d;
        return Integer.hashCode(0) + h18.b(u.b((iHashCode + (list != null ? list.hashCode() : 0)) * 31, 31, this.e), this.f, 31);
    }

    public final String toString() {
        String str;
        long j = this.e;
        if ((9223372034707292159L & j) != 9205357640488583168L) {
            str = "center=" + ((Object) z1o.k(j)) + ", ";
        } else {
            str = "";
        }
        float f = this.f;
        return "RadialGradient(colors=" + this.c + ", stops=" + this.d + ", " + str + ((Float.floatToRawIntBits(f) & Integer.MAX_VALUE) < 2139095040 ? u.i("radius=", f, ", ") : "") + "tileMode=" + ((Object) wsy.f(0)) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
