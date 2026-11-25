package defpackage;

import android.view.textclassifier.TextClassification;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iiy {
    public final CharSequence a;
    public final long b;
    public final TextClassification c;

    public iiy(CharSequence charSequence, long j, TextClassification textClassification) {
        this.a = charSequence;
        this.b = j;
        this.c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iiy)) {
            return false;
        }
        iiy iiyVar = (iiy) obj;
        return Intrinsics.f(this.a, iiyVar.a) && tny.b(this.b, iiyVar.b) && Intrinsics.f(this.c, iiyVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = tny.c;
        return this.c.hashCode() + u.b(iHashCode, 31, this.b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.a) + ", selection=" + ((Object) tny.h(this.b)) + ", textClassification=" + this.c + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
