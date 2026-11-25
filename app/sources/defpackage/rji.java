package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class rji implements emv {
    public final emv a;

    public rji(emv emvVar) {
        this.a = emvVar;
    }

    @Override // defpackage.emv
    public final al6 b() {
        return aex.v;
    }

    @Override // defpackage.emv
    public final int d(String str) {
        str.getClass();
        Integer intOrNull = StringsKt.toIntOrNull(str);
        if (intOrNull == null) {
            return -3;
        }
        if (intOrNull.intValue() < 0) {
            intOrNull = null;
        }
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return -3;
    }

    @Override // defpackage.emv
    public final int e() {
        return 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rji)) {
            return false;
        }
        rji rjiVar = (rji) obj;
        return Intrinsics.f(this.a, rjiVar.a) && Intrinsics.f(i(), rjiVar.i());
    }

    @Override // defpackage.emv
    public final String f(int i) {
        uf30.y(i, i());
        return String.valueOf(i);
    }

    @Override // defpackage.emv
    public final List g(int i) {
        uf30.y(i, i());
        return y9a.b;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        uf30.y(i, i());
        return this.a;
    }

    public final int hashCode() {
        return i().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        uf30.y(i, i());
        return false;
    }

    public final String toString() {
        return i() + CoreConstants.LEFT_PARENTHESIS_CHAR + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
