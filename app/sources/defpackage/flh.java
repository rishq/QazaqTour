package defpackage;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class flh extends nie {
    public final kkh j;

    public flh(Metadata metadata) throws InvalidProtocolBufferException {
        Pair pairI = odh.i(yqk.C(metadata), metadata.d2());
        kkh kkhVarM = uhj.M((bmr) pairI.c, (qch) pairI.b, new nch(metadata.mv()).compareTo(new nch(1, 4, 0)) < 0, 4);
        String strXs = metadata.xs();
        new nch(metadata.mv());
        metadata.xi();
        strXs.getClass();
        this.j = kkhVarM;
    }
}
