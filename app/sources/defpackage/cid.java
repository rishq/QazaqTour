package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class cid extends u4e implements Function2 {
    public static final cid b = new cid(2, hw3.NO_RECEIVER, null, null, null, 0);

    @Override // defpackage.hw3, defpackage.aeh
    public final String getName() {
        return "<init>";
    }

    @Override // defpackage.hw3
    public final afh getOwner() {
        return tos.a.b(Pair.class);
    }

    @Override // defpackage.hw3
    public final String getSignature() {
        return "<init>(Ljava/lang/Object;Ljava/lang/Object;)V";
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return new Pair(obj, obj2);
    }
}
