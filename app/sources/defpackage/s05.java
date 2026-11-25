package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s05 implements mwf {
    public static final s05 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("ColorValue.INITIAL");
        valueValueOf.getClass();
        b = new s05(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new s05(valueNullValue);
    }

    public s05(long j) {
        this.a = u84.R(new vz4(j));
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final vz4 b() {
        Value value = this.a;
        if (!(value.getContents() instanceof String)) {
            if (!(value instanceof b5c)) {
                return null;
            }
            Matcher matcher = Pattern.compile("\\[?\\s*rgba?\\s*,?\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\]").matcher(((b5c) value).toString());
            matcher.getClass();
            Integer numW = cn1.W(matcher);
            if (numW != null) {
                return new vz4(uq50.b(numW.intValue()));
            }
            return null;
        }
        Object contents = value.getContents();
        contents.getClass();
        Matcher matcher2 = Pattern.compile("rgba?\\s*\\(\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,\\s*(\\d+\\.?\\d*)\\s*,?\\s*(\\d+\\.?\\d*)?\\s*\\)").matcher((String) contents);
        matcher2.getClass();
        Integer numW2 = cn1.W(matcher2);
        if (numW2 != null) {
            return new vz4(uq50.b(numW2.intValue()));
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s05) && Intrinsics.f(this.a, ((s05) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("ColorValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public s05(Value value) {
        value.getClass();
        this.a = value;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s05(b5c b5cVar) {
        this((Value) b5cVar);
        b5cVar.getClass();
    }
}
