package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mci implements mwf {
    public static final mci b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LineTranslateAnchorValue.INITIAL");
        valueValueOf.getClass();
        b = new mci(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new mci(valueNullValue);
        new mci(new Value(b40.PRESENTATION_TYPE_MAP));
        new mci(new Value("viewport"));
    }

    public mci(Value value) {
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
        return (obj instanceof mci) && Intrinsics.f(this.a, ((mci) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LineTranslateAnchorValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
