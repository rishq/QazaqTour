package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n200 {
    public static final List a = iz4.j("closed", "private-property", "off-trail");

    public static final boolean a(g70 g70Var) {
        g70Var.getClass();
        return (((g70Var instanceof b70) && g70.b.contains(((b70) g70Var).g)) || Intrinsics.f(g70Var.b(), "default")) ? false : true;
    }
}
