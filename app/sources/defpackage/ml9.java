package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ml9 implements mwf {
    public static final ml9 b;
    public final Value a;

    static {
        Value valueValueOf = Value.valueOf("DoubleListValue.INITIAL");
        valueValueOf.getClass();
        b = new ml9(valueValueOf);
        Value valueNullValue = Value.nullValue();
        valueNullValue.getClass();
        new ml9(valueNullValue);
    }

    public ml9(List list) {
        list.getClass();
        this.a = u84.R(list);
    }

    @Override // defpackage.mwf
    public final boolean a() {
        return this != b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ml9) && Intrinsics.f(this.a, ((ml9) obj).a);
    }

    @Override // defpackage.mwf
    public final Value getValue() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jg3.g(new StringBuilder("DoubleListValue(value="), this.a, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }

    public ml9(Value value) {
        value.getClass();
        this.a = value;
    }
}
