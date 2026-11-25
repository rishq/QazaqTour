package defpackage;

import com.qazaqtour.qazaqtour.util.network.ExecuteNetworkCall$ResponseFailureException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hvi {
    public static final ggz a = new ggz(ggz.b.Activity, 0, "hiking", "Hiking", true, 0);

    public static final boolean b(Throwable th) {
        int i;
        return (th instanceof ExecuteNetworkCall$ResponseFailureException) && 400 <= (i = ((ExecuteNetworkCall$ResponseFailureException) th).b) && i < 500;
    }
}
