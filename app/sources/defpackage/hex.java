package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.ColorTheme;
import com.mapbox.maps.StylePropertyValue;
import com.mapbox.maps.StylePropertyValueKind;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hex {
    public static final hex c;
    public final ColorTheme a;
    public final boolean b;

    static {
        Value valueNullValue = Value.nullValue();
        StylePropertyValueKind stylePropertyValueKind = StylePropertyValueKind.UNDEFINED;
        ColorTheme colorThemeValueOf = ColorTheme.valueOf(new StylePropertyValue(valueNullValue, stylePropertyValueKind));
        colorThemeValueOf.getClass();
        c = new hex(colorThemeValueOf, true);
        ColorTheme colorThemeValueOf2 = ColorTheme.valueOf(new StylePropertyValue(Value.nullValue(), stylePropertyValueKind));
        colorThemeValueOf2.getClass();
        new hex(colorThemeValueOf2, false);
    }

    public hex(ColorTheme colorTheme, boolean z) {
        colorTheme.getClass();
        this.a = colorTheme;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hex)) {
            return false;
        }
        hex hexVar = (hex) obj;
        return Intrinsics.f(this.a, hexVar.a) && this.b == hexVar.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StyleColorTheme(colorTheme=");
        sb.append(this.a);
        sb.append(", isStyleDefault=");
        return fbu.n(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
