package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h9g implements mwf {
    public static final h9g b;
    public static final h9g c;
    public static final h9g d;
    public static final h9g e;
    public static final h9g f;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("IconTextFitValue.INITIAL");
        valueValueOf.getClass();
        b = new h9g(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new h9g(valueNullValue);
        c = new h9g(new Value("none"));
        d = new h9g(new Value("width"));
        e = new h9g(new Value("height"));
        f = new h9g(new Value("both"));
    }

    public h9g(Value value) {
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
        return (obj instanceof h9g) && Intrinsics.f(this.a, ((h9g) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("IconTextFitValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
