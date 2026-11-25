package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wbi implements mwf {
    public static final wbi b;
    public static final wbi c;
    public static final wbi d;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("LineJoinValue.INITIAL");
        valueValueOf.getClass();
        b = new wbi(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new wbi(valueNullValue);
        new wbi(new Value("bevel"));
        c = new wbi(new Value("round"));
        d = new wbi(new Value("miter"));
        new wbi(new Value("none"));
    }

    public wbi(Value value) {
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
        return (obj instanceof wbi) && Intrinsics.f(this.a, ((wbi) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("LineJoinValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
