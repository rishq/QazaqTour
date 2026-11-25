package defpackage;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ob60 {
    public final HashMap a;
    public final HashMap b;

    public /* synthetic */ ob60(g620 g620Var) {
        this.a = new HashMap((HashMap) g620Var.c);
        this.b = new HashMap((HashMap) g620Var.d);
    }

    public final Object a(ze50 ze50Var, Class cls) {
        nb60 nb60Var = new nb60(ze50Var.getClass(), cls);
        HashMap map = this.a;
        if (map.containsKey(nb60Var)) {
            return ((lb60) map.get(nb60Var)).c.f(ze50Var);
        }
        throw new GeneralSecurityException(d6e.B("No PrimitiveConstructor for ", nb60Var.toString(), " available"));
    }
}
