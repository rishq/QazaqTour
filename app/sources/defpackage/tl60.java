package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tl60 implements sl60, pl60 {
    public static final tl60 b = new tl60(null);
    public final Object a;

    public tl60(Object obj) {
        this.a = obj;
    }

    public static tl60 a(Object obj) {
        av50.a(obj, "instance cannot be null");
        return new tl60(obj);
    }

    public static tl60 b(Object obj) {
        return obj == null ? b : new tl60(obj);
    }

    @Override // defpackage.wl60
    public final Object g() {
        return this.a;
    }
}
