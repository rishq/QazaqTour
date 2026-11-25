package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q8j implements ptp {
    public final String b;
    public final fb0 c;

    public q8j(String str, fb0 fb0Var) {
        this.b = str;
        this.c = fb0Var;
    }

    @Override // defpackage.ptp
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public fb0 a() {
        return this.c;
    }

    @Override // defpackage.cd20
    public String getKey() {
        return this.b;
    }
}
