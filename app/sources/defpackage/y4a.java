package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class y4a extends d5a {
    public final ajv c;

    public y4a(String str, ajv ajvVar) {
        super("sys", str);
        this.c = ajvVar;
    }

    @Override // defpackage.d5a
    public final ajv a() {
        return this.c;
    }

    public /* synthetic */ y4a(String str) {
        this(str, ajv.DEFAULT);
    }
}
