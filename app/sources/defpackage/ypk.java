package defpackage;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ypk {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("yyyyMMdd'T'HHmmss[.SSS]'Z'");

    public static final Instant a(String str) {
        Instant instant;
        String string;
        Object fctVar;
        if (str == null || (string = StringsKt.r0(str).toString()) == null) {
            instant = null;
        } else {
            try {
                ect ectVar = gct.c;
                fctVar = LocalDateTime.parse(string, a).toInstant(ZoneOffset.UTC);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            instant = (Instant) fctVar;
        }
        if (instant != null && instant.compareTo(Instant.EPOCH) > 0) {
            return instant;
        }
        return null;
    }
}
