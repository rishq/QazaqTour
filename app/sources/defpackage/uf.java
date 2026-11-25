package defpackage;

import io.ktor.server.application.debug.UtilsKt;
import io.ktor.util.debug.plugins.PluginsTrace;
import java.io.File;
import java.io.FileWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ uf(String str, String str2, byte b) {
        this.b = b;
        this.c = str;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        boolean z = false;
        z = false;
        byte b2 = 1;
        String str = this.d;
        String str2 = this.c;
        switch (b) {
            case 0:
                miv mivVar = (miv) obj;
                mivVar.getClass();
                jiv.g(mivVar, str2 + str);
                return Unit.a;
            case 1:
                FileWriter fileWriter = new FileWriter(new File((File) obj, oie.H(str2)));
                try {
                    fileWriter.write(str);
                    fileWriter.flush();
                    Unit unit = Unit.a;
                    fileWriter.close();
                    return Unit.a;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        vbh.o(fileWriter, th);
                        throw th2;
                    }
                }
            case 2:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("UPDATE MAP_LAYER_DOWNLOAD_BUNDLE SET mapBundleKey = ? WHERE mapBundleKey = ?");
                try {
                    ufuVarI1.I(1, str2);
                    ufuVarI1.I(2, str);
                    ufuVarI1.g1();
                    return Unit.a;
                } finally {
                    ufuVarI1.close();
                }
            case 3:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT EXISTS(SELECT 1 FROM table_log_property WHERE scope = ? AND `key` = ?)");
                try {
                    ufuVarI2.I(1, str2);
                    ufuVarI2.I(2, str);
                    if (ufuVarI2.g1() && ((int) ufuVarI2.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    ufuVarI2.close();
                }
            case 4:
                miv mivVar2 = (miv) obj;
                mivVar2.getClass();
                if (str2.length() != 0) {
                    str = str2;
                }
                jiv.g(mivVar2, str);
                return Unit.a;
            case 5:
                miv mivVar3 = (miv) obj;
                mivVar3.getClass();
                jiv.g(mivVar3, str2 + ". " + str);
                return Unit.a;
            case 6:
                miv mivVar4 = (miv) obj;
                mivVar4.getClass();
                jiv.g(mivVar4, str2 + ". " + str);
                return Unit.a;
            case 7:
                miv mivVar5 = (miv) obj;
                mivVar5.getClass();
                if (str2 != null) {
                    str = str2;
                }
                jiv.g(mivVar5, str);
                return Unit.a;
            case 8:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putString(str2, str);
                return Unit.a;
            case 9:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.d(new j900(z ? (byte) 1 : (byte) 0));
                y4cVar.h(str2);
                y4cVar.d(new j900(b2));
                y4cVar.h(str2);
                y4cVar.h(str);
                return Unit.a;
            case 10:
                return UtilsKt.ijDebugReportHandlerStarted$lambda$0(str2, str, (PluginsTrace) obj);
            default:
                return UtilsKt.ijDebugReportHandlerFinished$lambda$1(str2, str, (PluginsTrace) obj);
        }
    }
}
