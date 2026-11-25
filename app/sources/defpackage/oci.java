package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class oci implements mwf {
    public static final oci b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LineWidthUnitValue.INITIAL");
        valueValueOf.getClass();
        b = new oci(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new oci(valueNullValue);
        new oci(new Value("pixels"));
        new oci(new Value("meters"));
    }

    public oci(Value value) {
        value.getClass();
        this.a = value;
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oci) && Intrinsics.f(this.a, ((oci) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LineWidthUnitValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
