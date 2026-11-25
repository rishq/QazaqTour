package defpackage;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class jnv {
    public static final Regex a = new Regex("\\{%\\w+\\}");
    public static final Regex b = new Regex("\\*\\*");

    public static woy a(String str, y20 y20Var) {
        str.getClass();
        y20Var.getClass();
        zks zksVar = new zks();
        String strG = a.g(str, new suu((Object) y20Var, (Object) zksVar, (byte) 17));
        zks zksVar2 = new zks();
        zksVar2.b = true;
        String strG2 = b.g(strG, new igv(zksVar2, (byte) 1));
        if (zksVar.b || !zksVar2.b) {
            return null;
        }
        return dpy.h(strG2);
    }
}
