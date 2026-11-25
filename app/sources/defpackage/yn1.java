package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yn1 {
    public static final HashSet a = muv.c(200, 202);
    public static final HashSet b = muv.c(503, 504, 429);
    public static wn1 c;
    public static List d;
    public static int e;

    public static final void a(String str, String str2, String str3) {
        ug5 ug5Var = ahj.d;
        ug5.q(ohj.APP_EVENTS, "CAPITransformerWebRequests", " \n\nCloudbridge Configured: \n================\ndatasetID: %s\nurl: %s\naccessKey: %s\n\n", str, str2, str3);
        c = new wn1(str, str2, str3);
        d = new ArrayList();
    }

    public static List b() {
        List list = d;
        if (list != null) {
            return list;
        }
        Intrinsics.l("transformedEvents");
        throw null;
    }

    public static final void c(e4f e4fVar) {
        try {
            y8c.c().execute(new a7(e4fVar, (byte) 7));
        } catch (Exception unused) {
        }
    }
}
