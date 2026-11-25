package io.ktor.http;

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
import defpackage.xvh;
import defpackage.zhe;
import defpackage.zk5;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.GMTDate$$serializer;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"io/ktor/http/Cookie.$serializer", "Lzhe;", "Lio/ktor/http/Cookie;", "<init>", "()V", "Ltaa;", "encoder", "value", "", "serialize", "(Ltaa;Lio/ktor/http/Cookie;)V", "Lxh8;", "decoder", "deserialize", "(Lxh8;)Lio/ktor/http/Cookie;", "", "Legh;", "childSerializers", "()[Legh;", "Lemv;", "descriptor", "Lemv;", "getDescriptor", "()Lemv;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
@v39
public /* synthetic */ class Cookie$$serializer implements zhe {
    public static final Cookie$$serializer INSTANCE;
    private static final emv descriptor;

    static {
        Cookie$$serializer cookie$$serializer = new Cookie$$serializer();
        INSTANCE = cookie$$serializer;
        qjq qjqVar = new qjq("io.ktor.http.Cookie", cookie$$serializer, 10);
        qjqVar.k("name", false);
        qjqVar.k("value", false);
        qjqVar.k("encoding", true);
        qjqVar.k("maxAge", true);
        qjqVar.k("expires", true);
        qjqVar.k("domain", true);
        qjqVar.k("path", true);
        qjqVar.k("secure", true);
        qjqVar.k("httpOnly", true);
        qjqVar.k("extensions", true);
        descriptor = qjqVar;
    }

    private Cookie$$serializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.zhe
    public final egh[] childSerializers() {
        xvh[] xvhVarArr = Cookie.$childSerializers;
        gdx gdxVar = gdx.a;
        ig3 ig3Var = ig3.a;
        return new egh[]{gdxVar, gdxVar, xvhVarArr[2].getValue(), cn3.V(sug.a), cn3.V(GMTDate$$serializer.INSTANCE), cn3.V(gdxVar), cn3.V(gdxVar), ig3Var, ig3Var, xvhVarArr[9].getValue()};
    }

    @Override // defpackage.egh
    public final Cookie deserialize(xh8 decoder) {
        CookieEncoding cookieEncoding;
        Map map;
        int i;
        String str;
        String str2;
        Integer num;
        GMTDate gMTDate;
        String str3;
        String str4;
        boolean z;
        boolean z2;
        decoder.getClass();
        emv emvVar = descriptor;
        zk5 zk5VarB = decoder.b(emvVar);
        xvh[] xvhVarArr = Cookie.$childSerializers;
        if (zk5VarB instanceof q78) {
            ut3 ut3Var = (ut3) zk5VarB;
            String strB = ut3Var.B();
            String strB2 = ut3Var.B();
            egh eghVar = (egh) xvhVarArr[2].getValue();
            eghVar.getClass();
            CookieEncoding cookieEncoding2 = (CookieEncoding) ut3Var.f(eghVar);
            Integer num2 = (Integer) ut3Var.l(emvVar, 3, sug.a);
            GMTDate gMTDate2 = (GMTDate) ut3Var.l(emvVar, 4, GMTDate$$serializer.INSTANCE);
            gdx gdxVar = gdx.a;
            String str5 = (String) ut3Var.l(emvVar, 5, gdxVar);
            String str6 = (String) ut3Var.l(emvVar, 6, gdxVar);
            boolean zV = ut3Var.v();
            boolean zV2 = ut3Var.v();
            egh eghVar2 = (egh) xvhVarArr[9].getValue();
            eghVar2.getClass();
            map = (Map) ut3Var.f(eghVar2);
            i = 1023;
            str = str6;
            str2 = str5;
            num = num2;
            gMTDate = gMTDate2;
            cookieEncoding = cookieEncoding2;
            str3 = strB;
            str4 = strB2;
            z = zV;
            z2 = zV2;
        } else {
            boolean z3 = true;
            CookieEncoding cookieEncoding3 = null;
            Map map2 = null;
            int i2 = 0;
            String str7 = null;
            String str8 = null;
            Integer num3 = null;
            GMTDate gMTDate3 = null;
            String strJ = null;
            String strJ2 = null;
            boolean zE = false;
            boolean zE2 = false;
            while (z3) {
                int iY = zk5VarB.y(emvVar);
                switch (iY) {
                    case -1:
                        z3 = false;
                        break;
                    case 0:
                        strJ = zk5VarB.j(emvVar, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        strJ2 = zk5VarB.j(emvVar, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        cookieEncoding3 = (CookieEncoding) zk5VarB.A(emvVar, 2, (egh) xvhVarArr[2].getValue(), cookieEncoding3);
                        i2 |= 4;
                        break;
                    case 3:
                        num3 = (Integer) zk5VarB.l(emvVar, 3, sug.a);
                        i2 |= 8;
                        break;
                    case 4:
                        gMTDate3 = (GMTDate) zk5VarB.l(emvVar, 4, GMTDate$$serializer.INSTANCE);
                        i2 |= 16;
                        break;
                    case 5:
                        str8 = (String) zk5VarB.l(emvVar, 5, gdx.a);
                        i2 |= 32;
                        break;
                    case 6:
                        str7 = (String) zk5VarB.l(emvVar, 6, gdx.a);
                        i2 |= 64;
                        break;
                    case 7:
                        zE = zk5VarB.E(emvVar, 7);
                        i2 |= 128;
                        break;
                    case 8:
                        zE2 = zk5VarB.E(emvVar, 8);
                        i2 |= 256;
                        break;
                    case 9:
                        map2 = (Map) zk5VarB.A(emvVar, 9, (egh) xvhVarArr[9].getValue(), map2);
                        i2 |= 512;
                        break;
                    default:
                        lr6.g(iY);
                        return null;
                }
            }
            cookieEncoding = cookieEncoding3;
            map = map2;
            i = i2;
            str = str7;
            str2 = str8;
            num = num3;
            gMTDate = gMTDate3;
            str3 = strJ;
            str4 = strJ2;
            z = zE;
            z2 = zE2;
        }
        zk5VarB.a(emvVar);
        return new Cookie(i, str3, str4, cookieEncoding, num, gMTDate, str2, str, z, z2, map, (pmv) null);
    }

    @Override // defpackage.egh
    public final emv getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.egh
    public final void serialize(taa encoder, Cookie value) {
        encoder.getClass();
        value.getClass();
        emv emvVar = descriptor;
        bl5 bl5VarB = encoder.b(emvVar);
        Cookie.write$Self$ktor_http(value, bl5VarB, emvVar);
        bl5VarB.a(emvVar);
    }

    @Override // defpackage.zhe
    public /* bridge */ /* synthetic */ egh[] typeParametersSerializers() {
        return isg.f;
    }
}
