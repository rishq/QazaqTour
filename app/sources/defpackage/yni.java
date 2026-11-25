package defpackage;

import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface yni extends eqi, qji {
    public static final /* synthetic */ xni b = xni.a;

    static void r(lvw lvwVar, SyncStatusResponse syncStatusResponse) {
        kvw kvwVar = lvwVar.d;
        try {
            b.getClass();
            String str = xni.b;
            List<Long> deletedIds = syncStatusResponse.getDeletedIds();
            int size = deletedIds != null ? deletedIds.size() : 0;
            List<Long> updatedIds = syncStatusResponse.getUpdatedIds();
            int size2 = updatedIds != null ? updatedIds.size() : 0;
            List<Long> newIds = syncStatusResponse.getNewIds();
            tfj.b(kvwVar, str, "List sync changes: " + size + " deleted, " + size2 + " updated, " + (newIds != null ? newIds.size() : 0) + " inserted", null, 12);
            StringBuilder sb = new StringBuilder("Sync Response: ");
            sb.append(syncStatusResponse);
            tfj.b(kvwVar, str, sb.toString(), null, 12);
        } catch (Exception unused) {
        }
    }

    default void a(lvw lvwVar, int i, int i2, int i3) {
        lvwVar.g(Integer.valueOf(i), "lists_deleted");
        lvwVar.g(Integer.valueOf(i2), "lists_retrieved");
        kvw kvwVar = lvwVar.d;
        b.getClass();
        tfj.b(kvwVar, xni.b, d6e.q(d6e.s(i, i2, "Processed list sync changes: ", " deleted, ", "/"), " retrieved", i3), null, 12);
    }
}
