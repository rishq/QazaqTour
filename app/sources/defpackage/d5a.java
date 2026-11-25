package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d5a implements q6a {
    public final String a;
    public final ajv b;

    public d5a(String str, String str2) {
        this.a = d6e.m(str, str2 != null ? ".".concat(str2) : "");
        this.b = ajv.DEFAULT;
    }

    public ajv a() {
        return this.b;
    }

    @Override // defpackage.q6a
    public final String getKey() {
        return "emb.type";
    }

    @Override // defpackage.q6a
    public final String getValue() {
        return this.a;
    }
}
