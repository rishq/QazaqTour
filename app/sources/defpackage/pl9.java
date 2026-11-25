package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pl9 implements mwf {
    public static final pl9 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("DoubleRangeValue.INITIAL");
        valueValueOf.getClass();
        b = new pl9(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new pl9(valueNullValue);
    }

    public pl9(double d, double d2) {
        this.a = u84.R(iz4.j(Double.valueOf(d), Double.valueOf(d2)));
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pl9) && Intrinsics.f(this.a, ((pl9) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("DoubleRangeValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public pl9(Value value) {
        value.getClass();
        this.a = value;
    }
}
