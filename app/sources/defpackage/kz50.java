package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kz50 extends lpy implements Serializable {
    public final Pattern c;

    public kz50(Pattern pattern) {
        pattern.getClass();
        this.c = pattern;
    }

    public final jz50 e(CharSequence charSequence) {
        return new jz50(this.c.matcher(charSequence));
    }

    public final String toString() {
        return this.c.toString();
    }
}
