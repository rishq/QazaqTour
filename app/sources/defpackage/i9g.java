package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i9g implements mwf {
    public static final i9g b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("IconTranslateAnchorValue.INITIAL");
        valueValueOf.getClass();
        b = new i9g(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new i9g(valueNullValue);
        new i9g(new Value(b40.PRESENTATION_TYPE_MAP));
        new i9g(new Value("viewport"));
    }

    public i9g(Value value) {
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
        return (obj instanceof i9g) && Intrinsics.f(this.a, ((i9g) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("IconTranslateAnchorValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
