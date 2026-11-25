package defpackage;

import java.text.Normalizer;
import java.util.Locale;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e5v {
    public static final Regex a = new Regex("\\p{M}+");

    public static final String a(String str) {
        String strNormalize = Normalizer.normalize(StringsKt.r0(str).toString(), Normalizer.Form.NFD);
        strNormalize.getClass();
        String lowerCase = a.replace(strNormalize, "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return lowerCase;
    }
}
