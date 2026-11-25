package com.qazaqtour.qazaqtour.apiclient.adapter;

import defpackage.k8j;
import defpackage.y9a;
import defpackage.zq20;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00070\u00042\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/adapter/AdaptWaypoints;", "", "<init>", "()V", "", "Lzq20;", "waypoints", "Lkotlin/Pair;", "Lk8j;", "invoke", "(Ljava/util/List;)Ljava/util/List;", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AdaptWaypoints {
    public static final int $stable = 0;

    public final List<Pair<zq20, k8j>> invoke(List<? extends zq20> waypoints) {
        k8j location;
        if (waypoints == null) {
            return y9a.b;
        }
        ArrayList arrayList = new ArrayList();
        for (zq20 zq20Var : waypoints) {
            Pair pair = (zq20Var == null || (location = zq20Var.getLocation()) == null) ? null : new Pair(zq20Var, location);
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return arrayList;
    }
}
