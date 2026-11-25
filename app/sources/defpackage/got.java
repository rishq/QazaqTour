package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class got {
    public static final List<dot> toReviewReply(List<bmt.d> list) {
        if (list == null) {
            list = y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (bmt.d dVar : list) {
            String canonicalReplyId = dVar.getCanonicalReplyId();
            dot dotVar = null;
            Long lP0 = canonicalReplyId != null ? StringsKt.p0(10, canonicalReplyId) : null;
            String comment = dVar.getComment();
            String commentLang = dVar.getCommentLang();
            bmt.d.a metadata = dVar.getMetadata();
            String created = metadata != null ? metadata.getCreated() : null;
            if (lP0 != null && comment != null && commentLang != null && created != null) {
                long jLongValue = lP0.longValue();
                String commentOriginal = dVar.getCommentOriginal();
                dotVar = new dot(comment, commentLang, commentOriginal == null ? comment : commentOriginal, created, jLongValue);
            }
            if (dotVar != null) {
                arrayList.add(dotVar);
            }
        }
        return arrayList;
    }
}
