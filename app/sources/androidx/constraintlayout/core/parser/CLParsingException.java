package androidx.constraintlayout.core.parser;

import defpackage.ms3;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class CLParsingException extends Exception {
    public final String b;
    public final String c;

    public CLParsingException(String str, ms3 ms3Var) {
        super(str);
        this.b = str;
        if (ms3Var != null) {
            this.c = ms3Var.n();
        } else {
            this.c = "unknown";
        }
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder("CLParsingException (");
        sb.append(hashCode());
        sb.append(") : ");
        sb.append(this.b + " (" + this.c + " at line 0)");
        return sb.toString();
    }
}
