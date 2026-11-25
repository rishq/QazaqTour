package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r8g implements mwf {
    public static final r8g b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("IconPitchAlignmentValue.INITIAL");
        valueValueOf.getClass();
        b = new r8g(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new r8g(valueNullValue);
        new r8g(new Value(b40.PRESENTATION_TYPE_MAP));
        new r8g(new Value("viewport"));
        new r8g(new Value("auto"));
    }

    public r8g(Value value) {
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
        return (obj instanceof r8g) && Intrinsics.f(this.a, ((r8g) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("IconPitchAlignmentValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
