package com.alltrails.alltrails.apiclient;

import defpackage.bl5;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.gdx;
import defpackage.ig3;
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
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid.User.$serializer", "Lzhe;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$User;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final /* synthetic */ class EndpointUserPhotosByUuid$User$$serializer implements zhe {
    public static final int $stable = 0;
    public static final EndpointUserPhotosByUuid$User$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        EndpointUserPhotosByUuid$User$$serializer endpointUserPhotosByUuid$User$$serializer = new EndpointUserPhotosByUuid$User$$serializer();
        INSTANCE = endpointUserPhotosByUuid$User$$serializer;
        qjq qjqVar = new qjq("com.alltrails.alltrails.apiclient.EndpointUserPhotosByUuid.User", endpointUserPhotosByUuid$User$$serializer, 6);
        qjqVar.k("id", true);
        qjqVar.k("uuid", true);
        qjqVar.k("username", true);
        qjqVar.k("firstName", true);
        qjqVar.k("lastName", true);
        qjqVar.k("pro", true);
        descriptor = qjqVar;
    }

    private EndpointUserPhotosByUuid$User$$serializer() {
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{ojj.a, cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), cn3.V(gdxVar), ig3.a};
    }

    @Override // defpackage.egh
    public final EndpointUserPhotosByUuid.User deserialize(xh8 decoder) {
        boolean zV;
        String str;
        String str2;
        String str3;
        String str4;
        long j;
        int i;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            long jO = ut3Var.o();
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 1, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 2, gdxVar);
            String str7 = (String) ut3Var.l(emvVar, 3, gdxVar);
            String str8 = (String) ut3Var.l(emvVar, 4, gdxVar);
            zV = ut3Var.v();
            str = str7;
            str2 = str8;
            str3 = str6;
            str4 = str5;
            j = jO;
            i = 63;
        } else {
            int i2 = 0;
            boolean z = true;
            long jR = 0;
            String str9 = null;
            String str10 = null;
            String str11 = null;
            String str12 = null;
            boolean zE = false;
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
                        str12 = (String) zk5VarB.l(emvVar, 1, gdx.a);
                        i2 |= 2;
                        break;
                    case 2:
                        str11 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                        i2 |= 4;
                        break;
                    case 3:
                        str9 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                        i2 |= 8;
                        break;
                    case 4:
                        str10 = (String) zk5VarB.l(emvVar, 4, gdx.a);
                        i2 |= 16;
                        break;
                    case 5:
                        zE = zk5VarB.E(emvVar, 5);
                        i2 |= 32;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            zV = zE;
            str = str9;
            str2 = str10;
            str3 = str11;
            str4 = str12;
            j = jR;
            i = i2;
        }
        zk5VarB.a(emvVar);
        return new EndpointUserPhotosByUuid.User(i, j, str4, str3, str, str2, zV, (pmv) null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, EndpointUserPhotosByUuid.User value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        EndpointUserPhotosByUuid.User.write$Self$app(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
