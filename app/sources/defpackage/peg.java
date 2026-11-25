package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class peg {
    public static final peg c;
    public final Value a;
    public final uex b;

    static {
        Value valueValueOf = Value.valueOf("ImageValue.INITIAL");
        valueValueOf.getClass();
        c = new peg(valueValueOf, null);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new peg(valueNullValue, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public peg(uex uexVar) {
        this(new Value(uexVar.a), uexVar);
        uexVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof peg)) {
            return false;
        }
        peg pegVar = (peg) obj;
        return Intrinsics.f(this.a, pegVar.a) && Intrinsics.f(this.b, pegVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        uex uexVar = this.b;
        return iHashCode + (uexVar == null ? 0 : uexVar.hashCode());
    }

    public final String toString() {
        return "ImageValue(value=" + this.a + ", styleImage=" + this.b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public peg(Value value, uex uexVar) {
        value.getClass();
        this.a = value;
        this.b = uexVar;
    }
}
