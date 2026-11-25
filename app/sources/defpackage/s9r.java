package defpackage;

import com.alltrails.alltrails.ui.contentlist.collablists.privacy.PrivateContentsInListModalDialog;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s9r {
    public static PrivateContentsInListModalDialog a(t9r t9rVar) {
        PrivateContentsInListModalDialog privateContentsInListModalDialog = new PrivateContentsInListModalDialog();
        privateContentsInListModalDialog.setArguments(ut3.X(new Pair("PrivateContentsInListModalDialog.ArgKeys.RemoteListIdLong", Long.valueOf(t9rVar.a)), new Pair("PrivateContentsInListModalDialog.ArgKeys.NumberNonPublicItems", Integer.valueOf(t9rVar.b))));
        return privateContentsInListModalDialog;
    }
}
