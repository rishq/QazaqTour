package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eps implements Serializable {
    public static final dps d = new dps(null);
    public final String b;
    public final int c;

    public eps(String str, int i) {
        str.getClass();
        this.b = str;
        this.c = i;
    }

    private final Object readResolve() {
        Pattern patternCompile = Pattern.compile(this.b, this.c);
        patternCompile.getClass();
        return new Regex(patternCompile);
    }
}
