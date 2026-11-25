package io.ktor.server.config;

import defpackage.ht5;
import defpackage.i2;
import defpackage.kq5;
import defpackage.nqp;
import defpackage.urp;
import defpackage.wbw;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkq5;", "", "path", "tryGetString", "(Lkq5;Ljava/lang/String;)Ljava/lang/String;", "", "tryGetStringList", "(Lkq5;Ljava/lang/String;)Ljava/util/List;", "configPath", "Lio/ktor/server/config/ApplicationConfig;", "ApplicationConfig", "(Ljava/lang/String;)Lio/ktor/server/config/ApplicationConfig;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HoconApplicationConfigKt {
    public static final ApplicationConfig ApplicationConfig(String str) {
        return ConfigLoader.INSTANCE.load(str);
    }

    public static final String tryGetString(kq5 kq5Var, String str) {
        kq5Var.getClass();
        str.getClass();
        wbw wbwVar = (wbw) kq5Var;
        if (!wbwVar.g(str)) {
            return null;
        }
        ht5 ht5Var = ht5.STRING;
        nqp nqpVarC = urp.c(str);
        i2 i2VarB = wbw.b(wbwVar.b, nqpVarC, ht5Var, nqpVarC);
        wbw.i(i2VarB, ht5Var, nqpVarC);
        return (String) i2VarB.d();
    }

    public static final List<String> tryGetStringList(kq5 kq5Var, String str) {
        kq5Var.getClass();
        str.getClass();
        wbw wbwVar = (wbw) kq5Var;
        if (wbwVar.g(str)) {
            return wbwVar.e(str);
        }
        return null;
    }
}
