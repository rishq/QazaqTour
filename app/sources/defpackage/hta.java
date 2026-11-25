package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class hta implements q6a {
    public final /* synthetic */ byte a;
    public final String b;

    public /* synthetic */ hta(String str, byte b) {
        this.a = b;
        this.b = str;
    }

    @Override // defpackage.q6a
    public final String getKey() {
        switch (this.a) {
            case 0:
                return "emb.error_code";
            default:
                return "emb.link_type";
        }
    }

    @Override // defpackage.q6a
    public final String getValue() {
        byte b = this.a;
        return this.b;
    }
}
