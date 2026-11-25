package com.qazaqtour.qazaqtour.apiclient;

import defpackage.bl5;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.gdx;
import defpackage.isg;
import defpackage.lr6;
import defpackage.pmv;
import defpackage.q78;
import defpackage.qjq;
import defpackage.taa;
import defpackage.ut3;
import defpackage.v39;
import defpackage.xh8;
import defpackage.zhe;
import defpackage.zk5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid.Metadata.$serializer", "Lzhe;", "Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Metadata;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Metadata;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Metadata;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final /* synthetic */ class EndpointUserPhotosByUuid$Metadata$$serializer implements zhe {
    public static final int $stable = 0;
    public static final EndpointUserPhotosByUuid$Metadata$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        EndpointUserPhotosByUuid$Metadata$$serializer endpointUserPhotosByUuid$Metadata$$serializer = new EndpointUserPhotosByUuid$Metadata$$serializer();
        INSTANCE = endpointUserPhotosByUuid$Metadata$$serializer;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.apiclient.EndpointUserPhotosByUuid.Metadata", endpointUserPhotosByUuid$Metadata$$serializer, 1);
        qjqVar.k("created", true);
        descriptor = qjqVar;
    }

    private EndpointUserPhotosByUuid$Metadata$$serializer() {
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        return new egh[]{cn3.V(gdx.a)};
    }

    @Override // defpackage.egh
    public final EndpointUserPhotosByUuid.Metadata deserialize(xh8 decoder) {
        String str;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        int i = 1;
        if (zk5VarB instanceof q78) {
            str = (String) ((ut3) zk5VarB).l(emvVar, 0, gdx.a);
        } else {
            boolean z = true;
            int i2 = 0;
            str = null;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z = false;
                } else {
                    if (iY != 0) {
                        lr6.g(iY);
                        return null;
                    }
                    str = (String) zk5VarB.l(emvVar, 0, gdx.a);
                    i2 = 1;
                }
            }
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new EndpointUserPhotosByUuid.Metadata(i, str, (pmv) null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, EndpointUserPhotosByUuid.Metadata value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        EndpointUserPhotosByUuid.Metadata.write$Self$app(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
