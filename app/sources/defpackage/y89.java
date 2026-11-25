package defpackage;

import io.ktor.client.plugins.DoubleReceivePluginKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.server.application.Application;
import io.ktor.server.engine.ApplicationEngine;
import io.ktor.server.engine.ApplicationEnvironmentBuilder;
import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class y89 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ y89(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        char c;
        long j;
        String str;
        char c2 = 1;
        switch (this.b) {
            case 0:
                ((g99) obj).getClass();
                return Unit.a;
            case 1:
                ((g99) obj).getClass();
                return Unit.a;
            case 2:
                qc1 qc1Var = (qc1) obj;
                qc1Var.getClass();
                o600 o600Var = (o600) qc1Var.a();
                if (o600Var != null) {
                    if (o600Var instanceof m600) {
                        c = 0;
                    } else if (o600Var instanceof n600) {
                        c = 1;
                    } else if (o600Var instanceof l600) {
                        c = 2;
                    }
                    o600 o600Var2 = (o600) qc1Var.b();
                    if (o600Var2 != null) {
                        if (o600Var2 instanceof m600) {
                            c2 = 0;
                        } else if (!(o600Var2 instanceof n600)) {
                            if (o600Var2 instanceof l600) {
                                c2 = 2;
                            }
                        }
                        return c > c2 ? new ei6(bpa.m(uq50.o0(300, 0, null, 6), new z9((byte) 6)), bpa.q(uq50.o0(300, 0, null, 6), new y89((byte) 3))) : new ei6(bpa.m(uq50.o0(300, 0, null, 6), new y89((byte) 4)), bpa.q(uq50.o0(300, 0, null, 6), new z9((byte) 6)));
                    }
                }
                k530.a();
                return null;
            case 3:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 4:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 5:
                return DoubleReceivePluginKt.SaveBodyPlugin$lambda$0((ClientPluginBuilder) obj);
            case 6:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(-15.0f);
                return Unit.a;
            case 7:
                ylu yluVar = (ylu) obj;
                yluVar.getClass();
                rlu id = yluVar.getId();
                id.getClass();
                if (id instanceof qlu) {
                    j = ((qlu) id).a;
                    str = "trail-";
                } else if (id instanceof olu) {
                    j = ((olu) id).a;
                    str = "park-";
                } else if (id instanceof mlu) {
                    j = ((mlu) id).a;
                    str = "area-";
                } else if (id instanceof nlu) {
                    j = ((nlu) id).a;
                    str = "map-";
                } else {
                    if (!(id instanceof plu)) {
                        k530.a();
                        return null;
                    }
                    j = ((plu) id).a;
                    str = "smart-";
                }
                return d6e.i(j, str);
            case 8:
                return Unit.a;
            case 9:
                mz9 mz9Var = (mz9) obj;
                mz9Var.getClass();
                return mz9Var.a;
            case 10:
                mz9 mz9Var2 = (mz9) obj;
                mz9Var2.getClass();
                return mz9Var2.i;
            case 11:
                mz9 mz9Var3 = (mz9) obj;
                mz9Var3.getClass();
                return Boolean.valueOf(mz9Var3.l);
            case 12:
                mz9 mz9Var4 = (mz9) obj;
                mz9Var4.getClass();
                return mz9Var4.b;
            case 13:
                mz9 mz9Var5 = (mz9) obj;
                mz9Var5.getClass();
                return mz9Var5.c;
            case 14:
                mz9 mz9Var6 = (mz9) obj;
                mz9Var6.getClass();
                return mz9Var6.d;
            case 15:
                mz9 mz9Var7 = (mz9) obj;
                mz9Var7.getClass();
                return mz9Var7.e;
            case 16:
                mz9 mz9Var8 = (mz9) obj;
                mz9Var8.getClass();
                return mz9Var8.j;
            case 17:
                mz9 mz9Var9 = (mz9) obj;
                mz9Var9.getClass();
                return mz9Var9.k;
            case 18:
                mz9 mz9Var10 = (mz9) obj;
                mz9Var10.getClass();
                return mz9Var10.h;
            case 19:
                qc1 qc1Var2 = (qc1) obj;
                qc1Var2.getClass();
                return qc1.f(qc1Var2, 1, uq50.o0(400, 0, null, 6));
            case 20:
                qc1 qc1Var3 = (qc1) obj;
                qc1Var3.getClass();
                return qc1.g(qc1Var3, 0, uq50.o0(400, 0, null, 6));
            case 21:
                qc1 qc1Var4 = (qc1) obj;
                qc1Var4.getClass();
                return qc1.f(qc1Var4, 0, uq50.o0(400, 0, null, 6));
            case 22:
                qc1 qc1Var5 = (qc1) obj;
                qc1Var5.getClass();
                return qc1.g(qc1Var5, 1, uq50.o0(400, 0, null, 6));
            case 23:
                ((miv) obj).getClass();
                return Unit.a;
            case 24:
                return ((u7s) obj).c;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return EmbeddedServer._init_$lambda$0((ApplicationEngine.Configuration) obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return EmbeddedServerKt.embeddedServer$lambda$1((ApplicationEnvironmentBuilder) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return EmbeddedServerKt.embeddedServer$lambda$7((ApplicationEngine.Configuration) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return EmbeddedServerKt.embeddedServer$lambda$4((ApplicationEngine.Configuration) obj);
            default:
                return EmbeddedServerKt.embeddedServer$lambda$5((Application) obj);
        }
    }
}
