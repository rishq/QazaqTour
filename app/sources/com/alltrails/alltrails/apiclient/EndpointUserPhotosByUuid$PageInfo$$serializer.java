package com.alltrails.alltrails.apiclient;

import defpackage.bl5;
import defpackage.cn3;
import defpackage.egh;
import defpackage.emv;
import defpackage.gdx;
import defpackage.ig3;
import defpackage.isg;
import defpackage.lr6;
import defpackage.pmv;
import defpackage.q78;
import defpackage.qjq;
import defpackage.sug;
import defpackage.taa;
import defpackage.ut3;
import defpackage.v39;
import defpackage.xh8;
import defpackage.zhe;
import defpackage.zk5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid.PageInfo.$serializer", "Lzhe;", "Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lcom/alltrails/alltrails/apiclient/EndpointUserPhotosByUuid$PageInfo;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
@v39
public final /* synthetic */ class EndpointUserPhotosByUuid$PageInfo$$serializer implements zhe {
    public static final int $stable = 0;
    public static final EndpointUserPhotosByUuid$PageInfo$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        EndpointUserPhotosByUuid$PageInfo$$serializer endpointUserPhotosByUuid$PageInfo$$serializer = new EndpointUserPhotosByUuid$PageInfo$$serializer();
        INSTANCE = endpointUserPhotosByUuid$PageInfo$$serializer;
        qjq qjqVar = new qjq("com.alltrails.alltrails.apiclient.EndpointUserPhotosByUuid.PageInfo", endpointUserPhotosByUuid$PageInfo$$serializer, 4);
        qjqVar.k("itemCount", true);
        qjqVar.k("hasNextPage", true);
        qjqVar.k("nextCursor", true);
        qjqVar.k("prevCursor", true);
        descriptor = qjqVar;
    }

    private EndpointUserPhotosByUuid$PageInfo$$serializer() {
    }

    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        gdx gdxVar = gdx.a;
        return new egh[]{sug.a, ig3.a, cn3.V(gdxVar), cn3.V(gdxVar)};
    }

    @Override // defpackage.egh
    public final EndpointUserPhotosByUuid.PageInfo deserialize(xh8 decoder) {
        String str;
        int i;
        String str2;
        int i2;
        boolean z;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            int iK = ut3Var.k();
            boolean zV = ut3Var.v();
            gdx gdxVar = gdx.a;
            String str3 = (String) ut3Var.l(emvVar, 2, gdxVar);
            str = (String) ut3Var.l(emvVar, 3, gdxVar);
            i = 15;
            str2 = str3;
            i2 = iK;
            z = zV;
        } else {
            boolean z2 = true;
            int i3 = 0;
            int iN = 0;
            boolean zE = false;
            String str4 = null;
            String str5 = null;
            while (z2) {
                int iY = zk5VarB.y(emvVar);
                if (iY == -1) {
                    z2 = false;
                } else if (iY == 0) {
                    iN = zk5VarB.n(emvVar, 0);
                    i3 |= 1;
                } else if (iY == 1) {
                    zE = zk5VarB.E(emvVar, 1);
                    i3 |= 2;
                } else if (iY == 2) {
                    str5 = (String) zk5VarB.l(emvVar, 2, gdx.a);
                    i3 |= 4;
                } else {
                    if (iY != 3) {
                        lr6.g(iY);
                        return null;
                    }
                    str4 = (String) zk5VarB.l(emvVar, 3, gdx.a);
                    i3 |= 8;
                }
            }
            str = str4;
            i = i3;
            str2 = str5;
            i2 = iN;
            z = zE;
        }
        zk5VarB.a(emvVar);
        return new EndpointUserPhotosByUuid.PageInfo(i, i2, z, str2, str, (pmv) null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, EndpointUserPhotosByUuid.PageInfo value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        EndpointUserPhotosByUuid.PageInfo.write$Self$app(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
