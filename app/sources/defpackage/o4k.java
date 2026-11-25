package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o4k implements emv {
    public final String a;
    public final emv b;
    public final emv c;

    public o4k(String str, emv emvVar, emv emvVar2) {
        this.a = str;
        this.b = emvVar;
        this.c = emvVar2;
    }

    @Override // defpackage.emv
    public final al6 b() {
        return aex.w;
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
        return 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4k)) {
            return false;
        }
        o4k o4kVar = (o4k) obj;
        return this.a.equals(o4kVar.a) && this.b.equals(o4kVar.b) && this.c.equals(o4kVar.c);
    }

    @Override // defpackage.emv
    public final String f(int i) {
        uf30.y(i, this.a);
        return String.valueOf(i);
    }

    @Override // defpackage.emv
    public final List g(int i) {
        uf30.y(i, this.a);
        return y9a.b;
    }

    @Override // defpackage.emv
    public final emv h(int i) {
        uf30.y(i, this.a);
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        k530.f("Unreached");
        return null;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.emv
    public final String i() {
        return this.a;
    }

    @Override // defpackage.emv
    public final boolean j(int i) {
        uf30.y(i, this.a);
        return false;
    }

    public final String toString() {
        return this.a + CoreConstants.LEFT_PARENTHESIS_CHAR + this.b + ", " + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
