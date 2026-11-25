package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a53 implements ptp {
    public final String b;
    public final x43 c;

    public a53(String str, x43 x43Var) {
        this.b = str;
        this.c = x43Var;
    }

    @Override // defpackage.ptp
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x43 a() {
        return this.c;
    }

    @Override // defpackage.cd20
    public String getKey() {
        return this.b;
    }
}
