package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gi8 {
    public static final List a = a.c("password");

    public static final String a(hk8 hk8Var) {
        boolean zIsEmpty = hk8Var.getParams().isEmpty();
        if (!zIsEmpty) {
            return CollectionsKt.b0(hk8Var.getParams().entrySet(), ", ", "{", "}", new xb8((byte) 22), 24);
        }
        if (zIsEmpty) {
            return "";
        }
        k530.a();
        return null;
    }

    public static final String b(String str) {
        for (String str2 : a) {
            str = new Regex(d6e.m(str2, "=[^\\s&]*")).replace(str, str2 + "=[REDACTED]]");
        }
        return str;
    }
}
