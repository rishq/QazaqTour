package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ad50 implements sl60 {
    public final wl60 a;

    public ad50(wl60 wl60Var) {
        this.a = wl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        String packageName = ((iu40) this.a).a().getPackageName();
        av50.b(packageName);
        return packageName;
    }
}
