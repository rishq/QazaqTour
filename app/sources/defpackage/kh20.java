package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kh20 implements vh8 {
    @Override // defpackage.vh8
    public final wh8 a(htw htwVar, dbo dboVar) {
        String str = htwVar.b;
        if (str == null || !c.t(str, "video/", false)) {
            return null;
        }
        return new lh20(htwVar.a, dboVar);
    }

    public final boolean equals(Object obj) {
        return obj instanceof kh20;
    }

    public final int hashCode() {
        return kh20.class.hashCode();
    }
}
