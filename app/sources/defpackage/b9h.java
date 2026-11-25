package defpackage;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b9h {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final boolean j;
    public final boolean k;
    public final in4 l;
    public final boolean m;
    public final short n;

    /* JADX WARN: Multi-variable type inference failed */
    public b9h(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, String str, boolean z6, boolean z7, String str2, boolean z8, boolean z9, in4 in4Var, boolean z10, int i) {
        str.getClass();
        str2.getClass();
        in4Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = str;
        this.g = z6;
        this.h = z7;
        this.i = str2;
        this.j = z8;
        this.k = z9;
        this.l = in4Var;
        this.m = z10;
        this.n = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JsonConfiguration(encodeDefaults=");
        sb.append(this.a);
        sb.append(", ignoreUnknownKeys=");
        sb.append(this.b);
        sb.append(", isLenient=");
        sb.append(this.c);
        sb.append(", allowStructuredMapKeys=false, prettyPrint=");
        sb.append(this.d);
        sb.append(", explicitNulls=");
        sb.append(this.e);
        sb.append(", prettyPrintIndent='");
        sb.append(this.f);
        sb.append("', coerceInputValues=");
        sb.append(this.g);
        sb.append(", useArrayPolymorphism=");
        sb.append(this.h);
        sb.append(", classDiscriminator='");
        sb.append(this.i);
        sb.append("', allowSpecialFloatingPointValues=");
        sb.append(this.j);
        sb.append(", useAlternativeNames=");
        sb.append(this.k);
        sb.append(", namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=");
        sb.append(this.l);
        sb.append(", exceptionsWithDebugInfo=");
        sb.append(this.m);
        sb.append(", maxNestingDepth=");
        return rr4.p(sb, this.n, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
