package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w9i implements mwf {
    public static final w9i b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LineElevationReferenceValue.INITIAL");
        valueValueOf.getClass();
        b = new w9i(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new w9i(valueNullValue);
        new w9i(new Value("none"));
        new w9i(new Value("sea"));
        new w9i(new Value("ground"));
        new w9i(new Value("hd-road-markup"));
    }

    public w9i(Value value) {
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
        return (obj instanceof w9i) && Intrinsics.f(this.a, ((w9i) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LineElevationReferenceValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
