package com.qazaqtour.qazaqtour.apiclient;

import defpackage.bl5;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.gdx;
import defpackage.isg;
import defpackage.lr6;
import defpackage.ojj;
import defpackage.pmv;
import defpackage.q78;
import defpackage.qjq;
import defpackage.taa;
import defpackage.ut3;
import defpackage.v39;
import defpackage.xh8;
import defpackage.zhe;
import defpackage.zk5;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid.Photo.$serializer", "Lzhe;", "Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Photo;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Photo;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lcom/qazaqtour/qazaqtour/apiclient/EndpointUserPhotosByUuid$Photo;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final /* synthetic */ class EndpointUserPhotosByUuid$Photo$$serializer implements zhe {
    public static final int $stable = 0;
    public static final EndpointUserPhotosByUuid$Photo$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        EndpointUserPhotosByUuid$Photo$$serializer endpointUserPhotosByUuid$Photo$$serializer = new EndpointUserPhotosByUuid$Photo$$serializer();
        INSTANCE = endpointUserPhotosByUuid$Photo$$serializer;
        qjq qjqVar = new qjq("com.qazaqtour.qazaqtour.apiclient.EndpointUserPhotosByUuid.Photo", endpointUserPhotosByUuid$Photo$$serializer, 6);
        qjqVar.k("id", true);
        qjqVar.k(LinkHeader.Parameters.Title, true);
        qjqVar.k("description", true);
        qjqVar.k("trailId", true);
        qjqVar.k("user", true);
        qjqVar.k("metadata", true);
        descriptor = qjqVar;
    }

    private EndpointUserPhotosByUuid$Photo$$serializer() {
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        ojj ojjVar = ojj.a;
        gdx gdxVar = gdx.a;
        return new egh[]{ojjVar, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(ojjVar), cn3.V(EndpointUserPhotosByUuid$User$$serializer.INSTANCE), cn3.V(EndpointUserPhotosByUuid$Metadata$$serializer.INSTANCE)};
    }

    @Override // defpackage.egh
    public final EndpointUserPhotosByUuid.Photo deserialize(xh8 decoder) {
        EndpointUserPhotosByUuid.Metadata metadata;
        int i;
        Long l;
        EndpointUserPhotosByUuid.User user;
        String str;
        String str2;
        long j;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str4 = (String) ut3Var.l(emvVar, 2, gdxVar);
            Long l2 = (Long) ut3Var.l(emvVar, 3, ojj.a);
            EndpointUserPhotosByUuid.User user2 = (EndpointUserPhotosByUuid.User) ut3Var.l(emvVar, 4, EndpointUserPhotosByUuid$User$$serializer.INSTANCE);
            metadata = (EndpointUserPhotosByUuid.Metadata) ut3Var.l(emvVar, 5, EndpointUserPhotosByUuid$Metadata$$serializer.INSTANCE);
            i = 63;
            l = l2;
            user = user2;
            str = str4;
            str2 = str3;
            j = jO;
        } else {
            boolean z = true;
            long jR = 0;
            EndpointUserPhotosByUuid.Metadata metadata2 = null;
            Long l3 = null;
            EndpointUserPhotosByUuid.User user3 = null;
            String str5 = null;
            String str6 = null;
            int i2 = 0;
            while (z) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        jR = zk5VarB.r(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        str6 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        l3 = (Long) zk5VarB.l(emvVar, 3, ojj.a);
                        i2 |= 8;
                        break;
                    case 4:
                        user3 = (EndpointUserPhotosByUuid.User) zk5VarB.l(emvVar, 4, EndpointUserPhotosByUuid$User$$serializer.INSTANCE);
                        i2 |= 16;
                        break;
                    case 5:
                        metadata2 = (EndpointUserPhotosByUuid.Metadata) zk5VarB.l(emvVar, 5, EndpointUserPhotosByUuid$Metadata$$serializer.INSTANCE);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            metadata = metadata2;
            i = i2;
            l = l3;
            user = user3;
            str = str5;
            str2 = str6;
            j = jR;
        }
        zk5VarB.a(emvVar);
        return new EndpointUserPhotosByUuid.Photo(i, j, str2, str, l, user, metadata, (pmv) null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, EndpointUserPhotosByUuid.Photo value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        EndpointUserPhotosByUuid.Photo.write$Self$app(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
