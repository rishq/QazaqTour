package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.snackbar.SnackbarView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bpw extends yk6 {
    public SnackbarView h;
    public /* synthetic */ Object i;
    public int j;

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.j |= Level.ALL_INT;
        return cpw.a(null, 0L, this);
    }
}
