package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jht {
    public static void a(fet fetVar, int i, ggz ggzVar, ArrayList arrayList, String str, List list, List list2, int i2, List list3) {
        fetVar.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        i2l i2lVar = new i2l(null, null, null, null, null, 31, null);
        i2l metadata = fetVar.getMetadata();
        i2lVar.setCreatedAt(metadata != null ? metadata.getCreatedAt() : null);
        i2lVar.setUpdatedAt(hyg.a());
        fetVar.setMetadata(i2lVar);
        fetVar.setMarkedForSync(true);
        fetVar.setRating(i);
        fetVar.setActivity(ggzVar);
        fetVar.setObstacles(arrayList);
        fetVar.setComment(str);
        fetVar.setCommentOriginal(str);
        fetVar.setRatingAttributes(list);
        fetVar.setInfoAttributes(list2);
        fetVar.setDifficulty(i2);
        fetVar.setDifficultyReasonUids(list3);
    }
}
