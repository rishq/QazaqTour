package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class bst {
    public static final fet a(wzs wzsVar) {
        wzsVar.getClass();
        vgt vgtVar = wzsVar.b;
        fet fetVar = new fet();
        fetVar.setLocalId(0L);
        fetVar.setRemoteId(wzsVar.a);
        fetVar.setTrailId(vgtVar.a);
        fetVar.setComment(vgtVar.b);
        fetVar.setCommentLocale(vgtVar.c);
        fetVar.setCommentOriginal(vgtVar.d);
        fetVar.setDate(vgtVar.g);
        fetVar.setRating(vgtVar.h);
        jet jetVar = vgtVar.i;
        wq10 wq10Var = null;
        fetVar.setActivity(jetVar != null ? new ggz(ggz.b.Activity, jetVar.b, jetVar.a) : null);
        fetVar.setObstacles(c(vgtVar.j));
        vq10 vq10Var = vgtVar.m;
        if (vq10Var != null) {
            wq10Var = new wq10();
            wq10Var.setRemoteId(vq10Var.a);
            wq10Var.setUsername(vq10Var.b);
            wq10Var.setFirstName(vq10Var.c);
            wq10Var.setLastName(vq10Var.d);
        }
        fetVar.setUser(wq10Var);
        j2l j2lVar = vgtVar.n;
        i2l i2lVar = new i2l(null, null, null, null, null, 31, null);
        i2lVar.setCreatedAt(j2lVar.a);
        i2lVar.setUpdatedAt(j2lVar.b);
        fetVar.setMetadata(i2lVar);
        z62 z62Var = vgtVar.l;
        if (z62Var != null) {
            fetVar.setAssociatedRecordingData(z62Var.a, z62Var.d.getRawValue(), z62Var.c);
        }
        fetVar.setRatingAttributes(vgtVar.o);
        fetVar.setInfoAttributes(vgtVar.p);
        Integer num = vgtVar.r;
        fetVar.setDifficulty(num != null ? num.intValue() : 0);
        List list = vgtVar.q;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((uf9) it.next()).a);
        }
        fetVar.setDifficultyReasonUids(arrayList);
        return fetVar;
    }

    public static final fet b(het hetVar) {
        hetVar.getClass();
        vgt vgtVar = hetVar.c;
        dqt dqtVar = hetVar.d;
        fet fetVar = new fet();
        fetVar.setLocalId(hetVar.a);
        bot botVar = hetVar.b;
        fetVar.setRemoteId(botVar != null ? botVar.a : 0L);
        fetVar.setTrailId(vgtVar.a);
        fetVar.setComment(vgtVar.b);
        fetVar.setCommentLocale(vgtVar.c);
        fetVar.setCommentOriginal(vgtVar.d);
        fetVar.setDate(vgtVar.g);
        fetVar.setRating(vgtVar.h);
        jet jetVar = vgtVar.i;
        wq10 wq10Var = null;
        fetVar.setActivity(jetVar != null ? new ggz(ggz.b.Activity, jetVar.b, jetVar.a) : null);
        fetVar.setObstacles(c(vgtVar.j));
        fetVar.setReplies(vgtVar.k);
        z62 z62Var = vgtVar.l;
        if (z62Var != null) {
            fetVar.setAssociatedRecordingData(z62Var.a, z62Var.d.getRawValue(), z62Var.c);
        }
        vq10 vq10Var = vgtVar.m;
        if (vq10Var != null) {
            wq10Var = new wq10();
            wq10Var.setRemoteId(vq10Var.a);
            wq10Var.setUsername(vq10Var.b);
            wq10Var.setFirstName(vq10Var.c);
            wq10Var.setLastName(vq10Var.d);
        }
        fetVar.setUser(wq10Var);
        j2l j2lVar = vgtVar.n;
        i2l i2lVar = new i2l(null, null, null, null, null, 31, null);
        i2lVar.setCreatedAt(j2lVar.a);
        i2lVar.setUpdatedAt(j2lVar.b);
        fetVar.setMetadata(i2lVar);
        fetVar.setRatingAttributes(vgtVar.o);
        fetVar.setInfoAttributes(vgtVar.p);
        Integer num = vgtVar.r;
        boolean z = false;
        fetVar.setDifficulty(num != null ? num.intValue() : 0);
        List list = vgtVar.q;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((uf9) it.next()).a);
        }
        fetVar.setDifficultyReasonUids(arrayList);
        fetVar.setFirstReview(vgtVar.s);
        fetVar.setTrailName(vgtVar.t);
        fetVar.setMarkedForSync(dqtVar != null && dqtVar.b);
        if (dqtVar != null && dqtVar.a) {
            z = true;
        }
        fetVar.setMarkedForDeletion(z);
        return fetVar;
    }

    public static final ArrayList c(List list) {
        List<rzn> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (rzn rznVar : list2) {
            arrayList.add(new ggz(ggz.b.Obstacle, rznVar.b, rznVar.a));
        }
        return arrayList;
    }
}
