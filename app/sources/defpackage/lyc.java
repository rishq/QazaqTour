package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lyc implements mwf {
    public static final lyc b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("Filter.INITIAL");
        valueValueOf.getClass();
        b = new lyc(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new lyc(valueNullValue);
    }

    public lyc(Value value) {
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
        return (obj instanceof lyc) && Intrinsics.f(this.a, ((lyc) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("Filter(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public lyc(b5c b5cVar) {
        this((Value) b5cVar);
        b5cVar.getClass();
    }
}
