package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class owt extends sn6 {
    @Override // defpackage.sn6
    public final sn6 b(un6 un6Var, un6 un6Var2, un6 un6Var3, un6 un6Var4) {
        return new owt(un6Var, un6Var2, un6Var3, un6Var4);
    }

    @Override // defpackage.sn6
    public final p45 c(long j, float f, float f2, float f3, float f4, huh huhVar) {
        if (f + f2 + f3 + f4 == 0.0f) {
            return new jeo(cn1.e(0L, j));
        }
        zis zisVarE = cn1.e(0L, j);
        huh huhVar2 = huh.Ltr;
        float f5 = huhVar == huhVar2 ? f : f2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        float f6 = huhVar == huhVar2 ? f2 : f;
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        float f7 = huhVar == huhVar2 ? f3 : f4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L);
        float f8 = huhVar == huhVar2 ? f4 : f3;
        return new keo(new jwt(zisVarE.a, zisVarE.b, zisVarE.c, zisVarE.d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof owt)) {
            return false;
        }
        owt owtVar = (owt) obj;
        return Intrinsics.f(this.a, owtVar.a) && Intrinsics.f(this.b, owtVar.b) && Intrinsics.f(this.c, owtVar.c) && Intrinsics.f(this.d, owtVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
