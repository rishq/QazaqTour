package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f5e implements x3e, nyq {
    public final Class b;

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        return this.b.cast(obj);
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        return this.b.isInstance(obj);
    }
}
