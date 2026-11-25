package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ip20 implements mwf {
    public static final ip20 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("VisibilityValue.INITIAL");
        valueValueOf.getClass();
        b = new ip20(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new ip20(valueNullValue);
        new ip20(new Value("visible"));
        new ip20(new Value("none"));
    }

    public ip20(Value value) {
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
        return (obj instanceof ip20) && Intrinsics.f(this.a, ((ip20) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("VisibilityValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
