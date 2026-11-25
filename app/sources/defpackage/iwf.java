package defpackage;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.a;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iwf extends qgu {
    public final Map K;
    public DrmInitData L;

    public iwf(mq50 mq50Var, nt9 nt9Var, kt9 kt9Var, Map map) {
        super(mq50Var, nt9Var, kt9Var);
        this.K = map;
    }

    @Override // defpackage.qgu
    public final a m(a aVar) {
        DrmInitData drmInitData;
        DrmInitData drmInitData2 = this.L;
        if (drmInitData2 == null) {
            drmInitData2 = aVar.t;
        }
        if (drmInitData2 != null && (drmInitData = (DrmInitData) this.K.get(drmInitData2.d)) != null) {
            drmInitData2 = drmInitData;
        }
        f2l f2lVar = aVar.m;
        f2l f2lVar2 = null;
        if (f2lVar == null) {
            f2lVar = f2lVar2;
        } else {
            e2l[] e2lVarArr = f2lVar.a;
            int length = e2lVarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                e2l e2lVar = e2lVarArr[i2];
                if ((e2lVar instanceof x5r) && "com.apple.streaming.transportStreamTimestamp".equals(((x5r) e2lVar).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    e2l[] e2lVarArr2 = new e2l[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            e2lVarArr2[i < i2 ? i : i - 1] = e2lVarArr[i];
                        }
                        i++;
                    }
                    f2lVar2 = new f2l(e2lVarArr2);
                }
                f2lVar = f2lVar2;
            }
        }
        if (drmInitData2 != aVar.t || f2lVar != aVar.m) {
            nud nudVarA = aVar.a();
            nudVarA.s = drmInitData2;
            nudVarA.l = f2lVar;
            aVar = new a(nudVarA);
        }
        return super.m(aVar);
    }
}
