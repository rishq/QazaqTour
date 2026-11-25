package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface pw8 extends qw8 {
    default f7w a() {
        if (equals(nw8.a)) {
            return f7w.Hidden;
        }
        if (equals(lw8.a)) {
            return f7w.Collapsed;
        }
        if (equals(ow8.a)) {
            return f7w.MidExpanded;
        }
        if (equals(mw8.a)) {
            return f7w.Expanded;
        }
        k530.a();
        return null;
    }
}
