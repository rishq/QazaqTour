package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o8w {
    public final tuc a;

    public o8w(tuc tucVar) {
        this.a = tucVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        n8w n8wVar;
        Object objF;
        nfp.b parkDownloadInfo;
        if (yk6Var instanceof n8w) {
            n8wVar = (n8w) yk6Var;
            int i = n8wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                n8wVar.j = i - Level.ALL_INT;
            } else {
                n8wVar = new n8w(this, yk6Var);
            }
        } else {
            n8wVar = new n8w(this, yk6Var);
        }
        Object obj = n8wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n8wVar.j;
        if (i2 == 0) {
            hzg.W(obj);
            n8wVar.j = 1;
            objF = this.a.F(j, n8wVar);
            if (objF == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objF = ((gct) obj).b;
        }
        if (gct.b(objF) != null) {
            return Boolean.FALSE;
        }
        nfp.a metadata = ((nfp) objF).getMetadata();
        return Boolean.valueOf((metadata == null || (parkDownloadInfo = metadata.getParkDownloadInfo()) == null) ? false : parkDownloadInfo.getShouldReportDownloadSize());
    }
}
