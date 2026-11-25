package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mhv {
    public static final /* synthetic */ dgh[] b = {new khl(mhv.class, "timestamp", "getTimestamp()Ljava/lang/String;", 0)};
    public final v0s a;

    public mhv(ozq ozqVar) {
        ozqVar.getClass();
        this.a = ozqVar.c(lhv.b, "", kzq.Apply);
    }

    public final boolean a() {
        return c.t((String) this.a.getValue(this, b[0]), "local-", false);
    }

    public final void b(String str) {
        this.a.setValue(this, b[0], str);
    }
}
