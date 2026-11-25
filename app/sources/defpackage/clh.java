package defpackage;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class clh extends nie {
    public final xjh j;

    public clh(Metadata metadata) throws InvalidProtocolBufferException {
        Pair pairF = odh.f(yqk.C(metadata), metadata.d2());
        xjh xjhVarJ = uhj.J((flr) pairF.c, (qch) pairF.b, new nch(metadata.mv()).compareTo(new nch(1, 4, 0)) < 0, 4);
        new nch(metadata.mv());
        metadata.xi();
        this.j = xjhVarJ;
    }
}
