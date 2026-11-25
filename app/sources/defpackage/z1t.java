package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z1t extends b2t {
    @Override // defpackage.b2t
    public final String escape(String str) {
        str.getClass();
        return c.q(c.q(str, "<", "&lt;", false), ">", "&gt;", false);
    }
}
