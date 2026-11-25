package defpackage;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.TypedValue;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class fa1 {
    public final XmlPullParser a;
    public int b = 0;
    public final wp c;

    public fa1(XmlResourceParser xmlResourceParser) {
        this.a = xmlResourceParser;
        wp wpVar = new wp();
        wpVar.b = new float[64];
        this.c = wpVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    public final ih3 a(TypedArray typedArray, Resources.Theme theme, String str, int i) {
        ih3 ih3Var;
        Object obj = null;
        int i2 = 0;
        if (koy.c(this.a, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i3 = typedValue.type;
            if (i3 < 28 || i3 > 31) {
                try {
                    ih3Var = ih3.g(typedArray.getResources(), typedArray.getResourceId(i, 0), theme);
                } catch (Exception e) {
                    Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                    ih3Var = null;
                }
                if (ih3Var == null) {
                    ih3Var = new ih3(i2, obj);
                }
            } else {
                ih3Var = new ih3(typedValue.data, obj);
            }
        } else {
            ih3Var = new ih3(i2, obj);
        }
        c(typedArray.getChangingConfigurations());
        return ih3Var;
    }

    public final float b(TypedArray typedArray, String str, int i, float f) {
        if (koy.c(this.a, str)) {
            f = typedArray.getFloat(i, f);
        }
        c(typedArray.getChangingConfigurations());
        return f;
    }

    public final void c(int i) {
        this.b = i | this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa1)) {
            return false;
        }
        fa1 fa1Var = (fa1) obj;
        return Intrinsics.f(this.a, fa1Var.a) && this.b == fa1Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidVectorParser(xmlParser=");
        sb.append(this.a);
        sb.append(", config=");
        return rr4.p(sb, this.b, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
