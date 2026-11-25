package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface rb10 {
    es3 a();

    default yze b() {
        return new yze(a().a / 1.073741824E9d);
    }

    default ntk c() {
        return new ntk(a().a / 1048576.0d);
    }
}
