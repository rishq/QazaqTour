package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w6a {
    public static final Pattern a;

    static {
        Pattern patternCompile = Pattern.compile("[A-Za-z0-9-._~:/\\[\\]@!$&'()*+,;=]+");
        patternCompile.getClass();
        a = patternCompile;
    }

    public static String a(x4g x4gVar) {
        String strF = x4gVar.f();
        if (strF != null) {
            try {
                if (strF.length() != 0 && strF.length() <= 1024 && StandardCharsets.US_ASCII.newEncoder().canEncode(strF) && c.t(strF, "/", false) && a.matcher(strF).matches()) {
                    return x4gVar.c(strF);
                }
            } catch (Exception unused) {
                return x4gVar.d();
            }
        }
        return x4gVar.d();
    }
}
