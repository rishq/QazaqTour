package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lq4l;", "Lw7l;", "Ls4l;", "<init>", "()V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q4l extends w7l {
    public static final q4l c = new q4l();

    private q4l() {
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return waj.S(this);
    }

    @Override // defpackage.w7l
    public final n7l k() {
        return new s4l();
    }

    @Override // defpackage.w7l
    public final void m(log logVar) {
        logVar.c("minimumInteractiveComponentSize");
        logVar.b().c("Reserves at least 48.dp in size to disambiguate touch interactions if the element would measure smaller", "README");
    }

    @Override // defpackage.w7l
    public final void n(n7l n7lVar) {
    }
}
